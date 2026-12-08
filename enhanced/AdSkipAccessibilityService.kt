package com.privacyguard.service

import android.accessibilityservice.AccessibilityService
import android.content.pm.PackageManager
import android.graphics.Rect
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.privacyguard.data.AdSkipConfig
import com.privacyguard.data.adSkipConfigFlow
import com.privacyguard.data.db.dao.AdSkipLogDao
import com.privacyguard.data.model.AdSkipLog
import com.privacyguard.data.model.OperationLog
import com.privacyguard.data.repository.LogRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject

/**
 * 开屏广告拦截服务（增强版 · 配置驱动）
 *
 * 在原 AdSkipAccessibilityService 基础上的增强：
 *  1. 关键词扩展：中英文 + 关闭类（关闭 / close / dismiss / ×）
 *  2. 倒计时扩展：3s / 3秒 / 3秒后 / 跳过3 / skip3 / 广告3
 *  3. 图标式跳过按钮识别：无文字命中时，按「右上/右下角 + 小尺寸 + 图片/按钮类 + 可点击」启发式补充命中
 *  4. 开屏窗口判定：仅在应用切换后 [AdSkipConfig.splashWindowMs] 内处理，降低日常误触发
 *  5. 返回手势兜底：找不到跳过按钮时，在广告典型展示期执行一次 GLOBAL_ACTION_BACK
 *  6. 拦截方式记录：OperationLog.detail 标注 KEYWORD / COUNTDOWN / ICON_CORNER / BACK_FALLBACK
 *  7. 配置项（DataStore）：图标启发式开关、返回兜底开关、开屏窗口时长、额外忽略包名
 *
 * 本版本（第二轮优化）在此基础上又修复/改进：
 *  a. 单字符关闭符 × / x 由「包含匹配」改为「整段相等匹配」，杜绝 "next"/"exit"/"explore" 等英文单词误判
 *  b. 拦截方式 method 真正写入 OperationLog.detail（修复原版声称记录但实际写死文案的缺陷）
 *  c. getAppName 移入后台协程并做进程内缓存，避免无障碍回调主线程的重复 IPC
 *  d. backFallbackUsed / lastTraverseTime 纳入清理，修复 map 无界增长的泄漏
 *  e. 增加同包遍历节流，降低 TYPE_WINDOW_CONTENT_CHANGED 风暴下的节点树遍历开销
 *
 * 热路径读 [config]（@Volatile），由 [onServiceConnected] 启动的协程从 DataStore 收集更新。
 */
@AndroidEntryPoint
class AdSkipAccessibilityService : AccessibilityService() {

    @Inject
    lateinit var adSkipLogDao: AdSkipLogDao

    @Inject
    lateinit var logRepository: LogRepository

    @Inject
    lateinit var dataStore: DataStore<Preferences>

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    // —— 配置（@Volatile，单写多读）——
    @Volatile
    private var config: AdSkipConfig = AdSkipConfig()

    // —— 点击去抖（防止同一广告被连续点击多次）——
    private val lastClickTime = mutableMapOf<String, Long>()
    private val DEBOUNCE_MS = 500L

    // —— 遍历节流（降低 content changed 风暴下的开销）——
    private val lastTraverseTime = mutableMapOf<String, Long>()
    private val TRAVERSE_DEBOUNCE_MS = 300L

    // —— 应用名缓存（避免每次命中都走 PackageManager IPC）——
    private val appNameCache = ConcurrentHashMap<String, String>()

    // —— 多字符关键词（contains 匹配，忽略大小写）——
    // 注意：单字符 × / x 不在此列，需整段相等才命中，见 matchesSkipText()
    private val skipKeywords = listOf(
        "跳过", "跳过广告", "跳过此广告", "跳过片头", "关闭广告", "关闭弹窗", "关闭",
        "skip", "skip ad", "skip ads", "close", "close ad", "dismiss"
    )

    // —— 倒计时正则（扩展）——
    private val countdownPatterns = listOf(
        Regex("\\d+\\s*[sS秒]"),
        Regex("\\d+\\s*秒后"),
        Regex("(?i)跳过\\s*\\d+"),
        Regex("(?i)skip\\s*\\d+"),
        Regex("(?i)广告\\s*\\d+")
    )

    // —— 固定忽略的包名前缀（系统 UI / 输入法 / 自身）；用户追加的在 config.extraIgnoredPackages ——
    private val ignorePrefixes = listOf(
        "com.android.systemui",
        "com.android.inputmethod",
        "com.privacyguard"
    )

    // —— 应用切换记录（开屏窗口判定用）——
    private val appLaunchTime = mutableMapOf<String, Long>()
    private var lastForegroundPackage: String? = null

    // —— 返回手势兜底（固定策略，非用户可配）——
    private val BACK_WINDOW_MIN_MS = 1_500L   // 启动后 1.5s 内不兜底（避免误关启动页）
    private val BACK_WINDOW_MAX_MS = 5_000L   // 启动后 5s 后不兜底（避免误关主界面）
    private val BACK_DEBOUNCE_MS = 1_500L
    private val lastBackTime = mutableMapOf<String, Long>()
    private val backFallbackUsed = mutableMapOf<String, Long>() // pkg -> 本次 launch 已兜底标记

    // —— 屏幕尺寸（角落启发式用）——
    private var displayWidth = 0
    private var displayHeight = 0

    override fun onServiceConnected() {
        super.onServiceConnected()
        updateDisplaySize()
        // 从 DataStore 收集配置到内存，热路径同步读
        serviceScope.launch {
            dataStore.adSkipConfigFlow.collect { config = it }
        }
        Log.d(TAG, "广告跳过服务已连接（增强模式），等待开屏广告…")
    }

    private fun updateDisplaySize() {
        val m = resources.displayMetrics
        displayWidth = m.widthPixels
        displayHeight = m.heightPixels
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val ev = event ?: return
        if (ev.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED &&
            ev.eventType != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
        ) return

        val pkg = ev.packageName?.toString()?.takeIf { it.isNotBlank() } ?: return
        if (ignorePrefixes.any { pkg == it || pkg.startsWith("$it.") }) return
        if (pkg in config.extraIgnoredPackages) return
        if (pkg == applicationContext.packageName) return

        val now = System.currentTimeMillis()

        // 包名变化视为一次启动，记录开屏起点；同包内 Activity 切换不更新
        if (ev.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED && lastForegroundPackage != pkg) {
            appLaunchTime[pkg] = now
            backFallbackUsed.remove(pkg)
            lastForegroundPackage = pkg
            cleanupStaleLaunches(now)
        }

        val launchTime = appLaunchTime[pkg] ?: return
        if (now - launchTime > config.splashWindowMs) return  // 已过开屏窗口，跳过

        // 点击去抖：同包短时间内只处理一次，避免同一广告被反复点击
        if (now - (lastClickTime[pkg] ?: 0L) < DEBOUNCE_MS) return

        // 遍历节流：content changed 事件非常高频，限制最小遍历间隔
        if (now - (lastTraverseTime[pkg] ?: 0L) < TRAVERSE_DEBOUNCE_MS) return
        lastTraverseTime[pkg] = now

        val root = rootInActiveWindow ?: return
        try {
            val hit = findAndClickSkipButton(root, pkg, now)
            if (!hit && config.enableBackFallback && shouldBackFallback(pkg, launchTime, now)) {
                performBackFallback(pkg, now)
            }
        } catch (e: Exception) {
            Log.e(TAG, "跳过检测异常: ${e.message}")
        } finally {
            try { root.recycle() } catch (_: Exception) {}
        }
    }

    private fun shouldBackFallback(pkg: String, launchTime: Long, now: Long): Boolean {
        if (backFallbackUsed[pkg] != null) return false // 本次启动已兜底过
        val sinceLaunch = now - launchTime
        if (sinceLaunch < BACK_WINDOW_MIN_MS || sinceLaunch > BACK_WINDOW_MAX_MS) return false
        return now - (lastBackTime[pkg] ?: 0L) >= BACK_DEBOUNCE_MS
    }

    /**
     * 判断节点文本/描述是否命中「跳过」类关键词。
     *
     * 单字符关闭符（× / x / X）必须整段相等才命中，避免 "next"/"exit"/"explore" 等
     * 含字母 x 的英文单词被误判为跳过按钮；多字符关键词仍采用包含匹配（忽略大小写）。
     */
    private fun matchesSkipText(text: String, desc: String): Boolean {
        // 单字符关闭符：trim 后整段等于 × 或 x/X
        val singleCharClose = text == "×" || text.equals("x", ignoreCase = true) ||
                desc == "×" || desc.equals("x", ignoreCase = true)
        if (singleCharClose) return true
        // 多字符关键词：包含匹配
        return skipKeywords.any { k ->
            text.contains(k, ignoreCase = true) || desc.contains(k, ignoreCase = true)
        }
    }

    /**
     * 递归查找并点击跳过按钮。返回 true 表示命中并已点击。
     */
    private fun findAndClickSkipButton(node: AccessibilityNodeInfo?, pkg: String, now: Long): Boolean {
        val n = node ?: return false

        if (!n.isVisibleToUser) {
            return (0 until n.childCount).any { findAndClickSkipButton(n.getChild(it), pkg, now) }
        }

        val text = n.text?.toString()?.trim().orEmpty()
        val desc = n.contentDescription?.toString()?.trim().orEmpty()

        val matchedKeyword = matchesSkipText(text, desc)
        val matchedCountdown = countdownPatterns.any { p ->
            p.containsMatchIn(text) || p.containsMatchIn(desc)
        }
        // 关键词/倒计时未命中且开关开启时，尝试角落图标启发式
        val matchedCorner = !matchedKeyword && !matchedCountdown &&
                config.enableIconHeuristic && isCornerSkipButton(n)

        if (matchedKeyword || matchedCountdown || matchedCorner) {
            val target = if (n.isClickable) n else n.parent?.takeIf { it.isClickable }
            if (target != null) {
                val method = when {
                    matchedKeyword -> "KEYWORD"
                    matchedCountdown -> "COUNTDOWN"
                    else -> "ICON_CORNER"
                }
                performSkipClick(target, pkg, now, method, text.ifEmpty { desc })
                return true
            }
        }

        return (0 until n.childCount).any { findAndClickSkipButton(n.getChild(it), pkg, now) }
    }

    /**
     * 角落图标式跳过按钮启发式：
     * 右上或右下角 + 小尺寸 + 图片/按钮类节点 + 可点击（自身或父）。
     * 仅在 [findAndClickSkipButton] 中关键词/倒计时未命中时作为补充，降低误报。
     */
    private fun isCornerSkipButton(node: AccessibilityNodeInfo): Boolean {
        if (displayWidth == 0 || displayHeight == 0) updateDisplaySize()
        val w = displayWidth.toFloat()
        val h = displayHeight.toFloat()
        if (w == 0f || h == 0f) return false

        val rect = Rect()
        node.getBoundsInScreen(rect)
        if (rect.width() <= 0 || rect.height() <= 0) return false

        // 尺寸：跳过按钮通常不大
        if (rect.width() > 0.25f * w || rect.height() > 0.15f * h) return false

        // 位置：靠近右边 +（靠近上 或 靠近下）
        val nearRight = (w - rect.right) <= 0.30f * w
        val nearTop = rect.top <= 0.25f * h
        val nearBottom = (h - rect.bottom) <= 0.25f * h
        if (!nearRight || (!nearTop && !nearBottom)) return false

        // 类型：图片/按钮
        val cls = node.className?.toString()?.lowercase().orEmpty()
        val isButtonType = cls.contains("image") || cls.contains("button") || cls == "android.view.view"
        if (!isButtonType) return false

        // 可点击（自身或父）
        return node.isClickable || node.parent?.isClickable == true
    }

    private fun performSkipClick(
        node: AccessibilityNodeInfo, pkg: String, now: Long, method: String, label: String
    ) {
        if (!node.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return
        lastClickTime[pkg] = now
        Log.d(TAG, "跳过广告[$method]: $pkg (节点: $label)")
        serviceScope.launch {
            val appName = getAppName(pkg)
            val detail = detailFor(method, label)
            logRepository.insertLog(OperationLog(0, pkg, appName, "SKIP_AD", detail, now))
            adSkipLogDao.insert(AdSkipLog(0, pkg, appName, now, ESTIMATED_SAVE_SEC))
        }
    }

    private fun performBackFallback(pkg: String, now: Long) {
        if (!performGlobalAction(GLOBAL_ACTION_BACK)) return
        lastBackTime[pkg] = now
        backFallbackUsed[pkg] = now // 本次启动只兜底一次
        Log.d(TAG, "返回手势兜底: $pkg")
        serviceScope.launch {
            val appName = getAppName(pkg)
            logRepository.insertLog(
                OperationLog(0, pkg, appName, "SKIP_AD", detailFor("BACK_FALLBACK", ""), now)
            )
            adSkipLogDao.insert(AdSkipLog(0, pkg, appName, now, ESTIMATED_SAVE_SEC))
        }
    }

    /** 拦截方式 → 可读日志文案（同时体现命中的 method 语义，便于日志页追溯）。 */
    private fun detailFor(method: String, label: String): String = when (method) {
        "KEYWORD" -> if (label.isBlank()) "跳过开屏广告（关键词命中）" else "跳过开屏广告（关键词：$label）"
        "COUNTDOWN" -> if (label.isBlank()) "跳过开屏广告（倒计时命中）" else "跳过开屏广告（倒计时：$label）"
        "ICON_CORNER" -> "跳过开屏广告（图标式按钮识别）"
        "BACK_FALLBACK" -> "未发现跳过按钮，执行返回手势兜底"
        else -> "跳过开屏广告"
    }

    /** 取应用名：先查进程内缓存，未命中再走 PackageManager，并回填缓存。 */
    private fun getAppName(pkg: String): String {
        appNameCache[pkg]?.let { return it }
        return try {
            val info = packageManager.getApplicationInfo(pkg, 0)
            val name = packageManager.getApplicationLabel(info).toString()
            appNameCache[pkg] = name
            name
        } catch (e: PackageManager.NameNotFoundException) {
            pkg
        }
    }

    /** 清理 30s 前的陈旧记录，避免 map 无限增长。 */
    private fun cleanupStaleLaunches(now: Long) {
        val expiry = now - 30_000L
        appLaunchTime.entries.removeAll { it.value < expiry }
        lastClickTime.entries.removeAll { it.value < expiry }
        lastTraverseTime.entries.removeAll { it.value < expiry }
        lastBackTime.entries.removeAll { it.value < expiry }
        backFallbackUsed.entries.removeAll { it.value < expiry }
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
        Log.d(TAG, "服务已销毁")
    }

    companion object {
        private const val TAG = "AdSkipService"
        private const val ESTIMATED_SAVE_SEC = 5
    }
}

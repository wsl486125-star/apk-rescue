package com.privacyguard.service

import android.accessibilityservice.AccessibilityService
import android.content.pm.PackageManager
import android.graphics.Rect
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.privacyguard.util.AdSkipLogStore

/**
 * 开屏广告拦截服务（增强版）。
 *
 * 第一版为「无 Hilt / 无 Room / 无 DataStore 配置」的独立实现：
 * 用默认配置（图标启发式开、返回兜底开、开屏窗口 8s），日志走 Logcat，
 * 核心检测/点击逻辑与 enhanced/ 目录的增强版一致。
 * 后续接回 DataStore 配置与 Room 落库即可升级。
 */
class AdSkipAccessibilityService : AccessibilityService() {

    // —— 点击去抖 ——
    private val lastClickTime = mutableMapOf<String, Long>()
    private val DEBOUNCE_MS = 500L

    // —— 遍历节流 ——
    private val lastTraverseTime = mutableMapOf<String, Long>()
    private val TRAVERSE_DEBOUNCE_MS = 300L

    // —— 多字符关键词（单字符 × / x 走 matchesSkipText 整段匹配）——
    private val skipKeywords = listOf(
        "跳过", "跳过广告", "跳过此广告", "跳过片头", "关闭广告", "关闭弹窗", "关闭",
        "skip", "skip ad", "skip ads", "close", "close ad", "dismiss"
    )

    // —— 倒计时正则 ——
    private val countdownPatterns = listOf(
        Regex("\\d+\\s*[sS秒]"),
        Regex("\\d+\\s*秒后"),
        Regex("(?i)跳过\\s*\\d+"),
        Regex("(?i)skip\\s*\\d+"),
        Regex("(?i)广告\\s*\\d+")
    )

    // —— 固定忽略包名 ——
    private val ignorePrefixes = listOf(
        "com.android.systemui",
        "com.android.inputmethod",
        "com.privacyguard"
    )

    // —— 开屏窗口判定 ——
    private val appLaunchTime = mutableMapOf<String, Long>()
    private var lastForegroundPackage: String? = null
    private val SPLASH_WINDOW_MS = 8_000L

    // —— 返回兜底 ——
    private val BACK_WINDOW_MIN_MS = 1_500L
    private val BACK_WINDOW_MAX_MS = 5_000L
    private val BACK_DEBOUNCE_MS = 1_500L
    private val lastBackTime = mutableMapOf<String, Long>()
    private val backFallbackUsed = mutableMapOf<String, Long>()

    // —— 屏幕尺寸 ——
    private var displayWidth = 0
    private var displayHeight = 0

    override fun onServiceConnected() {
        super.onServiceConnected()
        updateDisplaySize()
        Log.d(TAG, "广告跳过服务已连接（增强模式），等待开屏广告…")
    }

    private fun updateDisplaySize() {
        val m = resources.displayMetrics
        displayWidth = m.widthPixels
        displayHeight = m.heightPixels
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val ev = event ?: return
        if (ev.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val pkg = ev.packageName?.toString()?.takeIf { it.isNotBlank() } ?: return
        if (ignorePrefixes.any { pkg == it || pkg.startsWith("$it.") }) return
        if (pkg == applicationContext.packageName) return

        val now = System.currentTimeMillis()

        if (lastForegroundPackage != pkg) {
            appLaunchTime[pkg] = now
            backFallbackUsed.remove(pkg)
            lastForegroundPackage = pkg
            cleanupStaleLaunches(now)
        }

        val launchTime = appLaunchTime[pkg] ?: return
        if (now - launchTime > SPLASH_WINDOW_MS) return

        if (now - (lastClickTime[pkg] ?: 0L) < DEBOUNCE_MS) return
        if (now - (lastTraverseTime[pkg] ?: 0L) < TRAVERSE_DEBOUNCE_MS) return
        lastTraverseTime[pkg] = now

        val root = rootInActiveWindow ?: return
        try {
            val hit = findAndClickSkipButton(root, pkg, now)
            if (!hit && shouldBackFallback(pkg, launchTime, now)) {
                performBackFallback(pkg, now)
            }
        } catch (e: Exception) {
            Log.e(TAG, "跳过检测异常: ${e.message}")
        } finally {
            try { root.recycle() } catch (_: Exception) {}
        }
    }

    private fun shouldBackFallback(pkg: String, launchTime: Long, now: Long): Boolean {
        if (backFallbackUsed[pkg] != null) return false
        val sinceLaunch = now - launchTime
        if (sinceLaunch < BACK_WINDOW_MIN_MS || sinceLaunch > BACK_WINDOW_MAX_MS) return false
        return now - (lastBackTime[pkg] ?: 0L) >= BACK_DEBOUNCE_MS
    }

    private fun matchesSkipText(text: String, desc: String): Boolean {
        val singleCharClose =
            text == "×" || text.equals("x", ignoreCase = true) ||
                desc == "×" || desc.equals("x", ignoreCase = true)
        if (singleCharClose) return true
        return skipKeywords.any { k ->
            text.contains(k, ignoreCase = true) || desc.contains(k, ignoreCase = true)
        }
    }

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
        val matchedCorner = !matchedKeyword && !matchedCountdown && isCornerSkipButton(n)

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

    private fun isCornerSkipButton(node: AccessibilityNodeInfo): Boolean {
        if (displayWidth == 0 || displayHeight == 0) updateDisplaySize()
        val w = displayWidth.toFloat()
        val h = displayHeight.toFloat()
        if (w == 0f || h == 0f) return false

        val rect = Rect()
        node.getBoundsInScreen(rect)
        if (rect.width() <= 0 || rect.height() <= 0) return false
        if (rect.width() > 0.25f * w || rect.height() > 0.15f * h) return false

        val nearRight = (w - rect.right) <= 0.30f * w
        val nearTop = rect.top <= 0.25f * h
        val nearBottom = (h - rect.bottom) <= 0.25f * h
        if (!nearRight || (!nearTop && !nearBottom)) return false

        val cls = node.className?.toString()?.lowercase().orEmpty()
        val isButtonType = cls.contains("image") || cls.contains("button") || cls == "android.view.view"
        if (!isButtonType) return false

        return node.isClickable || node.parent?.isClickable == true
    }

    private fun performSkipClick(
        node: AccessibilityNodeInfo, pkg: String, now: Long, method: String, label: String
    ) {
        if (!node.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return
        lastClickTime[pkg] = now
        Log.d(TAG, "跳过广告[$method]: $pkg (节点: $label)")
        AdSkipLogStore.record(applicationContext, pkg, getAppName(pkg), 5)
    }

    private fun performBackFallback(pkg: String, now: Long) {
        if (!performGlobalAction(GLOBAL_ACTION_BACK)) return
        lastBackTime[pkg] = now
        backFallbackUsed[pkg] = now
        Log.d(TAG, "返回手势兜底: $pkg")
        AdSkipLogStore.record(applicationContext, pkg, getAppName(pkg), 5)
    }

    private fun getAppName(pkg: String): String = try {
        val info = packageManager.getApplicationInfo(pkg, 0)
        packageManager.getApplicationLabel(info).toString()
    } catch (_: PackageManager.NameNotFoundException) {
        pkg
    }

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
        Log.d(TAG, "服务已销毁")
    }

    companion object {
        private const val TAG = "AdSkipService"
    }
}

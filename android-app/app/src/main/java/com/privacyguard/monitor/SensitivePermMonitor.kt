package com.privacyguard.monitor

import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.os.SystemClock
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.PermCallEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 敏感权限调用监测器（AppOps 快照 diff，非 Root 的通用方案）。
 *
 * 原理：无 Root 无法收到系统级「某应用正在用某权限」的实时回调，
 * 只能轮询 AppOps 中各敏感 op 的「最近访问时间」，与上次快照对比，
 * 时间变新即为一次新的权限调用。轮询间隔由上层控制（活跃约 1s，静止约 8s）。
 *
 * 注意：Android 9+ 对 AppOps 隐藏 API 有限制，部分机型查询结果可能为空；
 * 因此提供演示模式兜底，保证 UI 可验证。
 */
class SensitivePermMonitor(private val context: Context) {

    private val appOps: AppOpsManager =
        context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager

    private val targetOps = listOf(
        "android:camera",
        "android:record_audio",
        "android:fine_location",
        "android:coarse_location",
        "android:read_contacts",
        "android:read_sms",
        "android:read_call_log",
        "android:call_phone",
        "android:send_sms",
        "android:body_sensors",
        "android:read_calendar",
        "android:write_calendar",
    )

    private var lastSnapshot: Map<String, Map<String, Long>> = emptyMap()
    private var isFirstCheck = true

    /** 执行一次检测：返回自上次检测以来新发生的权限调用。 */
    suspend fun checkOnce(): List<PermCallEvent> = withContext(Dispatchers.IO) {
        val snapshot = queryAppOpsSnapshot()
        val events = if (isFirstCheck) {
            emptyList()
        } else {
            diffSnapshots(lastSnapshot, snapshot)
        }
        lastSnapshot = snapshot
        isFirstCheck = false
        events
    }

    fun resetSnapshot() {
        lastSnapshot = emptyMap()
        isFirstCheck = true
    }

    /** 当前前台应用包名（依赖「使用情况访问」权限，未授权时返回 null）。 */
    fun currentForegroundPackage(): String? {
        return try {
            val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
            val now = System.currentTimeMillis()
            val stats = usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY, now - 60_000L, now)
            stats?.maxByOrNull { it.lastTimeUsed }?.packageName
        } catch (_: Exception) {
            null
        }
    }

    /** 生成一条演示事件（当系统限制 AppOps 查询时用于验证 UI）。 */
    fun generateDemoEvent(apps: List<AppInfo>): PermCallEvent {
        val candidates = apps.filter { it.dangerousPermissions.isNotEmpty() }
        val app = if (candidates.isNotEmpty()) candidates.random() else apps.randomOrNull()
        val op = targetOps.random()
        val now = System.currentTimeMillis()
        return PermCallEvent(
            packageName = app?.packageName ?: "com.example.demo",
            appName = app?.appName ?: "演示应用",
            opStr = op,
            permission = opToPermission(op),
            permissionLabel = opStrToLabel(op),
            timestamp = now,
            callTime = now,
            callType = "演示",
        )
    }

    /** AppOps 快照：包名 -> (op -> 最近访问时间)。查询失败返回空 Map。 */
    private fun queryAppOpsSnapshot(): Map<String, Map<String, Long>> {
        val result = HashMap<String, MutableMap<String, Long>>()
        try {
            val method = AppOpsManager::class.java.getMethod(
                "getPackagesForOps",
                Array<String>::class.java,
            )
            val packages = method.invoke(appOps, targetOps.toTypedArray()) as? List<*> ?: return result
            for (pkgObj in packages) {
                if (pkgObj == null) continue
                val pkgClass = pkgObj.javaClass
                val pkgName = pkgClass.getMethod("getPackageName").invoke(pkgObj) as? String ?: continue
                val ops = pkgClass.getMethod("getOps").invoke(pkgObj) as? List<*> ?: continue
                val opMap = result.getOrPut(pkgName) { HashMap() }
                for (opObj in ops) {
                    if (opObj == null) continue
                    val opClass = opObj.javaClass
                    val opName = opClass.getMethod("getOp").invoke(opObj) as? String ?: continue
                    val lastAccess = try {
                        opClass.getMethod("getLastAccessTime", Long::class.javaPrimitiveType)
                            .invoke(opObj, SystemClock.elapsedRealtime()) as? Long ?: 0L
                    } catch (_: Exception) {
                        0L
                    }
                    if (lastAccess > 0L) opMap[opName] = lastAccess
                }
            }
        } catch (_: Exception) {
            // 隐藏 API 被系统拦截或设备不支持，静默降级
        }
        return result
    }

    private fun diffSnapshots(
        prev: Map<String, Map<String, Long>>,
        curr: Map<String, Map<String, Long>>,
    ): List<PermCallEvent> {
        val events = mutableListOf<PermCallEvent>()
        for ((pkg, ops) in curr) {
            val prevOps = prev[pkg] ?: emptyMap()
            for ((op, time) in ops) {
                val prevTime = prevOps[op] ?: 0L
                if (time > prevTime) {
                    events.add(
                        PermCallEvent(
                            packageName = pkg,
                            appName = getAppName(pkg),
                            opStr = op,
                            permission = opToPermission(op),
                            permissionLabel = opStrToLabel(op),
                            timestamp = System.currentTimeMillis(),
                            callTime = time,
                            callType = "实时检测",
                        )
                    )
                }
            }
        }
        return events.sortedByDescending { it.timestamp }
    }

    private fun getAppName(pkg: String): String = try {
        val info = context.packageManager.getApplicationInfo(pkg, 0)
        context.packageManager.getApplicationLabel(info).toString()
    } catch (_: Exception) {
        pkg
    }

    private fun opStrToLabel(opStr: String): String = when (opStr) {
        "android:camera" -> "摄像头"
        "android:record_audio" -> "麦克风"
        "android:fine_location" -> "精确定位"
        "android:coarse_location" -> "模糊定位"
        "android:read_contacts" -> "读取联系人"
        "android:read_sms" -> "读取短信"
        "android:read_call_log" -> "读取通话记录"
        "android:call_phone" -> "拨打电话"
        "android:send_sms" -> "发送短信"
        "android:body_sensors" -> "身体传感器"
        "android:read_calendar" -> "读取日历"
        "android:write_calendar" -> "写入日历"
        else -> opStr
    }

    private fun opToPermission(opStr: String): String = when (opStr) {
        "android:camera" -> "android.permission.CAMERA"
        "android:record_audio" -> "android.permission.RECORD_AUDIO"
        "android:fine_location" -> "android.permission.ACCESS_FINE_LOCATION"
        "android:coarse_location" -> "android.permission.ACCESS_COARSE_LOCATION"
        "android:read_contacts" -> "android.permission.READ_CONTACTS"
        "android:read_sms" -> "android.permission.READ_SMS"
        "android:read_call_log" -> "android.permission.READ_CALL_LOG"
        "android:call_phone" -> "android.permission.CALL_PHONE"
        "android:send_sms" -> "android.permission.SEND_SMS"
        "android:body_sensors" -> "android.permission.BODY_SENSORS"
        "android:read_calendar" -> "android.permission.READ_CALENDAR"
        "android:write_calendar" -> "android.permission.WRITE_CALENDAR"
        else -> opStr
    }
}

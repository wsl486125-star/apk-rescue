package com.privacyguard.util

import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.os.Process
import com.privacyguard.data.model.AppUsageStat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** 使用时长统计：读取 UsageStatsManager。 */
class UsageStatsRepository(private val context: Context) {

    /** 是否已授予「使用情况访问」权限。 */
    fun hasPermission(): Boolean = try {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
        val mode = appOps.checkOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName,
        )
        mode == AppOpsManager.MODE_ALLOWED
    } catch (_: Exception) {
        false
    }

    /** 查询指定时间段内各应用的前台使用时长，按时长降序。 */
    suspend fun getUsageStats(startTime: Long, endTime: Long): List<AppUsageStat> =
        withContext(Dispatchers.IO) {
            val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
            val stats = usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY, startTime, endTime)
                ?: emptyList()
            stats.filter { it.totalTimeInForeground > 0 }
                .map { s ->
                    AppUsageStat(
                        packageName = s.packageName,
                        appName = getAppName(s.packageName),
                        totalForegroundTime = s.totalTimeInForeground,
                    )
                }
                .sortedByDescending { it.totalForegroundTime }
        }

    private fun getAppName(pkg: String): String = try {
        val info = context.packageManager.getApplicationInfo(pkg, 0)
        context.packageManager.getApplicationLabel(info).toString()
    } catch (_: Exception) {
        pkg
    }
}

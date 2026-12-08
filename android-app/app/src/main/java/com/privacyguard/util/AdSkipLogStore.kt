package com.privacyguard.util

import android.content.Context
import com.privacyguard.data.model.AdSkipLog

/**
 * 广告跳过记录存储（第一版用 SharedPreferences，不引入 Room）。
 *
 * 字段：总跳过次数、累计节省秒数、最近记录列表（最多 100 条）。
 */
object AdSkipLogStore {

    private const val PREFS = "ad_skip_logs"
    private const val KEY_TOTAL = "total_skips"
    private const val KEY_SAVED = "total_time_saved"
    private const val KEY_LOGS = "recent_logs"
    private const val MAX_LOGS = 100

    /** 记录一次广告跳过。 */
    fun record(context: Context, appPackage: String, appName: String, timeSavedSeconds: Int) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val total = prefs.getInt(KEY_TOTAL, 0) + 1
        val saved = prefs.getInt(KEY_SAVED, 0) + timeSavedSeconds
        val now = System.currentTimeMillis()

        val entry = listOf(appPackage, appName, now.toString(), timeSavedSeconds.toString())
            .joinToString("\u0001")
        val old = prefs.getString(KEY_LOGS, "").orEmpty()
        val logs = (listOf(entry) + old.split("\n").filter { it.isNotBlank() })
            .take(MAX_LOGS)
            .joinToString("\n")

        prefs.edit()
            .putInt(KEY_TOTAL, total)
            .putInt(KEY_SAVED, saved)
            .putString(KEY_LOGS, logs)
            .apply()
    }

    fun getTotalSkips(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_TOTAL, 0)

    fun getTimeSavedSeconds(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_SAVED, 0)

    fun getLogs(context: Context): List<AdSkipLog> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_LOGS, "").orEmpty()
        return raw.split("\n")
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val parts = line.split("\u0001")
                if (parts.size < 4) return@mapNotNull null
                AdSkipLog(
                    appPackage = parts[0],
                    appName = parts[1],
                    skipTime = parts[2].toLongOrNull() ?: 0L,
                    timeSavedSeconds = parts[3].toIntOrNull() ?: 5,
                )
            }
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }
}

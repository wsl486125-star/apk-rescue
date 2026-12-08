package com.privacyguard.data.model

/** 应用使用时长统计。 */
data class AppUsageStat(
    val packageName: String,
    val appName: String,
    val totalForegroundTime: Long, // 前台使用时长（毫秒）
)

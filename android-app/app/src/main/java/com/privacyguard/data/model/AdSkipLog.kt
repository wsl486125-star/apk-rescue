package com.privacyguard.data.model

/** 广告跳过记录（第一版内存占位，不接 Room）。 */
data class AdSkipLog(
    val id: Long = 0,
    val appPackage: String,
    val appName: String,
    val skipTime: Long,
    val timeSavedSeconds: Int = 5,
)

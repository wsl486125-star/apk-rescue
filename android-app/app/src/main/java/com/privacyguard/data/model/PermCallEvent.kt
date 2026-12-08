package com.privacyguard.data.model

/** 敏感权限调用事件（第一版内存占位）。 */
data class PermCallEvent(
    val packageName: String,
    val appName: String,
    val opStr: String = "",
    val permission: String = "",
    val permissionLabel: String = "",
    val timestamp: Long = 0,
    val callTime: Long = 0,
    val callType: String = "",
)

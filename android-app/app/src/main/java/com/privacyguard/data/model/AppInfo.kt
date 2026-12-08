package com.privacyguard.data.model

/**
 * 应用扫描结果。
 *
 * 第一版（无 Room/Hilt）精简字段，去掉 Drawable icon（避免引入图片解码依赖）。
 * 后续接入完整 UI 时再补回 icon 字段。
 */
data class AppInfo(
    val packageName: String,
    val appName: String,
    val isSystemApp: Boolean = false,
    val requestedPermissions: List<String> = emptyList(),
    val dangerousPermissions: List<String> = emptyList(),
    val grantedDangerousPermissions: List<String> = emptyList(),
    val riskScore: Int = 0,
    val riskLevel: RiskLevel = RiskLevel.LOW,
)

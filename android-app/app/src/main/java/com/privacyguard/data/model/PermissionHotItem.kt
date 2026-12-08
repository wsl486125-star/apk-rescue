package com.privacyguard.data.model

/** 权限热度榜条目：某项危险权限被多少应用申请、被多少应用实际授权。 */
data class PermissionHotItem(
    val permission: String,
    val label: String,
    val requestCount: Int,
    val grantedCount: Int,
)

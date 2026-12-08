package com.privacyguard.util

import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.PermissionHotItem
import com.privacyguard.data.model.RiskLevel

/**
 * 风险评分器（增强版）。
 *
 * 评分维度：
 *  1. 数量维度：危险权限数 × 8，封顶 48
 *  2. 高危单项加权：摄像头/麦克风/定位/短信 各 +10，联系人 +8
 *  3. 组合惩罚：摄像头+麦克风+精确定位「三件套」+15；短信+联系人+通话记录 +12
 *  4. 类别-权限不匹配：工具/游戏/其他类持有强隐私权限 +12
 *  5. 系统应用降权：-5
 */
object RiskCalculator {

    private const val PERM_BASE_POINT = 8
    private const val MAX_PERM_POINTS = 48
    private const val AUDIO_VISUAL_TRIPLE = 15
    private const val COMM_TRIPLE = 12
    private const val CATEGORY_MISMATCH = 12

    private val dangerPermissionMap = mapOf(
        "android.permission.CAMERA" to "摄像头",
        "android.permission.RECORD_AUDIO" to "麦克风",
        "android.permission.ACCESS_FINE_LOCATION" to "精确定位",
        "android.permission.ACCESS_COARSE_LOCATION" to "模糊定位",
        "android.permission.READ_CONTACTS" to "读取联系人",
        "android.permission.READ_SMS" to "读取短信",
        "android.permission.READ_CALL_LOG" to "读取通话记录",
        "android.permission.READ_EXTERNAL_STORAGE" to "读取存储",
        "android.permission.WRITE_EXTERNAL_STORAGE" to "写入存储",
        "android.permission.SEND_SMS" to "发送短信",
        "android.permission.CALL_PHONE" to "拨打电话",
        "android.permission.READ_CALENDAR" to "读取日历",
        "android.permission.BODY_SENSORS" to "身体传感器",
        "android.permission.GET_ACCOUNTS" to "获取账户信息",
        "android.permission.PROCESS_OUTGOING_CALLS" to "处理拨出电话",
    )

    /** 危险权限清单（用于从 requested 里筛出危险权限）。 */
    val dangerousPermissions = dangerPermissionMap.keys

    fun toChinese(permission: String): String =
        dangerPermissionMap[permission] ?: permission.substringAfterLast('.')

    fun calculateScore(appInfo: AppInfo): Int {
        val perms = appInfo.dangerousPermissions.toSet()

        var score = minOf(perms.size * PERM_BASE_POINT, MAX_PERM_POINTS)

        if ("android.permission.CAMERA" in perms) score += 10
        if ("android.permission.RECORD_AUDIO" in perms) score += 10
        if ("android.permission.ACCESS_FINE_LOCATION" in perms) score += 10
        if ("android.permission.READ_SMS" in perms) score += 10
        if ("android.permission.READ_CONTACTS" in perms) score += 8

        val hasAudioVisualTriple =
            "android.permission.CAMERA" in perms &&
                "android.permission.RECORD_AUDIO" in perms &&
                "android.permission.ACCESS_FINE_LOCATION" in perms
        if (hasAudioVisualTriple) score += AUDIO_VISUAL_TRIPLE

        val hasCommTriple =
            "android.permission.READ_SMS" in perms &&
                "android.permission.READ_CONTACTS" in perms &&
                "android.permission.READ_CALL_LOG" in perms
        if (hasCommTriple) score += COMM_TRIPLE

        val category = AppCategoryClassifier.classify(appInfo.packageName, appInfo.appName)
        if (category in categoryMismatchCategories && perms.any { it in strongPrivacyPermissions }) {
            score += CATEGORY_MISMATCH
        }

        if (appInfo.isSystemApp) score -= 5

        return score.coerceIn(0, 100)
    }

    fun getRiskLevel(score: Int): RiskLevel =
        when {
            score >= 70 -> RiskLevel.HIGH
            score >= 40 -> RiskLevel.MEDIUM
            else -> RiskLevel.LOW
        }

    fun calculateHealthScore(apps: List<AppInfo>): Int {
        if (apps.isEmpty()) return 100
        val avgRisk = apps.map { it.riskScore }.average()
        return (100.0 - avgRisk).toInt().coerceIn(0, 100)
    }

    fun getHealthLabel(healthScore: Int): String =
        when {
            healthScore >= 90 -> "非常安全"
            healthScore >= 70 -> "较为安全"
            healthScore >= 50 -> "存在风险"
            else -> "高度危险"
        }

    private val categoryMismatchCategories = setOf(
        AppCategory.TOOLS,
        AppCategory.GAME,
        AppCategory.OTHER,
    )

    private val strongPrivacyPermissions = setOf(
        "android.permission.READ_CONTACTS",
        "android.permission.READ_SMS",
        "android.permission.READ_CALL_LOG",
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.RECORD_AUDIO",
        "android.permission.CAMERA",
    )

    /** 权限热度榜：某项危险权限被多少应用申请、被多少应用实际授权。 */
    fun buildPermissionHotList(apps: List<AppInfo>): List<PermissionHotItem> {
        val requestCount = mutableMapOf<String, Int>()
        val grantedCount = mutableMapOf<String, Int>()
        for (app in apps) {
            for (perm in app.dangerousPermissions) {
                requestCount[perm] = (requestCount[perm] ?: 0) + 1
            }
            for (perm in app.grantedDangerousPermissions) {
                grantedCount[perm] = (grantedCount[perm] ?: 0) + 1
            }
        }
        return dangerousPermissions
            .mapNotNull { perm ->
                val count = requestCount[perm] ?: return@mapNotNull null
                PermissionHotItem(
                    permission = perm,
                    label = toChinese(perm),
                    requestCount = count,
                    grantedCount = grantedCount[perm] ?: 0,
                )
            }
            .sortedByDescending { it.requestCount }
    }

    /** 评分明细：解释一个应用为什么得到当前风险分。 */
    fun explainScore(appInfo: AppInfo): List<String> {
        val perms = appInfo.dangerousPermissions.toSet()
        val lines = mutableListOf<String>()

        val permPoints = minOf(perms.size * PERM_BASE_POINT, MAX_PERM_POINTS)
        if (permPoints > 0) lines.add("危险权限 ${perms.size} 项，基础分 +$permPoints")
        if ("android.permission.CAMERA" in perms) lines.add("摄像头权限 +10")
        if ("android.permission.RECORD_AUDIO" in perms) lines.add("麦克风权限 +10")
        if ("android.permission.ACCESS_FINE_LOCATION" in perms) lines.add("精确定位权限 +10")
        if ("android.permission.READ_SMS" in perms) lines.add("读取短信权限 +10")
        if ("android.permission.READ_CONTACTS" in perms) lines.add("读取联系人权限 +8")

        val hasAudioVisualTriple =
            "android.permission.CAMERA" in perms &&
                "android.permission.RECORD_AUDIO" in perms &&
                "android.permission.ACCESS_FINE_LOCATION" in perms
        if (hasAudioVisualTriple) lines.add("摄像头+麦克风+精确定位「三件套」+$AUDIO_VISUAL_TRIPLE")

        val hasCommTriple =
            "android.permission.READ_SMS" in perms &&
                "android.permission.READ_CONTACTS" in perms &&
                "android.permission.READ_CALL_LOG" in perms
        if (hasCommTriple) lines.add("短信+联系人+通话记录组合 +$COMM_TRIPLE")

        val category = AppCategoryClassifier.classify(appInfo.packageName, appInfo.appName)
        if (category in categoryMismatchCategories && perms.any { it in strongPrivacyPermissions }) {
            lines.add("类别与权限不匹配 +$CATEGORY_MISMATCH")
        }

        if (appInfo.isSystemApp) lines.add("系统应用降权 -5")

        if (lines.isEmpty()) lines.add("未发现危险权限")
        return lines
    }
}

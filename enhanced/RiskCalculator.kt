package com.privacyguard.util

import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.RiskLevel

/**
 * 风险评分器（升级版）。
 *
 * 相对原实现（危险权限数 × 8 + 摄像头/麦克风/定位/短信/联系人 逐个加分），
 * 本轮做了三处增强，让评分更能反映真实隐私风险：
 *
 *  1. 组合惩罚：摄像头 + 麦克风 + 精确定位「三件套」同时持有，说明具备隐蔽视听采集能力，
 *     额外惩罚；短信 + 联系人 + 通话记录同时持有，说明具备通讯数据窃取能力，额外惩罚。
 *  2. 类别感知：工具/系统类应用持有通讯录、短信、定位等强隐私权限时，属于「类别-权限不匹配」，
 *     比社交类应用持有同类权限更可疑，额外惩罚。
 *  3. 系统应用降权：预装系统应用本身受系统权限管控，风险略低于第三方应用，做小幅降权。
 *
 * 所有阈值均经 coerceIn(0, 100) 收敛，评分区间不变，仍沿用原有分档：
 *   >= 70 高危 / >= 40 中危 / 其余 低危。
 */
object RiskCalculator {

    private const val PERM_BASE_POINT = 8            // 每个危险权限的基础分
    private const val MAX_PERM_POINTS = 48           // 危险权限数量维度封顶
    private const val AUDIO_VISUAL_TRIPLE = 15       // 摄像头+麦克风+精确定位 组合惩罚
    private const val COMM_TRIPLE = 12               // 短信+联系人+通话记录 组合惩罚
    private const val CATEGORY_MISMATCH = 12         // 工具类持有强隐私权限 的类别惩罚

    // 危险权限 → 中文标签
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

    fun toChinese(permission: String): String =
        dangerPermissionMap[permission] ?: permission.substringAfterLast('.')

    fun isDangerous(protectionLevel: Int): Boolean = (protectionLevel and 1) != 0

    fun calculateScore(appInfo: AppInfo): Int {
        val perms = appInfo.dangerousPermissions.toSet()

        // 1) 数量维度
        var score = minOf(perms.size * PERM_BASE_POINT, MAX_PERM_POINTS)

        // 2) 高危单项加权
        if ("android.permission.CAMERA" in perms) score += 10
        if ("android.permission.RECORD_AUDIO" in perms) score += 10
        if ("android.permission.ACCESS_FINE_LOCATION" in perms) score += 10
        if ("android.permission.READ_SMS" in perms) score += 10
        if ("android.permission.READ_CONTACTS" in perms) score += 8

        // 3) 组合惩罚（威胁能力放大）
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

        // 4) 类别-权限不匹配惩罚（工具/系统类持有强隐私权限更可疑）
        val category = AppCategoryClassifier.classify(appInfo.packageName, appInfo.appName)
        if (category in categoryMismatchCategories) {
            val hasStrongPrivacyPerm = perms.any {
                it in strongPrivacyPermissions
            }
            if (hasStrongPrivacyPerm) score += CATEGORY_MISMATCH
        }

        // 5) 系统应用小幅降权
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

    // 这些类别的应用若持有强隐私权限，视为「类别-权限不匹配」
    private val categoryMismatchCategories = setOf(
        AppCategoryClassifier.AppCategory.TOOLS,
        AppCategoryClassifier.AppCategory.GAME,
        AppCategoryClassifier.AppCategory.OTHER,
    )

    // 与类别强相关的强隐私权限集合（工具类持有即可疑）
    private val strongPrivacyPermissions = setOf(
        "android.permission.READ_CONTACTS",
        "android.permission.READ_SMS",
        "android.permission.READ_CALL_LOG",
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.RECORD_AUDIO",
        "android.permission.CAMERA",
    )
}

package com.privacyguard.util

import android.os.Build
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.RiskLevel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** 隐私报告生成器：基于扫描结果生成可分享的文本报告。 */
object PrivacyReportGenerator {

    fun generateReportText(apps: List<AppInfo>): String {
        val health = RiskCalculator.calculateHealthScore(apps)
        val high = apps.filter { it.riskLevel == RiskLevel.HIGH }
        val medium = apps.filter { it.riskLevel == RiskLevel.MEDIUM }
        val low = apps.filter { it.riskLevel == RiskLevel.LOW }
        val grantedCount = apps.count { it.grantedDangerousPermissions.isNotEmpty() }
        val hot = RiskCalculator.buildPermissionHotList(apps)

        val line = "=".repeat(40)
        val sb = StringBuilder()

        sb.appendLine(line)
        sb.appendLine("        手机隐私安全报告")
        sb.appendLine(line)
        sb.appendLine("生成时间：${SimpleDateFormat("yyyy年MM月dd日 HH:mm", Locale.CHINA).format(Date())}")
        sb.appendLine("设备：${Build.BRAND} ${Build.MODEL}")
        sb.appendLine("系统：Android ${Build.VERSION.RELEASE}")
        sb.appendLine()
        sb.appendLine("【报告摘要】")
        sb.appendLine("本次共扫描 ${apps.size} 个应用，发现 ${high.size} 个高危应用，")
        sb.appendLine("整体隐私健康分为 $health 分。")
        sb.appendLine()
        sb.appendLine(line)
        sb.appendLine("一、整体评分概览")
        sb.appendLine(line)
        sb.appendLine("隐私健康分：$health / 100")
        sb.appendLine("安全评级：${RiskCalculator.getHealthLabel(health)}")
        sb.appendLine("高危应用：${high.size} 个")
        sb.appendLine("中危应用：${medium.size} 个")
        sb.appendLine("低危应用：${low.size} 个")
        sb.appendLine("已授权敏感权限的应用：$grantedCount 个")
        sb.appendLine()
        sb.appendLine(line)
        sb.appendLine("二、重点关注应用")
        sb.appendLine(line)
        if (high.isEmpty()) {
            sb.appendLine("未发现高危应用，请继续保持。")
        } else {
            high.take(10).forEach { app ->
                sb.appendLine()
                sb.appendLine("▶ ${app.appName}")
                sb.appendLine("  风险评分：${app.riskScore} 分")
                sb.appendLine("  危险权限：${app.dangerousPermissions.joinToString("、") { RiskCalculator.toChinese(it) }}")
            }
        }
        sb.appendLine()
        sb.appendLine(line)
        sb.appendLine("三、危险权限申请情况")
        sb.appendLine(line)
        if (hot.isEmpty()) {
            sb.appendLine("未发现危险权限申请。")
        } else {
            hot.take(8).forEach { item ->
                sb.appendLine("${item.label}：被 ${item.requestCount} 个应用申请")
            }
        }
        sb.appendLine()
        sb.appendLine(line)
        sb.appendLine("四、安全建议")
        sb.appendLine(line)
        if (high.isNotEmpty()) {
            sb.appendLine("1. 建议检查高危应用的权限设置，关闭不必要权限")
            sb.appendLine("2. 定期扫描权限变化，关注新增高危应用")
            sb.appendLine("3. 不常用的应用及时卸载，减少隐私暴露面")
        } else {
            sb.appendLine("1. 保持当前良好的权限使用习惯")
            sb.appendLine("2. 安装新应用时留意权限申请说明")
        }
        sb.appendLine()
        sb.appendLine(line)
        sb.appendLine("报告由「隐私防护管家」生成")
        sb.appendLine(line)

        return sb.toString()
    }
}

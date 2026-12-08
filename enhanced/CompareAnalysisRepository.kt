package com.privacyguard.data.repository

import com.privacyguard.data.model.AppCategoryGroup
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.CompareAnalysisResult
import com.privacyguard.data.model.CompareStats
import com.privacyguard.data.model.PermissionHotItem
import com.privacyguard.util.AppCategoryClassifier
import com.privacyguard.util.RiskCalculator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * 对比分析仓库（优化版）。
 *
 * 相对反编译可见的原实现，本轮修复一个真实数据 bug：
 *  - 权限热度百分比 percentage 原实现为 `100.0f * (list.size() / apps.size())`，
 *    两个 Int 相除先做整数除法，非全量持有该权限时恒得 0（3/10 → 0），
 *    导致「权限热度」百分比几乎永远显示 0%。
 *    已改为先转 Float 再除：`list.size().toFloat() / apps.size()`，正确得到 30%。
 */
@Singleton
class CompareAnalysisRepository @Inject constructor(
    private val appScanRepository: AppScanRepository,
) {
    suspend fun getAnalysisResult(): CompareAnalysisResult = withContext(Dispatchers.Default) {
        val scanResult = appScanRepository.getCachedScanResult()

        // 按类别分组，且只保留应用数 >= 2 的类别（与原始行为一致）
        val categoryGroups = scanResult
            .groupBy { AppCategoryClassifier.classify(it.packageName, it.appName) }
            .filterValues { it.size >= 2 }
            .map { (category, apps) ->
                val byPermCount = apps.sortedByDescending { it.dangerousPermissions.size }
                val byRiskScore = apps.sortedByDescending { it.riskScore }
                AppCategoryGroup(
                    category = category,
                    apps = byRiskScore,
                    avgDangerousPermCount = apps.map { it.dangerousPermissions.size }.average().toFloat(),
                    maxPermApp = byPermCount.first(),
                    minPermApp = byPermCount.last(),
                )
            }
            .sortedByDescending { it.avgDangerousPermCount }

        val permissionHotItems = buildPermissionHotItems(scanResult)

        val stats = if (categoryGroups.isNotEmpty()) {
            CompareStats(
                totalApps = scanResult.size,
                categoryCount = categoryGroups.size,
                mostDangerousCategory = categoryGroups.first(),
                safestCategory = categoryGroups.last(),
                mostRequestedPermission = permissionHotItems.firstOrNull()
                    ?: PermissionHotItem("", "", 0, emptyList(), 0f),
            )
        } else {
            null
        }

        CompareAnalysisResult(
            categoryGroups = categoryGroups,
            permissionHotItems = permissionHotItems,
            stats = stats,
            hasSufficientData = scanResult.size >= 5,
        )
    }

    private fun buildPermissionHotItems(apps: List<AppInfo>): List<PermissionHotItem> {
        val totalApps = apps.size
        if (totalApps == 0) return emptyList()

        val permToApps = linkedMapOf<String, MutableList<String>>()
        for (app in apps) {
            for (perm in app.dangerousPermissions) {
                permToApps.getOrPut(perm) { mutableListOf() }.add(app.appName)
            }
        }

        return permToApps.entries
            .sortedByDescending { it.value.size }
            .take(10)
            .map { (perm, appNames) ->
                PermissionHotItem(
                    permissionLabel = RiskCalculator.toChinese(perm),
                    permissionName = perm,
                    appCount = appNames.size,
                    appNames = appNames.take(5),
                    // 修复点：先转 Float 再做除法，避免整数除法导致百分比恒为 0
                    percentage = 100f * appNames.size.toFloat() / totalApps.toFloat(),
                )
            }
    }
}

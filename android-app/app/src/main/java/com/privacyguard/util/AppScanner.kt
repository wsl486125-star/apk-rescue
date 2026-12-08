package com.privacyguard.util

import android.content.Context
import android.content.pm.PackageManager
import com.privacyguard.data.model.AppInfo

/**
 * 应用权限扫描器：读取 PackageManager 真实扫描已安装应用。
 *
 * 第二版新增：
 *  - 危险权限中「实际已授权」的权限（checkPermission）
 *  - 已授权敏感权限的应用列表
 */
class AppScanner(private val context: Context) {

    /** 扫描全部应用并按风险分降序返回，可选回传扫描进度。 */
    fun scanAllApps(onProgress: ((scanned: Int, total: Int) -> Unit)? = null): List<AppInfo> {
        val pm = context.packageManager
        val result = mutableListOf<AppInfo>()

        val installed = pm.getInstalledApplications(PackageManager.GET_META_DATA)
        val total = installed.size
        var scanned = 0
        for (appInfo in installed) {
            try {
                val pkgName = appInfo.packageName
                val appName = pm.getApplicationLabel(appInfo).toString()
                val isSystem = (appInfo.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0

                val requested = try {
                    val pkgInfo = pm.getPackageInfo(pkgName, PackageManager.GET_PERMISSIONS)
                    pkgInfo.requestedPermissions?.toList() ?: emptyList()
                } catch (_: Exception) {
                    emptyList()
                }

                val dangerous = requested.filter { it in RiskCalculator.dangerousPermissions }
                val granted = dangerous.filter { perm ->
                    try {
                        pm.checkPermission(perm, pkgName) == PackageManager.PERMISSION_GRANTED
                    } catch (_: Exception) {
                        false
                    }
                }

                val base = AppInfo(
                    packageName = pkgName,
                    appName = appName,
                    isSystemApp = isSystem,
                    requestedPermissions = requested,
                    dangerousPermissions = dangerous,
                    grantedDangerousPermissions = granted,
                )
                val score = RiskCalculator.calculateScore(base)
                val level = RiskCalculator.getRiskLevel(score)

                result.add(base.copy(riskScore = score, riskLevel = level))
            } catch (_: Exception) {
                // 单个应用读取失败不影响整体扫描
            }
            scanned++
            onProgress?.invoke(scanned, total)
        }

        return result.sortedByDescending { it.riskScore }
    }

    /** 已授权过危险权限的应用，按授权项数降序。 */
    fun getGrantedDangerousApps(apps: List<AppInfo>): List<AppInfo> =
        apps.filter { it.grantedDangerousPermissions.isNotEmpty() }
            .sortedByDescending { it.grantedDangerousPermissions.size }
}

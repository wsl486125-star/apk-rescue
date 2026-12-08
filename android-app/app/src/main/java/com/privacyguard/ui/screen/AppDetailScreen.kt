package com.privacyguard.ui.screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.ui.component.SectionTitle
import com.privacyguard.ui.component.scoreColor
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.DangerRed
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.SafeGreen
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.AppCategoryClassifier
import com.privacyguard.util.RiskCalculator

@Composable
fun AppDetailScreen(app: AppInfo, onBack: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val category = remember(app) { AppCategoryClassifier.classify(app.packageName, app.appName) }
    val explain = remember(app) { RiskCalculator.explainScore(app) }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回", tint = TextPrimary)
                }
                Spacer(Modifier.width(4.dp))
                Text("应用详情", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardBrush)
                    .padding(16.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "${category.emoji} ${app.appName}",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        category.label,
                        color = PrimaryBlue,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(PrimaryBlue.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(app.packageName, color = TextSecondary, fontSize = 12.sp)
                if (app.isSystemApp) {
                    Spacer(Modifier.height(6.dp))
                    Text("系统应用", color = TextSecondary, fontSize = 12.sp)
                }
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("${app.riskScore}", color = scoreColor(app.riskScore), fontSize = 40.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(8.dp))
                    Text("分 · ${app.riskLevel.label}", color = scoreColor(app.riskScore), fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }
        }

        item { SectionTitle("评分明细") }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardBrush)
                    .padding(16.dp),
            ) {
                explain.forEach { line ->
                    Text(
                        line,
                        color = TextPrimary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = 4.dp),
                    )
                }
            }
        }

        item { SectionTitle("危险权限（${app.dangerousPermissions.size}）") }
        if (app.dangerousPermissions.isEmpty()) {
            item {
                Text("未申请危险权限", color = TextSecondary, fontSize = 13.sp)
            }
        } else {
            items(app.dangerousPermissions) { perm ->
                val granted = perm in app.grantedDangerousPermissions
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardBrush)
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(RiskCalculator.toChinese(perm), color = TextPrimary, fontSize = 14.sp)
                        Text(perm, color = TextSecondary, fontSize = 11.sp)
                    }
                    Text(
                        if (granted) "已授权" else "未授权",
                        color = if (granted) DangerRed else SafeGreen,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = { openAppSettings(context, app.packageName) },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("打开应用权限设置", color = TextPrimary)
            }
        }
    }
}

private fun openAppSettings(context: Context, packageName: String) {
    try {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
        intent.data = Uri.parse("package:$packageName")
        context.startActivity(intent)
    } catch (_: Exception) {
        context.startActivity(Intent(Settings.ACTION_SETTINGS))
    }
}

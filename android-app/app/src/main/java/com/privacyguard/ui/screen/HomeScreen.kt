package com.privacyguard.ui.screen

import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.PermissionHotItem
import com.privacyguard.data.model.RiskLevel
import com.privacyguard.ui.component.AppRow
import com.privacyguard.ui.component.MiniStatCard
import com.privacyguard.ui.component.SectionTitle
import com.privacyguard.ui.component.gradientCard
import com.privacyguard.ui.component.scoreColor
import com.privacyguard.ui.theme.AccentCyan
import com.privacyguard.ui.theme.CardBottom
import com.privacyguard.ui.theme.DangerRed
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.SafeGreen
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.RiskCalculator

@Composable
fun HomeScreen(
    apps: List<AppInfo>,
    onAppClick: (AppInfo) -> Unit,
    onOpenAccessibility: (Context) -> Unit,
    onOpenReport: () -> Unit,
    onOpenUsage: () -> Unit,
    onOpenAbout: () -> Unit,
) {
    val healthScore = remember(apps) { RiskCalculator.calculateHealthScore(apps) }
    val highRisk = remember(apps) { apps.filter { it.riskLevel == RiskLevel.HIGH } }
    val grantedCount = remember(apps) { apps.count { it.grantedDangerousPermissions.isNotEmpty() } }
    val hotList = remember(apps) { RiskCalculator.buildPermissionHotList(apps).take(6) }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        item { HealthCard(healthScore) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniStatCard(apps.size.toString(), "扫描应用", PrimaryBlue, Modifier.weight(1f))
                MiniStatCard(highRisk.size.toString(), "高危应用", DangerRed, Modifier.weight(1f))
                MiniStatCard(grantedCount.toString(), "敏感权限", MonitorPurple, Modifier.weight(1f))
            }
        }
        item { QuickActionsCard(onOpenReport, onOpenUsage, onOpenAbout) }
        item { PermissionHotCard(hotList) }
        item { OpenAccessibilityButton(onOpenAccessibility) }
        item { SectionTitle("高危应用（${highRisk.size}）") }
        if (highRisk.isEmpty()) {
            item { EmptyHighRisk() }
        } else {
            items(highRisk) { app -> AppRow(app, onAppClick) }
        }
    }
}

@Composable
private fun HealthCard(score: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(18.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(108.dp), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { score / 100f },
                modifier = Modifier.size(108.dp),
                color = scoreColor(score),
                trackColor = CardBottom,
                strokeWidth = 9.dp,
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$score", color = scoreColor(score), fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("健康分", color = TextSecondary, fontSize = 11.sp)
            }
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("整体隐私健康分", color = TextSecondary, fontSize = 13.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                RiskCalculator.getHealthLabel(score),
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(4.dp))
            Text("基于权限风险综合评分", color = TextSecondary, fontSize = 12.sp)
        }
    }
}

@Composable
private fun PermissionHotCard(hotList: List<PermissionHotItem>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(18.dp))
            .padding(16.dp),
    ) {
        Text("权限热度榜", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))
        if (hotList.isEmpty()) {
            Text("未发现危险权限申请", color = TextSecondary, fontSize = 13.sp)
        } else {
            hotList.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(item.label, color = TextPrimary, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text("${item.requestCount} 个应用", color = TextSecondary, fontSize = 11.sp)
                }
                val max = hotList.first().requestCount
                val ratio = if (max == 0) 0f else item.requestCount.toFloat() / max
                LinearProgressIndicator(
                    progress = { ratio },
                    color = barColor(item.label),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                )
            }
        }
    }
}

private fun barColor(label: String): Color = when {
    label.contains("摄像") || label.contains("麦克") -> DangerRed
    label.contains("定位") || label.contains("短信") || label.contains("联系人") -> MonitorPurple
    label.contains("存储") -> PrimaryBlue
    else -> SafeGreen
}

@Composable
private fun OpenAccessibilityButton(onClick: (Context) -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    Button(
        onClick = { onClick(context) },
        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
    ) {
        Text("开启广告跳过（无障碍服务）", color = TextPrimary, fontSize = 15.sp)
    }
}

@Composable
private fun EmptyHighRisk() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(14.dp))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("未发现高危应用", color = TextSecondary, fontSize = 13.sp)
    }
}

@Composable
private fun QuickActionsCard(onOpenReport: () -> Unit, onOpenUsage: () -> Unit, onOpenAbout: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        QuickAction("隐私报告", Icons.Rounded.Description, MonitorPurple, Modifier.weight(1f), onOpenReport)
        QuickAction("使用时长", Icons.Rounded.Timer, SafeGreen, Modifier.weight(1f), onOpenUsage)
        QuickAction("关于", Icons.Rounded.Info, AccentCyan, Modifier.weight(1f), onOpenAbout)
    }
}

@Composable
private fun QuickAction(
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .gradientCard(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
        Spacer(Modifier.height(5.dp))
        Text(label, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

/** 打开无障碍设置。 */
fun openAccessibilitySettings(context: Context) {
    context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
}

package com.privacyguard.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.AdSkipConfig
// 色值 token：Color.kt 里的顶层 val（BackgroundColor / CardBackground / PrimaryBlue /
// SafeGreen / WarningOrange / DangerRed / MonitorPurple / TextPrimary / TextSecondary）。
// 若你的工程把它们放在 object 内，把下面的裸名改为 ObjectName.xxx 即可。
import com.privacyguard.ui.theme.CardBackground
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.ui.theme.WarningOrange

/**
 * 开屏广告拦截策略设置卡。
 *
 * 在 AdSkipScreen 的 LazyColumn 里加一个 item 即可：
 *   item {
 *       AdSkipSettingsCard(
 *           config = viewModel.config.collectAsState().value,
 *           onToggleIconHeuristic = viewModel::toggleIconHeuristic,
 *           onToggleBackFallback = viewModel::toggleBackFallback,
 *           onSplashWindowSecondsChange = viewModel::setSplashWindowSeconds,
 *       )
 *   }
 *
 * 放在两个 SkipStatCard 那一行之后、最近跳过列表之前比较合适。
 *
 * 说明：开屏窗口时长以「秒」展示给用户，滑块范围 2~15 秒，
 * 与数据层 setAdSkipSplashWindowMs 的钳制区间保持一致。
 */
@Composable
fun AdSkipSettingsCard(
    config: AdSkipConfig,
    onToggleIconHeuristic: (Boolean) -> Unit,
    onToggleBackFallback: (Boolean) -> Unit,
    onSplashWindowSecondsChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .padding(16.dp)
    ) {
        Text(
            "拦截策略",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(12.dp))
        SettingToggleRow(
            icon = Icons.Rounded.Image,
            iconColor = MonitorPurple,
            title = "图标式跳过按钮识别",
            subtitle = "无文字时按角落位置 + 小尺寸 + 图片按钮启发式命中",
            checked = config.enableIconHeuristic,
            onCheckedChange = onToggleIconHeuristic,
        )
        Spacer(Modifier.height(10.dp))
        SettingToggleRow(
            icon = Icons.Rounded.TouchApp,
            iconColor = WarningOrange,
            title = "返回手势兜底",
            subtitle = "找不到跳过按钮时执行一次返回（每应用每次启动最多 1 次）",
            checked = config.enableBackFallback,
            onCheckedChange = onToggleBackFallback,
        )
        Spacer(Modifier.height(10.dp))
        SplashWindowRow(
            icon = Icons.Rounded.Timer,
            iconColor = PrimaryBlue,
            title = "开屏窗口时长",
            valueSeconds = config.splashWindowMs / 1000,
            onValueChange = onSplashWindowSecondsChange,
        )
    }
}

@Composable
private fun SettingToggleRow(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(iconColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(12.dp))
        // weight 由 RowScope 提供，无需额外 import
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(subtitle, color = TextSecondary, fontSize = 12.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = PrimaryBlue),
        )
    }
}

@Composable
private fun SplashWindowRow(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    valueSeconds: Int,
    onValueChange: (Int) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(iconColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(
                    "应用切换后 ${valueSeconds} 秒内的窗口视为可能开屏广告",
                    color = TextSecondary,
                    fontSize = 12.sp,
                )
            }
            Text(
                "${valueSeconds}s",
                color = PrimaryBlue,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        Slider(
            value = valueSeconds.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = 2f..15f,
            steps = 12, // 2~15 秒，共 13 个整数档位
        )
    }
}

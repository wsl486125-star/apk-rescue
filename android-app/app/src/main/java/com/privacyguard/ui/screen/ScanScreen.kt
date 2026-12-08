package com.privacyguard.ui.screen

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary

/** 扫描进度页：脉冲动画 + 百分比 + 进度条。 */
@Composable
fun ScanProgressScreen(progress: Float, scanned: Int, total: Int) {
    val transition = rememberInfiniteTransition(label = "scan")
    val scale by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
        label = "scale",
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.size(120.dp), contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(PrimaryBlue.copy(alpha = 0.16f)),
            )
            Icon(
                Icons.Rounded.Security,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(52.dp),
            )
        }
        Spacer(Modifier.height(28.dp))
        Text("${(progress * 100).toInt()}%", color = PrimaryBlue, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("正在扫描应用…", color = TextPrimary, fontSize = 16.sp)
        Spacer(Modifier.height(4.dp))
        Text("已扫描 $scanned / $total 个应用", color = TextSecondary, fontSize = 13.sp)
        Spacer(Modifier.height(24.dp))
        LinearProgressIndicator(
            progress = { progress },
            color = PrimaryBlue,
            modifier = Modifier
                .fillMaxWidth(0.72f)
                .height(8.dp)
                .clip(CircleShape),
        )
    }
}

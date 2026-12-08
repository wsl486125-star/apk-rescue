package com.privacyguard.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.ui.theme.CardBorder
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.DangerRed
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.SafeGreen
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.ui.theme.WarningOrange
import com.privacyguard.util.AppCategoryClassifier

/** 统一卡片样式：圆角 + 渐变 + 细边框。 */
fun Modifier.gradientCard(shape: Shape = RoundedCornerShape(16.dp)): Modifier =
    this.clip(shape).background(CardBrush).border(1.dp, CardBorder, shape)

/** 风险分颜色。 */
fun scoreColor(score: Int): Color = when {
    score >= 70 -> DangerRed
    score >= 40 -> WarningOrange
    else -> SafeGreen
}

@Composable
fun SectionTitle(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 4.dp, height = 16.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(PrimaryBlue),
        )
        Spacer(Modifier.width(8.dp))
        Text(text, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun MiniStatCard(value: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .gradientCard(RoundedCornerShape(14.dp))
            .padding(14.dp),
    ) {
        Text(value, color = color, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(3.dp))
        Text(label, color = TextSecondary, fontSize = 12.sp)
    }
}

@Composable
fun AppRow(app: AppInfo, onClick: (AppInfo) -> Unit) {
    val category = AppCategoryClassifier.classify(app.packageName, app.appName)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(14.dp))
            .clickable { onClick(app) }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(scoreColor(app.riskScore).copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center,
        ) {
            Text(category.emoji, fontSize = 17.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(app.appName, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(app.packageName, color = TextSecondary, fontSize = 11.sp)
        }
        Text("${app.riskScore}分", color = scoreColor(app.riskScore), fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun EmptyHint(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(14.dp))
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, color = TextSecondary, fontSize = 13.sp)
    }
}

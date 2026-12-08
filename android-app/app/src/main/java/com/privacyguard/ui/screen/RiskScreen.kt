package com.privacyguard.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.RiskLevel
import com.privacyguard.ui.component.AppRow
import com.privacyguard.ui.component.EmptyHint
import com.privacyguard.ui.theme.CardBottom
import com.privacyguard.ui.theme.DangerRed
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.SafeGreen
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.ui.theme.WarningOrange

private enum class RiskFilter(val label: String) {
    ALL("全部"), HIGH("高危"), MEDIUM("中危"), LOW("低危")
}

@Composable
fun RiskScreen(apps: List<AppInfo>, onAppClick: (AppInfo) -> Unit) {
    var filter by remember { mutableStateOf(RiskFilter.ALL) }
    val filtered = remember(apps, filter) {
        when (filter) {
            RiskFilter.ALL -> apps
            RiskFilter.HIGH -> apps.filter { it.riskLevel == RiskLevel.HIGH }
            RiskFilter.MEDIUM -> apps.filter { it.riskLevel == RiskLevel.MEDIUM }
            RiskFilter.LOW -> apps.filter { it.riskLevel == RiskLevel.LOW }
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RiskFilter.entries.forEach { f ->
                    FilterChip(f.label, selected = filter == f, color = filterColor(f)) {
                        filter = f
                    }
                }
            }
        }
        item {
            Text(
                "${filter.label}应用（${filtered.size}）",
                color = TextSecondary,
                fontSize = 13.sp,
            )
        }
        if (filtered.isEmpty()) {
            item { EmptyHint("当前筛选下没有应用") }
        } else {
            items(filtered) { app -> AppRow(app, onAppClick) }
        }
    }
}

private fun filterColor(filter: RiskFilter): Color = when (filter) {
    RiskFilter.HIGH -> DangerRed
    RiskFilter.MEDIUM -> WarningOrange
    RiskFilter.LOW -> SafeGreen
    RiskFilter.ALL -> PrimaryBlue
}

@Composable
private fun FilterChip(label: String, selected: Boolean, color: Color, onClick: () -> Unit) {
    val bg = if (selected) color else CardBottom
    val fg = if (selected) TextPrimary else TextSecondary
    Text(
        text = label,
        color = fg,
        fontSize = 13.sp,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

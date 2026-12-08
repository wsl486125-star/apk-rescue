package com.privacyguard.ui.screen

import android.content.Context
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AdSkipLog
import com.privacyguard.ui.component.EmptyHint
import com.privacyguard.ui.component.MiniStatCard
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.AdSkipLogStore
import com.privacyguard.util.formatTime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun LogScreen(context: Context) {
    var refreshKey by remember { mutableIntStateOf(0) }
    var total by remember { mutableIntStateOf(0) }
    var saved by remember { mutableIntStateOf(0) }
    var logs by remember { mutableStateOf<List<AdSkipLog>>(emptyList()) }

    LaunchedEffect(refreshKey) {
        withContext(Dispatchers.IO) {
            total = AdSkipLogStore.getTotalSkips(context)
            saved = AdSkipLogStore.getTimeSavedSeconds(context)
            logs = AdSkipLogStore.getLogs(context)
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniStatCard(total.toString(), "累计跳过广告", MonitorPurple, Modifier.weight(1f))
                MiniStatCard("${saved}s", "累计节省时间", PrimaryBlue, Modifier.weight(1f))
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("最近记录（${logs.size}）", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                TextButton(onClick = {
                    AdSkipLogStore.clear(context)
                    refreshKey++
                }) {
                    Text("清空", color = TextSecondary, fontSize = 13.sp)
                }
            }
        }
        if (logs.isEmpty()) {
            item { EmptyHint("暂无广告跳过记录，开启无障碍服务后会自动记录") }
        } else {
            items(logs) { log -> LogRow(log) }
        }
    }
}

@Composable
private fun LogRow(log: AdSkipLog) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CardBrush)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(log.appName, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(log.appPackage, color = TextSecondary, fontSize = 11.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("+${log.timeSavedSeconds}s", color = PrimaryBlue, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(formatTime(log.skipTime), color = TextSecondary, fontSize = 11.sp)
        }
    }
}

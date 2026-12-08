package com.privacyguard.ui.screen

import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppUsageStat
import com.privacyguard.ui.component.gradientCard
import com.privacyguard.ui.theme.AppBackgroundBrush
import com.privacyguard.ui.theme.CardTop
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.UsageStatsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import java.time.LocalDate
import java.time.ZoneId

private enum class UsagePeriod(val label: String) {
    DAY("今天"), WEEK("近7天"), MONTH("近30天")
}

@Composable
fun UsageScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = remember { UsageStatsRepository(context) }

    var period by remember { mutableStateOf(UsagePeriod.DAY) }
    var hasPermission by remember { mutableStateOf(false) }
    var permissionChecked by remember { mutableStateOf(false) }
    var stats by remember { mutableStateOf<List<AppUsageStat>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        hasPermission = repository.hasPermission()
        permissionChecked = true
    }

    // 从系统设置授权返回后，自动重新检查权限
    val lifecycleOwner = context as? LifecycleOwner
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                hasPermission = repository.hasPermission()
            }
        }
        lifecycleOwner?.lifecycle?.addObserver(observer)
        onDispose { lifecycleOwner?.lifecycle?.removeObserver(observer) }
    }

    LaunchedEffect(period, hasPermission) {
        if (!hasPermission) return@LaunchedEffect
        loading = true
        val (start, end) = usageWindow(period)
        stats = withContext(Dispatchers.IO) { repository.getUsageStats(start, end) }
        loading = false
    }

    Column(modifier = Modifier.fillMaxSize().background(AppBackgroundBrush)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回", tint = TextPrimary)
            }
            Text("使用时长", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            UsagePeriod.entries.forEach { p ->
                PeriodChip(p, selected = period == p) { period = p }
            }
        }

        if (!permissionChecked) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryBlue)
            }
            return
        }

        if (!hasPermission) {
            PermissionNotice(onGrant = { openUsageSettings(context) })
            return
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(16.dp),
        ) {
            item {
                val (start, end) = usageWindow(period)
                val screenOn = stats.sumOf { it.totalForegroundTime }
                val screenOff = ((end - start) - screenOn).coerceAtLeast(0L)
                SummaryCard(screenOn, screenOff)
            }
            item {
                Text(
                    "应用使用排行（${stats.size}）",
                    color = TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
            if (loading) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = PrimaryBlue)
                    }
                }
            } else if (stats.isEmpty()) {
                item {
                    Text("暂无使用数据", color = TextSecondary, fontSize = 13.sp)
                }
            } else {
                val maxTime = stats.first().totalForegroundTime.coerceAtLeast(1L)
                items(stats) { stat -> UsageRow(stat, maxTime) }
            }
        }
    }
}

@Composable
private fun PeriodChip(period: UsagePeriod, selected: Boolean, onClick: () -> Unit) {
    Text(
        text = period.label,
        color = if (selected) TextPrimary else TextSecondary,
        fontSize = 13.sp,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) PrimaryBlue else CardTop)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

@Composable
private fun SummaryCard(screenOn: Long, screenOff: Long) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(18.dp))
            .padding(16.dp),
    ) {
        Text("屏幕使用概览", color = TextSecondary, fontSize = 13.sp)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Text(formatDuration(screenOn), color = PrimaryBlue, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("屏幕使用时长", color = TextSecondary, fontSize = 12.sp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(formatDuration(screenOff), color = MonitorPurple, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("息屏时长", color = TextSecondary, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun UsageRow(stat: AppUsageStat, maxTime: Long) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .gradientCard(RoundedCornerShape(14.dp))
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stat.appName, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
            Text(formatDuration(stat.totalForegroundTime), color = PrimaryBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(CardTop),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth((stat.totalForegroundTime.toFloat() / maxTime).coerceIn(0.02f, 1f))
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(PrimaryBlue),
            )
        }
    }
}

@Composable
private fun PermissionNotice(onGrant: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("需要「使用情况访问」权限", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text(
            "授权后才能统计屏幕使用时长和应用使用排行。",
            color = TextSecondary,
            fontSize = 13.sp,
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onGrant,
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
        ) {
            Text("去授权", color = TextPrimary)
        }
    }
}

private fun openUsageSettings(context: Context) {
    try {
        context.startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
    } catch (_: Exception) {
        context.startActivity(Intent(Settings.ACTION_SETTINGS))
    }
}

private fun usageWindow(period: UsagePeriod): Pair<Long, Long> {
    val zone = ZoneId.systemDefault()
    val now = System.currentTimeMillis()
    val startOfToday = LocalDate.now(zone).atStartOfDay(zone).toInstant().toEpochMilli()
    val start = when (period) {
        UsagePeriod.DAY -> startOfToday
        UsagePeriod.WEEK -> startOfToday - 6L * 24 * 3600 * 1000
        UsagePeriod.MONTH -> startOfToday - 29L * 24 * 3600 * 1000
    }
    return start to now
}

private fun formatDuration(ms: Long): String {
    val totalSec = ms / 1000
    val h = totalSec / 3600
    val m = (totalSec % 3600) / 60
    return when {
        h > 0 -> "${h}小时${m}分"
        m > 0 -> "${m}分${totalSec % 60}秒"
        else -> "${totalSec}秒"
    }
}

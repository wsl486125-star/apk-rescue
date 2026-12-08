package com.privacyguard.ui.screen

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.core.content.ContextCompat
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.PermCallEvent
import com.privacyguard.monitor.SensitivePermMonitor
import com.privacyguard.ui.component.AppRow
import com.privacyguard.ui.component.EmptyHint
import com.privacyguard.ui.component.SectionTitle
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.DangerRed
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.NotificationHelper
import com.privacyguard.util.RiskCalculator
import com.privacyguard.util.formatClockTime
import kotlinx.coroutines.delay

@Composable
fun MonitorScreen(apps: List<AppInfo>, onAppClick: (AppInfo) -> Unit) {
    val context = LocalContext.current
    val monitor = remember { SensitivePermMonitor(context) }

    var isMonitoring by remember { mutableStateOf(false) }
    var demoMode by remember { mutableStateOf(false) }
    var notifyEnabled by remember { mutableStateOf(false) }
    var events by remember { mutableStateOf<List<PermCallEvent>>(emptyList()) }
    var foreground by remember { mutableStateOf<String?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            NotificationHelper.ensureChannel(context)
            notifyEnabled = true
        }
    }

    fun toggleNotify(enable: Boolean) {
        if (!enable) {
            notifyEnabled = false
            return
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            NotificationHelper.ensureChannel(context)
            notifyEnabled = true
        }
    }

    val grantedApps = remember(apps) {
        apps.filter { it.grantedDangerousPermissions.isNotEmpty() }
            .sortedByDescending { it.grantedDangerousPermissions.size }
    }
    val hotList = remember(apps) {
        RiskCalculator.buildPermissionHotList(apps).filter { it.grantedCount > 0 }
    }

    LaunchedEffect(isMonitoring, demoMode) {
        if (isMonitoring) monitor.resetSnapshot()
        var lastNotifyAt = 0L
        while (isMonitoring) {
            val newEvents = if (demoMode) {
                listOf(monitor.generateDemoEvent(apps))
            } else {
                monitor.checkOnce()
            }
            if (newEvents.isNotEmpty()) {
                events = (newEvents + events).take(100)
                if (notifyEnabled) {
                    val now = System.currentTimeMillis()
                    if (now - lastNotifyAt >= 5_000L) {
                        newEvents.forEach { NotificationHelper.sendPermCallNotification(context, it) }
                        lastNotifyAt = now
                    }
                }
            }
            foreground = monitor.currentForegroundPackage()
            delay(if (demoMode) 2_000L else if (newEvents.isNotEmpty()) 1_000L else 8_000L)
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        item {
            LiveMonitorCard(
                isMonitoring = isMonitoring,
                demoMode = demoMode,
                notifyEnabled = notifyEnabled,
                foreground = foreground,
                eventCount = events.size,
                onToggle = { isMonitoring = !isMonitoring },
                onToggleDemo = { demoMode = !demoMode },
                onToggleNotify = { enable -> toggleNotify(enable) },
            )
        }

        item { SectionTitle("最近权限调用（${events.size}）") }
        if (events.isEmpty()) {
            item { EmptyHint("开始监控后，这里会实时显示应用对摄像头/麦克风/定位等的调用") }
        } else {
            items(events) { event -> EventRow(event) }
        }

        item { SectionTitle("敏感权限授权情况") }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardBrush)
                    .padding(16.dp),
            ) {
                Text("已授权敏感权限：${grantedApps.size} 个应用", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                if (hotList.isEmpty()) {
                    Text("暂无应用实际授权敏感权限", color = TextSecondary, fontSize = 13.sp)
                } else {
                    hotList.forEach { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                        ) {
                            Text(item.label, color = TextPrimary, fontSize = 13.sp, modifier = Modifier.weight(1f))
                            Text("${item.grantedCount} 个应用", color = MonitorPurple, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
        item { SectionTitle("已授权敏感权限的应用（${grantedApps.size}）") }
        if (grantedApps.isEmpty()) {
            item { EmptyHint("暂无可展示的应用") }
        } else {
            items(grantedApps) { app ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    AppRow(app, onAppClick)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        app.grantedDangerousPermissions.joinToString("、") { RiskCalculator.toChinese(it) },
                        color = TextSecondary,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(start = 48.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun LiveMonitorCard(
    isMonitoring: Boolean,
    demoMode: Boolean,
    notifyEnabled: Boolean,
    foreground: String?,
    eventCount: Int,
    onToggle: () -> Unit,
    onToggleDemo: () -> Unit,
    onToggleNotify: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBrush)
            .padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("实时权限监控", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    if (isMonitoring) "监控中 · 已捕获 $eventCount 条" else "已暂停",
                    color = if (isMonitoring) PrimaryBlue else TextSecondary,
                    fontSize = 12.sp,
                )
            }
            Button(
                onClick = onToggle,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isMonitoring) DangerRed else PrimaryBlue,
                ),
            ) {
                Text(if (isMonitoring) "停止" else "开始", color = TextPrimary)
            }
        }

        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("演示模式", color = TextPrimary, fontSize = 13.sp, modifier = Modifier.weight(1f))
            Switch(
                checked = demoMode,
                onCheckedChange = { onToggleDemo() },
                colors = SwitchDefaults.colors(checkedTrackColor = MonitorPurple),
            )
        }

        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("权限调用通知提醒", color = TextPrimary, fontSize = 13.sp, modifier = Modifier.weight(1f))
            Switch(
                checked = notifyEnabled,
                onCheckedChange = { onToggleNotify(it) },
                colors = SwitchDefaults.colors(checkedTrackColor = DangerRed),
            )
        }

        Spacer(Modifier.height(8.dp))
        Text(
            foreground?.let { "当前前台：$it" } ?: "当前前台：未知（未授权使用情况访问）",
            color = TextSecondary,
            fontSize = 12.sp,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "非 Root 通过 AppOps 轮询检测，约 1 秒一次；部分系统会限制查询，检测不到时可开演示模式。",
            color = TextSecondary,
            fontSize = 11.sp,
        )
    }
}

@Composable
private fun EventRow(event: PermCallEvent) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CardBrush)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(event.appName, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.width(8.dp))
                Text(
                    event.permissionLabel,
                    color = PrimaryBlue,
                    fontSize = 11.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(PrimaryBlue.copy(alpha = 0.15f))
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                )
            }
            Text(event.packageName, color = TextSecondary, fontSize = 11.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(formatClockTime(event.timestamp), color = TextSecondary, fontSize = 11.sp)
            Spacer(Modifier.height(2.dp))
            Text(event.callType, color = MonitorPurple, fontSize = 11.sp)
        }
    }
}

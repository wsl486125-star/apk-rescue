package com.privacyguard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.ui.screen.AboutScreen
import com.privacyguard.ui.screen.AiAssistantScreen
import com.privacyguard.ui.screen.AppDetailScreen
import com.privacyguard.ui.screen.HomeScreen
import com.privacyguard.ui.screen.LogScreen
import com.privacyguard.ui.screen.MonitorScreen
import com.privacyguard.ui.screen.ReportScreen
import com.privacyguard.ui.screen.RiskScreen
import com.privacyguard.ui.screen.ScanProgressScreen
import com.privacyguard.ui.screen.UsageScreen
import com.privacyguard.ui.screen.openAccessibilitySettings
import com.privacyguard.ui.theme.AppBackgroundBrush
import com.privacyguard.ui.theme.CardBottom
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.PrivacyGuardTheme
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.AppScanner
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrivacyGuardTheme {
                AppRoot()
            }
        }
    }
}

private enum class MainTab(val label: String, val icon: ImageVector) {
    HOME("首页", Icons.Rounded.Home),
    RISK("风险", Icons.Rounded.Warning),
    MONITOR("监控", Icons.Rounded.Visibility),
    LOG("日志", Icons.AutoMirrored.Rounded.List),
    AI("AI助手", Icons.Rounded.SmartToy),
}

private enum class Overlay { REPORT, USAGE, ABOUT }

@Composable
private fun AppRoot() {
    val context = LocalContext.current
    var apps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var scanProgress by remember { mutableStateOf(0f) }
    var scanned by remember { mutableStateOf(0) }
    var total by remember { mutableStateOf(0) }
    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var selectedApp by remember { mutableStateOf<AppInfo?>(null) }
    var overlay by remember { mutableStateOf<Overlay?>(null) }

    LaunchedEffect(Unit) {
        apps = withContext(Dispatchers.IO) {
            AppScanner(context).scanAllApps { s, t ->
                scanned = s
                total = t
                scanProgress = if (t == 0) 0f else s.toFloat() / t
            }
        }
        loading = false
    }

    overlay?.let { o ->
        when (o) {
            Overlay.REPORT -> ReportScreen(apps = apps, onBack = { overlay = null })
            Overlay.USAGE -> UsageScreen(onBack = { overlay = null })
            Overlay.ABOUT -> AboutScreen(onBack = { overlay = null })
        }
        return
    }

    selectedApp?.let { app ->
        AppDetailScreen(app = app, onBack = { selectedApp = null })
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackgroundBrush),
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { AppHeader() },
            bottomBar = {
                NavigationBar(containerColor = CardBottom.copy(alpha = 0.92f)) {
                    MainTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = currentTab == tab,
                            onClick = { currentTab = tab },
                            icon = { tabIcon(tab) },
                            label = { Text(tab.label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrimaryBlue,
                                selectedTextColor = PrimaryBlue,
                                indicatorColor = PrimaryBlue.copy(alpha = 0.16f),
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                            ),
                        )
                    }
                }
            },
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
            ) {
                if (loading) {
                    ScanProgressScreen(progress = scanProgress, scanned = scanned, total = total)
                } else {
                    when (currentTab) {
                        MainTab.HOME -> HomeScreen(
                            apps = apps,
                            onAppClick = { selectedApp = it },
                            onOpenAccessibility = ::openAccessibilitySettings,
                            onOpenReport = { overlay = Overlay.REPORT },
                            onOpenUsage = { overlay = Overlay.USAGE },
                            onOpenAbout = { overlay = Overlay.ABOUT },
                        )
                        MainTab.RISK -> RiskScreen(apps = apps, onAppClick = { selectedApp = it })
                        MainTab.MONITOR -> MonitorScreen(apps = apps, onAppClick = { selectedApp = it })
                        MainTab.LOG -> LogScreen(context = context)
                        MainTab.AI -> AiAssistantScreen(apps = apps)
                    }
                }
            }
        }
    }
}

@Composable
private fun tabIcon(tab: MainTab) {
    androidx.compose.material3.Icon(
        imageVector = tab.icon,
        contentDescription = tab.label,
    )
}

@Composable
private fun AppHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(width = 5.dp, height = 26.dp)
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(3.dp))
                .background(PrimaryBlue),
        )
        Spacer(Modifier.width(10.dp))
        Column {
            Text("隐私防护管家", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("多页面隐私防护中心", color = TextSecondary, fontSize = 12.sp)
        }
    }
}

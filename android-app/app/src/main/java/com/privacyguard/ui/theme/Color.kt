package com.privacyguard.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// 基础色值
val BackgroundColor = Color(0xFF0A0E1A)
val CardBackground = Color(0xFF151A2B)
val PrimaryBlue = Color(0xFF4D7CFE)
val SafeGreen = Color(0xFF34C77B)
val WarningOrange = Color(0xFFF5A623)
val DangerRed = Color(0xFFF5514F)
val MonitorPurple = Color(0xFF8B5CF6)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFF9AA3B5)

// 视觉优化新增色值
val BackgroundTop = Color(0xFF161C38)
val BackgroundBottom = Color(0xFF0A0E1A)
val CardTop = Color(0xFF1D2648)
val CardBottom = Color(0xFF141A2C)
val CardBorder = Color(0x2EFFFFFF)
val AccentCyan = Color(0xFF38BDF8)

// 全局渐变背景（深蓝 -> 深紫黑）
val AppBackgroundBrush = Brush.verticalGradient(
    listOf(BackgroundTop, BackgroundBottom)
)

// 卡片渐变（上浅下深，带轻微层次）
val CardBrush = Brush.verticalGradient(
    listOf(CardTop, CardBottom)
)

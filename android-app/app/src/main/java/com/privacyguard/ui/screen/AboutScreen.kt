package com.privacyguard.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.ui.theme.AppBackgroundBrush
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary

@Composable
fun AboutScreen(onBack: () -> Unit) {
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
            Text("关于", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                Icons.Rounded.Security,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(64.dp),
            )
            Spacer(Modifier.height(12.dp))
            Text("隐私防护管家", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("版本 1.0", color = TextSecondary, fontSize = 13.sp)
            Spacer(Modifier.height(24.dp))

            SectionBlock(
                "应用简介",
                "一款用于检测手机应用危险权限、实时监控敏感权限调用、统计使用时长并提供隐私报告的个人隐私防护工具。",
            )
            SectionBlock(
                "免责声明",
                "1. 本应用仅供学习、交流与研究使用，不提供任何形式的安全保证。\n" +
                    "2. 扫描与风险评分仅依据应用声明的权限进行计算，结果仅供参考，不构成安全承诺或法律依据。\n" +
                    "3. 实时监控受系统限制，可能无法完整捕获所有权限调用，请勿依赖本应用作为唯一安全手段。\n" +
                    "4. 使用本应用产生的任何直接或间接损失，开发者不承担责任。",
            )
            SectionBlock(
                "隐私与数据",
                "1. 本应用的所有扫描、监控与统计数据均在本地处理，不上传服务器。\n" +
                    "2. AI 助手由第三方 DeepSeek 提供，使用前需自行填写 API Key，产生的费用由使用者承担，AI 回答仅供参考。\n" +
                    "3. 请勿将本应用用于非法用途。",
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SectionBlock(title: String, content: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(CardBrush)
            .padding(14.dp),
    ) {
        Text(title, color = PrimaryBlue, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        Text(content, color = TextPrimary, fontSize = 13.sp, lineHeight = 20.sp)
    }
}

package com.privacyguard.ui.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.model.AppInfo
import com.privacyguard.ui.theme.AppBackgroundBrush
import com.privacyguard.ui.theme.MonitorPurple
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.PrivacyReportGenerator

@Composable
fun ReportScreen(apps: List<AppInfo>, onBack: () -> Unit) {
    val context = LocalContext.current
    val report = remember(apps) { PrivacyReportGenerator.generateReportText(apps) }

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
            Text("隐私报告", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Button(
                onClick = { copyReport(context, report) },
                colors = ButtonDefaults.buttonColors(containerColor = MonitorPurple),
            ) {
                Text("复制", color = TextPrimary, fontSize = 13.sp)
            }
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { shareReport(context, report) },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            ) {
                Text("分享", color = TextPrimary, fontSize = 13.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(
                report,
                color = TextPrimary,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                fontFamily = FontFamily.Monospace,
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

private fun copyReport(context: Context, report: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText("隐私报告", report))
    Toast.makeText(context, "报告已复制", Toast.LENGTH_SHORT).show()
}

private fun shareReport(context: Context, report: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, report)
    }
    context.startActivity(Intent.createChooser(intent, "分享隐私报告"))
}

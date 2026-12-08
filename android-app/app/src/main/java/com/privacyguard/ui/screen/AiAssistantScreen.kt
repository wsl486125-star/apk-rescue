package com.privacyguard.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.privacyguard.data.api.DeepSeekApiService
import com.privacyguard.data.model.AppInfo
import com.privacyguard.data.model.ChatMessage
import com.privacyguard.data.model.RiskLevel
import com.privacyguard.ui.theme.CardBrush
import com.privacyguard.ui.theme.PrimaryBlue
import com.privacyguard.ui.theme.TextPrimary
import com.privacyguard.ui.theme.TextSecondary
import com.privacyguard.util.ApiKeyStore
import com.privacyguard.util.RiskCalculator
import kotlinx.coroutines.launch

private const val SYSTEM_PROMPT =
    "你是「隐私防护管家」内置的 AI 助手，请用简洁、专业的中文回答用户的隐私相关问题。" +
        "结合下面给出的设备隐私概况进行解答，不要编造不存在的扫描结果。"

@Composable
fun AiAssistantScreen(apps: List<AppInfo>) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var apiKey by remember { mutableStateOf<String?>(null) }
    var keyLoaded by remember { mutableStateOf(false) }
    var messages by remember { mutableStateOf<List<ChatMessage>>(emptyList()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        apiKey = ApiKeyStore.get(context)
        keyLoaded = true
    }

    if (!keyLoaded) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CircularProgressIndicator(color = PrimaryBlue)
        }
        return
    }

    if (apiKey == null) {
        ApiKeySetup(
            onSave = { key ->
                scope.launch {
                    ApiKeyStore.save(context, key)
                    apiKey = key
                }
            },
        )
        return
    }

    fun send(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() || isLoading) return
        val userMsg = ChatMessage(role = "user", content = trimmed)
        val updated = messages + userMsg
        messages = updated
        input = ""
        isLoading = true
        error = null

        scope.launch {
            val contextMsg = buildPrivacyContext(apps)
            val apiMessages = listOf(ChatMessage(role = "system", content = SYSTEM_PROMPT + contextMsg)) +
                updated.map { ChatMessage(role = it.role, content = it.content) }

            DeepSeekApiService.chat(apiKey ?: "", apiMessages).fold(
                onSuccess = { reply ->
                    messages = messages + ChatMessage(role = "assistant", content = reply)
                },
                onFailure = { e ->
                    error = e.message ?: "请求失败，请检查网络或 API Key"
                },
            )
            isLoading = false
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("AI 助手", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            TextButton(onClick = { messages = emptyList(); error = null }) {
                Text("清空对话", color = TextSecondary, fontSize = 13.sp)
            }
            TextButton(onClick = {
                scope.launch { ApiKeyStore.clear(context) }
                apiKey = null
                messages = emptyList()
                error = null
            }) {
                Text("更换Key", color = TextSecondary, fontSize = 13.sp)
            }
        }

        QuickQuestionsRow(onAsk = { send(it) })

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            reverseLayout = true,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (isLoading) {
                item { ChatBubble(ChatMessage("assistant", "正在思考…")) }
            }
            if (error != null) {
                item {
                    Text(
                        error.orEmpty(),
                        color = com.privacyguard.ui.theme.DangerRed,
                        fontSize = 13.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(CardBrush)
                            .padding(12.dp),
                    )
                }
            }
            items(messages.asReversed()) { msg -> ChatBubble(msg) }
        }

        InputBar(input = input, enabled = !isLoading, onInputChange = { input = it }, onSend = { send(input) })
    }
}

@Composable
private fun QuickQuestionsRow(onAsk: (String) -> Unit) {
    val questions = listOf(
        "我的隐私风险高吗？",
        "哪些权限最危险？",
        "如何减少权限滥用？",
        "广告跳过怎么用？",
    )
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(questions) { q ->
            Text(
                text = q,
                color = TextPrimary,
                fontSize = 12.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(PrimaryBlue.copy(alpha = 0.15f))
                    .padding(horizontal = 12.dp, vertical = 7.dp),
            )
        }
    }
}

@Composable
private fun ChatBubble(msg: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (msg.isUser) 16.dp else 4.dp,
                        bottomEnd = if (msg.isUser) 4.dp else 16.dp,
                    )
                )
                .then(
                    if (msg.isUser) Modifier.background(PrimaryBlue)
                    else Modifier.background(CardBrush)
                )
                .padding(12.dp),
        ) {
            Text(msg.content, color = TextPrimary, fontSize = 14.sp, lineHeight = 20.sp)
        }
    }
}

@Composable
private fun InputBar(
    input: String,
    enabled: Boolean,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("输入隐私问题…", color = TextSecondary, fontSize = 14.sp) },
            maxLines = 3,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryBlue,
                unfocusedBorderColor = TextSecondary,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = PrimaryBlue,
            ),
        )
        Spacer(Modifier.width(8.dp))
        Button(
            onClick = onSend,
            enabled = enabled && input.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
        ) {
            Text("发送", color = TextPrimary)
        }
    }
}

@Composable
private fun ApiKeySetup(onSave: (String) -> Unit) {
    var key by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Spacer(Modifier.height(16.dp))
        Text("AI 助手", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("首次使用需设置 DeepSeek API Key", color = TextSecondary, fontSize = 13.sp)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(CardBrush)
                .padding(16.dp),
        ) {
            Text("DeepSeek API Key", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = key,
                onValueChange = { key = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("sk-…", color = TextSecondary) },
                visualTransformation = PasswordVisualTransformation(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryBlue,
                    unfocusedBorderColor = TextSecondary,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    cursorColor = PrimaryBlue,
                ),
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "在 platform.deepseek.com 注册后创建 API Key。Key 将用系统 Keystore 加密后仅保存在本机。",
                color = TextSecondary,
                fontSize = 11.sp,
            )
        }

        Button(
            onClick = { if (key.isNotBlank()) onSave(key.trim()) },
            enabled = key.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("保存并开始", color = TextPrimary)
        }
    }
}

private fun buildPrivacyContext(apps: List<AppInfo>): String {
    if (apps.isEmpty()) return "（暂无扫描数据）"
    val health = RiskCalculator.calculateHealthScore(apps)
    val highRisk = apps.filter { it.riskLevel == RiskLevel.HIGH }
    val granted = apps.count { it.grantedDangerousPermissions.isNotEmpty() }
    val topPerms = RiskCalculator.buildPermissionHotList(apps).take(3)
        .joinToString("、") { it.label }
    val highNames = highRisk.take(5).joinToString("、") { it.appName }
    return "整体隐私健康分 $health，共扫描 ${apps.size} 个应用，高危 ${highRisk.size} 个，" +
        "已授权敏感权限的应用 $granted 个，权限热度前三：$topPerms。" +
        "高危应用示例：${highNames.ifBlank { "无" }}。"
}

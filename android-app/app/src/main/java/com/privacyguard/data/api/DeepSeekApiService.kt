package com.privacyguard.data.api

import com.privacyguard.data.model.ChatMessage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * DeepSeek 对话接口（OpenAI 兼容 /chat/completions）。
 *
 * 不引入 OkHttp/Retrofit，直接用 HttpURLConnection + org.json，
 * 避免额外依赖，保持项目轻量。
 */
object DeepSeekApiService {

    private const val ENDPOINT = "https://api.deepseek.com/chat/completions"
    const val DEFAULT_MODEL = "deepseek-chat"

    /**
     * 发起一次对话，返回 AI 回复文本。
     * 成功返回 Result.success，失败返回 Result.failure（异常 message 为可读错误）。
     */
    suspend fun chat(
        apiKey: String,
        messages: List<ChatMessage>,
        model: String = DEFAULT_MODEL,
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val conn = URL(ENDPOINT).openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.connectTimeout = 30_000
            conn.readTimeout = 120_000
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/json")
            conn.setRequestProperty("Authorization", "Bearer $apiKey")

            val body = JSONObject().apply {
                put("model", model)
                put("stream", false)
                put("max_tokens", 2048)
                put("messages", JSONArray().apply {
                    for (m in messages) {
                        put(JSONObject().put("role", m.role).put("content", m.content))
                    }
                })
            }.toString()

            conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }

            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            conn.disconnect()

            if (code !in 200..299) {
                Result.failure(Exception(parseError(text, code)))
            } else {
                val root = JSONObject(text)
                val content = root.getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content")
                Result.success(content.trim())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun parseError(body: String, code: Int): String = try {
        val root = JSONObject(body)
        val msg = root.optJSONObject("error")?.optString("message").orEmpty()
        "请求失败($code)：${msg.ifBlank { body.take(200) }}"
    } catch (_: Exception) {
        "请求失败($code)"
    }
}

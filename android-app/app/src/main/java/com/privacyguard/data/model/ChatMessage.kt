package com.privacyguard.data.model

/** 聊天消息。 */
data class ChatMessage(
    val role: String, // system / user / assistant
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
) {
    val isUser: Boolean get() = role == "user"
    val isAssistant: Boolean get() = role == "assistant"
}

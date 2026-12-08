package com.privacyguard.util

import android.content.Context

/** API Key 的持久化存取（密文存入 SharedPreferences）。 */
object ApiKeyStore {

    private const val PREFS = "ai_assistant"
    private const val KEY = "deepseek_api_key_enc"

    fun hasKey(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).contains(KEY)

    suspend fun save(context: Context, apiKey: String) {
        val enc = SecureApiKeyStore.encrypt(apiKey)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, enc).apply()
    }

    suspend fun get(context: Context): String? {
        val enc = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return null
        return SecureApiKeyStore.decrypt(enc)
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().remove(KEY).apply()
    }
}

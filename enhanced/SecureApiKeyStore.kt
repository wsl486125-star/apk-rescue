package com.privacyguard.util

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * DeepSeek API Key 安全存储工具。
 *
 * 现状问题：原 AiAssistantViewModel 用 DataStore 的 stringKey("deepseek_api_key")
 * 直接明文保存用户 API Key，任何能读应用私有数据的手段都可能拿到明文密钥。
 *
 * 本工具用 Android Keystore 生成一把「仅本应用可用、且永不离机」的 AES-256 密钥，
 * 以 AES/GCM 加密 API Key，密文（IV + ciphertext）Base64 后返回给调用方自行存入
 * DataStore。密钥材料本身由系统 Keystore 托管，无法被导出，即使密文泄露也无法解密。
 *
 * 用法（在 AiAssistantViewModel 中替换明文读写）：
 *   - 保存：val enc = SecureApiKeyStore.encrypt(key)  → 把 enc 写入 DataStore
 *   - 读取：val plain = SecureApiKeyStore.decrypt(enc) → 得到明文（失败返回 null）
 *
 * 加密/解密均为 IO 操作，已内部切换到 Dispatchers.IO，调用方无需自行切换线程。
 */
object SecureApiKeyStore {

    private const val KEYSTORE = "AndroidKeyStore"
    private const val KEY_ALIAS = "privacyguard_api_key"
    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private const val GCM_TAG_BITS = 128

    /**
     * 加密明文 API Key，返回 "Base64(iv):Base64(ciphertext)" 字符串。
     * 该字符串可安全存入 DataStore / 数据库。
     */
    suspend fun encrypt(plain: String): String = withContext(Dispatchers.IO) {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val ciphertext = cipher.doFinal(plain.toByteArray(Charsets.UTF_8))
        val iv = cipher.iv
        Base64.encodeToString(iv, Base64.NO_WRAP) + ":" +
                Base64.encodeToString(ciphertext, Base64.NO_WRAP)
    }

    /**
     * 解密由 [encrypt] 生成的字符串，返回明文；解密失败返回 null。
     */
    suspend fun decrypt(encoded: String): String? = withContext(Dispatchers.IO) {
        try {
            val parts = encoded.split(":")
            if (parts.size != 2) return@withContext null
            val iv = Base64.decode(parts[0], Base64.NO_WRAP)
            val ciphertext = Base64.decode(parts[1], Base64.NO_WRAP)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(GCM_TAG_BITS, iv))
            String(cipher.doFinal(ciphertext), Charsets.UTF_8)
        } catch (_: Exception) {
            null
        }
    }

    /**
     * 从 Android Keystore 取密钥；不存在则生成一把 AES-256-GCM 密钥。
     * 密钥保存在系统 Keystore，应用卸载后随系统清理，不可导出。
     */
    private fun getOrCreateKey(): SecretKey {
        val keyStore = KeyStore.getInstance(KEYSTORE).apply { load(null) }
        (keyStore.getKey(KEY_ALIAS, null) as? SecretKey)?.let { return it }

        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, KEYSTORE)
        generator.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build()
        )
        return generator.generateKey()
    }
}

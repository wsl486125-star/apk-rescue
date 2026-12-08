package com.privacyguard.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * 开屏广告拦截的可配置项（持久化于 DataStore "settings"）。
 *
 * 服务端在 onServiceConnected 时把 [adSkipConfigFlow] 收集到内存 @Volatile 变量，
 * 热路径（onAccessibilityEvent）同步读，避免每次请求都走 DataStore 异步读。
 *
 * 默认值与增强版服务首发行为一致。
 */
data class AdSkipConfig(
    /** 角落图标启发式：无文字命中时，按 右上/右下角 + 小尺寸 + 图片/按钮类 + 可点击 识别跳过按钮。 */
    val enableIconHeuristic: Boolean = true,
    /** 返回手势兜底：找不到跳过按钮时，在广告典型展示期执行一次 GLOBAL_ACTION_BACK。 */
    val enableBackFallback: Boolean = true,
    /** 开屏窗口判定时长（毫秒）：仅应用切换后该时长内的窗口才视为可能开屏广告。 */
    val splashWindowMs: Int = DEFAULT_SPLASH_MS,
    /** 用户追加的忽略包名（除系统 UI / 输入法 / 自身外）。 */
    val extraIgnoredPackages: Set<String> = emptySet(),
) {
    companion object {
        const val DEFAULT_SPLASH_MS = 8_000
    }
}

private val KEY_ICON_HEURISTIC = booleanPreferencesKey("adskip_icon_heuristic")
private val KEY_BACK_FALLBACK = booleanPreferencesKey("adskip_back_fallback")
private val KEY_SPLASH_MS = intPreferencesKey("adskip_splash_window_ms")
private val KEY_IGNORED_PACKAGES = stringSetPreferencesKey("adskip_ignored_packages")

/** 配置 Flow：UI 与服务都从这里读。 */
val DataStore<Preferences>.adSkipConfigFlow: Flow<AdSkipConfig>
    get() = data.map { p ->
        AdSkipConfig(
            enableIconHeuristic = p[KEY_ICON_HEURISTIC] ?: true,
            enableBackFallback = p[KEY_BACK_FALLBACK] ?: true,
            splashWindowMs = p[KEY_SPLASH_MS] ?: AdSkipConfig.DEFAULT_SPLASH_MS,
            extraIgnoredPackages = p[KEY_IGNORED_PACKAGES] ?: emptySet(),
        )
    }

suspend fun DataStore<Preferences>.setAdSkipIconHeuristic(enabled: Boolean) =
    edit { it[KEY_ICON_HEURISTIC] = enabled }

suspend fun DataStore<Preferences>.setAdSkipBackFallback(enabled: Boolean) =
    edit { it[KEY_BACK_FALLBACK] = enabled }

/** 限制在 2~15 秒，避免不合理值。 */
suspend fun DataStore<Preferences>.setAdSkipSplashWindowMs(ms: Int) =
    edit { it[KEY_SPLASH_MS] = ms.coerceIn(2_000, 15_000) }

suspend fun DataStore<Preferences>.addIgnoredPackage(pkg: String) =
    edit { it[KEY_IGNORED_PACKAGES] = (it[KEY_IGNORED_PACKAGES] ?: emptySet()) + pkg }

suspend fun DataStore<Preferences>.removeIgnoredPackage(pkg: String) =
    edit { it[KEY_IGNORED_PACKAGES] = (it[KEY_IGNORED_PACKAGES] ?: emptySet()) - pkg }

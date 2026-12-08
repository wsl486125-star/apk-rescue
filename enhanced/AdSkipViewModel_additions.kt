// =============================================================================
// 这是粘贴到现有 com.privacyguard.ui.viewmodel.AdSkipViewModel 类体内的增量代码，
// 不是独立编译单元。现有构造函数已注入 dataStore: DataStore<Preferences>，直接复用。
//
// 需要在文件顶部补充的 import：
//   import androidx.compose.runtime.*   // 若用 collectAsState 则在 Screen 侧
//   import com.privacyguard.data.AdSkipConfig
//   import com.privacyguard.data.adSkipConfigFlow
//   import com.privacyguard.data.setAdSkipBackFallback
//   import com.privacyguard.data.setAdSkipIconHeuristic
//   import com.privacyguard.data.setAdSkipSplashWindowMs
//   import kotlinx.coroutines.flow.SharingStarted
//   import kotlinx.coroutines.flow.StateFlow
//   import kotlinx.coroutines.flow.stateIn
//   import kotlinx.coroutines.launch   // 现有 VM 已用到，可能已 import
// =============================================================================

    /** 开屏广告拦截配置（UI 绑定用）。 */
    val config: StateFlow<AdSkipConfig> =
        dataStore.adSkipConfigFlow.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = AdSkipConfig(),
        )

    /** 切换：图标式跳过按钮识别。 */
    fun toggleIconHeuristic(enabled: Boolean) {
        viewModelScope.launch { dataStore.setAdSkipIconHeuristic(enabled) }
    }

    /** 切换：返回手势兜底。 */
    fun toggleBackFallback(enabled: Boolean) {
        viewModelScope.launch { dataStore.setAdSkipBackFallback(enabled) }
    }

    /** 设置：开屏窗口判定时长（秒，服务端内部会钳制到 2~15s 并转成毫秒）。 */
    fun setSplashWindowSeconds(seconds: Int) {
        viewModelScope.launch { dataStore.setAdSkipSplashWindowMs(seconds * 1000) }
    }

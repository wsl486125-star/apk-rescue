// =============================================================================
// 报告趋势追踪增量（P2）—— 粘贴到 ReportViewModel 类体
//
// 依赖：enhanced/PrivacyTrendStore.kt（自包含，放 com.privacyguard.data 包）
//
// 需要在 ReportViewModel 文件顶部补充的 import：
//   import com.privacyguard.data.TrendPoint
//   import com.privacyguard.data.healthTrendFlow
//   import com.privacyguard.data.recordHealthScore
//   import androidx.datastore.core.DataStore
//   import androidx.datastore.preferences.core.Preferences
//   import kotlinx.coroutines.flow.SharingStarted
//   import kotlinx.coroutines.flow.StateFlow
//   import kotlinx.coroutines.flow.stateIn
//
// 构造函数需要新增注入 DataStore<Preferences>（现有工程已通过 Hilt 提供 @Singleton 实例，
// 直接加一个构造参数即可）：
//   class ReportViewModel @Inject constructor(
//       ...,
//       private val dataStore: DataStore<Preferences>,
//   )
// =============================================================================

    /** 健康分历史趋势（供报告页折线图/趋势列表使用）。 */
    val healthTrend: StateFlow<List<TrendPoint>> =
        dataStore.healthTrendFlow.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList(),
        )

    /**
     * 在生成报告成功后调用，记录本次健康分，形成历史趋势。
     * 应在 generateReport 协程里、成功 setValue(Success) 之后、写 OperationLog 之前调用。
     */
    private fun recordHealthScore(score: Int) {
        viewModelScope.launch { dataStore.recordHealthScore(score) }
    }

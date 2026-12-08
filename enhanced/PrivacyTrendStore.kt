package com.privacyguard.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * 隐私健康分趋势存储（P2）。
 *
 * 现状问题：ReportViewModel 生成报告后只落一条 OperationLog 文本，
 * 每次报告都是「静态快照」，用户无法看到「本周 vs 上月」的风险变化趋势，
 * 也就没有持续使用报告功能的动力。
 *
 * 本工具用 DataStore（复用现有 "settings" 实例）持久化健康分历史快照，
 * 以紧凑字符串 "ts:score,ts:score,..." 存储，避免为此引入新的 Room 表/DAO/DI 与
 * 数据库迁移（Room 加表需 bump 版本 + migration）。DataStore 对少量时序数据足够。
 *
 * 用法：
 *   - 生成报告成功后调用 dataStore.recordHealthScore(healthScore) 记录本次分数
 *   - UI 层通过 dataStore.healthTrendFlow 观察趋势
 *
 * 数据点默认保留最近 [DEFAULT_MAX_POINTS] 条，避免无限增长。
 */

data class TrendPoint(
    val timestamp: Long,
    val healthScore: Int,
)

private val KEY_HEALTH_TREND = stringPreferencesKey("health_score_trend")

const val DEFAULT_MAX_POINTS = 60

val DataStore<Preferences>.healthTrendFlow: Flow<List<TrendPoint>>
    get() = data.map { prefs -> parseTrend(prefs[KEY_HEALTH_TREND] ?: "") }

suspend fun DataStore<Preferences>.recordHealthScore(score: Int, maxPoints: Int = DEFAULT_MAX_POINTS) {
    edit { prefs ->
        val list = parseTrend(prefs[KEY_HEALTH_TREND] ?: "").toMutableList()
        list.add(TrendPoint(System.currentTimeMillis(), score))
        prefs[KEY_HEALTH_TREND] = serializeTrend(list.takeLast(maxPoints))
    }
}

/** 清理全部趋势（可选，供「清除数据」入口调用）。 */
suspend fun DataStore<Preferences>.clearHealthTrend() {
    edit { it.remove(KEY_HEALTH_TREND) }
}

private fun parseTrend(raw: String): List<TrendPoint> {
    if (raw.isBlank()) return emptyList()
    return raw.split(",").mapNotNull { token ->
        val parts = token.split(":")
        if (parts.size != 2) return@mapNotNull null
        val ts = parts[0].toLongOrNull() ?: return@mapNotNull null
        val score = parts[1].toIntOrNull() ?: return@mapNotNull null
        TrendPoint(ts, score)
    }
}

private fun serializeTrend(points: List<TrendPoint>): String =
    points.joinToString(",") { "${it.timestamp}:${it.healthScore}" }

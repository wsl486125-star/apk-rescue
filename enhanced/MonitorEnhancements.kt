// =============================================================================
// 监测增强补丁（P2）
//
// 本文件不是独立编译单元，包含两部分增量：
//
//  【A】扩展敏感权限 op 清单 + 补全中文标签映射
//       —— 替换 SensitivePermMonitor 类里的 targetOps 字段与 opStrToLabel 方法
//
//  【B】自适应轮询（节电）—— 替换 MonitorViewModel.startMonitor 里的固定间隔轮询
//       —— 前台活跃时密集采样，静止时降频，减少后台耗电
//
// 需要补充的 import（按需合并到对应文件顶部）：
//   SensitivePermMonitor.kt:
//     （无额外 import，仍只用 String / List / LinkedHashMap）
//   MonitorViewModel.kt:
//     import kotlinx.coroutines.delay
//     import kotlinx.coroutines.flow.MutableStateFlow
//     import android.os.SystemClock
// =============================================================================

// ---------------------------------------------------------------------------
// 【A】SensitivePermMonitor 增量：替换 targetOps 与 opStrToLabel
// ---------------------------------------------------------------------------

// 替换原 targetOps（原仅 6 项），新增通话记录/拨号/发短信/传感器/日历等强隐私 op：
// 注意：AppOps 的 op 字符串形如 "android:record_audio"，是否可被 getPackagesForOps
// 查询取决于系统版本与权限状态；新增项在低版本可能查询不到，属正常（会被静默忽略）。
private val targetOps = listOf(
    // 原 6 项
    "android:camera",
    "android:record_audio",
    "android:fine_location",
    "android:coarse_location",
    "android:read_contacts",
    "android:read_sms",
    // 新增：通讯与传感器类
    "android:read_call_log",
    "android:call_phone",
    "android:send_sms",
    "android:body_sensors",
    "android:read_calendar",
    "android:write_calendar",
)

// 替换 opStrToLabel：补全上面所有 op 的中文标签，未命中回退原样返回。
// （原实现用了 switch-on-hashCode，Kotlin 侧直接写 when 即可）
private fun opStrToLabel(opStr: String): String = when (opStr) {
    "android:camera" -> "摄像头"
    "android:record_audio" -> "麦克风"
    "android:fine_location" -> "精确定位"
    "android:coarse_location" -> "模糊定位"
    "android:read_contacts" -> "读取联系人"
    "android:read_sms" -> "读取短信"
    "android:read_call_log" -> "读取通话记录"
    "android:call_phone" -> "拨打电话"
    "android:send_sms" -> "发送短信"
    "android:body_sensors" -> "身体传感器"
    "android:read_calendar" -> "读取日历"
    "android:write_calendar" -> "写入日历"
    else -> opStr
}

// ---------------------------------------------------------------------------
// 【B】MonitorViewModel 自适应轮询（替换 startMonitor 里的死循环固定间隔逻辑）
// ---------------------------------------------------------------------------

// 设计：无 root 只能靠 AppOps 快照 diff 检测权限调用，轮询是不可避免的。
// 固定高频轮询最耗电；这里改为「前台切换后密集采样，静止后逐步降频」，
// 在不明显降低检测灵敏度的前提下显著省电。
//
// 在 startMonitor 的非 Demo 分支，把原来的死循环替换为下面结构（示意）：
//   monitorJob = viewModelScope.launch(Dispatchers.IO) {
//       var intervalMs = ACTIVE_POLL_MS
//       var lastForegroundPkg: String? = null
//       while (isActive) {
//           val events = sensitivePermMonitor.checkOnce()
//           if (events.isNotEmpty()) {
//               // 有事件 → 立即回到最密集采样
//               intervalMs = ACTIVE_POLL_MS
//               handleEvents(events)
//           } else {
//               // 无事件 → 判断前台是否切换，据此决定是否逐步降频
//               val fg = currentForegroundPackage()
//               if (fg != lastForegroundPkg) {
//                   lastForegroundPkg = fg
//                   intervalMs = ACTIVE_POLL_MS
//               } else {
//                   intervalMs = minOf(intervalMs * 2, IDLE_POLL_MS)
//               }
//           }
//           delay(intervalMs)
//       }
//   }

// 轮询间隔常量（建议放在 MonitorViewModel 的 companion object 中）：
// private const val ACTIVE_POLL_MS = 1_000L   // 前台活跃 / 检测到事件时的密集采样间隔
// private const val IDLE_POLL_MS = 8_000L     // 静止时的最长间隔（降频上限）

// 当前前台包名（用 UsageStats 或 ActivityManager 获取，简化示例）：
// private fun currentForegroundPackage(): String? {
//     // 生产实现应优先复用 AppScanRepository 已具备的 UsageStats 权限；
//     // 这里仅示意：可维护一个由无障碍服务（AdSkipAccessibilityService）更新的
//     // lastForegroundPackage 静态引用，避免再申请一次 UsageStats 查询。
//     return null
// }

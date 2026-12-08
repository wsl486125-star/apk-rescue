package com.privacyguard.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** 时间戳（毫秒）格式化为 "MM-dd HH:mm"。 */
fun formatTime(timestamp: Long): String {
    if (timestamp <= 0) return "--"
    return SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(Date(timestamp))
}

/** 时间戳（毫秒）格式化为 "HH:mm:ss"，用于实时事件展示。 */
fun formatClockTime(timestamp: Long): String {
    if (timestamp <= 0) return "--"
    return SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(timestamp))
}

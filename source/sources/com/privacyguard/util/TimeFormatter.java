package com.privacyguard.util;

import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: TimeFormatter.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"Lcom/privacyguard/util/TimeFormatter;", "", "<init>", "()V", "formatRelative", "", "timestamp", "", "formatSeconds", "seconds", "formatMinutes", "minutes", "formatFull", "formatShort", "getDateGroup", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class TimeFormatter {
    public static final int $stable = 0;
    public static final TimeFormatter INSTANCE = new TimeFormatter();

    private TimeFormatter() {
    }

    public final String formatRelative(long timestamp) {
        long now = System.currentTimeMillis();
        long diff = now - timestamp;
        if (diff < 60000) {
            return "刚刚";
        }
        if (diff < 3600000) {
            return (diff / 60000) + "分钟前";
        }
        if (diff < CalendarModelKt.MillisecondsIn24Hours) {
            return (diff / 3600000) + "小时前";
        }
        Calendar cal = Calendar.getInstance();
        Calendar nowCal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        if (cal.get(1) != nowCal.get(1) || cal.get(6) != nowCal.get(6) - 1) {
            int i = cal.get(2) + 1;
            int i2 = cal.get(5);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12))}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return i + "月" + i2 + "日 " + format;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String format2 = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12))}, 2));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return "昨天 " + format2;
    }

    public final String formatSeconds(long seconds) {
        if (seconds < 60) {
            return seconds + "秒";
        }
        long m = seconds / 60;
        long s = seconds % 60;
        if (m >= 60) {
            return (m / 60) + "小时" + (m % 60) + "分" + s + "秒";
        }
        return m + "分" + s + "秒";
    }

    public final String formatMinutes(long minutes) {
        long h = minutes / 60;
        long m = minutes % 60;
        return (h <= 0 || m <= 0) ? h > 0 ? h + "小时" : m + "分钟" : h + "小时" + m + "分钟";
    }

    public final String formatFull(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        int i = cal.get(2) + 1;
        int i2 = cal.get(5);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12))}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return i + "月" + i2 + "日 " + format;
    }

    public final String formatShort(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12))}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String getDateGroup(long timestamp) {
        Calendar now = Calendar.getInstance();
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        if (cal.get(1) == now.get(1) && cal.get(6) == now.get(6)) {
            return "今天";
        }
        if (cal.get(1) == now.get(1) && cal.get(6) == now.get(6) - 1) {
            return "昨天";
        }
        return (cal.get(2) + 1) + "月" + cal.get(5) + "日";
    }
}

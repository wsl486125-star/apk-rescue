package com.privacyguard.data.repository;

import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Calendar;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: UsageStatsRepository.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a,\u0010\u0007\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"addToHourly", "", "dist", "", "timestamp", "", "duration", "addToDaily", "daily", "", "", "getDayKey", "", "app"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class UsageStatsRepositoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void addToHourly(long[] dist, long timestamp, long duration) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        int hour = cal.get(11);
        dist[hour] = dist[hour] + duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addToDaily(Map<Integer, Long> map, long timestamp, long duration) {
        Calendar now = Calendar.getInstance();
        Calendar eventDay = Calendar.getInstance();
        eventDay.setTimeInMillis(timestamp);
        now.set(11, 0);
        now.set(12, 0);
        now.set(13, 0);
        now.set(14, 0);
        eventDay.set(11, 0);
        eventDay.set(12, 0);
        eventDay.set(13, 0);
        eventDay.set(14, 0);
        int dayOffset = (int) ((now.getTimeInMillis() - eventDay.getTimeInMillis()) / CalendarModelKt.MillisecondsIn24Hours);
        map.put(Integer.valueOf(dayOffset), Long.valueOf(map.getOrDefault(Integer.valueOf(dayOffset), 0L).longValue() + duration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDayKey(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        return cal.get(1) + "-" + cal.get(6);
    }
}

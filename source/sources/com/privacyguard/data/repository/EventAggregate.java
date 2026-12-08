package com.privacyguard.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: UsageStatsRepository.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/privacyguard/data/repository/EventAggregate;", "", "<init>", "()V", "foregroundTime", "", "getForegroundTime", "()J", "setForegroundTime", "(J)V", "backgroundTime", "getBackgroundTime", "setBackgroundTime", "launchCount", "", "getLaunchCount", "()I", "setLaunchCount", "(I)V", "activeDays", "", "", "getActiveDays", "()Ljava/util/Set;", "dailyUsage", "", "getDailyUsage", "()Ljava/util/Map;", "hourlyDistribution", "", "getHourlyDistribution", "()[J", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
final class EventAggregate {
    private long backgroundTime;
    private long foregroundTime;
    private int launchCount;
    private final Set<String> activeDays = new LinkedHashSet();
    private final Map<Integer, Long> dailyUsage = new LinkedHashMap();
    private final long[] hourlyDistribution = new long[24];

    public final long getForegroundTime() {
        return this.foregroundTime;
    }

    public final void setForegroundTime(long j) {
        this.foregroundTime = j;
    }

    public final long getBackgroundTime() {
        return this.backgroundTime;
    }

    public final void setBackgroundTime(long j) {
        this.backgroundTime = j;
    }

    public final int getLaunchCount() {
        return this.launchCount;
    }

    public final void setLaunchCount(int i) {
        this.launchCount = i;
    }

    public final Set<String> getActiveDays() {
        return this.activeDays;
    }

    public final Map<Integer, Long> getDailyUsage() {
        return this.dailyUsage;
    }

    public final long[] getHourlyDistribution() {
        return this.hourlyDistribution;
    }
}

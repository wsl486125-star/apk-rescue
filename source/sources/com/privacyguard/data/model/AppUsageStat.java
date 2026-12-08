package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppUsageStat.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\u0015\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u0093\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\bHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019¨\u00068"}, d2 = {"Lcom/privacyguard/data/model/AppUsageStat;", "", "packageName", "", "appName", "totalForegroundTime", "", "launchCount", "", "backgroundTime", "activeDays", "dailyUsage", "", "hourlyDistribution", "", "trafficRxBytes", "trafficTxBytes", "firstInstallTime", "lastUpdateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIJILjava/util/Map;Ljava/util/List;JJJJ)V", "getPackageName", "()Ljava/lang/String;", "getAppName", "getTotalForegroundTime", "()J", "getLaunchCount", "()I", "getBackgroundTime", "getActiveDays", "getDailyUsage", "()Ljava/util/Map;", "getHourlyDistribution", "()Ljava/util/List;", "getTrafficRxBytes", "getTrafficTxBytes", "getFirstInstallTime", "getLastUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class AppUsageStat {
    public static final int $stable = 8;
    private final int activeDays;
    private final String appName;
    private final long backgroundTime;
    private final Map<Integer, Long> dailyUsage;
    private final long firstInstallTime;
    private final List<Long> hourlyDistribution;
    private final long lastUpdateTime;
    private final int launchCount;
    private final String packageName;
    private final long totalForegroundTime;
    private final long trafficRxBytes;
    private final long trafficTxBytes;

    public static /* synthetic */ AppUsageStat copy$default(AppUsageStat appUsageStat, String str, String str2, long j, int i, long j2, int i2, Map map, List list, long j3, long j4, long j5, long j6, int i3, Object obj) {
        long j7;
        long j8;
        String str3;
        long j9;
        int i4;
        long j10;
        int i5;
        Map map2;
        List list2;
        long j11;
        long j12;
        String str4 = (i3 & 1) != 0 ? appUsageStat.packageName : str;
        String str5 = (i3 & 2) != 0 ? appUsageStat.appName : str2;
        long j13 = (i3 & 4) != 0 ? appUsageStat.totalForegroundTime : j;
        int i6 = (i3 & 8) != 0 ? appUsageStat.launchCount : i;
        long j14 = (i3 & 16) != 0 ? appUsageStat.backgroundTime : j2;
        int i7 = (i3 & 32) != 0 ? appUsageStat.activeDays : i2;
        Map map3 = (i3 & 64) != 0 ? appUsageStat.dailyUsage : map;
        List list3 = (i3 & 128) != 0 ? appUsageStat.hourlyDistribution : list;
        long j15 = (i3 & 256) != 0 ? appUsageStat.trafficRxBytes : j3;
        long j16 = (i3 & 512) != 0 ? appUsageStat.trafficTxBytes : j4;
        String str6 = str4;
        String str7 = str5;
        long j17 = (i3 & 1024) != 0 ? appUsageStat.firstInstallTime : j5;
        if ((i3 & 2048) != 0) {
            j8 = j17;
            j7 = appUsageStat.lastUpdateTime;
            j9 = j13;
            i4 = i6;
            j10 = j14;
            i5 = i7;
            map2 = map3;
            list2 = list3;
            j11 = j15;
            j12 = j16;
            str3 = str7;
        } else {
            j7 = j6;
            j8 = j17;
            str3 = str7;
            j9 = j13;
            i4 = i6;
            j10 = j14;
            i5 = i7;
            map2 = map3;
            list2 = list3;
            j11 = j15;
            j12 = j16;
        }
        return appUsageStat.copy(str6, str3, j9, i4, j10, i5, map2, list2, j11, j12, j8, j7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component10, reason: from getter */
    public final long getTrafficTxBytes() {
        return this.trafficTxBytes;
    }

    /* renamed from: component11, reason: from getter */
    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    /* renamed from: component12, reason: from getter */
    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTotalForegroundTime() {
        return this.totalForegroundTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLaunchCount() {
        return this.launchCount;
    }

    /* renamed from: component5, reason: from getter */
    public final long getBackgroundTime() {
        return this.backgroundTime;
    }

    /* renamed from: component6, reason: from getter */
    public final int getActiveDays() {
        return this.activeDays;
    }

    public final Map<Integer, Long> component7() {
        return this.dailyUsage;
    }

    public final List<Long> component8() {
        return this.hourlyDistribution;
    }

    /* renamed from: component9, reason: from getter */
    public final long getTrafficRxBytes() {
        return this.trafficRxBytes;
    }

    public final AppUsageStat copy(String packageName, String appName, long totalForegroundTime, int launchCount, long backgroundTime, int activeDays, Map<Integer, Long> dailyUsage, List<Long> hourlyDistribution, long trafficRxBytes, long trafficTxBytes, long firstInstallTime, long lastUpdateTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(dailyUsage, "dailyUsage");
        Intrinsics.checkNotNullParameter(hourlyDistribution, "hourlyDistribution");
        return new AppUsageStat(packageName, appName, totalForegroundTime, launchCount, backgroundTime, activeDays, dailyUsage, hourlyDistribution, trafficRxBytes, trafficTxBytes, firstInstallTime, lastUpdateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUsageStat)) {
            return false;
        }
        AppUsageStat appUsageStat = (AppUsageStat) other;
        return Intrinsics.areEqual(this.packageName, appUsageStat.packageName) && Intrinsics.areEqual(this.appName, appUsageStat.appName) && this.totalForegroundTime == appUsageStat.totalForegroundTime && this.launchCount == appUsageStat.launchCount && this.backgroundTime == appUsageStat.backgroundTime && this.activeDays == appUsageStat.activeDays && Intrinsics.areEqual(this.dailyUsage, appUsageStat.dailyUsage) && Intrinsics.areEqual(this.hourlyDistribution, appUsageStat.hourlyDistribution) && this.trafficRxBytes == appUsageStat.trafficRxBytes && this.trafficTxBytes == appUsageStat.trafficTxBytes && this.firstInstallTime == appUsageStat.firstInstallTime && this.lastUpdateTime == appUsageStat.lastUpdateTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.packageName.hashCode() * 31) + this.appName.hashCode()) * 31) + Long.hashCode(this.totalForegroundTime)) * 31) + Integer.hashCode(this.launchCount)) * 31) + Long.hashCode(this.backgroundTime)) * 31) + Integer.hashCode(this.activeDays)) * 31) + this.dailyUsage.hashCode()) * 31) + this.hourlyDistribution.hashCode()) * 31) + Long.hashCode(this.trafficRxBytes)) * 31) + Long.hashCode(this.trafficTxBytes)) * 31) + Long.hashCode(this.firstInstallTime)) * 31) + Long.hashCode(this.lastUpdateTime);
    }

    public String toString() {
        return "AppUsageStat(packageName=" + this.packageName + ", appName=" + this.appName + ", totalForegroundTime=" + this.totalForegroundTime + ", launchCount=" + this.launchCount + ", backgroundTime=" + this.backgroundTime + ", activeDays=" + this.activeDays + ", dailyUsage=" + this.dailyUsage + ", hourlyDistribution=" + this.hourlyDistribution + ", trafficRxBytes=" + this.trafficRxBytes + ", trafficTxBytes=" + this.trafficTxBytes + ", firstInstallTime=" + this.firstInstallTime + ", lastUpdateTime=" + this.lastUpdateTime + ")";
    }

    public AppUsageStat(String packageName, String appName, long totalForegroundTime, int launchCount, long backgroundTime, int activeDays, Map<Integer, Long> dailyUsage, List<Long> hourlyDistribution, long trafficRxBytes, long trafficTxBytes, long firstInstallTime, long lastUpdateTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(dailyUsage, "dailyUsage");
        Intrinsics.checkNotNullParameter(hourlyDistribution, "hourlyDistribution");
        this.packageName = packageName;
        this.appName = appName;
        this.totalForegroundTime = totalForegroundTime;
        this.launchCount = launchCount;
        this.backgroundTime = backgroundTime;
        this.activeDays = activeDays;
        this.dailyUsage = dailyUsage;
        this.hourlyDistribution = hourlyDistribution;
        this.trafficRxBytes = trafficRxBytes;
        this.trafficTxBytes = trafficTxBytes;
        this.firstInstallTime = firstInstallTime;
        this.lastUpdateTime = lastUpdateTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final long getTotalForegroundTime() {
        return this.totalForegroundTime;
    }

    public final int getLaunchCount() {
        return this.launchCount;
    }

    public final long getBackgroundTime() {
        return this.backgroundTime;
    }

    public final int getActiveDays() {
        return this.activeDays;
    }

    public final Map<Integer, Long> getDailyUsage() {
        return this.dailyUsage;
    }

    public final List<Long> getHourlyDistribution() {
        return this.hourlyDistribution;
    }

    public final long getTrafficRxBytes() {
        return this.trafficRxBytes;
    }

    public final long getTrafficTxBytes() {
        return this.trafficTxBytes;
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }
}

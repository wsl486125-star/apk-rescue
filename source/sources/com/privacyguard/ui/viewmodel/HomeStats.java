package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/privacyguard/ui/viewmodel/HomeStats;", "", "highRiskCount", "", "todayPermCallCount", "monthReportCount", "scannedAppCount", "<init>", "(IIII)V", "getHighRiskCount", "()I", "getTodayPermCallCount", "getMonthReportCount", "getScannedAppCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final /* data */ class HomeStats {
    public static final int $stable = 0;
    private final int highRiskCount;
    private final int monthReportCount;
    private final int scannedAppCount;
    private final int todayPermCallCount;

    public HomeStats() {
        this(0, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ HomeStats copy$default(HomeStats homeStats, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = homeStats.highRiskCount;
        }
        if ((i5 & 2) != 0) {
            i2 = homeStats.todayPermCallCount;
        }
        if ((i5 & 4) != 0) {
            i3 = homeStats.monthReportCount;
        }
        if ((i5 & 8) != 0) {
            i4 = homeStats.scannedAppCount;
        }
        return homeStats.copy(i, i2, i3, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHighRiskCount() {
        return this.highRiskCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTodayPermCallCount() {
        return this.todayPermCallCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMonthReportCount() {
        return this.monthReportCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getScannedAppCount() {
        return this.scannedAppCount;
    }

    public final HomeStats copy(int highRiskCount, int todayPermCallCount, int monthReportCount, int scannedAppCount) {
        return new HomeStats(highRiskCount, todayPermCallCount, monthReportCount, scannedAppCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeStats)) {
            return false;
        }
        HomeStats homeStats = (HomeStats) other;
        return this.highRiskCount == homeStats.highRiskCount && this.todayPermCallCount == homeStats.todayPermCallCount && this.monthReportCount == homeStats.monthReportCount && this.scannedAppCount == homeStats.scannedAppCount;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.highRiskCount) * 31) + Integer.hashCode(this.todayPermCallCount)) * 31) + Integer.hashCode(this.monthReportCount)) * 31) + Integer.hashCode(this.scannedAppCount);
    }

    public String toString() {
        return "HomeStats(highRiskCount=" + this.highRiskCount + ", todayPermCallCount=" + this.todayPermCallCount + ", monthReportCount=" + this.monthReportCount + ", scannedAppCount=" + this.scannedAppCount + ")";
    }

    public HomeStats(int highRiskCount, int todayPermCallCount, int monthReportCount, int scannedAppCount) {
        this.highRiskCount = highRiskCount;
        this.todayPermCallCount = todayPermCallCount;
        this.monthReportCount = monthReportCount;
        this.scannedAppCount = scannedAppCount;
    }

    public /* synthetic */ HomeStats(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public final int getHighRiskCount() {
        return this.highRiskCount;
    }

    public final int getTodayPermCallCount() {
        return this.todayPermCallCount;
    }

    public final int getMonthReportCount() {
        return this.monthReportCount;
    }

    public final int getScannedAppCount() {
        return this.scannedAppCount;
    }
}

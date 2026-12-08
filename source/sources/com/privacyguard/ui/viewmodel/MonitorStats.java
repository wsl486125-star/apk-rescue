package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: MonitorStats.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/privacyguard/ui/viewmodel/MonitorStats;", "", "checkCount", "", "callCount", "appCount", "<init>", "(III)V", "getCheckCount", "()I", "getCallCount", "getAppCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final /* data */ class MonitorStats {
    public static final int $stable = 0;
    private final int appCount;
    private final int callCount;
    private final int checkCount;

    public MonitorStats() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ MonitorStats copy$default(MonitorStats monitorStats, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = monitorStats.checkCount;
        }
        if ((i4 & 2) != 0) {
            i2 = monitorStats.callCount;
        }
        if ((i4 & 4) != 0) {
            i3 = monitorStats.appCount;
        }
        return monitorStats.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCheckCount() {
        return this.checkCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCallCount() {
        return this.callCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getAppCount() {
        return this.appCount;
    }

    public final MonitorStats copy(int checkCount, int callCount, int appCount) {
        return new MonitorStats(checkCount, callCount, appCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonitorStats)) {
            return false;
        }
        MonitorStats monitorStats = (MonitorStats) other;
        return this.checkCount == monitorStats.checkCount && this.callCount == monitorStats.callCount && this.appCount == monitorStats.appCount;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.checkCount) * 31) + Integer.hashCode(this.callCount)) * 31) + Integer.hashCode(this.appCount);
    }

    public String toString() {
        return "MonitorStats(checkCount=" + this.checkCount + ", callCount=" + this.callCount + ", appCount=" + this.appCount + ")";
    }

    public MonitorStats(int checkCount, int callCount, int appCount) {
        this.checkCount = checkCount;
        this.callCount = callCount;
        this.appCount = appCount;
    }

    public /* synthetic */ MonitorStats(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getCheckCount() {
        return this.checkCount;
    }

    public final int getCallCount() {
        return this.callCount;
    }

    public final int getAppCount() {
        return this.appCount;
    }
}

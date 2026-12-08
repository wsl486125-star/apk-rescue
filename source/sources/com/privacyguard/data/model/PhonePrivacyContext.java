package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhonePrivacyContext.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/privacyguard/data/model/PhonePrivacyContext;", "", "healthScore", "", "totalApps", "highRiskCount", "todayCallCount", "reportCount", "highRiskApps", "", "Lcom/privacyguard/data/model/HighRiskAppBrief;", "<init>", "(IIIIILjava/util/List;)V", "getHealthScore", "()I", "getTotalApps", "getHighRiskCount", "getTodayCallCount", "getReportCount", "getHighRiskApps", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class PhonePrivacyContext {
    public static final int $stable = 8;
    private final int healthScore;
    private final List<HighRiskAppBrief> highRiskApps;
    private final int highRiskCount;
    private final int reportCount;
    private final int todayCallCount;
    private final int totalApps;

    public static /* synthetic */ PhonePrivacyContext copy$default(PhonePrivacyContext phonePrivacyContext, int i, int i2, int i3, int i4, int i5, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = phonePrivacyContext.healthScore;
        }
        if ((i6 & 2) != 0) {
            i2 = phonePrivacyContext.totalApps;
        }
        if ((i6 & 4) != 0) {
            i3 = phonePrivacyContext.highRiskCount;
        }
        if ((i6 & 8) != 0) {
            i4 = phonePrivacyContext.todayCallCount;
        }
        if ((i6 & 16) != 0) {
            i5 = phonePrivacyContext.reportCount;
        }
        if ((i6 & 32) != 0) {
            list = phonePrivacyContext.highRiskApps;
        }
        int i7 = i5;
        List list2 = list;
        return phonePrivacyContext.copy(i, i2, i3, i4, i7, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHealthScore() {
        return this.healthScore;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalApps() {
        return this.totalApps;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHighRiskCount() {
        return this.highRiskCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTodayCallCount() {
        return this.todayCallCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getReportCount() {
        return this.reportCount;
    }

    public final List<HighRiskAppBrief> component6() {
        return this.highRiskApps;
    }

    public final PhonePrivacyContext copy(int healthScore, int totalApps, int highRiskCount, int todayCallCount, int reportCount, List<HighRiskAppBrief> highRiskApps) {
        Intrinsics.checkNotNullParameter(highRiskApps, "highRiskApps");
        return new PhonePrivacyContext(healthScore, totalApps, highRiskCount, todayCallCount, reportCount, highRiskApps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhonePrivacyContext)) {
            return false;
        }
        PhonePrivacyContext phonePrivacyContext = (PhonePrivacyContext) other;
        return this.healthScore == phonePrivacyContext.healthScore && this.totalApps == phonePrivacyContext.totalApps && this.highRiskCount == phonePrivacyContext.highRiskCount && this.todayCallCount == phonePrivacyContext.todayCallCount && this.reportCount == phonePrivacyContext.reportCount && Intrinsics.areEqual(this.highRiskApps, phonePrivacyContext.highRiskApps);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.healthScore) * 31) + Integer.hashCode(this.totalApps)) * 31) + Integer.hashCode(this.highRiskCount)) * 31) + Integer.hashCode(this.todayCallCount)) * 31) + Integer.hashCode(this.reportCount)) * 31) + this.highRiskApps.hashCode();
    }

    public String toString() {
        return "PhonePrivacyContext(healthScore=" + this.healthScore + ", totalApps=" + this.totalApps + ", highRiskCount=" + this.highRiskCount + ", todayCallCount=" + this.todayCallCount + ", reportCount=" + this.reportCount + ", highRiskApps=" + this.highRiskApps + ")";
    }

    public PhonePrivacyContext(int healthScore, int totalApps, int highRiskCount, int todayCallCount, int reportCount, List<HighRiskAppBrief> highRiskApps) {
        Intrinsics.checkNotNullParameter(highRiskApps, "highRiskApps");
        this.healthScore = healthScore;
        this.totalApps = totalApps;
        this.highRiskCount = highRiskCount;
        this.todayCallCount = todayCallCount;
        this.reportCount = reportCount;
        this.highRiskApps = highRiskApps;
    }

    public final int getHealthScore() {
        return this.healthScore;
    }

    public final int getTotalApps() {
        return this.totalApps;
    }

    public final int getHighRiskCount() {
        return this.highRiskCount;
    }

    public final int getTodayCallCount() {
        return this.todayCallCount;
    }

    public final int getReportCount() {
        return this.reportCount;
    }

    public final List<HighRiskAppBrief> getHighRiskApps() {
        return this.highRiskApps;
    }
}

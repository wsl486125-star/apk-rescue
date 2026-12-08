package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhonePrivacyContext.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/privacyguard/data/model/HighRiskAppBrief;", "", "appName", "", "riskScore", "", "<init>", "(Ljava/lang/String;I)V", "getAppName", "()Ljava/lang/String;", "getRiskScore", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class HighRiskAppBrief {
    public static final int $stable = 0;
    private final String appName;
    private final int riskScore;

    public static /* synthetic */ HighRiskAppBrief copy$default(HighRiskAppBrief highRiskAppBrief, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = highRiskAppBrief.appName;
        }
        if ((i2 & 2) != 0) {
            i = highRiskAppBrief.riskScore;
        }
        return highRiskAppBrief.copy(str, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRiskScore() {
        return this.riskScore;
    }

    public final HighRiskAppBrief copy(String appName, int riskScore) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        return new HighRiskAppBrief(appName, riskScore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HighRiskAppBrief)) {
            return false;
        }
        HighRiskAppBrief highRiskAppBrief = (HighRiskAppBrief) other;
        return Intrinsics.areEqual(this.appName, highRiskAppBrief.appName) && this.riskScore == highRiskAppBrief.riskScore;
    }

    public int hashCode() {
        return (this.appName.hashCode() * 31) + Integer.hashCode(this.riskScore);
    }

    public String toString() {
        return "HighRiskAppBrief(appName=" + this.appName + ", riskScore=" + this.riskScore + ")";
    }

    public HighRiskAppBrief(String appName, int riskScore) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.appName = appName;
        this.riskScore = riskScore;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getRiskScore() {
        return this.riskScore;
    }
}

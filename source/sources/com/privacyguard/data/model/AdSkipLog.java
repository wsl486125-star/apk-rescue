package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdSkipLog.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/privacyguard/data/model/AdSkipLog;", "", "id", "", "appPackage", "", "appName", "skipTime", "timeSavedSeconds", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;JI)V", "getId", "()J", "getAppPackage", "()Ljava/lang/String;", "getAppName", "getSkipTime", "getTimeSavedSeconds", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class AdSkipLog {
    public static final int $stable = 0;
    private final String appName;
    private final String appPackage;
    private final long id;
    private final long skipTime;
    private final int timeSavedSeconds;

    public static /* synthetic */ AdSkipLog copy$default(AdSkipLog adSkipLog, long j, String str, String str2, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = adSkipLog.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            str = adSkipLog.appPackage;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = adSkipLog.appName;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            j2 = adSkipLog.skipTime;
        }
        long j4 = j2;
        if ((i2 & 16) != 0) {
            i = adSkipLog.timeSavedSeconds;
        }
        return adSkipLog.copy(j3, str3, str4, j4, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppPackage() {
        return this.appPackage;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component4, reason: from getter */
    public final long getSkipTime() {
        return this.skipTime;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTimeSavedSeconds() {
        return this.timeSavedSeconds;
    }

    public final AdSkipLog copy(long id, String appPackage, String appName, long skipTime, int timeSavedSeconds) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        Intrinsics.checkNotNullParameter(appName, "appName");
        return new AdSkipLog(id, appPackage, appName, skipTime, timeSavedSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdSkipLog)) {
            return false;
        }
        AdSkipLog adSkipLog = (AdSkipLog) other;
        return this.id == adSkipLog.id && Intrinsics.areEqual(this.appPackage, adSkipLog.appPackage) && Intrinsics.areEqual(this.appName, adSkipLog.appName) && this.skipTime == adSkipLog.skipTime && this.timeSavedSeconds == adSkipLog.timeSavedSeconds;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.appPackage.hashCode()) * 31) + this.appName.hashCode()) * 31) + Long.hashCode(this.skipTime)) * 31) + Integer.hashCode(this.timeSavedSeconds);
    }

    public String toString() {
        return "AdSkipLog(id=" + this.id + ", appPackage=" + this.appPackage + ", appName=" + this.appName + ", skipTime=" + this.skipTime + ", timeSavedSeconds=" + this.timeSavedSeconds + ")";
    }

    public AdSkipLog(long id, String appPackage, String appName, long skipTime, int timeSavedSeconds) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.id = id;
        this.appPackage = appPackage;
        this.appName = appName;
        this.skipTime = skipTime;
        this.timeSavedSeconds = timeSavedSeconds;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AdSkipLog(long r9, java.lang.String r11, java.lang.String r12, long r13, int r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 1
            if (r0 == 0) goto L8
            r9 = 0
            r1 = r9
            goto L9
        L8:
            r1 = r9
        L9:
            r9 = r16 & 16
            if (r9 == 0) goto L10
            r9 = 5
            r7 = r9
            goto L11
        L10:
            r7 = r15
        L11:
            r0 = r8
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r3, r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.data.model.AdSkipLog.<init>(long, java.lang.String, java.lang.String, long, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final long getId() {
        return this.id;
    }

    public final String getAppPackage() {
        return this.appPackage;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final long getSkipTime() {
        return this.skipTime;
    }

    public final int getTimeSavedSeconds() {
        return this.timeSavedSeconds;
    }
}

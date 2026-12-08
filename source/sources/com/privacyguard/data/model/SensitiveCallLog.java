package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SensitiveCallLog.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/privacyguard/data/model/SensitiveCallLog;", "", "id", "", "packageName", "", "appName", "permissionLabel", "callTime", "insertTime", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()J", "getPackageName", "()Ljava/lang/String;", "getAppName", "getPermissionLabel", "getCallTime", "getInsertTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class SensitiveCallLog {
    public static final int $stable = 0;
    private final String appName;
    private final long callTime;
    private final long id;
    private final long insertTime;
    private final String packageName;
    private final String permissionLabel;

    public static /* synthetic */ SensitiveCallLog copy$default(SensitiveCallLog sensitiveCallLog, long j, String str, String str2, String str3, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sensitiveCallLog.id;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            str = sensitiveCallLog.packageName;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = sensitiveCallLog.appName;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = sensitiveCallLog.permissionLabel;
        }
        return sensitiveCallLog.copy(j4, str4, str5, str3, (i & 16) != 0 ? sensitiveCallLog.callTime : j2, (i & 32) != 0 ? sensitiveCallLog.insertTime : j3);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final long getCallTime() {
        return this.callTime;
    }

    /* renamed from: component6, reason: from getter */
    public final long getInsertTime() {
        return this.insertTime;
    }

    public final SensitiveCallLog copy(long id, String packageName, String appName, String permissionLabel, long callTime, long insertTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        return new SensitiveCallLog(id, packageName, appName, permissionLabel, callTime, insertTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensitiveCallLog)) {
            return false;
        }
        SensitiveCallLog sensitiveCallLog = (SensitiveCallLog) other;
        return this.id == sensitiveCallLog.id && Intrinsics.areEqual(this.packageName, sensitiveCallLog.packageName) && Intrinsics.areEqual(this.appName, sensitiveCallLog.appName) && Intrinsics.areEqual(this.permissionLabel, sensitiveCallLog.permissionLabel) && this.callTime == sensitiveCallLog.callTime && this.insertTime == sensitiveCallLog.insertTime;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + this.packageName.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.permissionLabel.hashCode()) * 31) + Long.hashCode(this.callTime)) * 31) + Long.hashCode(this.insertTime);
    }

    public String toString() {
        return "SensitiveCallLog(id=" + this.id + ", packageName=" + this.packageName + ", appName=" + this.appName + ", permissionLabel=" + this.permissionLabel + ", callTime=" + this.callTime + ", insertTime=" + this.insertTime + ")";
    }

    public SensitiveCallLog(long id, String packageName, String appName, String permissionLabel, long callTime, long insertTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        this.id = id;
        this.packageName = packageName;
        this.appName = appName;
        this.permissionLabel = permissionLabel;
        this.callTime = callTime;
        this.insertTime = insertTime;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SensitiveCallLog(long r11, java.lang.String r13, java.lang.String r14, java.lang.String r15, long r16, long r18, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20 & 1
            if (r0 == 0) goto L8
            r11 = 0
            r1 = r11
            goto L9
        L8:
            r1 = r11
        L9:
            r0 = r10
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r8 = r18
            r0.<init>(r1, r3, r4, r5, r6, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.data.model.SensitiveCallLog.<init>(long, java.lang.String, java.lang.String, java.lang.String, long, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final long getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    public final long getCallTime() {
        return this.callTime;
    }

    public final long getInsertTime() {
        return this.insertTime;
    }
}

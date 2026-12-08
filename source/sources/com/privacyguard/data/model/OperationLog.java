package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperationLog.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/privacyguard/data/model/OperationLog;", "", "id", "", "appPackage", "", "appName", "operationType", "detail", "timestamp", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()J", "getAppPackage", "()Ljava/lang/String;", "getAppName", "getOperationType", "getDetail", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class OperationLog {
    public static final int $stable = 0;
    private final String appName;
    private final String appPackage;
    private final String detail;
    private final long id;
    private final String operationType;
    private final long timestamp;

    public static /* synthetic */ OperationLog copy$default(OperationLog operationLog, long j, String str, String str2, String str3, String str4, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = operationLog.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = operationLog.appPackage;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = operationLog.appName;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = operationLog.operationType;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = operationLog.detail;
        }
        return operationLog.copy(j3, str5, str6, str7, str4, (i & 32) != 0 ? operationLog.timestamp : j2);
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
    public final String getOperationType() {
        return this.operationType;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final OperationLog copy(long id, String appPackage, String appName, String operationType, String detail, long timestamp) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new OperationLog(id, appPackage, appName, operationType, detail, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperationLog)) {
            return false;
        }
        OperationLog operationLog = (OperationLog) other;
        return this.id == operationLog.id && Intrinsics.areEqual(this.appPackage, operationLog.appPackage) && Intrinsics.areEqual(this.appName, operationLog.appName) && Intrinsics.areEqual(this.operationType, operationLog.operationType) && Intrinsics.areEqual(this.detail, operationLog.detail) && this.timestamp == operationLog.timestamp;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + this.appPackage.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.operationType.hashCode()) * 31) + this.detail.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "OperationLog(id=" + this.id + ", appPackage=" + this.appPackage + ", appName=" + this.appName + ", operationType=" + this.operationType + ", detail=" + this.detail + ", timestamp=" + this.timestamp + ")";
    }

    public OperationLog(long id, String appPackage, String appName, String operationType, String detail, long timestamp) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.id = id;
        this.appPackage = appPackage;
        this.appName = appName;
        this.operationType = operationType;
        this.detail = detail;
        this.timestamp = timestamp;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ OperationLog(long r10, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, long r16, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18 & 1
            if (r0 == 0) goto L8
            r10 = 0
            r1 = r10
            goto L9
        L8:
            r1 = r10
        L9:
            r0 = r9
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.data.model.OperationLog.<init>(long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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

    public final String getOperationType() {
        return this.operationType;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}

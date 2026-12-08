package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PermCallEvent.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/privacyguard/data/model/PermCallEvent;", "", "packageName", "", "appName", "opStr", "permission", "permissionLabel", "timestamp", "", "callTime", "callType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getAppName", "getOpStr", "getPermission", "getPermissionLabel", "getTimestamp", "()J", "getCallTime", "getCallType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class PermCallEvent {
    public static final int $stable = 0;
    private final String appName;
    private final long callTime;
    private final String callType;
    private final String opStr;
    private final String packageName;
    private final String permission;
    private final String permissionLabel;
    private final long timestamp;

    public static /* synthetic */ PermCallEvent copy$default(PermCallEvent permCallEvent, String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = permCallEvent.packageName;
        }
        if ((i & 2) != 0) {
            str2 = permCallEvent.appName;
        }
        if ((i & 4) != 0) {
            str3 = permCallEvent.opStr;
        }
        if ((i & 8) != 0) {
            str4 = permCallEvent.permission;
        }
        if ((i & 16) != 0) {
            str5 = permCallEvent.permissionLabel;
        }
        if ((i & 32) != 0) {
            j = permCallEvent.timestamp;
        }
        if ((i & 64) != 0) {
            j2 = permCallEvent.callTime;
        }
        if ((i & 128) != 0) {
            str6 = permCallEvent.callType;
        }
        String str7 = str6;
        long j3 = j2;
        long j4 = j;
        String str8 = str5;
        String str9 = str3;
        return permCallEvent.copy(str, str2, str9, str4, str8, j4, j3, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOpStr() {
        return this.opStr;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPermission() {
        return this.permission;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component7, reason: from getter */
    public final long getCallTime() {
        return this.callTime;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCallType() {
        return this.callType;
    }

    public final PermCallEvent copy(String packageName, String appName, String opStr, String permission, String permissionLabel, long timestamp, long callTime, String callType) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(opStr, "opStr");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        Intrinsics.checkNotNullParameter(callType, "callType");
        return new PermCallEvent(packageName, appName, opStr, permission, permissionLabel, timestamp, callTime, callType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermCallEvent)) {
            return false;
        }
        PermCallEvent permCallEvent = (PermCallEvent) other;
        return Intrinsics.areEqual(this.packageName, permCallEvent.packageName) && Intrinsics.areEqual(this.appName, permCallEvent.appName) && Intrinsics.areEqual(this.opStr, permCallEvent.opStr) && Intrinsics.areEqual(this.permission, permCallEvent.permission) && Intrinsics.areEqual(this.permissionLabel, permCallEvent.permissionLabel) && this.timestamp == permCallEvent.timestamp && this.callTime == permCallEvent.callTime && Intrinsics.areEqual(this.callType, permCallEvent.callType);
    }

    public int hashCode() {
        return (((((((((((((this.packageName.hashCode() * 31) + this.appName.hashCode()) * 31) + this.opStr.hashCode()) * 31) + this.permission.hashCode()) * 31) + this.permissionLabel.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + Long.hashCode(this.callTime)) * 31) + this.callType.hashCode();
    }

    public String toString() {
        return "PermCallEvent(packageName=" + this.packageName + ", appName=" + this.appName + ", opStr=" + this.opStr + ", permission=" + this.permission + ", permissionLabel=" + this.permissionLabel + ", timestamp=" + this.timestamp + ", callTime=" + this.callTime + ", callType=" + this.callType + ")";
    }

    public PermCallEvent(String packageName, String appName, String opStr, String permission, String permissionLabel, long timestamp, long callTime, String callType) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(opStr, "opStr");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        Intrinsics.checkNotNullParameter(callType, "callType");
        this.packageName = packageName;
        this.appName = appName;
        this.opStr = opStr;
        this.permission = permission;
        this.permissionLabel = permissionLabel;
        this.timestamp = timestamp;
        this.callTime = callTime;
        this.callType = callType;
    }

    public /* synthetic */ PermCallEvent(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? 0L : j2, (i & 128) != 0 ? "" : str6);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getOpStr() {
        return this.opStr;
    }

    public final String getPermission() {
        return this.permission;
    }

    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long getCallTime() {
        return this.callTime;
    }

    public final String getCallType() {
        return this.callType;
    }
}

package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompareAnalysisModels.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/privacyguard/data/model/PermissionHotItem;", "", "permissionLabel", "", "permissionName", "appCount", "", "appNames", "", "percentage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;F)V", "getPermissionLabel", "()Ljava/lang/String;", "getPermissionName", "getAppCount", "()I", "getAppNames", "()Ljava/util/List;", "getPercentage", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class PermissionHotItem {
    public static final int $stable = 8;
    private final int appCount;
    private final List<String> appNames;
    private final float percentage;
    private final String permissionLabel;
    private final String permissionName;

    public static /* synthetic */ PermissionHotItem copy$default(PermissionHotItem permissionHotItem, String str, String str2, int i, List list, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = permissionHotItem.permissionLabel;
        }
        if ((i2 & 2) != 0) {
            str2 = permissionHotItem.permissionName;
        }
        if ((i2 & 4) != 0) {
            i = permissionHotItem.appCount;
        }
        if ((i2 & 8) != 0) {
            list = permissionHotItem.appNames;
        }
        if ((i2 & 16) != 0) {
            f = permissionHotItem.percentage;
        }
        float f2 = f;
        int i3 = i;
        return permissionHotItem.copy(str, str2, i3, list, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPermissionName() {
        return this.permissionName;
    }

    /* renamed from: component3, reason: from getter */
    public final int getAppCount() {
        return this.appCount;
    }

    public final List<String> component4() {
        return this.appNames;
    }

    /* renamed from: component5, reason: from getter */
    public final float getPercentage() {
        return this.percentage;
    }

    public final PermissionHotItem copy(String permissionLabel, String permissionName, int appCount, List<String> appNames, float percentage) {
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        Intrinsics.checkNotNullParameter(permissionName, "permissionName");
        Intrinsics.checkNotNullParameter(appNames, "appNames");
        return new PermissionHotItem(permissionLabel, permissionName, appCount, appNames, percentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionHotItem)) {
            return false;
        }
        PermissionHotItem permissionHotItem = (PermissionHotItem) other;
        return Intrinsics.areEqual(this.permissionLabel, permissionHotItem.permissionLabel) && Intrinsics.areEqual(this.permissionName, permissionHotItem.permissionName) && this.appCount == permissionHotItem.appCount && Intrinsics.areEqual(this.appNames, permissionHotItem.appNames) && Float.compare(this.percentage, permissionHotItem.percentage) == 0;
    }

    public int hashCode() {
        return (((((((this.permissionLabel.hashCode() * 31) + this.permissionName.hashCode()) * 31) + Integer.hashCode(this.appCount)) * 31) + this.appNames.hashCode()) * 31) + Float.hashCode(this.percentage);
    }

    public String toString() {
        return "PermissionHotItem(permissionLabel=" + this.permissionLabel + ", permissionName=" + this.permissionName + ", appCount=" + this.appCount + ", appNames=" + this.appNames + ", percentage=" + this.percentage + ")";
    }

    public PermissionHotItem(String permissionLabel, String permissionName, int appCount, List<String> appNames, float percentage) {
        Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
        Intrinsics.checkNotNullParameter(permissionName, "permissionName");
        Intrinsics.checkNotNullParameter(appNames, "appNames");
        this.permissionLabel = permissionLabel;
        this.permissionName = permissionName;
        this.appCount = appCount;
        this.appNames = appNames;
        this.percentage = percentage;
    }

    public final String getPermissionLabel() {
        return this.permissionLabel;
    }

    public final String getPermissionName() {
        return this.permissionName;
    }

    public final int getAppCount() {
        return this.appCount;
    }

    public final List<String> getAppNames() {
        return this.appNames;
    }

    public final float getPercentage() {
        return this.percentage;
    }
}

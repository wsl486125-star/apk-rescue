package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompareAnalysisModels.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/privacyguard/data/model/CompareStats;", "", "totalApps", "", "categoryCount", "mostDangerousCategory", "Lcom/privacyguard/data/model/AppCategoryGroup;", "safestCategory", "mostRequestedPermission", "Lcom/privacyguard/data/model/PermissionHotItem;", "<init>", "(IILcom/privacyguard/data/model/AppCategoryGroup;Lcom/privacyguard/data/model/AppCategoryGroup;Lcom/privacyguard/data/model/PermissionHotItem;)V", "getTotalApps", "()I", "getCategoryCount", "getMostDangerousCategory", "()Lcom/privacyguard/data/model/AppCategoryGroup;", "getSafestCategory", "getMostRequestedPermission", "()Lcom/privacyguard/data/model/PermissionHotItem;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class CompareStats {
    public static final int $stable = 8;
    private final int categoryCount;
    private final AppCategoryGroup mostDangerousCategory;
    private final PermissionHotItem mostRequestedPermission;
    private final AppCategoryGroup safestCategory;
    private final int totalApps;

    public static /* synthetic */ CompareStats copy$default(CompareStats compareStats, int i, int i2, AppCategoryGroup appCategoryGroup, AppCategoryGroup appCategoryGroup2, PermissionHotItem permissionHotItem, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = compareStats.totalApps;
        }
        if ((i3 & 2) != 0) {
            i2 = compareStats.categoryCount;
        }
        if ((i3 & 4) != 0) {
            appCategoryGroup = compareStats.mostDangerousCategory;
        }
        if ((i3 & 8) != 0) {
            appCategoryGroup2 = compareStats.safestCategory;
        }
        if ((i3 & 16) != 0) {
            permissionHotItem = compareStats.mostRequestedPermission;
        }
        PermissionHotItem permissionHotItem2 = permissionHotItem;
        AppCategoryGroup appCategoryGroup3 = appCategoryGroup;
        return compareStats.copy(i, i2, appCategoryGroup3, appCategoryGroup2, permissionHotItem2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalApps() {
        return this.totalApps;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCategoryCount() {
        return this.categoryCount;
    }

    /* renamed from: component3, reason: from getter */
    public final AppCategoryGroup getMostDangerousCategory() {
        return this.mostDangerousCategory;
    }

    /* renamed from: component4, reason: from getter */
    public final AppCategoryGroup getSafestCategory() {
        return this.safestCategory;
    }

    /* renamed from: component5, reason: from getter */
    public final PermissionHotItem getMostRequestedPermission() {
        return this.mostRequestedPermission;
    }

    public final CompareStats copy(int totalApps, int categoryCount, AppCategoryGroup mostDangerousCategory, AppCategoryGroup safestCategory, PermissionHotItem mostRequestedPermission) {
        Intrinsics.checkNotNullParameter(mostDangerousCategory, "mostDangerousCategory");
        Intrinsics.checkNotNullParameter(safestCategory, "safestCategory");
        Intrinsics.checkNotNullParameter(mostRequestedPermission, "mostRequestedPermission");
        return new CompareStats(totalApps, categoryCount, mostDangerousCategory, safestCategory, mostRequestedPermission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareStats)) {
            return false;
        }
        CompareStats compareStats = (CompareStats) other;
        return this.totalApps == compareStats.totalApps && this.categoryCount == compareStats.categoryCount && Intrinsics.areEqual(this.mostDangerousCategory, compareStats.mostDangerousCategory) && Intrinsics.areEqual(this.safestCategory, compareStats.safestCategory) && Intrinsics.areEqual(this.mostRequestedPermission, compareStats.mostRequestedPermission);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.totalApps) * 31) + Integer.hashCode(this.categoryCount)) * 31) + this.mostDangerousCategory.hashCode()) * 31) + this.safestCategory.hashCode()) * 31) + this.mostRequestedPermission.hashCode();
    }

    public String toString() {
        return "CompareStats(totalApps=" + this.totalApps + ", categoryCount=" + this.categoryCount + ", mostDangerousCategory=" + this.mostDangerousCategory + ", safestCategory=" + this.safestCategory + ", mostRequestedPermission=" + this.mostRequestedPermission + ")";
    }

    public CompareStats(int totalApps, int categoryCount, AppCategoryGroup mostDangerousCategory, AppCategoryGroup safestCategory, PermissionHotItem mostRequestedPermission) {
        Intrinsics.checkNotNullParameter(mostDangerousCategory, "mostDangerousCategory");
        Intrinsics.checkNotNullParameter(safestCategory, "safestCategory");
        Intrinsics.checkNotNullParameter(mostRequestedPermission, "mostRequestedPermission");
        this.totalApps = totalApps;
        this.categoryCount = categoryCount;
        this.mostDangerousCategory = mostDangerousCategory;
        this.safestCategory = safestCategory;
        this.mostRequestedPermission = mostRequestedPermission;
    }

    public final int getTotalApps() {
        return this.totalApps;
    }

    public final int getCategoryCount() {
        return this.categoryCount;
    }

    public final AppCategoryGroup getMostDangerousCategory() {
        return this.mostDangerousCategory;
    }

    public final AppCategoryGroup getSafestCategory() {
        return this.safestCategory;
    }

    public final PermissionHotItem getMostRequestedPermission() {
        return this.mostRequestedPermission;
    }
}

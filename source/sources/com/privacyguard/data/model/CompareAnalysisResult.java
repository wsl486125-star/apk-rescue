package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompareAnalysisModels.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/privacyguard/data/model/CompareAnalysisResult;", "", "categoryGroups", "", "Lcom/privacyguard/data/model/AppCategoryGroup;", "permissionHotItems", "Lcom/privacyguard/data/model/PermissionHotItem;", "stats", "Lcom/privacyguard/data/model/CompareStats;", "hasSufficientData", "", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/privacyguard/data/model/CompareStats;Z)V", "getCategoryGroups", "()Ljava/util/List;", "getPermissionHotItems", "getStats", "()Lcom/privacyguard/data/model/CompareStats;", "getHasSufficientData", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class CompareAnalysisResult {
    public static final int $stable = 8;
    private final List<AppCategoryGroup> categoryGroups;
    private final boolean hasSufficientData;
    private final List<PermissionHotItem> permissionHotItems;
    private final CompareStats stats;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompareAnalysisResult copy$default(CompareAnalysisResult compareAnalysisResult, List list, List list2, CompareStats compareStats, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = compareAnalysisResult.categoryGroups;
        }
        if ((i & 2) != 0) {
            list2 = compareAnalysisResult.permissionHotItems;
        }
        if ((i & 4) != 0) {
            compareStats = compareAnalysisResult.stats;
        }
        if ((i & 8) != 0) {
            z = compareAnalysisResult.hasSufficientData;
        }
        return compareAnalysisResult.copy(list, list2, compareStats, z);
    }

    public final List<AppCategoryGroup> component1() {
        return this.categoryGroups;
    }

    public final List<PermissionHotItem> component2() {
        return this.permissionHotItems;
    }

    /* renamed from: component3, reason: from getter */
    public final CompareStats getStats() {
        return this.stats;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getHasSufficientData() {
        return this.hasSufficientData;
    }

    public final CompareAnalysisResult copy(List<AppCategoryGroup> categoryGroups, List<PermissionHotItem> permissionHotItems, CompareStats stats, boolean hasSufficientData) {
        Intrinsics.checkNotNullParameter(categoryGroups, "categoryGroups");
        Intrinsics.checkNotNullParameter(permissionHotItems, "permissionHotItems");
        return new CompareAnalysisResult(categoryGroups, permissionHotItems, stats, hasSufficientData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareAnalysisResult)) {
            return false;
        }
        CompareAnalysisResult compareAnalysisResult = (CompareAnalysisResult) other;
        return Intrinsics.areEqual(this.categoryGroups, compareAnalysisResult.categoryGroups) && Intrinsics.areEqual(this.permissionHotItems, compareAnalysisResult.permissionHotItems) && Intrinsics.areEqual(this.stats, compareAnalysisResult.stats) && this.hasSufficientData == compareAnalysisResult.hasSufficientData;
    }

    public int hashCode() {
        return (((((this.categoryGroups.hashCode() * 31) + this.permissionHotItems.hashCode()) * 31) + (this.stats == null ? 0 : this.stats.hashCode())) * 31) + Boolean.hashCode(this.hasSufficientData);
    }

    public String toString() {
        return "CompareAnalysisResult(categoryGroups=" + this.categoryGroups + ", permissionHotItems=" + this.permissionHotItems + ", stats=" + this.stats + ", hasSufficientData=" + this.hasSufficientData + ")";
    }

    public CompareAnalysisResult(List<AppCategoryGroup> categoryGroups, List<PermissionHotItem> permissionHotItems, CompareStats stats, boolean hasSufficientData) {
        Intrinsics.checkNotNullParameter(categoryGroups, "categoryGroups");
        Intrinsics.checkNotNullParameter(permissionHotItems, "permissionHotItems");
        this.categoryGroups = categoryGroups;
        this.permissionHotItems = permissionHotItems;
        this.stats = stats;
        this.hasSufficientData = hasSufficientData;
    }

    public final List<AppCategoryGroup> getCategoryGroups() {
        return this.categoryGroups;
    }

    public final List<PermissionHotItem> getPermissionHotItems() {
        return this.permissionHotItems;
    }

    public final CompareStats getStats() {
        return this.stats;
    }

    public final boolean getHasSufficientData() {
        return this.hasSufficientData;
    }
}

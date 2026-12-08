package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.util.AppCategoryClassifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompareAnalysisModels.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/privacyguard/data/model/AppCategoryGroup;", "", "category", "Lcom/privacyguard/util/AppCategoryClassifier$AppCategory;", "apps", "", "Lcom/privacyguard/data/model/AppInfo;", "avgDangerousPermCount", "", "maxPermApp", "minPermApp", "<init>", "(Lcom/privacyguard/util/AppCategoryClassifier$AppCategory;Ljava/util/List;FLcom/privacyguard/data/model/AppInfo;Lcom/privacyguard/data/model/AppInfo;)V", "getCategory", "()Lcom/privacyguard/util/AppCategoryClassifier$AppCategory;", "getApps", "()Ljava/util/List;", "getAvgDangerousPermCount", "()F", "getMaxPermApp", "()Lcom/privacyguard/data/model/AppInfo;", "getMinPermApp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class AppCategoryGroup {
    public static final int $stable = 8;
    private final List<AppInfo> apps;
    private final float avgDangerousPermCount;
    private final AppCategoryClassifier.AppCategory category;
    private final AppInfo maxPermApp;
    private final AppInfo minPermApp;

    public static /* synthetic */ AppCategoryGroup copy$default(AppCategoryGroup appCategoryGroup, AppCategoryClassifier.AppCategory appCategory, List list, float f, AppInfo appInfo, AppInfo appInfo2, int i, Object obj) {
        if ((i & 1) != 0) {
            appCategory = appCategoryGroup.category;
        }
        if ((i & 2) != 0) {
            list = appCategoryGroup.apps;
        }
        if ((i & 4) != 0) {
            f = appCategoryGroup.avgDangerousPermCount;
        }
        if ((i & 8) != 0) {
            appInfo = appCategoryGroup.maxPermApp;
        }
        if ((i & 16) != 0) {
            appInfo2 = appCategoryGroup.minPermApp;
        }
        AppInfo appInfo3 = appInfo2;
        float f2 = f;
        return appCategoryGroup.copy(appCategory, list, f2, appInfo, appInfo3);
    }

    /* renamed from: component1, reason: from getter */
    public final AppCategoryClassifier.AppCategory getCategory() {
        return this.category;
    }

    public final List<AppInfo> component2() {
        return this.apps;
    }

    /* renamed from: component3, reason: from getter */
    public final float getAvgDangerousPermCount() {
        return this.avgDangerousPermCount;
    }

    /* renamed from: component4, reason: from getter */
    public final AppInfo getMaxPermApp() {
        return this.maxPermApp;
    }

    /* renamed from: component5, reason: from getter */
    public final AppInfo getMinPermApp() {
        return this.minPermApp;
    }

    public final AppCategoryGroup copy(AppCategoryClassifier.AppCategory category, List<AppInfo> apps, float avgDangerousPermCount, AppInfo maxPermApp, AppInfo minPermApp) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(maxPermApp, "maxPermApp");
        Intrinsics.checkNotNullParameter(minPermApp, "minPermApp");
        return new AppCategoryGroup(category, apps, avgDangerousPermCount, maxPermApp, minPermApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppCategoryGroup)) {
            return false;
        }
        AppCategoryGroup appCategoryGroup = (AppCategoryGroup) other;
        return this.category == appCategoryGroup.category && Intrinsics.areEqual(this.apps, appCategoryGroup.apps) && Float.compare(this.avgDangerousPermCount, appCategoryGroup.avgDangerousPermCount) == 0 && Intrinsics.areEqual(this.maxPermApp, appCategoryGroup.maxPermApp) && Intrinsics.areEqual(this.minPermApp, appCategoryGroup.minPermApp);
    }

    public int hashCode() {
        return (((((((this.category.hashCode() * 31) + this.apps.hashCode()) * 31) + Float.hashCode(this.avgDangerousPermCount)) * 31) + this.maxPermApp.hashCode()) * 31) + this.minPermApp.hashCode();
    }

    public String toString() {
        return "AppCategoryGroup(category=" + this.category + ", apps=" + this.apps + ", avgDangerousPermCount=" + this.avgDangerousPermCount + ", maxPermApp=" + this.maxPermApp + ", minPermApp=" + this.minPermApp + ")";
    }

    public AppCategoryGroup(AppCategoryClassifier.AppCategory category, List<AppInfo> apps, float avgDangerousPermCount, AppInfo maxPermApp, AppInfo minPermApp) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(maxPermApp, "maxPermApp");
        Intrinsics.checkNotNullParameter(minPermApp, "minPermApp");
        this.category = category;
        this.apps = apps;
        this.avgDangerousPermCount = avgDangerousPermCount;
        this.maxPermApp = maxPermApp;
        this.minPermApp = minPermApp;
    }

    public final AppCategoryClassifier.AppCategory getCategory() {
        return this.category;
    }

    public final List<AppInfo> getApps() {
        return this.apps;
    }

    public final float getAvgDangerousPermCount() {
        return this.avgDangerousPermCount;
    }

    public final AppInfo getMaxPermApp() {
        return this.maxPermApp;
    }

    public final AppInfo getMinPermApp() {
        return this.minPermApp;
    }
}

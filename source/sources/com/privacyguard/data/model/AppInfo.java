package com.privacyguard.data.model;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppInfo.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003Jw\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/privacyguard/data/model/AppInfo;", "", "packageName", "", "appName", "icon", "Landroid/graphics/drawable/Drawable;", "isSystemApp", "", "requestedPermissions", "", "dangerousPermissions", "grantedDangerousPermissions", "riskScore", "", "riskLevel", "Lcom/privacyguard/data/model/RiskLevel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ZLjava/util/List;Ljava/util/List;Ljava/util/List;ILcom/privacyguard/data/model/RiskLevel;)V", "getPackageName", "()Ljava/lang/String;", "getAppName", "getIcon", "()Landroid/graphics/drawable/Drawable;", "()Z", "getRequestedPermissions", "()Ljava/util/List;", "getDangerousPermissions", "getGrantedDangerousPermissions", "getRiskScore", "()I", "getRiskLevel", "()Lcom/privacyguard/data/model/RiskLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class AppInfo {
    public static final int $stable = 8;
    private final String appName;
    private final List<String> dangerousPermissions;
    private final List<String> grantedDangerousPermissions;
    private final Drawable icon;
    private final boolean isSystemApp;
    private final String packageName;
    private final List<String> requestedPermissions;
    private final RiskLevel riskLevel;
    private final int riskScore;

    public static /* synthetic */ AppInfo copy$default(AppInfo appInfo, String str, String str2, Drawable drawable, boolean z, List list, List list2, List list3, int i, RiskLevel riskLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appInfo.packageName;
        }
        if ((i2 & 2) != 0) {
            str2 = appInfo.appName;
        }
        if ((i2 & 4) != 0) {
            drawable = appInfo.icon;
        }
        if ((i2 & 8) != 0) {
            z = appInfo.isSystemApp;
        }
        if ((i2 & 16) != 0) {
            list = appInfo.requestedPermissions;
        }
        if ((i2 & 32) != 0) {
            list2 = appInfo.dangerousPermissions;
        }
        if ((i2 & 64) != 0) {
            list3 = appInfo.grantedDangerousPermissions;
        }
        if ((i2 & 128) != 0) {
            i = appInfo.riskScore;
        }
        if ((i2 & 256) != 0) {
            riskLevel = appInfo.riskLevel;
        }
        int i3 = i;
        RiskLevel riskLevel2 = riskLevel;
        List list4 = list2;
        List list5 = list3;
        List list6 = list;
        Drawable drawable2 = drawable;
        return appInfo.copy(str, str2, drawable2, z, list6, list4, list5, i3, riskLevel2);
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
    public final Drawable getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSystemApp() {
        return this.isSystemApp;
    }

    public final List<String> component5() {
        return this.requestedPermissions;
    }

    public final List<String> component6() {
        return this.dangerousPermissions;
    }

    public final List<String> component7() {
        return this.grantedDangerousPermissions;
    }

    /* renamed from: component8, reason: from getter */
    public final int getRiskScore() {
        return this.riskScore;
    }

    /* renamed from: component9, reason: from getter */
    public final RiskLevel getRiskLevel() {
        return this.riskLevel;
    }

    public final AppInfo copy(String packageName, String appName, Drawable icon, boolean isSystemApp, List<String> requestedPermissions, List<String> dangerousPermissions, List<String> grantedDangerousPermissions, int riskScore, RiskLevel riskLevel) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(requestedPermissions, "requestedPermissions");
        Intrinsics.checkNotNullParameter(dangerousPermissions, "dangerousPermissions");
        Intrinsics.checkNotNullParameter(grantedDangerousPermissions, "grantedDangerousPermissions");
        Intrinsics.checkNotNullParameter(riskLevel, "riskLevel");
        return new AppInfo(packageName, appName, icon, isSystemApp, requestedPermissions, dangerousPermissions, grantedDangerousPermissions, riskScore, riskLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppInfo)) {
            return false;
        }
        AppInfo appInfo = (AppInfo) other;
        return Intrinsics.areEqual(this.packageName, appInfo.packageName) && Intrinsics.areEqual(this.appName, appInfo.appName) && Intrinsics.areEqual(this.icon, appInfo.icon) && this.isSystemApp == appInfo.isSystemApp && Intrinsics.areEqual(this.requestedPermissions, appInfo.requestedPermissions) && Intrinsics.areEqual(this.dangerousPermissions, appInfo.dangerousPermissions) && Intrinsics.areEqual(this.grantedDangerousPermissions, appInfo.grantedDangerousPermissions) && this.riskScore == appInfo.riskScore && this.riskLevel == appInfo.riskLevel;
    }

    public int hashCode() {
        return (((((((((((((((this.packageName.hashCode() * 31) + this.appName.hashCode()) * 31) + (this.icon == null ? 0 : this.icon.hashCode())) * 31) + Boolean.hashCode(this.isSystemApp)) * 31) + this.requestedPermissions.hashCode()) * 31) + this.dangerousPermissions.hashCode()) * 31) + this.grantedDangerousPermissions.hashCode()) * 31) + Integer.hashCode(this.riskScore)) * 31) + this.riskLevel.hashCode();
    }

    public String toString() {
        return "AppInfo(packageName=" + this.packageName + ", appName=" + this.appName + ", icon=" + this.icon + ", isSystemApp=" + this.isSystemApp + ", requestedPermissions=" + this.requestedPermissions + ", dangerousPermissions=" + this.dangerousPermissions + ", grantedDangerousPermissions=" + this.grantedDangerousPermissions + ", riskScore=" + this.riskScore + ", riskLevel=" + this.riskLevel + ")";
    }

    public AppInfo(String packageName, String appName, Drawable icon, boolean isSystemApp, List<String> requestedPermissions, List<String> dangerousPermissions, List<String> grantedDangerousPermissions, int riskScore, RiskLevel riskLevel) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(requestedPermissions, "requestedPermissions");
        Intrinsics.checkNotNullParameter(dangerousPermissions, "dangerousPermissions");
        Intrinsics.checkNotNullParameter(grantedDangerousPermissions, "grantedDangerousPermissions");
        Intrinsics.checkNotNullParameter(riskLevel, "riskLevel");
        this.packageName = packageName;
        this.appName = appName;
        this.icon = icon;
        this.isSystemApp = isSystemApp;
        this.requestedPermissions = requestedPermissions;
        this.dangerousPermissions = dangerousPermissions;
        this.grantedDangerousPermissions = grantedDangerousPermissions;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
    }

    public /* synthetic */ AppInfo(String str, String str2, Drawable drawable, boolean z, List list, List list2, List list3, int i, RiskLevel riskLevel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : drawable, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? RiskLevel.LOW : riskLevel);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final boolean isSystemApp() {
        return this.isSystemApp;
    }

    public final List<String> getRequestedPermissions() {
        return this.requestedPermissions;
    }

    public final List<String> getDangerousPermissions() {
        return this.dangerousPermissions;
    }

    public final List<String> getGrantedDangerousPermissions() {
        return this.grantedDangerousPermissions;
    }

    public final int getRiskScore() {
        return this.riskScore;
    }

    public final RiskLevel getRiskLevel() {
        return this.riskLevel;
    }
}

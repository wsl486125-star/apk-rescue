package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.model.RiskLevel;
import com.privacyguard.data.model.ScanProgress;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007HÆ\u0003Jo\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007HÆ\u0001J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000fHÖ\u0001J\t\u0010-\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u0006."}, d2 = {"Lcom/privacyguard/ui/viewmodel/ScanUiState;", "", "isScanning", "", NotificationCompat.CATEGORY_PROGRESS, "Lcom/privacyguard/data/model/ScanProgress;", "appList", "", "Lcom/privacyguard/data/model/AppInfo;", "filteredList", "searchQuery", "", "selectedRiskLevel", "Lcom/privacyguard/data/model/RiskLevel;", "healthScore", "", "highRiskApps", "Lcom/privacyguard/data/model/HighRiskApp;", "<init>", "(ZLcom/privacyguard/data/model/ScanProgress;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/privacyguard/data/model/RiskLevel;ILjava/util/List;)V", "()Z", "getProgress", "()Lcom/privacyguard/data/model/ScanProgress;", "getAppList", "()Ljava/util/List;", "getFilteredList", "getSearchQuery", "()Ljava/lang/String;", "getSelectedRiskLevel", "()Lcom/privacyguard/data/model/RiskLevel;", "getHealthScore", "()I", "getHighRiskApps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final /* data */ class ScanUiState {
    public static final int $stable = 8;
    private final List<AppInfo> appList;
    private final List<AppInfo> filteredList;
    private final int healthScore;
    private final List<HighRiskApp> highRiskApps;
    private final boolean isScanning;
    private final ScanProgress progress;
    private final String searchQuery;
    private final RiskLevel selectedRiskLevel;

    public ScanUiState() {
        this(false, null, null, null, null, null, 0, null, 255, null);
    }

    public static /* synthetic */ ScanUiState copy$default(ScanUiState scanUiState, boolean z, ScanProgress scanProgress, List list, List list2, String str, RiskLevel riskLevel, int i, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = scanUiState.isScanning;
        }
        if ((i2 & 2) != 0) {
            scanProgress = scanUiState.progress;
        }
        if ((i2 & 4) != 0) {
            list = scanUiState.appList;
        }
        if ((i2 & 8) != 0) {
            list2 = scanUiState.filteredList;
        }
        if ((i2 & 16) != 0) {
            str = scanUiState.searchQuery;
        }
        if ((i2 & 32) != 0) {
            riskLevel = scanUiState.selectedRiskLevel;
        }
        if ((i2 & 64) != 0) {
            i = scanUiState.healthScore;
        }
        if ((i2 & 128) != 0) {
            list3 = scanUiState.highRiskApps;
        }
        int i3 = i;
        List list4 = list3;
        String str2 = str;
        RiskLevel riskLevel2 = riskLevel;
        return scanUiState.copy(z, scanProgress, list, list2, str2, riskLevel2, i3, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsScanning() {
        return this.isScanning;
    }

    /* renamed from: component2, reason: from getter */
    public final ScanProgress getProgress() {
        return this.progress;
    }

    public final List<AppInfo> component3() {
        return this.appList;
    }

    public final List<AppInfo> component4() {
        return this.filteredList;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSearchQuery() {
        return this.searchQuery;
    }

    /* renamed from: component6, reason: from getter */
    public final RiskLevel getSelectedRiskLevel() {
        return this.selectedRiskLevel;
    }

    /* renamed from: component7, reason: from getter */
    public final int getHealthScore() {
        return this.healthScore;
    }

    public final List<HighRiskApp> component8() {
        return this.highRiskApps;
    }

    public final ScanUiState copy(boolean isScanning, ScanProgress progress, List<AppInfo> appList, List<AppInfo> filteredList, String searchQuery, RiskLevel selectedRiskLevel, int healthScore, List<HighRiskApp> highRiskApps) {
        Intrinsics.checkNotNullParameter(appList, "appList");
        Intrinsics.checkNotNullParameter(filteredList, "filteredList");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(highRiskApps, "highRiskApps");
        return new ScanUiState(isScanning, progress, appList, filteredList, searchQuery, selectedRiskLevel, healthScore, highRiskApps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanUiState)) {
            return false;
        }
        ScanUiState scanUiState = (ScanUiState) other;
        return this.isScanning == scanUiState.isScanning && Intrinsics.areEqual(this.progress, scanUiState.progress) && Intrinsics.areEqual(this.appList, scanUiState.appList) && Intrinsics.areEqual(this.filteredList, scanUiState.filteredList) && Intrinsics.areEqual(this.searchQuery, scanUiState.searchQuery) && this.selectedRiskLevel == scanUiState.selectedRiskLevel && this.healthScore == scanUiState.healthScore && Intrinsics.areEqual(this.highRiskApps, scanUiState.highRiskApps);
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.isScanning) * 31) + (this.progress == null ? 0 : this.progress.hashCode())) * 31) + this.appList.hashCode()) * 31) + this.filteredList.hashCode()) * 31) + this.searchQuery.hashCode()) * 31) + (this.selectedRiskLevel != null ? this.selectedRiskLevel.hashCode() : 0)) * 31) + Integer.hashCode(this.healthScore)) * 31) + this.highRiskApps.hashCode();
    }

    public String toString() {
        return "ScanUiState(isScanning=" + this.isScanning + ", progress=" + this.progress + ", appList=" + this.appList + ", filteredList=" + this.filteredList + ", searchQuery=" + this.searchQuery + ", selectedRiskLevel=" + this.selectedRiskLevel + ", healthScore=" + this.healthScore + ", highRiskApps=" + this.highRiskApps + ")";
    }

    public ScanUiState(boolean isScanning, ScanProgress progress, List<AppInfo> appList, List<AppInfo> filteredList, String searchQuery, RiskLevel selectedRiskLevel, int healthScore, List<HighRiskApp> highRiskApps) {
        Intrinsics.checkNotNullParameter(appList, "appList");
        Intrinsics.checkNotNullParameter(filteredList, "filteredList");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(highRiskApps, "highRiskApps");
        this.isScanning = isScanning;
        this.progress = progress;
        this.appList = appList;
        this.filteredList = filteredList;
        this.searchQuery = searchQuery;
        this.selectedRiskLevel = selectedRiskLevel;
        this.healthScore = healthScore;
        this.highRiskApps = highRiskApps;
    }

    public /* synthetic */ ScanUiState(boolean z, ScanProgress scanProgress, List list, List list2, String str, RiskLevel riskLevel, int i, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : scanProgress, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : riskLevel, (i2 & 64) != 0 ? 100 : i, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final boolean isScanning() {
        return this.isScanning;
    }

    public final ScanProgress getProgress() {
        return this.progress;
    }

    public final List<AppInfo> getAppList() {
        return this.appList;
    }

    public final List<AppInfo> getFilteredList() {
        return this.filteredList;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final RiskLevel getSelectedRiskLevel() {
        return this.selectedRiskLevel;
    }

    public final int getHealthScore() {
        return this.healthScore;
    }

    public final List<HighRiskApp> getHighRiskApps() {
        return this.highRiskApps;
    }
}

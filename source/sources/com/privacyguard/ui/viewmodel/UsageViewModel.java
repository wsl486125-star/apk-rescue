package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.model.AppUsageStat;
import com.privacyguard.data.repository.UsageStatsRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: UsageViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000f¨\u0006!"}, d2 = {"Lcom/privacyguard/ui/viewmodel/UsageViewModel;", "Landroidx/lifecycle/ViewModel;", "usageStatsRepository", "Lcom/privacyguard/data/repository/UsageStatsRepository;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/privacyguard/data/repository/UsageStatsRepository;Landroidx/datastore/core/DataStore;)V", "_hasPermission", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "hasPermission", "Lkotlinx/coroutines/flow/StateFlow;", "getHasPermission", "()Lkotlinx/coroutines/flow/StateFlow;", "_isLoading", "isLoading", "_allAppsStats", "", "Lcom/privacyguard/data/model/AppUsageStat;", "allAppsStats", "getAllAppsStats", "_expandedIndex", "", "expandedIndex", "getExpandedIndex", "checkPermission", "", "requestRefresh", "toggleExpand", "index", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class UsageViewModel extends ViewModel {
    private final MutableStateFlow<List<AppUsageStat>> _allAppsStats;
    private final MutableStateFlow<Integer> _expandedIndex;
    private final MutableStateFlow<Boolean> _hasPermission;
    private final MutableStateFlow<Boolean> _isLoading;
    private final StateFlow<List<AppUsageStat>> allAppsStats;
    private final DataStore<Preferences> dataStore;
    private final StateFlow<Integer> expandedIndex;
    private final StateFlow<Boolean> hasPermission;
    private final StateFlow<Boolean> isLoading;
    private final UsageStatsRepository usageStatsRepository;
    public static final int $stable = 8;
    private static final Preferences.Key<Boolean> KEY_DEMO_MODE = PreferencesKeys.booleanKey("demo_mode_enabled");

    @Inject
    public UsageViewModel(UsageStatsRepository usageStatsRepository, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(usageStatsRepository, "usageStatsRepository");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.usageStatsRepository = usageStatsRepository;
        this.dataStore = dataStore;
        this._hasPermission = StateFlowKt.MutableStateFlow(false);
        this.hasPermission = FlowKt.asStateFlow(this._hasPermission);
        this._isLoading = StateFlowKt.MutableStateFlow(false);
        this.isLoading = FlowKt.asStateFlow(this._isLoading);
        this._allAppsStats = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.allAppsStats = FlowKt.asStateFlow(this._allAppsStats);
        this._expandedIndex = StateFlowKt.MutableStateFlow(-1);
        this.expandedIndex = FlowKt.asStateFlow(this._expandedIndex);
    }

    public final StateFlow<Boolean> getHasPermission() {
        return this.hasPermission;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    public final StateFlow<List<AppUsageStat>> getAllAppsStats() {
        return this.allAppsStats;
    }

    public final StateFlow<Integer> getExpandedIndex() {
        return this.expandedIndex;
    }

    public final void checkPermission() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UsageViewModel$checkPermission$1(this, null), 3, null);
    }

    public final void requestRefresh() {
        this._isLoading.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UsageViewModel$requestRefresh$1(this, null), 3, null);
    }

    public final void toggleExpand(int index) {
        this._expandedIndex.setValue(Integer.valueOf(this._expandedIndex.getValue().intValue() == index ? -1 : index));
    }
}

package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.repository.AppScanRepository;
import java.util.Calendar;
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

/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u0006("}, d2 = {"Lcom/privacyguard/ui/viewmodel/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "sensitiveCallLogDao", "Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "operationLogDao", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/privacyguard/data/repository/AppScanRepository;Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;Lcom/privacyguard/data/db/dao/OperationLogDao;Landroidx/datastore/core/DataStore;)V", "_healthScore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "healthScore", "Lkotlinx/coroutines/flow/StateFlow;", "getHealthScore", "()Lkotlinx/coroutines/flow/StateFlow;", "_healthLabel", "", "healthLabel", "getHealthLabel", "_statsData", "Lcom/privacyguard/ui/viewmodel/HomeStats;", "statsData", "getStatsData", "_top3HighRiskApps", "", "Lcom/privacyguard/data/model/HighRiskApp;", "top3HighRiskApps", "getTop3HighRiskApps", "refresh", "", "dayStartMs", "", "now", "monthStartMs", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class HomeViewModel extends ViewModel {
    private final MutableStateFlow<String> _healthLabel;
    private final MutableStateFlow<Integer> _healthScore;
    private final MutableStateFlow<HomeStats> _statsData;
    private final MutableStateFlow<List<HighRiskApp>> _top3HighRiskApps;
    private final AppScanRepository appScanRepository;
    private final DataStore<Preferences> dataStore;
    private final StateFlow<String> healthLabel;
    private final StateFlow<Integer> healthScore;
    private final OperationLogDao operationLogDao;
    private final SensitiveCallLogDao sensitiveCallLogDao;
    private final StateFlow<HomeStats> statsData;
    private final StateFlow<List<HighRiskApp>> top3HighRiskApps;
    public static final int $stable = 8;
    private static final Preferences.Key<Boolean> KEY_DEMO_MODE = PreferencesKeys.booleanKey("demo_mode_enabled");

    @Inject
    public HomeViewModel(AppScanRepository appScanRepository, SensitiveCallLogDao sensitiveCallLogDao, OperationLogDao operationLogDao, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        Intrinsics.checkNotNullParameter(sensitiveCallLogDao, "sensitiveCallLogDao");
        Intrinsics.checkNotNullParameter(operationLogDao, "operationLogDao");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.appScanRepository = appScanRepository;
        this.sensitiveCallLogDao = sensitiveCallLogDao;
        this.operationLogDao = operationLogDao;
        this.dataStore = dataStore;
        this._healthScore = StateFlowKt.MutableStateFlow(100);
        this.healthScore = FlowKt.asStateFlow(this._healthScore);
        this._healthLabel = StateFlowKt.MutableStateFlow("非常安全");
        this.healthLabel = FlowKt.asStateFlow(this._healthLabel);
        this._statsData = StateFlowKt.MutableStateFlow(new HomeStats(0, 0, 0, 0, 15, null));
        this.statsData = FlowKt.asStateFlow(this._statsData);
        this._top3HighRiskApps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.top3HighRiskApps = FlowKt.asStateFlow(this._top3HighRiskApps);
    }

    public final StateFlow<Integer> getHealthScore() {
        return this.healthScore;
    }

    public final StateFlow<String> getHealthLabel() {
        return this.healthLabel;
    }

    public final StateFlow<HomeStats> getStatsData() {
        return this.statsData;
    }

    public final StateFlow<List<HighRiskApp>> getTop3HighRiskApps() {
        return this.top3HighRiskApps;
    }

    public final void refresh() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new HomeViewModel$refresh$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long dayStartMs(long now) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(now);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        return cal.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long monthStartMs(long now) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(now);
        cal.set(5, 1);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        return cal.getTimeInMillis();
    }
}

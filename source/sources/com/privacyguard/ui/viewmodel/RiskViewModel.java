package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.lifecycle.ViewModel;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.repository.AppScanRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RiskViewModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/privacyguard/ui/viewmodel/RiskViewModel;", "Landroidx/lifecycle/ViewModel;", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "<init>", "(Lcom/privacyguard/data/repository/AppScanRepository;)V", "_highRiskApps", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/privacyguard/data/model/HighRiskApp;", "highRiskApps", "Lkotlinx/coroutines/flow/StateFlow;", "getHighRiskApps", "()Lkotlinx/coroutines/flow/StateFlow;", "_isLoading", "", "isLoading", "refreshHighRiskApps", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class RiskViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<List<HighRiskApp>> _highRiskApps;
    private final MutableStateFlow<Boolean> _isLoading;
    private final AppScanRepository appScanRepository;
    private final StateFlow<List<HighRiskApp>> highRiskApps;
    private final StateFlow<Boolean> isLoading;

    @Inject
    public RiskViewModel(AppScanRepository appScanRepository) {
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        this.appScanRepository = appScanRepository;
        this._highRiskApps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.highRiskApps = FlowKt.asStateFlow(this._highRiskApps);
        this._isLoading = StateFlowKt.MutableStateFlow(false);
        this.isLoading = FlowKt.asStateFlow(this._isLoading);
    }

    public final StateFlow<List<HighRiskApp>> getHighRiskApps() {
        return this.highRiskApps;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    public final void refreshHighRiskApps() {
        this._highRiskApps.setValue(this.appScanRepository.getHighRiskApps());
    }
}

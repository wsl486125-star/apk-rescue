package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.model.CompareAnalysisResult;
import com.privacyguard.data.repository.CompareAnalysisRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CompareViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/privacyguard/ui/viewmodel/CompareViewModel;", "Landroidx/lifecycle/ViewModel;", "compareAnalysisRepository", "Lcom/privacyguard/data/repository/CompareAnalysisRepository;", "<init>", "(Lcom/privacyguard/data/repository/CompareAnalysisRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectedTab", "", "selectedTab", "getSelectedTab", "_expandedCategory", "", "expandedCategory", "getExpandedCategory", "loadAnalysis", "", "selectTab", "index", "toggleCategory", "categoryLabel", "UiState", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class CompareViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _expandedCategory;
    private final MutableStateFlow<Integer> _selectedTab;
    private final MutableStateFlow<UiState> _uiState;
    private final CompareAnalysisRepository compareAnalysisRepository;
    private final StateFlow<String> expandedCategory;
    private final StateFlow<Integer> selectedTab;
    private final StateFlow<UiState> uiState;

    @Inject
    public CompareViewModel(CompareAnalysisRepository compareAnalysisRepository) {
        Intrinsics.checkNotNullParameter(compareAnalysisRepository, "compareAnalysisRepository");
        this.compareAnalysisRepository = compareAnalysisRepository;
        this._uiState = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this._selectedTab = StateFlowKt.MutableStateFlow(0);
        this.selectedTab = FlowKt.asStateFlow(this._selectedTab);
        this._expandedCategory = StateFlowKt.MutableStateFlow(null);
        this.expandedCategory = FlowKt.asStateFlow(this._expandedCategory);
        loadAnalysis();
    }

    /* compiled from: CompareViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState;", "", "<init>", "()V", "Loading", "NoData", "Success", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$Loading;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$NoData;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$Success;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static abstract class UiState {
        public static final int $stable = 0;

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: CompareViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$Loading;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Loading extends UiState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 658303964;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
                super(null);
            }
        }

        private UiState() {
        }

        /* compiled from: CompareViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$NoData;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class NoData extends UiState {
            public static final int $stable = 0;
            public static final NoData INSTANCE = new NoData();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoData)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1446393237;
            }

            public String toString() {
                return "NoData";
            }

            private NoData() {
                super(null);
            }
        }

        /* compiled from: CompareViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState$Success;", "Lcom/privacyguard/ui/viewmodel/CompareViewModel$UiState;", "result", "Lcom/privacyguard/data/model/CompareAnalysisResult;", "<init>", "(Lcom/privacyguard/data/model/CompareAnalysisResult;)V", "getResult", "()Lcom/privacyguard/data/model/CompareAnalysisResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Success extends UiState {
            public static final int $stable = 8;
            private final CompareAnalysisResult result;

            public static /* synthetic */ Success copy$default(Success success, CompareAnalysisResult compareAnalysisResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    compareAnalysisResult = success.result;
                }
                return success.copy(compareAnalysisResult);
            }

            /* renamed from: component1, reason: from getter */
            public final CompareAnalysisResult getResult() {
                return this.result;
            }

            public final Success copy(CompareAnalysisResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Success(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.result, ((Success) other).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.result + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(CompareAnalysisResult result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final CompareAnalysisResult getResult() {
                return this.result;
            }
        }
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final StateFlow<Integer> getSelectedTab() {
        return this.selectedTab;
    }

    public final StateFlow<String> getExpandedCategory() {
        return this.expandedCategory;
    }

    public final void loadAnalysis() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CompareViewModel$loadAnalysis$1(this, null), 3, null);
    }

    public final void selectTab(int index) {
        this._selectedTab.setValue(Integer.valueOf(index));
    }

    public final void toggleCategory(String categoryLabel) {
        String str;
        Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
        MutableStateFlow<String> mutableStateFlow = this._expandedCategory;
        if (Intrinsics.areEqual(this._expandedCategory.getValue(), categoryLabel)) {
            str = null;
        } else {
            str = categoryLabel;
        }
        mutableStateFlow.setValue(str);
    }
}

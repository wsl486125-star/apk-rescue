package com.privacyguard.ui.viewmodel;

import android.app.Application;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.util.PrivacyReportGenerator;
import com.privacyguard.util.ReportExportHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ReportViewModel.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001!B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u001dJ\u0006\u0010 \u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006\""}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "logRepository", "Lcom/privacyguard/data/repository/LogRepository;", "application", "Landroid/app/Application;", "<init>", "(Lcom/privacyguard/data/repository/AppScanRepository;Lcom/privacyguard/data/repository/LogRepository;Landroid/app/Application;)V", "reportGenerator", "Lcom/privacyguard/util/PrivacyReportGenerator;", "exportHelper", "Lcom/privacyguard/util/ReportExportHelper;", "_reportState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "reportState", "Lkotlinx/coroutines/flow/StateFlow;", "getReportState", "()Lkotlinx/coroutines/flow/StateFlow;", "_exportMessage", "", "exportMessage", "getExportMessage", "hasScanData", "", "getHasScanData", "generateReport", "", "saveToLocal", "shareReport", "clearExportMessage", "ReportState", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class ReportViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _exportMessage;
    private final MutableStateFlow<ReportState> _reportState;
    private final AppScanRepository appScanRepository;
    private final Application application;
    private final ReportExportHelper exportHelper;
    private final StateFlow<String> exportMessage;
    private final StateFlow<Boolean> hasScanData;
    private final LogRepository logRepository;
    private final PrivacyReportGenerator reportGenerator;
    private final StateFlow<ReportState> reportState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ReportViewModel(AppScanRepository appScanRepository, LogRepository logRepository, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        Intrinsics.checkNotNullParameter(logRepository, "logRepository");
        Intrinsics.checkNotNullParameter(application, "application");
        this.appScanRepository = appScanRepository;
        this.logRepository = logRepository;
        this.application = application;
        this.reportGenerator = new PrivacyReportGenerator(this.application);
        this.exportHelper = new ReportExportHelper(this.application);
        this._reportState = StateFlowKt.MutableStateFlow(ReportState.Idle.INSTANCE);
        this.reportState = FlowKt.asStateFlow(this._reportState);
        this._exportMessage = StateFlowKt.MutableStateFlow(null);
        this.exportMessage = FlowKt.asStateFlow(this._exportMessage);
        this.hasScanData = FlowKt.stateIn(this.appScanRepository.hasCachedData(), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), false);
    }

    /* compiled from: ReportViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "", "<init>", "()V", "Idle", "Generating", "Success", "Error", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Error;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Generating;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Idle;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Success;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static abstract class ReportState {
        public static final int $stable = 0;

        public /* synthetic */ ReportState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: ReportViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Idle;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Idle extends ReportState {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1944308125;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
                super(null);
            }
        }

        private ReportState() {
        }

        /* compiled from: ReportViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Generating;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Generating extends ReportState {
            public static final int $stable = 0;
            public static final Generating INSTANCE = new Generating();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Generating)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1345206337;
            }

            public String toString() {
                return "Generating";
            }

            private Generating() {
                super(null);
            }
        }

        /* compiled from: ReportViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Success;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "reportText", "", "<init>", "(Ljava/lang/String;)V", "getReportText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Success extends ReportState {
            public static final int $stable = 0;
            private final String reportText;

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.reportText;
                }
                return success.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getReportText() {
                return this.reportText;
            }

            public final Success copy(String reportText) {
                Intrinsics.checkNotNullParameter(reportText, "reportText");
                return new Success(reportText);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.reportText, ((Success) other).reportText);
            }

            public int hashCode() {
                return this.reportText.hashCode();
            }

            public String toString() {
                return "Success(reportText=" + this.reportText + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String reportText) {
                super(null);
                Intrinsics.checkNotNullParameter(reportText, "reportText");
                this.reportText = reportText;
            }

            public final String getReportText() {
                return this.reportText;
            }
        }

        /* compiled from: ReportViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState$Error;", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final /* data */ class Error extends ReportState {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    public final StateFlow<ReportState> getReportState() {
        return this.reportState;
    }

    public final StateFlow<String> getExportMessage() {
        return this.exportMessage;
    }

    public final StateFlow<Boolean> getHasScanData() {
        return this.hasScanData;
    }

    public final void generateReport() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ReportViewModel$generateReport$1(this, null), 3, null);
    }

    public final void saveToLocal() {
        ReportState state = this._reportState.getValue();
        if (state instanceof ReportState.Success) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new ReportViewModel$saveToLocal$1(this, state, null), 2, null);
        }
    }

    public final void shareReport() {
        ReportState state = this._reportState.getValue();
        if (state instanceof ReportState.Success) {
            this.exportHelper.shareReport(((ReportState.Success) state).getReportText());
        }
    }

    public final void clearExportMessage() {
        this._exportMessage.setValue(null);
    }
}

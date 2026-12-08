package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.OperationLog;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.ui.viewmodel.ReportViewModel;
import com.privacyguard.util.PrivacyReportGenerator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ReportViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.ReportViewModel$generateReport$1", f = "ReportViewModel.kt", i = {0, 0, 0, 0}, l = {77}, m = "invokeSuspend", n = {"scanResult", "highRiskApps", "reportText", "healthScore"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes12.dex */
final class ReportViewModel$generateReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ReportViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReportViewModel$generateReport$1(ReportViewModel reportViewModel, Continuation<? super ReportViewModel$generateReport$1> continuation) {
        super(2, continuation);
        this.this$0 = reportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportViewModel$generateReport$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReportViewModel$generateReport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        AppScanRepository appScanRepository;
        AppScanRepository appScanRepository2;
        AppScanRepository appScanRepository3;
        PrivacyReportGenerator privacyReportGenerator;
        MutableStateFlow mutableStateFlow3;
        LogRepository logRepository;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mutableStateFlow2 = this.this$0._reportState;
                    mutableStateFlow2.setValue(ReportViewModel.ReportState.Generating.INSTANCE);
                    appScanRepository = this.this$0.appScanRepository;
                    List scanResult = appScanRepository.getCachedScanResult();
                    boolean isEmpty = scanResult.isEmpty();
                    ReportViewModel reportViewModel = this.this$0;
                    if (isEmpty) {
                        mutableStateFlow4 = reportViewModel._reportState;
                        mutableStateFlow4.setValue(new ReportViewModel.ReportState.Error("请先完成应用权限扫描"));
                        return Unit.INSTANCE;
                    }
                    appScanRepository2 = reportViewModel.appScanRepository;
                    int healthScore = appScanRepository2.calculateHealthScore(scanResult);
                    appScanRepository3 = this.this$0.appScanRepository;
                    List highRiskApps = appScanRepository3.getHighRiskApps(scanResult);
                    privacyReportGenerator = this.this$0.reportGenerator;
                    String reportText = privacyReportGenerator.generateReportText(scanResult, healthScore, highRiskApps);
                    mutableStateFlow3 = this.this$0._reportState;
                    mutableStateFlow3.setValue(new ReportViewModel.ReportState.Success(reportText));
                    logRepository = this.this$0.logRepository;
                    int size = scanResult.size();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(scanResult);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(highRiskApps);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(reportText);
                    this.I$0 = healthScore;
                    this.label = 1;
                    if (logRepository.insertLog(new OperationLog(0L, "", "", "REPORT", "生成了隐私安全报告，共扫描" + size + "个应用", System.currentTimeMillis(), 1, null), this) != coroutine_suspended) {
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            mutableStateFlow = this.this$0._reportState;
            mutableStateFlow.setValue(new ReportViewModel.ReportState.Error("报告生成失败：" + e.getMessage()));
        }
        return Unit.INSTANCE;
    }
}

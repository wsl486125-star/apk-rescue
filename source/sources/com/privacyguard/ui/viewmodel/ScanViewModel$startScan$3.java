package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.location.LocationRequestCompat;
import com.privacyguard.data.model.ScanProgress;
import com.privacyguard.data.repository.AppScanRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ScanViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.ScanViewModel$startScan$3", f = "ScanViewModel.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
final class ScanViewModel$startScan$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScanViewModel$startScan$3(ScanViewModel scanViewModel, Continuation<? super ScanViewModel$startScan$3> continuation) {
        super(2, continuation);
        this.this$0 = scanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanViewModel$startScan$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScanViewModel$startScan$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        AppScanRepository appScanRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                appScanRepository = this.this$0.appScanRepository;
                Flow<ScanProgress> scanAllApps = appScanRepository.scanAllApps();
                final ScanViewModel scanViewModel = this.this$0;
                this.label = 1;
                if (scanAllApps.collect(new FlowCollector() { // from class: com.privacyguard.ui.viewmodel.ScanViewModel$startScan$3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((ScanProgress) value, (Continuation<? super Unit>) $completion);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
                    
                        r6 = r2.applyFilters(r6, r5.getSearchQuery(), r5.getSelectedRiskLevel());
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(com.privacyguard.data.model.ScanProgress r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
                        /*
                            r23 = this;
                            r0 = r23
                            com.privacyguard.ui.viewmodel.ScanViewModel r1 = com.privacyguard.ui.viewmodel.ScanViewModel.this
                            kotlinx.coroutines.flow.MutableStateFlow r1 = com.privacyguard.ui.viewmodel.ScanViewModel.access$get_uiState$p(r1)
                            com.privacyguard.ui.viewmodel.ScanViewModel r2 = com.privacyguard.ui.viewmodel.ScanViewModel.this
                            r3 = 0
                        Lb:
                            java.lang.Object r4 = r1.getValue()
                            r5 = r4
                            com.privacyguard.ui.viewmodel.ScanUiState r5 = (com.privacyguard.ui.viewmodel.ScanUiState) r5
                            r16 = 0
                            java.util.List r6 = r24.getResult()
                            if (r6 != 0) goto L1f
                            java.util.List r6 = r5.getAppList()
                        L1f:
                            r8 = r6
                            java.util.List r6 = r24.getResult()
                            if (r6 == 0) goto L35
                            r7 = 0
                            java.lang.String r9 = r5.getSearchQuery()
                            com.privacyguard.data.model.RiskLevel r10 = r5.getSelectedRiskLevel()
                            java.util.List r6 = com.privacyguard.ui.viewmodel.ScanViewModel.access$applyFilters(r2, r6, r9, r10)
                            if (r6 != 0) goto L39
                        L35:
                            java.util.List r6 = r5.getFilteredList()
                        L39:
                            r9 = r6
                            java.util.List r6 = r24.getResult()
                            if (r6 != 0) goto L42
                            r6 = 1
                            goto L43
                        L42:
                            r6 = 0
                        L43:
                            r14 = 240(0xf0, float:3.36E-43)
                            r15 = 0
                            r10 = 0
                            r11 = 0
                            r12 = 0
                            r13 = 0
                            r7 = r24
                            com.privacyguard.ui.viewmodel.ScanUiState r6 = com.privacyguard.ui.viewmodel.ScanUiState.copy$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                            boolean r5 = r1.compareAndSet(r4, r6)
                            if (r5 == 0) goto Lef
                        L5e:
                            java.util.List r1 = r24.getResult()
                            if (r1 == 0) goto Lea
                            java.util.List r1 = r24.getResult()
                            com.privacyguard.util.RiskCalculator r2 = com.privacyguard.util.RiskCalculator.INSTANCE
                            int r10 = r2.calculateHealthScore(r1)
                            com.privacyguard.ui.viewmodel.ScanViewModel r2 = com.privacyguard.ui.viewmodel.ScanViewModel.this
                            com.privacyguard.data.repository.AppScanRepository r2 = com.privacyguard.ui.viewmodel.ScanViewModel.access$getAppScanRepository$p(r2)
                            java.util.List r11 = r2.getHighRiskApps()
                            com.privacyguard.ui.viewmodel.ScanViewModel r2 = com.privacyguard.ui.viewmodel.ScanViewModel.this
                            kotlinx.coroutines.flow.MutableStateFlow r2 = com.privacyguard.ui.viewmodel.ScanViewModel.access$get_uiState$p(r2)
                            r14 = 0
                        L7f:
                            java.lang.Object r15 = r2.getValue()
                            r3 = r15
                            com.privacyguard.ui.viewmodel.ScanUiState r3 = (com.privacyguard.ui.viewmodel.ScanUiState) r3
                            r16 = 0
                            r12 = 63
                            r13 = 0
                            r4 = 0
                            r5 = 0
                            r6 = 0
                            r7 = 0
                            r8 = 0
                            r9 = 0
                            com.privacyguard.ui.viewmodel.ScanUiState r3 = com.privacyguard.ui.viewmodel.ScanUiState.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                            boolean r4 = r2.compareAndSet(r15, r3)
                            if (r4 == 0) goto Le7
                        L9e:
                            com.privacyguard.ui.viewmodel.ScanViewModel r2 = com.privacyguard.ui.viewmodel.ScanViewModel.this
                            com.privacyguard.data.repository.LogRepository r2 = com.privacyguard.ui.viewmodel.ScanViewModel.access$getLogRepository$p(r2)
                            com.privacyguard.data.model.OperationLog r12 = new com.privacyguard.data.model.OperationLog
                            int r3 = r1.size()
                            java.lang.StringBuilder r4 = new java.lang.StringBuilder
                            r4.<init>()
                            java.lang.String r5 = "扫描了 "
                            java.lang.StringBuilder r4 = r4.append(r5)
                            java.lang.StringBuilder r3 = r4.append(r3)
                            java.lang.String r4 = " 个应用"
                            java.lang.StringBuilder r3 = r3.append(r4)
                            java.lang.String r18 = r3.toString()
                            long r19 = java.lang.System.currentTimeMillis()
                            r21 = 1
                            r22 = 0
                            r13 = 0
                            java.lang.String r15 = "com.privacyguard"
                            java.lang.String r16 = "隐私防护管家"
                            java.lang.String r17 = "SCAN"
                            r12.<init>(r13, r15, r16, r17, r18, r19, r21, r22)
                            r5 = r25
                            java.lang.Object r2 = r2.insertLog(r12, r5)
                            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            if (r2 != r3) goto Le4
                            return r2
                        Le4:
                            kotlin.Unit r2 = kotlin.Unit.INSTANCE
                            return r2
                        Le7:
                            r5 = r25
                            goto L7f
                        Lea:
                            r5 = r25
                            kotlin.Unit r1 = kotlin.Unit.INSTANCE
                            return r1
                        Lef:
                            r5 = r25
                            goto Lb
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.ScanViewModel$startScan$3.AnonymousClass1.emit(com.privacyguard.data.model.ScanProgress, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

package com.privacyguard.ui.screen;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.ui.viewmodel.ReportViewModel;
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

/* compiled from: ReportScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.screen.ReportScreenKt$ReportScreen$3$1", f = "ReportScreen.kt", i = {0, 0}, l = {83}, m = "invokeSuspend", n = {"msg\\1", "$i$a$-let-ReportScreenKt$ReportScreen$3$1$1\\1\\82\\0"}, s = {"L$1", "I$0"})
/* loaded from: classes11.dex */
final class ReportScreenKt$ReportScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<String> $exportMessage$delegate;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ ReportViewModel $viewModel;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReportScreenKt$ReportScreen$3$1(State<String> state, SnackbarHostState snackbarHostState, ReportViewModel reportViewModel, Continuation<? super ReportScreenKt$ReportScreen$3$1> continuation) {
        super(2, continuation);
        this.$exportMessage$delegate = state;
        this.$snackbarHostState = snackbarHostState;
        this.$viewModel = reportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportScreenKt$ReportScreen$3$1(this.$exportMessage$delegate, this.$snackbarHostState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReportScreenKt$ReportScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String ReportScreen$lambda$5;
        ReportViewModel reportViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ReportScreen$lambda$5 = ReportScreenKt.ReportScreen$lambda$5(this.$exportMessage$delegate);
                if (ReportScreen$lambda$5 != null) {
                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                    ReportViewModel reportViewModel2 = this.$viewModel;
                    SnackbarDuration snackbarDuration = SnackbarDuration.Short;
                    this.L$0 = reportViewModel2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ReportScreen$lambda$5);
                    this.I$0 = 0;
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, ReportScreen$lambda$5, null, false, snackbarDuration, this, 6, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    reportViewModel = reportViewModel2;
                    reportViewModel.clearExportMessage();
                }
                return Unit.INSTANCE;
            case 1:
                int i = this.I$0;
                reportViewModel = (ReportViewModel) this.L$0;
                ResultKt.throwOnFailure($result);
                reportViewModel.clearExportMessage();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

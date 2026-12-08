package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import com.privacyguard.data.model.CompareAnalysisResult;
import com.privacyguard.data.repository.CompareAnalysisRepository;
import com.privacyguard.ui.viewmodel.CompareViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CompareViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.CompareViewModel$loadAnalysis$1", f = "CompareViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
final class CompareViewModel$loadAnalysis$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CompareViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CompareViewModel$loadAnalysis$1(CompareViewModel compareViewModel, Continuation<? super CompareViewModel$loadAnalysis$1> continuation) {
        super(2, continuation);
        this.this$0 = compareViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompareViewModel$loadAnalysis$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CompareViewModel$loadAnalysis$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableStateFlow mutableStateFlow;
        CompareAnalysisRepository compareAnalysisRepository;
        Object analysisResult;
        MutableStateFlow mutableStateFlow2;
        CompareViewModel.UiState success;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableStateFlow = this.this$0._uiState;
                mutableStateFlow.setValue(CompareViewModel.UiState.Loading.INSTANCE);
                compareAnalysisRepository = this.this$0.compareAnalysisRepository;
                this.label = 1;
                analysisResult = compareAnalysisRepository.getAnalysisResult(this);
                if (analysisResult == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                analysisResult = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CompareAnalysisResult result = (CompareAnalysisResult) analysisResult;
        mutableStateFlow2 = this.this$0._uiState;
        if (!result.getHasSufficientData()) {
            success = CompareViewModel.UiState.NoData.INSTANCE;
        } else {
            success = new CompareViewModel.UiState.Success(result);
        }
        mutableStateFlow2.setValue(success);
        return Unit.INSTANCE;
    }
}

package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.repository.UsageStatsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: UsageViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.UsageViewModel$requestRefresh$1", f = "UsageViewModel.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
final class UsageViewModel$requestRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ UsageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageViewModel$requestRefresh$1(UsageViewModel usageViewModel, Continuation<? super UsageViewModel$requestRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = usageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageViewModel$requestRefresh$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UsageViewModel$requestRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        UsageStatsRepository usageStatsRepository;
        Object weeklyUsageStats;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        mutableStateFlow3 = this.this$0._allAppsStats;
                        usageStatsRepository = this.this$0.usageStatsRepository;
                        this.L$0 = mutableStateFlow3;
                        this.label = 1;
                        weeklyUsageStats = usageStatsRepository.getWeeklyUsageStats(this);
                        if (weeklyUsageStats == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableStateFlow4 = mutableStateFlow3;
                        break;
                    case 1:
                        mutableStateFlow4 = (MutableStateFlow) this.L$0;
                        ResultKt.throwOnFailure($result);
                        weeklyUsageStats = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableStateFlow4.setValue(weeklyUsageStats);
            } catch (Exception e) {
                mutableStateFlow2 = this.this$0._allAppsStats;
                mutableStateFlow2.setValue(CollectionsKt.emptyList());
            }
            return Unit.INSTANCE;
        } finally {
            mutableStateFlow = this.this$0._isLoading;
            mutableStateFlow.setValue(Boxing.boxBoolean(false));
        }
    }
}

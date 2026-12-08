package com.privacyguard.ui.screen;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.State;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.ChatMessageEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiAssistantScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.screen.AiAssistantScreenKt$AiAssistantScreen$3$1", f = "AiAssistantScreen.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class AiAssistantScreenKt$AiAssistantScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<List<ChatMessageEntity>> $messages$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AiAssistantScreenKt$AiAssistantScreen$3$1(LazyListState lazyListState, State<? extends List<ChatMessageEntity>> state, Continuation<? super AiAssistantScreenKt$AiAssistantScreen$3$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$messages$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiAssistantScreenKt$AiAssistantScreen$3$1(this.$listState, this.$messages$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAssistantScreenKt$AiAssistantScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        List AiAssistantScreen$lambda$4;
        List AiAssistantScreen$lambda$42;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AiAssistantScreen$lambda$4 = AiAssistantScreenKt.AiAssistantScreen$lambda$4(this.$messages$delegate);
                if (!AiAssistantScreen$lambda$4.isEmpty()) {
                    LazyListState lazyListState = this.$listState;
                    AiAssistantScreen$lambda$42 = AiAssistantScreenKt.AiAssistantScreen$lambda$4(this.$messages$delegate);
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(lazyListState, AiAssistantScreen$lambda$42.size() - 1, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.location.LocationRequestCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiAssistantViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.AiAssistantViewModel$sendMessage$1", f = "AiAssistantViewModel.kt", i = {2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6}, l = {94, LocationRequestCompat.QUALITY_LOW_POWER, 108, 117, 122, 131, 142}, m = "invokeSuspend", n = {"context", "systemPrompt", "context", "systemPrompt", "recentHistory", "apiMessages", "context", "systemPrompt", "recentHistory", "apiMessages", "result", "reply\\3", "$i$a$-fold-AiAssistantViewModel$sendMessage$1$2\\3\\120\\0", "context", "systemPrompt", "recentHistory", "apiMessages", "result", "error\\4", "$i$a$-fold-AiAssistantViewModel$sendMessage$1$3\\4\\120\\0", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0"})
/* loaded from: classes12.dex */
final class AiAssistantViewModel$sendMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $userInput;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ AiAssistantViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiAssistantViewModel$sendMessage$1(AiAssistantViewModel aiAssistantViewModel, String str, Continuation<? super AiAssistantViewModel$sendMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = aiAssistantViewModel;
        this.$userInput = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiAssistantViewModel$sendMessage$1(this.this$0, this.$userInput, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAssistantViewModel$sendMessage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x017c A[Catch: all -> 0x008b, Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:12:0x0035, B:15:0x0052, B:17:0x0067, B:19:0x0171, B:21:0x017c, B:25:0x01ce, B:30:0x007f, B:31:0x00f5, B:32:0x0116, B:34:0x011c, B:36:0x0136, B:40:0x0085, B:42:0x00cf, B:46:0x00c0), top: B:2:0x0009, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ce A[Catch: all -> 0x008b, Exception -> 0x008e, TRY_LEAVE, TryCatch #0 {Exception -> 0x008e, blocks: (B:12:0x0035, B:15:0x0052, B:17:0x0067, B:19:0x0171, B:21:0x017c, B:25:0x01ce, B:30:0x007f, B:31:0x00f5, B:32:0x0116, B:34:0x011c, B:36:0x0136, B:40:0x0085, B:42:0x00cf, B:46:0x00c0), top: B:2:0x0009, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c A[Catch: all -> 0x008b, Exception -> 0x008e, LOOP:0: B:32:0x0116->B:34:0x011c, LOOP_END, TryCatch #0 {Exception -> 0x008e, blocks: (B:12:0x0035, B:15:0x0052, B:17:0x0067, B:19:0x0171, B:21:0x017c, B:25:0x01ce, B:30:0x007f, B:31:0x00f5, B:32:0x0116, B:34:0x011c, B:36:0x0136, B:40:0x0085, B:42:0x00cf, B:46:0x00c0), top: B:2:0x0009, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.AiAssistantViewModel$sendMessage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.privacyguard.data.api;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DeepSeekApi.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.api.DeepSeekApiService", f = "DeepSeekApi.kt", i = {0, 0}, l = {54}, m = "chat-0E7RQCE", n = {"apiKey", "messages"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class DeepSeekApiService$chat$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeepSeekApiService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeepSeekApiService$chat$1(DeepSeekApiService deepSeekApiService, Continuation<? super DeepSeekApiService$chat$1> continuation) {
        super(continuation);
        this.this$0 = deepSeekApiService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m8376chat0E7RQCE = this.this$0.m8376chat0E7RQCE(null, null, this);
        return m8376chat0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m8376chat0E7RQCE : Result.m8427boximpl(m8376chat0E7RQCE);
    }
}

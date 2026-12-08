package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AiAssistantViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.AiAssistantViewModel", f = "AiAssistantViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {171, 174}, m = "buildPrivacyContext", n = {"cachedResult", "highRiskApps", "healthScore", "now", "todayStart", "monthStart", "cachedResult", "highRiskApps", "healthScore", "now", "todayStart", "monthStart", "todayCalls"}, s = {"L$0", "L$1", "I$0", "J$0", "J$1", "J$2", "L$0", "L$1", "I$0", "J$0", "J$1", "J$2", "I$1"})
/* loaded from: classes12.dex */
final class AiAssistantViewModel$buildPrivacyContext$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AiAssistantViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiAssistantViewModel$buildPrivacyContext$1(AiAssistantViewModel aiAssistantViewModel, Continuation<? super AiAssistantViewModel$buildPrivacyContext$1> continuation) {
        super(continuation);
        this.this$0 = aiAssistantViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object buildPrivacyContext;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        buildPrivacyContext = this.this$0.buildPrivacyContext(this);
        return buildPrivacyContext;
    }
}

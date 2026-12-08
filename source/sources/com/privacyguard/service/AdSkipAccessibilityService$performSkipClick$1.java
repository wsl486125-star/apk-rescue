package com.privacyguard.service;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AdSkipAccessibilityService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.service.AdSkipAccessibilityService$performSkipClick$1", f = "AdSkipAccessibilityService.kt", i = {}, l = {98, 105}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class AdSkipAccessibilityService$performSkipClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appName;
    final /* synthetic */ long $now;
    final /* synthetic */ String $packageName;
    int label;
    final /* synthetic */ AdSkipAccessibilityService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdSkipAccessibilityService$performSkipClick$1(AdSkipAccessibilityService adSkipAccessibilityService, String str, String str2, long j, Continuation<? super AdSkipAccessibilityService$performSkipClick$1> continuation) {
        super(2, continuation);
        this.this$0 = adSkipAccessibilityService;
        this.$packageName = str;
        this.$appName = str2;
        this.$now = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdSkipAccessibilityService$performSkipClick$1(this.this$0, this.$packageName, this.$appName, this.$now, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdSkipAccessibilityService$performSkipClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            switch(r1) {
                case 0: goto L19;
                case 1: goto L15;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L11:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L65
        L15:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L42
        L19:
            kotlin.ResultKt.throwOnFailure(r14)
            com.privacyguard.service.AdSkipAccessibilityService r1 = r13.this$0
            com.privacyguard.data.repository.LogRepository r1 = r1.getLogRepository()
            com.privacyguard.data.model.OperationLog r2 = new com.privacyguard.data.model.OperationLog
            java.lang.String r5 = r13.$packageName
            java.lang.String r6 = r13.$appName
            long r9 = r13.$now
            r11 = 1
            r12 = 0
            r3 = 0
            java.lang.String r7 = "SKIP_AD"
            java.lang.String r8 = "跳过了开屏广告"
            r2.<init>(r3, r5, r6, r7, r8, r9, r11, r12)
            r3 = r13
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4 = 1
            r13.label = r4
            java.lang.Object r1 = r1.insertLog(r2, r3)
            if (r1 != r0) goto L42
            return r0
        L42:
            com.privacyguard.service.AdSkipAccessibilityService r1 = r13.this$0
            com.privacyguard.data.db.dao.AdSkipLogDao r1 = r1.getAdSkipLogDao()
            com.privacyguard.data.model.AdSkipLog r2 = new com.privacyguard.data.model.AdSkipLog
            java.lang.String r5 = r13.$packageName
            java.lang.String r6 = r13.$appName
            long r7 = r13.$now
            r10 = 1
            r11 = 0
            r3 = 0
            r9 = 5
            r2.<init>(r3, r5, r6, r7, r9, r10, r11)
            r3 = r13
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4 = 2
            r13.label = r4
            java.lang.Object r1 = r1.insert(r2, r3)
            if (r1 != r0) goto L65
            return r0
        L65:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.service.AdSkipAccessibilityService$performSkipClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

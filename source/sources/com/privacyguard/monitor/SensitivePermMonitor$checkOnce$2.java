package com.privacyguard.monitor;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.PermCallEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SensitivePermMonitor.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/privacyguard/data/model/PermCallEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.monitor.SensitivePermMonitor$checkOnce$2", f = "SensitivePermMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
final class SensitivePermMonitor$checkOnce$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PermCallEvent>>, Object> {
    int label;
    final /* synthetic */ SensitivePermMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SensitivePermMonitor$checkOnce$2(SensitivePermMonitor sensitivePermMonitor, Continuation<? super SensitivePermMonitor$checkOnce$2> continuation) {
        super(2, continuation);
        this.this$0 = sensitivePermMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SensitivePermMonitor$checkOnce$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PermCallEvent>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PermCallEvent>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PermCallEvent>> continuation) {
        return ((SensitivePermMonitor$checkOnce$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r48) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.monitor.SensitivePermMonitor$checkOnce$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

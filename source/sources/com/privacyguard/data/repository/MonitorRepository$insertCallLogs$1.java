package com.privacyguard.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MonitorRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.repository.MonitorRepository", f = "MonitorRepository.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {16}, m = "insertCallLogs", n = {"events", "$this$forEach\\1", "element\\1", "event\\2", "now", "$i$f$forEach\\1\\15", "$i$a$-forEach-MonitorRepository$insertCallLogs$2\\2\\29\\0"}, s = {"L$0", "L$1", "L$3", "L$4", "J$0", "I$0", "I$1"})
/* loaded from: classes11.dex */
final class MonitorRepository$insertCallLogs$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MonitorRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MonitorRepository$insertCallLogs$1(MonitorRepository monitorRepository, Continuation<? super MonitorRepository$insertCallLogs$1> continuation) {
        super(continuation);
        this.this$0 = monitorRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.insertCallLogs(null, this);
    }
}

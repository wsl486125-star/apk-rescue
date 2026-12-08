package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.privacyguard.data.model.PermCallEvent;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: MonitorViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1", f = "MonitorViewModel.kt", i = {0, 0, 1, 1, 1}, l = {127, 130}, m = "invokeSuspend", n = {"$this$launch", "index", "$this$launch", NotificationCompat.CATEGORY_EVENT, "index"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes12.dex */
final class MonitorViewModel$startDemoMonitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PermCallEvent> $mockEvents;
    final /* synthetic */ int $preloadCount;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MonitorViewModel$startDemoMonitor$1(MonitorViewModel monitorViewModel, List<PermCallEvent> list, int i, Continuation<? super MonitorViewModel$startDemoMonitor$1> continuation) {
        super(2, continuation);
        this.this$0 = monitorViewModel;
        this.$mockEvents = list;
        this.$preloadCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MonitorViewModel$startDemoMonitor$1 monitorViewModel$startDemoMonitor$1 = new MonitorViewModel$startDemoMonitor$1(this.this$0, this.$mockEvents, this.$preloadCount, continuation);
        monitorViewModel$startDemoMonitor$1.L$0 = obj;
        return monitorViewModel$startDemoMonitor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MonitorViewModel$startDemoMonitor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:10:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00ac -> B:7:0x00af). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 1
            r4 = 0
            switch(r2) {
                case 0: goto L33;
                case 1: goto L28;
                case 2: goto L17;
                default: goto Lf;
            }
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L17:
            int r2 = r11.I$0
            java.lang.Object r5 = r11.L$1
            com.privacyguard.data.model.PermCallEvent r5 = (com.privacyguard.data.model.PermCallEvent) r5
            kotlin.ResultKt.throwOnFailure(r12)
            r6 = r5
            r5 = r2
            r2 = r1
            r1 = r0
            r0 = r12
            r12 = r11
            goto Laf
        L28:
            int r2 = r11.I$0
            kotlin.ResultKt.throwOnFailure(r12)
            r5 = r2
            r2 = r1
            r1 = r0
            r0 = r12
            r12 = r11
            goto L7d
        L33:
            kotlin.ResultKt.throwOnFailure(r12)
            com.privacyguard.ui.viewmodel.MonitorViewModel r2 = r11.this$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$get_recentEvents$p(r2)
            java.util.List<com.privacyguard.data.model.PermCallEvent> r5 = r11.$mockEvents
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            int r6 = r11.$preloadCount
            java.util.List r5 = kotlin.collections.CollectionsKt.take(r5, r6)
            r2.setValue(r5)
            com.privacyguard.ui.viewmodel.MonitorViewModel r2 = r11.this$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$get_todayStats$p(r2)
            com.privacyguard.ui.viewmodel.MonitorStats r5 = new com.privacyguard.ui.viewmodel.MonitorStats
            r6 = 28
            r7 = 4
            r8 = 24
            r5.<init>(r8, r6, r7)
            r2.setValue(r5)
            int r2 = r11.$preloadCount
            r5 = r2
            r2 = r1
            r1 = r0
            r0 = r12
            r12 = r11
        L63:
            boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r6 == 0) goto Lcc
            r6 = r12
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r12.L$0 = r1
            r12.L$1 = r4
            r12.I$0 = r5
            r12.label = r3
            r7 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r7, r6)
            if (r6 != r2) goto L7d
            return r2
        L7d:
            java.util.List<com.privacyguard.data.model.PermCallEvent> r6 = r12.$mockEvents
            int r6 = r6.size()
            if (r5 >= r6) goto Lca
            java.util.List<com.privacyguard.data.model.PermCallEvent> r6 = r12.$mockEvents
            java.lang.Object r6 = r6.get(r5)
            com.privacyguard.data.model.PermCallEvent r6 = (com.privacyguard.data.model.PermCallEvent) r6
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1$1 r8 = new com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1$1
            com.privacyguard.ui.viewmodel.MonitorViewModel r9 = r12.this$0
            r8.<init>(r9, r6, r4)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.L$0 = r1
            r12.L$1 = r6
            r12.I$0 = r5
            r10 = 2
            r12.label = r10
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r9)
            if (r7 != r2) goto Laf
            return r2
        Laf:
            com.privacyguard.ui.viewmodel.MonitorViewModel r7 = r12.this$0
            kotlinx.coroutines.flow.MutableStateFlow r7 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$get_notifyEnabled$p(r7)
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto Lca
            com.privacyguard.ui.viewmodel.MonitorViewModel r7 = r12.this$0
            com.privacyguard.util.NotificationHelper r7 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$getNotificationHelper$p(r7)
            r7.sendPermCallNotification(r6)
        Lca:
            int r5 = r5 + r3
            goto L63
        Lcc:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MonitorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1$1", f = "MonitorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.privacyguard.ui.viewmodel.MonitorViewModel$startDemoMonitor$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PermCallEvent $event;
        int label;
        final /* synthetic */ MonitorViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MonitorViewModel monitorViewModel, PermCallEvent permCallEvent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = monitorViewModel;
            this.$event = permCallEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutableStateFlow mutableStateFlow;
            MutableStateFlow mutableStateFlow2;
            MutableStateFlow mutableStateFlow3;
            Object value;
            MonitorStats monitorStats;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mutableStateFlow = this.this$0._recentEvents;
                    List listOf = CollectionsKt.listOf(this.$event);
                    mutableStateFlow2 = this.this$0._recentEvents;
                    mutableStateFlow.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) listOf, (Iterable) mutableStateFlow2.getValue()), 20));
                    mutableStateFlow3 = this.this$0._todayStats;
                    do {
                        value = mutableStateFlow3.getValue();
                        monitorStats = (MonitorStats) value;
                    } while (!mutableStateFlow3.compareAndSet(value, MonitorStats.copy$default(monitorStats, monitorStats.getCheckCount() + 1, monitorStats.getCallCount() + 1, 0, 4, null)));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}

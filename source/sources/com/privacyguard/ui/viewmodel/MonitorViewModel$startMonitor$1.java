package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.location.LocationRequestCompat;
import com.privacyguard.data.model.PermCallEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.MonitorViewModel$startMonitor$1", f = "MonitorViewModel.kt", i = {0, 1, 1, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4}, l = {88, 91, 92, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 113}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "events", "$this$launch", "events", "$this$launch", "events", "$this$forEach\\3", "element\\3", "event\\4", "$i$f$forEach\\3\\101", "$i$a$-forEach-MonitorViewModel$startMonitor$1$3\\4\\170\\0", "$this$launch", "events"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1"})
/* loaded from: classes12.dex */
final class MonitorViewModel$startMonitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MonitorViewModel$startMonitor$1(MonitorViewModel monitorViewModel, Continuation<? super MonitorViewModel$startMonitor$1> continuation) {
        super(2, continuation);
        this.this$0 = monitorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MonitorViewModel$startMonitor$1 monitorViewModel$startMonitor$1 = new MonitorViewModel$startMonitor$1(this.this$0, continuation);
        monitorViewModel$startMonitor$1.L$0 = obj;
        return monitorViewModel$startMonitor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MonitorViewModel$startMonitor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01e2 -> B:7:0x01e6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.MonitorViewModel$startMonitor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MonitorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.MonitorViewModel$startMonitor$1$2", f = "MonitorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.privacyguard.ui.viewmodel.MonitorViewModel$startMonitor$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PermCallEvent> $events;
        int label;
        final /* synthetic */ MonitorViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MonitorViewModel monitorViewModel, List<PermCallEvent> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = monitorViewModel;
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            MutableStateFlow mutableStateFlow;
            MutableStateFlow mutableStateFlow2;
            MutableStateFlow mutableStateFlow3;
            Object value;
            MonitorStats monitorStats;
            int size;
            MutableStateFlow mutableStateFlow4;
            Collection arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mutableStateFlow = this.this$0._recentEvents;
                    List<PermCallEvent> list = this.$events;
                    mutableStateFlow2 = this.this$0._recentEvents;
                    mutableStateFlow.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) list, (Iterable) mutableStateFlow2.getValue()), 20));
                    mutableStateFlow3 = this.this$0._todayStats;
                    List<PermCallEvent> list2 = this.$events;
                    MonitorViewModel monitorViewModel = this.this$0;
                    do {
                        value = mutableStateFlow3.getValue();
                        monitorStats = (MonitorStats) value;
                        size = list2.size() + monitorStats.getCallCount();
                        mutableStateFlow4 = monitorViewModel._recentEvents;
                        Iterable iterable = (Iterable) mutableStateFlow4.getValue();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((PermCallEvent) it.next()).getPackageName());
                        }
                    } while (!mutableStateFlow3.compareAndSet(value, MonitorStats.copy$default(monitorStats, 0, size, CollectionsKt.toSet((List) arrayList).size(), 1, null)));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}

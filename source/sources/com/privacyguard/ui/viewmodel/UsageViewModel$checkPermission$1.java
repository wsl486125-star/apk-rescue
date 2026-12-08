package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import androidx.datastore.core.DataStore;
import com.privacyguard.data.DemoData;
import com.privacyguard.data.repository.UsageStatsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: UsageViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1", f = "UsageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
final class UsageViewModel$checkPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ UsageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageViewModel$checkPermission$1(UsageViewModel usageViewModel, Continuation<? super UsageViewModel$checkPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = usageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageViewModel$checkPermission$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UsageViewModel$checkPermission$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        DataStore dataStore;
        Object first;
        MutableStateFlow mutableStateFlow;
        UsageStatsRepository usageStatsRepository;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                dataStore = this.this$0.dataStore;
                final Flow data = dataStore.getData();
                this.label = 1;
                first = FlowKt.first(new Flow<Boolean>() { // from class: com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                    /* renamed from: com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                        @DebugMetadata(c = "com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2", f = "UsageViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                            /*
                                r11 = this;
                                boolean r0 = r13 instanceof com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L14
                                r0 = r13
                                com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r1 = r1 & r2
                                if (r1 == 0) goto L14
                                int r1 = r0.label
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L19
                            L14:
                                com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r13)
                            L19:
                                java.lang.Object r1 = r0.result
                                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r3 = r0.label
                                switch(r3) {
                                    case 0: goto L3e;
                                    case 1: goto L2c;
                                    default: goto L24;
                                }
                            L24:
                                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                                r0.<init>(r1)
                                throw r0
                            L2c:
                                int r2 = r0.I$0
                                java.lang.Object r3 = r0.L$3
                                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                                java.lang.Object r4 = r0.L$2
                                java.lang.Object r5 = r0.L$1
                                com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                                java.lang.Object r12 = r0.L$0
                                kotlin.ResultKt.throwOnFailure(r1)
                                goto L88
                            L3e:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r3 = r11.$this_unsafeFlow
                                r5 = r0
                                r4 = r12
                                r6 = 0
                                r7 = r0
                                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                                r8 = r4
                                androidx.datastore.preferences.core.Preferences r8 = (androidx.datastore.preferences.core.Preferences) r8
                                r9 = 0
                                androidx.datastore.preferences.core.Preferences$Key r10 = com.privacyguard.ui.viewmodel.UsageViewModel.access$getKEY_DEMO_MODE$cp()
                                java.lang.Object r10 = r8.get(r10)
                                java.lang.Boolean r10 = (java.lang.Boolean) r10
                                if (r10 == 0) goto L5e
                                boolean r10 = r10.booleanValue()
                                goto L5f
                            L5e:
                                r10 = 0
                            L5f:
                                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10)
                                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                                r0.L$0 = r8
                                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                                r0.L$1 = r8
                                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                                r0.L$2 = r8
                                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                                r0.L$3 = r8
                                r0.I$0 = r6
                                r8 = 1
                                r0.label = r8
                                java.lang.Object r7 = r3.emit(r7, r0)
                                if (r7 != r2) goto L87
                                return r2
                            L87:
                                r2 = r6
                            L88:
                                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                                return r2
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.UsageViewModel$checkPermission$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation $completion) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), $completion);
                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                    }
                }, this);
                if (first == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                first = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean isDemo = ((Boolean) first).booleanValue();
        UsageViewModel usageViewModel = this.this$0;
        if (isDemo) {
            mutableStateFlow3 = usageViewModel._hasPermission;
            mutableStateFlow3.setValue(Boxing.boxBoolean(true));
            mutableStateFlow4 = this.this$0._allAppsStats;
            mutableStateFlow4.setValue(DemoData.INSTANCE.getDemoUsageStats());
            return Unit.INSTANCE;
        }
        mutableStateFlow = usageViewModel._hasPermission;
        usageStatsRepository = this.this$0.usageStatsRepository;
        mutableStateFlow.setValue(Boxing.boxBoolean(usageStatsRepository.checkPermission()));
        mutableStateFlow2 = this.this$0._hasPermission;
        if (((Boolean) mutableStateFlow2.getValue()).booleanValue()) {
            this.this$0.requestRefresh();
        }
        return Unit.INSTANCE;
    }
}

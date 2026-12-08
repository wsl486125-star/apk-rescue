package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.DemoData;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.RiskLevel;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.util.RiskCalculator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ScanViewModel.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001bJ.\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006'"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ScanViewModel;", "Landroidx/lifecycle/ViewModel;", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "logRepository", "Lcom/privacyguard/data/repository/LogRepository;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/privacyguard/data/repository/AppScanRepository;Lcom/privacyguard/data/repository/LogRepository;Landroidx/datastore/core/DataStore;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/privacyguard/ui/viewmodel/ScanUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_isDemoMode", "", "isDemoMode", "toggleDemoMode", "", "loadDemoData", "startScan", "search", "query", "", "filterByRisk", "level", "Lcom/privacyguard/data/model/RiskLevel;", "getAppByPackage", "Lcom/privacyguard/data/model/AppInfo;", "packageName", "applyFilters", "", "apps", "riskLevel", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class ScanViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isDemoMode;
    private final MutableStateFlow<ScanUiState> _uiState;
    private final AppScanRepository appScanRepository;
    private final DataStore<Preferences> dataStore;
    private final StateFlow<Boolean> isDemoMode;
    private final LogRepository logRepository;
    private final StateFlow<ScanUiState> uiState;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Preferences.Key<Boolean> KEY_DEMO_MODE = PreferencesKeys.booleanKey("demo_mode_enabled");

    @Inject
    public ScanViewModel(AppScanRepository appScanRepository, LogRepository logRepository, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        Intrinsics.checkNotNullParameter(logRepository, "logRepository");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.appScanRepository = appScanRepository;
        this.logRepository = logRepository;
        this.dataStore = dataStore;
        this._uiState = StateFlowKt.MutableStateFlow(new ScanUiState(false, null, null, null, null, null, 0, null, 255, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this._isDemoMode = StateFlowKt.MutableStateFlow(false);
        this.isDemoMode = FlowKt.asStateFlow(this._isDemoMode);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final StateFlow<ScanUiState> getUiState() {
        return this.uiState;
    }

    public final StateFlow<Boolean> isDemoMode() {
        return this.isDemoMode;
    }

    /* compiled from: ScanViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/privacyguard/ui/viewmodel/ScanViewModel$Companion;", "", "<init>", "()V", "KEY_DEMO_MODE", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getKEY_DEMO_MODE", "()Landroidx/datastore/preferences/core/Preferences$Key;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Preferences.Key<Boolean> getKEY_DEMO_MODE() {
            return ScanViewModel.KEY_DEMO_MODE;
        }
    }

    /* compiled from: ScanViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.ScanViewModel$1", f = "ScanViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.privacyguard.ui.viewmodel.ScanViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object first;
            MutableStateFlow mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow mutableStateFlow2 = ScanViewModel.this._isDemoMode;
                    final Flow data = ScanViewModel.this.dataStore.getData();
                    this.L$0 = mutableStateFlow2;
                    this.label = 1;
                    first = FlowKt.first(new Flow<Boolean>() { // from class: com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                        /* renamed from: com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                            @DebugMetadata(c = "com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2", f = "ScanViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                    boolean r0 = r13 instanceof com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L14
                                    r0 = r13
                                    com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r1 = r1 & r2
                                    if (r1 == 0) goto L14
                                    int r1 = r0.label
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L19
                                L14:
                                    com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2$1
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
                                    com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                                    java.lang.Object r12 = r0.L$0
                                    kotlin.ResultKt.throwOnFailure(r1)
                                    goto L8a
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
                                    com.privacyguard.ui.viewmodel.ScanViewModel$Companion r10 = com.privacyguard.ui.viewmodel.ScanViewModel.INSTANCE
                                    androidx.datastore.preferences.core.Preferences$Key r10 = r10.getKEY_DEMO_MODE()
                                    java.lang.Object r10 = r8.get(r10)
                                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                                    if (r10 == 0) goto L60
                                    boolean r10 = r10.booleanValue()
                                    goto L61
                                L60:
                                    r10 = 0
                                L61:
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
                                    if (r7 != r2) goto L89
                                    return r2
                                L89:
                                    r2 = r6
                                L8a:
                                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.ScanViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
                    mutableStateFlow = mutableStateFlow2;
                    break;
                case 1:
                    mutableStateFlow = (MutableStateFlow) this.L$0;
                    ResultKt.throwOnFailure($result);
                    first = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow.setValue(first);
            return Unit.INSTANCE;
        }
    }

    public final void toggleDemoMode() {
        boolean newValue = !this._isDemoMode.getValue().booleanValue();
        this._isDemoMode.setValue(Boolean.valueOf(newValue));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ScanViewModel$toggleDemoMode$1(this, newValue, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDemoData() {
        List apps = DemoData.INSTANCE.getDemoApps();
        List highRisk = DemoData.INSTANCE.getDemoHighRiskApps();
        int healthScore = RiskCalculator.INSTANCE.calculateHealthScore(apps);
        this._uiState.setValue(new ScanUiState(false, null, apps, apps, null, null, healthScore, highRisk, 51, null));
    }

    public final void startScan() {
        ScanUiState value;
        if (this._uiState.getValue().isScanning()) {
            return;
        }
        if (this._isDemoMode.getValue().booleanValue()) {
            loadDemoData();
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ScanViewModel$startScan$1(this, null), 3, null);
        } else {
            MutableStateFlow mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ScanUiState.copy$default(value, true, null, null, null, null, null, 0, null, 252, null)));
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ScanViewModel$startScan$3(this, null), 3, null);
        }
    }

    public final void search(String query) {
        String query2 = query;
        Intrinsics.checkNotNullParameter(query2, "query");
        MutableStateFlow mutableStateFlow = this._uiState;
        while (true) {
            ScanUiState value = mutableStateFlow.getValue();
            ScanUiState scanUiState = value;
            if (mutableStateFlow.compareAndSet(value, ScanUiState.copy$default(scanUiState, false, null, null, applyFilters(scanUiState.getAppList(), query2, scanUiState.getSelectedRiskLevel()), query2, null, 0, null, 231, null))) {
                return;
            } else {
                query2 = query;
            }
        }
    }

    public final void filterByRisk(RiskLevel level) {
        ScanUiState value;
        ScanUiState scanUiState;
        RiskLevel riskLevel;
        MutableStateFlow mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            scanUiState = value;
            riskLevel = scanUiState.getSelectedRiskLevel() == level ? null : level;
        } while (!mutableStateFlow.compareAndSet(value, ScanUiState.copy$default(scanUiState, false, null, null, applyFilters(scanUiState.getAppList(), scanUiState.getSearchQuery(), riskLevel), null, riskLevel, 0, null, 215, null)));
    }

    public final AppInfo getAppByPackage(String packageName) {
        Object obj;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator<T> it = this._uiState.getValue().getAppList().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((AppInfo) obj).getPackageName(), packageName)) {
                break;
            }
        }
        return (AppInfo) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AppInfo> applyFilters(List<AppInfo> apps, String query, RiskLevel riskLevel) {
        List result = apps;
        if (!StringsKt.isBlank(query)) {
            Collection arrayList = new ArrayList();
            for (Object obj : result) {
                AppInfo appInfo = (AppInfo) obj;
                if (((StringsKt.contains((CharSequence) appInfo.getAppName(), (CharSequence) query, true) || StringsKt.contains((CharSequence) appInfo.getPackageName(), (CharSequence) query, true)) ? 1 : null) != null) {
                    arrayList.add(obj);
                }
            }
            result = (List) arrayList;
        }
        if (riskLevel == null) {
            return result;
        }
        Collection arrayList2 = new ArrayList();
        for (Object obj2 : result) {
            if ((((AppInfo) obj2).getRiskLevel() == riskLevel ? 1 : null) != null) {
                arrayList2.add(obj2);
            }
        }
        return (List) arrayList2;
    }
}

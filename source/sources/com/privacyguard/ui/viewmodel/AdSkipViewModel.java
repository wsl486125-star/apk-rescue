package com.privacyguard.ui.viewmodel;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.spatial.RectListKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.model.AdSkipLog;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AdSkipViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B)\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\b\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u0006#"}, d2 = {"Lcom/privacyguard/ui/viewmodel/AdSkipViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "adSkipLogDao", "Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Landroid/content/Context;Lcom/privacyguard/data/db/dao/AdSkipLogDao;Landroidx/datastore/core/DataStore;)V", "_isServiceEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isServiceEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_monthSkipCount", "", "monthSkipCount", "getMonthSkipCount", "_totalTimeSaved", "totalTimeSaved", "getTotalTimeSaved", "_recentSkipLogs", "", "Lcom/privacyguard/data/model/AdSkipLog;", "recentSkipLogs", "getRecentSkipLogs", "loadDemoData", "", "checkServiceEnabled", "getMonthStartMs", "", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class AdSkipViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isServiceEnabled;
    private final MutableStateFlow<Integer> _monthSkipCount;
    private final MutableStateFlow<List<AdSkipLog>> _recentSkipLogs;
    private final MutableStateFlow<Integer> _totalTimeSaved;
    private final AdSkipLogDao adSkipLogDao;
    private final Context context;
    private final DataStore<Preferences> dataStore;
    private final StateFlow<Boolean> isServiceEnabled;
    private final StateFlow<Integer> monthSkipCount;
    private final StateFlow<List<AdSkipLog>> recentSkipLogs;
    private final StateFlow<Integer> totalTimeSaved;
    public static final int $stable = 8;
    private static final Preferences.Key<Boolean> KEY_DEMO_MODE = PreferencesKeys.booleanKey("demo_mode_enabled");

    @Inject
    public AdSkipViewModel(@ApplicationContext Context context, AdSkipLogDao adSkipLogDao, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adSkipLogDao, "adSkipLogDao");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.context = context;
        this.adSkipLogDao = adSkipLogDao;
        this.dataStore = dataStore;
        this._isServiceEnabled = StateFlowKt.MutableStateFlow(false);
        this.isServiceEnabled = FlowKt.asStateFlow(this._isServiceEnabled);
        this._monthSkipCount = StateFlowKt.MutableStateFlow(0);
        this.monthSkipCount = FlowKt.asStateFlow(this._monthSkipCount);
        this._totalTimeSaved = StateFlowKt.MutableStateFlow(0);
        this.totalTimeSaved = FlowKt.asStateFlow(this._totalTimeSaved);
        this._recentSkipLogs = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.recentSkipLogs = FlowKt.asStateFlow(this._recentSkipLogs);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public final StateFlow<Boolean> isServiceEnabled() {
        return this.isServiceEnabled;
    }

    public final StateFlow<Integer> getMonthSkipCount() {
        return this.monthSkipCount;
    }

    public final StateFlow<Integer> getTotalTimeSaved() {
        return this.totalTimeSaved;
    }

    public final StateFlow<List<AdSkipLog>> getRecentSkipLogs() {
        return this.recentSkipLogs;
    }

    /* compiled from: AdSkipViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.AdSkipViewModel$1", f = "AdSkipViewModel.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.privacyguard.ui.viewmodel.AdSkipViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AdSkipViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object obj;
            CoroutineScope $this$launch;
            AnonymousClass1 anonymousClass1;
            CoroutineScope $this$launch2 = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    obj = coroutine_suspended;
                    $this$launch = $this$launch2;
                    anonymousClass1 = this;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    obj = coroutine_suspended;
                    $this$launch = $this$launch2;
                    anonymousClass1 = this;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (CoroutineScopeKt.isActive($this$launch)) {
                AdSkipViewModel.this._isServiceEnabled.setValue(Boxing.boxBoolean(AdSkipViewModel.this.checkServiceEnabled()));
                anonymousClass1.L$0 = $this$launch;
                anonymousClass1.label = 1;
                if (DelayKt.delay(2000L, anonymousClass1) == obj) {
                    return obj;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AdSkipViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.AdSkipViewModel$2", f = "AdSkipViewModel.kt", i = {1}, l = {58, RectListKt.BitOffsetForGesturable}, m = "invokeSuspend", n = {"isDemo"}, s = {"Z$0"})
    /* renamed from: com.privacyguard.ui.viewmodel.AdSkipViewModel$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        boolean Z$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdSkipViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0072 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                switch(r1) {
                    case 0: goto L1c;
                    case 1: goto L17;
                    case 2: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L11:
                boolean r0 = r7.Z$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L74
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                r1 = r8
                goto L43
            L1c:
                kotlin.ResultKt.throwOnFailure(r8)
                com.privacyguard.ui.viewmodel.AdSkipViewModel r1 = com.privacyguard.ui.viewmodel.AdSkipViewModel.this
                androidx.datastore.core.DataStore r1 = com.privacyguard.ui.viewmodel.AdSkipViewModel.access$getDataStore$p(r1)
                kotlinx.coroutines.flow.Flow r1 = r1.getData()
                r2 = 0
                r3 = r1
                r4 = 0
                r5 = 0
                com.privacyguard.ui.viewmodel.AdSkipViewModel$2$invokeSuspend$$inlined$map$1 r6 = new com.privacyguard.ui.viewmodel.AdSkipViewModel$2$invokeSuspend$$inlined$map$1
                r6.<init>()
                kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
                r1 = r7
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r2 = 1
                r7.label = r2
                java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.first(r6, r1)
                if (r1 != r0) goto L43
                return r0
            L43:
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L51
                com.privacyguard.ui.viewmodel.AdSkipViewModel r2 = com.privacyguard.ui.viewmodel.AdSkipViewModel.this
                com.privacyguard.ui.viewmodel.AdSkipViewModel.access$loadDemoData(r2)
            L51:
                com.privacyguard.ui.viewmodel.AdSkipViewModel r2 = com.privacyguard.ui.viewmodel.AdSkipViewModel.this
                com.privacyguard.data.db.dao.AdSkipLogDao r2 = com.privacyguard.ui.viewmodel.AdSkipViewModel.access$getAdSkipLogDao$p(r2)
                kotlinx.coroutines.flow.Flow r2 = r2.getAll()
                com.privacyguard.ui.viewmodel.AdSkipViewModel$2$1 r3 = new com.privacyguard.ui.viewmodel.AdSkipViewModel$2$1
                com.privacyguard.ui.viewmodel.AdSkipViewModel r4 = com.privacyguard.ui.viewmodel.AdSkipViewModel.this
                r3.<init>()
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.Z$0 = r1
                r5 = 2
                r7.label = r5
                java.lang.Object r2 = r2.collect(r3, r4)
                if (r2 != r0) goto L73
                return r0
            L73:
                r0 = r1
            L74:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.AdSkipViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDemoData() {
        long now = System.currentTimeMillis();
        List demoLogs = CollectionsKt.listOf((Object[]) new AdSkipLog[]{new AdSkipLog(1L, "com.demo.shortvideo", "某短视频平台", now - 120000, 5), new AdSkipLog(2L, "com.demo.social", "某社交软件", now - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, 5), new AdSkipLog(3L, "com.demo.shopping", "某电商平台", now - 2700000, 5), new AdSkipLog(4L, "com.demo.shortvideo", "某短视频平台", now - 5400000, 5), new AdSkipLog(5L, "com.demo.social", "某社交软件", now - 10800000, 5), new AdSkipLog(6L, "com.demo.navigation", "某导航软件", now - WorkRequest.MAX_BACKOFF_MILLIS, 5), new AdSkipLog(7L, "com.demo.shopping", "某电商平台", now - 30000000, 5)});
        this._recentSkipLogs.setValue(CollectionsKt.take(demoLogs, 10));
        this._monthSkipCount.setValue(47);
        this._totalTimeSaved.setValue(235);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkServiceEnabled() {
        Object systemService = this.context.getSystemService("accessibility");
        AccessibilityManager am = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (am == null) {
            return false;
        }
        Iterable enabledServices = am.getEnabledAccessibilityServiceList(-1);
        Intrinsics.checkNotNull(enabledServices);
        Iterable iterable = enabledServices;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((AccessibilityServiceInfo) it.next()).getResolveInfo().serviceInfo.packageName, this.context.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getMonthStartMs() {
        Calendar cal = Calendar.getInstance();
        cal.set(5, 1);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        return cal.getTimeInMillis();
    }
}

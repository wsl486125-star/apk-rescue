package com.privacyguard.ui.viewmodel;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.DemoData;
import com.privacyguard.data.model.PermCallEvent;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.data.repository.MonitorRepository;
import com.privacyguard.monitor.SensitivePermMonitor;
import com.privacyguard.util.NotificationHelper;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: MonitorViewModel.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B9\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010&\u001a\u00020'J\b\u0010(\u001a\u00020'H\u0002J\u0006\u0010)\u001a\u00020'J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/privacyguard/ui/viewmodel/MonitorViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "monitorRepository", "Lcom/privacyguard/data/repository/MonitorRepository;", "logRepository", "Lcom/privacyguard/data/repository/LogRepository;", "notificationHelper", "Lcom/privacyguard/util/NotificationHelper;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Landroid/content/Context;Lcom/privacyguard/data/repository/MonitorRepository;Lcom/privacyguard/data/repository/LogRepository;Lcom/privacyguard/util/NotificationHelper;Landroidx/datastore/core/DataStore;)V", "sensitivePermMonitor", "Lcom/privacyguard/monitor/SensitivePermMonitor;", "_isMonitoring", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isMonitoring", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_recentEvents", "", "Lcom/privacyguard/data/model/PermCallEvent;", "recentEvents", "getRecentEvents", "_todayStats", "Lcom/privacyguard/ui/viewmodel/MonitorStats;", "todayStats", "getTodayStats", "_notifyEnabled", "notifyEnabled", "getNotifyEnabled", "_isDemoMode", "monitorJob", "Lkotlinx/coroutines/Job;", "startMonitor", "", "startDemoMonitor", "stopMonitor", "toggleNotify", "onCleared", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class MonitorViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isDemoMode;
    private final MutableStateFlow<Boolean> _isMonitoring;
    private final MutableStateFlow<Boolean> _notifyEnabled;
    private final MutableStateFlow<List<PermCallEvent>> _recentEvents;
    private final MutableStateFlow<MonitorStats> _todayStats;
    private final Context context;
    private final DataStore<Preferences> dataStore;
    private final StateFlow<Boolean> isMonitoring;
    private final LogRepository logRepository;
    private Job monitorJob;
    private final MonitorRepository monitorRepository;
    private final NotificationHelper notificationHelper;
    private final StateFlow<Boolean> notifyEnabled;
    private final StateFlow<List<PermCallEvent>> recentEvents;
    private final SensitivePermMonitor sensitivePermMonitor;
    private final StateFlow<MonitorStats> todayStats;
    public static final int $stable = 8;
    private static final Preferences.Key<Boolean> KEY_NOTIFY_ENABLED = PreferencesKeys.booleanKey("monitor_notify_enabled");
    private static final Preferences.Key<Boolean> KEY_DEMO_MODE = PreferencesKeys.booleanKey("demo_mode_enabled");

    @Inject
    public MonitorViewModel(@ApplicationContext Context context, MonitorRepository monitorRepository, LogRepository logRepository, NotificationHelper notificationHelper, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monitorRepository, "monitorRepository");
        Intrinsics.checkNotNullParameter(logRepository, "logRepository");
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.context = context;
        this.monitorRepository = monitorRepository;
        this.logRepository = logRepository;
        this.notificationHelper = notificationHelper;
        this.dataStore = dataStore;
        this.sensitivePermMonitor = new SensitivePermMonitor(this.context);
        this._isMonitoring = StateFlowKt.MutableStateFlow(false);
        this.isMonitoring = FlowKt.asStateFlow(this._isMonitoring);
        this._recentEvents = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.recentEvents = FlowKt.asStateFlow(this._recentEvents);
        this._todayStats = StateFlowKt.MutableStateFlow(new MonitorStats(0, 0, 0, 7, null));
        this.todayStats = FlowKt.asStateFlow(this._todayStats);
        this._notifyEnabled = StateFlowKt.MutableStateFlow(true);
        this.notifyEnabled = FlowKt.asStateFlow(this._notifyEnabled);
        this._isDemoMode = StateFlowKt.MutableStateFlow(false);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final StateFlow<Boolean> isMonitoring() {
        return this.isMonitoring;
    }

    public final StateFlow<List<PermCallEvent>> getRecentEvents() {
        return this.recentEvents;
    }

    public final StateFlow<MonitorStats> getTodayStats() {
        return this.todayStats;
    }

    public final StateFlow<Boolean> getNotifyEnabled() {
        return this.notifyEnabled;
    }

    /* compiled from: MonitorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.MonitorViewModel$1", f = "MonitorViewModel.kt", i = {}, l = {69, 72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.privacyguard.ui.viewmodel.MonitorViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MonitorViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0080 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                switch(r1) {
                    case 0: goto L23;
                    case 1: goto L1a;
                    case 2: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L11:
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.flow.MutableStateFlow r0 = (kotlinx.coroutines.flow.MutableStateFlow) r0
                kotlin.ResultKt.throwOnFailure(r9)
                r2 = r9
                goto L82
            L1a:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = (kotlinx.coroutines.flow.MutableStateFlow) r1
                kotlin.ResultKt.throwOnFailure(r9)
                r2 = r9
                goto L52
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                com.privacyguard.ui.viewmodel.MonitorViewModel r1 = com.privacyguard.ui.viewmodel.MonitorViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r1 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$get_notifyEnabled$p(r1)
                com.privacyguard.ui.viewmodel.MonitorViewModel r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.this
                androidx.datastore.core.DataStore r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$getDataStore$p(r2)
                kotlinx.coroutines.flow.Flow r2 = r2.getData()
                r3 = 0
                r4 = r2
                r5 = 0
                r6 = 0
                com.privacyguard.ui.viewmodel.MonitorViewModel$1$invokeSuspend$$inlined$map$1 r7 = new com.privacyguard.ui.viewmodel.MonitorViewModel$1$invokeSuspend$$inlined$map$1
                r7.<init>()
                kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
                r2 = r8
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r8.L$0 = r1
                r3 = 1
                r8.label = r3
                java.lang.Object r2 = kotlinx.coroutines.flow.FlowKt.first(r7, r2)
                if (r2 != r0) goto L52
                return r0
            L52:
                r1.setValue(r2)
                com.privacyguard.ui.viewmodel.MonitorViewModel r1 = com.privacyguard.ui.viewmodel.MonitorViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r1 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$get_isDemoMode$p(r1)
                com.privacyguard.ui.viewmodel.MonitorViewModel r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.this
                androidx.datastore.core.DataStore r2 = com.privacyguard.ui.viewmodel.MonitorViewModel.access$getDataStore$p(r2)
                kotlinx.coroutines.flow.Flow r2 = r2.getData()
                r3 = 0
                r4 = r2
                r5 = 0
                r6 = 0
                com.privacyguard.ui.viewmodel.MonitorViewModel$1$invokeSuspend$$inlined$map$2 r7 = new com.privacyguard.ui.viewmodel.MonitorViewModel$1$invokeSuspend$$inlined$map$2
                r7.<init>()
                kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
                r2 = r8
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r8.L$0 = r1
                r3 = 2
                r8.label = r3
                java.lang.Object r2 = kotlinx.coroutines.flow.FlowKt.first(r7, r2)
                if (r2 != r0) goto L81
                return r0
            L81:
                r0 = r1
            L82:
                r0.setValue(r2)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.MonitorViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void startMonitor() {
        Job launch$default;
        Job job = this.monitorJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        this._isMonitoring.setValue(true);
        this.sensitivePermMonitor.resetSnapshot();
        if (!this._isDemoMode.getValue().booleanValue()) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new MonitorViewModel$startMonitor$1(this, null), 2, null);
            this.monitorJob = launch$default;
        } else {
            startDemoMonitor();
        }
    }

    private final void startDemoMonitor() {
        Job launch$default;
        List mockEvents = DemoData.INSTANCE.getDemoMonitorEvents();
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new MonitorViewModel$startDemoMonitor$1(this, mockEvents, 5, null), 2, null);
        this.monitorJob = launch$default;
    }

    public final void stopMonitor() {
        Job job = this.monitorJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.monitorJob = null;
        this._isMonitoring.setValue(false);
    }

    public final void toggleNotify() {
        boolean newValue = !this._notifyEnabled.getValue().booleanValue();
        this._notifyEnabled.setValue(Boolean.valueOf(newValue));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MonitorViewModel$toggleNotify$1(this, newValue, null), 3, null);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        stopMonitor();
    }
}

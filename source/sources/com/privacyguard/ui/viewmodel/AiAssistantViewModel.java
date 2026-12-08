package com.privacyguard.ui.viewmodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.privacyguard.data.api.DeepSeekApiService;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.model.ChatMessageEntity;
import com.privacyguard.data.model.HighRiskAppBrief;
import com.privacyguard.data.model.PhonePrivacyContext;
import com.privacyguard.data.repository.AppScanRepository;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AiAssistantViewModel.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0019J\u0006\u0010+\u001a\u00020)J\u000e\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0019J\u000e\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020/H\u0002J\u000e\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020\u0019J\u0006\u00105\u001a\u00020)J\u0006\u00106\u001a\u00020)J\u0006\u00107\u001a\u00020)J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0002J\u0010\u0010;\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006="}, d2 = {"Lcom/privacyguard/ui/viewmodel/AiAssistantViewModel;", "Landroidx/lifecycle/ViewModel;", "chatMessageDao", "Lcom/privacyguard/data/db/dao/ChatMessageDao;", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "sensitiveCallLogDao", "Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "operationLogDao", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/privacyguard/data/db/dao/ChatMessageDao;Lcom/privacyguard/data/repository/AppScanRepository;Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;Lcom/privacyguard/data/db/dao/OperationLogDao;Landroidx/datastore/core/DataStore;)V", "deepSeekService", "Lcom/privacyguard/data/api/DeepSeekApiService;", "messages", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/privacyguard/data/model/ChatMessageEntity;", "getMessages", "()Lkotlinx/coroutines/flow/StateFlow;", "_inputText", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "inputText", "getInputText", "_isLoading", "", "isLoading", "_apiKey", "apiKey", "getApiKey", "_showApiKeyDialog", "showApiKeyDialog", "getShowApiKeyDialog", "quickQuestions", "getQuickQuestions", "()Ljava/util/List;", "onInputChange", "", "text", "sendMessage", "sendQuickQuestion", "question", "buildPrivacyContext", "Lcom/privacyguard/data/model/PhonePrivacyContext;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildSystemPrompt", "context", "saveApiKey", "key", "clearMessages", "showApiKeySettings", "dismissApiKeyDialog", "dayStartMs", "", "now", "monthStartMs", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class AiAssistantViewModel extends ViewModel {
    private final MutableStateFlow<String> _apiKey;
    private final MutableStateFlow<String> _inputText;
    private final MutableStateFlow<Boolean> _isLoading;
    private final MutableStateFlow<Boolean> _showApiKeyDialog;
    private final StateFlow<String> apiKey;
    private final AppScanRepository appScanRepository;
    private final ChatMessageDao chatMessageDao;
    private final DataStore<Preferences> dataStore;
    private final DeepSeekApiService deepSeekService;
    private final StateFlow<String> inputText;
    private final StateFlow<Boolean> isLoading;
    private final StateFlow<List<ChatMessageEntity>> messages;
    private final OperationLogDao operationLogDao;
    private final List<String> quickQuestions;
    private final SensitiveCallLogDao sensitiveCallLogDao;
    private final StateFlow<Boolean> showApiKeyDialog;
    public static final int $stable = 8;
    private static final Preferences.Key<String> KEY_API_KEY = PreferencesKeys.stringKey("deepseek_api_key");

    @Inject
    public AiAssistantViewModel(ChatMessageDao chatMessageDao, AppScanRepository appScanRepository, SensitiveCallLogDao sensitiveCallLogDao, OperationLogDao operationLogDao, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(chatMessageDao, "chatMessageDao");
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        Intrinsics.checkNotNullParameter(sensitiveCallLogDao, "sensitiveCallLogDao");
        Intrinsics.checkNotNullParameter(operationLogDao, "operationLogDao");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.chatMessageDao = chatMessageDao;
        this.appScanRepository = appScanRepository;
        this.sensitiveCallLogDao = sensitiveCallLogDao;
        this.operationLogDao = operationLogDao;
        this.dataStore = dataStore;
        this.deepSeekService = new DeepSeekApiService();
        this.messages = FlowKt.stateIn(this.chatMessageDao.getAllMessages(), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), CollectionsKt.emptyList());
        this._inputText = StateFlowKt.MutableStateFlow("");
        this.inputText = FlowKt.asStateFlow(this._inputText);
        this._isLoading = StateFlowKt.MutableStateFlow(false);
        this.isLoading = FlowKt.asStateFlow(this._isLoading);
        this._apiKey = StateFlowKt.MutableStateFlow("");
        this.apiKey = FlowKt.asStateFlow(this._apiKey);
        this._showApiKeyDialog = StateFlowKt.MutableStateFlow(false);
        this.showApiKeyDialog = FlowKt.asStateFlow(this._showApiKeyDialog);
        this.quickQuestions = CollectionsKt.listOf((Object[]) new String[]{"我的手机现在安全吗？", "哪个应用最危险？", "摄像头权限有什么风险？", "如何保护我的隐私？", "为什么要关注后台权限？"});
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final StateFlow<List<ChatMessageEntity>> getMessages() {
        return this.messages;
    }

    public final StateFlow<String> getInputText() {
        return this.inputText;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    public final StateFlow<String> getApiKey() {
        return this.apiKey;
    }

    public final StateFlow<Boolean> getShowApiKeyDialog() {
        return this.showApiKeyDialog;
    }

    public final List<String> getQuickQuestions() {
        return this.quickQuestions;
    }

    /* compiled from: AiAssistantViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.privacyguard.ui.viewmodel.AiAssistantViewModel$1", f = "AiAssistantViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.privacyguard.ui.viewmodel.AiAssistantViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiAssistantViewModel.this.new AnonymousClass1(continuation);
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
                    MutableStateFlow mutableStateFlow2 = AiAssistantViewModel.this._apiKey;
                    final Flow data = AiAssistantViewModel.this.dataStore.getData();
                    this.L$0 = mutableStateFlow2;
                    this.label = 1;
                    first = FlowKt.first(new Flow<String>() { // from class: com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                        /* renamed from: com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                            @DebugMetadata(c = "com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2", f = "AiAssistantViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                    boolean r0 = r13 instanceof com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L14
                                    r0 = r13
                                    com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r1 = r1 & r2
                                    if (r1 == 0) goto L14
                                    int r1 = r0.label
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L19
                                L14:
                                    com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2$1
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
                                    com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                                    java.lang.Object r12 = r0.L$0
                                    kotlin.ResultKt.throwOnFailure(r1)
                                    goto L80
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
                                    androidx.datastore.preferences.core.Preferences$Key r10 = com.privacyguard.ui.viewmodel.AiAssistantViewModel.access$getKEY_API_KEY$cp()
                                    java.lang.Object r10 = r8.get(r10)
                                    java.lang.String r10 = (java.lang.String) r10
                                    if (r10 != 0) goto L5b
                                    java.lang.String r10 = ""
                                L5b:
                                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                                    r0.L$0 = r7
                                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                                    r0.L$1 = r7
                                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                                    r0.L$2 = r7
                                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                                    r0.L$3 = r7
                                    r0.I$0 = r6
                                    r7 = 1
                                    r0.label = r7
                                    java.lang.Object r7 = r3.emit(r10, r0)
                                    if (r7 != r2) goto L7f
                                    return r2
                                L7f:
                                    r2 = r6
                                L80:
                                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.AiAssistantViewModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super String> flowCollector, Continuation $completion) {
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

    public final void onInputChange(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this._inputText.setValue(text);
    }

    public final void sendMessage() {
        String userInput = StringsKt.trim((CharSequence) this._inputText.getValue()).toString();
        if ((userInput.length() == 0) || this._isLoading.getValue().booleanValue()) {
            return;
        }
        if (!(this._apiKey.getValue().length() == 0)) {
            this._inputText.setValue("");
            this._isLoading.setValue(true);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAssistantViewModel$sendMessage$1(this, userInput, null), 3, null);
            return;
        }
        this._showApiKeyDialog.setValue(true);
    }

    public final void sendQuickQuestion(String question) {
        Intrinsics.checkNotNullParameter(question, "question");
        this._inputText.setValue(question);
        sendMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x016a A[LOOP:0: B:18:0x0164->B:20:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildPrivacyContext(kotlin.coroutines.Continuation<? super com.privacyguard.data.model.PhonePrivacyContext> r33) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.viewmodel.AiAssistantViewModel.buildPrivacyContext(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildSystemPrompt(PhonePrivacyContext context) {
        String appListStr;
        if (context.getHighRiskApps().isEmpty()) {
            appListStr = "暂无高危应用";
        } else {
            appListStr = CollectionsKt.joinToString$default(context.getHighRiskApps(), "\n", null, null, 0, null, new Function1() { // from class: com.privacyguard.ui.viewmodel.AiAssistantViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AiAssistantViewModel.buildSystemPrompt$lambda$2((HighRiskAppBrief) obj);
                }
            }, 30, null);
        }
        return StringsKt.trimIndent("\n你是\"隐私守护\"App的专属AI助手，名字叫\"守护者\"。\n你是一位专业的Android手机隐私安全专家，说话简洁友好，\n能用通俗易懂的语言解释隐私风险，给出实用建议。\n\n当前用户的手机隐私状况如下：\n- 整体隐私健康分：" + context.getHealthScore() + "分（满分100，分数越高越安全）\n- 已扫描应用总数：" + context.getTotalApps() + "个\n- 高危应用数量：" + context.getHighRiskCount() + "个\n- 今日检测到权限调用：" + context.getTodayCallCount() + "次\n- 本月生成隐私报告：" + context.getReportCount() + "次\n\n高危应用列表：\n" + appListStr + "\n\n回答规则：\n1. 优先结合用户手机的真实数据给出个性化建议\n2. 解释专业术语时用生活化比喻\n3. 给出建议时分点列出，清晰易操作\n4. 回复长度适中，不超过300字\n5. 如果用户问与隐私安全无关的问题，礼貌引导回隐私话题\n6. 开场不需要自我介绍，直接回答问题\n        ");
    }

    static final CharSequence buildSystemPrompt$lambda$2(HighRiskAppBrief it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "- " + it.getAppName() + "（风险分" + it.getRiskScore() + "）";
    }

    public final void saveApiKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this._apiKey.setValue(key);
        this._showApiKeyDialog.setValue(false);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAssistantViewModel$saveApiKey$1(this, key, null), 3, null);
    }

    public final void clearMessages() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAssistantViewModel$clearMessages$1(this, null), 3, null);
    }

    public final void showApiKeySettings() {
        this._showApiKeyDialog.setValue(true);
    }

    public final void dismissApiKeyDialog() {
        this._showApiKeyDialog.setValue(false);
    }

    private final long dayStartMs(long now) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(now);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        return cal.getTimeInMillis();
    }

    private final long monthStartMs(long now) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(now);
        cal.set(5, 1);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        return cal.getTimeInMillis();
    }
}

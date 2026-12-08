package com.privacyguard.data.api;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: DeepSeekApi.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.api.DeepSeekApiService$chat$2", f = "DeepSeekApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DeepSeekApiService$chat$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ List<ChatMessageApi> $messages;
    int label;
    final /* synthetic */ DeepSeekApiService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeepSeekApiService$chat$2(List<ChatMessageApi> list, DeepSeekApiService deepSeekApiService, String str, Continuation<? super DeepSeekApiService$chat$2> continuation) {
        super(2, continuation);
        this.$messages = list;
        this.this$0 = deepSeekApiService;
        this.$apiKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeepSeekApiService$chat$2(this.$messages, this.this$0, this.$apiKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<String>> continuation) {
        return ((DeepSeekApiService$chat$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object m8428constructorimpl;
        Gson gson;
        OkHttpClient okHttpClient;
        Gson gson2;
        ChatMessageApi message;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    ChatRequest requestBody = new ChatRequest("deepseek-chat", this.$messages, false, 1024);
                    gson = this.this$0.gson;
                    String json = gson.toJson(requestBody);
                    Request.Builder addHeader = new Request.Builder().url("https://api.deepseek.com/v1/chat/completions").addHeader("Authorization", "Bearer " + this.$apiKey).addHeader("Content-Type", "application/json");
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    Intrinsics.checkNotNull(json);
                    Request request = addHeader.post(companion.create(json, MediaType.INSTANCE.get("application/json"))).build();
                    okHttpClient = this.this$0.client;
                    Response execute = okHttpClient.newCall(request).execute();
                    DeepSeekApiService deepSeekApiService = this.this$0;
                    try {
                        Response response = execute;
                        ResponseBody body = response.body();
                        String string = body != null ? body.string() : null;
                        if (response.isSuccessful() && string != null) {
                            gson2 = deepSeekApiService.gson;
                            Choice choice = (Choice) CollectionsKt.firstOrNull((List) ((ChatResponse) gson2.fromJson(string, ChatResponse.class)).getChoices());
                            String content = (choice == null || (message = choice.getMessage()) == null) ? null : message.getContent();
                            if (content != null) {
                                Result.Companion companion2 = Result.INSTANCE;
                                m8428constructorimpl = Result.m8428constructorimpl(content);
                            } else {
                                Result.Companion companion3 = Result.INSTANCE;
                                m8428constructorimpl = Result.m8428constructorimpl(ResultKt.createFailure(new Exception("响应内容为空")));
                            }
                        } else {
                            Result.Companion companion4 = Result.INSTANCE;
                            m8428constructorimpl = Result.m8428constructorimpl(ResultKt.createFailure(new Exception("请求失败：" + response.code() + " " + (string == null ? "" : string))));
                        }
                        CloseableKt.closeFinally(execute, null);
                    } finally {
                    }
                } catch (Exception e) {
                    Result.Companion companion5 = Result.INSTANCE;
                    m8428constructorimpl = Result.m8428constructorimpl(ResultKt.createFailure(e));
                }
                return Result.m8427boximpl(m8428constructorimpl);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

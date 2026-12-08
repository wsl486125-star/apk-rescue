package com.privacyguard.data.api;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeepSeekApi.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/privacyguard/data/api/ChatRequest;", "", "model", "", "messages", "", "Lcom/privacyguard/data/api/ChatMessageApi;", "stream", "", "maxTokens", "", "<init>", "(Ljava/lang/String;Ljava/util/List;ZI)V", "getModel", "()Ljava/lang/String;", "getMessages", "()Ljava/util/List;", "getStream", "()Z", "getMaxTokens", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes3.dex */
public final /* data */ class ChatRequest {
    public static final int $stable = 8;

    @SerializedName("max_tokens")
    private final int maxTokens;
    private final List<ChatMessageApi> messages;
    private final String model;
    private final boolean stream;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatRequest copy$default(ChatRequest chatRequest, String str, List list, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chatRequest.model;
        }
        if ((i2 & 2) != 0) {
            list = chatRequest.messages;
        }
        if ((i2 & 4) != 0) {
            z = chatRequest.stream;
        }
        if ((i2 & 8) != 0) {
            i = chatRequest.maxTokens;
        }
        return chatRequest.copy(str, list, z, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final List<ChatMessageApi> component2() {
        return this.messages;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getStream() {
        return this.stream;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMaxTokens() {
        return this.maxTokens;
    }

    public final ChatRequest copy(String model, List<ChatMessageApi> messages, boolean stream, int maxTokens) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new ChatRequest(model, messages, stream, maxTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatRequest)) {
            return false;
        }
        ChatRequest chatRequest = (ChatRequest) other;
        return Intrinsics.areEqual(this.model, chatRequest.model) && Intrinsics.areEqual(this.messages, chatRequest.messages) && this.stream == chatRequest.stream && this.maxTokens == chatRequest.maxTokens;
    }

    public int hashCode() {
        return (((((this.model.hashCode() * 31) + this.messages.hashCode()) * 31) + Boolean.hashCode(this.stream)) * 31) + Integer.hashCode(this.maxTokens);
    }

    public String toString() {
        return "ChatRequest(model=" + this.model + ", messages=" + this.messages + ", stream=" + this.stream + ", maxTokens=" + this.maxTokens + ")";
    }

    public ChatRequest(String model, List<ChatMessageApi> messages, boolean stream, int maxTokens) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.model = model;
        this.messages = messages;
        this.stream = stream;
        this.maxTokens = maxTokens;
    }

    public final String getModel() {
        return this.model;
    }

    public final List<ChatMessageApi> getMessages() {
        return this.messages;
    }

    public final boolean getStream() {
        return this.stream;
    }

    public final int getMaxTokens() {
        return this.maxTokens;
    }
}

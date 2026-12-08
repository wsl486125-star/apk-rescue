package com.privacyguard.data.api;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeepSeekApi.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/privacyguard/data/api/Choice;", "", "message", "Lcom/privacyguard/data/api/ChatMessageApi;", "<init>", "(Lcom/privacyguard/data/api/ChatMessageApi;)V", "getMessage", "()Lcom/privacyguard/data/api/ChatMessageApi;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes3.dex */
public final /* data */ class Choice {
    public static final int $stable = 0;
    private final ChatMessageApi message;

    public static /* synthetic */ Choice copy$default(Choice choice, ChatMessageApi chatMessageApi, int i, Object obj) {
        if ((i & 1) != 0) {
            chatMessageApi = choice.message;
        }
        return choice.copy(chatMessageApi);
    }

    /* renamed from: component1, reason: from getter */
    public final ChatMessageApi getMessage() {
        return this.message;
    }

    public final Choice copy(ChatMessageApi message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Choice(message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Choice) && Intrinsics.areEqual(this.message, ((Choice) other).message);
    }

    public int hashCode() {
        return this.message.hashCode();
    }

    public String toString() {
        return "Choice(message=" + this.message + ")";
    }

    public Choice(ChatMessageApi message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    public final ChatMessageApi getMessage() {
        return this.message;
    }
}

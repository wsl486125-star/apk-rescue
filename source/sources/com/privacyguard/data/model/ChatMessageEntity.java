package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatMessageEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/privacyguard/data/model/ChatMessageEntity;", "", "id", "", "role", "", "content", "timestamp", "isError", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;JZ)V", "getId", "()J", "getRole", "()Ljava/lang/String;", "getContent", "getTimestamp", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class ChatMessageEntity {
    public static final int $stable = 0;
    private final String content;
    private final long id;
    private final boolean isError;
    private final String role;
    private final long timestamp;

    public static /* synthetic */ ChatMessageEntity copy$default(ChatMessageEntity chatMessageEntity, long j, String str, String str2, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = chatMessageEntity.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = chatMessageEntity.role;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = chatMessageEntity.content;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j2 = chatMessageEntity.timestamp;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            z = chatMessageEntity.isError;
        }
        return chatMessageEntity.copy(j3, str3, str4, j4, z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    public final ChatMessageEntity copy(long id, String role, String content, long timestamp, boolean isError) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        return new ChatMessageEntity(id, role, content, timestamp, isError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessageEntity)) {
            return false;
        }
        ChatMessageEntity chatMessageEntity = (ChatMessageEntity) other;
        return this.id == chatMessageEntity.id && Intrinsics.areEqual(this.role, chatMessageEntity.role) && Intrinsics.areEqual(this.content, chatMessageEntity.content) && this.timestamp == chatMessageEntity.timestamp && this.isError == chatMessageEntity.isError;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.role.hashCode()) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.isError);
    }

    public String toString() {
        return "ChatMessageEntity(id=" + this.id + ", role=" + this.role + ", content=" + this.content + ", timestamp=" + this.timestamp + ", isError=" + this.isError + ")";
    }

    public ChatMessageEntity(long id, String role, String content, long timestamp, boolean isError) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.role = role;
        this.content = content;
        this.timestamp = timestamp;
        this.isError = isError;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ ChatMessageEntity(long r9, java.lang.String r11, java.lang.String r12, long r13, boolean r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 1
            if (r0 == 0) goto L8
            r9 = 0
            r1 = r9
            goto L9
        L8:
            r1 = r9
        L9:
            r9 = r16 & 16
            if (r9 == 0) goto L10
            r9 = 0
            r7 = r9
            goto L11
        L10:
            r7 = r15
        L11:
            r0 = r8
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r3, r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.data.model.ChatMessageEntity.<init>(long, java.lang.String, java.lang.String, long, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final long getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean isError() {
        return this.isError;
    }
}

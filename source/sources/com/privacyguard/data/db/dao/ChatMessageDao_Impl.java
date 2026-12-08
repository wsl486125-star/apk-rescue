package com.privacyguard.data.db.dao;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.privacyguard.data.model.ChatMessageEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;

/* compiled from: ChatMessageDao_Impl.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000eH\u0016J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/privacyguard/data/db/dao/ChatMessageDao_Impl;", "Lcom/privacyguard/data/db/dao/ChatMessageDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfChatMessageEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/privacyguard/data/model/ChatMessageEntity;", "insertMessage", "", "message", "(Lcom/privacyguard/data/model/ChatMessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMessages", "Lkotlinx/coroutines/flow/Flow;", "", "getRecentMessages", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllMessages", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class ChatMessageDao_Impl implements ChatMessageDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<ChatMessageEntity> __insertAdapterOfChatMessageEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ChatMessageDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfChatMessageEntity = new EntityInsertAdapter<ChatMessageEntity>() { // from class: com.privacyguard.data.db.dao.ChatMessageDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `chat_message` (`id`,`role`,`content`,`timestamp`,`isError`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, ChatMessageEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo8212bindLong(1, entity.getId());
                statement.mo8214bindText(2, entity.getRole());
                statement.mo8214bindText(3, entity.getContent());
                statement.mo8212bindLong(4, entity.getTimestamp());
                statement.mo8212bindLong(5, entity.isError() ? 1L : 0L);
            }
        };
    }

    @Override // com.privacyguard.data.db.dao.ChatMessageDao
    public Object insertMessage(final ChatMessageEntity message, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.privacyguard.data.db.dao.ChatMessageDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMessageDao_Impl.insertMessage$lambda$0(ChatMessageDao_Impl.this, message, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    static final Unit insertMessage$lambda$0(ChatMessageDao_Impl this$0, ChatMessageEntity $message, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        this$0.__insertAdapterOfChatMessageEntity.insert(_connection, (SQLiteConnection) $message);
        return Unit.INSTANCE;
    }

    @Override // com.privacyguard.data.db.dao.ChatMessageDao
    public Flow<List<ChatMessageEntity>> getAllMessages() {
        final String _sql = "SELECT * FROM chat_message ORDER BY timestamp ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"chat_message"}, new Function1() { // from class: com.privacyguard.data.db.dao.ChatMessageDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMessageDao_Impl.getAllMessages$lambda$1(_sql, (SQLiteConnection) obj);
            }
        });
    }

    static final List getAllMessages$lambda$1(String $_sql, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
            int _columnIndexOfContent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "content");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
            int _columnIndexOfIsError = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isError");
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpRole = _stmt.getText(_columnIndexOfRole);
                String _tmpContent = _stmt.getText(_columnIndexOfContent);
                long _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsError);
                boolean _tmpIsError = _tmp != 0;
                ChatMessageEntity _item = new ChatMessageEntity(_tmpId, _tmpRole, _tmpContent, _tmpTimestamp, _tmpIsError);
                _result.add(_item);
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.privacyguard.data.db.dao.ChatMessageDao
    public Object getRecentMessages(final int limit, Continuation<? super List<ChatMessageEntity>> continuation) {
        final String _sql = "SELECT * FROM chat_message ORDER BY timestamp DESC LIMIT ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.privacyguard.data.db.dao.ChatMessageDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMessageDao_Impl.getRecentMessages$lambda$2(_sql, limit, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    static final List getRecentMessages$lambda$2(String $_sql, int $limit, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8212bindLong(1, $limit);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
            int _columnIndexOfContent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "content");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
            int _columnIndexOfIsError = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isError");
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpRole = _stmt.getText(_columnIndexOfRole);
                String _tmpContent = _stmt.getText(_columnIndexOfContent);
                long _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsError);
                boolean _tmpIsError = _tmp != 0;
                ChatMessageEntity _item = new ChatMessageEntity(_tmpId, _tmpRole, _tmpContent, _tmpTimestamp, _tmpIsError);
                _result.add(_item);
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.privacyguard.data.db.dao.ChatMessageDao
    public Object clearAllMessages(Continuation<? super Unit> continuation) {
        final String _sql = "DELETE FROM chat_message";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.privacyguard.data.db.dao.ChatMessageDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMessageDao_Impl.clearAllMessages$lambda$3(_sql, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    static final Unit clearAllMessages$lambda$3(String $_sql, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.step();
            _stmt.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            _stmt.close();
            throw th;
        }
    }

    /* compiled from: ChatMessageDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/privacyguard/data/db/dao/ChatMessageDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}

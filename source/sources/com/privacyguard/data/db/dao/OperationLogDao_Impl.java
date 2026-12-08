package com.privacyguard.data.db.dao;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.privacyguard.data.model.OperationLog;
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

/* compiled from: OperationLogDao_Impl.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000eH\u0016J$\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/privacyguard/data/db/dao/OperationLogDao_Impl;", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfOperationLog", "Landroidx/room/EntityInsertAdapter;", "Lcom/privacyguard/data/model/OperationLog;", "insert", "", "log", "(Lcom/privacyguard/data/model/OperationLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lkotlinx/coroutines/flow/Flow;", "", "getByTimeRange", "startTime", "", "endTime", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class OperationLogDao_Impl implements OperationLogDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<OperationLog> __insertAdapterOfOperationLog;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public OperationLogDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfOperationLog = new EntityInsertAdapter<OperationLog>() { // from class: com.privacyguard.data.db.dao.OperationLogDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `operation_log` (`id`,`appPackage`,`appName`,`operationType`,`detail`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, OperationLog entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo8212bindLong(1, entity.getId());
                statement.mo8214bindText(2, entity.getAppPackage());
                statement.mo8214bindText(3, entity.getAppName());
                statement.mo8214bindText(4, entity.getOperationType());
                statement.mo8214bindText(5, entity.getDetail());
                statement.mo8212bindLong(6, entity.getTimestamp());
            }
        };
    }

    @Override // com.privacyguard.data.db.dao.OperationLogDao
    public Object insert(final OperationLog log, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.privacyguard.data.db.dao.OperationLogDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationLogDao_Impl.insert$lambda$0(OperationLogDao_Impl.this, log, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    static final Unit insert$lambda$0(OperationLogDao_Impl this$0, OperationLog $log, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        this$0.__insertAdapterOfOperationLog.insert(_connection, (SQLiteConnection) $log);
        return Unit.INSTANCE;
    }

    @Override // com.privacyguard.data.db.dao.OperationLogDao
    public Flow<List<OperationLog>> getAll() {
        final String _sql = "SELECT * FROM operation_log ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"operation_log"}, new Function1() { // from class: com.privacyguard.data.db.dao.OperationLogDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationLogDao_Impl.getAll$lambda$1(_sql, (SQLiteConnection) obj);
            }
        });
    }

    static final List getAll$lambda$1(String $_sql, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfAppPackage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "appPackage");
            int _columnIndexOfAppName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "appName");
            int _columnIndexOfOperationType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "operationType");
            int _columnIndexOfDetail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "detail");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpAppPackage = _stmt.getText(_columnIndexOfAppPackage);
                String _tmpAppName = _stmt.getText(_columnIndexOfAppName);
                String _tmpOperationType = _stmt.getText(_columnIndexOfOperationType);
                String _tmpDetail = _stmt.getText(_columnIndexOfDetail);
                long _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                OperationLog _item = new OperationLog(_tmpId, _tmpAppPackage, _tmpAppName, _tmpOperationType, _tmpDetail, _tmpTimestamp);
                _result.add(_item);
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.privacyguard.data.db.dao.OperationLogDao
    public Flow<List<OperationLog>> getByTimeRange(final long startTime, final long endTime) {
        final String _sql = "SELECT * FROM operation_log WHERE timestamp BETWEEN ? AND ? ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"operation_log"}, new Function1() { // from class: com.privacyguard.data.db.dao.OperationLogDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationLogDao_Impl.getByTimeRange$lambda$2(_sql, startTime, endTime, (SQLiteConnection) obj);
            }
        });
    }

    static final List getByTimeRange$lambda$2(String $_sql, long $startTime, long $endTime, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo8212bindLong(1, $startTime);
            try {
                _stmt.mo8212bindLong(2, $endTime);
                int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                int _columnIndexOfAppPackage = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "appPackage");
                int _columnIndexOfAppName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "appName");
                int _columnIndexOfOperationType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "operationType");
                int _columnIndexOfDetail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "detail");
                int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
                List _result = new ArrayList();
                while (_stmt.step()) {
                    long _tmpId = _stmt.getLong(_columnIndexOfId);
                    String _tmpAppPackage = _stmt.getText(_columnIndexOfAppPackage);
                    String _tmpAppName = _stmt.getText(_columnIndexOfAppName);
                    String _tmpOperationType = _stmt.getText(_columnIndexOfOperationType);
                    String _tmpDetail = _stmt.getText(_columnIndexOfDetail);
                    long _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                    OperationLog _item = new OperationLog(_tmpId, _tmpAppPackage, _tmpAppName, _tmpOperationType, _tmpDetail, _tmpTimestamp);
                    _result.add(_item);
                }
                _stmt.close();
                return _result;
            } catch (Throwable th) {
                th = th;
                _stmt.close();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.privacyguard.data.db.dao.OperationLogDao
    public Object deleteAll(Continuation<? super Unit> continuation) {
        final String _sql = "DELETE FROM operation_log";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.privacyguard.data.db.dao.OperationLogDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationLogDao_Impl.deleteAll$lambda$3(_sql, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    static final Unit deleteAll$lambda$3(String $_sql, SQLiteConnection _connection) {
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

    /* compiled from: OperationLogDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/privacyguard/data/db/dao/OperationLogDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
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

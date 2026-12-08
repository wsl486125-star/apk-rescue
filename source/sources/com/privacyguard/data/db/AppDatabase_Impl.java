package com.privacyguard.data.db;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.db.dao.AdSkipLogDao_Impl;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.ChatMessageDao_Impl;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.OperationLogDao_Impl;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: AppDatabase_Impl.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0013\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u00160\u0014H\u0014J\u0016\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u00150\u0018H\u0016J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u001a\u0010\u001c\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0015\u0012\u0004\u0012\u00020\u00190\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\b\u0010 \u001a\u00020\fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/privacyguard/data/db/AppDatabase_Impl;", "Lcom/privacyguard/data/db/AppDatabase;", "<init>", "()V", "_operationLogDao", "Lkotlin/Lazy;", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "_adSkipLogDao", "Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "_sensitiveCallLogDao", "Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "_chatMessageDao", "Lcom/privacyguard/data/db/dao/ChatMessageDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "operationLogDao", "adSkipLogDao", "sensitiveCallLogDao", "chatMessageDao", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public static final int $stable = 8;
    private final Lazy<OperationLogDao> _operationLogDao = LazyKt.lazy(new Function0() { // from class: com.privacyguard.data.db.AppDatabase_Impl$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppDatabase_Impl._operationLogDao$lambda$0(AppDatabase_Impl.this);
        }
    });
    private final Lazy<AdSkipLogDao> _adSkipLogDao = LazyKt.lazy(new Function0() { // from class: com.privacyguard.data.db.AppDatabase_Impl$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppDatabase_Impl._adSkipLogDao$lambda$1(AppDatabase_Impl.this);
        }
    });
    private final Lazy<SensitiveCallLogDao> _sensitiveCallLogDao = LazyKt.lazy(new Function0() { // from class: com.privacyguard.data.db.AppDatabase_Impl$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppDatabase_Impl._sensitiveCallLogDao$lambda$2(AppDatabase_Impl.this);
        }
    });
    private final Lazy<ChatMessageDao> _chatMessageDao = LazyKt.lazy(new Function0() { // from class: com.privacyguard.data.db.AppDatabase_Impl$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppDatabase_Impl._chatMessageDao$lambda$3(AppDatabase_Impl.this);
        }
    });

    static final OperationLogDao_Impl _operationLogDao$lambda$0(AppDatabase_Impl this$0) {
        return new OperationLogDao_Impl(this$0);
    }

    static final AdSkipLogDao_Impl _adSkipLogDao$lambda$1(AppDatabase_Impl this$0) {
        return new AdSkipLogDao_Impl(this$0);
    }

    static final SensitiveCallLogDao_Impl _sensitiveCallLogDao$lambda$2(AppDatabase_Impl this$0) {
        return new SensitiveCallLogDao_Impl(this$0);
    }

    static final ChatMessageDao_Impl _chatMessageDao$lambda$3(AppDatabase_Impl this$0) {
        return new ChatMessageDao_Impl(this$0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        RoomOpenDelegate _openDelegate = new RoomOpenDelegate() { // from class: com.privacyguard.data.db.AppDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(2, "a782f28c5a64394a123e968a808a6b57", "fcbb9fffd9059a3745295f839b54e61b");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `operation_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `appPackage` TEXT NOT NULL, `appName` TEXT NOT NULL, `operationType` TEXT NOT NULL, `detail` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `ad_skip_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `appPackage` TEXT NOT NULL, `appName` TEXT NOT NULL, `skipTime` INTEGER NOT NULL, `timeSavedSeconds` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `sensitive_call_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `packageName` TEXT NOT NULL, `appName` TEXT NOT NULL, `permissionLabel` TEXT NOT NULL, `callTime` INTEGER NOT NULL, `insertTime` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `chat_message` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `role` TEXT NOT NULL, `content` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `isError` INTEGER NOT NULL)");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a782f28c5a64394a123e968a808a6b57')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `operation_log`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `ad_skip_log`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `sensitive_call_log`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `chat_message`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                AppDatabase_Impl.this.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                Map _columnsOperationLog = new LinkedHashMap();
                _columnsOperationLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsOperationLog.put("appPackage", new TableInfo.Column("appPackage", "TEXT", true, 0, null, 1));
                _columnsOperationLog.put("appName", new TableInfo.Column("appName", "TEXT", true, 0, null, 1));
                _columnsOperationLog.put("operationType", new TableInfo.Column("operationType", "TEXT", true, 0, null, 1));
                _columnsOperationLog.put("detail", new TableInfo.Column("detail", "TEXT", true, 0, null, 1));
                _columnsOperationLog.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                Set _foreignKeysOperationLog = new LinkedHashSet();
                Set _indicesOperationLog = new LinkedHashSet();
                TableInfo _infoOperationLog = new TableInfo("operation_log", _columnsOperationLog, _foreignKeysOperationLog, _indicesOperationLog);
                TableInfo _existingOperationLog = TableInfo.INSTANCE.read(connection, "operation_log");
                if (!_infoOperationLog.equals(_existingOperationLog)) {
                    return new RoomOpenDelegate.ValidationResult(false, "operation_log(com.privacyguard.data.model.OperationLog).\n Expected:\n" + _infoOperationLog + "\n Found:\n" + _existingOperationLog);
                }
                Map _columnsAdSkipLog = new LinkedHashMap();
                _columnsAdSkipLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsAdSkipLog.put("appPackage", new TableInfo.Column("appPackage", "TEXT", true, 0, null, 1));
                _columnsAdSkipLog.put("appName", new TableInfo.Column("appName", "TEXT", true, 0, null, 1));
                _columnsAdSkipLog.put("skipTime", new TableInfo.Column("skipTime", "INTEGER", true, 0, null, 1));
                _columnsAdSkipLog.put("timeSavedSeconds", new TableInfo.Column("timeSavedSeconds", "INTEGER", true, 0, null, 1));
                Set _foreignKeysAdSkipLog = new LinkedHashSet();
                Set _indicesAdSkipLog = new LinkedHashSet();
                TableInfo _infoAdSkipLog = new TableInfo("ad_skip_log", _columnsAdSkipLog, _foreignKeysAdSkipLog, _indicesAdSkipLog);
                TableInfo _existingAdSkipLog = TableInfo.INSTANCE.read(connection, "ad_skip_log");
                if (!_infoAdSkipLog.equals(_existingAdSkipLog)) {
                    return new RoomOpenDelegate.ValidationResult(false, "ad_skip_log(com.privacyguard.data.model.AdSkipLog).\n Expected:\n" + _infoAdSkipLog + "\n Found:\n" + _existingAdSkipLog);
                }
                Map _columnsSensitiveCallLog = new LinkedHashMap();
                _columnsSensitiveCallLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsSensitiveCallLog.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 0, null, 1));
                _columnsSensitiveCallLog.put("appName", new TableInfo.Column("appName", "TEXT", true, 0, null, 1));
                _columnsSensitiveCallLog.put("permissionLabel", new TableInfo.Column("permissionLabel", "TEXT", true, 0, null, 1));
                _columnsSensitiveCallLog.put("callTime", new TableInfo.Column("callTime", "INTEGER", true, 0, null, 1));
                _columnsSensitiveCallLog.put("insertTime", new TableInfo.Column("insertTime", "INTEGER", true, 0, null, 1));
                Set _foreignKeysSensitiveCallLog = new LinkedHashSet();
                Set _indicesSensitiveCallLog = new LinkedHashSet();
                TableInfo _infoSensitiveCallLog = new TableInfo("sensitive_call_log", _columnsSensitiveCallLog, _foreignKeysSensitiveCallLog, _indicesSensitiveCallLog);
                TableInfo _existingSensitiveCallLog = TableInfo.INSTANCE.read(connection, "sensitive_call_log");
                if (!_infoSensitiveCallLog.equals(_existingSensitiveCallLog)) {
                    return new RoomOpenDelegate.ValidationResult(false, "sensitive_call_log(com.privacyguard.data.model.SensitiveCallLog).\n Expected:\n" + _infoSensitiveCallLog + "\n Found:\n" + _existingSensitiveCallLog);
                }
                Map _columnsChatMessage = new LinkedHashMap();
                _columnsChatMessage.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsChatMessage.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, 1));
                _columnsChatMessage.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                _columnsChatMessage.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                _columnsChatMessage.put("isError", new TableInfo.Column("isError", "INTEGER", true, 0, null, 1));
                Set _foreignKeysChatMessage = new LinkedHashSet();
                Set _indicesChatMessage = new LinkedHashSet();
                TableInfo _infoChatMessage = new TableInfo("chat_message", _columnsChatMessage, _foreignKeysChatMessage, _indicesChatMessage);
                TableInfo _existingChatMessage = TableInfo.INSTANCE.read(connection, "chat_message");
                return !_infoChatMessage.equals(_existingChatMessage) ? new RoomOpenDelegate.ValidationResult(false, "chat_message(com.privacyguard.data.model.ChatMessageEntity).\n Expected:\n" + _infoChatMessage + "\n Found:\n" + _existingChatMessage) : new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
        return _openDelegate;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        Map _shadowTablesMap = new LinkedHashMap();
        Map _viewTables = new LinkedHashMap();
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "operation_log", "ad_skip_log", "sensitive_call_log", "chat_message");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "operation_log", "ad_skip_log", "sensitive_call_log", "chat_message");
    }

    @Override // androidx.room.RoomDatabase
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Map _typeConvertersMap = new LinkedHashMap();
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(OperationLogDao.class), OperationLogDao_Impl.INSTANCE.getRequiredConverters());
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(AdSkipLogDao.class), AdSkipLogDao_Impl.INSTANCE.getRequiredConverters());
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(SensitiveCallLogDao.class), SensitiveCallLogDao_Impl.INSTANCE.getRequiredConverters());
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(ChatMessageDao.class), ChatMessageDao_Impl.INSTANCE.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        Set _autoMigrationSpecsSet = new LinkedHashSet();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        List _autoMigrations = new ArrayList();
        return _autoMigrations;
    }

    @Override // com.privacyguard.data.db.AppDatabase
    public OperationLogDao operationLogDao() {
        return this._operationLogDao.getValue();
    }

    @Override // com.privacyguard.data.db.AppDatabase
    public AdSkipLogDao adSkipLogDao() {
        return this._adSkipLogDao.getValue();
    }

    @Override // com.privacyguard.data.db.AppDatabase
    public SensitiveCallLogDao sensitiveCallLogDao() {
        return this._sensitiveCallLogDao.getValue();
    }

    @Override // com.privacyguard.data.db.AppDatabase
    public ChatMessageDao chatMessageDao() {
        return this._chatMessageDao.getValue();
    }
}

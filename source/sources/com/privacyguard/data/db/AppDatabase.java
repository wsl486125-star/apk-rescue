package com.privacyguard.data.db;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.RoomDatabase;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import kotlin.Metadata;

/* compiled from: AppDatabase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/privacyguard/data/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "operationLogDao", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "adSkipLogDao", "Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "sensitiveCallLogDao", "Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "chatMessageDao", "Lcom/privacyguard/data/db/dao/ChatMessageDao;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes12.dex */
public abstract class AppDatabase extends RoomDatabase {
    public static final int $stable = 8;

    public abstract AdSkipLogDao adSkipLogDao();

    public abstract ChatMessageDao chatMessageDao();

    public abstract OperationLogDao operationLogDao();

    public abstract SensitiveCallLogDao sensitiveCallLogDao();
}

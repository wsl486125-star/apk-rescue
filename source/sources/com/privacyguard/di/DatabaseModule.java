package com.privacyguard.di;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.Room;
import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DatabaseModule.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u0011"}, d2 = {"Lcom/privacyguard/di/DatabaseModule;", "", "<init>", "()V", "provideDatabase", "Lcom/privacyguard/data/db/AppDatabase;", "context", "Landroid/content/Context;", "provideOperationLogDao", "Lcom/privacyguard/data/db/dao/OperationLogDao;", "db", "provideAdSkipLogDao", "Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "provideSensitiveCallLogDao", "Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "provideChatMessageDao", "Lcom/privacyguard/data/db/dao/ChatMessageDao;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Module
/* loaded from: classes10.dex */
public final class DatabaseModule {
    public static final int $stable = 0;
    public static final DatabaseModule INSTANCE = new DatabaseModule();

    private DatabaseModule() {
    }

    @Provides
    @Singleton
    public final AppDatabase provideDatabase(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (AppDatabase) Room.databaseBuilder(context, AppDatabase.class, "privacy_guard_db").fallbackToDestructiveMigration().build();
    }

    @Provides
    public final OperationLogDao provideOperationLogDao(AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.operationLogDao();
    }

    @Provides
    public final AdSkipLogDao provideAdSkipLogDao(AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.adSkipLogDao();
    }

    @Provides
    public final SensitiveCallLogDao provideSensitiveCallLogDao(AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.sensitiveCallLogDao();
    }

    @Provides
    public final ChatMessageDao provideChatMessageDao(AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.chatMessageDao();
    }
}

package com.privacyguard.di;

import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.ChatMessageDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* loaded from: classes10.dex */
public final class DatabaseModule_ProvideChatMessageDaoFactory implements Factory<ChatMessageDao> {
    private final Provider<AppDatabase> dbProvider;

    private DatabaseModule_ProvideChatMessageDaoFactory(Provider<AppDatabase> dbProvider) {
        this.dbProvider = dbProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ChatMessageDao get() {
        return provideChatMessageDao(this.dbProvider.get());
    }

    public static DatabaseModule_ProvideChatMessageDaoFactory create(Provider<AppDatabase> dbProvider) {
        return new DatabaseModule_ProvideChatMessageDaoFactory(dbProvider);
    }

    public static ChatMessageDao provideChatMessageDao(AppDatabase db) {
        return (ChatMessageDao) Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideChatMessageDao(db));
    }
}

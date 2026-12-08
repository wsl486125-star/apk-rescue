package com.privacyguard.di;

import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* loaded from: classes10.dex */
public final class DatabaseModule_ProvideSensitiveCallLogDaoFactory implements Factory<SensitiveCallLogDao> {
    private final Provider<AppDatabase> dbProvider;

    private DatabaseModule_ProvideSensitiveCallLogDaoFactory(Provider<AppDatabase> dbProvider) {
        this.dbProvider = dbProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SensitiveCallLogDao get() {
        return provideSensitiveCallLogDao(this.dbProvider.get());
    }

    public static DatabaseModule_ProvideSensitiveCallLogDaoFactory create(Provider<AppDatabase> dbProvider) {
        return new DatabaseModule_ProvideSensitiveCallLogDaoFactory(dbProvider);
    }

    public static SensitiveCallLogDao provideSensitiveCallLogDao(AppDatabase db) {
        return (SensitiveCallLogDao) Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSensitiveCallLogDao(db));
    }
}

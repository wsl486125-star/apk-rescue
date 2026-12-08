package com.privacyguard.di;

import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* loaded from: classes10.dex */
public final class DatabaseModule_ProvideAdSkipLogDaoFactory implements Factory<AdSkipLogDao> {
    private final Provider<AppDatabase> dbProvider;

    private DatabaseModule_ProvideAdSkipLogDaoFactory(Provider<AppDatabase> dbProvider) {
        this.dbProvider = dbProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AdSkipLogDao get() {
        return provideAdSkipLogDao(this.dbProvider.get());
    }

    public static DatabaseModule_ProvideAdSkipLogDaoFactory create(Provider<AppDatabase> dbProvider) {
        return new DatabaseModule_ProvideAdSkipLogDaoFactory(dbProvider);
    }

    public static AdSkipLogDao provideAdSkipLogDao(AppDatabase db) {
        return (AdSkipLogDao) Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAdSkipLogDao(db));
    }
}

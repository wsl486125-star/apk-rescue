package com.privacyguard.di;

import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.OperationLogDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* loaded from: classes10.dex */
public final class DatabaseModule_ProvideOperationLogDaoFactory implements Factory<OperationLogDao> {
    private final Provider<AppDatabase> dbProvider;

    private DatabaseModule_ProvideOperationLogDaoFactory(Provider<AppDatabase> dbProvider) {
        this.dbProvider = dbProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OperationLogDao get() {
        return provideOperationLogDao(this.dbProvider.get());
    }

    public static DatabaseModule_ProvideOperationLogDaoFactory create(Provider<AppDatabase> dbProvider) {
        return new DatabaseModule_ProvideOperationLogDaoFactory(dbProvider);
    }

    public static OperationLogDao provideOperationLogDao(AppDatabase db) {
        return (OperationLogDao) Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideOperationLogDao(db));
    }
}

package com.privacyguard.data.repository;

import com.privacyguard.data.db.dao.OperationLogDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes11.dex */
public final class LogRepository_Factory implements Factory<LogRepository> {
    private final Provider<OperationLogDao> operationLogDaoProvider;

    private LogRepository_Factory(Provider<OperationLogDao> operationLogDaoProvider) {
        this.operationLogDaoProvider = operationLogDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public LogRepository get() {
        return newInstance(this.operationLogDaoProvider.get());
    }

    public static LogRepository_Factory create(Provider<OperationLogDao> operationLogDaoProvider) {
        return new LogRepository_Factory(operationLogDaoProvider);
    }

    public static LogRepository newInstance(OperationLogDao operationLogDao) {
        return new LogRepository(operationLogDao);
    }
}

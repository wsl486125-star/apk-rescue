package com.privacyguard.data.repository;

import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes11.dex */
public final class MonitorRepository_Factory implements Factory<MonitorRepository> {
    private final Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider;

    private MonitorRepository_Factory(Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider) {
        this.sensitiveCallLogDaoProvider = sensitiveCallLogDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MonitorRepository get() {
        return newInstance(this.sensitiveCallLogDaoProvider.get());
    }

    public static MonitorRepository_Factory create(Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider) {
        return new MonitorRepository_Factory(sensitiveCallLogDaoProvider);
    }

    public static MonitorRepository newInstance(SensitiveCallLogDao sensitiveCallLogDao) {
        return new MonitorRepository(sensitiveCallLogDao);
    }
}

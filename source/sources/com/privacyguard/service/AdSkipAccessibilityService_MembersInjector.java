package com.privacyguard.service;

import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.repository.LogRepository;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* loaded from: classes5.dex */
public final class AdSkipAccessibilityService_MembersInjector implements MembersInjector<AdSkipAccessibilityService> {
    private final Provider<AdSkipLogDao> adSkipLogDaoProvider;
    private final Provider<LogRepository> logRepositoryProvider;

    private AdSkipAccessibilityService_MembersInjector(Provider<LogRepository> logRepositoryProvider, Provider<AdSkipLogDao> adSkipLogDaoProvider) {
        this.logRepositoryProvider = logRepositoryProvider;
        this.adSkipLogDaoProvider = adSkipLogDaoProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(AdSkipAccessibilityService instance) {
        injectLogRepository(instance, this.logRepositoryProvider.get());
        injectAdSkipLogDao(instance, this.adSkipLogDaoProvider.get());
    }

    public static MembersInjector<AdSkipAccessibilityService> create(Provider<LogRepository> logRepositoryProvider, Provider<AdSkipLogDao> adSkipLogDaoProvider) {
        return new AdSkipAccessibilityService_MembersInjector(logRepositoryProvider, adSkipLogDaoProvider);
    }

    public static void injectLogRepository(AdSkipAccessibilityService instance, LogRepository logRepository) {
        instance.logRepository = logRepository;
    }

    public static void injectAdSkipLogDao(AdSkipAccessibilityService instance, AdSkipLogDao adSkipLogDao) {
        instance.adSkipLogDao = adSkipLogDao;
    }
}

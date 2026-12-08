package com.privacyguard.data.repository;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes11.dex */
public final class CompareAnalysisRepository_Factory implements Factory<CompareAnalysisRepository> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;

    private CompareAnalysisRepository_Factory(Provider<AppScanRepository> appScanRepositoryProvider) {
        this.appScanRepositoryProvider = appScanRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CompareAnalysisRepository get() {
        return newInstance(this.appScanRepositoryProvider.get());
    }

    public static CompareAnalysisRepository_Factory create(Provider<AppScanRepository> appScanRepositoryProvider) {
        return new CompareAnalysisRepository_Factory(appScanRepositoryProvider);
    }

    public static CompareAnalysisRepository newInstance(AppScanRepository appScanRepository) {
        return new CompareAnalysisRepository(appScanRepository);
    }
}

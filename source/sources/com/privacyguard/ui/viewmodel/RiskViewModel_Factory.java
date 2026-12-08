package com.privacyguard.ui.viewmodel;

import com.privacyguard.data.repository.AppScanRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class RiskViewModel_Factory implements Factory<RiskViewModel> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;

    private RiskViewModel_Factory(Provider<AppScanRepository> appScanRepositoryProvider) {
        this.appScanRepositoryProvider = appScanRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RiskViewModel get() {
        return newInstance(this.appScanRepositoryProvider.get());
    }

    public static RiskViewModel_Factory create(Provider<AppScanRepository> appScanRepositoryProvider) {
        return new RiskViewModel_Factory(appScanRepositoryProvider);
    }

    public static RiskViewModel newInstance(AppScanRepository appScanRepository) {
        return new RiskViewModel(appScanRepository);
    }
}

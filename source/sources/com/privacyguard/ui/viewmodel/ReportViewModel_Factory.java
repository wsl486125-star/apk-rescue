package com.privacyguard.ui.viewmodel;

import android.app.Application;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.LogRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class ReportViewModel_Factory implements Factory<ReportViewModel> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<LogRepository> logRepositoryProvider;

    private ReportViewModel_Factory(Provider<AppScanRepository> appScanRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<Application> applicationProvider) {
        this.appScanRepositoryProvider = appScanRepositoryProvider;
        this.logRepositoryProvider = logRepositoryProvider;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ReportViewModel get() {
        return newInstance(this.appScanRepositoryProvider.get(), this.logRepositoryProvider.get(), this.applicationProvider.get());
    }

    public static ReportViewModel_Factory create(Provider<AppScanRepository> appScanRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<Application> applicationProvider) {
        return new ReportViewModel_Factory(appScanRepositoryProvider, logRepositoryProvider, applicationProvider);
    }

    public static ReportViewModel newInstance(AppScanRepository appScanRepository, LogRepository logRepository, Application application) {
        return new ReportViewModel(appScanRepository, logRepository, application);
    }
}

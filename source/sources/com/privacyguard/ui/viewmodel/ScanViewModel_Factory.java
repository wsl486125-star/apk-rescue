package com.privacyguard.ui.viewmodel;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.LogRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class ScanViewModel_Factory implements Factory<ScanViewModel> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;
    private final Provider<DataStore<Preferences>> dataStoreProvider;
    private final Provider<LogRepository> logRepositoryProvider;

    private ScanViewModel_Factory(Provider<AppScanRepository> appScanRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.appScanRepositoryProvider = appScanRepositoryProvider;
        this.logRepositoryProvider = logRepositoryProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ScanViewModel get() {
        return newInstance(this.appScanRepositoryProvider.get(), this.logRepositoryProvider.get(), this.dataStoreProvider.get());
    }

    public static ScanViewModel_Factory create(Provider<AppScanRepository> appScanRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new ScanViewModel_Factory(appScanRepositoryProvider, logRepositoryProvider, dataStoreProvider);
    }

    public static ScanViewModel newInstance(AppScanRepository appScanRepository, LogRepository logRepository, DataStore<Preferences> dataStore) {
        return new ScanViewModel(appScanRepository, logRepository, dataStore);
    }
}

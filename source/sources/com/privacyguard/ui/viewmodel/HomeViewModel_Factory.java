package com.privacyguard.ui.viewmodel;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.repository.AppScanRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;
    private final Provider<DataStore<Preferences>> dataStoreProvider;
    private final Provider<OperationLogDao> operationLogDaoProvider;
    private final Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider;

    private HomeViewModel_Factory(Provider<AppScanRepository> appScanRepositoryProvider, Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider, Provider<OperationLogDao> operationLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.appScanRepositoryProvider = appScanRepositoryProvider;
        this.sensitiveCallLogDaoProvider = sensitiveCallLogDaoProvider;
        this.operationLogDaoProvider = operationLogDaoProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HomeViewModel get() {
        return newInstance(this.appScanRepositoryProvider.get(), this.sensitiveCallLogDaoProvider.get(), this.operationLogDaoProvider.get(), this.dataStoreProvider.get());
    }

    public static HomeViewModel_Factory create(Provider<AppScanRepository> appScanRepositoryProvider, Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider, Provider<OperationLogDao> operationLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new HomeViewModel_Factory(appScanRepositoryProvider, sensitiveCallLogDaoProvider, operationLogDaoProvider, dataStoreProvider);
    }

    public static HomeViewModel newInstance(AppScanRepository appScanRepository, SensitiveCallLogDao sensitiveCallLogDao, OperationLogDao operationLogDao, DataStore<Preferences> dataStore) {
        return new HomeViewModel(appScanRepository, sensitiveCallLogDao, operationLogDao, dataStore);
    }
}

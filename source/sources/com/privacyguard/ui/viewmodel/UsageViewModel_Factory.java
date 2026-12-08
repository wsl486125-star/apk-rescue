package com.privacyguard.ui.viewmodel;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.repository.UsageStatsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class UsageViewModel_Factory implements Factory<UsageViewModel> {
    private final Provider<DataStore<Preferences>> dataStoreProvider;
    private final Provider<UsageStatsRepository> usageStatsRepositoryProvider;

    private UsageViewModel_Factory(Provider<UsageStatsRepository> usageStatsRepositoryProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.usageStatsRepositoryProvider = usageStatsRepositoryProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UsageViewModel get() {
        return newInstance(this.usageStatsRepositoryProvider.get(), this.dataStoreProvider.get());
    }

    public static UsageViewModel_Factory create(Provider<UsageStatsRepository> usageStatsRepositoryProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new UsageViewModel_Factory(usageStatsRepositoryProvider, dataStoreProvider);
    }

    public static UsageViewModel newInstance(UsageStatsRepository usageStatsRepository, DataStore<Preferences> dataStore) {
        return new UsageViewModel(usageStatsRepository, dataStore);
    }
}

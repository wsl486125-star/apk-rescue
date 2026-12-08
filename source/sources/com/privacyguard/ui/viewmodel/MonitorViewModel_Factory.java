package com.privacyguard.ui.viewmodel;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.data.repository.MonitorRepository;
import com.privacyguard.util.NotificationHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class MonitorViewModel_Factory implements Factory<MonitorViewModel> {
    private final Provider<Context> contextProvider;
    private final Provider<DataStore<Preferences>> dataStoreProvider;
    private final Provider<LogRepository> logRepositoryProvider;
    private final Provider<MonitorRepository> monitorRepositoryProvider;
    private final Provider<NotificationHelper> notificationHelperProvider;

    private MonitorViewModel_Factory(Provider<Context> contextProvider, Provider<MonitorRepository> monitorRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<NotificationHelper> notificationHelperProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.contextProvider = contextProvider;
        this.monitorRepositoryProvider = monitorRepositoryProvider;
        this.logRepositoryProvider = logRepositoryProvider;
        this.notificationHelperProvider = notificationHelperProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MonitorViewModel get() {
        return newInstance(this.contextProvider.get(), this.monitorRepositoryProvider.get(), this.logRepositoryProvider.get(), this.notificationHelperProvider.get(), this.dataStoreProvider.get());
    }

    public static MonitorViewModel_Factory create(Provider<Context> contextProvider, Provider<MonitorRepository> monitorRepositoryProvider, Provider<LogRepository> logRepositoryProvider, Provider<NotificationHelper> notificationHelperProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new MonitorViewModel_Factory(contextProvider, monitorRepositoryProvider, logRepositoryProvider, notificationHelperProvider, dataStoreProvider);
    }

    public static MonitorViewModel newInstance(Context context, MonitorRepository monitorRepository, LogRepository logRepository, NotificationHelper notificationHelper, DataStore<Preferences> dataStore) {
        return new MonitorViewModel(context, monitorRepository, logRepository, notificationHelper, dataStore);
    }
}

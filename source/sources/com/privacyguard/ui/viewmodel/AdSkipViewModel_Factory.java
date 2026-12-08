package com.privacyguard.ui.viewmodel;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class AdSkipViewModel_Factory implements Factory<AdSkipViewModel> {
    private final Provider<AdSkipLogDao> adSkipLogDaoProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DataStore<Preferences>> dataStoreProvider;

    private AdSkipViewModel_Factory(Provider<Context> contextProvider, Provider<AdSkipLogDao> adSkipLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.contextProvider = contextProvider;
        this.adSkipLogDaoProvider = adSkipLogDaoProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AdSkipViewModel get() {
        return newInstance(this.contextProvider.get(), this.adSkipLogDaoProvider.get(), this.dataStoreProvider.get());
    }

    public static AdSkipViewModel_Factory create(Provider<Context> contextProvider, Provider<AdSkipLogDao> adSkipLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new AdSkipViewModel_Factory(contextProvider, adSkipLogDaoProvider, dataStoreProvider);
    }

    public static AdSkipViewModel newInstance(Context context, AdSkipLogDao adSkipLogDao, DataStore<Preferences> dataStore) {
        return new AdSkipViewModel(context, adSkipLogDao, dataStore);
    }
}

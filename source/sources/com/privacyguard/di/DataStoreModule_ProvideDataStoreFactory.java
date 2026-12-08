package com.privacyguard.di;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* loaded from: classes10.dex */
public final class DataStoreModule_ProvideDataStoreFactory implements Factory<DataStore<Preferences>> {
    private final Provider<Context> contextProvider;

    private DataStoreModule_ProvideDataStoreFactory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DataStore<Preferences> get() {
        return provideDataStore(this.contextProvider.get());
    }

    public static DataStoreModule_ProvideDataStoreFactory create(Provider<Context> contextProvider) {
        return new DataStoreModule_ProvideDataStoreFactory(contextProvider);
    }

    public static DataStore<Preferences> provideDataStore(Context context) {
        return (DataStore) Preconditions.checkNotNullFromProvides(DataStoreModule.INSTANCE.provideDataStore(context));
    }
}

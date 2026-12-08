package com.privacyguard.data.repository;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes11.dex */
public final class AppScanRepository_Factory implements Factory<AppScanRepository> {
    private final Provider<Context> contextProvider;

    private AppScanRepository_Factory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AppScanRepository get() {
        return newInstance(this.contextProvider.get());
    }

    public static AppScanRepository_Factory create(Provider<Context> contextProvider) {
        return new AppScanRepository_Factory(contextProvider);
    }

    public static AppScanRepository newInstance(Context context) {
        return new AppScanRepository(context);
    }
}

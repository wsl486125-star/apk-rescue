package com.privacyguard.data.repository;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes11.dex */
public final class UsageStatsRepository_Factory implements Factory<UsageStatsRepository> {
    private final Provider<Context> contextProvider;

    private UsageStatsRepository_Factory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UsageStatsRepository get() {
        return newInstance(this.contextProvider.get());
    }

    public static UsageStatsRepository_Factory create(Provider<Context> contextProvider) {
        return new UsageStatsRepository_Factory(contextProvider);
    }

    public static UsageStatsRepository newInstance(Context context) {
        return new UsageStatsRepository(context);
    }
}

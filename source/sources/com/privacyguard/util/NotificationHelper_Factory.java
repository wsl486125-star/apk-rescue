package com.privacyguard.util;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes4.dex */
public final class NotificationHelper_Factory implements Factory<NotificationHelper> {
    private final Provider<Context> contextProvider;

    private NotificationHelper_Factory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NotificationHelper get() {
        return newInstance(this.contextProvider.get());
    }

    public static NotificationHelper_Factory create(Provider<Context> contextProvider) {
        return new NotificationHelper_Factory(contextProvider);
    }

    public static NotificationHelper newInstance(Context context) {
        return new NotificationHelper(context);
    }
}

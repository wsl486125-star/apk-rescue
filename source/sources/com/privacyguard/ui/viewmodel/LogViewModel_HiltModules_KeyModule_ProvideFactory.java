package com.privacyguard.ui.viewmodel;

import com.privacyguard.ui.viewmodel.LogViewModel_HiltModules;
import dagger.internal.Factory;

/* loaded from: classes12.dex */
public final class LogViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static LogViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return LogViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final LogViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new LogViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}

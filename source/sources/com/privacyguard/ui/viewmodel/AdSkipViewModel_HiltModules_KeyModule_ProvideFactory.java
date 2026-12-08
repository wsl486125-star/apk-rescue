package com.privacyguard.ui.viewmodel;

import com.privacyguard.ui.viewmodel.AdSkipViewModel_HiltModules;
import dagger.internal.Factory;

/* loaded from: classes12.dex */
public final class AdSkipViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static AdSkipViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AdSkipViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final AdSkipViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new AdSkipViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}

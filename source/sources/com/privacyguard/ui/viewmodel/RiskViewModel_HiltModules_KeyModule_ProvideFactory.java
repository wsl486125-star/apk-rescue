package com.privacyguard.ui.viewmodel;

import com.privacyguard.ui.viewmodel.RiskViewModel_HiltModules;
import dagger.internal.Factory;

/* loaded from: classes12.dex */
public final class RiskViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static RiskViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return RiskViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final RiskViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new RiskViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}

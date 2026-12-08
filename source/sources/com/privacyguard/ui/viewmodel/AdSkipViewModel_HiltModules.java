package com.privacyguard.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* loaded from: classes12.dex */
public final class AdSkipViewModel_HiltModules {
    private AdSkipViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(AdSkipViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(AdSkipViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        private KeyModule() {
        }

        @Provides
        @LazyClassKey(AdSkipViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }
    }
}

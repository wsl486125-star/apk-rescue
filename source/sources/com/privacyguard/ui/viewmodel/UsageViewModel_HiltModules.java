package com.privacyguard.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* loaded from: classes12.dex */
public final class UsageViewModel_HiltModules {
    private UsageViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(UsageViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(UsageViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        private KeyModule() {
        }

        @Provides
        @LazyClassKey(UsageViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }
    }
}

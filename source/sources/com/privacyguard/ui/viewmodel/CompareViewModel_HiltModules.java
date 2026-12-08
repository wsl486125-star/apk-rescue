package com.privacyguard.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* loaded from: classes12.dex */
public final class CompareViewModel_HiltModules {
    private CompareViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(CompareViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(CompareViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        private KeyModule() {
        }

        @Provides
        @LazyClassKey(CompareViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }
    }
}

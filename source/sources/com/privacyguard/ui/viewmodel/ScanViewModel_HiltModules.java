package com.privacyguard.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* loaded from: classes12.dex */
public final class ScanViewModel_HiltModules {
    private ScanViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(ScanViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(ScanViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        private KeyModule() {
        }

        @Provides
        @LazyClassKey(ScanViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }
    }
}

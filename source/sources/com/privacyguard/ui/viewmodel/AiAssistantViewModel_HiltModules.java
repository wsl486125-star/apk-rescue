package com.privacyguard.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* loaded from: classes12.dex */
public final class AiAssistantViewModel_HiltModules {
    private AiAssistantViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(AiAssistantViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(AiAssistantViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        private KeyModule() {
        }

        @Provides
        @LazyClassKey(AiAssistantViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }
    }
}

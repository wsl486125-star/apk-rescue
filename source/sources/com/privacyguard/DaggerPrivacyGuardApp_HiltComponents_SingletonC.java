package com.privacyguard;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.privacyguard.PrivacyGuardApp_HiltComponents;
import com.privacyguard.data.db.AppDatabase;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.repository.AppScanRepository;
import com.privacyguard.data.repository.CompareAnalysisRepository;
import com.privacyguard.data.repository.LogRepository;
import com.privacyguard.data.repository.MonitorRepository;
import com.privacyguard.data.repository.UsageStatsRepository;
import com.privacyguard.di.DataStoreModule_ProvideDataStoreFactory;
import com.privacyguard.di.DatabaseModule_ProvideAdSkipLogDaoFactory;
import com.privacyguard.di.DatabaseModule_ProvideChatMessageDaoFactory;
import com.privacyguard.di.DatabaseModule_ProvideDatabaseFactory;
import com.privacyguard.di.DatabaseModule_ProvideOperationLogDaoFactory;
import com.privacyguard.di.DatabaseModule_ProvideSensitiveCallLogDaoFactory;
import com.privacyguard.service.AdSkipAccessibilityService;
import com.privacyguard.service.AdSkipAccessibilityService_MembersInjector;
import com.privacyguard.ui.viewmodel.AdSkipViewModel;
import com.privacyguard.ui.viewmodel.AdSkipViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.AdSkipViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.AdSkipViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.AiAssistantViewModel;
import com.privacyguard.ui.viewmodel.AiAssistantViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.AiAssistantViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.AiAssistantViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.CompareViewModel;
import com.privacyguard.ui.viewmodel.CompareViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.CompareViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.CompareViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.HomeViewModel;
import com.privacyguard.ui.viewmodel.HomeViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.LogViewModel;
import com.privacyguard.ui.viewmodel.LogViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.LogViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.LogViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.MonitorViewModel;
import com.privacyguard.ui.viewmodel.MonitorViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.MonitorViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.MonitorViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.ReportViewModel;
import com.privacyguard.ui.viewmodel.ReportViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.ReportViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.ReportViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.RiskViewModel;
import com.privacyguard.ui.viewmodel.RiskViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.RiskViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.RiskViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.ScanViewModel;
import com.privacyguard.ui.viewmodel.ScanViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.ScanViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.ScanViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.ui.viewmodel.UsageViewModel;
import com.privacyguard.ui.viewmodel.UsageViewModel_HiltModules;
import com.privacyguard.ui.viewmodel.UsageViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.privacyguard.ui.viewmodel.UsageViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.privacyguard.util.NotificationHelper;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideApplicationFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class DaggerPrivacyGuardApp_HiltComponents_SingletonC {
    private DaggerPrivacyGuardApp_HiltComponents_SingletonC() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ApplicationContextModule applicationContextModule;

        private Builder() {
        }

        public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
            this.applicationContextModule = (ApplicationContextModule) Preconditions.checkNotNull(applicationContextModule);
            return this;
        }

        public PrivacyGuardApp_HiltComponents.SingletonC build() {
            Preconditions.checkBuilderRequirement(this.applicationContextModule, ApplicationContextModule.class);
            return new SingletonCImpl(this.applicationContextModule);
        }
    }

    private static final class ActivityRetainedCBuilder implements PrivacyGuardApp_HiltComponents.ActivityRetainedC.Builder {
        private SavedStateHandleHolder savedStateHandleHolder;
        private final SingletonCImpl singletonCImpl;

        private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public ActivityRetainedCBuilder savedStateHandleHolder(SavedStateHandleHolder savedStateHandleHolder) {
            this.savedStateHandleHolder = (SavedStateHandleHolder) Preconditions.checkNotNull(savedStateHandleHolder);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public PrivacyGuardApp_HiltComponents.ActivityRetainedC build() {
            Preconditions.checkBuilderRequirement(this.savedStateHandleHolder, SavedStateHandleHolder.class);
            return new ActivityRetainedCImpl(this.singletonCImpl, this.savedStateHandleHolder);
        }
    }

    private static final class ActivityCBuilder implements PrivacyGuardApp_HiltComponents.ActivityC.Builder {
        private Activity activity;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        private ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public ActivityCBuilder activity(Activity activity) {
            this.activity = (Activity) Preconditions.checkNotNull(activity);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public PrivacyGuardApp_HiltComponents.ActivityC build() {
            Preconditions.checkBuilderRequirement(this.activity, Activity.class);
            return new ActivityCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activity);
        }
    }

    private static final class FragmentCBuilder implements PrivacyGuardApp_HiltComponents.FragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Fragment fragment;
        private final SingletonCImpl singletonCImpl;

        private FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public FragmentCBuilder fragment(Fragment fragment) {
            this.fragment = (Fragment) Preconditions.checkNotNull(fragment);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public PrivacyGuardApp_HiltComponents.FragmentC build() {
            Preconditions.checkBuilderRequirement(this.fragment, Fragment.class);
            return new FragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragment);
        }
    }

    private static final class ViewWithFragmentCBuilder implements PrivacyGuardApp_HiltComponents.ViewWithFragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public ViewWithFragmentCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public PrivacyGuardApp_HiltComponents.ViewWithFragmentC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewWithFragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, this.view);
        }
    }

    private static final class ViewCBuilder implements PrivacyGuardApp_HiltComponents.ViewC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public ViewCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public PrivacyGuardApp_HiltComponents.ViewC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.view);
        }
    }

    private static final class ViewModelCBuilder implements PrivacyGuardApp_HiltComponents.ViewModelC.Builder {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private SavedStateHandle savedStateHandle;
        private final SingletonCImpl singletonCImpl;
        private ViewModelLifecycle viewModelLifecycle;

        private ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
            this.savedStateHandle = (SavedStateHandle) Preconditions.checkNotNull(handle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
            this.viewModelLifecycle = (ViewModelLifecycle) Preconditions.checkNotNull(viewModelLifecycle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public PrivacyGuardApp_HiltComponents.ViewModelC build() {
            Preconditions.checkBuilderRequirement(this.savedStateHandle, SavedStateHandle.class);
            Preconditions.checkBuilderRequirement(this.viewModelLifecycle, ViewModelLifecycle.class);
            return new ViewModelCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.savedStateHandle, this.viewModelLifecycle);
        }
    }

    private static final class ServiceCBuilder implements PrivacyGuardApp_HiltComponents.ServiceC.Builder {
        private Service service;
        private final SingletonCImpl singletonCImpl;

        private ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public ServiceCBuilder service(Service service) {
            this.service = (Service) Preconditions.checkNotNull(service);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public PrivacyGuardApp_HiltComponents.ServiceC build() {
            Preconditions.checkBuilderRequirement(this.service, Service.class);
            return new ServiceCImpl(this.singletonCImpl, this.service);
        }
    }

    private static final class ViewWithFragmentCImpl extends PrivacyGuardApp_HiltComponents.ViewWithFragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

        ViewWithFragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }
    }

    private static final class FragmentCImpl extends PrivacyGuardApp_HiltComponents.FragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl = this;
        private final SingletonCImpl singletonCImpl;

        FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragmentParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return this.activityCImpl.getHiltInternalFactoryFactory();
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint
        public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
            return new ViewWithFragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl);
        }
    }

    private static final class ViewCImpl extends PrivacyGuardApp_HiltComponents.ViewC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewCImpl viewCImpl = this;

        ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }
    }

    private static final class ActivityCImpl extends PrivacyGuardApp_HiltComponents.ActivityC {
        private final ActivityCImpl activityCImpl = this;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        Map keySetMapOfClassOfAndBooleanBuilder() {
            MapBuilder mapBuilder = MapBuilder.newMapBuilder(10);
            mapBuilder.put(AdSkipViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(AdSkipViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(AiAssistantViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(AiAssistantViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(CompareViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CompareViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(HomeViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(LogViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(LogViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(MonitorViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(MonitorViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(ReportViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(ReportViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(RiskViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(RiskViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(ScanViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(ScanViewModel_HiltModules.KeyModule.provide()));
            mapBuilder.put(UsageViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(UsageViewModel_HiltModules.KeyModule.provide()));
            return mapBuilder.build();
        }

        @Override // com.privacyguard.MainActivity_GeneratedInjector
        public void injectMainActivity(MainActivity mainActivity) {
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public Map<Class<?>, Boolean> getViewModelKeys() {
            return LazyClassKeyMap.of(keySetMapOfClassOfAndBooleanBuilder());
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public ViewModelComponentBuilder getViewModelComponentBuilder() {
            return new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        public FragmentComponentBuilder fragmentComponentBuilder() {
            return new FragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
        public ViewComponentBuilder viewComponentBuilder() {
            return new ViewCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }
    }

    private static final class ViewModelCImpl extends PrivacyGuardApp_HiltComponents.ViewModelC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        Provider<AdSkipViewModel> adSkipViewModelProvider;
        Provider<AiAssistantViewModel> aiAssistantViewModelProvider;
        Provider<CompareViewModel> compareViewModelProvider;
        Provider<HomeViewModel> homeViewModelProvider;
        Provider<LogViewModel> logViewModelProvider;
        Provider<MonitorViewModel> monitorViewModelProvider;
        Provider<ReportViewModel> reportViewModelProvider;
        Provider<RiskViewModel> riskViewModelProvider;
        Provider<ScanViewModel> scanViewModelProvider;
        private final SingletonCImpl singletonCImpl;
        Provider<UsageViewModel> usageViewModelProvider;
        private final ViewModelCImpl viewModelCImpl = this;

        ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            initialize(savedStateHandleParam, viewModelLifecycleParam);
        }

        Map hiltViewModelMapMapOfClassOfAndProviderOfViewModelBuilder() {
            MapBuilder mapBuilder = MapBuilder.newMapBuilder(10);
            mapBuilder.put(AdSkipViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.adSkipViewModelProvider);
            mapBuilder.put(AiAssistantViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.aiAssistantViewModelProvider);
            mapBuilder.put(CompareViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.compareViewModelProvider);
            mapBuilder.put(HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.homeViewModelProvider);
            mapBuilder.put(LogViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.logViewModelProvider);
            mapBuilder.put(MonitorViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.monitorViewModelProvider);
            mapBuilder.put(ReportViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.reportViewModelProvider);
            mapBuilder.put(RiskViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.riskViewModelProvider);
            mapBuilder.put(ScanViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.scanViewModelProvider);
            mapBuilder.put(UsageViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.usageViewModelProvider);
            return mapBuilder.build();
        }

        private void initialize(final SavedStateHandle savedStateHandleParam, final ViewModelLifecycle viewModelLifecycleParam) {
            this.adSkipViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 0);
            this.aiAssistantViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 1);
            this.compareViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 2);
            this.homeViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 3);
            this.logViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 4);
            this.monitorViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 5);
            this.reportViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 6);
            this.riskViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 7);
            this.scanViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 8);
            this.usageViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 9);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
            return LazyClassKeyMap.of(hiltViewModelMapMapOfClassOfAndProviderOfViewModelBuilder());
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
            return Collections.emptyMap();
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final SingletonCImpl singletonCImpl;
            private final ViewModelCImpl viewModelCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.viewModelCImpl = viewModelCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) new AdSkipViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.adSkipLogDao(), this.singletonCImpl.provideDataStoreProvider.get());
                    case 1:
                        return (T) new AiAssistantViewModel(this.singletonCImpl.chatMessageDao(), this.singletonCImpl.appScanRepositoryProvider.get(), this.singletonCImpl.sensitiveCallLogDao(), this.singletonCImpl.operationLogDao(), this.singletonCImpl.provideDataStoreProvider.get());
                    case 2:
                        return (T) new CompareViewModel(this.singletonCImpl.compareAnalysisRepositoryProvider.get());
                    case 3:
                        return (T) new HomeViewModel(this.singletonCImpl.appScanRepositoryProvider.get(), this.singletonCImpl.sensitiveCallLogDao(), this.singletonCImpl.operationLogDao(), this.singletonCImpl.provideDataStoreProvider.get());
                    case 4:
                        return (T) new LogViewModel(this.singletonCImpl.logRepositoryProvider.get());
                    case 5:
                        return (T) new MonitorViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.monitorRepositoryProvider.get(), this.singletonCImpl.logRepositoryProvider.get(), this.singletonCImpl.notificationHelperProvider.get(), this.singletonCImpl.provideDataStoreProvider.get());
                    case 6:
                        return (T) new ReportViewModel(this.singletonCImpl.appScanRepositoryProvider.get(), this.singletonCImpl.logRepositoryProvider.get(), ApplicationContextModule_ProvideApplicationFactory.provideApplication(this.singletonCImpl.applicationContextModule));
                    case 7:
                        return (T) new RiskViewModel(this.singletonCImpl.appScanRepositoryProvider.get());
                    case 8:
                        return (T) new ScanViewModel(this.singletonCImpl.appScanRepositoryProvider.get(), this.singletonCImpl.logRepositoryProvider.get(), this.singletonCImpl.provideDataStoreProvider.get());
                    case 9:
                        return (T) new UsageViewModel(this.singletonCImpl.usageStatsRepositoryProvider.get(), this.singletonCImpl.provideDataStoreProvider.get());
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }

    private static final class ActivityRetainedCImpl extends PrivacyGuardApp_HiltComponents.ActivityRetainedC {
        private final ActivityRetainedCImpl activityRetainedCImpl = this;
        Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;
        private final SingletonCImpl singletonCImpl;

        ActivityRetainedCImpl(SingletonCImpl singletonCImpl, SavedStateHandleHolder savedStateHandleHolderParam) {
            this.singletonCImpl = singletonCImpl;
            initialize(savedStateHandleHolderParam);
        }

        private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
            this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, 0));
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        public ActivityComponentBuilder activityComponentBuilder() {
            return new ActivityCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
            return this.provideActivityRetainedLifecycleProvider.get();
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final SingletonCImpl singletonCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }

    private static final class ServiceCImpl extends PrivacyGuardApp_HiltComponents.ServiceC {
        private final ServiceCImpl serviceCImpl = this;
        private final SingletonCImpl singletonCImpl;

        ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // com.privacyguard.service.AdSkipAccessibilityService_GeneratedInjector
        public void injectAdSkipAccessibilityService(AdSkipAccessibilityService adSkipAccessibilityService) {
            injectAdSkipAccessibilityService2(adSkipAccessibilityService);
        }

        private AdSkipAccessibilityService injectAdSkipAccessibilityService2(AdSkipAccessibilityService instance) {
            AdSkipAccessibilityService_MembersInjector.injectLogRepository(instance, this.singletonCImpl.logRepositoryProvider.get());
            AdSkipAccessibilityService_MembersInjector.injectAdSkipLogDao(instance, this.singletonCImpl.adSkipLogDao());
            return instance;
        }
    }

    private static final class SingletonCImpl extends PrivacyGuardApp_HiltComponents.SingletonC {
        Provider<AppScanRepository> appScanRepositoryProvider;
        private final ApplicationContextModule applicationContextModule;
        Provider<CompareAnalysisRepository> compareAnalysisRepositoryProvider;
        Provider<LogRepository> logRepositoryProvider;
        Provider<MonitorRepository> monitorRepositoryProvider;
        Provider<NotificationHelper> notificationHelperProvider;
        Provider<DataStore<Preferences>> provideDataStoreProvider;
        Provider<AppDatabase> provideDatabaseProvider;
        private final SingletonCImpl singletonCImpl = this;
        Provider<UsageStatsRepository> usageStatsRepositoryProvider;

        SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
            this.applicationContextModule = applicationContextModuleParam;
            initialize(applicationContextModuleParam);
        }

        AdSkipLogDao adSkipLogDao() {
            return DatabaseModule_ProvideAdSkipLogDaoFactory.provideAdSkipLogDao(this.provideDatabaseProvider.get());
        }

        ChatMessageDao chatMessageDao() {
            return DatabaseModule_ProvideChatMessageDaoFactory.provideChatMessageDao(this.provideDatabaseProvider.get());
        }

        SensitiveCallLogDao sensitiveCallLogDao() {
            return DatabaseModule_ProvideSensitiveCallLogDaoFactory.provideSensitiveCallLogDao(this.provideDatabaseProvider.get());
        }

        OperationLogDao operationLogDao() {
            return DatabaseModule_ProvideOperationLogDaoFactory.provideOperationLogDao(this.provideDatabaseProvider.get());
        }

        private void initialize(final ApplicationContextModule applicationContextModuleParam) {
            this.provideDatabaseProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 0));
            this.provideDataStoreProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 1));
            this.appScanRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 2));
            this.compareAnalysisRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 3));
            this.logRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 4));
            this.monitorRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 5));
            this.notificationHelperProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 6));
            this.usageStatsRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 7));
        }

        @Override // com.privacyguard.PrivacyGuardApp_GeneratedInjector
        public void injectPrivacyGuardApp(PrivacyGuardApp privacyGuardApp) {
        }

        @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
        public Set<Boolean> getDisableFragmentGetContextFix() {
            return Collections.emptySet();
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
        public ActivityRetainedComponentBuilder retainedComponentBuilder() {
            return new ActivityRetainedCBuilder(this.singletonCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
        public ServiceComponentBuilder serviceComponentBuilder() {
            return new ServiceCBuilder(this.singletonCImpl);
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final int id;
            private final SingletonCImpl singletonCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 1:
                        return (T) DataStoreModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 2:
                        return (T) new AppScanRepository(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 3:
                        return (T) new CompareAnalysisRepository(this.singletonCImpl.appScanRepositoryProvider.get());
                    case 4:
                        return (T) new LogRepository(this.singletonCImpl.operationLogDao());
                    case 5:
                        return (T) new MonitorRepository(this.singletonCImpl.sensitiveCallLogDao());
                    case 6:
                        return (T) new NotificationHelper(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 7:
                        return (T) new UsageStatsRepository(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }
}

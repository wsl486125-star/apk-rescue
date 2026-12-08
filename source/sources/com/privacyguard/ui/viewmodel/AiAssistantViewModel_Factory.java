package com.privacyguard.ui.viewmodel;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.privacyguard.data.db.dao.ChatMessageDao;
import com.privacyguard.data.db.dao.OperationLogDao;
import com.privacyguard.data.db.dao.SensitiveCallLogDao;
import com.privacyguard.data.repository.AppScanRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class AiAssistantViewModel_Factory implements Factory<AiAssistantViewModel> {
    private final Provider<AppScanRepository> appScanRepositoryProvider;
    private final Provider<ChatMessageDao> chatMessageDaoProvider;
    private final Provider<DataStore<Preferences>> dataStoreProvider;
    private final Provider<OperationLogDao> operationLogDaoProvider;
    private final Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider;

    private AiAssistantViewModel_Factory(Provider<ChatMessageDao> chatMessageDaoProvider, Provider<AppScanRepository> appScanRepositoryProvider, Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider, Provider<OperationLogDao> operationLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        this.chatMessageDaoProvider = chatMessageDaoProvider;
        this.appScanRepositoryProvider = appScanRepositoryProvider;
        this.sensitiveCallLogDaoProvider = sensitiveCallLogDaoProvider;
        this.operationLogDaoProvider = operationLogDaoProvider;
        this.dataStoreProvider = dataStoreProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AiAssistantViewModel get() {
        return newInstance(this.chatMessageDaoProvider.get(), this.appScanRepositoryProvider.get(), this.sensitiveCallLogDaoProvider.get(), this.operationLogDaoProvider.get(), this.dataStoreProvider.get());
    }

    public static AiAssistantViewModel_Factory create(Provider<ChatMessageDao> chatMessageDaoProvider, Provider<AppScanRepository> appScanRepositoryProvider, Provider<SensitiveCallLogDao> sensitiveCallLogDaoProvider, Provider<OperationLogDao> operationLogDaoProvider, Provider<DataStore<Preferences>> dataStoreProvider) {
        return new AiAssistantViewModel_Factory(chatMessageDaoProvider, appScanRepositoryProvider, sensitiveCallLogDaoProvider, operationLogDaoProvider, dataStoreProvider);
    }

    public static AiAssistantViewModel newInstance(ChatMessageDao chatMessageDao, AppScanRepository appScanRepository, SensitiveCallLogDao sensitiveCallLogDao, OperationLogDao operationLogDao, DataStore<Preferences> dataStore) {
        return new AiAssistantViewModel(chatMessageDao, appScanRepository, sensitiveCallLogDao, operationLogDao, dataStore);
    }
}

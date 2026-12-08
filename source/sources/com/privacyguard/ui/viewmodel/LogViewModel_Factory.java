package com.privacyguard.ui.viewmodel;

import com.privacyguard.data.repository.LogRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class LogViewModel_Factory implements Factory<LogViewModel> {
    private final Provider<LogRepository> logRepositoryProvider;

    private LogViewModel_Factory(Provider<LogRepository> logRepositoryProvider) {
        this.logRepositoryProvider = logRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public LogViewModel get() {
        return newInstance(this.logRepositoryProvider.get());
    }

    public static LogViewModel_Factory create(Provider<LogRepository> logRepositoryProvider) {
        return new LogViewModel_Factory(logRepositoryProvider);
    }

    public static LogViewModel newInstance(LogRepository logRepository) {
        return new LogViewModel(logRepository);
    }
}

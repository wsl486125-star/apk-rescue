package com.privacyguard.ui.viewmodel;

import com.privacyguard.data.repository.CompareAnalysisRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* loaded from: classes12.dex */
public final class CompareViewModel_Factory implements Factory<CompareViewModel> {
    private final Provider<CompareAnalysisRepository> compareAnalysisRepositoryProvider;

    private CompareViewModel_Factory(Provider<CompareAnalysisRepository> compareAnalysisRepositoryProvider) {
        this.compareAnalysisRepositoryProvider = compareAnalysisRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CompareViewModel get() {
        return newInstance(this.compareAnalysisRepositoryProvider.get());
    }

    public static CompareViewModel_Factory create(Provider<CompareAnalysisRepository> compareAnalysisRepositoryProvider) {
        return new CompareViewModel_Factory(compareAnalysisRepositoryProvider);
    }

    public static CompareViewModel newInstance(CompareAnalysisRepository compareAnalysisRepository) {
        return new CompareViewModel(compareAnalysisRepository);
    }
}

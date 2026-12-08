package com.privacyguard.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.CompareAnalysisResult;
import com.privacyguard.data.model.PermissionHotItem;
import com.privacyguard.util.RiskCalculator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CompareAnalysisRepository.kt */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/privacyguard/data/repository/CompareAnalysisRepository;", "", "appScanRepository", "Lcom/privacyguard/data/repository/AppScanRepository;", "<init>", "(Lcom/privacyguard/data/repository/AppScanRepository;)V", "getAnalysisResult", "Lcom/privacyguard/data/model/CompareAnalysisResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPermissionHotItems", "", "Lcom/privacyguard/data/model/PermissionHotItem;", "apps", "Lcom/privacyguard/data/model/AppInfo;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class CompareAnalysisRepository {
    public static final int $stable = AppScanRepository.$stable;
    private final AppScanRepository appScanRepository;

    @Inject
    public CompareAnalysisRepository(AppScanRepository appScanRepository) {
        Intrinsics.checkNotNullParameter(appScanRepository, "appScanRepository");
        this.appScanRepository = appScanRepository;
    }

    public final Object getAnalysisResult(Continuation<? super CompareAnalysisResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new CompareAnalysisRepository$getAnalysisResult$2(this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PermissionHotItem> buildPermissionHotItems(List<AppInfo> apps) {
        Map permToApps;
        Object obj;
        Map permToApps2 = new LinkedHashMap();
        for (AppInfo appInfo : apps) {
            for (String str : appInfo.getDangerousPermissions()) {
                Map map = permToApps2;
                Object obj2 = map.get(str);
                if (obj2 == null) {
                    obj = new ArrayList();
                    permToApps = permToApps2;
                    map.put(str, obj);
                } else {
                    permToApps = permToApps2;
                    obj = obj2;
                }
                ((List) obj).add(appInfo.getAppName());
                permToApps2 = permToApps;
            }
        }
        Iterable<Map.Entry> take = CollectionsKt.take(CollectionsKt.sortedWith(permToApps2.entrySet(), new Comparator() { // from class: com.privacyguard.data.repository.CompareAnalysisRepository$buildPermissionHotItems$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((List) ((Map.Entry) t2).getValue()).size()), Integer.valueOf(((List) ((Map.Entry) t).getValue()).size()));
            }
        }), 10);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
        for (Map.Entry entry : take) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            arrayList.add(new PermissionHotItem(RiskCalculator.INSTANCE.toChinese(str2), str2, list.size(), CollectionsKt.take(list, 5), 100.0f * (list.size() / apps.size())));
        }
        return (List) arrayList;
    }
}

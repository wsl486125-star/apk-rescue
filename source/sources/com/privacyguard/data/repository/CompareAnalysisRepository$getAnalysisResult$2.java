package com.privacyguard.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppCategoryGroup;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.CompareAnalysisResult;
import com.privacyguard.data.model.CompareStats;
import com.privacyguard.data.model.PermissionHotItem;
import com.privacyguard.util.AppCategoryClassifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CompareAnalysisRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/privacyguard/data/model/CompareAnalysisResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.repository.CompareAnalysisRepository$getAnalysisResult$2", f = "CompareAnalysisRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class CompareAnalysisRepository$getAnalysisResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CompareAnalysisResult>, Object> {
    int label;
    final /* synthetic */ CompareAnalysisRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CompareAnalysisRepository$getAnalysisResult$2(CompareAnalysisRepository compareAnalysisRepository, Continuation<? super CompareAnalysisRepository$getAnalysisResult$2> continuation) {
        super(2, continuation);
        this.this$0 = compareAnalysisRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompareAnalysisRepository$getAnalysisResult$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CompareAnalysisResult> continuation) {
        return ((CompareAnalysisRepository$getAnalysisResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        AppScanRepository appScanRepository;
        List permissionHotItems;
        CompareStats stats;
        PermissionHotItem permissionHotItem;
        ArrayList arrayList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                appScanRepository = this.this$0.appScanRepository;
                List scanResult = appScanRepository.getCachedScanResult();
                Map grouped = new LinkedHashMap();
                for (Object obj : scanResult) {
                    AppInfo appInfo = (AppInfo) obj;
                    AppCategoryClassifier.AppCategory classify = AppCategoryClassifier.INSTANCE.classify(appInfo.getPackageName(), appInfo.getAppName());
                    Object obj2 = grouped.get(classify);
                    if (obj2 == null) {
                        arrayList = new ArrayList();
                        grouped.put(classify, arrayList);
                    } else {
                        arrayList = obj2;
                    }
                    ((List) arrayList).add(obj);
                }
                Map linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : grouped.entrySet()) {
                    if (((List) entry.getValue()).size() >= 2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                int i = 0;
                Collection arrayList2 = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    AppCategoryClassifier.AppCategory appCategory = (AppCategoryClassifier.AppCategory) entry2.getKey();
                    Iterable iterable = (List) entry2.getValue();
                    List sortedWith = CollectionsKt.sortedWith(iterable, new Comparator() { // from class: com.privacyguard.data.repository.CompareAnalysisRepository$getAnalysisResult$2$invokeSuspend$lambda$5$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((AppInfo) t2).getDangerousPermissions().size()), Integer.valueOf(((AppInfo) t).getDangerousPermissions().size()));
                        }
                    });
                    List sortedWith2 = CollectionsKt.sortedWith(iterable, new Comparator() { // from class: com.privacyguard.data.repository.CompareAnalysisRepository$getAnalysisResult$2$invokeSuspend$lambda$5$$inlined$sortedByDescending$2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((AppInfo) t2).getRiskScore()), Integer.valueOf(((AppInfo) t).getRiskScore()));
                        }
                    });
                    Iterable iterable2 = iterable;
                    int i2 = i;
                    Map grouped2 = grouped;
                    Collection arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                    Iterable iterable3 = iterable2;
                    Iterator it = iterable3.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Boxing.boxInt(((AppInfo) it.next()).getDangerousPermissions().size()));
                        iterable3 = iterable3;
                    }
                    arrayList2.add(new AppCategoryGroup(appCategory, sortedWith2, (float) CollectionsKt.averageOfInt((List) arrayList3), (AppInfo) CollectionsKt.first(sortedWith), (AppInfo) CollectionsKt.last(sortedWith)));
                    linkedHashMap = linkedHashMap;
                    i = i2;
                    grouped = grouped2;
                }
                List categoryGroups = CollectionsKt.sortedWith((List) arrayList2, new Comparator() { // from class: com.privacyguard.data.repository.CompareAnalysisRepository$getAnalysisResult$2$invokeSuspend$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Float.valueOf(((AppCategoryGroup) t2).getAvgDangerousPermCount()), Float.valueOf(((AppCategoryGroup) t).getAvgDangerousPermCount()));
                    }
                });
                permissionHotItems = this.this$0.buildPermissionHotItems(scanResult);
                if (!categoryGroups.isEmpty()) {
                    int size = scanResult.size();
                    int size2 = categoryGroups.size();
                    AppCategoryGroup appCategoryGroup = (AppCategoryGroup) CollectionsKt.first(categoryGroups);
                    AppCategoryGroup appCategoryGroup2 = (AppCategoryGroup) CollectionsKt.last(categoryGroups);
                    PermissionHotItem permissionHotItem2 = (PermissionHotItem) CollectionsKt.firstOrNull(permissionHotItems);
                    if (permissionHotItem2 != null) {
                        permissionHotItem = permissionHotItem2;
                    } else {
                        permissionHotItem = new PermissionHotItem("", "", 0, CollectionsKt.emptyList(), 0.0f);
                    }
                    stats = new CompareStats(size, size2, appCategoryGroup, appCategoryGroup2, permissionHotItem);
                } else {
                    stats = null;
                }
                return new CompareAnalysisResult(categoryGroups, permissionHotItems, stats, scanResult.size() >= 5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.privacyguard.data.repository;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppUsageStat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UsageStatsRepository.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/privacyguard/data/model/AppUsageStat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.repository.UsageStatsRepository$getWeeklyUsageStats$2", f = "UsageStatsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class UsageStatsRepository$getWeeklyUsageStats$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppUsageStat>>, Object> {
    int label;
    final /* synthetic */ UsageStatsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageStatsRepository$getWeeklyUsageStats$2(UsageStatsRepository usageStatsRepository, Continuation<? super UsageStatsRepository$getWeeklyUsageStats$2> continuation) {
        super(2, continuation);
        this.this$0 = usageStatsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageStatsRepository$getWeeklyUsageStats$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppUsageStat>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AppUsageStat>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AppUsageStat>> continuation) {
        return ((UsageStatsRepository$getWeeklyUsageStats$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Map eventsStats;
        Map usageStatsData;
        Context context;
        int uid;
        Pair traffic;
        Pair installTimes;
        String appName;
        int uid2;
        Pair traffic2;
        Pair installTimes2;
        String appName2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long endTime = System.currentTimeMillis();
                long startTime = endTime - 604800000;
                eventsStats = this.this$0.queryUsageEvents(startTime, endTime);
                usageStatsData = this.this$0.queryUsageStatsFallback(startTime, endTime);
                context = this.this$0.context;
                context.getPackageManager();
                List result = new ArrayList();
                for (Map.Entry entry : eventsStats.entrySet()) {
                    String pkg = (String) entry.getKey();
                    EventAggregate eventData = (EventAggregate) entry.getValue();
                    Long fallback = (Long) usageStatsData.get(pkg);
                    uid2 = this.this$0.getPackageUid(pkg);
                    long startTime2 = 0;
                    traffic2 = this.this$0.getTrafficInfo(uid2);
                    installTimes2 = this.this$0.getInstallTimes(pkg);
                    long endTime2 = endTime;
                    appName2 = this.this$0.getAppName(pkg);
                    long foregroundTime = eventData.getForegroundTime();
                    if (fallback != null) {
                        startTime2 = fallback.longValue();
                    }
                    result.add(new AppUsageStat(pkg, appName2, RangesKt.coerceAtLeast(foregroundTime, startTime2), eventData.getLaunchCount(), eventData.getBackgroundTime(), eventData.getActiveDays().size(), eventData.getDailyUsage(), ArraysKt.toList(eventData.getHourlyDistribution()), ((Number) traffic2.getFirst()).longValue(), ((Number) traffic2.getSecond()).longValue(), ((Number) installTimes2.getFirst()).longValue(), ((Number) installTimes2.getSecond()).longValue()));
                    endTime = endTime2;
                    startTime = startTime;
                }
                for (Map.Entry entry2 : usageStatsData.entrySet()) {
                    String pkg2 = (String) entry2.getKey();
                    long fgTime = ((Number) entry2.getValue()).longValue();
                    if (!eventsStats.containsKey(pkg2)) {
                        uid = this.this$0.getPackageUid(pkg2);
                        traffic = this.this$0.getTrafficInfo(uid);
                        installTimes = this.this$0.getInstallTimes(pkg2);
                        appName = this.this$0.getAppName(pkg2);
                        int i = fgTime > 0 ? 1 : 0;
                        Map emptyMap = MapsKt.emptyMap();
                        ArrayList arrayList = new ArrayList(24);
                        for (int i2 = 0; i2 < 24; i2++) {
                            arrayList.add(Boxing.boxLong(0L));
                        }
                        result.add(new AppUsageStat(pkg2, appName, fgTime, 0, 0L, i, emptyMap, arrayList, ((Number) traffic.getFirst()).longValue(), ((Number) traffic.getSecond()).longValue(), ((Number) installTimes.getFirst()).longValue(), ((Number) installTimes.getSecond()).longValue()));
                    }
                }
                return CollectionsKt.sortedWith(result, new Comparator() { // from class: com.privacyguard.data.repository.UsageStatsRepository$getWeeklyUsageStats$2$invokeSuspend$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((AppUsageStat) t2).getTotalForegroundTime()), Long.valueOf(((AppUsageStat) t).getTotalForegroundTime()));
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

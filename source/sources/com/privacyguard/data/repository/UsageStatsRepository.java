package com.privacyguard.data.repository;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.os.Process;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppUsageStat;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: UsageStatsRepository.kt */
@Singleton
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086@¢\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/privacyguard/data/repository/UsageStatsRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "checkPermission", "", "getWeeklyUsageStats", "", "Lcom/privacyguard/data/model/AppUsageStat;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUsageEvents", "", "", "Lcom/privacyguard/data/repository/EventAggregate;", "startTime", "", "endTime", "queryUsageStatsFallback", "getTrafficInfo", "Lkotlin/Pair;", "uid", "", "getInstallTimes", "packageName", "getPackageUid", "getAppName", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class UsageStatsRepository {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public UsageStatsRepository(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean checkPermission() {
        Object systemService = this.context.getSystemService("appops");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
        AppOpsManager appOps = (AppOpsManager) systemService;
        int mode = appOps.checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.context.getPackageName());
        return mode == 0;
    }

    public final Object getWeeklyUsageStats(Continuation<? super List<AppUsageStat>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new UsageStatsRepository$getWeeklyUsageStats$2(this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, EventAggregate> queryUsageEvents(long startTime, long endTime) {
        Iterator it;
        Object obj;
        String dayKey;
        Object obj2;
        UsageStatsManager usageStatsManager;
        String dayKey2;
        Object systemService = this.context.getSystemService("usagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        UsageStatsManager usageStatsManager2 = (UsageStatsManager) systemService;
        UsageEvents events = usageStatsManager2.queryEvents(startTime, endTime);
        Map map = new LinkedHashMap();
        UsageEvents.Event event = new UsageEvents.Event();
        Map fgStart = new LinkedHashMap();
        Map bgStart = new LinkedHashMap();
        while (events.hasNextEvent()) {
            events.getNextEvent(event);
            String pkg = event.getPackageName();
            if (pkg != null) {
                long ts = event.getTimeStamp();
                Object obj3 = map.get(pkg);
                if (obj3 == null) {
                    obj2 = new EventAggregate();
                    map.put(pkg, obj2);
                } else {
                    obj2 = obj3;
                }
                EventAggregate agg = (EventAggregate) obj2;
                switch (event.getEventType()) {
                    case 1:
                        UsageStatsManager usageStatsManager3 = usageStatsManager2;
                        agg.setLaunchCount(agg.getLaunchCount() + 1);
                        fgStart.put(pkg, Long.valueOf(ts));
                        Long bg = (Long) bgStart.remove(pkg);
                        if (bg != null && bg.longValue() > 0) {
                            agg.setBackgroundTime(agg.getBackgroundTime() + (ts - bg.longValue()));
                            usageStatsManager2 = usageStatsManager3;
                            break;
                        } else {
                            usageStatsManager2 = usageStatsManager3;
                            continue;
                        }
                        break;
                    case 2:
                        Long fg = (Long) fgStart.remove(pkg);
                        if (fg == null || fg.longValue() <= 0) {
                            usageStatsManager = usageStatsManager2;
                        } else {
                            long duration = ts - fg.longValue();
                            if (duration > 0) {
                                agg.setForegroundTime(agg.getForegroundTime() + duration);
                                usageStatsManager = usageStatsManager2;
                                UsageStatsRepositoryKt.addToHourly(agg.getHourlyDistribution(), fg.longValue(), duration);
                                UsageStatsRepositoryKt.addToDaily(agg.getDailyUsage(), fg.longValue(), duration);
                                Set<String> activeDays = agg.getActiveDays();
                                dayKey2 = UsageStatsRepositoryKt.getDayKey(fg.longValue());
                                activeDays.add(dayKey2);
                            } else {
                                usageStatsManager = usageStatsManager2;
                            }
                        }
                        bgStart.put(pkg, Long.valueOf(ts));
                        break;
                    default:
                        usageStatsManager = usageStatsManager2;
                        break;
                }
                usageStatsManager2 = usageStatsManager;
            }
        }
        Iterator it2 = fgStart.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String pkg2 = (String) entry.getKey();
            long start = ((Number) entry.getValue()).longValue();
            long duration2 = endTime - start;
            if (duration2 > 0) {
                Object obj4 = map.get(pkg2);
                if (obj4 == null) {
                    obj = new EventAggregate();
                    it = it2;
                    map.put(pkg2, obj);
                } else {
                    it = it2;
                    obj = obj4;
                }
                EventAggregate agg2 = (EventAggregate) obj;
                agg2.setForegroundTime(agg2.getForegroundTime() + duration2);
                UsageStatsRepositoryKt.addToHourly(agg2.getHourlyDistribution(), start, duration2);
                UsageStatsRepositoryKt.addToDaily(agg2.getDailyUsage(), start, duration2);
                Set<String> activeDays2 = agg2.getActiveDays();
                dayKey = UsageStatsRepositoryKt.getDayKey(start);
                activeDays2.add(dayKey);
                it2 = it;
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Long> queryUsageStatsFallback(long startTime, long endTime) {
        Object systemService = this.context.getSystemService("usagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        UsageStatsManager usageStatsManager = (UsageStatsManager) systemService;
        List stats = usageStatsManager.queryUsageStats(0, startTime, endTime);
        Map result = new LinkedHashMap();
        for (UsageStats s : stats) {
            if (s.getTotalTimeInForeground() > 0) {
                String packageName = s.getPackageName();
                Object packageName2 = s.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                result.put(packageName, Long.valueOf(((Number) result.getOrDefault(packageName2, 0L)).longValue() + s.getTotalTimeInForeground()));
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Long, Long> getTrafficInfo(int uid) {
        if (uid < 0) {
            return TuplesKt.to(0L, 0L);
        }
        long rx = TrafficStats.getUidRxBytes(uid);
        long tx = TrafficStats.getUidTxBytes(uid);
        return TuplesKt.to(Long.valueOf(rx >= 0 ? rx : 0L), Long.valueOf(tx >= 0 ? tx : 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Long, Long> getInstallTimes(String packageName) {
        try {
            PackageInfo pi = this.context.getPackageManager().getPackageInfo(packageName, 0);
            return TuplesKt.to(Long.valueOf(pi.firstInstallTime), Long.valueOf(pi.lastUpdateTime));
        } catch (Exception e) {
            return TuplesKt.to(0L, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPackageUid(String packageName) {
        try {
            return this.context.getPackageManager().getApplicationInfo(packageName, 0).uid;
        } catch (Exception e) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppName(String packageName) {
        try {
            PackageManager pm = this.context.getPackageManager();
            return pm.getApplicationLabel(pm.getApplicationInfo(packageName, 0)).toString();
        } catch (Exception e) {
            return packageName;
        }
    }
}

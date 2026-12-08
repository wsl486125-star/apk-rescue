package com.privacyguard.data;

import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.work.PeriodicWorkRequest;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.AppUsageStat;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.model.PermCallEvent;
import com.privacyguard.data.model.RiskLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: DemoData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/privacyguard/data/DemoData;", "", "<init>", "()V", "demoApps", "", "Lcom/privacyguard/data/model/AppInfo;", "getDemoApps", "()Ljava/util/List;", "demoHighRiskApps", "Lcom/privacyguard/data/model/HighRiskApp;", "getDemoHighRiskApps", "demoMonitorEvents", "Lcom/privacyguard/data/model/PermCallEvent;", "getDemoMonitorEvents", "now", "", "dayMs", "demoUsageStats", "Lcom/privacyguard/data/model/AppUsageStat;", "getDemoUsageStats", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes9.dex */
public final class DemoData {
    public static final int $stable;
    private static final long dayMs;
    private static final List<PermCallEvent> demoMonitorEvents;
    private static final List<AppUsageStat> demoUsageStats;
    private static final long now;
    public static final DemoData INSTANCE = new DemoData();
    private static final List<AppInfo> demoApps = CollectionsKt.listOf((Object[]) new AppInfo[]{new AppInfo("com.demo.social", "某社交软件", null, false, CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CONTACTS", "android.permission.READ_SMS", "android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CONTACTS", "android.permission.READ_SMS"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CONTACTS"}), 95, RiskLevel.HIGH, 4, null), new AppInfo("com.demo.shortvideo", "某短视频平台", null, false, CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.INTERNET"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE"}), 82, RiskLevel.HIGH, 4, null), new AppInfo("com.demo.shopping", "某电商平台", null, false, CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CONTACTS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR", "android.permission.INTERNET"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CONTACTS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE"}), 58, RiskLevel.MEDIUM, 4, null), new AppInfo("com.demo.navigation", "某导航软件", null, false, CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.INTERNET"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE"}), CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}), 42, RiskLevel.MEDIUM, 4, null), new AppInfo("com.demo.weather", "某天气软件", null, false, CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.INTERNET"}), CollectionsKt.listOf("android.permission.ACCESS_COARSE_LOCATION"), CollectionsKt.emptyList(), 18, RiskLevel.LOW, 4, null), new AppInfo("com.demo.calculator", "某计算器", null, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), 0, RiskLevel.LOW, 4, null)});
    private static final List<HighRiskApp> demoHighRiskApps = CollectionsKt.listOf((Object[]) new HighRiskApp[]{new HighRiskApp(demoApps.get(0), CollectionsKt.listOf((Object[]) new String[]{"持有三大核心权限", "持有通讯类权限", "评分极高"})), new HighRiskApp(demoApps.get(1), CollectionsKt.listOf((Object[]) new String[]{"持有三大核心权限", "评分极高"}))});

    private DemoData() {
    }

    static {
        int i = 4;
        int i2 = 7;
        long now2 = System.currentTimeMillis();
        demoMonitorEvents = CollectionsKt.listOf((Object[]) new PermCallEvent[]{new PermCallEvent("com.demo.social", "某社交软件", "CAMERA", null, "摄像头", 0L, now2 - 180000, "前台使用", 40, null), new PermCallEvent("com.demo.shortvideo", "某短视频平台", "RECORD_AUDIO", null, "麦克风", 0L, now2 - 420000, "后台调用", 40, null), new PermCallEvent("com.demo.shopping", "某电商平台", "FINE_LOCATION", null, "精确定位", 0L, now2 - 720000, "后台调用", 40, null), new PermCallEvent("com.demo.social", "某社交软件", "FINE_LOCATION", null, "精确定位", 0L, now2 - 1080000, "后台调用", 40, null), new PermCallEvent("com.demo.shortvideo", "某短视频平台", "CAMERA", null, "摄像头", 0L, now2 - 1500000, "前台使用", 40, null), new PermCallEvent("com.demo.navigation", "某导航软件", "FINE_LOCATION", null, "精确定位", 0L, now2 - 1860000, "前台使用", 40, null), new PermCallEvent("com.demo.social", "某社交软件", "READ_CONTACTS", null, "读取联系人", 0L, now2 - 2700000, "后台调用", 40, null), new PermCallEvent("com.demo.shopping", "某电商平台", "READ_CONTACTS", null, "读取联系人", 0L, now2 - 3600000, "后台调用", 40, null), new PermCallEvent("com.demo.shortvideo", "某短视频平台", "FINE_LOCATION", null, "精确定位", 0L, now2 - 3600000, "后台调用", 40, null), new PermCallEvent("com.demo.social", "某社交软件", "RECORD_AUDIO", null, "麦克风", 0L, now2 - 7200000, "前台使用", 40, null)});
        now = System.currentTimeMillis();
        dayMs = CalendarModelKt.MillisecondsIn24Hours;
        AppUsageStat[] appUsageStatArr = new AppUsageStat[6];
        Iterable intRange = new IntRange(0, 6);
        int coerceAtLeast = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRange, 10)), 16);
        Map linkedHashMap = new LinkedHashMap(coerceAtLeast);
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Pair pair = TuplesKt.to(Integer.valueOf(((IntIterator) it).nextInt()), Long.valueOf(RangesKt.coerceAtLeast(7200000 - ((r12 * 15) * 60000), 1800000L)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
            i = i;
            coerceAtLeast = coerceAtLeast;
            appUsageStatArr = appUsageStatArr;
        }
        AppUsageStat[] appUsageStatArr2 = appUsageStatArr;
        int i3 = i;
        ArrayList arrayList = new ArrayList(24);
        int i4 = 0;
        while (i4 < 24) {
            int i5 = i4;
            arrayList.add(Long.valueOf(12 <= i5 && i5 < 15 ? 2700000L : 19 <= i5 && i5 < 24 ? 5400000L : i2 <= i5 && i5 < 10 ? 1200000L : 0L));
            i4++;
            i2 = 7;
        }
        appUsageStatArr2[0] = new AppUsageStat("com.demo.shortvideo", "某短视频平台", 45240000L, 89, 12000000L, 7, linkedHashMap, arrayList, 2147483648L, 134217728L, now - (180 * dayMs), now - (5 * dayMs));
        Iterable intRange2 = new IntRange(0, 6);
        int i6 = 0;
        Map linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRange2, 10)), 16));
        Iterator<Integer> it2 = intRange2.iterator();
        while (it2.hasNext()) {
            Pair pair2 = TuplesKt.to(Integer.valueOf(((IntIterator) it2).nextInt()), Long.valueOf(RangesKt.coerceAtMost((r12 * 10 * 60000) + 5400000, 10800000L)));
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            i6 = i6;
        }
        ArrayList arrayList2 = new ArrayList(24);
        int i7 = 0;
        for (int i8 = 24; i7 < i8; i8 = 24) {
            int i9 = i7;
            arrayList2.add(Long.valueOf(8 <= i9 && i9 < 11 ? 1800000L : 18 <= i9 && i9 < 23 ? 3600000L : 12 <= i9 && i9 < 14 ? 1200000L : 0L));
            i7++;
        }
        appUsageStatArr2[1] = new AppUsageStat("com.demo.social", "某社交软件", 29520000L, 76, 24300000L, 7, linkedHashMap2, arrayList2, 1073741824L, 268435456L, now - (365 * dayMs), now - (7 * dayMs));
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(0, 3000000L);
        pairArr[1] = TuplesKt.to(1, 4800000L);
        pairArr[2] = TuplesKt.to(2, 2100000L);
        pairArr[3] = TuplesKt.to(Integer.valueOf(i3), 4200000L);
        pairArr[i3] = TuplesKt.to(6, 5400000L);
        Map mapOf = MapsKt.mapOf(pairArr);
        ArrayList arrayList3 = new ArrayList(24);
        int i10 = 0;
        for (int i11 = 24; i10 < i11; i11 = 24) {
            int i12 = i10;
            arrayList3.add(Long.valueOf(10 <= i12 && i12 < 12 ? 1500000L : 20 <= i12 && i12 < 23 ? 3000000L : 0L));
            i10++;
        }
        appUsageStatArr2[2] = new AppUsageStat("com.demo.shopping", "某电商平台", 17100000L, 45, 7800000L, 5, mapOf, arrayList3, 536870912L, 67108864L, now - (240 * dayMs), now - (14 * dayMs));
        Iterable intRange3 = new IntRange(0, 5);
        Map linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRange3, 10)), 16));
        Iterable iterable = intRange3;
        Iterator<Integer> it3 = iterable.iterator();
        while (it3.hasNext()) {
            Pair pair3 = TuplesKt.to(Integer.valueOf(((IntIterator) it3).nextInt()), Long.valueOf(RangesKt.coerceAtLeast(2400000 - ((r11 * 5) * 60000), 600000L)));
            linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
            iterable = iterable;
        }
        ArrayList arrayList4 = new ArrayList(24);
        int i13 = 0;
        for (int i14 = 24; i13 < i14; i14 = 24) {
            int i15 = i13;
            arrayList4.add(Long.valueOf(7 <= i15 && i15 < 10 ? 1800000L : 17 <= i15 && i15 < 20 ? 2400000L : 0L));
            i13++;
        }
        appUsageStatArr2[3] = new AppUsageStat("com.demo.navigation", "某导航软件", 7800000L, 23, 5400000L, 6, linkedHashMap3, arrayList4, 268435456L, 33554432L, now - (300 * dayMs), now - (21 * dayMs));
        Iterable intRange4 = new IntRange(0, 6);
        Map linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRange4, 10)), 16));
        Iterable iterable2 = intRange4;
        Iterator<Integer> it4 = iterable2.iterator();
        while (it4.hasNext()) {
            Pair pair4 = TuplesKt.to(Integer.valueOf(((IntIterator) it4).nextInt()), Long.valueOf((r9 * 2 * 60000) + 600000));
            linkedHashMap4.put(pair4.getFirst(), pair4.getSecond());
            iterable2 = iterable2;
        }
        ArrayList arrayList5 = new ArrayList(24);
        int i16 = 0;
        for (int i17 = 24; i16 < i17; i17 = 24) {
            int i18 = i16;
            arrayList5.add(Long.valueOf(7 <= i18 && i18 < 9 ? PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS : 21 <= i18 && i18 < 23 ? 600000L : 0L));
            i16++;
        }
        appUsageStatArr2[i3] = new AppUsageStat("com.demo.weather", "某天气软件", 3900000L, 14, 1800000L, 7, linkedHashMap4, arrayList5, 67108864L, 8388608L, now - (90 * dayMs), now - (30 * dayMs));
        Map mapOf2 = MapsKt.mapOf(TuplesKt.to(1, 720000L), TuplesKt.to(3, 600000L), TuplesKt.to(5, 480000L));
        ArrayList arrayList6 = new ArrayList(24);
        for (int i19 = 0; i19 < 24; i19++) {
            int i20 = i19;
            arrayList6.add(Long.valueOf(14 <= i20 && i20 < 17 ? 360000L : 0L));
        }
        appUsageStatArr2[5] = new AppUsageStat("com.demo.calculator", "某计算器", 1800000L, 8, PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS, 3, mapOf2, arrayList6, 1048576L, 262144L, now - (dayMs * 60), now - (60 * dayMs));
        demoUsageStats = CollectionsKt.listOf((Object[]) appUsageStatArr2);
        $stable = 8;
    }

    public final List<AppInfo> getDemoApps() {
        return demoApps;
    }

    public final List<HighRiskApp> getDemoHighRiskApps() {
        return demoHighRiskApps;
    }

    public final List<PermCallEvent> getDemoMonitorEvents() {
        return demoMonitorEvents;
    }

    public final List<AppUsageStat> getDemoUsageStats() {
        return demoUsageStats;
    }
}

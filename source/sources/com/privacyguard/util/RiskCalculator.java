package com.privacyguard.util;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.RiskLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: RiskCalculator.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fJ\u0014\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/privacyguard/util/RiskCalculator;", "", "<init>", "()V", "dangerPermissionMap", "", "", "toChinese", "permission", "isDangerous", "", "protectionLevel", "", "calculateScore", "appInfo", "Lcom/privacyguard/data/model/AppInfo;", "getRiskLevel", "Lcom/privacyguard/data/model/RiskLevel;", "score", "calculateHealthScore", "apps", "", "getHealthLabel", "healthScore", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class RiskCalculator {
    public static final RiskCalculator INSTANCE = new RiskCalculator();
    private static final Map<String, String> dangerPermissionMap = MapsKt.mapOf(TuplesKt.to("android.permission.CAMERA", "摄像头"), TuplesKt.to("android.permission.RECORD_AUDIO", "麦克风"), TuplesKt.to("android.permission.ACCESS_FINE_LOCATION", "精确定位"), TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION", "模糊定位"), TuplesKt.to("android.permission.READ_CONTACTS", "读取联系人"), TuplesKt.to("android.permission.READ_SMS", "读取短信"), TuplesKt.to("android.permission.READ_CALL_LOG", "读取通话记录"), TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE", "读取存储"), TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE", "写入存储"), TuplesKt.to("android.permission.SEND_SMS", "发送短信"), TuplesKt.to("android.permission.CALL_PHONE", "拨打电话"), TuplesKt.to("android.permission.READ_CALENDAR", "读取日历"), TuplesKt.to("android.permission.BODY_SENSORS", "身体传感器"), TuplesKt.to("android.permission.GET_ACCOUNTS", "获取账户信息"), TuplesKt.to("android.permission.PROCESS_OUTGOING_CALLS", "处理拨出电话"));
    public static final int $stable = 8;

    private RiskCalculator() {
    }

    public final String toChinese(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        String str = dangerPermissionMap.get(permission);
        return str == null ? StringsKt.substringAfterLast$default(permission, ".", (String) null, 2, (Object) null) : str;
    }

    public final boolean isDangerous(int protectionLevel) {
        return (protectionLevel & 1) != 0;
    }

    public final int calculateScore(AppInfo appInfo) {
        Iterable iterable;
        Iterable iterable2;
        Iterable iterable3;
        Iterable iterable4;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        List dangerousPerms = appInfo.getDangerousPermissions();
        int score = 0 + RangesKt.coerceAtMost(dangerousPerms.size() * 8, 48);
        List list = dangerousPerms;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual((String) it.next(), "android.permission.CAMERA")) {
                        iterable = 1;
                        break;
                    }
                } else {
                    iterable = null;
                    break;
                }
            }
        } else {
            iterable = null;
        }
        if (iterable != null) {
            score += 10;
        }
        List list2 = dangerousPerms;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (Intrinsics.areEqual((String) it2.next(), "android.permission.RECORD_AUDIO")) {
                        iterable2 = 1;
                        break;
                    }
                } else {
                    iterable2 = null;
                    break;
                }
            }
        } else {
            iterable2 = null;
        }
        if (iterable2 != null) {
            score += 10;
        }
        List list3 = dangerousPerms;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (Intrinsics.areEqual((String) it3.next(), "android.permission.ACCESS_FINE_LOCATION")) {
                        iterable3 = 1;
                        break;
                    }
                } else {
                    iterable3 = null;
                    break;
                }
            }
        } else {
            iterable3 = null;
        }
        if (iterable3 != null) {
            score += 10;
        }
        List list4 = dangerousPerms;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it4 = list4.iterator();
            while (true) {
                if (it4.hasNext()) {
                    if (Intrinsics.areEqual((String) it4.next(), "android.permission.READ_SMS")) {
                        iterable4 = 1;
                        break;
                    }
                } else {
                    iterable4 = null;
                    break;
                }
            }
        } else {
            iterable4 = null;
        }
        if (iterable4 != null) {
            score += 10;
        }
        List list5 = dangerousPerms;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it5 = list5.iterator();
            while (true) {
                if (it5.hasNext()) {
                    if (Intrinsics.areEqual((String) it5.next(), "android.permission.READ_CONTACTS")) {
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            score += 8;
        }
        return RangesKt.coerceAtMost(score, 100);
    }

    public final RiskLevel getRiskLevel(int score) {
        return score >= 70 ? RiskLevel.HIGH : score >= 40 ? RiskLevel.MEDIUM : RiskLevel.LOW;
    }

    public final int calculateHealthScore(List<AppInfo> apps) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        if (apps.isEmpty()) {
            return 100;
        }
        List<AppInfo> list = apps;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AppInfo) it.next()).getRiskScore()));
        }
        double avgRisk = CollectionsKt.averageOfInt((List) arrayList);
        return RangesKt.coerceIn((int) (100.0d - avgRisk), 0, 100);
    }

    public final String getHealthLabel(int healthScore) {
        return healthScore >= 90 ? "非常安全" : healthScore >= 70 ? "较为安全" : healthScore >= 50 ? "存在风险" : "高度危险";
    }
}

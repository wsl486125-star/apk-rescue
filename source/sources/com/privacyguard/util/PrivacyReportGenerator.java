package com.privacyguard.util;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.model.RiskLevel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PrivacyReportGenerator.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/privacyguard/util/PrivacyReportGenerator;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "generateReportText", "", "scanResult", "", "Lcom/privacyguard/data/model/AppInfo;", "healthScore", "", "highRiskApps", "Lcom/privacyguard/data/model/HighRiskApp;", "getHealthLabel", "score", "getRiskLevelLabel", "level", "Lcom/privacyguard/data/model/RiskLevel;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class PrivacyReportGenerator {
    public static final int $stable = 8;
    private final Context context;

    /* compiled from: PrivacyReportGenerator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RiskLevel.values().length];
            try {
                iArr[RiskLevel.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RiskLevel.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RiskLevel.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PrivacyReportGenerator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String generateReportText(List<AppInfo> scanResult, int healthScore, List<HighRiskApp> highRiskApps) {
        int highCount;
        boolean z;
        int mediumCount;
        int lowCount;
        char c;
        int cameraApps;
        char c2;
        PrivacyReportGenerator privacyReportGenerator = this;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        Intrinsics.checkNotNullParameter(highRiskApps, "highRiskApps");
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy年MM月dd日 HH:mm", Locale.CHINA);
        String now = dateFormat.format(new Date());
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("        手机隐私安全报告").append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("生成时间：" + now).append('\n');
        sb.append("Android版本：" + Build.VERSION.RELEASE).append('\n');
        sb.append("设备型号：" + Build.BRAND + " " + Build.MODEL).append('\n');
        sb.append('\n');
        sb.append("【报告摘要】").append('\n');
        sb.append("本次共扫描 " + scanResult.size() + " 个应用，").append('\n');
        sb.append("发现 " + highRiskApps.size() + " 个高危应用，").append('\n');
        sb.append("整体隐私健康分为 " + healthScore + " 分").append('\n');
        sb.append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("一、整体评分概览").append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("隐私健康分：" + healthScore + " / 100").append('\n');
        sb.append("安全评级：" + privacyReportGenerator.getHealthLabel(healthScore)).append('\n');
        sb.append('\n');
        List<AppInfo> list = scanResult;
        if ((list instanceof Collection) && list.isEmpty()) {
            highCount = 0;
            z = true;
        } else {
            highCount = 0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((((AppInfo) it.next()).getRiskLevel() == RiskLevel.HIGH) && (highCount = highCount + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            z = true;
        }
        List<AppInfo> list2 = scanResult;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            mediumCount = 0;
        } else {
            mediumCount = 0;
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((AppInfo) it2.next()).getRiskLevel() == RiskLevel.MEDIUM ? z : false) {
                    mediumCount++;
                    if (mediumCount < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        List<AppInfo> list3 = scanResult;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            lowCount = 0;
        } else {
            lowCount = 0;
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                if (((AppInfo) it3.next()).getRiskLevel() == RiskLevel.LOW ? z : false) {
                    lowCount++;
                    if (lowCount < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        sb.append("高危应用：" + highCount + "个").append('\n');
        sb.append("中危应用：" + mediumCount + "个").append('\n');
        sb.append("低危应用：" + lowCount + "个").append('\n');
        sb.append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("二、需要重点关注的应用").append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        if (highRiskApps.isEmpty()) {
            sb.append("✅ 未发现高危应用，请继续保持").append('\n');
            c = '\n';
        } else {
            List<HighRiskApp> list4 = highRiskApps;
            for (HighRiskApp highRiskApp : list4) {
                Iterable iterable = list4;
                sb.append('\n');
                SimpleDateFormat dateFormat2 = dateFormat;
                sb.append("▶ " + highRiskApp.getAppInfo().getAppName()).append('\n');
                sb.append("  风险评分：" + highRiskApp.getAppInfo().getRiskScore() + "分").append('\n');
                sb.append("  高危原因：" + CollectionsKt.joinToString$default(highRiskApp.getTriggeredRules(), "、", null, null, 0, null, null, 62, null)).append('\n');
                Iterable dangerousPermissions = highRiskApp.getAppInfo().getDangerousPermissions();
                int i = 0;
                Collection arrayList = new ArrayList();
                Iterator it4 = dangerousPermissions.iterator();
                while (it4.hasNext()) {
                    Iterable iterable2 = dangerousPermissions;
                    int i2 = i;
                    String chinese = RiskCalculator.INSTANCE.toChinese((String) it4.next());
                    if (chinese != null) {
                        arrayList.add(chinese);
                    }
                    dangerousPermissions = iterable2;
                    i = i2;
                }
                sb.append("  危险权限：" + CollectionsKt.joinToString$default((List) arrayList, "、", null, null, 0, null, null, 62, null)).append('\n');
                list4 = iterable;
                dateFormat = dateFormat2;
            }
            c = '\n';
            Unit unit = Unit.INSTANCE;
        }
        sb.append(c);
        sb.append(StringsKt.repeat("=", 40)).append(c);
        sb.append("三、危险权限申请情况").append(c);
        sb.append(StringsKt.repeat("=", 40)).append(c);
        Map permissionCount = new LinkedHashMap();
        List<AppInfo> list5 = scanResult;
        int i3 = 0;
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            Iterator it6 = ((AppInfo) it5.next()).getDangerousPermissions().iterator();
            while (it6.hasNext()) {
                Iterable iterable3 = list5;
                int i4 = i3;
                String chinese2 = RiskCalculator.INSTANCE.toChinese((String) it6.next());
                Integer num = (Integer) permissionCount.get(chinese2);
                permissionCount.put(chinese2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                list5 = iterable3;
                i3 = i4;
            }
        }
        Iterable<Map.Entry> take = CollectionsKt.take(CollectionsKt.sortedWith(permissionCount.entrySet(), new Comparator() { // from class: com.privacyguard.util.PrivacyReportGenerator$generateReportText$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t).getValue());
            }
        }), 8);
        int i5 = 0;
        for (Map.Entry entry : take) {
            sb.append(((String) entry.getKey()) + "：被 " + ((Number) entry.getValue()).intValue() + " 个应用申请").append('\n');
            i5 = i5;
            take = take;
            permissionCount = permissionCount;
        }
        sb.append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("四、全部应用权限详情").append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        Iterable<AppInfo> sortedWith = CollectionsKt.sortedWith(scanResult, new Comparator() { // from class: com.privacyguard.util.PrivacyReportGenerator$generateReportText$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((AppInfo) t2).getRiskScore()), Integer.valueOf(((AppInfo) t).getRiskScore()));
            }
        });
        int i6 = 0;
        for (AppInfo appInfo : sortedWith) {
            Iterable iterable4 = sortedWith;
            sb.append('\n');
            int i7 = i6;
            sb.append(appInfo.getAppName() + "（" + privacyReportGenerator.getRiskLevelLabel(appInfo.getRiskLevel()) + "）").append('\n');
            sb.append("  风险评分：" + appInfo.getRiskScore() + "分").append('\n');
            sb.append("  危险权限数：" + appInfo.getDangerousPermissions().size() + "个").append('\n');
            if (!appInfo.getDangerousPermissions().isEmpty()) {
                Iterable dangerousPermissions2 = appInfo.getDangerousPermissions();
                int i8 = 0;
                Collection arrayList2 = new ArrayList();
                Iterator it7 = dangerousPermissions2.iterator();
                while (it7.hasNext()) {
                    Iterable iterable5 = dangerousPermissions2;
                    int i9 = i8;
                    String chinese3 = RiskCalculator.INSTANCE.toChinese((String) it7.next());
                    if (chinese3 != null) {
                        arrayList2.add(chinese3);
                    }
                    dangerousPermissions2 = iterable5;
                    i8 = i9;
                }
                sb.append("  权限列表：" + CollectionsKt.joinToString$default((List) arrayList2, "、", null, null, 0, null, null, 62, null)).append('\n');
            }
            privacyReportGenerator = this;
            sortedWith = iterable4;
            i6 = i7;
        }
        sb.append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        sb.append("五、安全建议").append('\n');
        sb.append(StringsKt.repeat("=", 40)).append('\n');
        if (!highRiskApps.isEmpty()) {
            sb.append("⚠️ 建议立即检查以下应用的权限设置：").append('\n');
            Iterator it8 = highRiskApps.iterator();
            while (it8.hasNext()) {
                sb.append("   - " + ((HighRiskApp) it8.next()).getAppInfo().getAppName()).append('\n');
            }
            sb.append('\n');
        }
        List<AppInfo> list6 = scanResult;
        if ((list6 instanceof Collection) && list6.isEmpty()) {
            cameraApps = 0;
        } else {
            Iterator it9 = list6.iterator();
            cameraApps = 0;
            while (it9.hasNext()) {
                if (((AppInfo) it9.next()).getDangerousPermissions().contains("android.permission.CAMERA") && (cameraApps = cameraApps + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (cameraApps > 3) {
            c2 = '\n';
            sb.append("📷 摄像头权限被" + cameraApps + "个应用申请，").append('\n');
            sb.append("   建议仅保留常用摄像类应用的该权限").append('\n');
            sb.append('\n');
        } else {
            c2 = '\n';
        }
        sb.append("📋 通用安全建议：").append(c2);
        sb.append("1. 定期使用本应用扫描权限变化情况").append(c2);
        sb.append("2. 不使用的应用及时卸载，减少隐私暴露面").append(c2);
        sb.append("3. 安装应用时仔细阅读权限申请说明").append(c2);
        sb.append(c2);
        sb.append(StringsKt.repeat("=", 40)).append(c2);
        sb.append("报告由 隐私防护管家 生成").append(c2);
        sb.append(StringsKt.repeat("=", 40)).append(c2);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final String getHealthLabel(int score) {
        return score >= 90 ? "非常安全 ✅" : score >= 70 ? "较为安全 🟡" : score >= 50 ? "存在风险 🟠" : "高度危险 🔴";
    }

    private final String getRiskLevelLabel(RiskLevel level) {
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                return "高危";
            case 2:
                return "中危";
            case 3:
                return "低危";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

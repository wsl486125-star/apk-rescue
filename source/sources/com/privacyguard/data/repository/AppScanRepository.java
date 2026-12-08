package com.privacyguard.data.repository;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.model.ScanProgress;
import com.privacyguard.util.RiskCalculator;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AppScanRepository.kt */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/privacyguard/data/repository/AppScanRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cachedResult", "", "Lcom/privacyguard/data/model/AppInfo;", "_hasCachedData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "scanAllApps", "Lkotlinx/coroutines/flow/Flow;", "Lcom/privacyguard/data/model/ScanProgress;", "loadIcon", "Landroid/graphics/drawable/Drawable;", "packageName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedResult", "hasCachedData", "getCachedScanResult", "calculateHealthScore", "", "scanResult", "getHighRiskApps", "Lcom/privacyguard/data/model/HighRiskApp;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class AppScanRepository {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _hasCachedData;
    private List<AppInfo> cachedResult;
    private final Context context;

    @Inject
    public AppScanRepository(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._hasCachedData = StateFlowKt.MutableStateFlow(false);
    }

    public final Flow<ScanProgress> scanAllApps() {
        return FlowKt.flowOn(FlowKt.flow(new AppScanRepository$scanAllApps$1(this, null)), Dispatchers.getIO());
    }

    public final Object loadIcon(String packageName, Continuation<? super Drawable> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AppScanRepository$loadIcon$2(this, packageName, null), continuation);
    }

    public final List<AppInfo> getCachedResult() {
        return this.cachedResult;
    }

    public final Flow<Boolean> hasCachedData() {
        return this._hasCachedData;
    }

    public final List<AppInfo> getCachedScanResult() {
        List<AppInfo> list = this.cachedResult;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final int calculateHealthScore(List<AppInfo> scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        return RiskCalculator.INSTANCE.calculateHealthScore(scanResult);
    }

    public final List<HighRiskApp> getHighRiskApps(List<AppInfo> scanResult) {
        Iterable iterable;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        List<AppInfo> list = scanResult;
        Collection arrayList = new ArrayList();
        for (AppInfo appInfo : list) {
            List arrayList2 = new ArrayList();
            if (appInfo.getDangerousPermissions().size() >= 5) {
                arrayList2.add("危险权限数量 >= 5个");
            }
            Iterable dangerousPermissions = appInfo.getDangerousPermissions();
            Iterable iterable2 = list;
            boolean z5 = true;
            if ((dangerousPermissions instanceof Collection) && ((Collection) dangerousPermissions).isEmpty()) {
                iterable = null;
            } else {
                Iterator it = dangerousPermissions.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        iterable = null;
                        break;
                    }
                    Iterable iterable3 = dangerousPermissions;
                    Iterator it2 = it;
                    if (Intrinsics.areEqual((String) it.next(), "android.permission.CAMERA")) {
                        iterable = 1;
                        break;
                    }
                    dangerousPermissions = iterable3;
                    it = it2;
                }
            }
            Iterable dangerousPermissions2 = appInfo.getDangerousPermissions();
            Iterable iterable4 = iterable;
            if ((dangerousPermissions2 instanceof Collection) && ((Collection) dangerousPermissions2).isEmpty()) {
                z = false;
            } else {
                Iterator it3 = dangerousPermissions2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    Iterator it4 = it3;
                    Iterable iterable5 = dangerousPermissions2;
                    if (Intrinsics.areEqual((String) it3.next(), "android.permission.RECORD_AUDIO")) {
                        z = true;
                        break;
                    }
                    it3 = it4;
                    dangerousPermissions2 = iterable5;
                }
            }
            Iterable dangerousPermissions3 = appInfo.getDangerousPermissions();
            boolean z6 = z;
            if ((dangerousPermissions3 instanceof Collection) && ((Collection) dangerousPermissions3).isEmpty()) {
                z2 = false;
            } else {
                Iterator it5 = dangerousPermissions3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Iterator it6 = it5;
                    Iterable iterable6 = dangerousPermissions3;
                    if (Intrinsics.areEqual((String) it5.next(), "android.permission.ACCESS_FINE_LOCATION")) {
                        z2 = true;
                        break;
                    }
                    it5 = it6;
                    dangerousPermissions3 = iterable6;
                }
            }
            if (iterable4 != null && z6 && z2) {
                arrayList2.add("同时持有摄像头+麦克风+精确定位");
            }
            Iterable dangerousPermissions4 = appInfo.getDangerousPermissions();
            if ((dangerousPermissions4 instanceof Collection) && ((Collection) dangerousPermissions4).isEmpty()) {
                z3 = false;
            } else {
                Iterator it7 = dangerousPermissions4.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Iterator it8 = it7;
                    Iterable iterable7 = dangerousPermissions4;
                    if (Intrinsics.areEqual((String) it7.next(), "android.permission.READ_SMS")) {
                        z3 = true;
                        break;
                    }
                    it7 = it8;
                    dangerousPermissions4 = iterable7;
                }
            }
            Iterable dangerousPermissions5 = appInfo.getDangerousPermissions();
            boolean z7 = z3;
            if ((dangerousPermissions5 instanceof Collection) && ((Collection) dangerousPermissions5).isEmpty()) {
                z4 = false;
            } else {
                Iterator it9 = dangerousPermissions5.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        z4 = false;
                        break;
                    }
                    Iterator it10 = it9;
                    Iterable iterable8 = dangerousPermissions5;
                    if (Intrinsics.areEqual((String) it9.next(), "android.permission.READ_CONTACTS")) {
                        z4 = true;
                        break;
                    }
                    it9 = it10;
                    dangerousPermissions5 = iterable8;
                }
            }
            Iterable dangerousPermissions6 = appInfo.getDangerousPermissions();
            boolean z8 = z4;
            if ((dangerousPermissions6 instanceof Collection) && ((Collection) dangerousPermissions6).isEmpty()) {
                z5 = false;
            } else {
                Iterator it11 = dangerousPermissions6.iterator();
                while (true) {
                    if (!it11.hasNext()) {
                        z5 = false;
                        break;
                    }
                    Iterator it12 = it11;
                    Iterable iterable9 = dangerousPermissions6;
                    if (Intrinsics.areEqual((String) it11.next(), "android.permission.READ_CALL_LOG")) {
                        break;
                    }
                    it11 = it12;
                    dangerousPermissions6 = iterable9;
                }
            }
            if (z7 && z8 && z5) {
                arrayList2.add("同时持有短信+联系人+通话记录权限");
            }
            if (appInfo.getRiskScore() >= 70) {
                arrayList2.add("风险评分 >= 70分");
            }
            HighRiskApp highRiskApp = arrayList2.size() >= 2 ? new HighRiskApp(appInfo, arrayList2) : null;
            if (highRiskApp != null) {
                arrayList.add(highRiskApp);
            }
            list = iterable2;
        }
        return (List) arrayList;
    }

    public final List<HighRiskApp> getHighRiskApps() {
        List apps = this.cachedResult;
        return apps == null ? CollectionsKt.emptyList() : getHighRiskApps(apps);
    }
}

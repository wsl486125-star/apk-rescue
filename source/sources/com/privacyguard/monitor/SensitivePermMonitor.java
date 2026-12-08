package com.privacyguard.monitor;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.PermCallEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SensitivePermMonitor.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/privacyguard/monitor/SensitivePermMonitor;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "lastFgSnapshot", "", "", "", "lastBgSnapshot", "isFirstCheck", "", "targetOps", "", "checkOnce", "Lcom/privacyguard/data/model/PermCallEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetSnapshot", "", "opStrToLabel", "opStr", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes13.dex */
public final class SensitivePermMonitor {
    public static final int $stable = 8;
    private final Context context;
    private boolean isFirstCheck;
    private final Map<String, Long> lastBgSnapshot;
    private final Map<String, Long> lastFgSnapshot;
    private final List<String> targetOps;

    public SensitivePermMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.lastFgSnapshot = new LinkedHashMap();
        this.lastBgSnapshot = new LinkedHashMap();
        this.isFirstCheck = true;
        this.targetOps = CollectionsKt.listOf((Object[]) new String[]{"android:camera", "android:record_audio", "android:fine_location", "android:coarse_location", "android:read_contacts", "android:read_sms"});
    }

    public final Object checkOnce(Continuation<? super List<PermCallEvent>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SensitivePermMonitor$checkOnce$2(this, null), continuation);
    }

    public final void resetSnapshot() {
        this.lastFgSnapshot.clear();
        this.lastBgSnapshot.clear();
        this.isFirstCheck = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final String opStrToLabel(String opStr) {
        switch (opStr.hashCode()) {
            case -1671423430:
                if (opStr.equals("android:coarse_location")) {
                    return "模糊定位";
                }
                break;
            case -1109571621:
                if (opStr.equals("android:read_sms")) {
                    return "读取短信";
                }
                break;
            case -338815215:
                if (opStr.equals("android:read_contacts")) {
                    return "读取联系人";
                }
                break;
            case -210165041:
                if (opStr.equals("android:fine_location")) {
                    return "精确定位";
                }
                break;
            case 1191287187:
                if (opStr.equals("android:record_audio")) {
                    return "麦克风";
                }
                break;
            case 1528082064:
                if (opStr.equals("android:camera")) {
                    return "摄像头";
                }
                break;
        }
        return opStr;
    }
}

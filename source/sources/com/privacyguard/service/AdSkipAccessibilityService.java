package com.privacyguard.service;

import android.content.pm.PackageManager;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.privacyguard.data.db.dao.AdSkipLogDao;
import com.privacyguard.data.repository.LogRepository;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: AdSkipAccessibilityService.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u0014H\u0002J \u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0015H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u001cH\u0014J\b\u0010(\u001a\u00020\u001cH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/privacyguard/service/AdSkipAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "logRepository", "Lcom/privacyguard/data/repository/LogRepository;", "getLogRepository", "()Lcom/privacyguard/data/repository/LogRepository;", "setLogRepository", "(Lcom/privacyguard/data/repository/LogRepository;)V", "adSkipLogDao", "Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "getAdSkipLogDao", "()Lcom/privacyguard/data/db/dao/AdSkipLogDao;", "setAdSkipLogDao", "(Lcom/privacyguard/data/db/dao/AdSkipLogDao;)V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "lastClickTime", "", "", "", "DEBOUNCE_MS", "skipKeywords", "", "countdownPattern", "Lkotlin/text/Regex;", "onAccessibilityEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "findAndClickSkipButton", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "packageName", "performSkipClick", "now", "getAppName", "onInterrupt", "onServiceConnected", "onDestroy", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@AndroidEntryPoint
/* loaded from: classes5.dex */
public final class AdSkipAccessibilityService extends Hilt_AdSkipAccessibilityService {
    public static final int $stable = 8;

    @Inject
    public AdSkipLogDao adSkipLogDao;

    @Inject
    public LogRepository logRepository;
    private final CoroutineScope serviceScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    private final Map<String, Long> lastClickTime = new LinkedHashMap();
    private final long DEBOUNCE_MS = 500;
    private final List<String> skipKeywords = CollectionsKt.listOf((Object[]) new String[]{"跳过", "Skip", "SKIP", "跳过广告", "关闭广告", "跳过片头"});
    private final Regex countdownPattern = new Regex("\\d+\\s*[s秒]");

    public final LogRepository getLogRepository() {
        LogRepository logRepository = this.logRepository;
        if (logRepository != null) {
            return logRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logRepository");
        return null;
    }

    public final void setLogRepository(LogRepository logRepository) {
        Intrinsics.checkNotNullParameter(logRepository, "<set-?>");
        this.logRepository = logRepository;
    }

    public final AdSkipLogDao getAdSkipLogDao() {
        AdSkipLogDao adSkipLogDao = this.adSkipLogDao;
        if (adSkipLogDao != null) {
            return adSkipLogDao;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adSkipLogDao");
        return null;
    }

    public final void setAdSkipLogDao(AdSkipLogDao adSkipLogDao) {
        Intrinsics.checkNotNullParameter(adSkipLogDao, "<set-?>");
        this.adSkipLogDao = adSkipLogDao;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        CharSequence packageName;
        String packageName2;
        AccessibilityNodeInfo root;
        if (event == null) {
            return;
        }
        int eventType = event.getEventType();
        if ((eventType != 2048 && eventType != 32) || (packageName = event.getPackageName()) == null || (packageName2 = packageName.toString()) == null || Intrinsics.areEqual(packageName2, getApplicationContext().getPackageName()) || (root = getRootInActiveWindow()) == null) {
            return;
        }
        try {
            try {
                findAndClickSkipButton(root, packageName2);
                try {
                    root.recycle();
                } catch (Exception e) {
                }
            } catch (Exception e2) {
                Log.e("AdSkipService", "跳过检测异常: " + e2.getMessage());
                try {
                    root.recycle();
                } catch (Exception e3) {
                }
            }
        } catch (Throwable th) {
            try {
                root.recycle();
            } catch (Exception e4) {
            }
            throw th;
        }
    }

    private final void findAndClickSkipButton(AccessibilityNodeInfo node, String packageName) {
        String nodeText;
        boolean matchedKeyword;
        String obj;
        String obj2;
        String obj3;
        if (node == null) {
            return;
        }
        long now = System.currentTimeMillis();
        Long l = this.lastClickTime.get(packageName);
        long lastClick = l != null ? l.longValue() : 0L;
        if (now - lastClick < this.DEBOUNCE_MS) {
            return;
        }
        if (!node.isVisibleToUser()) {
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                findAndClickSkipButton(node.getChild(i), packageName);
            }
            return;
        }
        CharSequence text = node.getText();
        String nodeDesc = "";
        if (text == null || (obj3 = text.toString()) == null || (nodeText = StringsKt.trim((CharSequence) obj3).toString()) == null) {
            nodeText = "";
        }
        CharSequence contentDescription = node.getContentDescription();
        if (contentDescription != null && (obj = contentDescription.toString()) != null && (obj2 = StringsKt.trim((CharSequence) obj).toString()) != null) {
            nodeDesc = obj2;
        }
        Iterable iterable = this.skipKeywords;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            matchedKeyword = false;
        } else {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    matchedKeyword = false;
                    break;
                }
                String str = (String) it.next();
                long lastClick2 = lastClick;
                if (StringsKt.contains((CharSequence) nodeText, (CharSequence) str, true) || StringsKt.contains((CharSequence) nodeDesc, (CharSequence) str, true)) {
                    matchedKeyword = true;
                    break;
                }
                lastClick = lastClick2;
            }
        }
        boolean matchedCountdown = this.countdownPattern.containsMatchIn(nodeText);
        if (matchedKeyword || matchedCountdown) {
            if (node.isClickable()) {
                performSkipClick(node, packageName, now);
                return;
            }
            AccessibilityNodeInfo parent = node.getParent();
            if (parent != null && parent.isClickable()) {
                performSkipClick(parent, packageName, now);
                return;
            }
        }
        int childCount2 = node.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            findAndClickSkipButton(node.getChild(i2), packageName);
        }
    }

    private final void performSkipClick(AccessibilityNodeInfo node, String packageName, long now) {
        boolean success = node.performAction(16);
        if (success) {
            this.lastClickTime.put(packageName, Long.valueOf(now));
            String appName = getAppName(packageName);
            Log.d("AdSkipService", "跳过广告: " + packageName + " (节点文本: " + ((Object) node.getText()) + ")");
            BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AdSkipAccessibilityService$performSkipClick$1(this, packageName, appName, now, null), 3, null);
        }
    }

    private final String getAppName(String packageName) {
        try {
            return getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            return packageName;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        Log.d("AdSkipService", "广告跳过无障碍服务已连接，等待开屏广告...");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.serviceScope, null, 1, null);
        Log.d("AdSkipService", "服务已销毁");
    }
}

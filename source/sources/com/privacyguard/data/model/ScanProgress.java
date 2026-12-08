package com.privacyguard.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanProgress.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/privacyguard/data/model/ScanProgress;", "", "current", "", "total", "currentAppName", "", "result", "", "Lcom/privacyguard/data/model/AppInfo;", "<init>", "(IILjava/lang/String;Ljava/util/List;)V", "getCurrent", "()I", "getTotal", "getCurrentAppName", "()Ljava/lang/String;", "getResult", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class ScanProgress {
    public static final int $stable = 8;
    private final int current;
    private final String currentAppName;
    private final List<AppInfo> result;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanProgress copy$default(ScanProgress scanProgress, int i, int i2, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = scanProgress.current;
        }
        if ((i3 & 2) != 0) {
            i2 = scanProgress.total;
        }
        if ((i3 & 4) != 0) {
            str = scanProgress.currentAppName;
        }
        if ((i3 & 8) != 0) {
            list = scanProgress.result;
        }
        return scanProgress.copy(i, i2, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCurrent() {
        return this.current;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCurrentAppName() {
        return this.currentAppName;
    }

    public final List<AppInfo> component4() {
        return this.result;
    }

    public final ScanProgress copy(int current, int total, String currentAppName, List<AppInfo> result) {
        Intrinsics.checkNotNullParameter(currentAppName, "currentAppName");
        return new ScanProgress(current, total, currentAppName, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanProgress)) {
            return false;
        }
        ScanProgress scanProgress = (ScanProgress) other;
        return this.current == scanProgress.current && this.total == scanProgress.total && Intrinsics.areEqual(this.currentAppName, scanProgress.currentAppName) && Intrinsics.areEqual(this.result, scanProgress.result);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.current) * 31) + Integer.hashCode(this.total)) * 31) + this.currentAppName.hashCode()) * 31) + (this.result == null ? 0 : this.result.hashCode());
    }

    public String toString() {
        return "ScanProgress(current=" + this.current + ", total=" + this.total + ", currentAppName=" + this.currentAppName + ", result=" + this.result + ")";
    }

    public ScanProgress(int current, int total, String currentAppName, List<AppInfo> list) {
        Intrinsics.checkNotNullParameter(currentAppName, "currentAppName");
        this.current = current;
        this.total = total;
        this.currentAppName = currentAppName;
        this.result = list;
    }

    public /* synthetic */ ScanProgress(int i, int i2, String str, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, (i3 & 8) != 0 ? null : list);
    }

    public final int getCurrent() {
        return this.current;
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getCurrentAppName() {
        return this.currentAppName;
    }

    public final List<AppInfo> getResult() {
        return this.result;
    }
}

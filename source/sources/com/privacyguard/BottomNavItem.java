package com.privacyguard;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012S\u0010\u0006\u001aO\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\u000f\u0012\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J[\u0010!\u001aO\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\u000fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u001b\u0010\"\u001a\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0002\b\u000fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0090\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052U\b\u0002\u0010\u0006\u001aO\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0002\b\u000fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\rHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R`\u0010\u0006\u001aO\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\u000f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0010\u001a\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0002\b\u000f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/privacyguard/BottomNavItem;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "screen", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "onNavigateToDetail", "", "onSwitchTab", "Landroidx/compose/runtime/Composable;", "tintOverride", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getScreen", "()Lkotlin/jvm/functions/Function4;", "Lkotlin/jvm/functions/Function4;", "getTintOverride", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;)Lcom/privacyguard/BottomNavItem;", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
final /* data */ class BottomNavItem {
    private final ImageVector icon;
    private final String label;
    private final Function4<Function1<? super String, Unit>, Function1<? super Integer, Unit>, Composer, Integer, Unit> screen;
    private final Function2<Composer, Integer, Color> tintOverride;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BottomNavItem copy$default(BottomNavItem bottomNavItem, String str, ImageVector imageVector, Function4 function4, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bottomNavItem.label;
        }
        if ((i & 2) != 0) {
            imageVector = bottomNavItem.icon;
        }
        if ((i & 4) != 0) {
            function4 = bottomNavItem.screen;
        }
        if ((i & 8) != 0) {
            function2 = bottomNavItem.tintOverride;
        }
        return bottomNavItem.copy(str, imageVector, function4, function2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    public final Function4<Function1<? super String, Unit>, Function1<? super Integer, Unit>, Composer, Integer, Unit> component3() {
        return this.screen;
    }

    public final Function2<Composer, Integer, Color> component4() {
        return this.tintOverride;
    }

    public final BottomNavItem copy(String label, ImageVector icon, Function4<? super Function1<? super String, Unit>, ? super Function1<? super Integer, Unit>, ? super Composer, ? super Integer, Unit> screen, Function2<? super Composer, ? super Integer, Color> tintOverride) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(tintOverride, "tintOverride");
        return new BottomNavItem(label, icon, screen, tintOverride);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomNavItem)) {
            return false;
        }
        BottomNavItem bottomNavItem = (BottomNavItem) other;
        return Intrinsics.areEqual(this.label, bottomNavItem.label) && Intrinsics.areEqual(this.icon, bottomNavItem.icon) && Intrinsics.areEqual(this.screen, bottomNavItem.screen) && Intrinsics.areEqual(this.tintOverride, bottomNavItem.tintOverride);
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + this.screen.hashCode()) * 31) + this.tintOverride.hashCode();
    }

    public String toString() {
        return "BottomNavItem(label=" + this.label + ", icon=" + this.icon + ", screen=" + this.screen + ", tintOverride=" + this.tintOverride + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomNavItem(String label, ImageVector icon, Function4<? super Function1<? super String, Unit>, ? super Function1<? super Integer, Unit>, ? super Composer, ? super Integer, Unit> screen, Function2<? super Composer, ? super Integer, Color> tintOverride) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(tintOverride, "tintOverride");
        this.label = label;
        this.icon = icon;
        this.screen = screen;
        this.tintOverride = tintOverride;
    }

    public /* synthetic */ BottomNavItem(String str, ImageVector imageVector, Function4 function4, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, function4, (i & 8) != 0 ? new Function2() { // from class: com.privacyguard.BottomNavItem.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return invoke((Composer) p1, ((Number) p2).intValue());
            }

            public final Void invoke(Composer $composer, int $changed) {
                $composer.startReplaceGroup(2076558545);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2076558545, $changed, -1, "com.privacyguard.BottomNavItem.<init>.<anonymous> (MainActivity.kt:51)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return null;
            }
        } : anonymousClass1);
    }

    public final String getLabel() {
        return this.label;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final Function4<Function1<? super String, Unit>, Function1<? super Integer, Unit>, Composer, Integer, Unit> getScreen() {
        return this.screen;
    }

    public final Function2<Composer, Integer, Color> getTintOverride() {
        return this.tintOverride;
    }
}

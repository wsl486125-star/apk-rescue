package com.privacyguard.ui.theme;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"PrivacyGuardColorScheme", "Landroidx/compose/material3/ColorScheme;", "PrivacyGuardTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes7.dex */
public final class ThemeKt {
    private static final ColorScheme PrivacyGuardColorScheme = ColorSchemeKt.m2260darkColorScheme_VG5OTI$default(ColorKt.getPrimaryBlue(), ColorKt.getTextPrimary(), 0, 0, 0, ColorKt.getMonitorPurple(), ColorKt.getTextPrimary(), 0, 0, ColorKt.getSafeGreen(), ColorKt.getTextPrimary(), 0, 0, ColorKt.getBackgroundColor(), ColorKt.getTextPrimary(), ColorKt.getCardBackground(), ColorKt.getTextPrimary(), ColorKt.getCardBackground(), ColorKt.getTextSecondary(), 0, 0, 0, ColorKt.getDangerRed(), ColorKt.getTextPrimary(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -13100644, 65535, null);

    static final Unit PrivacyGuardTheme$lambda$3(Function2 function2, int i, Composer composer, int i2) {
        PrivacyGuardTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PrivacyGuardTheme(Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        final Function2 content2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-2137222689);
        ComposerKt.sourceInformation($composer2, "C(PrivacyGuardTheme)N(content)32@960L7,43@1288L114:Theme.kt#kbhw5p");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            content2 = content;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2137222689, $dirty, -1, "com.privacyguard.ui.theme.PrivacyGuardTheme (Theme.kt:30)");
            }
            ColorScheme colorScheme = PrivacyGuardColorScheme;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) consume;
            if (view.isInEditMode()) {
                $composer2.startReplaceGroup(-1406740573);
            } else {
                $composer2.startReplaceGroup(-1405742683);
                ComposerKt.sourceInformation($composer2, "34@1017L259,34@1006L270");
                ComposerKt.sourceInformationMarkerStart($composer2, -876629886, "CC(remember):Theme.kt#9igjgp");
                boolean changedInstance = $composer2.changedInstance(view);
                Object rememberedValue = $composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.privacyguard.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ThemeKt.PrivacyGuardTheme$lambda$2$lambda$1(view);
                        }
                    };
                    $composer2.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.SideEffect((Function0) rememberedValue, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            content2 = content;
            MaterialThemeKt.MaterialTheme(colorScheme, null, TypeKt.getTypography(), content2, $composer2, (($dirty << 9) & 7168) | 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ThemeKt.PrivacyGuardTheme$lambda$3(Function2.this, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit PrivacyGuardTheme$lambda$2$lambda$1(View $view) {
        Context context = $view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Window window = ((Activity) context).getWindow();
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, $view);
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        return Unit.INSTANCE;
    }
}

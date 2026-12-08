package com.privacyguard.ui.component;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PulseAnimation.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001a5\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"PulseAnimation", "", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "size", "Landroidx/compose/ui/unit/Dp;", "durationMs", "", "PulseAnimation-BazWgJc", "(Landroidx/compose/ui/Modifier;JFILandroidx/compose/runtime/Composer;II)V", "app", "scale", "", "alpha"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class PulseAnimationKt {
    static final Unit PulseAnimation_BazWgJc$lambda$2(Modifier modifier, long j, float f, int i, int i2, int i3, Composer composer, int i4) {
        m8378PulseAnimationBazWgJc(modifier, j, f, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* renamed from: PulseAnimation-BazWgJc, reason: not valid java name */
    public static final void m8378PulseAnimationBazWgJc(Modifier modifier, final long color, float size, int durationMs, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        int i2;
        Modifier.Companion modifier3;
        final float size2;
        final int durationMs2;
        long m5086copywmQWz5c;
        Composer $composer2 = $composer.startRestartGroup(-927249276);
        ComposerKt.sourceInformation($composer2, "C(PulseAnimation)N(modifier,color:c#ui.graphics.Color,size:c#ui.unit.Dp,durationMs)28@1064L43,29@1144L233,37@1414L231,46@1651L170:PulseAnimation.kt#9xg2jd");
        int $dirty = $changed;
        int i3 = i & 1;
        if (i3 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = size;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            i2 = durationMs;
        } else if (($changed & 3072) == 0) {
            i2 = durationMs;
            $dirty |= $composer2.changed(i2) ? 2048 : 1024;
        } else {
            i2 = durationMs;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            size2 = f;
            durationMs2 = i2;
        } else {
            if (i3 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i4 == 0) {
                size2 = f;
            } else {
                size2 = Dp.m7896constructorimpl(12);
            }
            if (i5 != 0) {
                durationMs2 = 1000;
            } else {
                durationMs2 = i2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-927249276, $dirty, -1, "com.privacyguard.ui.component.PulseAnimation (PulseAnimation.kt:27)");
            }
            InfiniteTransition infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("pulse", $composer2, 6, 0);
            State scale$delegate = InfiniteTransitionKt.animateFloat(infiniteTransition, 0.6f, 1.4f, AnimationSpecKt.m164infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(durationMs2, 0, EasingKt.getFastOutSlowInEasing(), 2, null), null, 0L, 6, null), "pulseScale", $composer2, (InfiniteRepeatableSpec.$stable << 9) | InfiniteTransition.$stable | 25008, 0);
            State alpha$delegate = InfiniteTransitionKt.animateFloat(infiniteTransition, 1.0f, 0.2f, AnimationSpecKt.m164infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(durationMs2, 0, EasingKt.getFastOutSlowInEasing(), 2, null), null, 0L, 6, null), "pulseAlpha", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier clip = ClipKt.clip(ScaleKt.scale(SizeKt.m856size3ABfNKs(modifier3, size2), PulseAnimation_BazWgJc$lambda$0(scale$delegate)), RoundedCornerShapeKt.getCircleShape());
            m5086copywmQWz5c = Color.m5086copywmQWz5c(color, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(color) : PulseAnimation_BazWgJc$lambda$1(alpha$delegate), (r12 & 2) != 0 ? Color.m5094getRedimpl(color) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(color) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(color) : 0.0f);
            BoxKt.Box(BackgroundKt.m256backgroundbw27NRU$default(clip, m5086copywmQWz5c, null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.component.PulseAnimationKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PulseAnimationKt.PulseAnimation_BazWgJc$lambda$2(Modifier.this, color, size2, durationMs2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float PulseAnimation_BazWgJc$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float PulseAnimation_BazWgJc$lambda$1(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }
}

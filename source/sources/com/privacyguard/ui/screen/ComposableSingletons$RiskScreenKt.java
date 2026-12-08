package com.privacyguard.ui.screen;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RiskScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$RiskScreenKt {
    public static final ComposableSingletons$RiskScreenKt INSTANCE = new ComposableSingletons$RiskScreenKt();

    /* renamed from: lambda$-1747313986, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f180lambda$1747313986 = ComposableLambdaKt.composableLambdaInstance(-1747313986, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$RiskScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$RiskScreenKt.lambda__1747313986$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1088420153, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f179lambda$1088420153 = ComposableLambdaKt.composableLambdaInstance(-1088420153, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$RiskScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$RiskScreenKt.lambda__1088420153$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1088420153$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8410getLambda$1088420153$app() {
        return f179lambda$1088420153;
    }

    /* renamed from: getLambda$-1747313986$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8411getLambda$1747313986$app() {
        return f180lambda$1747313986;
    }

    static final Unit lambda__1747313986$lambda$0(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C127@5442L30:RiskScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1747313986, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$RiskScreenKt.lambda$-1747313986.<anonymous> (RiskScreen.kt:127)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1088420153$lambda$1(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C203@8356L51:RiskScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088420153, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$RiskScreenKt.lambda$-1088420153.<anonymous> (RiskScreen.kt:203)");
            }
            TextKt.m3063TextNvy7gAk("查看系统详情", null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

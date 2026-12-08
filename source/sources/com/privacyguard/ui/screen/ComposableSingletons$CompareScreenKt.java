package com.privacyguard.ui.screen;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompareScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$CompareScreenKt {
    public static final ComposableSingletons$CompareScreenKt INSTANCE = new ComposableSingletons$CompareScreenKt();

    /* renamed from: lambda$-1920649569, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f162lambda$1920649569 = ComposableLambdaKt.composableLambdaInstance(-1920649569, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$CompareScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CompareScreenKt.lambda__1920649569$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2041161679 = ComposableLambdaKt.composableLambdaInstance(2041161679, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$CompareScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CompareScreenKt.lambda_2041161679$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1920649569$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8393getLambda$1920649569$app() {
        return f162lambda$1920649569;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2041161679$app() {
        return lambda$2041161679;
    }

    static final Unit lambda__1920649569$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C91@3831L152:CompareScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920649569, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$CompareScreenKt.lambda$-1920649569.<anonymous> (CompareScreen.kt:91)");
            }
            IconKt.m2511Iconww6aTOc(RefreshKt.getRefresh(Icons.Rounded.INSTANCE), "刷新", (Modifier) null, ColorKt.getPrimaryBlue(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2041161679$lambda$1(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C203@7305L183,209@7505L28,210@7550L180:CompareScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2041161679, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$CompareScreenKt.lambda$2041161679.<anonymous> (CompareScreen.kt:203)");
            }
            IconKt.m2511Iconww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), ColorKt.getTextPrimary(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            TextKt.m3063TextNvy7gAk("去扫描", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597446, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

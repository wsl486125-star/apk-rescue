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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$LogScreenKt {
    public static final ComposableSingletons$LogScreenKt INSTANCE = new ComposableSingletons$LogScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1129366367 = ComposableLambdaKt.composableLambdaInstance(1129366367, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LogScreenKt.lambda_1129366367$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1555920865 = ComposableLambdaKt.composableLambdaInstance(1555920865, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LogScreenKt.lambda_1555920865$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-22755418, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f171lambda$22755418 = ComposableLambdaKt.composableLambdaInstance(-22755418, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$LogScreenKt.lambda__22755418$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1956961817, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f169lambda$1956961817 = ComposableLambdaKt.composableLambdaInstance(-1956961817, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$LogScreenKt.lambda__1956961817$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1019920034, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f168lambda$1019920034 = ComposableLambdaKt.composableLambdaInstance(-1019920034, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LogScreenKt.lambda__1019920034$lambda$4((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-216299578, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f170lambda$216299578 = ComposableLambdaKt.composableLambdaInstance(-216299578, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LogScreenKt.lambda__216299578$lambda$5((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1019920034$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8399getLambda$1019920034$app() {
        return f168lambda$1019920034;
    }

    /* renamed from: getLambda$-1956961817$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8400getLambda$1956961817$app() {
        return f169lambda$1956961817;
    }

    /* renamed from: getLambda$-216299578$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8401getLambda$216299578$app() {
        return f170lambda$216299578;
    }

    /* renamed from: getLambda$-22755418$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8402getLambda$22755418$app() {
        return f171lambda$22755418;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1129366367$app() {
        return lambda$1129366367;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1555920865$app() {
        return lambda$1555920865;
    }

    static final Unit lambda__22755418$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C64@2781L33:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-22755418, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$-22755418.<anonymous> (LogScreen.kt:64)");
            }
            TextKt.m3063TextNvy7gAk("清空日志", null, ColorKt.getTextPrimary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1956961817$lambda$3(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C65@2839L52:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1956961817, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$-1956961817.<anonymous> (LogScreen.kt:65)");
            }
            TextKt.m3063TextNvy7gAk("确定要清空所有操作日志吗？此操作不可恢复。", null, ColorKt.getTextSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1129366367$lambda$0(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C70@3074L31:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1129366367, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$1129366367.<anonymous> (LogScreen.kt:70)");
            }
            TextKt.m3063TextNvy7gAk("确认清空", null, ColorKt.getDangerRed(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1555920865$lambda$1(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C74@3241L33:LogScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1555920865, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$1555920865.<anonymous> (LogScreen.kt:74)");
            }
            TextKt.m3063TextNvy7gAk("取消", null, ColorKt.getTextSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1019920034$lambda$4(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C87@3694L47:LogScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1019920034, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$-1019920034.<anonymous> (LogScreen.kt:87)");
            }
            TextKt.m3063TextNvy7gAk("清空", null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__216299578$lambda$5(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C108@4612L29:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-216299578, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$LogScreenKt.lambda$-216299578.<anonymous> (LogScreen.kt:108)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

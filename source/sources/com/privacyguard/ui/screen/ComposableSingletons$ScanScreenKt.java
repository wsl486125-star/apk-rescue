package com.privacyguard.ui.screen;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ScanScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$ScanScreenKt {
    public static final ComposableSingletons$ScanScreenKt INSTANCE = new ComposableSingletons$ScanScreenKt();

    /* renamed from: lambda$-1375831672, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f181lambda$1375831672 = ComposableLambdaKt.composableLambdaInstance(-1375831672, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda__1375831672$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-2060061977, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f184lambda$2060061977 = ComposableLambdaKt.composableLambdaInstance(-2060061977, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda__2060061977$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$926603108 = ComposableLambdaKt.composableLambdaInstance(926603108, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda_926603108$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-162077349, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f183lambda$162077349 = ComposableLambdaKt.composableLambdaInstance(-162077349, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda__162077349$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1347944476 = ComposableLambdaKt.composableLambdaInstance(1347944476, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda_1347944476$lambda$4((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1437000995, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f182lambda$1437000995 = ComposableLambdaKt.composableLambdaInstance(-1437000995, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ScanScreenKt.lambda__1437000995$lambda$5((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1375831672$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8412getLambda$1375831672$app() {
        return f181lambda$1375831672;
    }

    /* renamed from: getLambda$-1437000995$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8413getLambda$1437000995$app() {
        return f182lambda$1437000995;
    }

    /* renamed from: getLambda$-162077349$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8414getLambda$162077349$app() {
        return f183lambda$162077349;
    }

    /* renamed from: getLambda$-2060061977$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8415getLambda$2060061977$app() {
        return f184lambda$2060061977;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1347944476$app() {
        return lambda$1347944476;
    }

    public final Function2<Composer, Integer, Unit> getLambda$926603108$app() {
        return lambda$926603108;
    }

    static final Unit lambda__1375831672$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C82@3480L43:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1375831672, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$-1375831672.<anonymous> (ScanScreen.kt:82)");
            }
            TextKt.m3063TextNvy7gAk("搜索应用名称或包名...", null, ColorKt.getTextSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2060061977$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C83@3555L54:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2060061977, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$-2060061977.<anonymous> (ScanScreen.kt:83)");
            }
            IconKt.m2511Iconww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorKt.getTextSecondary(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_926603108$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C102@4363L28:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(926603108, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$926603108.<anonymous> (ScanScreen.kt:102)");
            }
            TextKt.m3063TextNvy7gAk("全部", null, 0L, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24582, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__162077349$lambda$3(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C111@4811L28:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162077349, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$-162077349.<anonymous> (ScanScreen.kt:111)");
            }
            TextKt.m3063TextNvy7gAk("高危", null, 0L, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24582, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1347944476$lambda$4(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C120@5259L28:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1347944476, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$1347944476.<anonymous> (ScanScreen.kt:120)");
            }
            TextKt.m3063TextNvy7gAk("中危", null, 0L, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24582, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1437000995$lambda$5(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C129@5709L28:ScanScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1437000995, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$ScanScreenKt.lambda$-1437000995.<anonymous> (ScanScreen.kt:129)");
            }
            TextKt.m3063TextNvy7gAk("低危", null, 0L, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24582, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

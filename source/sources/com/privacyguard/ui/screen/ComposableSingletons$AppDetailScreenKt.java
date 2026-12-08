package com.privacyguard.ui.screen;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppDetailScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$AppDetailScreenKt {
    public static final ComposableSingletons$AppDetailScreenKt INSTANCE = new ComposableSingletons$AppDetailScreenKt();

    /* renamed from: lambda$-327521826, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f161lambda$327521826 = ComposableLambdaKt.composableLambdaInstance(-327521826, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppDetailScreenKt.lambda__327521826$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1493701246 = ComposableLambdaKt.composableLambdaInstance(1493701246, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppDetailScreenKt.lambda_1493701246$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$506087402 = ComposableLambdaKt.composableLambdaInstance(506087402, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppDetailScreenKt.lambda_506087402$lambda$3((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1585544902 = ComposableLambdaKt.composableLambdaInstance(1585544902, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppDetailScreenKt.lambda_1585544902$lambda$4((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1462125743 = ComposableLambdaKt.composableLambdaInstance(1462125743, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppDetailScreenKt.lambda_1462125743$lambda$5((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1532999070 = ComposableLambdaKt.composableLambdaInstance(1532999070, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AppDetailScreenKt.lambda_1532999070$lambda$6((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-327521826$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8392getLambda$327521826$app() {
        return f161lambda$327521826;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1462125743$app() {
        return lambda$1462125743;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1493701246$app() {
        return lambda$1493701246;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1532999070$app() {
        return lambda$1532999070;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1585544902$app() {
        return lambda$1585544902;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$506087402$app() {
        return lambda$506087402;
    }

    static final Unit lambda__327521826$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C74@3108L33:AppDetailScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-327521826, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$-327521826.<anonymous> (AppDetailScreen.kt:74)");
            }
            TextKt.m3063TextNvy7gAk("应用详情", null, ColorKt.getTextPrimary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1493701246$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C77@3243L55:AppDetailScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1493701246, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$1493701246.<anonymous> (AppDetailScreen.kt:77)");
            }
            IconKt.m2511Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorKt.getTextPrimary(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_506087402$lambda$3(LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C148@6484L195:AppDetailScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(506087402, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$506087402.<anonymous> (AppDetailScreen.kt:148)");
            }
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(32), 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m812paddingVpY3zN4$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer);
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1064967496, "C149@6602L55:AppDetailScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk("该应用未申请危险权限", null, ColorKt.getSafeGreen(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1585544902$lambda$4(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C158@7058L139:AppDetailScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1585544902, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$1585544902.<anonymous> (AppDetailScreen.kt:158)");
            }
            TextKt.m3063TextNvy7gAk("已授予权限", PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7896constructorimpl(16), 0.0f, Dp.m7896constructorimpl(8), 5, null), ColorKt.getDangerRed(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597878, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1462125743$lambda$5(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C167@7498L143:AppDetailScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1462125743, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$1462125743.<anonymous> (AppDetailScreen.kt:167)");
            }
            TextKt.m3063TextNvy7gAk("未授予权限", PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7896constructorimpl(16), 0.0f, Dp.m7896constructorimpl(8), 5, null), ColorKt.getTextSecondary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597878, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1532999070$lambda$6(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C188@8505L55:AppDetailScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1532999070, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AppDetailScreenKt.lambda$1532999070.<anonymous> (AppDetailScreen.kt:188)");
            }
            TextKt.m3063TextNvy7gAk("前往系统权限设置", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

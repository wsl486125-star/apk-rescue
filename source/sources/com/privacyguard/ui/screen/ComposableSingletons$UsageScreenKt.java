package com.privacyguard.ui.screen;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BarChartKt;
import androidx.compose.material.icons.filled.RefreshKt;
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
import androidx.compose.ui.graphics.Color;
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

/* compiled from: UsageScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$UsageScreenKt {
    public static final ComposableSingletons$UsageScreenKt INSTANCE = new ComposableSingletons$UsageScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$732953596 = ComposableLambdaKt.composableLambdaInstance(732953596, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda_732953596$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1253630444 = ComposableLambdaKt.composableLambdaInstance(1253630444, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$UsageScreenKt.lambda_1253630444$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-753280681, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f188lambda$753280681 = ComposableLambdaKt.composableLambdaInstance(-753280681, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda__753280681$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1146145357, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f185lambda$1146145357 = ComposableLambdaKt.composableLambdaInstance(-1146145357, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda__1146145357$lambda$5((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1131638835 = ComposableLambdaKt.composableLambdaInstance(1131638835, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda_1131638835$lambda$6((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$300985201 = ComposableLambdaKt.composableLambdaInstance(300985201, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda_300985201$lambda$7((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-529668433, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f187lambda$529668433 = ComposableLambdaKt.composableLambdaInstance(-529668433, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda__529668433$lambda$8((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-944995250, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f189lambda$944995250 = ComposableLambdaKt.composableLambdaInstance(-944995250, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda__944995250$lambda$9((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-498891274, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f186lambda$498891274 = ComposableLambdaKt.composableLambdaInstance(-498891274, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsageScreenKt.lambda__498891274$lambda$10((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1146145357$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8416getLambda$1146145357$app() {
        return f185lambda$1146145357;
    }

    /* renamed from: getLambda$-498891274$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8417getLambda$498891274$app() {
        return f186lambda$498891274;
    }

    /* renamed from: getLambda$-529668433$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8418getLambda$529668433$app() {
        return f187lambda$529668433;
    }

    /* renamed from: getLambda$-753280681$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8419getLambda$753280681$app() {
        return f188lambda$753280681;
    }

    /* renamed from: getLambda$-944995250$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8420getLambda$944995250$app() {
        return f189lambda$944995250;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1131638835$app() {
        return lambda$1131638835;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1253630444$app() {
        return lambda$1253630444;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$300985201$app() {
        return lambda$300985201;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$732953596$app() {
        return lambda$732953596;
    }

    static final Unit lambda_732953596$lambda$0(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C123@6019L50:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(732953596, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$732953596.<anonymous> (UsageScreen.kt:123)");
            }
            TextKt.m3063TextNvy7gAk("去授权", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1253630444$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C172@8034L53:UsageScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1253630444, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$1253630444.<anonymous> (UsageScreen.kt:172)");
            }
            IconKt.m2511Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), "刷新", (Modifier) null, ColorKt.getPrimaryBlue(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__753280681$lambda$2(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C177@8146L30:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-753280681, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$-753280681.<anonymous> (UsageScreen.kt:177)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1146145357$lambda$5(LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function02;
        long m5086copywmQWz5c;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C181@8253L623:UsageScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1146145357, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$-1146145357.<anonymous> (UsageScreen.kt:181)");
            }
            Modifier m814paddingqDBjuR0$default = PaddingKt.m814paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(80), 0.0f, 0.0f, 13, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m814paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart($composer, 825319110, "C182@8362L496:UsageScreen.kt#8u1chu");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function02 = constructor2;
                $composer.createNode(function02);
            } else {
                function02 = constructor2;
                $composer.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer);
            Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1440175289, "C183@8447L89,184@8561L30,185@8616L55,186@8696L29,187@8750L86:UsageScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(BarChartKt.getBarChart(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(48)), ColorKt.getTextSecondary(), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer, 6);
            TextKt.m3063TextNvy7gAk("暂无使用数据", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer, 6);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r51, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r51) : 0.6f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r51) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r51) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("使用应用一段时间后这里将显示统计数据", null, m5086copywmQWz5c, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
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

    static final Unit lambda_1131638835$lambda$6(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C201@9409L30:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1131638835, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$1131638835.<anonymous> (UsageScreen.kt:201)");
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

    static final Unit lambda_300985201$lambda$7(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C212@9855L30:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(300985201, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$300985201.<anonymous> (UsageScreen.kt:212)");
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

    static final Unit lambda__529668433$lambda$8(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C223@10289L30:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-529668433, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$-529668433.<anonymous> (UsageScreen.kt:223)");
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

    static final Unit lambda__944995250$lambda$9(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C227@10383L85,228@10485L29:UsageScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-944995250, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$-944995250.<anonymous> (UsageScreen.kt:227)");
            }
            TextKt.m3063TextNvy7gAk("应用详情", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__498891274$lambda$10(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C243@10939L30:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-498891274, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$UsageScreenKt.lambda$-498891274.<anonymous> (UsageScreen.kt:243)");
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
}

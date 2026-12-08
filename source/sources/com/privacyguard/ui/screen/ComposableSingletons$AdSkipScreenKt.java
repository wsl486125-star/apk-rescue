package com.privacyguard.ui.screen;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BlockKt;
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
import androidx.compose.ui.draw.ClipKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdSkipScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$AdSkipScreenKt {
    public static final ComposableSingletons$AdSkipScreenKt INSTANCE = new ComposableSingletons$AdSkipScreenKt();

    /* renamed from: lambda$-691713241, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f156lambda$691713241 = ComposableLambdaKt.composableLambdaInstance(-691713241, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda__691713241$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1894986145, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f154lambda$1894986145 = ComposableLambdaKt.composableLambdaInstance(-1894986145, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda__1894986145$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1804925855, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f153lambda$1804925855 = ComposableLambdaKt.composableLambdaInstance(-1804925855, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda__1804925855$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$387587938 = ComposableLambdaKt.composableLambdaInstance(387587938, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda_387587938$lambda$3((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$161786242 = ComposableLambdaKt.composableLambdaInstance(161786242, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda_161786242$lambda$6((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1714865565, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f152lambda$1714865565 = ComposableLambdaKt.composableLambdaInstance(-1714865565, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda__1714865565$lambda$7((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-604810490, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f155lambda$604810490 = ComposableLambdaKt.composableLambdaInstance(-604810490, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AdSkipScreenKt.lambda__604810490$lambda$8((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1714865565$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8383getLambda$1714865565$app() {
        return f152lambda$1714865565;
    }

    /* renamed from: getLambda$-1804925855$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8384getLambda$1804925855$app() {
        return f153lambda$1804925855;
    }

    /* renamed from: getLambda$-1894986145$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8385getLambda$1894986145$app() {
        return f154lambda$1894986145;
    }

    /* renamed from: getLambda$-604810490$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8386getLambda$604810490$app() {
        return f155lambda$604810490;
    }

    /* renamed from: getLambda$-691713241$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8387getLambda$691713241$app() {
        return f156lambda$691713241;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$161786242$app() {
        return lambda$161786242;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$387587938$app() {
        return lambda$387587938;
    }

    static final Unit lambda__691713241$lambda$0(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C70@3014L29:AdSkipScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-691713241, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$-691713241.<anonymous> (AdSkipScreen.kt:70)");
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

    static final Unit lambda__1894986145$lambda$1(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C83@3380L30:AdSkipScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1894986145, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$-1894986145.<anonymous> (AdSkipScreen.kt:83)");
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

    static final Unit lambda__1804925855$lambda$2(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C108@4232L30:AdSkipScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1804925855, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$-1804925855.<anonymous> (AdSkipScreen.kt:108)");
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

    static final Unit lambda_387587938$lambda$3(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C112@4311L165,118@4489L30:AdSkipScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(387587938, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$387587938.<anonymous> (AdSkipScreen.kt:112)");
            }
            TextKt.m3063TextNvy7gAk("最近跳过记录", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_161786242$lambda$6(LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function02;
        long m5086copywmQWz5c;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C123@4606L1062:AdSkipScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(161786242, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$161786242.<anonymous> (AdSkipScreen.kt:123)");
            }
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(32));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -344985326, "C131@4937L713:AdSkipScreen.kt#8u1chu");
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
            ComposerKt.sourceInformationMarkerStart($composer, -591929881, "C132@5022L196,137@5243L30,138@5298L55,139@5378L29,140@5432L196:AdSkipScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(BlockKt.getBlock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(40)), ColorKt.getTextSecondary(), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer, 6);
            TextKt.m3063TextNvy7gAk("暂无跳过记录", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer, 6);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r51, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r51) : 0.6f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r51) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r51) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("开启无障碍服务后，将自动跳过开屏广告", null, m5086copywmQWz5c, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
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

    static final Unit lambda__1714865565$lambda$7(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C154@5858L30:AdSkipScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1714865565, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$-1714865565.<anonymous> (AdSkipScreen.kt:154)");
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

    static final Unit lambda__604810490$lambda$8(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C204@7683L50:AdSkipScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-604810490, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AdSkipScreenKt.lambda$-604810490.<anonymous> (AdSkipScreen.kt:204)");
            }
            TextKt.m3063TextNvy7gAk("去开启", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

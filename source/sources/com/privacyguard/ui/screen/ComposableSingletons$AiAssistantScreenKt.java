package com.privacyguard.ui.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteSweepKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.filled.SmartToyKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.ui.component.ChatBubbleKt;
import com.privacyguard.ui.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAssistantScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ComposableSingletons$AiAssistantScreenKt {
    public static final ComposableSingletons$AiAssistantScreenKt INSTANCE = new ComposableSingletons$AiAssistantScreenKt();

    /* renamed from: lambda$-377885908, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f159lambda$377885908 = ComposableLambdaKt.composableLambdaInstance(-377885908, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda__377885908$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1161331797 = ComposableLambdaKt.composableLambdaInstance(1161331797, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_1161331797$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$337336090 = ComposableLambdaKt.composableLambdaInstance(337336090, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_337336090$lambda$4((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-982043095, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f160lambda$982043095 = ComposableLambdaKt.composableLambdaInstance(-982043095, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda__982043095$lambda$5((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1550003726 = ComposableLambdaKt.composableLambdaInstance(1550003726, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_1550003726$lambda$6((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1797925684, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f158lambda$1797925684 = ComposableLambdaKt.composableLambdaInstance(-1797925684, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AiAssistantScreenKt.lambda__1797925684$lambda$7((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-166512345, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f157lambda$166512345 = ComposableLambdaKt.composableLambdaInstance(-166512345, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda__166512345$lambda$8((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$735441847 = ComposableLambdaKt.composableLambdaInstance(735441847, false, new Function2() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_735441847$lambda$9((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1999502771 = ComposableLambdaKt.composableLambdaInstance(1999502771, false, new Function3() { // from class: com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_1999502771$lambda$10((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-166512345$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8388getLambda$166512345$app() {
        return f157lambda$166512345;
    }

    /* renamed from: getLambda$-1797925684$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8389getLambda$1797925684$app() {
        return f158lambda$1797925684;
    }

    /* renamed from: getLambda$-377885908$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8390getLambda$377885908$app() {
        return f159lambda$377885908;
    }

    /* renamed from: getLambda$-982043095$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8391getLambda$982043095$app() {
        return f160lambda$982043095;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1161331797$app() {
        return lambda$1161331797;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1550003726$app() {
        return lambda$1550003726;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1999502771$app() {
        return lambda$1999502771;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$337336090$app() {
        return lambda$337336090;
    }

    public final Function2<Composer, Integer, Unit> getLambda$735441847$app() {
        return lambda$735441847;
    }

    static final Unit lambda__377885908$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C119@5481L61:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377885908, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$-377885908.<anonymous> (AiAssistantScreen.kt:119)");
            }
            IconKt.m2511Iconww6aTOc(DeleteSweepKt.getDeleteSweep(Icons.INSTANCE.getDefault()), "清空对话", (Modifier) null, ColorKt.getTextSecondary(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1161331797$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C122@5644L63:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1161331797, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$1161331797.<anonymous> (AiAssistantScreen.kt:122)");
            }
            IconKt.m2511Iconww6aTOc(SettingsKt.getSettings(Icons.INSTANCE.getDefault()), "设置API Key", (Modifier) null, ColorKt.getTextSecondary(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_337336090$lambda$4(LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Brush m5048linearGradientmHitzGk;
        Function0 function02;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C153@6741L794:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(337336090, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$337336090.<anonymous> (AiAssistantScreen.kt:153)");
            }
            Modifier m814paddingqDBjuR0$default = PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7896constructorimpl(40), Dp.m7896constructorimpl(4), 0.0f, Dp.m7896constructorimpl(4), 4, null);
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m814paddingqDBjuR0$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1438712939, "C157@6963L443,164@7435L28,165@7492L17:AiAssistantScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(32)), RoundedCornerShapeKt.getCircleShape());
            m5048linearGradientmHitzGk = Brush.INSTANCE.m5048linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(ColorKt.getMonitorPurple()), Color.m5078boximpl(ColorKt.getPrimaryBlue())}), (r14 & 2) != 0 ? Offset.INSTANCE.m4859getZeroF1C5BW0() : 0L, (r14 & 4) != 0 ? Offset.INSTANCE.m4857getInfiniteF1C5BW0() : 0L, (r14 & 8) != 0 ? TileMode.INSTANCE.m5483getClamp3opZhB0() : 0);
            Modifier background$default = BackgroundKt.background$default(clip, m5048linearGradientmHitzGk, null, 0.0f, 6, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer, background$default);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4366setimpl(m4358constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 268448604, "C162@7289L87:AiAssistantScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(SmartToyKt.getSmartToy(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), ColorKt.getTextPrimary(), $composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            ChatBubbleKt.TypingIndicator($composer, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__982043095$lambda$5(Composer $composer, int $changed) {
        long m5086copywmQWz5c;
        ComposerKt.sourceInformation($composer, "C290@11929L58:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982043095, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$-982043095.<anonymous> (AiAssistantScreen.kt:290)");
            }
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r5, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r5) : 0.5f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r5) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r5) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("问问守护者...", null, m5086copywmQWz5c, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__166512345$lambda$8(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C335@13980L57:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-166512345, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$-166512345.<anonymous> (AiAssistantScreen.kt:335)");
            }
            TextKt.m3063TextNvy7gAk("设置 DeepSeek API Key", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1572870, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_735441847$lambda$9(Composer $composer, int $changed) {
        long m5086copywmQWz5c;
        ComposerKt.sourceInformation($composer, "C344@14427L60:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(735441847, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$735441847.<anonymous> (AiAssistantScreen.kt:344)");
            }
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r5, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r5) : 0.5f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r5) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r5) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("请输入API Key", null, m5086copywmQWz5c, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1999502771$lambda$10(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C371@15910L58:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1999502771, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$1999502771.<anonymous> (AiAssistantScreen.kt:371)");
            }
            TextKt.m3063TextNvy7gAk("获取API Key →", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1797925684$lambda$7(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C376@16084L33:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1797925684, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$-1797925684.<anonymous> (AiAssistantScreen.kt:376)");
            }
            TextKt.m3063TextNvy7gAk("取消", null, ColorKt.getTextSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1550003726$lambda$6(RowScope TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C379@16221L31:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1550003726, $changed, -1, "com.privacyguard.ui.screen.ComposableSingletons$AiAssistantScreenKt.lambda$1550003726.<anonymous> (AiAssistantScreen.kt:379)");
            }
            TextKt.m3063TextNvy7gAk("确认", null, ColorKt.getPrimaryBlue(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

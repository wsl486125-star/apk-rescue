package com.privacyguard.ui.screen;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BlockKt;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.data.model.AdSkipLog;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.AdSkipViewModel;
import com.privacyguard.util.TimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdSkipScreen.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$X\u008a\u0084\u0002"}, d2 = {"AdSkipScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/AdSkipViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/AdSkipViewModel;Landroidx/compose/runtime/Composer;II)V", "ServiceStatusCard", "isEnabled", "", "onOpenSettings", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SkipStatCard", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", "value", "label", "SkipStatCard-T042LqI", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "SkipLogItem", "log", "Lcom/privacyguard/data/model/AdSkipLog;", "(Lcom/privacyguard/data/model/AdSkipLog;Landroidx/compose/runtime/Composer;I)V", "app", "isServiceEnabled", "monthSkipCount", "totalTimeSaved", "recentSkipLogs", ""}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class AdSkipScreenKt {
    static final Unit AdSkipScreen$lambda$17(Function1 function1, Function1 function12, AdSkipViewModel adSkipViewModel, int i, int i2, Composer composer, int i3) {
        AdSkipScreen(function1, function12, adSkipViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ServiceStatusCard$lambda$21(boolean z, Function0 function0, int i, Composer composer, int i2) {
        ServiceStatusCard(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SkipLogItem$lambda$28(AdSkipLog adSkipLog, int i, Composer composer, int i2) {
        SkipLogItem(adSkipLog, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SkipStatCard_T042LqI$lambda$24(Modifier modifier, ImageVector imageVector, long j, String str, String str2, int i, int i2, Composer composer, int i3) {
        m8380SkipStatCardT042LqI(modifier, imageVector, j, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AdSkipScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AdSkipScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r23, com.privacyguard.ui.viewmodel.AdSkipViewModel r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.AdSkipScreenKt.AdSkipScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.AdSkipViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean AdSkipScreen$lambda$4(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final int AdSkipScreen$lambda$5(State<Integer> state) {
        return ((Number) state.getValue()).intValue();
    }

    private static final int AdSkipScreen$lambda$6(State<Integer> state) {
        return ((Number) state.getValue()).intValue();
    }

    private static final List<AdSkipLog> AdSkipScreen$lambda$7(State<? extends List<AdSkipLog>> state) {
        return (List) state.getValue();
    }

    static final Unit AdSkipScreen$lambda$16$lambda$15(final Context $context, final State $isServiceEnabled$delegate, final State $monthSkipCount$delegate, final State $totalTimeSaved$delegate, State $recentSkipLogs$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.m8387getLambda$691713241$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(207467358, true, new Function3() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AdSkipScreenKt.AdSkipScreen$lambda$16$lambda$15$lambda$10($context, $isServiceEnabled$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.m8385getLambda$1894986145$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(297527648, true, new Function3() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AdSkipScreenKt.AdSkipScreen$lambda$16$lambda$15$lambda$12(State.this, $totalTimeSaved$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.m8384getLambda$1804925855$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.getLambda$387587938$app(), 3, null);
        if (AdSkipScreen$lambda$7($recentSkipLogs$delegate).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.getLambda$161786242$app(), 3, null);
        } else {
            final List AdSkipScreen$lambda$7 = AdSkipScreen$lambda$7($recentSkipLogs$delegate);
            final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AdSkipScreenKt.AdSkipScreen$lambda$16$lambda$15$lambda$13((AdSkipLog) obj);
                }
            };
            final Function1 function12 = new Function1() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$AdSkipScreen$lambda$16$lambda$15$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((AdSkipLog) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(AdSkipLog adSkipLog) {
                    return null;
                }
            };
            LazyColumn.items(AdSkipScreen$lambda$7.size(), new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$AdSkipScreen$lambda$16$lambda$15$$inlined$items$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(AdSkipScreen$lambda$7.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$AdSkipScreen$lambda$16$lambda$15$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(AdSkipScreen$lambda$7.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$AdSkipScreen$lambda$16$lambda$15$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    AdSkipLog adSkipLog = (AdSkipLog) AdSkipScreen$lambda$7.get(it);
                    $composer.startReplaceGroup(-1258812692);
                    ComposerKt.sourceInformation($composer, "CN(log)*150@5801L16:AdSkipScreen.kt#8u1chu");
                    AdSkipScreenKt.SkipLogItem(adSkipLog, $composer, (($dirty & 14) >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.m8383getLambda$1714865565$app(), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit AdSkipScreen$lambda$16$lambda$15$lambda$10(final Context $context, State $isServiceEnabled$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C76@3190L149,74@3092L261:AdSkipScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(207467358, $changed, -1, "com.privacyguard.ui.screen.AdSkipScreen.<anonymous>.<anonymous>.<anonymous> (AdSkipScreen.kt:74)");
            }
            boolean AdSkipScreen$lambda$4 = AdSkipScreen$lambda$4($isServiceEnabled$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1807639155, "CC(remember):AdSkipScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($context);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdSkipScreenKt.AdSkipScreen$lambda$16$lambda$15$lambda$10$lambda$9$lambda$8($context);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ServiceStatusCard(AdSkipScreen$lambda$4, (Function0) rememberedValue, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AdSkipScreen$lambda$16$lambda$15$lambda$10$lambda$9$lambda$8(Context $context) {
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit AdSkipScreen$lambda$16$lambda$15$lambda$12(State $monthSkipCount$delegate, State $totalTimeSaved$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C87@3457L748:AdSkipScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(297527648, $changed, -1, "com.privacyguard.ui.screen.AdSkipScreen.<anonymous>.<anonymous>.<anonymous> (AdSkipScreen.kt:87)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal m680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(Dp.m7896constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m680spacedBy0680j_4, Alignment.INSTANCE.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, fillMaxWidth$default);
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
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((54 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1093690718, "C91@3614L264,98@3895L296:AdSkipScreen.kt#8u1chu");
            m8380SkipStatCardT042LqI(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), BlockKt.getBlock(Icons.INSTANCE.getDefault()), ColorKt.getWarningOrange(), String.valueOf(AdSkipScreen$lambda$5($monthSkipCount$delegate)), "本月跳过次数", $composer, 24960, 0);
            m8380SkipStatCardT042LqI(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), ColorKt.getSafeGreen(), TimeFormatter.INSTANCE.formatSeconds(AdSkipScreen$lambda$6($totalTimeSaved$delegate)), "累计节省时间", $composer, 24960, 0);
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

    static final Object AdSkipScreen$lambda$16$lambda$15$lambda$13(AdSkipLog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "skip_" + it.getId() + "_" + it.getSkipTime();
    }

    public static final void ServiceStatusCard(final boolean isEnabled, Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        List listOf;
        Function0 function02;
        Function0 function03;
        Function0 function04;
        Composer composer;
        Composer composer2;
        Composer composer3;
        Composer composer4;
        Composer composer5;
        Composer composer6;
        Composer composer7;
        Composer composer8;
        long m5086copywmQWz5c;
        long m5086copywmQWz5c2;
        long m5086copywmQWz5c3;
        final Function0<Unit> onOpenSettings = function0;
        Intrinsics.checkNotNullParameter(onOpenSettings, "onOpenSettings");
        Composer $composer3 = $composer.startRestartGroup(103495917);
        ComposerKt.sourceInformation($composer3, "C(ServiceStatusCard)N(isEnabled,onOpenSettings)166@6205L1821:AdSkipScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isEnabled) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpenSettings) ? 32 : 16;
        }
        if ($composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(103495917, $dirty, -1, "com.privacyguard.ui.screen.ServiceStatusCard (AdSkipScreen.kt:159)");
            }
            if (!isEnabled) {
                listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279900718L)), Color.m5078boximpl(ColorKt.getCardBackground()), Color.m5078boximpl(ColorKt.getCardBackground())});
            } else {
                m5086copywmQWz5c2 = Color.m5086copywmQWz5c(r16, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r16) : 0.25f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r16) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r16) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getSafeGreen()) : 0.0f);
                m5086copywmQWz5c3 = Color.m5086copywmQWz5c(r16, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r16) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r16) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r16) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getPrimaryBlue()) : 0.0f);
                listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(m5086copywmQWz5c2), Color.m5078boximpl(m5086copywmQWz5c3), Color.m5078boximpl(ColorKt.getCardBackground())});
            }
            List bgColors = listOf;
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(16))), Brush.Companion.m5043verticalGradient8A3gB4$default(Brush.INSTANCE, bgColors, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7896constructorimpl(20));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function02 = constructor;
                $composer3.createNode(function02);
            } else {
                function02 = constructor;
                $composer3.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            int $dirty2 = $dirty;
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -44508459, "C173@6413L1607:AdSkipScreen.kt#8u1chu");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function03 = constructor2;
                $composer3.createNode(function03);
            } else {
                function03 = constructor2;
                $composer3.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 609456062, "C174@6486L648,190@7148L29,191@7190L162:AdSkipScreen.kt#8u1chu");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier($composer3, modifier2);
            Function0 constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function04 = constructor3;
                $composer3.createNode(function04);
            } else {
                function04 = constructor3;
                $composer3.useNode();
            }
            Composer m4358constructorimpl3 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i9 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -12055198, "C175@6556L259,181@6832L29,182@6878L242:AdSkipScreen.kt#8u1chu");
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            IconKt.m2511Iconww6aTOc(isEnabled ? SecurityKt.getSecurity(filled) : WarningKt.getWarning(filled), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(28)), isEnabled ? ColorKt.getSafeGreen() : ColorKt.getWarningOrange(), $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer3, 6);
            TextKt.m3063TextNvy7gAk(isEnabled ? "广告拦截保护中" : "服务未开启", null, isEnabled ? ColorKt.getSafeGreen() : ColorKt.getWarningOrange(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597440, 0, 262058);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer3, 6);
            TextKt.m3063TextNvy7gAk(isEnabled ? "正在自动跳过开屏广告" : "需开启无障碍服务才能使用广告跳过功能", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            Composer composer9 = $composer3;
            if (!isEnabled) {
                composer9.startReplaceGroup(610317117);
                ComposerKt.sourceInformation(composer9, "198@7400L30,201@7545L42,199@7447L304,207@7769L30,208@7816L180");
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), composer9, 6);
                composer = $composer3;
                composer2 = $composer3;
                composer3 = $composer3;
                $composer2 = $composer3;
                composer4 = $composer3;
                composer5 = $composer3;
                composer6 = $composer3;
                composer7 = $composer3;
                composer8 = $composer3;
                onOpenSettings = function0;
                ButtonKt.Button(onOpenSettings, null, false, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10)), ButtonDefaults.INSTANCE.m2115buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), 0L, 0L, 0L, composer9, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$AdSkipScreenKt.INSTANCE.m8386getLambda$604810490$app(), composer9, (($dirty2 >> 3) & 14) | 805306368, 486);
                composer9 = composer9;
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), composer9, 6);
                m5086copywmQWz5c = Color.m5086copywmQWz5c(r6, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r6) : 0.7f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r6) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r6) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
                TextKt.m3063TextNvy7gAk("前往 设置 → 无障碍 → 已安装的应用 → 隐私防护管家 → 开启", null, m5086copywmQWz5c, null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer9, 24966, 0, 262122);
            } else {
                composer = $composer3;
                composer2 = $composer3;
                composer3 = $composer3;
                onOpenSettings = function0;
                $composer2 = $composer3;
                composer4 = $composer3;
                composer5 = $composer3;
                composer6 = $composer3;
                composer7 = $composer3;
                composer8 = $composer3;
                composer9.startReplaceGroup(602973713);
            }
            composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdSkipScreenKt.ServiceStatusCard$lambda$21(isEnabled, onOpenSettings, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: SkipStatCard-T042LqI, reason: not valid java name */
    public static final void m8380SkipStatCardT042LqI(Modifier modifier, final ImageVector icon, final long iconColor, final String value, final String label, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long j;
        Composer $composer2;
        final Modifier modifier3;
        Modifier.Companion modifier4;
        Function0 function0;
        long m5086copywmQWz5c;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer3 = $composer.startRestartGroup(-440441781);
        ComposerKt.sourceInformation($composer3, "C(SkipStatCard)N(modifier,icon,iconColor:c#ui.graphics.Color,value,label)226@8221L708:AdSkipScreen.kt#8u1chu");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(icon) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            j = iconColor;
            $dirty |= $composer3.changed(j) ? 256 : 128;
        } else {
            j = iconColor;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(value) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(label) ? 16384 : 8192;
        }
        if ($composer3.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (i2 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-440441781, $dirty, -1, "com.privacyguard.ui.screen.SkipStatCard (AdSkipScreen.kt:225)");
            }
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(modifier4, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            int $dirty2 = $dirty;
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1727924203, "C232@8386L310,241@8705L30,242@8744L80,243@8833L29,244@8871L52:AdSkipScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(40)), RoundedCornerShapeKt.getCircleShape());
            m5086copywmQWz5c = Color.m5086copywmQWz5c(j, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(j) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(j) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(j) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(j) : 0.0f);
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(clip, m5086copywmQWz5c, null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m256backgroundbw27NRU$default);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
            Modifier modifier5 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2127147087, "C239@8619L67:AdSkipScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(icon, (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(22)), iconColor, $composer3, (($dirty2 >> 3) & 14) | 432 | (($dirty2 << 3) & 7168), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer3, 6);
            $composer2 = $composer3;
            TextKt.m3063TextNvy7gAk(value, null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, (($dirty2 >> 9) & 14) | 1597824, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(2)), $composer3, 6);
            TextKt.m3063TextNvy7gAk(label, null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, (($dirty2 >> 12) & 14) | 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdSkipScreenKt.SkipStatCard_T042LqI$lambda$24(Modifier.this, icon, iconColor, value, label, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SkipLogItem(final AdSkipLog log, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 function0;
        long m5086copywmQWz5c;
        Function0 function02;
        Function0 function03;
        Intrinsics.checkNotNullParameter(log, "log");
        Composer $composer3 = $composer.startRestartGroup(907726430);
        ComposerKt.sourceInformation($composer3, "C(SkipLogItem)N(log)250@8983L1063:AdSkipScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(log) ? 4 : 2;
        }
        if (!$composer3.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(907726430, $dirty, -1, "com.privacyguard.ui.screen.SkipLogItem (AdSkipScreen.kt:249)");
            }
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(3), 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -439645276, "C259@9267L333,268@9609L29,269@9647L249,273@9905L135:AdSkipScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), RoundedCornerShapeKt.getCircleShape());
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r36, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r36) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r36) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r36) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getWarningOrange()) : 0.0f);
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(clip, m5086copywmQWz5c, null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m256backgroundbw27NRU$default);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function02 = constructor2;
                $composer3.createNode(function02);
            } else {
                function02 = constructor2;
                $composer3.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 893787513, "C266@9504L86:AdSkipScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(BlockKt.getBlock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), ColorKt.getWarningOrange(), $composer3, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer3, 6);
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier($composer3, weight$default);
            Function0 constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function03 = constructor3;
                $composer3.createNode(function03);
            } else {
                function03 = constructor3;
                $composer3.useNode();
            }
            Composer m4358constructorimpl3 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -454645243, "C270@9700L88,271@9801L85:AdSkipScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(log.getAppName(), null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
            TextKt.m3063TextNvy7gAk("跳过了开屏广告 · 节省" + log.getTimeSavedSeconds() + "秒", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m3063TextNvy7gAk(TimeFormatter.INSTANCE.formatRelative(log.getSkipTime()), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.AdSkipScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdSkipScreenKt.SkipLogItem$lambda$28(AdSkipLog.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

package com.privacyguard.ui.screen;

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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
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
import com.privacyguard.data.model.OperationLog;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.LogViewModel;
import com.privacyguard.ui.viewmodel.ScanViewModel;
import com.privacyguard.util.TimeFormatter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogScreen.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u001aM\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\u001c\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"LogScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/LogViewModel;", "scanViewModel", "Lcom/privacyguard/ui/viewmodel/ScanViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/LogViewModel;Lcom/privacyguard/ui/viewmodel/ScanViewModel;Landroidx/compose/runtime/Composer;II)V", "LogTimelineItem", "log", "Lcom/privacyguard/data/model/OperationLog;", "(Lcom/privacyguard/data/model/OperationLog;Landroidx/compose/runtime/Composer;I)V", "app", "groupedLogs", "", "", "isDemoMode", "", "showClearDialog"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class LogScreenKt {
    static final Unit LogScreen$lambda$33(Function1 function1, Function1 function12, LogViewModel logViewModel, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        LogScreen(function1, function12, logViewModel, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LogTimelineItem$lambda$39(OperationLog operationLog, int i, Composer composer, int i2) {
        LogTimelineItem(operationLog, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0799, code lost:
    
        if (r9 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LogScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r158, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r159, com.privacyguard.ui.viewmodel.LogViewModel r160, com.privacyguard.ui.viewmodel.ScanViewModel r161, androidx.compose.runtime.Composer r162, final int r163, final int r164) {
        /*
            Method dump skipped, instructions count: 3228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.LogScreenKt.LogScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.LogViewModel, com.privacyguard.ui.viewmodel.ScanViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final Map<String, List<OperationLog>> LogScreen$lambda$4(State<? extends Map<String, ? extends List<OperationLog>>> state) {
        return (Map) state.getValue();
    }

    private static final boolean LogScreen$lambda$5(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean LogScreen$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LogScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit LogScreen$lambda$10$lambda$9(MutableState $showClearDialog$delegate) {
        LogScreen$lambda$8($showClearDialog$delegate, false);
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$13(final LogViewModel $viewModel, final MutableState $showClearDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C67@2962L108,67@2941L166:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-875864414, $changed, -1, "com.privacyguard.ui.screen.LogScreen.<anonymous> (LogScreen.kt:67)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 107889518, "CC(remember):LogScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.LogScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogScreenKt.LogScreen$lambda$13$lambda$12$lambda$11(LogViewModel.this, $showClearDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LogScreenKt.INSTANCE.getLambda$1129366367$app(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$13$lambda$12$lambda$11(LogViewModel $viewModel, MutableState $showClearDialog$delegate) {
        $viewModel.clearAllLogs();
        LogScreen$lambda$8($showClearDialog$delegate, false);
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$16(final MutableState $showClearDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C73@3190L27,73@3169L123:LogScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-449309916, $changed, -1, "com.privacyguard.ui.screen.LogScreen.<anonymous> (LogScreen.kt:73)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 2004868895, "CC(remember):LogScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.LogScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogScreenKt.LogScreen$lambda$16$lambda$15$lambda$14(MutableState.this);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LogScreenKt.INSTANCE.getLambda$1555920865$app(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$16$lambda$15$lambda$14(MutableState $showClearDialog$delegate) {
        LogScreen$lambda$8($showClearDialog$delegate, false);
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$32$lambda$19$lambda$18$lambda$17(MutableState $showClearDialog$delegate) {
        LogScreen$lambda$8($showClearDialog$delegate, true);
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$32$lambda$26$lambda$25(State $groupedLogs$delegate, LazyListScope $this$LazyColumn) {
        LazyListScope LazyColumn = $this$LazyColumn;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        Map LogScreen$lambda$4 = LogScreen$lambda$4($groupedLogs$delegate);
        for (Map.Entry entry : LogScreen$lambda$4.entrySet()) {
            final String key = entry.getKey();
            final List<OperationLog> value = entry.getValue();
            LazyListScope.item$default(LazyColumn, "header_" + key, null, ComposableLambdaKt.composableLambdaInstance(-128105333, true, new Function3() { // from class: com.privacyguard.ui.screen.LogScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LogScreenKt.LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$lambda$21(key, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
            final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.LogScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LogScreenKt.LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$lambda$22((OperationLog) obj);
                }
            };
            final Function1 function12 = new Function1() { // from class: com.privacyguard.ui.screen.LogScreenKt$LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((OperationLog) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(OperationLog operationLog) {
                    return null;
                }
            };
            $this$LazyColumn.items(value.size(), new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.LogScreenKt$LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$$inlined$items$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(value.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.LogScreenKt$LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(value.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.LogScreenKt$LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$$inlined$items$default$4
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
                    OperationLog operationLog = (OperationLog) value.get(it);
                    $composer.startReplaceGroup(-1997983149);
                    ComposerKt.sourceInformation($composer, "CN(log)*105@4528L20:LogScreen.kt#8u1chu");
                    LogScreenKt.LogTimelineItem(operationLog, $composer, (($dirty & 14) >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyColumn = $this$LazyColumn;
            LogScreen$lambda$4 = LogScreen$lambda$4;
        }
        LazyListScope.item$default($this$LazyColumn, null, null, ComposableSingletons$LogScreenKt.INSTANCE.m8401getLambda$216299578$app(), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$lambda$21(String $dateLabel, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C101@4235L163:LogScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-128105333, $changed, -1, "com.privacyguard.ui.screen.LogScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogScreen.kt:101)");
            }
            TextKt.m3063TextNvy7gAk($dateLabel, PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7896constructorimpl(12), 1, null), ColorKt.getTextSecondary(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597872, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Object LogScreen$lambda$32$lambda$26$lambda$25$lambda$24$lambda$22(OperationLog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "log_" + it.getId() + "_" + it.getTimestamp();
    }

    static final Unit LogScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(ScanViewModel $scanViewModel, boolean it) {
        $scanViewModel.toggleDemoMode();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void LogTimelineItem(final OperationLog log, Composer $composer, final int $changed) {
        Composer $composer2;
        Pair pair;
        Function0 function0;
        Function0 function02;
        Function0 function03;
        long m5086copywmQWz5c;
        Function0 function04;
        Intrinsics.checkNotNullParameter(log, "log");
        Composer $composer3 = $composer.startRestartGroup(-105793431);
        ComposerKt.sourceInformation($composer3, "C(LogTimelineItem)N(log)154@6154L1285:LogScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(log) ? 4 : 2;
        }
        if ($composer3.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-105793431, $dirty, -1, "com.privacyguard.ui.screen.LogTimelineItem (LogScreen.kt:145)");
            }
            String operationType = log.getOperationType();
            switch (operationType.hashCode()) {
                case -1429525789:
                    if (operationType.equals("SKIP_AD")) {
                        pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getWarningOrange()), "广告跳过");
                        break;
                    }
                    pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), log.getOperationType());
                    break;
                case -812509619:
                    if (operationType.equals("PERM_CALL")) {
                        pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getMonitorPurple()), "权限调用");
                        break;
                    }
                    pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), log.getOperationType());
                    break;
                case 2539133:
                    if (operationType.equals("SCAN")) {
                        pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getPrimaryBlue()), "扫描");
                        break;
                    }
                    pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), log.getOperationType());
                    break;
                case 2634405:
                    if (operationType.equals("VIEW")) {
                        pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), "查看");
                        break;
                    }
                    pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), log.getOperationType());
                    break;
                default:
                    pair = TuplesKt.to(Color.m5078boximpl(ColorKt.getTextSecondary()), log.getOperationType());
                    break;
            }
            long dotColor = ((Color) pair.component1()).m5098unboximpl();
            String typeLabel = (String) pair.component2();
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(4), 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m812paddingVpY3zN4$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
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
            $composer2 = $composer3;
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((6 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1344420886, "C155@6229L260,159@6498L29,160@6536L897:LogScreen.kt#8u1chu");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier m861width3ABfNKs = SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(32));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m861width3ABfNKs);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1691401701, "C156@6336L64,157@6413L66:LogScreen.kt#8u1chu");
            BoxKt.Box(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), RoundedCornerShapeKt.getCircleShape()), dotColor, null, 2, null), $composer3, 0);
            BoxKt.Box(BackgroundKt.m256backgroundbw27NRU$default(SizeKt.m842height3ABfNKs(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(1)), Dp.m7896constructorimpl(60)), ColorKt.getCardBackground(), null, 2, null), $composer3, 6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer3, 6);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor3);
            } else {
                $composer3.useNode();
            }
            Composer m4358constructorimpl3 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -394524439, "C163@6685L307,167@7005L29,168@7047L57,169@7117L29,170@7159L264:LogScreen.kt#8u1chu");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier($composer3, fillMaxWidth$default);
            Function0 constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function03 = constructor4;
                $composer3.createNode(function03);
            } else {
                function03 = constructor4;
                $composer3.useNode();
            }
            Composer m4358constructorimpl4 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i12 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1784980305, "C164@6786L88,165@6891L87:LogScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(log.getAppName(), null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
            TextKt.m3063TextNvy7gAk(TimeFormatter.INSTANCE.formatShort(log.getTimestamp()), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer3, 6);
            TextKt.m3063TextNvy7gAk(log.getDetail(), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer3, 6);
            Modifier clip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(4)));
            m5086copywmQWz5c = Color.m5086copywmQWz5c(dotColor, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(dotColor) : 0.12f, (r12 & 2) != 0 ? Color.m5094getRedimpl(dotColor) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(dotColor) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(dotColor) : 0.0f);
            Modifier m811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(BackgroundKt.m256backgroundbw27NRU$default(clip, m5086copywmQWz5c, null, 2, null), Dp.m7896constructorimpl(6), Dp.m7896constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier($composer3, m811paddingVpY3zN4);
            Function0 constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function04 = constructor5;
                $composer3.createNode(function04);
            } else {
                function04 = constructor5;
                $composer3.useNode();
            }
            Composer m4358constructorimpl5 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl5, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 234587966, "C174@7358L51:LogScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(typeLabel, null, dotColor, null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24576, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.LogScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogScreenKt.LogTimelineItem$lambda$39(OperationLog.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

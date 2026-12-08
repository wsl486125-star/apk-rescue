package com.privacyguard.ui.screen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.privacyguard.data.model.AppUsageStat;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.UsageViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: UsageScreen.kt */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a/\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0003¢\u0006\u0002\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001a\u001a!\u0010\u001b\u001a\u00020\u00012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u001dH\u0003¢\u0006\u0002\u0010\u001e\u001a3\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010&H\u0003¢\u0006\u0002\u0010'\u001a\u001d\u0010(\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010)\u001a\u001b\u0010*\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0003¢\u0006\u0002\u0010\u0017\u001a\u0010\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0016H\u0002\u001a\u0010\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0016H\u0002\u001a\u0010\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0016H\u0002¨\u00061²\u0006\n\u00102\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020#X\u008a\u0084\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020!0\u0015X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"UsageScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/UsageViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/UsageViewModel;Landroidx/compose/runtime/Composer;II)V", "OverviewCard", "modifier", "Landroidx/compose/ui/Modifier;", "label", "value", "color", "Landroidx/compose/ui/graphics/Color;", "OverviewCard-Bx497Mc", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "HourlyDistributionChart", "data", "", "", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "hourColor", "hour", "(I)J", "DailyTrendChart", "dailyData", "", "(Ljava/util/Map;Landroidx/compose/runtime/Composer;I)V", "AppUsageItem", "stat", "Lcom/privacyguard/data/model/AppUsageStat;", "isExpanded", "", "rank", "onClick", "Lkotlin/Function0;", "(Lcom/privacyguard/data/model/AppUsageStat;ZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DetailRow", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "AppHourlyMiniBar", "formatDuration", "ms", "formatBytes", "bytes", "formatDate", "epochMs", "app", "hasPermission", "isLoading", "allAppsStats", "expandedIndex"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class UsageScreenKt {
    static final Unit AppHourlyMiniBar$lambda$88(List list, int i, Composer composer, int i2) {
        AppHourlyMiniBar(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AppUsageItem$lambda$82(AppUsageStat appUsageStat, boolean z, int i, Function0 function0, int i2, Composer composer, int i3) {
        AppUsageItem(appUsageStat, z, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit DailyTrendChart$lambda$72(Map map, int i, Composer composer, int i2) {
        DailyTrendChart(map, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DetailRow$lambda$84(String str, String str2, int i, Composer composer, int i2) {
        DetailRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit HourlyDistributionChart$lambda$59(List list, int i, Composer composer, int i2) {
        HourlyDistributionChart(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit OverviewCard_Bx497Mc$lambda$50(Modifier modifier, String str, String str2, long j, int i, Composer composer, int i2) {
        m8423OverviewCardBx497Mc(modifier, str, str2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$18(Function1 function1, Function1 function12, UsageViewModel usageViewModel, int i, int i2, Composer composer, int i3) {
        UsageScreen(function1, function12, usageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$21(Function1 function1, Function1 function12, UsageViewModel usageViewModel, int i, int i2, Composer composer, int i3) {
        UsageScreen(function1, function12, usageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$48(Function1 function1, Function1 function12, UsageViewModel usageViewModel, int i, int i2, Composer composer, int i3) {
        UsageScreen(function1, function12, usageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0bae, code lost:
    
        if (r12 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0c63, code lost:
    
        if (r12 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x01d5, code lost:
    
        if (r11 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0e02  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0e55  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0e1c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UsageScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r104, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r105, com.privacyguard.ui.viewmodel.UsageViewModel r106, androidx.compose.runtime.Composer r107, final int r108, final int r109) {
        /*
            Method dump skipped, instructions count: 3708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.UsageScreenKt.UsageScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.UsageViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean UsageScreen$lambda$4(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean UsageScreen$lambda$5(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final List<AppUsageStat> UsageScreen$lambda$6(State<? extends List<AppUsageStat>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int UsageScreen$lambda$7(State<Integer> state) {
        return ((Number) state.getValue()).intValue();
    }

    static final DisposableEffectResult UsageScreen$lambda$11$lambda$10(final LifecycleOwner $lifecycleOwner, final UsageViewModel $viewModel, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                UsageScreenKt.UsageScreen$lambda$11$lambda$10$lambda$8(UsageViewModel.this, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.privacyguard.ui.screen.UsageScreenKt$UsageScreen$lambda$11$lambda$10$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                LifecycleOwner.this.getLifecycle().removeObserver(observer);
            }
        };
    }

    static final void UsageScreen$lambda$11$lambda$10$lambda$8(UsageViewModel $viewModel, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            $viewModel.checkPermission();
        }
    }

    static final Unit UsageScreen$lambda$17$lambda$16$lambda$15$lambda$14(Context $context) {
        $context.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$47$lambda$46(final UsageViewModel $viewModel, State $allAppsStats$delegate, final long $totalScreenTime, final int $totalLaunch, final long $totalTraffic, final List $aggregatedHourly, final Map $aggregatedDaily, final State $expandedIndex$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(776044078, true, new Function3() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return UsageScreenKt.UsageScreen$lambda$47$lambda$46$lambda$39(UsageViewModel.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8419getLambda$753280681$app(), 3, null);
        if (UsageScreen$lambda$6($allAppsStats$delegate).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8416getLambda$1146145357$app(), 3, null);
        } else {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-466596342, true, new Function3() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsageScreenKt.UsageScreen$lambda$47$lambda$46$lambda$41($totalScreenTime, $totalLaunch, $totalTraffic, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.getLambda$1131638835$app(), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(716312018, true, new Function3() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsageScreenKt.UsageScreen$lambda$47$lambda$46$lambda$42($aggregatedHourly, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.getLambda$300985201$app(), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-114341616, true, new Function3() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsageScreenKt.UsageScreen$lambda$47$lambda$46$lambda$43($aggregatedDaily, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8418getLambda$529668433$app(), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8420getLambda$944995250$app(), 3, null);
            final List UsageScreen$lambda$6 = UsageScreen$lambda$6($allAppsStats$delegate);
            LazyColumn.items(UsageScreen$lambda$6.size(), null, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.UsageScreenKt$UsageScreen$lambda$47$lambda$46$$inlined$itemsIndexed$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    UsageScreen$lambda$6.get(index);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.UsageScreenKt$UsageScreen$lambda$47$lambda$46$$inlined$itemsIndexed$default$3
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, final int it, Composer $composer, int $changed) {
                    int UsageScreen$lambda$7;
                    ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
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
                        ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    int i = ($dirty & 14) | ($dirty & 112);
                    AppUsageStat appUsageStat = (AppUsageStat) UsageScreen$lambda$6.get(it);
                    $composer.startReplaceGroup(1494553914);
                    ComposerKt.sourceInformation($composer, "CN(index,stat)*237@10801L33,233@10629L223,239@10869L29:UsageScreen.kt#8u1chu");
                    UsageScreen$lambda$7 = UsageScreenKt.UsageScreen$lambda$7($expandedIndex$delegate);
                    boolean z = UsageScreen$lambda$7 == it;
                    int i2 = it + 1;
                    ComposerKt.sourceInformationMarkerStart($composer, 602406013, "CC(remember):UsageScreen.kt#9igjgp");
                    boolean changedInstance = $composer.changedInstance($viewModel) | ((((i & 112) ^ 48) > 32 && $composer.changed(it)) || (i & 48) == 32);
                    Object rememberedValue = $composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        final UsageViewModel usageViewModel = $viewModel;
                        Object obj = (Function0) new Function0<Unit>() { // from class: com.privacyguard.ui.screen.UsageScreenKt$UsageScreen$9$1$5$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                UsageViewModel.this.toggleExpand(it);
                            }
                        };
                        $composer.updateRememberedValue(obj);
                        rememberedValue = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    UsageScreenKt.AppUsageItem(appUsageStat, z, i2, (Function0) rememberedValue, $composer, (i >> 6) & 14);
                    SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(6)), $composer, 6);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8417getLambda$498891274$app(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x01a9, code lost:
    
        if (r1 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit UsageScreen$lambda$47$lambda$46$lambda$39(final com.privacyguard.ui.viewmodel.UsageViewModel r55, androidx.compose.foundation.lazy.LazyItemScope r56, androidx.compose.runtime.Composer r57, int r58) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.UsageScreenKt.UsageScreen$lambda$47$lambda$46$lambda$39(com.privacyguard.ui.viewmodel.UsageViewModel, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit UsageScreen$lambda$47$lambda$46$lambda$39$lambda$38$lambda$37$lambda$36(UsageViewModel $viewModel) {
        $viewModel.requestRefresh();
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$47$lambda$46$lambda$41(long $totalScreenTime, int $totalLaunch, long $totalTraffic, LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C194@8966L408:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466596342, $changed, -1, "com.privacyguard.ui.screen.UsageScreen.<anonymous>.<anonymous>.<anonymous> (UsageScreen.kt:194)");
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
            ComposerKt.sourceInformationMarkerStart($composer, 1962250495, "C195@9070L88,196@9179L76,197@9276L80:UsageScreen.kt#8u1chu");
            m8423OverviewCardBx497Mc(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), "总屏幕时长", formatDuration($totalScreenTime), ColorKt.getPrimaryBlue(), $composer, 3120);
            m8423OverviewCardBx497Mc(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), "总启动次数", $totalLaunch + "次", ColorKt.getWarningOrange(), $composer, 3120);
            m8423OverviewCardBx497Mc(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), "总流量消耗", formatBytes($totalTraffic), ColorKt.getSafeGreen(), $composer, 3120);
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

    static final Unit UsageScreen$lambda$47$lambda$46$lambda$42(List $aggregatedHourly, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C205@9505L87,206@9609L29,207@9655L61,208@9733L29,209@9779L41:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(716312018, $changed, -1, "com.privacyguard.ui.screen.UsageScreen.<anonymous>.<anonymous>.<anonymous> (UsageScreen.kt:205)");
            }
            TextKt.m3063TextNvy7gAk("使用时段分布", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer, 6);
            TextKt.m3063TextNvy7gAk("近7天各时段累计使用时长", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            HourlyDistributionChart($aggregatedHourly, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit UsageScreen$lambda$47$lambda$46$lambda$43(Map $aggregatedDaily, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C216@9949L87,217@10053L29,218@10099L60,219@10176L29,220@10222L32:UsageScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-114341616, $changed, -1, "com.privacyguard.ui.screen.UsageScreen.<anonymous>.<anonymous>.<anonymous> (UsageScreen.kt:216)");
            }
            TextKt.m3063TextNvy7gAk("每日使用趋势", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer, 6);
            TextKt.m3063TextNvy7gAk("近7天每日前台使用时长", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            DailyTrendChart($aggregatedDaily, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: OverviewCard-Bx497Mc, reason: not valid java name */
    private static final void m8423OverviewCardBx497Mc(final Modifier modifier, final String label, final String value, final long color, Composer $composer, final int $changed) {
        String str;
        String str2;
        long j;
        Function0 function0;
        Composer $composer2 = $composer.startRestartGroup(2113377360);
        ComposerKt.sourceInformation($composer2, "C(OverviewCard)N(modifier,label,value,color:c#ui.graphics.Color)249@11088L443:UsageScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            str = label;
            $dirty |= $composer2.changed(str) ? 32 : 16;
        } else {
            str = label;
        }
        if (($changed & 384) == 0) {
            str2 = value;
            $dirty |= $composer2.changed(str2) ? 256 : 128;
        } else {
            str2 = value;
        }
        if (($changed & 3072) == 0) {
            j = color;
            $dirty |= $composer2.changed(j) ? 2048 : 1024;
        } else {
            j = color;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2113377360, $dirty, -1, "com.privacyguard.ui.screen.OverviewCard (UsageScreen.kt:248)");
            }
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(12));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1484794530, "C253@11274L122,254@11405L29,255@11443L82:UsageScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(str2, null, j, null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7807getEllipsisgIe3tQ8(), false, 1, 0, null, null, $composer2, (($dirty >> 6) & 14) | 1597440 | (($dirty >> 3) & 896), 24960, 241578);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer2, 6);
            TextKt.m3063TextNvy7gAk(str, null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, TextAlign.m7742boximpl(TextAlign.INSTANCE.m7749getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, $composer2, (($dirty >> 3) & 14) | 24960, 0, 261098);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.OverviewCard_Bx497Mc$lambda$50(Modifier.this, label, value, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x02e9, code lost:
    
        if (r3 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void HourlyDistributionChart(final java.util.List<java.lang.Long> r127, androidx.compose.runtime.Composer r128, final int r129) {
        /*
            Method dump skipped, instructions count: 1733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.UsageScreenKt.HourlyDistributionChart(java.util.List, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit HourlyDistributionChart$lambda$58$lambda$57$lambda$53$lambda$52(List $data, long $maxVal, DrawScope $this$Canvas) {
        DrawScope Canvas = $this$Canvas;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float barWidth = (Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() >> 32)) / 24.0f) * 0.7f;
        float gap = (Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() >> 32)) / 24.0f) * 0.15f;
        int i = 0;
        for (Object obj : $data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() & 4294967295L)) * RangesKt.coerceIn(((Number) obj).longValue() / $maxVal, 0.0f, 1.0f);
            float f = gap + (i * (barWidth + (2.0f * gap)));
            long hourColor = hourColor(i);
            float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() & 4294967295L)) - intBitsToFloat;
            long m4835constructorimpl = Offset.m4835constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L));
            long m4903constructorimpl = Size.m4903constructorimpl((Float.floatToRawIntBits(barWidth) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L));
            float f2 = Canvas.mo397toPx0680j_4(Dp.m7896constructorimpl(2));
            float f3 = Canvas.mo397toPx0680j_4(Dp.m7896constructorimpl(2));
            Canvas = $this$Canvas;
            DrawScope.m5658drawRoundRectuAw5IA$default(Canvas, hourColor, m4835constructorimpl, m4903constructorimpl, CornerRadius.m4797constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L)), null, 0.0f, null, 0, 240, null);
            i = i2;
        }
        return Unit.INSTANCE;
    }

    private static final long hourColor(int hour) {
        if (hour >= 0 && hour < 6) {
            return androidx.compose.ui.graphics.ColorKt.Color(4279903102L);
        }
        if (6 <= hour && hour < 9) {
            return androidx.compose.ui.graphics.ColorKt.Color(4283404023L);
        }
        if (9 <= hour && hour < 12) {
            return ColorKt.getWarningOrange();
        }
        if (12 <= hour && hour < 18) {
            return ColorKt.getDangerRed();
        }
        return 18 <= hour && hour < 21 ? ColorKt.getWarningOrange() : androidx.compose.ui.graphics.ColorKt.Color(4283404023L);
    }

    private static final void DailyTrendChart(final Map<Integer, Long> map, Composer $composer, final int $changed) {
        Float valueOf;
        Composer $composer2 = $composer.startRestartGroup(-600385775);
        ComposerKt.sourceInformation($composer2, "C(DailyTrendChart)N(dailyData)336@14746L1531,366@16296L685,333@14570L2417:UsageScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(map) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer2.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-600385775, $dirty2, -1, "com.privacyguard.ui.screen.DailyTrendChart (UsageScreen.kt:319)");
            }
            List createListBuilder = CollectionsKt.createListBuilder();
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("M/d", Locale.getDefault());
            int i = 6;
            for (int i2 = -1; i2 < i; i2 = -1) {
                calendar.setTimeInMillis(System.currentTimeMillis() - ((((i * 24) * 60) * 60) * 1000));
                createListBuilder.add(simpleDateFormat.format(new Date(calendar.getTimeInMillis())));
                i--;
                $composer2 = $composer2;
            }
            Composer $composer3 = $composer2;
            final List dayLabels = CollectionsKt.build(createListBuilder);
            Iterable downTo = RangesKt.downTo(6, 0);
            int i3 = 0;
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(downTo, 10));
            int i4 = 0;
            int i5 = 0;
            Iterator<Integer> it = downTo.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable iterable = downTo;
                int i7 = i3;
                arrayList.add(new BarEntry(i5, map.get(Integer.valueOf(nextInt)) != null ? r4.longValue() : 0L));
                i4 = i4;
                i5 = i6;
                downTo = iterable;
                i3 = i7;
                $dirty2 = $dirty2;
            }
            final List entries = (List) arrayList;
            Iterator it2 = entries.iterator();
            if (it2.hasNext()) {
                float y = ((BarEntry) it2.next()).getY();
                while (it2.hasNext()) {
                    y = Math.max(y, ((BarEntry) it2.next()).getY());
                }
                valueOf = Float.valueOf(y);
            } else {
                valueOf = null;
            }
            final float maxVal = valueOf != null ? RangesKt.coerceAtLeast(valueOf.floatValue(), 1.0f) : 1.0f;
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.m842height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(180)), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(8));
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, -1445085556, "CC(remember):UsageScreen.kt#9igjgp");
            boolean changedInstance = $composer2.changedInstance(dayLabels) | $composer2.changed(maxVal);
            Object rememberedValue = $composer2.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UsageScreenKt.DailyTrendChart$lambda$67$lambda$66(dayLabels, maxVal, (Context) obj2);
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1445036802, "CC(remember):UsageScreen.kt#9igjgp");
            boolean changedInstance2 = $composer2.changedInstance(entries);
            Object rememberedValue2 = $composer2.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function1() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return UsageScreenKt.DailyTrendChart$lambda$71$lambda$70(entries, (BarChart) obj3);
                    }
                };
                $composer2.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            AndroidView_androidKt.AndroidView(function1, m810padding3ABfNKs, (Function1) rememberedValue2, $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return UsageScreenKt.DailyTrendChart$lambda$72(map, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    static final BarChart DailyTrendChart$lambda$67$lambda$66(List $dayLabels, float $maxVal, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        BarChart barChart = new BarChart(ctx);
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(false);
        barChart.setBackgroundColor(0);
        barChart.setDrawGridBackground(false);
        barChart.setDrawBorders(false);
        barChart.setScaleEnabled(false);
        barChart.setPinchZoom(false);
        barChart.setDoubleTapToZoomEnabled(false);
        barChart.setTouchEnabled(false);
        barChart.setExtraOffsets(8.0f, 8.0f, 8.0f, 8.0f);
        XAxis xAxis = barChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(false);
        xAxis.setTextColor(Color.parseColor("#8E8E9A"));
        xAxis.setTextSize(10.0f);
        xAxis.setGranularity(1.0f);
        xAxis.setLabelCount(7);
        xAxis.setValueFormatter(new IndexAxisValueFormatter($dayLabels));
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.setDrawGridLines(true);
        axisLeft.setGridColor(Color.parseColor("#1F1F32"));
        axisLeft.setTextColor(Color.parseColor("#8E8E9A"));
        axisLeft.setTextSize(10.0f);
        axisLeft.setAxisMinimum(0.0f);
        axisLeft.setAxisMaximum(1.2f * $maxVal);
        axisLeft.setValueFormatter(new ValueFormatter() { // from class: com.privacyguard.ui.screen.UsageScreenKt$DailyTrendChart$1$1$1$2$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                StringBuilder append;
                String str;
                long m = ((long) value) / 60000;
                if (m >= 60) {
                    append = new StringBuilder().append(m / 60);
                    str = "h";
                } else {
                    append = new StringBuilder().append(m);
                    str = "分";
                }
                return append.append(str).toString();
            }
        });
        barChart.getAxisRight().setEnabled(false);
        return barChart;
    }

    static final Unit DailyTrendChart$lambda$71$lambda$70(List $entries, BarChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        BarDataSet dataSet = new BarDataSet($entries, "");
        dataSet.setColor(Color.parseColor("#4F8EF7"));
        dataSet.setValueTextSize(10.0f);
        dataSet.setValueTextColor(Color.parseColor("#FFFFFF"));
        dataSet.setValueFormatter(new ValueFormatter() { // from class: com.privacyguard.ui.screen.UsageScreenKt$DailyTrendChart$2$1$dataSet$1$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                StringBuilder append;
                String str;
                long m = ((long) value) / 60000;
                if (m >= 60) {
                    append = new StringBuilder().append(m / 60).append("h").append(m % 60);
                    str = "m";
                } else {
                    append = new StringBuilder().append(m);
                    str = "分";
                }
                return append.append(str).toString();
            }
        });
        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.6f);
        chart.setData(barData);
        chart.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01dd, code lost:
    
        if (r10 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AppUsageItem(final com.privacyguard.data.model.AppUsageStat r122, final boolean r123, final int r124, final kotlin.jvm.functions.Function0<kotlin.Unit> r125, androidx.compose.runtime.Composer r126, final int r127) {
        /*
            Method dump skipped, instructions count: 1982
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.UsageScreenKt.AppUsageItem(com.privacyguard.data.model.AppUsageStat, boolean, int, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit AppUsageItem$lambda$81$lambda$74$lambda$73(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    static final Unit AppUsageItem$lambda$81$lambda$80(AppUsageStat $stat, AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Function0 function0;
        long m5086copywmQWz5c;
        long j;
        boolean z;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C423@18755L1314:UsageScreen.kt#8u1chu");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(403934853, $changed, -1, "com.privacyguard.ui.screen.AppUsageItem.<anonymous>.<anonymous> (UsageScreen.kt:423)");
        }
        Modifier m814paddingqDBjuR0$default = PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7896constructorimpl(16), 0.0f, Dp.m7896constructorimpl(16), Dp.m7896constructorimpl(12), 2, null);
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m814paddingqDBjuR0$default);
        Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
        int i = ((((6 << 3) & 112) << 6) & 896) | 6;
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
        Updater.m4366setimpl(m4358constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        int i2 = (i >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        int i3 = ((6 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -184626867, "C425@18876L86,426@18979L30,429@19051L59,430@19127L54,431@19198L41,432@19256L40,433@19313L51,434@19381L51:UsageScreen.kt#8u1chu");
        Modifier m842height3ABfNKs = SizeKt.m842height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(1));
        m5086copywmQWz5c = androidx.compose.ui.graphics.Color.m5086copywmQWz5c(r29, (r12 & 1) != 0 ? androidx.compose.ui.graphics.Color.m5090getAlphaimpl(r29) : 0.1f, (r12 & 2) != 0 ? androidx.compose.ui.graphics.Color.m5094getRedimpl(r29) : 0.0f, (r12 & 4) != 0 ? androidx.compose.ui.graphics.Color.m5093getGreenimpl(r29) : 0.0f, (r12 & 8) != 0 ? androidx.compose.ui.graphics.Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
        BoxKt.Box(BackgroundKt.m256backgroundbw27NRU$default(m842height3ABfNKs, m5086copywmQWz5c, null, 2, null), $composer, 6);
        SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer, 6);
        DetailRow("前台时长", formatDuration($stat.getTotalForegroundTime()), $composer, 6);
        DetailRow("后台驻留", formatDuration($stat.getBackgroundTime()), $composer, 6);
        DetailRow("启动次数", $stat.getLaunchCount() + "次", $composer, 6);
        DetailRow("活跃天数", $stat.getActiveDays() + "天", $composer, 6);
        DetailRow("流量下载", formatBytes($stat.getTrafficRxBytes()), $composer, 6);
        DetailRow("流量上传", formatBytes($stat.getTrafficTxBytes()), $composer, 6);
        if ($stat.getFirstInstallTime() > 0) {
            $composer.startReplaceGroup(-184061397);
            ComposerKt.sourceInformation($composer, "436@19502L52");
            j = 0;
            DetailRow("安装时间", formatDate($stat.getFirstInstallTime()), $composer, 6);
        } else {
            j = 0;
            $composer.startReplaceGroup(-203389401);
        }
        $composer.endReplaceGroup();
        if ($stat.getLastUpdateTime() > j) {
            $composer.startReplaceGroup(-183924563);
            ComposerKt.sourceInformation($composer, "439@19640L50");
            DetailRow("最后更新", formatDate($stat.getLastUpdateTime()), $composer, 6);
        } else {
            $composer.startReplaceGroup(-203389401);
        }
        $composer.endReplaceGroup();
        Iterable hourlyDistribution = $stat.getHourlyDistribution();
        if (!(hourlyDistribution instanceof Collection) || !((Collection) hourlyDistribution).isEmpty()) {
            Iterator it = hourlyDistribution.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((Number) it.next()).longValue() > j) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            $composer.startReplaceGroup(-183738904);
            ComposerKt.sourceInformation($composer, "444@19822L29,445@19872L53,446@19946L29,447@19996L41");
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            TextKt.m3063TextNvy7gAk("使用时段", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer, 6);
            AppHourlyMiniBar($stat.getHourlyDistribution(), $composer, 0);
        } else {
            $composer.startReplaceGroup(-203389401);
        }
        $composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void DetailRow(final String label, String value, Composer $composer, final int $changed) {
        final String str;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(308250032);
        ComposerKt.sourceInformation($composer3, "C(DetailRow)N(label,value)456@20159L207:UsageScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        if (!$composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            str = value;
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308250032, $dirty, -1, "com.privacyguard.ui.screen.DetailRow (UsageScreen.kt:455)");
            }
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(3), 1, null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m812paddingVpY3zN4$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -127139168, "C457@20249L52,458@20310L50:UsageScreen.kt#8u1chu");
            $composer2 = $composer3;
            TextKt.m3063TextNvy7gAk(label, null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, ($dirty & 14) | 24960, 0, 262122);
            str = value;
            TextKt.m3063TextNvy7gAk(str, null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, (($dirty >> 3) & 14) | 24960, 0, 262122);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.DetailRow$lambda$84(label, str, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AppHourlyMiniBar(final List<Long> list, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(580837759);
        ComposerKt.sourceInformation($composer2, "C(AppHourlyMiniBar)N(data)466@20571L605,466@20514L662:UsageScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(580837759, $dirty, -1, "com.privacyguard.ui.screen.AppHourlyMiniBar (UsageScreen.kt:464)");
            }
            Long l = (Long) CollectionsKt.maxOrNull((Iterable) list);
            final long maxVal = l != null ? RangesKt.coerceAtLeast(l.longValue(), 1L) : 1L;
            Modifier m842height3ABfNKs = SizeKt.m842height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(32));
            ComposerKt.sourceInformationMarkerStart($composer2, -160655684, "CC(remember):UsageScreen.kt#9igjgp");
            boolean changedInstance = $composer2.changedInstance(list) | $composer2.changed(maxVal);
            Object rememberedValue = $composer2.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UsageScreenKt.AppHourlyMiniBar$lambda$87$lambda$86(list, maxVal, (DrawScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            CanvasKt.Canvas(m842height3ABfNKs, (Function1) rememberedValue, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.UsageScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return UsageScreenKt.AppHourlyMiniBar$lambda$88(list, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit AppHourlyMiniBar$lambda$87$lambda$86(List $data, long $maxVal, DrawScope $this$Canvas) {
        DrawScope Canvas = $this$Canvas;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        char c = ' ';
        float barWidth = (Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() >> 32)) / 24.0f) * 0.7f;
        float gap = (Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() >> 32)) / 24.0f) * 0.15f;
        int i = 0;
        for (Object obj : $data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() & 4294967295L)) * RangesKt.coerceIn(((Number) obj).longValue() / $maxVal, 0.0f, 1.0f);
            float f = gap + (i * (barWidth + (2.0f * gap)));
            long hourColor = hourColor(i);
            float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5662getSizeNHjbRc() & 4294967295L)) - intBitsToFloat;
            char c2 = c;
            long m4835constructorimpl = Offset.m4835constructorimpl((Float.floatToRawIntBits(f) << c2) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L));
            float coerceAtLeast = RangesKt.coerceAtLeast(intBitsToFloat, Canvas.mo397toPx0680j_4(Dp.m7896constructorimpl(1)));
            long m4903constructorimpl = Size.m4903constructorimpl((Float.floatToRawIntBits(barWidth) << c2) | (Float.floatToRawIntBits(coerceAtLeast) & 4294967295L));
            float f2 = Canvas.mo397toPx0680j_4(Dp.m7896constructorimpl(1));
            float f3 = Canvas.mo397toPx0680j_4(Dp.m7896constructorimpl(1));
            Canvas = $this$Canvas;
            DrawScope.m5658drawRoundRectuAw5IA$default(Canvas, hourColor, m4835constructorimpl, m4903constructorimpl, CornerRadius.m4797constructorimpl((Float.floatToRawIntBits(f2) << c2) | (Float.floatToRawIntBits(f3) & 4294967295L)), null, 0.0f, null, 0, 240, null);
            i = i2;
            c = c2;
        }
        return Unit.INSTANCE;
    }

    private static final String formatDuration(long ms) {
        if (ms < 60000) {
            return "<1分钟";
        }
        long minutes = ms / 60000;
        long hours = minutes / 60;
        long remainMin = minutes % 60;
        return (hours <= 0 || remainMin <= 0) ? hours > 0 ? hours + "小时" : minutes + "分钟" : hours + "小时" + remainMin + "分钟";
    }

    private static final String formatBytes(long bytes) {
        if (bytes >= 1073741824) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), "%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1.073741824E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        if (bytes >= 1048576) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.getDefault(), "%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
        if (bytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return bytes > 0 ? bytes + "B" : "0";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String format3 = String.format(Locale.getDefault(), "%.1fKB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
        return format3;
    }

    private static final String formatDate(long epochMs) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
        String format = sdf.format(new Date(epochMs));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}

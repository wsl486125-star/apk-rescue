package com.privacyguard.ui.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FilePresentKt;
import androidx.compose.material.icons.rounded.AssessmentKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.hilt.navigation.compose.HiltViewModelKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.ReportViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReportScreen.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\u001b\u0010\n\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\r\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\u0015\u001aG\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0010\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002\u001a\u0010\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002\u001a\u0018\u0010(\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002\u001a\u0010\u0010*\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¨\u0006+²\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u0004X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"ReportScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/ReportViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/ReportViewModel;Landroidx/compose/runtime/Composer;II)V", "NoScanDataView", "onGoToScan", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GenerateGuideView", "onGenerate", "GeneratingView", "(Landroidx/compose/runtime/Composer;I)V", "ErrorView", "message", "onRetry", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ReportContentView", "reportText", "isExpanded", "", "onToggleExpand", "onSave", "onShare", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatChip", "label", "count", "color", "Landroidx/compose/ui/graphics/Color;", "StatChip-XO-JAsU", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "extractHealthScore", "text", "extractHealthLabel", "extractCount", "prefix", "extractGenTime", "app", "reportState", "Lcom/privacyguard/ui/viewmodel/ReportViewModel$ReportState;", "exportMessage", "hasScanData"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ReportScreenKt {
    static final Unit ErrorView$lambda$46(String str, Function0 function0, int i, Composer composer, int i2) {
        ErrorView(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GenerateGuideView$lambda$40(Function0 function0, int i, Composer composer, int i2) {
        GenerateGuideView(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GeneratingView$lambda$43(int i, Composer composer, int i2) {
        GeneratingView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoScanDataView$lambda$37(Function0 function0, int i, Composer composer, int i2) {
        NoScanDataView(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ReportContentView$lambda$58(String str, boolean z, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        ReportContentView(str, z, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$34(Function1 function1, Function1 function12, ReportViewModel reportViewModel, int i, int i2, Composer composer, int i3) {
        ReportScreen(function1, function12, reportViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StatChip_XO_JAsU$lambda$60(String str, String str2, long j, int i, Composer composer, int i2) {
        m8422StatChipXOJAsU(str, str2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ReportScreen(Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, ReportViewModel viewModel, Composer $composer, final int $changed, final int i) {
        Function1 function13;
        ReportViewModel reportViewModel;
        final Function1 onSwitchTab;
        final ReportViewModel viewModel2;
        final Function1 onNavigateToDetail;
        Function1 onNavigateToDetail2;
        Function1 onSwitchTab2;
        final Function1 onSwitchTab3;
        ReportViewModel viewModel3;
        int $dirty;
        Function1 onNavigateToDetail3;
        Function1 onNavigateToDetail4;
        int i2;
        int i3;
        Composer $composer2 = $composer.startRestartGroup(1686562272);
        ComposerKt.sourceInformation($composer2, "C(ReportScreen)N(onNavigateToDetail,onSwitchTab,viewModel)73@3285L29,74@3364L29,75@3439L29,76@3497L32,77@3552L34,80@3644L235,80@3614L265,93@4003L35,94@4045L3616,90@3885L3776:ReportScreen.kt#8u1chu");
        int $dirty2 = $changed;
        int i4 = i & 2;
        if (i4 != 0) {
            $dirty2 |= 48;
            function13 = function12;
        } else if (($changed & 48) == 0) {
            function13 = function12;
            $dirty2 |= $composer2.changedInstance(function13) ? 32 : 16;
        } else {
            function13 = function12;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                reportViewModel = viewModel;
                if ($composer2.changedInstance(reportViewModel)) {
                    i3 = 256;
                    $dirty2 |= i3;
                }
            } else {
                reportViewModel = viewModel;
            }
            i3 = 128;
            $dirty2 |= i3;
        } else {
            reportViewModel = viewModel;
        }
        if ($composer2.shouldExecute(($dirty2 & 145) != 144, $dirty2 & 1)) {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "69@3146L2,70@3183L2,71@3220L15");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 1) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, 1583675138, "CC(remember):ReportScreen.kt#9igjgp");
                    Object rememberedValue = $composer2.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Object obj = new Function1() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ReportScreenKt.ReportScreen$lambda$1$lambda$0((String) obj2);
                            }
                        };
                        $composer2.updateRememberedValue(obj);
                        rememberedValue = obj;
                    }
                    onNavigateToDetail2 = (Function1) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    onNavigateToDetail2 = function1;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, 1583676322, "CC(remember):ReportScreen.kt#9igjgp");
                    Object rememberedValue2 = $composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        Object obj2 = new Function1() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit unit;
                                ((Integer) obj3).intValue();
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        };
                        $composer2.updateRememberedValue(obj2);
                        rememberedValue2 = obj2;
                    }
                    onSwitchTab2 = (Function1) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    onSwitchTab2 = function13;
                }
                if ((i & 4) != 0) {
                    $composer2.startReplaceableGroup(1890788296);
                    ComposerKt.sourceInformation($composer2, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelProvider.Factory createHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, $composer2, 0 & 14);
                    int i5 = (0 & 14) | (0 & 112);
                    $composer2.startReplaceableGroup(1729797275);
                    ComposerKt.sourceInformation($composer2, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                    ViewModel viewModel4 = ViewModelKt.viewModel((Class<ViewModel>) ReportViewModel.class, current, (String) null, createHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, $composer2, ((i5 << 3) & 896) | 36936, 0);
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    viewModel3 = (ReportViewModel) viewModel4;
                    onSwitchTab3 = onSwitchTab2;
                    $dirty = $dirty2 & (-897);
                    onNavigateToDetail3 = onNavigateToDetail2;
                } else {
                    onSwitchTab3 = onSwitchTab2;
                    viewModel3 = reportViewModel;
                    $dirty = $dirty2;
                    onNavigateToDetail3 = onNavigateToDetail2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                $dirty = $dirty2;
                onSwitchTab3 = function13;
                viewModel3 = reportViewModel;
                onNavigateToDetail3 = function1;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1686562272, $dirty, -1, "com.privacyguard.ui.screen.ReportScreen (ReportScreen.kt:72)");
            }
            final State reportState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getReportState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State exportMessage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getExportMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State hasScanData$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getHasScanData(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            ComposerKt.sourceInformationMarkerStart($composer2, 1583686400, "CC(remember):ReportScreen.kt#9igjgp");
            Object rememberedValue3 = $composer2.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object snackbarHostState = new SnackbarHostState();
                $composer2.updateRememberedValue(snackbarHostState);
                rememberedValue3 = snackbarHostState;
            }
            final SnackbarHostState snackbarHostState2 = (SnackbarHostState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1583688162, "CC(remember):ReportScreen.kt#9igjgp");
            Object rememberedValue4 = $composer2.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i2 = 0;
                onNavigateToDetail4 = onNavigateToDetail3;
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(mutableStateOf$default);
                rememberedValue4 = mutableStateOf$default;
            } else {
                onNavigateToDetail4 = onNavigateToDetail3;
                i2 = 0;
            }
            final MutableState isExpanded$delegate = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String ReportScreen$lambda$5 = ReportScreen$lambda$5(exportMessage$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 1583691307, "CC(remember):ReportScreen.kt#9igjgp");
            boolean changed = $composer2.changed(exportMessage$delegate) | $composer2.changedInstance(viewModel3);
            Object rememberedValue5 = $composer2.rememberedValue();
            if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = (Function2) new ReportScreenKt$ReportScreen$3$1(exportMessage$delegate, snackbarHostState2, viewModel3, null);
                $composer2.updateRememberedValue(obj3);
                rememberedValue5 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(ReportScreen$lambda$5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, $composer2, i2);
            final ReportViewModel viewModel5 = viewModel3;
            Function1 onSwitchTab4 = onSwitchTab3;
            ScaffoldKt.m2756ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(-1194166874, true, new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ReportScreenKt.ReportScreen$lambda$12(SnackbarHostState.this, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), null, 0, ColorKt.getBackgroundColor(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1206372625, true, new Function3() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return ReportScreenKt.ReportScreen$lambda$33(State.this, viewModel5, onSwitchTab3, hasScanData$delegate, isExpanded$delegate, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, 806882310, 438);
            $composer2 = $composer2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            viewModel2 = viewModel5;
            onSwitchTab = onSwitchTab4;
            onNavigateToDetail = onNavigateToDetail4;
        } else {
            $composer2.skipToGroupEnd();
            onSwitchTab = function13;
            viewModel2 = reportViewModel;
            onNavigateToDetail = function1;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ReportScreenKt.ReportScreen$lambda$34(Function1.this, onSwitchTab, viewModel2, $changed, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final ReportViewModel.ReportState ReportScreen$lambda$4(State<? extends ReportViewModel.ReportState> state) {
        return (ReportViewModel.ReportState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ReportScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean ReportScreen$lambda$6(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final void ReportScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ReportScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    static final Unit ReportScreen$lambda$12(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C93@4005L31:ReportScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1194166874, $changed, -1, "com.privacyguard.ui.screen.ReportScreen.<anonymous> (ReportScreen.kt:93)");
            }
            SnackbarHostKt.SnackbarHost($snackbarHostState, null, null, $composer, 6, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0818, code lost:
    
        if (r4 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0433, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0486, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x066f, code lost:
    
        if (r2 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x06c6, code lost:
    
        if (r1 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0744, code lost:
    
        if (r2 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit ReportScreen$lambda$33(androidx.compose.runtime.State r109, final com.privacyguard.ui.viewmodel.ReportViewModel r110, final kotlin.jvm.functions.Function1 r111, androidx.compose.runtime.State r112, final androidx.compose.runtime.MutableState r113, androidx.compose.foundation.layout.PaddingValues r114, androidx.compose.runtime.Composer r115, int r116) {
        /*
            Method dump skipped, instructions count: 2200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.ReportScreenKt.ReportScreen$lambda$33(androidx.compose.runtime.State, com.privacyguard.ui.viewmodel.ReportViewModel, kotlin.jvm.functions.Function1, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$18$lambda$17$lambda$14$lambda$13(ReportViewModel $viewModel) {
        $viewModel.saveToLocal();
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$18$lambda$17$lambda$16$lambda$15(ReportViewModel $viewModel) {
        $viewModel.shareReport();
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$20$lambda$19(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(1);
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$22$lambda$21(ReportViewModel $viewModel) {
        $viewModel.generateReport();
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$24$lambda$23(ReportViewModel $viewModel) {
        $viewModel.generateReport();
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$26$lambda$25(MutableState $isExpanded$delegate) {
        ReportScreen$lambda$10($isExpanded$delegate, !ReportScreen$lambda$9($isExpanded$delegate));
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27(ReportViewModel $viewModel) {
        $viewModel.saveToLocal();
        return Unit.INSTANCE;
    }

    static final Unit ReportScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(ReportViewModel $viewModel) {
        $viewModel.shareReport();
        return Unit.INSTANCE;
    }

    private static final void NoScanDataView(Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 function02;
        final Function0<Unit> function03 = function0;
        Composer $composer2 = $composer.startRestartGroup(-1754977787);
        ComposerKt.sourceInformation($composer2, "C(NoScanDataView)N(onGoToScan)189@7790L1605:ReportScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function03) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1754977787, $dirty2, -1, "com.privacyguard.ui.screen.NoScanDataView (ReportScreen.kt:188)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, fillMaxWidth$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function02 = constructor;
                $composer2.createNode(function02);
            } else {
                function02 = constructor;
                $composer2.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -762281658, "C193@7899L1490:ReportScreen.kt#8u1chu");
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(80), 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(16))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(32));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer2, m810padding3ABfNKs);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -525810142, "C202@8227L192,208@8432L30,209@8475L164,215@8652L29,216@8694L123,221@8830L30,224@8959L42,222@8873L506:ReportScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(FilePresentKt.getFilePresent(Icons.Outlined.INSTANCE), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(64)), ColorKt.getTextSecondary(), $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer2, 6);
            TextKt.m3063TextNvy7gAk("还没有扫描数据", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer2, 6);
            TextKt.m3063TextNvy7gAk("请先前往扫描页面完成扫描", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(24)), $composer2, 6);
            function03 = function0;
            ButtonKt.Button(function03, SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(48)), false, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(24)), ButtonDefaults.INSTANCE.m2115buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), 0L, 0L, 0L, $composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ReportScreenKt.INSTANCE.m8409getLambda$1928530959$app(), $composer2, ($dirty2 & 14) | 805306416, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReportScreenKt.NoScanDataView$lambda$37(Function0.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void GenerateGuideView(Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 function02;
        Brush m5048linearGradientmHitzGk;
        long m5086copywmQWz5c;
        final Function0<Unit> function03 = function0;
        Composer $composer2 = $composer.startRestartGroup(1592778722);
        ComposerKt.sourceInformation($composer2, "C(GenerateGuideView)N(onGenerate)240@9526L1814:ReportScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function03) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1592778722, $dirty2, -1, "com.privacyguard.ui.screen.GenerateGuideView (ReportScreen.kt:239)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, fillMaxWidth$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function02 = constructor;
                $composer2.createNode(function02);
            } else {
                function02 = constructor;
                $composer2.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1591032604, "C244@9635L1699:ReportScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(60), 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(20)));
            m5048linearGradientmHitzGk = Brush.INSTANCE.m5048linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279903102L)), Color.m5078boximpl(ColorKt.getPrimaryBlue())}), (r14 & 2) != 0 ? Offset.INSTANCE.m4859getZeroF1C5BW0() : 0L, (r14 & 4) != 0 ? Offset.INSTANCE.m4857getInfiniteF1C5BW0() : 0L, (r14 & 8) != 0 ? TileMode.INSTANCE.m5483getClamp3opZhB0() : 0);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.background$default(clip, m5048linearGradientmHitzGk, null, 0.0f, 6, null), Dp.m7896constructorimpl(32));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer2, m810padding3ABfNKs);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -420536018, "C257@10093L188,263@10294L30,264@10337L165,270@10515L29,271@10557L196,277@10766L30,280@10895L42,278@10809L515:ReportScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(AssessmentKt.getAssessment(Icons.Rounded.INSTANCE), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(72)), ColorKt.getTextPrimary(), $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), $composer2, 6);
            TextKt.m3063TextNvy7gAk("生成你的专属隐私报告", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer2, 6);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r60, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r60) : 0.7f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r60) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r60) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextPrimary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("基于最近一次扫描数据，生成完整的隐私安全分析", null, m5086copywmQWz5c, null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m7742boximpl(TextAlign.INSTANCE.m7749getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, $composer2, 24966, 0, 261098);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(28)), $composer2, 6);
            function03 = function0;
            ButtonKt.Button(function03, SizeKt.m842height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(52)), false, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(24)), ButtonDefaults.INSTANCE.m2115buttonColorsro_MJ88(Color.INSTANCE.m5125getWhite0d7_KjU(), 0L, 0L, 0L, $composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ReportScreenKt.INSTANCE.m8408getLambda$1884111242$app(), $composer2, ($dirty2 & 14) | 805306416, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReportScreenKt.GenerateGuideView$lambda$40(Function0.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void GeneratingView(Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 function0;
        Function0 function02;
        Composer $composer3 = $composer.startRestartGroup(641355021);
        ComposerKt.sourceInformation($composer3, "C(GeneratingView)301@11445L617:ReportScreen.kt#8u1chu");
        if (!$composer3.shouldExecute($changed != 0, $changed & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(641355021, $changed, -1, "com.privacyguard.ui.screen.GeneratingView (ReportScreen.kt:300)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, fillMaxWidth$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            $composer2 = $composer3;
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
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1557345306, "C305@11554L502:ReportScreen.kt#8u1chu");
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7896constructorimpl(100), 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m812paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart($composer3, -1759162911, "C309@11709L161,314@11883L30,315@11926L120:ReportScreen.kt#8u1chu");
            ProgressIndicatorKt.m2718CircularProgressIndicator4lLiAd8(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(56)), ColorKt.getPrimaryBlue(), Dp.m7896constructorimpl(4), 0L, 0, 0.0f, $composer3, 438, 56);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), $composer3, 6);
            TextKt.m3063TextNvy7gAk("正在生成报告...", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24966, 0, 262122);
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
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReportScreenKt.GeneratingView$lambda$43($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ErrorView(String message, Function0<Unit> function0, Composer $composer, final int $changed) {
        final String str;
        final Function0<Unit> function02;
        Composer $composer2;
        Function0 function03;
        Function0 function04;
        Composer $composer3 = $composer.startRestartGroup(-60469590);
        ComposerKt.sourceInformation($composer3, "C(ErrorView)N(message,onRetry)328@12199L1023:ReportScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            str = message;
            function02 = function0;
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-60469590, $dirty, -1, "com.privacyguard.ui.screen.ErrorView (ReportScreen.kt:327)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            int $dirty2 = $dirty;
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, fillMaxWidth$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function03 = constructor;
                $composer3.createNode(function03);
            } else {
                function03 = constructor;
                $composer3.useNode();
            }
            Composer m4358constructorimpl = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 179237255, "C332@12308L908:ReportScreen.kt#8u1chu");
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(80), 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(16))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(32));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function04 = constructor2;
                $composer3.createNode(function04);
            } else {
                function04 = constructor2;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -198652957, "C341@12636L28,342@12677L30,343@12720L158,349@12891L30,352@13017L42,350@12934L272:ReportScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk("⚠️", null, 0L, null, TextUnitKt.getSp(48), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24582, 0, 262126);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer3, 6);
            $composer2 = $composer3;
            TextKt.m3063TextNvy7gAk(message, null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, TextAlign.m7742boximpl(TextAlign.INSTANCE.m7749getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, $composer3, ($dirty2 & 14) | 24960, 0, 261098);
            str = message;
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), $composer3, 6);
            function02 = function0;
            ButtonKt.Button(function02, null, false, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(24)), ButtonDefaults.INSTANCE.m2115buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ReportScreenKt.INSTANCE.getLambda$658656662$app(), $composer3, (($dirty2 >> 3) & 14) | 805306368, 486);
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
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReportScreenKt.ErrorView$lambda$46(str, function02, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x09ae, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L106;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void ReportContentView(final java.lang.String r134, final boolean r135, final kotlin.jvm.functions.Function0<kotlin.Unit> r136, final kotlin.jvm.functions.Function0<kotlin.Unit> r137, final kotlin.jvm.functions.Function0<kotlin.Unit> r138, androidx.compose.runtime.Composer r139, final int r140) {
        /*
            Method dump skipped, instructions count: 3803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.ReportScreenKt.ReportContentView(java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit ReportContentView$lambda$53$lambda$52$lambda$51(Function0 $onToggleExpand) {
        $onToggleExpand.invoke();
        return Unit.INSTANCE;
    }

    static final Unit ReportContentView$lambda$57$lambda$56(Function0 $onToggleExpand) {
        $onToggleExpand.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: StatChip-XO-JAsU, reason: not valid java name */
    private static final void m8422StatChipXOJAsU(final String label, final String count, final long color, Composer $composer, final int $changed) {
        String str;
        long m5086copywmQWz5c;
        Composer $composer2 = $composer.startRestartGroup(1515341511);
        ComposerKt.sourceInformation($composer2, "C(StatChip)N(label,count,color:c#ui.graphics.Color)555@19064L338:ReportScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            str = count;
            $dirty |= $composer2.changed(str) ? 32 : 16;
        } else {
            str = count;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(color) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1515341511, $dirty, -1, "com.privacyguard.ui.screen.StatChip (ReportScreen.kt:554)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, -1056296641, "C556@19133L132,562@19274L122:ReportScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(str, null, color, null, TextUnitKt.getSp(28), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, (($dirty >> 3) & 14) | 1597440 | ($dirty & 896), 0, 262058);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r7, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r7) : 0.6f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r7) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r7) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextPrimary()) : 0.0f);
            TextKt.m3063TextNvy7gAk(label + "应用", null, m5086copywmQWz5c, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24960, 0, 262122);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ReportScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReportScreenKt.StatChip_XO_JAsU$lambda$60(label, count, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String extractHealthScore(String text) {
        Object obj;
        String substringAfter$default;
        String substringBefore$default;
        String obj2;
        Iterator it = StringsKt.lines(text).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.contains$default((CharSequence) obj, (CharSequence) "隐私健康分：", false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) obj;
        return (str == null || (substringAfter$default = StringsKt.substringAfter$default(str, "隐私健康分：", (String) null, 2, (Object) null)) == null || (substringBefore$default = StringsKt.substringBefore$default(substringAfter$default, " / 100", (String) null, 2, (Object) null)) == null || (obj2 = StringsKt.trim((CharSequence) substringBefore$default).toString()) == null) ? "—" : obj2;
    }

    private static final String extractHealthLabel(String text) {
        Object obj;
        String substringAfter$default;
        String obj2;
        Iterator it = StringsKt.lines(text).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.contains$default((CharSequence) obj, (CharSequence) "安全评级：", false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) obj;
        return (str == null || (substringAfter$default = StringsKt.substringAfter$default(str, "安全评级：", (String) null, 2, (Object) null)) == null || (obj2 = StringsKt.trim((CharSequence) substringAfter$default).toString()) == null) ? "—" : obj2;
    }

    private static final String extractCount(String text, String prefix) {
        Object obj;
        String substringAfter$default;
        String replace$default;
        String obj2;
        Iterator it = StringsKt.lines(text).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) obj).toString(), prefix, false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) obj;
        return (str == null || (substringAfter$default = StringsKt.substringAfter$default(str, prefix, (String) null, 2, (Object) null)) == null || (replace$default = StringsKt.replace$default(substringAfter$default, "个", "", false, 4, (Object) null)) == null || (obj2 = StringsKt.trim((CharSequence) replace$default).toString()) == null) ? "0" : obj2;
    }

    private static final String extractGenTime(String text) {
        Object obj;
        String substringAfter$default;
        String obj2;
        Iterator it = StringsKt.lines(text).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) obj).toString(), "生成时间：", false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) obj;
        return (str == null || (substringAfter$default = StringsKt.substringAfter$default(str, "生成时间：", (String) null, 2, (Object) null)) == null || (obj2 = StringsKt.trim((CharSequence) substringAfter$default).toString()) == null) ? "" : obj2;
    }
}

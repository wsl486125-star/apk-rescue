package com.privacyguard.ui.screen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ShieldKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.graphics.drawable.DrawableKt;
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
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.ScanUiState;
import com.privacyguard.ui.viewmodel.ScanViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: RiskScreen.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002"}, d2 = {"RiskScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/ScanViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/ScanViewModel;Landroidx/compose/runtime/Composer;II)V", "HighRiskAppCard", "highRiskApp", "Lcom/privacyguard/data/model/HighRiskApp;", "onOpenSettings", "Lkotlin/Function0;", "(Lcom/privacyguard/data/model/HighRiskApp;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "uiState", "Lcom/privacyguard/ui/viewmodel/ScanUiState;", "iconBitmap", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class RiskScreenKt {
    static final Unit HighRiskAppCard$lambda$32(HighRiskApp highRiskApp, Function0 function0, int i, Composer composer, int i2) {
        HighRiskAppCard(highRiskApp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RiskScreen$lambda$10(Function1 function1, Function1 function12, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        RiskScreen(function1, function12, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RiskScreen$lambda$18(Function1 function1, Function1 function12, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        RiskScreen(function1, function12, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RiskScreen$lambda$7(Function1 function1, Function1 function12, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        RiskScreen(function1, function12, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RiskScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void RiskScreen(Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, ScanViewModel viewModel, Composer $composer, final int $changed, final int i) {
        ScanViewModel scanViewModel;
        final Function1 onSwitchTab;
        final ScanViewModel viewModel2;
        final Function1 onNavigateToDetail;
        Function1 onNavigateToDetail2;
        Function1 onSwitchTab2;
        int $dirty;
        String str;
        ScanViewModel viewModel3;
        Function1 onNavigateToDetail3;
        Function1 onNavigateToDetail4;
        Function0 function0;
        long m5086copywmQWz5c;
        Function0 function02;
        Function0 function03;
        long m5086copywmQWz5c2;
        Function0 function04;
        Function0 function05;
        Function0 function06;
        Function0 function07;
        int i2;
        Composer $composer2 = $composer.startRestartGroup(498766259);
        ComposerKt.sourceInformation($composer2, "C(RiskScreen)N(onNavigateToDetail,onSwitchTab,viewModel)62@2657L29,63@2718L7,94@4060L1430:RiskScreen.kt#8u1chu");
        int $dirty2 = $changed;
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                scanViewModel = viewModel;
                if ($composer2.changedInstance(scanViewModel)) {
                    i2 = 256;
                    $dirty2 |= i2;
                }
            } else {
                scanViewModel = viewModel;
            }
            i2 = 128;
            $dirty2 |= i2;
        } else {
            scanViewModel = viewModel;
        }
        if ($composer2.shouldExecute(($dirty2 & 129) != 128, $dirty2 & 1)) {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "58@2528L2,59@2565L2,60@2600L15");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 1) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, -1721959979, "CC(remember):RiskScreen.kt#9igjgp");
                    Object rememberedValue = $composer2.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Object obj = new Function1() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RiskScreenKt.RiskScreen$lambda$1$lambda$0((String) obj2);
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
                if ((i & 2) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, -1721958795, "CC(remember):RiskScreen.kt#9igjgp");
                    Object rememberedValue2 = $composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        Object obj2 = new Function1() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda1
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
                    onSwitchTab2 = function12;
                }
                if ((i & 4) != 0) {
                    $composer2.startReplaceableGroup(1890788296);
                    ComposerKt.sourceInformation($composer2, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelProvider.Factory createHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, $composer2, 0 & 14);
                    int i3 = (0 & 14) | (0 & 112);
                    $composer2.startReplaceableGroup(1729797275);
                    ComposerKt.sourceInformation($composer2, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                    ViewModel viewModel4 = ViewModelKt.viewModel((Class<ViewModel>) ScanViewModel.class, current, (String) null, createHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, $composer2, ((i3 << 3) & 896) | 36936, 0);
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $dirty = $dirty2 & (-897);
                    str = "CC(remember):RiskScreen.kt#9igjgp";
                    viewModel3 = (ScanViewModel) viewModel4;
                    onNavigateToDetail3 = onNavigateToDetail2;
                    onNavigateToDetail4 = onSwitchTab2;
                } else {
                    $dirty = $dirty2;
                    str = "CC(remember):RiskScreen.kt#9igjgp";
                    viewModel3 = scanViewModel;
                    onNavigateToDetail3 = onNavigateToDetail2;
                    onNavigateToDetail4 = onSwitchTab2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                onNavigateToDetail4 = function12;
                $dirty = $dirty2;
                str = "CC(remember):RiskScreen.kt#9igjgp";
                viewModel3 = scanViewModel;
                onNavigateToDetail3 = function1;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(498766259, $dirty, -1, "com.privacyguard.ui.screen.RiskScreen (RiskScreen.kt:61)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) consume;
            if (RiskScreen$lambda$4(uiState$delegate).getAppList().isEmpty()) {
                $composer2.startReplaceGroup(-1840902028);
                ComposerKt.sourceInformation($composer2, "66@2772L540");
                final Function1 onNavigateToDetail5 = onNavigateToDetail3;
                Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getBackgroundColor(), null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
                final Function1 onSwitchTab3 = onNavigateToDetail4;
                final ScanViewModel viewModel5 = viewModel3;
                Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, m256backgroundbw27NRU$default);
                Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function06 = constructor;
                    $composer2.createNode(function06);
                } else {
                    function06 = constructor;
                    $composer2.useNode();
                }
                Composer m4358constructorimpl = Updater.m4358constructorimpl($composer2);
                Updater.m4366setimpl(m4358constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -320393048, "C67@2879L423:RiskScreen.kt#8u1chu");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifier);
                Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function07 = constructor2;
                    $composer2.createNode(function07);
                } else {
                    function07 = constructor2;
                    $composer2.useNode();
                }
                Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer2);
                Updater.m4366setimpl(m4358constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1375821715, "C68@2956L83,69@3056L30,70@3103L59,71@3179L29,72@3225L63:RiskScreen.kt#8u1chu");
                IconKt.m2511Iconww6aTOc(ShieldKt.getShield(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(64)), ColorKt.getSafeGreen(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer2, 6);
                TextKt.m3063TextNvy7gAk("请先在扫描页执行扫描", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24966, 0, 262122);
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer2, 6);
                TextKt.m3063TextNvy7gAk("扫描完成后将自动分析高危应用", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24966, 0, 262122);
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
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RiskScreenKt.RiskScreen$lambda$7(Function1.this, onSwitchTab3, viewModel5, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1843660625);
            $composer2.endReplaceGroup();
            final List highRiskApps = RiskScreen$lambda$4(uiState$delegate).getHighRiskApps();
            int healthScore = RiskScreen$lambda$4(uiState$delegate).getHealthScore();
            if (highRiskApps.isEmpty()) {
                $composer2.startReplaceGroup(-1840214665);
                ComposerKt.sourceInformation($composer2, "82@3464L569");
                final Function1 onNavigateToDetail6 = onNavigateToDetail3;
                final Function1 onSwitchTab4 = onNavigateToDetail4;
                Modifier m256backgroundbw27NRU$default2 = BackgroundKt.m256backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getBackgroundColor(), null, 2, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                final ScanViewModel viewModel6 = viewModel3;
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier($composer2, m256backgroundbw27NRU$default2);
                Function0 constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function04 = constructor3;
                    $composer2.createNode(function04);
                } else {
                    function04 = constructor3;
                    $composer2.useNode();
                }
                Composer m4358constructorimpl3 = Updater.m4358constructorimpl($composer2);
                Updater.m4366setimpl(m4358constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4366setimpl(m4358constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4362initimpl(m4358constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4364reconcileimpl(m4358constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4366setimpl(m4358constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i12 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 199087252, "C83@3571L452:RiskScreen.kt#8u1chu");
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier2 = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier($composer2, modifier2);
                Function0 constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function05 = constructor4;
                    $composer2.createNode(function05);
                } else {
                    function05 = constructor4;
                    $composer2.useNode();
                }
                Composer m4358constructorimpl4 = Updater.m4358constructorimpl($composer2);
                Updater.m4366setimpl(m4358constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4366setimpl(m4358constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4362initimpl(m4358constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4364reconcileimpl(m4358constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4366setimpl(m4358constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i15 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -456680999, "C84@3648L83,85@3748L30,86@3795L83,87@3895L29,88@3941L68:RiskScreen.kt#8u1chu");
                IconKt.m2511Iconww6aTOc(ShieldKt.getShield(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(64)), ColorKt.getSafeGreen(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer2, 6);
                TextKt.m3063TextNvy7gAk("暂无高危应用", null, ColorKt.getSafeGreen(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 1597830, 0, 262058);
                SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer2, 6);
                TextKt.m3063TextNvy7gAk("健康评分：" + healthScore + " 分", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24960, 0, 262122);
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
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup2 = $composer2.endRestartGroup();
                if (endRestartGroup2 != null) {
                    endRestartGroup2.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RiskScreenKt.RiskScreen$lambda$10(Function1.this, onSwitchTab4, viewModel6, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1843660625);
            $composer2.endReplaceGroup();
            Function1 onNavigateToDetail7 = onNavigateToDetail3;
            Function1 onSwitchTab5 = onNavigateToDetail4;
            Modifier m256backgroundbw27NRU$default3 = BackgroundKt.m256backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getBackgroundColor(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            ScanViewModel viewModel7 = viewModel3;
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier($composer2, m256backgroundbw27NRU$default3);
            Function0 constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor5;
                $composer2.createNode(function0);
            } else {
                function0 = constructor5;
                $composer2.useNode();
            }
            Composer m4358constructorimpl5 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl5, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i18 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 271960122, "C95@4140L656,115@4951L533,112@4806L678:RiskScreen.kt#8u1chu");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Brush.Companion companion = Brush.INSTANCE;
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r48, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r48) : 0.3f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r48) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r48) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getDangerRed()) : 0.0f);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.background$default(fillMaxWidth$default, Brush.Companion.m5043verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(m5086copywmQWz5c), Color.m5078boximpl(ColorKt.getBackgroundColor())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7896constructorimpl(24));
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier($composer2, m810padding3ABfNKs);
            Function0 constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i19 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function02 = constructor6;
                $composer2.createNode(function02);
            } else {
                function02 = constructor6;
                $composer2.useNode();
            }
            Composer m4358constructorimpl6 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl6, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i21 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -586728284, "C106@4514L272:RiskScreen.kt#8u1chu");
            Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier3 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier($composer2, modifier3);
            Function0 constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i22 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function03 = constructor7;
                $composer2.createNode(function03);
            } else {
                function03 = constructor7;
                $composer2.useNode();
            }
            Composer m4358constructorimpl7 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl7, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i23 = (i22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i24 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -275582999, "C107@4591L95,108@4703L69:RiskScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(String.valueOf(highRiskApps.size()), null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(48), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 1597824, 0, 262058);
            m5086copywmQWz5c2 = Color.m5086copywmQWz5c(r89, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r89) : 0.8f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r89) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r89) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getDangerRed()) : 0.0f);
            TextKt.m3063TextNvy7gAk("个高危应用", null, m5086copywmQWz5c2, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24966, 0, 262122);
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
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7896constructorimpl(16), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical m680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(Dp.m7896constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 2087008030, str);
            boolean changedInstance = $composer2.changedInstance(highRiskApps) | $composer2.changedInstance(context);
            Object rememberedValue3 = $composer2.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function1() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return RiskScreenKt.RiskScreen$lambda$17$lambda$16$lambda$15(highRiskApps, context, (LazyListScope) obj4);
                    }
                };
                $composer2.updateRememberedValue(obj3);
                rememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LazyDslKt.LazyColumn(m812paddingVpY3zN4$default, null, null, false, m680spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue3, $composer2, 24582, 494);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            onNavigateToDetail = onNavigateToDetail7;
            onSwitchTab = onSwitchTab5;
            viewModel2 = viewModel7;
        } else {
            $composer2.skipToGroupEnd();
            onSwitchTab = function12;
            viewModel2 = scanViewModel;
            onNavigateToDetail = function1;
        }
        ScopeUpdateScope endRestartGroup3 = $composer2.endRestartGroup();
        if (endRestartGroup3 != null) {
            endRestartGroup3.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return RiskScreenKt.RiskScreen$lambda$18(Function1.this, onSwitchTab, viewModel2, $changed, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final ScanUiState RiskScreen$lambda$4(State<ScanUiState> state) {
        return (ScanUiState) state.getValue();
    }

    static final Unit RiskScreen$lambda$17$lambda$16$lambda$15(final List $highRiskApps, final Context $context, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.RiskScreenKt$RiskScreen$lambda$17$lambda$16$lambda$15$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((HighRiskApp) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(HighRiskApp highRiskApp) {
                return null;
            }
        };
        LazyColumn.items($highRiskApps.size(), null, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.RiskScreenKt$RiskScreen$lambda$17$lambda$16$lambda$15$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke($highRiskApps.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.RiskScreenKt$RiskScreen$lambda$17$lambda$16$lambda$15$$inlined$items$default$4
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
                int i = $dirty & 14;
                final HighRiskApp highRiskApp = (HighRiskApp) $highRiskApps.get(it);
                $composer.startReplaceGroup(194734638);
                ComposerKt.sourceInformation($composer, "CN(item)*119@5105L285,117@5011L397:RiskScreen.kt#8u1chu");
                ComposerKt.sourceInformationMarkerStart($composer, -1517735995, "CC(remember):RiskScreen.kt#9igjgp");
                boolean changedInstance = $composer.changedInstance(highRiskApp) | $composer.changedInstance($context);
                Object rememberedValue = $composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Context context = $context;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.privacyguard.ui.screen.RiskScreenKt$RiskScreen$7$2$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.parse("package:" + highRiskApp.getAppInfo().getPackageName()));
                            context.startActivity(intent);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                RiskScreenKt.HighRiskAppCard(highRiskApp, (Function0) rememberedValue, $composer, (i >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$RiskScreenKt.INSTANCE.m8411getLambda$1747313986$app(), 3, null);
        return Unit.INSTANCE;
    }

    public static final void HighRiskAppCard(final HighRiskApp highRiskApp, Function0<Unit> function0, Composer $composer, final int $changed) {
        long m5086copywmQWz5c;
        Function0 function02;
        Function0 function03;
        Function0 function04;
        Function0 function05;
        Function0 function06;
        long m5086copywmQWz5c2;
        long m5086copywmQWz5c3;
        Function0 function07;
        final Function0<Unit> onOpenSettings = function0;
        Intrinsics.checkNotNullParameter(highRiskApp, "highRiskApp");
        Intrinsics.checkNotNullParameter(onOpenSettings, "onOpenSettings");
        Composer $composer2 = $composer.startRestartGroup(-1354733649);
        ComposerKt.sourceInformation($composer2, "C(HighRiskAppCard)N(highRiskApp,onOpenSettings)135@5647L7,136@5677L59,138@5776L244,138@5742L278,146@6026L2397:RiskScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(highRiskApp) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onOpenSettings) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1354733649, $dirty, -1, "com.privacyguard.ui.screen.HighRiskAppCard (RiskScreen.kt:133)");
            }
            final AppInfo app = highRiskApp.getAppInfo();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart($composer2, -523940086, "CC(remember):RiskScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState iconBitmap$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String packageName = app.getPackageName();
            ComposerKt.sourceInformationMarkerStart($composer2, -523936733, "CC(remember):RiskScreen.kt#9igjgp");
            boolean changedInstance = $composer2.changedInstance(context) | $composer2.changedInstance(app);
            Object rememberedValue2 = $composer2.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RiskScreenKt.HighRiskAppCard$lambda$24$lambda$23(context, app, iconBitmap$delegate, (DisposableEffectScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.DisposableEffect(packageName, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, $composer2, 0);
            Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(14)));
            float m7896constructorimpl = Dp.m7896constructorimpl((float) 1.5d);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r20, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r20) : 0.5f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r20) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r20) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getDangerRed()) : 0.0f);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(BorderKt.m267borderxT4_qwU(clip, m7896constructorimpl, m5086copywmQWz5c, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(14))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $dirty2 = $dirty;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            String str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m4366setimpl(m4358constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2141428361, "C154@6304L1091,178@7405L30,180@7445L497,193@7952L30,199@8177L36,195@7992L425:RiskScreen.kt#8u1chu");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifier);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function03 = constructor2;
                $composer2.createNode(function03);
            } else {
                function03 = constructor2;
                $composer2.useNode();
            }
            Composer m4358constructorimpl2 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -575744393, "C155@6370L719,171@7102L29,172@7144L241:RiskScreen.kt#8u1chu");
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(44)), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), ColorKt.getBackgroundColor(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier($composer2, m256backgroundbw27NRU$default);
            Function0 constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function04 = constructor3;
                $composer2.createNode(function04);
            } else {
                function04 = constructor3;
                $composer2.useNode();
            }
            Composer m4358constructorimpl3 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            Composer composer = $composer2;
            ComposerKt.sourceInformationMarkerStart(composer, 1776747641, "C:RiskScreen.kt#8u1chu");
            Bitmap HighRiskAppCard$lambda$20 = HighRiskAppCard$lambda$20(iconBitmap$delegate);
            if (HighRiskAppCard$lambda$20 == null) {
                composer.startReplaceGroup(1777104171);
                ComposerKt.sourceInformation(composer, "168@6961L96");
                TextKt.m3063TextNvy7gAk(StringsKt.take(app.getAppName(), 1), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597824, 0, 262058);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1776793210);
                ComposerKt.sourceInformation(composer, "161@6670L245");
                ImageKt.m313Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(HighRiskAppCard$lambda$20), null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer, 25008, 232);
                composer = composer;
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer2, 6);
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier($composer2, weight$default);
            Function0 constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function05 = constructor4;
                $composer2.createNode(function05);
            } else {
                function05 = constructor4;
                $composer2.useNode();
            }
            Composer m4358constructorimpl4 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1811054566, "C173@7201L88,174@7306L65:RiskScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(app.getAppName(), null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 1597824, 0, 262058);
            TextKt.m3063TextNvy7gAk("风险分 " + app.getRiskScore(), null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24960, 0, 262122);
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
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer2, 6);
            Arrangement.Horizontal m680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(Dp.m7896constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m680spacedBy0680j_4, Alignment.INSTANCE.getTop(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier($composer2, modifier2);
            Function0 constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function06 = constructor5;
                $composer2.createNode(function06);
            } else {
                function06 = constructor5;
                $composer2.useNode();
            }
            Composer m4358constructorimpl5 = Updater.m4358constructorimpl($composer2);
            Updater.m4366setimpl(m4358constructorimpl5, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            Composer composer2 = $composer2;
            ComposerKt.sourceInformationMarkerStart(composer2, 445112196, "C:RiskScreen.kt#8u1chu");
            composer2.startReplaceGroup(1261285284);
            ComposerKt.sourceInformation(composer2, "*182@7576L342");
            Iterable<String> triggeredRules = highRiskApp.getTriggeredRules();
            int i16 = 0;
            for (String str2 : triggeredRules) {
                Iterable iterable = triggeredRules;
                int i17 = i16;
                Composer composer3 = composer2;
                Modifier clip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(6)));
                m5086copywmQWz5c3 = Color.m5086copywmQWz5c(r76, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r76) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r76) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r76) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getDangerRed()) : 0.0f);
                Modifier modifier3 = materializeModifier5;
                Modifier m811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(BackgroundKt.m256backgroundbw27NRU$default(clip2, m5086copywmQWz5c3, null, 2, null), Dp.m7896constructorimpl(8), Dp.m7896constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer3, m811paddingVpY3zN4);
                Function0 constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i18 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function07 = constructor6;
                    composer3.createNode(function07);
                } else {
                    function07 = constructor6;
                    composer3.useNode();
                }
                String str3 = str;
                Composer m4358constructorimpl6 = Updater.m4358constructorimpl(composer3);
                Updater.m4366setimpl(m4358constructorimpl6, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4366setimpl(m4358constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4362initimpl(m4358constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4364reconcileimpl(m4358constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4366setimpl(m4358constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = (i18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i20 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -2094182720, "C188@7853L47:RiskScreen.kt#8u1chu");
                TextKt.m3063TextNvy7gAk(str2, null, ColorKt.getDangerRed(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24960, 0, 262122);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                i16 = i17;
                triggeredRules = iterable;
                composer2 = composer3;
                materializeModifier5 = modifier3;
                str = str3;
            }
            Composer composer4 = composer2;
            composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer2, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RoundedCornerShape m1118RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10));
            BorderStroke outlinedButtonBorder = ButtonDefaults.INSTANCE.outlinedButtonBorder(true, $composer2, (ButtonDefaults.$stable << 3) | 6, 0);
            Brush.Companion companion = Brush.INSTANCE;
            m5086copywmQWz5c2 = Color.m5086copywmQWz5c(r54, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r54) : 0.5f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r54) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r54) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getDangerRed()) : 0.0f);
            onOpenSettings = function0;
            ButtonKt.OutlinedButton(onOpenSettings, fillMaxWidth$default, false, m1118RoundedCornerShape0680j_4, null, null, BorderStroke.m279copyD5KLDUw$default(outlinedButtonBorder, 0.0f, Brush.Companion.m5035horizontalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(m5086copywmQWz5c2), Color.m5078boximpl(ColorKt.getDangerRed())}), 0.0f, 0.0f, 0, 14, (Object) null), 1, null), null, null, ComposableSingletons$RiskScreenKt.INSTANCE.m8410getLambda$1088420153$app(), $composer2, (($dirty2 >> 3) & 14) | 805306416, 436);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.RiskScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RiskScreenKt.HighRiskAppCard$lambda$32(HighRiskApp.this, onOpenSettings, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final Bitmap HighRiskAppCard$lambda$20(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    static final DisposableEffectResult HighRiskAppCard$lambda$24$lambda$23(Context $context, AppInfo $app, MutableState $iconBitmap$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Bitmap bitmap = null;
        try {
            Drawable applicationIcon = $context.getPackageManager().getApplicationIcon($app.getPackageName());
            if (applicationIcon != null) {
                bitmap = DrawableKt.toBitmap(applicationIcon, 48, 48, Bitmap.Config.ARGB_8888);
            }
        } catch (Exception e) {
        }
        $iconBitmap$delegate.setValue(bitmap);
        return new DisposableEffectResult() { // from class: com.privacyguard.ui.screen.RiskScreenKt$HighRiskAppCard$lambda$24$lambda$23$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }
}

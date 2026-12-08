package com.privacyguard.ui.screen;

import android.content.Context;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CameraAltKt;
import androidx.compose.material.icons.filled.ContactsKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material.icons.filled.ShieldKt;
import androidx.compose.material.icons.filled.SmsKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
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
import com.privacyguard.data.model.PermCallEvent;
import com.privacyguard.ui.component.PulseAnimationKt;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.MonitorStats;
import com.privacyguard.ui.viewmodel.MonitorViewModel;
import com.privacyguard.util.TimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MonitorScreen.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010!\u001a\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004H\u0002¨\u0006#²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"MonitorScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/MonitorViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/MonitorViewModel;Landroidx/compose/runtime/Composer;II)V", "MonitorToggleCard", "isMonitoring", "", "onToggle", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MonitorStatCard", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", "value", "label", "MonitorStatCard-T042LqI", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PermCallEventItem", NotificationCompat.CATEGORY_EVENT, "Lcom/privacyguard/data/model/PermCallEvent;", "(Lcom/privacyguard/data/model/PermCallEvent;Landroidx/compose/runtime/Composer;I)V", "getPermColor", "opStr", "(Ljava/lang/String;)J", "getPermIcon", "app", "recentEvents", "", "todayStats", "Lcom/privacyguard/ui/viewmodel/MonitorStats;", "notifyEnabled"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class MonitorScreenKt {
    static final Unit MonitorScreen$lambda$25(Function1 function1, Function1 function12, MonitorViewModel monitorViewModel, int i, int i2, Composer composer, int i3) {
        MonitorScreen(function1, function12, monitorViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit MonitorStatCard_T042LqI$lambda$34(Modifier modifier, ImageVector imageVector, long j, String str, String str2, int i, int i2, Composer composer, int i3) {
        m8421MonitorStatCardT042LqI(modifier, imageVector, j, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit MonitorToggleCard$lambda$31(boolean z, Function0 function0, int i, Composer composer, int i2) {
        MonitorToggleCard(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PermCallEventItem$lambda$40(PermCallEvent permCallEvent, int i, Composer composer, int i2) {
        PermCallEventItem(permCallEvent, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MonitorScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void MonitorScreen(Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, MonitorViewModel viewModel, Composer $composer, final int $changed, final int i) {
        Function1 function13;
        MonitorViewModel monitorViewModel;
        final Function1 onSwitchTab;
        final MonitorViewModel viewModel2;
        final Function1 onNavigateToDetail;
        Function1 onNavigateToDetail2;
        Function1 onSwitchTab2;
        final Function1 onSwitchTab3;
        int $dirty;
        MonitorViewModel viewModel3;
        Function0 function0;
        final MonitorViewModel viewModel4;
        int i2;
        Composer $composer2 = $composer.startRestartGroup(2047190360);
        ComposerKt.sourceInformation($composer2, "C(MonitorScreen)N(onNavigateToDetail,onSwitchTab,viewModel)68@3031L29,69@3108L29,70@3181L29,71@3260L29,72@3321L7,74@3334L5145:MonitorScreen.kt#8u1chu");
        int $dirty2 = $changed;
        int i3 = i & 2;
        if (i3 != 0) {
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
                monitorViewModel = viewModel;
                if ($composer2.changedInstance(monitorViewModel)) {
                    i2 = 256;
                    $dirty2 |= i2;
                }
            } else {
                monitorViewModel = viewModel;
            }
            i2 = 128;
            $dirty2 |= i2;
        } else {
            monitorViewModel = viewModel;
        }
        if ($composer2.shouldExecute(($dirty2 & 145) != 144, $dirty2 & 1)) {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "64@2889L2,65@2926L2,66@2964L15");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 1) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, 254916762, "CC(remember):MonitorScreen.kt#9igjgp");
                    Object rememberedValue = $composer2.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Object obj = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return MonitorScreenKt.MonitorScreen$lambda$1$lambda$0((String) obj2);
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
                if (i3 != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, 254917946, "CC(remember):MonitorScreen.kt#9igjgp");
                    Object rememberedValue2 = $composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        Object obj2 = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda10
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
                    int i4 = (0 & 14) | (0 & 112);
                    $composer2.startReplaceableGroup(1729797275);
                    ComposerKt.sourceInformation($composer2, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                    ViewModel viewModel5 = ViewModelKt.viewModel((Class<ViewModel>) MonitorViewModel.class, current, (String) null, createHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, $composer2, ((i4 << 3) & 896) | 36936, 0);
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    onSwitchTab3 = onSwitchTab2;
                    $dirty = $dirty2 & (-897);
                    viewModel3 = (MonitorViewModel) viewModel5;
                } else {
                    onSwitchTab3 = onSwitchTab2;
                    $dirty = $dirty2;
                    viewModel3 = monitorViewModel;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                onNavigateToDetail2 = function1;
                $dirty = $dirty2;
                onSwitchTab3 = function13;
                viewModel3 = monitorViewModel;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2047190360, $dirty, -1, "com.privacyguard.ui.screen.MonitorScreen (MonitorScreen.kt:67)");
            }
            final State isMonitoring$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.isMonitoring(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State recentEvents$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getRecentEvents(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State todayStats$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getTodayStats(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State notifyEnabled$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel3.getNotifyEnabled(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getBackgroundColor(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $dirty3 = $dirty;
            Function1 onNavigateToDetail3 = onNavigateToDetail2;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer2, m256backgroundbw27NRU$default);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i7 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -318191796, "C81@3558L4915,77@3428L5045:MonitorScreen.kt#8u1chu");
            Modifier m812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -1534280875, "CC(remember):MonitorScreen.kt#9igjgp");
            boolean changed = $composer2.changed(isMonitoring$delegate) | $composer2.changedInstance(viewModel3) | $composer2.changed(todayStats$delegate) | $composer2.changed(notifyEnabled$delegate) | $composer2.changed(recentEvents$delegate) | (($dirty3 & 112) == 32);
            Object rememberedValue3 = $composer2.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                viewModel4 = viewModel3;
                Object obj3 = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22(State.this, viewModel4, todayStats$delegate, notifyEnabled$delegate, recentEvents$delegate, onSwitchTab3, (LazyListScope) obj4);
                    }
                };
                $composer2.updateRememberedValue(obj3);
                rememberedValue3 = obj3;
            } else {
                viewModel4 = viewModel3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LazyDslKt.LazyColumn(m812paddingVpY3zN4$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue3, $composer2, 6, 510);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            viewModel2 = viewModel4;
            onSwitchTab = onSwitchTab3;
            onNavigateToDetail = onNavigateToDetail3;
        } else {
            $composer2.skipToGroupEnd();
            onSwitchTab = function13;
            viewModel2 = monitorViewModel;
            onNavigateToDetail = function1;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return MonitorScreenKt.MonitorScreen$lambda$25(Function1.this, onSwitchTab, viewModel2, $changed, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final boolean MonitorScreen$lambda$4(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final List<PermCallEvent> MonitorScreen$lambda$5(State<? extends List<PermCallEvent>> state) {
        return (List) state.getValue();
    }

    private static final MonitorStats MonitorScreen$lambda$6(State<MonitorStats> state) {
        return (MonitorStats) state.getValue();
    }

    private static final boolean MonitorScreen$lambda$7(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22(final State $isMonitoring$delegate, final MonitorViewModel $viewModel, final State $todayStats$delegate, final State $notifyEnabled$delegate, State $recentEvents$delegate, final Function1 $onSwitchTab, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1082648403, true, new Function3() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$10(State.this, $viewModel, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.getLambda$1932951190$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(328947317, true, new Function3() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$12(State.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.m8403getLambda$1275056556$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1415906867, true, new Function3() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$16(MonitorViewModel.this, $notifyEnabled$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.m8405getLambda$188097006$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.m8404getLambda$1792100879$app(), 3, null);
        if (MonitorScreen$lambda$5($recentEvents$delegate).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.m8406getLambda$562663438$app(), 3, null);
        } else {
            final List MonitorScreen$lambda$5 = MonitorScreen$lambda$5($recentEvents$delegate);
            final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$17((PermCallEvent) obj);
                }
            };
            final Function1 function12 = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$MonitorScreen$lambda$24$lambda$23$lambda$22$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((PermCallEvent) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(PermCallEvent permCallEvent) {
                    return null;
                }
            };
            LazyColumn.items(MonitorScreen$lambda$5.size(), new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$MonitorScreen$lambda$24$lambda$23$lambda$22$$inlined$items$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(MonitorScreen$lambda$5.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$MonitorScreen$lambda$24$lambda$23$lambda$22$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return Function1.this.invoke(MonitorScreen$lambda$5.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$MonitorScreen$lambda$24$lambda$23$lambda$22$$inlined$items$default$4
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
                    PermCallEvent permCallEvent = (PermCallEvent) MonitorScreen$lambda$5.get(it);
                    $composer.startReplaceGroup(-2146289728);
                    ComposerKt.sourceInformation($composer, "CN(event)*192@8024L32:MonitorScreen.kt#8u1chu");
                    MonitorScreenKt.PermCallEventItem(permCallEvent, $composer, (($dirty & 14) >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(898862544, true, new Function3() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$21(Function1.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$10(final State $isMonitoring$delegate, final MonitorViewModel $viewModel, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C84@3617L29,87@3762L75,85@3663L192:MonitorScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1082648403, $changed, -1, "com.privacyguard.ui.screen.MonitorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MonitorScreen.kt:84)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            boolean MonitorScreen$lambda$4 = MonitorScreen$lambda$4($isMonitoring$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1043024360, "CC(remember):MonitorScreen.kt#9igjgp");
            boolean changed = $composer.changed($isMonitoring$delegate) | $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$10$lambda$9$lambda$8(MonitorViewModel.this, $isMonitoring$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            MonitorToggleCard(MonitorScreen$lambda$4, (Function0) rememberedValue, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$10$lambda$9$lambda$8(MonitorViewModel $viewModel, State $isMonitoring$delegate) {
        if (MonitorScreen$lambda$4($isMonitoring$delegate)) {
            $viewModel.stopMonitor();
        } else {
            $viewModel.startMonitor();
        }
        return Unit.INSTANCE;
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$12(State $todayStats$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C95@3979L85,96@4081L30,97@4128L1126:MonitorScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(328947317, $changed, -1, "com.privacyguard.ui.screen.MonitorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MonitorScreen.kt:95)");
            }
            TextKt.m3063TextNvy7gAk("今日统计", null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(10)), $composer, 6);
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
            ComposerKt.sourceInformationMarkerStart($composer, 1382306123, "C101@4301L299,108@4621L296,115@4938L298:MonitorScreen.kt#8u1chu");
            m8421MonitorStatCardT042LqI(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), ColorKt.getPrimaryBlue(), String.valueOf(MonitorScreen$lambda$6($todayStats$delegate).getCheckCount()), "检测次数", $composer, 24960, 0);
            m8421MonitorStatCardT042LqI(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), ShieldKt.getShield(Icons.INSTANCE.getDefault()), ColorKt.getMonitorPurple(), String.valueOf(MonitorScreen$lambda$6($todayStats$delegate).getCallCount()), "发现调用", $composer, 24960, 0);
            m8421MonitorStatCardT042LqI(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), CameraAltKt.getCameraAlt(Icons.INSTANCE.getDefault()), ColorKt.getWarningOrange(), String.valueOf(MonitorScreen$lambda$6($todayStats$delegate).getAppCount()), "涉及应用", $composer, 24960, 0);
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

    /* JADX WARN: Code restructure failed: missing block: B:18:0x01c8, code lost:
    
        if (r1 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$16(final com.privacyguard.ui.viewmodel.MonitorViewModel r67, androidx.compose.runtime.State r68, androidx.compose.foundation.lazy.LazyItemScope r69, androidx.compose.runtime.Composer r70, int r71) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$16(com.privacyguard.ui.viewmodel.MonitorViewModel, androidx.compose.runtime.State, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$16$lambda$15$lambda$14$lambda$13(MonitorViewModel $viewModel, boolean it) {
        $viewModel.toggleNotify();
        return Unit.INSTANCE;
    }

    static final Object MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$17(PermCallEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPackageName() + "_" + it.getOpStr() + "_" + it.getCallTime();
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$21(final Function1 $onSwitchTab, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C197@8125L30,199@8214L18,198@8172L230,204@8419L30:MonitorScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898862544, $changed, -1, "com.privacyguard.ui.screen.MonitorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MonitorScreen.kt:197)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, 518481730, "CC(remember):MonitorScreen.kt#9igjgp");
            boolean changed = $composer.changed($onSwitchTab);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MonitorScreenKt.MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19(Function1.this);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) rememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$MonitorScreenKt.INSTANCE.m8407getLambda$585704205$app(), $composer, 805306416, 508);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MonitorScreen$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(5);
        return Unit.INSTANCE;
    }

    public static final void MonitorToggleCard(boolean isMonitoring, final Function0<Unit> onToggle, Composer $composer, final int $changed) {
        Composer $composer2;
        List listOf;
        Function0 function0;
        Function0 function02;
        Function0 function03;
        long m5086copywmQWz5c;
        long m5086copywmQWz5c2;
        long m5086copywmQWz5c3;
        final boolean z = isMonitoring;
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Composer $composer3 = $composer.startRestartGroup(-1590007340);
        ComposerKt.sourceInformation($composer3, "C(MonitorToggleCard)N(isMonitoring,onToggle)218@8790L1784:MonitorScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(z) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onToggle) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1590007340, $dirty2, -1, "com.privacyguard.ui.screen.MonitorToggleCard (MonitorScreen.kt:211)");
            }
            if (!z) {
                listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5078boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279900718L)), Color.m5078boximpl(ColorKt.getCardBackground()), Color.m5078boximpl(ColorKt.getCardBackground())});
            } else {
                m5086copywmQWz5c2 = Color.m5086copywmQWz5c(r14, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r14) : 0.3f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r14) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r14) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getMonitorPurple()) : 0.0f);
                m5086copywmQWz5c3 = Color.m5086copywmQWz5c(r14, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r14) : 0.2f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r14) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r14) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getPrimaryBlue()) : 0.0f);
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
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -546472505, "C225@8998L1570:MonitorScreen.kt#8u1chu");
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
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1748450684, "C226@9071L499,239@9584L29,240@9626L159,246@9799L30,250@9925L14,252@10037L247,248@9843L455,260@10312L30,261@10355L203:MonitorScreen.kt#8u1chu");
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
                function03 = constructor3;
                $composer3.createNode(function03);
            } else {
                function03 = constructor3;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 460307024, "C231@9312L244:MonitorScreen.kt#8u1chu");
            if (isMonitoring) {
                $composer3.startReplaceGroup(460316230);
                ComposerKt.sourceInformation($composer3, "228@9181L47,229@9249L28");
                PulseAnimationKt.m8378PulseAnimationBazWgJc(null, ColorKt.getSafeGreen(), Dp.m7896constructorimpl(14), 0, $composer3, 432, 9);
                SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer3, 6);
            } else {
                $composer3.startReplaceGroup(451225294);
            }
            $composer3.endReplaceGroup();
            TextKt.m3063TextNvy7gAk(isMonitoring ? "监测中" : "已停止", null, isMonitoring ? ColorKt.getTextPrimary() : ColorKt.getTextSecondary(), null, TextUnitKt.getSp(22), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597440, 0, 262058);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(4)), $composer3, 6);
            TextKt.m3063TextNvy7gAk(isMonitoring ? "正在实时监控敏感权限调用" : "点击下方开关开启监测", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer3, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, -2134585762, "CC(remember):MonitorScreen.kt#9igjgp");
            boolean z2 = ($dirty2 & 112) == 32;
            Object rememberedValue = $composer3.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MonitorScreenKt.MonitorToggleCard$lambda$30$lambda$29$lambda$28$lambda$27(Function0.this, ((Boolean) obj2).booleanValue());
                    }
                };
                $composer3.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            z = isMonitoring;
            $composer2 = $composer3;
            SwitchKt.Switch(z, (Function1) rememberedValue, SizeKt.m858sizeVpY3zN4(Modifier.INSTANCE, Dp.m7896constructorimpl(48), Dp.m7896constructorimpl(28)), null, false, SwitchDefaults.INSTANCE.m2950colorsV1nXRL4(ColorKt.getTextPrimary(), ColorKt.getMonitorPurple(), 0L, 0L, ColorKt.getTextSecondary(), ColorKt.getCardBackground(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer3, 221238, SwitchDefaults.$stable << 18, 65484), null, $composer3, ($dirty2 & 14) | 384, 88);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer3, 6);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r63, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r63) : 0.6f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r63) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r63) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getTextSecondary()) : 0.0f);
            TextKt.m3063TextNvy7gAk("每5秒检查一次 · 摄像头 麦克风 定位 联系人 短信", null, m5086copywmQWz5c, null, TextUnitKt.getSp(11), null, null, null, 0L, null, TextAlign.m7742boximpl(TextAlign.INSTANCE.m7749getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, $composer3, 24966, 0, 261098);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MonitorScreenKt.MonitorToggleCard$lambda$31(z, onToggle, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit MonitorToggleCard$lambda$30$lambda$29$lambda$28$lambda$27(Function0 $onToggle, boolean it) {
        $onToggle.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: MonitorStatCard-T042LqI, reason: not valid java name */
    public static final void m8421MonitorStatCardT042LqI(Modifier modifier, final ImageVector icon, final long iconColor, final String value, final String label, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long j;
        Composer $composer2;
        final Modifier modifier3;
        Modifier.Companion modifier4;
        Function0 function0;
        long m5086copywmQWz5c;
        Function0 function02;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer3 = $composer.startRestartGroup(1255891664);
        ComposerKt.sourceInformation($composer3, "C(MonitorStatCard)N(modifier,icon,iconColor:c#ui.graphics.Color,value,label)279@10736L729:MonitorScreen.kt#8u1chu");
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
                ComposerKt.traceEventStart(1255891664, $dirty, -1, "com.privacyguard.ui.screen.MonitorStatCard (MonitorScreen.kt:278)");
            }
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(modifier4, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(14));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer3, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            int $dirty2 = $dirty;
            Updater.m4366setimpl(m4358constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Modifier modifier5 = modifier4;
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -131432521, "C286@10961L310,295@11280L29,296@11318L80,297@11407L52:MonitorScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), RoundedCornerShapeKt.getCircleShape());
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
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1064638196, "C293@11194L67:MonitorScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(icon, (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), iconColor, $composer3, (($dirty2 >> 3) & 14) | 432 | (($dirty2 << 3) & 7168), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer3, 6);
            $composer2 = $composer3;
            TextKt.m3063TextNvy7gAk(value, null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(22), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, (($dirty2 >> 9) & 14) | 1597824, 0, 262058);
            TextKt.m3063TextNvy7gAk(label, null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, (($dirty2 >> 12) & 14) | 24960, 0, 262122);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MonitorScreenKt.MonitorStatCard_T042LqI$lambda$34(Modifier.this, icon, iconColor, value, label, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PermCallEventItem(final PermCallEvent event, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0 function0;
        long m5086copywmQWz5c;
        Function0 function02;
        Function0 function03;
        long m5086copywmQWz5c2;
        Function0 function04;
        Intrinsics.checkNotNullParameter(event, "event");
        Composer $composer3 = $composer.startRestartGroup(-1441077395);
        ComposerKt.sourceInformation($composer3, "C(PermCallEventItem)N(event)309@11798L1578:MonitorScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(event) ? 4 : 2;
        }
        if (!$composer3.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1441077395, $dirty, -1, "com.privacyguard.ui.screen.PermCallEventItem (MonitorScreen.kt:302)");
            }
            long permColor = getPermColor(event.getOpStr());
            ImageVector permIcon = getPermIcon(event.getOpStr());
            boolean isBackground = Intrinsics.areEqual(event.getCallType(), "后台调用");
            long callTypeColor = isBackground ? ColorKt.getDangerRed() : ColorKt.getSafeGreen();
            String callTypeLabel = isBackground ? "后台调用" : "前台使用";
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m812paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7896constructorimpl(4), 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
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
            $composer2 = $composer3;
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1436321610, "C318@12082L314,327@12405L29,328@12443L781,343@13233L137:MonitorScreen.kt#8u1chu");
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), RoundedCornerShapeKt.getCircleShape());
            m5086copywmQWz5c = Color.m5086copywmQWz5c(permColor, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(permColor) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(permColor) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(permColor) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(permColor) : 0.0f);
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1266064933, "C325@12315L71:MonitorScreen.kt#8u1chu");
            IconKt.m2511Iconww6aTOc(permIcon, (String) null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(20)), permColor, $composer3, 432, 0);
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
                $composer3.createNode(constructor3);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer3, -935410162, "C329@12496L627,341@13136L78:MonitorScreen.kt#8u1chu");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            int i12 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -897083271, "C330@12566L90,331@12673L28,332@12718L391:MonitorScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(event.getAppName(), null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(6)), $composer3, 6);
            Modifier clip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(4)));
            m5086copywmQWz5c2 = Color.m5086copywmQWz5c(callTypeColor, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(callTypeColor) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(callTypeColor) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(callTypeColor) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(callTypeColor) : 0.0f);
            Modifier m811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(BackgroundKt.m256backgroundbw27NRU$default(clip2, m5086copywmQWz5c2, null, 2, null), Dp.m7896constructorimpl(5), Dp.m7896constructorimpl(1));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4366setimpl(m4358constructorimpl5, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1387793814, "C338@12999L92:MonitorScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(callTypeLabel, null, callTypeColor, null, TextUnitKt.getSp(10), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597440, 0, 262058);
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
            TextKt.m3063TextNvy7gAk("使用了" + event.getPermissionLabel() + "权限", null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m3063TextNvy7gAk(TimeFormatter.INSTANCE.formatRelative(event.getCallTime()), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.MonitorScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MonitorScreenKt.PermCallEventItem$lambda$40(PermCallEvent.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long getPermColor(String opStr) {
        return StringsKt.contains((CharSequence) opStr, (CharSequence) "CAMERA", true) ? ColorKt.getPrimaryBlue() : StringsKt.contains((CharSequence) opStr, (CharSequence) "AUDIO", true) ? ColorKt.getWarningOrange() : StringsKt.contains((CharSequence) opStr, (CharSequence) "LOCATION", true) ? ColorKt.getSafeGreen() : StringsKt.contains((CharSequence) opStr, (CharSequence) "CONTACTS", true) ? ColorKt.getMonitorPurple() : StringsKt.contains((CharSequence) opStr, (CharSequence) "SMS", true) ? ColorKt.getDangerRed() : ColorKt.getTextSecondary();
    }

    private static final ImageVector getPermIcon(String opStr) {
        return StringsKt.contains((CharSequence) opStr, (CharSequence) "CAMERA", true) ? CameraAltKt.getCameraAlt(Icons.INSTANCE.getDefault()) : StringsKt.contains((CharSequence) opStr, (CharSequence) "AUDIO", true) ? MicKt.getMic(Icons.INSTANCE.getDefault()) : StringsKt.contains((CharSequence) opStr, (CharSequence) "LOCATION", true) ? LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault()) : StringsKt.contains((CharSequence) opStr, (CharSequence) "CONTACTS", true) ? ContactsKt.getContacts(Icons.INSTANCE.getDefault()) : StringsKt.contains((CharSequence) opStr, (CharSequence) "SMS", true) ? SmsKt.getSms(Icons.INSTANCE.getDefault()) : ShieldKt.getShield(Icons.INSTANCE.getDefault());
    }
}

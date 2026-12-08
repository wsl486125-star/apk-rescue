package com.privacyguard;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.CompareArrowsKt;
import androidx.compose.material.icons.rounded.AssessmentKt;
import androidx.compose.material.icons.rounded.HistoryKt;
import androidx.compose.material.icons.rounded.HomeKt;
import androidx.compose.material.icons.rounded.SecurityKt;
import androidx.compose.material.icons.rounded.SmartToyKt;
import androidx.compose.material.icons.rounded.VisibilityKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarItemDefaults;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.profileinstaller.ProfileVerifier;
import com.privacyguard.ui.screen.AppDetailScreenKt;
import com.privacyguard.ui.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003²\u0006\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"MainScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "app", "detailPackage", "", "selectedIndex", ""}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class MainActivityKt {
    static final Unit MainScreen$lambda$24(int i, Composer composer, int i2) {
        MainScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$6(int i, Composer composer, int i2) {
        MainScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MainScreen(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1284498357);
        ComposerKt.sourceInformation($composer2, "C(MainScreen)69@2803L33,69@2786L50,79@3059L24,79@3042L41,81@3132L30,82@3200L34,97@4093L1248,127@5348L163,94@3978L1533:MainActivity.kt#5eglm2");
        if ($composer2.shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1284498357, $changed, -1, "com.privacyguard.MainScreen (MainActivity.kt:68)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1747304756, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableState detailPackage$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, $composer2, 48);
            if (MainScreen$lambda$2(detailPackage$delegate) != null) {
                $composer2.startReplaceGroup(1668196389);
                ComposerKt.sourceInformation($composer2, "74@2960L24,72@2879L115");
                String MainScreen$lambda$2 = MainScreen$lambda$2(detailPackage$delegate);
                Intrinsics.checkNotNull(MainScreen$lambda$2);
                ComposerKt.sourceInformationMarkerStart($composer2, -1747299741, "CC(remember):MainActivity.kt#9igjgp");
                boolean changed = $composer2.changed(detailPackage$delegate);
                Object rememberedValue2 = $composer2.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MainScreen$lambda$5$lambda$4(MutableState.this);
                        }
                    };
                    $composer2.updateRememberedValue(obj2);
                    rememberedValue2 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AppDetailScreenKt.AppDetailScreen(MainScreen$lambda$2, (Function0) rememberedValue2, null, $composer2, 0, 4);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return MainActivityKt.MainScreen$lambda$6($changed, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(1665344823);
            $composer2.endReplaceGroup();
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1747296573, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue3 = $composer2.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableIntState mutableIntStateOf;
                        mutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                        return mutableIntStateOf;
                    }
                };
                $composer2.updateRememberedValue(obj3);
                rememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableIntState selectedIndex$delegate = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue3, $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, -1747294231, "CC(remember):MainActivity.kt#9igjgp");
            boolean changed2 = $composer2.changed(detailPackage$delegate);
            Object rememberedValue4 = $composer2.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj4 = new Function1() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return MainActivityKt.MainScreen$lambda$12$lambda$11(MutableState.this, (String) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj4);
                rememberedValue4 = obj4;
            }
            final Function1 onNavigateToDetail = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1747292051, "CC(remember):MainActivity.kt#9igjgp");
            boolean changed3 = $composer2.changed(selectedIndex$delegate);
            Object rememberedValue5 = $composer2.rememberedValue();
            if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object obj5 = new Function1() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return MainActivityKt.MainScreen$lambda$14$lambda$13(MutableIntState.this, ((Integer) obj6).intValue());
                    }
                };
                $composer2.updateRememberedValue(obj5);
                rememberedValue5 = obj5;
            }
            final Function1 onSwitchTab = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final List items = CollectionsKt.listOf((Object[]) new BottomNavItem[]{new BottomNavItem("首页", HomeKt.getHome(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.getLambda$1061076439$app(), null, 8, null), new BottomNavItem("扫描", SecurityKt.getSecurity(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.getLambda$1576596888$app(), null, 8, null), new BottomNavItem("监测", VisibilityKt.getVisibility(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.getLambda$2092117337$app(), new Function2<Composer, Integer, Color>() { // from class: com.privacyguard.MainActivityKt$MainScreen$items$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return m8374invoke6MYuD4A(composer, num.intValue());
                }

                /* renamed from: invoke-6MYuD4A, reason: not valid java name */
                public final Color m8374invoke6MYuD4A(Composer $composer3, int $changed2) {
                    $composer3.startReplaceGroup(1337990157);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1337990157, $changed2, -1, "com.privacyguard.MainScreen.<anonymous> (MainActivity.kt:87)");
                    }
                    long monitorPurple = ColorKt.getMonitorPurple();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer3.endReplaceGroup();
                    return Color.m5078boximpl(monitorPurple);
                }
            }), new BottomNavItem("报告", AssessmentKt.getAssessment(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.m8371getLambda$1687329510$app(), null, 8, null), new BottomNavItem("对比", CompareArrowsKt.getCompareArrows(Icons.AutoMirrored.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.m8369getLambda$1171809061$app(), null, 8, null), new BottomNavItem("日志", HistoryKt.getHistory(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.m8372getLambda$656288612$app(), null, 8, null), new BottomNavItem("AI助手", SmartToyKt.getSmartToy(Icons.Rounded.INSTANCE), ComposableSingletons$MainActivityKt.INSTANCE.m8370getLambda$140768163$app(), new Function2<Composer, Integer, Color>() { // from class: com.privacyguard.MainActivityKt$MainScreen$items$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return m8375invoke6MYuD4A(composer, num.intValue());
                }

                /* renamed from: invoke-6MYuD4A, reason: not valid java name */
                public final Color m8375invoke6MYuD4A(Composer $composer3, int $changed2) {
                    $composer3.startReplaceGroup(-894895343);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-894895343, $changed2, -1, "com.privacyguard.MainScreen.<anonymous> (MainActivity.kt:91)");
                    }
                    long monitorPurple = ColorKt.getMonitorPurple();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer3.endReplaceGroup();
                    return Color.m5078boximpl(monitorPurple);
                }
            })});
            ScaffoldKt.m2756ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ComposableLambdaKt.rememberComposableLambda(-1865625690, true, new Function2() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return MainActivityKt.MainScreen$lambda$21(items, selectedIndex$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), null, null, 0, ColorKt.getBackgroundColor(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1015663844, true, new Function3() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                    return MainActivityKt.MainScreen$lambda$23(items, onNavigateToDetail, onSwitchTab, selectedIndex$delegate, (PaddingValues) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                }
            }, $composer2, 54), $composer2, 805306758, 442);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup2 = $composer2.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return MainActivityKt.MainScreen$lambda$24($changed, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    private static final String MainScreen$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit MainScreen$lambda$5$lambda$4(MutableState $detailPackage$delegate) {
        $detailPackage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final int MainScreen$lambda$9(MutableIntState $selectedIndex$delegate) {
        return $selectedIndex$delegate.getIntValue();
    }

    static final Unit MainScreen$lambda$12$lambda$11(MutableState $detailPackage$delegate, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        $detailPackage$delegate.setValue(pkg);
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$14$lambda$13(MutableIntState $selectedIndex$delegate, int index) {
        $selectedIndex$delegate.setIntValue(index);
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$21(final List $items, final MutableIntState $selectedIndex$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C101@4228L1103,98@4107L1224:MainActivity.kt#5eglm2");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1865625690, $changed, -1, "com.privacyguard.MainScreen.<anonymous> (MainActivity.kt:98)");
            }
            NavigationBarKt.m2625NavigationBarHsRjFd4(null, ColorKt.getCardBackground(), ColorKt.getPrimaryBlue(), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1428393697, true, new Function3() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.MainScreen$lambda$21$lambda$20($items, $selectedIndex$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 25);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$21$lambda$20(List $items, final MutableIntState $selectedIndex$delegate, RowScope NavigationBar, Composer $composer, int $changed) {
        long m5086copywmQWz5c;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(NavigationBar, "$this$NavigationBar");
        ComposerKt.sourceInformation(composer, "C*103@4320L14,120@5167L110,119@5081L25,105@4405L305,112@4744L242,104@4355L944:MainActivity.kt#5eglm2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed(NavigationBar) ? 4 : 2;
        }
        boolean z = true;
        if (composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1428393697, $dirty, -1, "com.privacyguard.MainScreen.<anonymous>.<anonymous> (MainActivity.kt:102)");
            }
            int i = 0;
            for (Object obj : $items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final BottomNavItem bottomNavItem = (BottomNavItem) obj;
                final Color invoke = bottomNavItem.getTintOverride().invoke(composer, 0);
                boolean z2 = MainScreen$lambda$9($selectedIndex$delegate) == i ? z : false;
                int $dirty2 = $dirty;
                NavigationBarItemDefaults navigationBarItemDefaults = NavigationBarItemDefaults.INSTANCE;
                m5086copywmQWz5c = Color.m5086copywmQWz5c(r12, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r12) : 0.15f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r12) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r12) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getPrimaryBlue()) : 0.0f);
                final int i3 = i;
                NavigationBarItemColors m2623colors69fazGs = navigationBarItemDefaults.m2623colors69fazGs(0L, 0L, m5086copywmQWz5c, 0L, 0L, 0L, 0L, $composer, NavigationBarItemDefaults.$stable << 21, 123);
                ComposerKt.sourceInformationMarkerStart($composer, 368063036, "CC(remember):MainActivity.kt#9igjgp");
                boolean changed = $composer.changed($selectedIndex$delegate) | $composer.changed(i3);
                Object rememberedValue = $composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MainScreen$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(i3, $selectedIndex$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    rememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                NavigationBarKt.NavigationBarItem(NavigationBar, z2, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1866583688, true, new Function2() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return MainActivityKt.MainScreen$lambda$21$lambda$20$lambda$19$lambda$17(BottomNavItem.this, i3, invoke, $selectedIndex$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), null, false, ComposableLambdaKt.rememberComposableLambda(-109257755, true, new Function2() { // from class: com.privacyguard.MainActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return MainActivityKt.MainScreen$lambda$21$lambda$20$lambda$19$lambda$18(BottomNavItem.this, i3, invoke, $selectedIndex$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), false, m2623colors69fazGs, null, $composer, ($dirty2 & 14) | 1575936, 344);
                composer = $composer;
                z = true;
                i = i2;
                $dirty = $dirty2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$21$lambda$20$lambda$19$lambda$17(BottomNavItem $item, int $index, Color $tint, MutableIntState $selectedIndex$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C106@4435L249:MainActivity.kt#5eglm2");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1866583688, $changed, -1, "com.privacyguard.MainScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:106)");
            }
            IconKt.m2511Iconww6aTOc($item.getIcon(), $item.getLabel(), (Modifier) null, $index == MainScreen$lambda$9($selectedIndex$delegate) ? $tint != null ? $tint.m5098unboximpl() : ColorKt.getPrimaryBlue() : ColorKt.getTextSecondary(), $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$21$lambda$20$lambda$19$lambda$18(BottomNavItem $item, int $index, Color $tint, MutableIntState $selectedIndex$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C113@4774L186:MainActivity.kt#5eglm2");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109257755, $changed, -1, "com.privacyguard.MainScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:113)");
            }
            TextKt.m3063TextNvy7gAk($item.getLabel(), null, $index == MainScreen$lambda$9($selectedIndex$delegate) ? $tint != null ? $tint.m5098unboximpl() : ColorKt.getPrimaryBlue() : ColorKt.getTextSecondary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(int $index, MutableIntState $selectedIndex$delegate) {
        $selectedIndex$delegate.setIntValue($index);
        return Unit.INSTANCE;
    }

    static final Unit MainScreen$lambda$23(List $items, Function1 $onNavigateToDetail, Function1 $onSwitchTab, MutableIntState $selectedIndex$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation($composer, "CN(innerPadding)128@5374L131:MainActivity.kt#5eglm2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(innerPadding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1015663844, $dirty, -1, "com.privacyguard.MainScreen.<anonymous> (MainActivity.kt:128)");
            }
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, innerPadding);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, padding);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 976832293, "C129@5456L39:MainActivity.kt#5eglm2");
            ((BottomNavItem) $items.get(MainScreen$lambda$9($selectedIndex$delegate))).getScreen().invoke($onNavigateToDetail, $onSwitchTab, $composer, 0);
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
}

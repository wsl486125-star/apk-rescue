package com.privacyguard.ui.screen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ShieldKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.graphics.drawable.DrawableKt;
import com.privacyguard.data.model.AppInfo;
import com.privacyguard.data.model.RiskLevel;
import com.privacyguard.data.model.ScanProgress;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.ScanUiState;
import com.privacyguard.ui.viewmodel.ScanViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ScanScreen.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u000b²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002"}, d2 = {"ScanScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/ScanViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/ScanViewModel;Landroidx/compose/runtime/Composer;II)V", "AppScanListItem", "app", "Lcom/privacyguard/data/model/AppInfo;", "onClick", "Lkotlin/Function0;", "(Lcom/privacyguard/data/model/AppInfo;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "uiState", "Lcom/privacyguard/ui/viewmodel/ScanUiState;", "iconBitmap", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class ScanScreenKt {

    /* compiled from: ScanScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RiskLevel.values().length];
            try {
                iArr[RiskLevel.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RiskLevel.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RiskLevel.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AppScanListItem$lambda$41(AppInfo appInfo, Function0 function0, int i, Composer composer, int i2) {
        AppScanListItem(appInfo, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$28(Function1 function1, Function1 function12, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        ScanScreen(function1, function12, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x088a, code lost:
    
        if (r3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0921, code lost:
    
        if (r8 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0c00  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0b9f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x09f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ScanScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r139, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r140, com.privacyguard.ui.viewmodel.ScanViewModel r141, androidx.compose.runtime.Composer r142, final int r143, final int r144) {
        /*
            Method dump skipped, instructions count: 3107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.ScanScreenKt.ScanScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.ScanViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final ScanUiState ScanScreen$lambda$4(State<ScanUiState> state) {
        return (ScanUiState) state.getValue();
    }

    static final Unit ScanScreen$lambda$27$lambda$6$lambda$5(ScanViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.search(it);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$15$lambda$8$lambda$7(ScanViewModel $viewModel) {
        $viewModel.filterByRisk(null);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$15$lambda$10$lambda$9(ScanViewModel $viewModel) {
        $viewModel.filterByRisk(RiskLevel.HIGH);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$15$lambda$12$lambda$11(ScanViewModel $viewModel) {
        $viewModel.filterByRisk(RiskLevel.MEDIUM);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$15$lambda$14$lambda$13(ScanViewModel $viewModel) {
        $viewModel.filterByRisk(RiskLevel.LOW);
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$17$lambda$16(ScanViewModel $viewModel) {
        $viewModel.startScan();
        return Unit.INSTANCE;
    }

    static final Unit ScanScreen$lambda$27$lambda$18(State $uiState$delegate, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C146@6318L32,147@6363L28,148@6404L71:ScanScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1807931587, $changed, -1, "com.privacyguard.ui.screen.ScanScreen.<anonymous>.<anonymous> (ScanScreen.kt:146)");
            }
            IconKt.m2511Iconww6aTOc(ShieldKt.getShield(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            TextKt.m3063TextNvy7gAk(ScanScreen$lambda$4($uiState$delegate).isScanning() ? "扫描中..." : "开始扫描", null, ColorKt.getTextPrimary(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final float ScanScreen$lambda$27$lambda$20$lambda$19(State $uiState$delegate) {
        ScanProgress p = ScanScreen$lambda$4($uiState$delegate).getProgress();
        Intrinsics.checkNotNull(p);
        if (p.getTotal() > 0) {
            return p.getCurrent() / p.getTotal();
        }
        return 0.0f;
    }

    static final Unit ScanScreen$lambda$27$lambda$26$lambda$25(State $uiState$delegate, final Function1 $onNavigateToDetail, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List filteredList = ScanScreen$lambda$4($uiState$delegate).getFilteredList();
        final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.ScanScreenKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScanScreenKt.ScanScreen$lambda$27$lambda$26$lambda$25$lambda$22((AppInfo) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.privacyguard.ui.screen.ScanScreenKt$ScanScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((AppInfo) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(AppInfo appInfo) {
                return null;
            }
        };
        LazyColumn.items(filteredList.size(), new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.ScanScreenKt$ScanScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke(filteredList.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.ScanScreenKt$ScanScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke(filteredList.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.ScanScreenKt$ScanScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$4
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
                final AppInfo appInfo = (AppInfo) filteredList.get(it);
                $composer.startReplaceGroup(499632240);
                ComposerKt.sourceInformation($composer, "CN(app)*179@7704L39,179@7667L77:ScanScreen.kt#8u1chu");
                ComposerKt.sourceInformationMarkerStart($composer, -2062091667, "CC(remember):ScanScreen.kt#9igjgp");
                boolean changed = $composer.changed($onNavigateToDetail) | $composer.changedInstance(appInfo);
                Object rememberedValue = $composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function13 = $onNavigateToDetail;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.privacyguard.ui.screen.ScanScreenKt$ScanScreen$3$7$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function13.invoke(appInfo.getPackageName());
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ScanScreenKt.AppScanListItem(appInfo, (Function0) rememberedValue, $composer, (i >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    static final Object ScanScreen$lambda$27$lambda$26$lambda$25$lambda$22(AppInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPackageName();
    }

    public static final void AppScanListItem(final AppInfo app, final Function0<Unit> onClick, Composer $composer, final int $changed) {
        Composer $composer2;
        long dangerRed;
        Function0 function0;
        Function0 function02;
        Composer composer;
        Function0 function03;
        long m5086copywmQWz5c;
        Function0 function04;
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(1863184051);
        ComposerKt.sourceInformation($composer3, "C(AppScanListItem)N(app,onClick)188@7915L59,189@8006L7,191@8053L271,191@8019L305,212@8663L13,207@8494L1813:ScanScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(app) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onClick) ? 32 : 16;
        }
        if (!$composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1863184051, $dirty, -1, "com.privacyguard.ui.screen.AppScanListItem (ScanScreen.kt:187)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, -481485554, "CC(remember):ScanScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState iconBitmap$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) consume;
            String packageName = app.getPackageName();
            ComposerKt.sourceInformationMarkerStart($composer3, -481480926, "CC(remember):ScanScreen.kt#9igjgp");
            boolean changedInstance = $composer3.changedInstance(context) | $composer3.changedInstance(app);
            Object rememberedValue2 = $composer3.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.ScanScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ScanScreenKt.AppScanListItem$lambda$34$lambda$33(context, app, iconBitmap$delegate, (DisposableEffectScope) obj2);
                    }
                };
                $composer3.updateRememberedValue(obj);
                rememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(packageName, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, $composer3, 0);
            switch (WhenMappings.$EnumSwitchMapping$0[app.getRiskLevel().ordinal()]) {
                case 1:
                    dangerRed = ColorKt.getDangerRed();
                    break;
                case 2:
                    dangerRed = ColorKt.getWarningOrange();
                    break;
                case 3:
                    dangerRed = ColorKt.getSafeGreen();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            long badgeColor = dangerRed;
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), ColorKt.getCardBackground(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -481461664, "CC(remember):ScanScreen.kt#9igjgp");
            boolean z = ($dirty & 112) == 32;
            Object rememberedValue3 = $composer3.rememberedValue();
            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.privacyguard.ui.screen.ScanScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScanScreenKt.AppScanListItem$lambda$36$lambda$35(Function0.this);
                    }
                };
                $composer3.updateRememberedValue(obj2);
                rememberedValue3 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(ClickableKt.m291clickableoSLSa3U$default(m256backgroundbw27NRU$default, false, null, null, null, (Function0) rememberedValue3, 15, null), Dp.m7896constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            $composer2 = $composer3;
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
            Updater.m4366setimpl(m4358constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1979235616, "C216@8777L808,241@9595L29,243@9634L322,248@9966L335:ScanScreen.kt#8u1chu");
            Modifier m256backgroundbw27NRU$default2 = BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(44)), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), ColorKt.getBackgroundColor(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer3, m256backgroundbw27NRU$default2);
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1835171461, "C:ScanScreen.kt#8u1chu");
            Bitmap AppScanListItem$lambda$30 = AppScanListItem$lambda$30(iconBitmap$delegate);
            if (AppScanListItem$lambda$30 != null) {
                $composer3.startReplaceGroup(1835210396);
                ComposerKt.sourceInformation($composer3, "225@9104L225");
                composer = $composer3;
                ImageKt.m313Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(AppScanListItem$lambda$30), null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer, 25008, 232);
                composer.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1835497239);
                ComposerKt.sourceInformation($composer3, "232@9367L194");
                TextKt.m3063TextNvy7gAk(StringsKt.take(app.getAppName(), 1), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
                composer = $composer3;
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer3, 6);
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
            ComposerKt.sourceInformationMarkerStart($composer3, -1838084633, "C244@9687L136,245@9836L110:ScanScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(app.getAppName(), null, ColorKt.getTextPrimary(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7807getEllipsisgIe3tQ8(), false, 1, 0, null, null, $composer3, 1597824, 24960, 241578);
            TextKt.m3063TextNvy7gAk(app.getPackageName(), null, ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7807getEllipsisgIe3tQ8(), false, 1, 0, null, null, $composer3, 24960, 24960, 241642);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier clip = ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(36)), RoundedCornerShapeKt.getCircleShape());
            m5086copywmQWz5c = Color.m5086copywmQWz5c(badgeColor, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(badgeColor) : 0.2f, (r12 & 2) != 0 ? Color.m5094getRedimpl(badgeColor) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(badgeColor) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(badgeColor) : 0.0f);
            Modifier m256backgroundbw27NRU$default3 = BackgroundKt.m256backgroundbw27NRU$default(clip, m5086copywmQWz5c, null, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier($composer3, m256backgroundbw27NRU$default3);
            Function0 constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function04 = constructor4;
                $composer3.createNode(function04);
            } else {
                function04 = constructor4;
                $composer3.useNode();
            }
            Composer m4358constructorimpl4 = Updater.m4358constructorimpl($composer3);
            Updater.m4366setimpl(m4358constructorimpl4, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4366setimpl(m4358constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4362initimpl(m4358constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4364reconcileimpl(m4358constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4366setimpl(m4358constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 608325365, "C255@10199L92:ScanScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(String.valueOf(app.getRiskScore()), null, badgeColor, null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597440, 0, 262058);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.ScanScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ScanScreenKt.AppScanListItem$lambda$41(AppInfo.this, onClick, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final Bitmap AppScanListItem$lambda$30(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    static final DisposableEffectResult AppScanListItem$lambda$34$lambda$33(Context $context, AppInfo $app, MutableState $iconBitmap$delegate, DisposableEffectScope DisposableEffect) {
        Drawable icon;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        try {
            icon = $context.getPackageManager().getApplicationIcon($app.getPackageName());
        } catch (Exception e) {
            icon = null;
        }
        $iconBitmap$delegate.setValue(icon != null ? DrawableKt.toBitmap(icon, 48, 48, Bitmap.Config.ARGB_8888) : null);
        return new DisposableEffectResult() { // from class: com.privacyguard.ui.screen.ScanScreenKt$AppScanListItem$lambda$34$lambda$33$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    static final Unit AppScanListItem$lambda$36$lambda$35(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }
}

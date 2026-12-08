package com.privacyguard.ui.screen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.window.core.layout.WindowSizeClass;
import com.privacyguard.data.model.HighRiskApp;
import com.privacyguard.data.model.PermCallEvent;
import com.privacyguard.data.model.ScanProgress;
import com.privacyguard.ui.component.GradientCardKt;
import com.privacyguard.ui.viewmodel.HomeStats;
import com.privacyguard.ui.viewmodel.HomeViewModel;
import com.privacyguard.ui.viewmodel.MonitorViewModel;
import com.privacyguard.ui.viewmodel.ScanUiState;
import com.privacyguard.ui.viewmodel.ScanViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aW\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a9\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u000f²\u0006\n\u0010\u0016\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001bX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002"}, d2 = {"HomeScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "homeViewModel", "Lcom/privacyguard/ui/viewmodel/HomeViewModel;", "monitorViewModel", "Lcom/privacyguard/ui/viewmodel/MonitorViewModel;", "scanViewModel", "Lcom/privacyguard/ui/viewmodel/ScanViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/HomeViewModel;Lcom/privacyguard/ui/viewmodel/MonitorViewModel;Lcom/privacyguard/ui/viewmodel/ScanViewModel;Landroidx/compose/runtime/Composer;II)V", "HomeHighRiskItem", "app", "Lcom/privacyguard/data/model/HighRiskApp;", "rank", "onClick", "Lkotlin/Function0;", "onOpenSettings", "(Lcom/privacyguard/data/model/HighRiskApp;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "healthScore", "healthLabel", "statsData", "Lcom/privacyguard/ui/viewmodel/HomeStats;", "top3HighRiskApps", "", "isMonitoring", "", "recentEvents", "Lcom/privacyguard/data/model/PermCallEvent;", "uiState", "Lcom/privacyguard/ui/viewmodel/ScanUiState;", "iconBitmap", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class HomeScreenKt {
    static final Unit HomeHighRiskItem$lambda$80(HighRiskApp highRiskApp, int i, Function0 function0, Function0 function02, int i2, Composer composer, int i3) {
        HomeHighRiskItem(highRiskApp, i, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$68(Function1 function1, Function1 function12, HomeViewModel homeViewModel, MonitorViewModel monitorViewModel, ScanViewModel scanViewModel, int i, int i2, Composer composer, int i3) {
        HomeScreen(function1, function12, homeViewModel, monitorViewModel, scanViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x04bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HomeScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r35, com.privacyguard.ui.viewmodel.HomeViewModel r36, com.privacyguard.ui.viewmodel.MonitorViewModel r37, com.privacyguard.ui.viewmodel.ScanViewModel r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.HomeViewModel, com.privacyguard.ui.viewmodel.MonitorViewModel, com.privacyguard.ui.viewmodel.ScanViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final int HomeScreen$lambda$4(State<Integer> state) {
        return ((Number) state.getValue()).intValue();
    }

    private static final String HomeScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final HomeStats HomeScreen$lambda$6(State<HomeStats> state) {
        return (HomeStats) state.getValue();
    }

    private static final List<HighRiskApp> HomeScreen$lambda$7(State<? extends List<HighRiskApp>> state) {
        return (List) state.getValue();
    }

    private static final boolean HomeScreen$lambda$8(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final List<PermCallEvent> HomeScreen$lambda$9(State<? extends List<PermCallEvent>> state) {
        return (List) state.getValue();
    }

    private static final ScanUiState HomeScreen$lambda$10(State<ScanUiState> state) {
        return (ScanUiState) state.getValue();
    }

    static final Unit HomeScreen$lambda$67$lambda$66(final Context $context, final State $healthScore$delegate, final float $strokeWidthPx, final State $healthLabel$delegate, final Function1 $onSwitchTab, final State $statsData$delegate, final State $isMonitoring$delegate, final MonitorViewModel $monitorViewModel, final State $recentEvents$delegate, final State $top3HighRiskApps$delegate, final Function1 $onNavigateToDetail, final State $uiState$delegate, final ScanViewModel $scanViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1068511471, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$17($context, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8395getLambda$1265785704$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(844905655, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$24(State.this, $strokeWidthPx, $healthLabel$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8396getLambda$1339370282$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(771321077, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$40(Function1.this, $statsData$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8397getLambda$1412954860$app(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(697736499, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$48(State.this, $monitorViewModel, $recentEvents$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        if (!HomeScreen$lambda$7($top3HighRiskApps$delegate).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$712449780$app(), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-161819811, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$52(Function1.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyListScope.items$default(LazyColumn, HomeScreen$lambda$7($top3HighRiskApps$delegate).size(), null, null, ComposableLambdaKt.composableLambdaInstance(717249291, true, new Function4() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$58(Function1.this, $top3HighRiskApps$delegate, $context, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 6, null);
        }
        if (HomeScreen$lambda$10($uiState$delegate).isScanning()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(156312925, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$61(State.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1486539438, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$65(ScanViewModel.this, $uiState$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x01aa, code lost:
    
        if (r1 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$17(final android.content.Context r55, androidx.compose.foundation.lazy.LazyItemScope r56, androidx.compose.runtime.Composer r57, int r58) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$17(android.content.Context, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$17$lambda$16$lambda$15$lambda$14(Context $context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + $context.getPackageName()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$24(final State $healthScore$delegate, final float $strokeWidthPx, final State $healthLabel$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C137@5975L1773,132@5770L1978:HomeScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(844905655, $changed, -1, "com.privacyguard.ui.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:132)");
            }
            GradientCardKt.m8377GradientCardPEIptTM(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.Color(4279903102L), com.privacyguard.ui.theme.ColorKt.getPrimaryBlue(), Dp.m7896constructorimpl(20), ComposableLambdaKt.rememberComposableLambda(1871247014, true, new Function2() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$24$lambda$23(State.this, $strokeWidthPx, $healthLabel$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 28086, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x02f3, code lost:
    
        if (r7 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$24$lambda$23(androidx.compose.runtime.State r108, final float r109, androidx.compose.runtime.State r110, androidx.compose.runtime.Composer r111, int r112) {
        /*
            Method dump skipped, instructions count: 1333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$24$lambda$23(androidx.compose.runtime.State, float, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(long, float, float, float, float, int, java.lang.Object):long
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:79)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:49)
        Caused by: java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1685)
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1660)
        	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:141)
        	at jadx.core.dex.instructions.args.SSAVar.use(SSAVar.java:134)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:92)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1122)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1131)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:118)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:77)
        	... 1 more
        */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19$lambda$18(float r27, float r28, androidx.compose.ui.graphics.drawscope.DrawScope r29) {
        /*
            java.lang.String r0 = "$this$Canvas"
            r1 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 1073741824(0x40000000, float:2.0)
            float r2 = r27 / r0
            float r0 = r27 / r0
            r3 = 0
            r4 = r0
            r5 = r2
            r6 = 0
            int r7 = java.lang.Float.floatToRawIntBits(r5)
            long r7 = (long) r7
            int r9 = java.lang.Float.floatToRawIntBits(r4)
            long r9 = (long) r9
            r11 = 32
            long r12 = r7 << r11
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r16 = r9 & r14
            long r4 = r12 | r16
            long r7 = androidx.compose.ui.geometry.Offset.m4835constructorimpl(r4)
            long r2 = r1.mo5662getSizeNHjbRc()
            r0 = 0
            r4 = r2
            r6 = 0
            long r9 = r4 >> r11
            int r9 = (int) r9
            r10 = 0
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r9 = r9 - r27
            long r2 = r1.mo5662getSizeNHjbRc()
            r0 = 0
            r4 = r2
            r6 = 0
            long r12 = r4 & r14
            int r10 = (int) r12
            r12 = 0
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r10 = r10 - r27
            r0 = 0
            r2 = r10
            r3 = r9
            r4 = 0
            int r5 = java.lang.Float.floatToRawIntBits(r3)
            long r5 = (long) r5
            int r12 = java.lang.Float.floatToRawIntBits(r2)
            long r12 = (long) r12
            long r16 = r5 << r11
            long r14 = r14 & r12
            long r2 = r16 | r14
            long r9 = androidx.compose.ui.geometry.Size.m4903constructorimpl(r2)
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.INSTANCE
            long r11 = r0.m5125getWhite0d7_KjU()
            r17 = 14
            r18 = 0
            r13 = 1050253722(0x3e99999a, float:0.3)
            r14 = 0
            r15 = 0
            r16 = 0
            long r2 = androidx.compose.ui.graphics.Color.m5087copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            androidx.compose.ui.graphics.drawscope.Stroke r11 = new androidx.compose.ui.graphics.drawscope.Stroke
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.INSTANCE
            int r14 = r0.m5463getRoundKaPHkGw()
            r17 = 26
            r13 = 0
            r15 = 0
            r16 = 0
            r12 = r27
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r12 = r11
            androidx.compose.ui.graphics.drawscope.DrawStyle r12 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r12
            r15 = 832(0x340, float:1.166E-42)
            r4 = 1124532224(0x43070000, float:135.0)
            r5 = 1132920832(0x43870000, float:270.0)
            r6 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            androidx.compose.ui.graphics.drawscope.DrawScope.m5641drawArcyD3GUKo$default(r1, r2, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.INSTANCE
            long r2 = r0.m5125getWhite0d7_KjU()
            androidx.compose.ui.graphics.drawscope.Stroke r19 = new androidx.compose.ui.graphics.drawscope.Stroke
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.INSTANCE
            int r22 = r0.m5463getRoundKaPHkGw()
            r25 = 26
            r26 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r20 = r27
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            r12 = r19
            androidx.compose.ui.graphics.drawscope.DrawStyle r12 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r12
            r5 = r28
            androidx.compose.ui.graphics.drawscope.DrawScope.m5641drawArcyD3GUKo$default(r1, r2, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19$lambda$18(float, float, androidx.compose.ui.graphics.drawscope.DrawScope):kotlin.Unit");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x02b3, code lost:
    
        if (r1 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0466, code lost:
    
        if (r12 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x074d, code lost:
    
        if (r1 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$40(final kotlin.jvm.functions.Function1 r105, androidx.compose.runtime.State r106, androidx.compose.foundation.lazy.LazyItemScope r107, androidx.compose.runtime.Composer r108, int r109) {
        /*
            Method dump skipped, instructions count: 2707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$40(kotlin.jvm.functions.Function1, androidx.compose.runtime.State, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$40$lambda$39$lambda$31$lambda$26$lambda$25(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(1);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$40$lambda$39$lambda$31$lambda$29$lambda$28(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(2);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(3);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$40$lambda$39$lambda$38$lambda$36$lambda$35(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x068a, code lost:
    
        if (r0 == null) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$48(final androidx.compose.runtime.State r109, final com.privacyguard.ui.viewmodel.MonitorViewModel r110, androidx.compose.runtime.State r111, androidx.compose.foundation.lazy.LazyItemScope r112, androidx.compose.runtime.Composer r113, int r114) {
        /*
            Method dump skipped, instructions count: 1889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$48(androidx.compose.runtime.State, com.privacyguard.ui.viewmodel.MonitorViewModel, androidx.compose.runtime.State, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$48$lambda$42$lambda$41(MonitorViewModel $monitorViewModel, State $isMonitoring$delegate) {
        if (HomeScreen$lambda$8($isMonitoring$delegate)) {
            $monitorViewModel.stopMonitor();
        } else {
            $monitorViewModel.startMonitor();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0193, code lost:
    
        if (r1 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$67$lambda$66$lambda$52(final kotlin.jvm.functions.Function1 r56, androidx.compose.foundation.lazy.LazyItemScope r57, androidx.compose.runtime.Composer r58, int r59) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$52(kotlin.jvm.functions.Function1, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$52$lambda$51$lambda$50$lambda$49(Function1 $onSwitchTab) {
        $onSwitchTab.invoke(1);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$58(final Function1 $onNavigateToDetail, final State $top3HighRiskApps$delegate, final Context $context, LazyItemScope items, final int index, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation($composer, "CN(index)244@12150L67,245@12256L260,242@12033L501,251@12551L29:HomeScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (!$composer.shouldExecute(($dirty2 & 145) != 144, $dirty2 & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(717249291, $dirty2, -1, "com.privacyguard.ui.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:242)");
            }
            HighRiskApp highRiskApp = HomeScreen$lambda$7($top3HighRiskApps$delegate).get(index);
            int i = index + 1;
            ComposerKt.sourceInformationMarkerStart($composer, 2081805966, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changed = $composer.changed($onNavigateToDetail) | $composer.changed($top3HighRiskApps$delegate) | (($dirty2 & 112) == 32);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$58$lambda$54$lambda$53(Function1.this, index, $top3HighRiskApps$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 2081809551, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($context) | $composer.changed($top3HighRiskApps$delegate) | (($dirty2 & 112) == 32);
            Object rememberedValue2 = $composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$58$lambda$57$lambda$56($context, index, $top3HighRiskApps$delegate);
                    }
                };
                $composer.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            HomeHighRiskItem(highRiskApp, i, function0, (Function0) rememberedValue2, $composer, 0);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(6)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$58$lambda$54$lambda$53(Function1 $onNavigateToDetail, int $index, State $top3HighRiskApps$delegate) {
        $onNavigateToDetail.invoke(HomeScreen$lambda$7($top3HighRiskApps$delegate).get($index).getAppInfo().getPackageName());
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$58$lambda$57$lambda$56(Context $context, int $index, State $top3HighRiskApps$delegate) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + HomeScreen$lambda$7($top3HighRiskApps$delegate).get($index).getAppInfo().getPackageName()));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$61(State $uiState$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function02;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C258@12693L30,259@12740L751:HomeScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(156312925, $changed, -1, "com.privacyguard.ui.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:258)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer, 6);
            Modifier m810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), com.privacyguard.ui.theme.ColorKt.getCardBackground(), null, 2, null), Dp.m7896constructorimpl(16));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, m810padding3ABfNKs);
            Function0 constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2026939278, "C261@12933L88,262@13042L29,263@13092L381:HomeScreen.kt#8u1chu");
            ProgressIndicatorKt.m2718CircularProgressIndicator4lLiAd8(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(24)), com.privacyguard.ui.theme.ColorKt.getPrimaryBlue(), Dp.m7896constructorimpl(2), 0L, 0, 0.0f, $composer, 438, 56);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(12)), $composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier($composer, weight$default);
            Function0 constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i6 = ((0 >> 6) & 112) | 6;
            Composer composer = $composer;
            ComposerKt.sourceInformationMarkerStart(composer, -1605202417, "C264@13146L88:HomeScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk("正在扫描应用...", null, com.privacyguard.ui.theme.ColorKt.getTextPrimary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597830, 0, 262058);
            if (HomeScreen$lambda$10($uiState$delegate).getProgress() != null) {
                composer.startReplaceGroup(-1605064995);
                ComposerKt.sourceInformation(composer, "266@13319L106");
                ScanProgress progress = HomeScreen$lambda$10($uiState$delegate).getProgress();
                Intrinsics.checkNotNull(progress);
                int current = progress.getCurrent();
                ScanProgress progress2 = HomeScreen$lambda$10($uiState$delegate).getProgress();
                Intrinsics.checkNotNull(progress2);
                TextKt.m3063TextNvy7gAk(current + "/" + progress2.getTotal(), null, com.privacyguard.ui.theme.ColorKt.getTextSecondary(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer = composer;
            } else {
                composer.startReplaceGroup(-1618253697);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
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
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$65(final ScanViewModel $scanViewModel, final State $uiState$delegate, LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C275@13564L30,280@13825L42,277@13641L29,282@13933L291,276@13607L617,288@14237L30:HomeScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1486539438, $changed, -1, "com.privacyguard.ui.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:275)");
            }
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer, 6);
            Modifier m842height3ABfNKs = SizeKt.m842height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(52));
            boolean z = !HomeScreen$lambda$10($uiState$delegate).isScanning();
            ButtonColors m2115buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2115buttonColorsro_MJ88(com.privacyguard.ui.theme.ColorKt.getPrimaryBlue(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            RoundedCornerShape m1118RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart($composer, 1659712591, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($scanViewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$65$lambda$63$lambda$62(ScanViewModel.this);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) rememberedValue, m842height3ABfNKs, z, m1118RoundedCornerShape0680j_4, m2115buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2081026914, true, new Function3() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return HomeScreenKt.HomeScreen$lambda$67$lambda$66$lambda$65$lambda$64(State.this, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            SpacerKt.Spacer(SizeKt.m842height3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(16)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$65$lambda$63$lambda$62(ScanViewModel $scanViewModel) {
        $scanViewModel.startScan();
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$67$lambda$66$lambda$65$lambda$64(State $uiState$delegate, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C283@13951L54,284@14022L28,285@14067L143:HomeScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2081026914, $changed, -1, "com.privacyguard.ui.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:283)");
            }
            IconKt.m2511Iconww6aTOc(SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, com.privacyguard.ui.theme.ColorKt.getTextPrimary(), $composer, 3120, 4);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer, 6);
            TextKt.m3063TextNvy7gAk(HomeScreen$lambda$10($uiState$delegate).isScanning() ? "扫描中..." : "立即全面扫描", null, com.privacyguard.ui.theme.ColorKt.getTextPrimary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597824, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void HomeHighRiskItem(final HighRiskApp app, final int rank, final Function0<Unit> function0, final Function0<Unit> function02, Composer $composer, final int $changed) {
        Function0<Unit> function03;
        Composer $composer2;
        Function0 function04;
        long m5086copywmQWz5c;
        Function0 function05;
        Composer composer;
        Function0 function06;
        Composer $composer3 = $composer.startRestartGroup(-2141311279);
        ComposerKt.sourceInformation($composer3, "C(HomeHighRiskItem)N(app,rank,onClick,onOpenSettings)295@14439L7,296@14469L59,298@14576L252,298@14534L294,307@14951L13,306@14834L1256:HomeScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(app) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(rank) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            function03 = function02;
            $dirty |= $composer3.changedInstance(function03) ? 2048 : 1024;
        } else {
            function03 = function02;
        }
        int $dirty2 = $dirty;
        if ($composer3.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2141311279, $dirty2, -1, "com.privacyguard.ui.screen.HomeHighRiskItem (HomeScreen.kt:294)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart($composer3, -510798452, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState iconBitmap$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String packageName = app.getAppInfo().getPackageName();
            ComposerKt.sourceInformationMarkerStart($composer3, -510794835, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = $composer3.changedInstance(context) | $composer3.changedInstance(app);
            Object rememberedValue2 = $composer3.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.HomeHighRiskItem$lambda$74$lambda$73(context, app, iconBitmap$delegate, (DisposableEffectScope) obj2);
                    }
                };
                $composer3.updateRememberedValue(obj);
                rememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(packageName, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, $composer3, 0);
            Modifier m256backgroundbw27NRU$default = BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(12))), com.privacyguard.ui.theme.ColorKt.getCardBackground(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -510783074, "CC(remember):HomeScreen.kt#9igjgp");
            boolean z = ($dirty2 & 896) == 256;
            Object rememberedValue3 = $composer3.rememberedValue();
            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeHighRiskItem$lambda$76$lambda$75(Function0.this);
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
                function04 = constructor;
                $composer3.createNode(function04);
            } else {
                function04 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1838032742, "C310@15052L175,312@15236L28,313@15273L431,318@15713L29,319@15751L234,323@15994L90:HomeScreen.kt#8u1chu");
            String valueOf = String.valueOf(rank);
            m5086copywmQWz5c = Color.m5086copywmQWz5c(r40, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r40) : 0.5f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r40) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r40) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(com.privacyguard.ui.theme.ColorKt.getDangerRed()) : 0.0f);
            TextKt.m3063TextNvy7gAk(valueOf, SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(24)), m5086copywmQWz5c, null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getBold(), null, 0L, null, TextAlign.m7742boximpl(TextAlign.INSTANCE.m7749getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, $composer3, 1597872, 0, 261032);
            SpacerKt.Spacer(SizeKt.m861width3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(8)), $composer3, 6);
            Modifier m256backgroundbw27NRU$default2 = BackgroundKt.m256backgroundbw27NRU$default(ClipKt.clip(SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(40)), RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(10))), com.privacyguard.ui.theme.ColorKt.getBackgroundColor(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            $composer2 = $composer3;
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
                function05 = constructor2;
                $composer3.createNode(function05);
            } else {
                function05 = constructor2;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1300298892, "C:HomeScreen.kt#8u1chu");
            Bitmap HomeHighRiskItem$lambda$70 = HomeHighRiskItem$lambda$70(iconBitmap$delegate);
            if (HomeHighRiskItem$lambda$70 != null) {
                $composer3.startReplaceGroup(1704515345);
                ComposerKt.sourceInformation($composer3, "315@15486L86");
                composer = $composer3;
                ImageKt.m313Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(HomeHighRiskItem$lambda$70), null, SizeKt.m856size3ABfNKs(Modifier.INSTANCE, Dp.m7896constructorimpl(32)), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer, 25008, 232);
                composer.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1704518691);
                ComposerKt.sourceInformation($composer3, "316@15590L104");
                TextKt.m3063TextNvy7gAk(StringsKt.take(app.getAppInfo().getAppName(), 1), null, com.privacyguard.ui.theme.ColorKt.getTextSecondary(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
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
                function06 = constructor3;
                $composer3.createNode(function06);
            } else {
                function06 = constructor3;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -482638398, "C320@15793L96,321@15902L73:HomeScreen.kt#8u1chu");
            TextKt.m3063TextNvy7gAk(app.getAppInfo().getAppName(), null, com.privacyguard.ui.theme.ColorKt.getTextPrimary(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 1597824, 0, 262058);
            TextKt.m3063TextNvy7gAk("风险分 " + app.getAppInfo().getRiskScore(), null, com.privacyguard.ui.theme.ColorKt.getDangerRed(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer3, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ButtonKt.TextButton(function03, null, false, null, null, null, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8398getLambda$181212046$app(), $composer3, (($dirty2 >> 9) & 14) | 805306368, 510);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.HomeScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return HomeScreenKt.HomeHighRiskItem$lambda$80(HighRiskApp.this, rank, function0, function02, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final Bitmap HomeHighRiskItem$lambda$70(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    static final DisposableEffectResult HomeHighRiskItem$lambda$74$lambda$73(Context $context, HighRiskApp $app, MutableState $iconBitmap$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Bitmap bitmap = null;
        try {
            Drawable applicationIcon = $context.getPackageManager().getApplicationIcon($app.getAppInfo().getPackageName());
            if (applicationIcon != null) {
                bitmap = DrawableKt.toBitmap(applicationIcon, 48, 48, Bitmap.Config.ARGB_8888);
            }
        } catch (Exception e) {
        }
        $iconBitmap$delegate.setValue(bitmap);
        return new DisposableEffectResult() { // from class: com.privacyguard.ui.screen.HomeScreenKt$HomeHighRiskItem$lambda$74$lambda$73$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    static final Unit HomeHighRiskItem$lambda$76$lambda$75(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }
}

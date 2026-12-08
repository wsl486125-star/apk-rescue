package com.privacyguard.ui.screen;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.privacyguard.data.model.ChatMessageEntity;
import com.privacyguard.ui.component.ChatBubbleKt;
import com.privacyguard.ui.theme.ColorKt;
import com.privacyguard.ui.viewmodel.AiAssistantViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AiAssistantScreen.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\u000f\u001aG\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\u0010\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"AiAssistantScreen", "", "onNavigateToDetail", "Lkotlin/Function1;", "", "onSwitchTab", "", "viewModel", "Lcom/privacyguard/ui/viewmodel/AiAssistantViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/privacyguard/ui/viewmodel/AiAssistantViewModel;Landroidx/compose/runtime/Composer;II)V", "WelcomeScreen", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/privacyguard/ui/viewmodel/AiAssistantViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "QuickQuestionsRow", "(Lcom/privacyguard/ui/viewmodel/AiAssistantViewModel;Landroidx/compose/runtime/Composer;I)V", "InputBar", "inputText", "onInputChange", "onSend", "Lkotlin/Function0;", "isLoading", "", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "ApiKeyDialog", "currentKey", "onSave", "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "messages", "", "Lcom/privacyguard/data/model/ChatMessageEntity;", "apiKey", "showApiKeyDialog", "keyInput", "showKey"}, k = 2, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes11.dex */
public final class AiAssistantScreenKt {
    static final Unit AiAssistantScreen$lambda$30(Function1 function1, Function1 function12, AiAssistantViewModel aiAssistantViewModel, int i, int i2, Composer composer, int i3) {
        AiAssistantScreen(function1, function12, aiAssistantViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$75(String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ApiKeyDialog(str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit InputBar$lambda$54(String str, Function1 function1, Function0 function0, boolean z, FocusManager focusManager, int i, Composer composer, int i2) {
        InputBar(str, function1, function0, z, focusManager, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit QuickQuestionsRow$lambda$46(AiAssistantViewModel aiAssistantViewModel, int i, Composer composer, int i2) {
        QuickQuestionsRow(aiAssistantViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WelcomeScreen$lambda$41(AiAssistantViewModel aiAssistantViewModel, Modifier modifier, int i, Composer composer, int i2) {
        WelcomeScreen(aiAssistantViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0994, code lost:
    
        if (r10 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L127;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AiAssistantScreen(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r121, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r122, com.privacyguard.ui.viewmodel.AiAssistantViewModel r123, androidx.compose.runtime.Composer r124, final int r125, final int r126) {
        /*
            Method dump skipped, instructions count: 2738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.AiAssistantScreenKt.AiAssistantScreen(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.privacyguard.ui.viewmodel.AiAssistantViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ChatMessageEntity> AiAssistantScreen$lambda$4(State<? extends List<ChatMessageEntity>> state) {
        return (List) state.getValue();
    }

    private static final String AiAssistantScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean AiAssistantScreen$lambda$6(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final String AiAssistantScreen$lambda$7(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean AiAssistantScreen$lambda$8(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    static final Unit AiAssistantScreen$lambda$25$lambda$16$lambda$13$lambda$12(AiAssistantViewModel $viewModel) {
        $viewModel.clearMessages();
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$25$lambda$16$lambda$15$lambda$14(AiAssistantViewModel $viewModel) {
        $viewModel.showApiKeySettings();
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$25$lambda$20$lambda$19(State $messages$delegate, State $isLoading$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List AiAssistantScreen$lambda$4 = AiAssistantScreen$lambda$4($messages$delegate);
        final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiAssistantScreenKt.AiAssistantScreen$lambda$25$lambda$20$lambda$19$lambda$17((ChatMessageEntity) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$AiAssistantScreen$lambda$25$lambda$20$lambda$19$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((ChatMessageEntity) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ChatMessageEntity chatMessageEntity) {
                return null;
            }
        };
        LazyColumn.items(AiAssistantScreen$lambda$4.size(), new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$AiAssistantScreen$lambda$25$lambda$20$lambda$19$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke(AiAssistantScreen$lambda$4.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$AiAssistantScreen$lambda$25$lambda$20$lambda$19$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke(AiAssistantScreen$lambda$4.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$AiAssistantScreen$lambda$25$lambda$20$lambda$19$$inlined$items$default$4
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
                ChatMessageEntity chatMessageEntity = (ChatMessageEntity) AiAssistantScreen$lambda$4.get(it);
                $composer.startReplaceGroup(2037871002);
                ComposerKt.sourceInformation($composer, "CN(msg):AiAssistantScreen.kt#8u1chu");
                if (Intrinsics.areEqual(chatMessageEntity.getRole(), "user")) {
                    $composer.startReplaceGroup(-1181186696);
                    ComposerKt.sourceInformation($composer, "145@6474L15");
                    ChatBubbleKt.UserBubble(chatMessageEntity, $composer, (i >> 3) & 14);
                    $composer.endReplaceGroup();
                } else if (chatMessageEntity.isError()) {
                    $composer.startReplaceGroup(-1181184935);
                    ComposerKt.sourceInformation($composer, "146@6529L16");
                    ChatBubbleKt.ErrorBubble(chatMessageEntity, $composer, (i >> 3) & 14);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1181183370);
                    ComposerKt.sourceInformation($composer, "147@6578L13");
                    ChatBubbleKt.AiBubble(chatMessageEntity, $composer, (i >> 3) & 14);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (AiAssistantScreen$lambda$6($isLoading$delegate)) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AiAssistantScreenKt.INSTANCE.getLambda$337336090$app(), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Object AiAssistantScreen$lambda$25$lambda$20$lambda$19$lambda$17(ChatMessageEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    static final Unit AiAssistantScreen$lambda$25$lambda$22$lambda$21(AiAssistantViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.onInputChange(it);
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$25$lambda$24$lambda$23(AiAssistantViewModel $viewModel) {
        $viewModel.sendMessage();
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$27$lambda$26(AiAssistantViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.saveApiKey(it);
        return Unit.INSTANCE;
    }

    static final Unit AiAssistantScreen$lambda$29$lambda$28(AiAssistantViewModel $viewModel) {
        $viewModel.dismissApiKeyDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x06ce, code lost:
    
        if (r4 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void WelcomeScreen(final com.privacyguard.ui.viewmodel.AiAssistantViewModel r160, final androidx.compose.ui.Modifier r161, androidx.compose.runtime.Composer r162, final int r163) {
        /*
            Method dump skipped, instructions count: 2378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.AiAssistantScreenKt.WelcomeScreen(com.privacyguard.ui.viewmodel.AiAssistantViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit WelcomeScreen$lambda$40$lambda$39$lambda$38$lambda$37$lambda$35$lambda$33$lambda$32(AiAssistantViewModel $viewModel, String $q) {
        $viewModel.sendQuickQuestion($q);
        return Unit.INSTANCE;
    }

    private static final void QuickQuestionsRow(final AiAssistantViewModel viewModel, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1266534778);
        ComposerKt.sourceInformation($composer2, "C(QuickQuestionsRow)N(viewModel)251@10621L723,248@10458L886:AiAssistantScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1266534778, $dirty, -1, "com.privacyguard.ui.screen.QuickQuestionsRow (AiAssistantScreen.kt:247)");
            }
            Modifier m811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7896constructorimpl(16), Dp.m7896constructorimpl(4));
            Arrangement.HorizontalOrVertical m680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(Dp.m7896constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, -1664168359, "CC(remember):AiAssistantScreen.kt#9igjgp");
            boolean changedInstance = $composer2.changedInstance(viewModel);
            Object rememberedValue = $composer2.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AiAssistantScreenKt.QuickQuestionsRow$lambda$45$lambda$44(AiAssistantViewModel.this, (LazyListScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LazyDslKt.LazyRow(m811paddingVpY3zN4, null, null, false, m680spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, $composer2, 24582, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AiAssistantScreenKt.QuickQuestionsRow$lambda$46(AiAssistantViewModel.this, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit QuickQuestionsRow$lambda$45$lambda$44(final AiAssistantViewModel $viewModel, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List quickQuestions = $viewModel.getQuickQuestions();
        final Function1 function1 = new Function1() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$QuickQuestionsRow$lambda$45$lambda$44$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((String) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String str) {
                return null;
            }
        };
        LazyRow.items(quickQuestions.size(), null, new Function1<Integer, Object>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$QuickQuestionsRow$lambda$45$lambda$44$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return Function1.this.invoke(quickQuestions.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$QuickQuestionsRow$lambda$45$lambda$44$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                long m5086copywmQWz5c;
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
                final String str = (String) quickQuestions.get(it);
                $composer.startReplaceGroup(-36822824);
                ComposerKt.sourceInformation($composer, "CN(question)*257@10910L133,261@11089L174,255@10761L41,256@10828L36,253@10689L639:AiAssistantScreen.kt#8u1chu");
                SelectableChipColors m2450filterChipColorsXqyqHi0 = FilterChipDefaults.INSTANCE.m2450filterChipColorsXqyqHi0(ColorKt.getCardBackground(), ColorKt.getTextPrimary(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 54, FilterChipDefaults.$stable << 6, 4092);
                FilterChipDefaults filterChipDefaults = FilterChipDefaults.INSTANCE;
                m5086copywmQWz5c = Color.m5086copywmQWz5c(r12, (r12 & 1) != 0 ? Color.m5090getAlphaimpl(r12) : 0.3f, (r12 & 2) != 0 ? Color.m5094getRedimpl(r12) : 0.0f, (r12 & 4) != 0 ? Color.m5093getGreenimpl(r12) : 0.0f, (r12 & 8) != 0 ? Color.m5091getBlueimpl(ColorKt.getPrimaryBlue()) : 0.0f);
                BorderStroke m2449filterChipBorder_7El2pE = filterChipDefaults.m2449filterChipBorder_7El2pE(true, false, m5086copywmQWz5c, 0L, 0L, 0L, 0.0f, 0.0f, $composer, (FilterChipDefaults.$stable << 24) | 438, 248);
                RoundedCornerShape m1118RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1118RoundedCornerShape0680j_4(Dp.m7896constructorimpl(20));
                ComposerKt.sourceInformationMarkerStart($composer, 137361205, "CC(remember):AiAssistantScreen.kt#9igjgp");
                boolean changedInstance = $composer.changedInstance($viewModel) | ((((i & 112) ^ 48) > 32 && $composer.changed(str)) || (i & 48) == 32);
                Object rememberedValue = $composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final AiAssistantViewModel aiAssistantViewModel = $viewModel;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$QuickQuestionsRow$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            AiAssistantViewModel.this.sendQuickQuestion(str);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(false, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-2128827015, true, new Function2<Composer, Integer, Unit>() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$QuickQuestionsRow$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C256@10830L32:AiAssistantScreen.kt#8u1chu");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2128827015, $changed2, -1, "com.privacyguard.ui.screen.QuickQuestionsRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:256)");
                        }
                        TextKt.m3063TextNvy7gAk(str, null, 0L, null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer2, 24576, 0, 262126);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), null, false, null, null, m1118RoundedCornerShape0680j_4, m2450filterChipColorsXqyqHi0, null, m2449filterChipBorder_7El2pE, null, $composer, 390, 0, 2680);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0507  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void InputBar(final java.lang.String r142, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r143, final kotlin.jvm.functions.Function0<kotlin.Unit> r144, final boolean r145, final androidx.compose.ui.focus.FocusManager r146, androidx.compose.runtime.Composer r147, final int r148) {
        /*
            Method dump skipped, instructions count: 1837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.AiAssistantScreenKt.InputBar(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, androidx.compose.ui.focus.FocusManager, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit InputBar$lambda$53$lambda$48$lambda$47(Function0 $onSend, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        $onSend.invoke();
        return Unit.INSTANCE;
    }

    static final Unit InputBar$lambda$53$lambda$51$lambda$50(Function0 $onSend) {
        $onSend.invoke();
        return Unit.INSTANCE;
    }

    private static final void ApiKeyDialog(final String currentKey, final Function1<? super String, Unit> function1, Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        final Function0<Unit> function02 = function0;
        Composer $composer3 = $composer.startRestartGroup(-700422413);
        ComposerKt.sourceInformation($composer3, "C(ApiKeyDialog)N(currentKey,onSave,onDismiss)326@13649L39,327@13708L34,328@13774L7,378@16155L109,375@16036L93,336@14056L1954,330@13787L2483:AiAssistantScreen.kt#8u1chu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(currentKey) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function02) ? 256 : 128;
        }
        if (!$composer3.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-700422413, $dirty, -1, "com.privacyguard.ui.screen.ApiKeyDialog (AiAssistantScreen.kt:325)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1203930714, "CC(remember):AiAssistantScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(currentKey, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState keyInput$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1203932597, "CC(remember):AiAssistantScreen.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default2);
                rememberedValue2 = mutableStateOf$default2;
            }
            final MutableState showKey$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) consume;
            $composer2 = $composer3;
            function02 = function0;
            AndroidAlertDialog_androidKt.m2057AlertDialogOix01E0(function02, ComposableLambdaKt.rememberComposableLambda(-2060588117, true, new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiAssistantScreenKt.ApiKeyDialog$lambda$63(Function1.this, keyInput$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1113550231, true, new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiAssistantScreenKt.ApiKeyDialog$lambda$64(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), null, ComposableSingletons$AiAssistantScreenKt.INSTANCE.m8388getLambda$166512345$app(), ComposableLambdaKt.rememberComposableLambda(307006598, true, new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiAssistantScreenKt.ApiKeyDialog$lambda$74(context, keyInput$delegate, showKey$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), null, ColorKt.getCardBackground(), 0L, ColorKt.getTextPrimary(), ColorKt.getTextSecondary(), 0.0f, null, $composer2, (($dirty >> 6) & 14) | 102435888, 54, 12948);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiAssistantScreenKt.ApiKeyDialog$lambda$75(currentKey, function1, function02, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String ApiKeyDialog$lambda$56(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ApiKeyDialog$lambda$59(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ApiKeyDialog$lambda$60(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0308, code lost:
    
        if (r5 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit ApiKeyDialog$lambda$74(final android.content.Context r129, final androidx.compose.runtime.MutableState r130, final androidx.compose.runtime.MutableState r131, androidx.compose.runtime.Composer r132, int r133) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.ui.screen.AiAssistantScreenKt.ApiKeyDialog$lambda$74(android.content.Context, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit ApiKeyDialog$lambda$74$lambda$73$lambda$66$lambda$65(MutableState $keyInput$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $keyInput$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$74$lambda$73$lambda$70(final MutableState $showKey$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C348@14731L22,348@14755L309,348@14710L354:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1706015943, $changed, -1, "com.privacyguard.ui.screen.ApiKeyDialog.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:348)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1196187375, "CC(remember):AiAssistantScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AiAssistantScreenKt.ApiKeyDialog$lambda$74$lambda$73$lambda$70$lambda$68$lambda$67(MutableState.this);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1836309591, true, new Function2() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AiAssistantScreenKt.ApiKeyDialog$lambda$74$lambda$73$lambda$70$lambda$69(MutableState.this, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$74$lambda$73$lambda$70$lambda$68$lambda$67(MutableState $showKey$delegate) {
        ApiKeyDialog$lambda$60($showKey$delegate, !ApiKeyDialog$lambda$59($showKey$delegate));
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$74$lambda$73$lambda$70$lambda$69(MutableState $showKey$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C349@14785L253:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1836309591, $changed, -1, "com.privacyguard.ui.screen.ApiKeyDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:349)");
            }
            IconKt.m2511Iconww6aTOc(ApiKeyDialog$lambda$59($showKey$delegate) ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), ApiKeyDialog$lambda$59($showKey$delegate) ? "隐藏" : "显示", (Modifier) null, ColorKt.getTextSecondary(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$74$lambda$73$lambda$72$lambda$71(Context $context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://platform.deepseek.com"));
        $context.startActivity(intent);
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$64(Function0 $onDismiss, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C376@16050L69:AiAssistantScreen.kt#8u1chu");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1113550231, $changed, -1, "com.privacyguard.ui.screen.ApiKeyDialog.<anonymous> (AiAssistantScreen.kt:376)");
            }
            ButtonKt.TextButton($onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$AiAssistantScreenKt.INSTANCE.m8389getLambda$1797925684$app(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$63(final Function1 $onSave, final MutableState $keyInput$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C379@16190L27,379@16169L85:AiAssistantScreen.kt#8u1chu");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2060588117, $changed, -1, "com.privacyguard.ui.screen.ApiKeyDialog.<anonymous> (AiAssistantScreen.kt:379)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -245255834, "CC(remember):AiAssistantScreen.kt#9igjgp");
            boolean changed = $composer.changed($onSave);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.privacyguard.ui.screen.AiAssistantScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AiAssistantScreenKt.ApiKeyDialog$lambda$63$lambda$62$lambda$61(Function1.this, $keyInput$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AiAssistantScreenKt.INSTANCE.getLambda$1550003726$app(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ApiKeyDialog$lambda$63$lambda$62$lambda$61(Function1 $onSave, MutableState $keyInput$delegate) {
        $onSave.invoke(StringsKt.trim((CharSequence) ApiKeyDialog$lambda$56($keyInput$delegate)).toString());
        return Unit.INSTANCE;
    }
}

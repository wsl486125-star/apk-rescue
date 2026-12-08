package com.privacyguard.ui.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.AppInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: AppListItem.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.ui.component.AppListItemKt$AppListItem$iconDrawable$2$1", f = "AppListItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
final class AppListItemKt$AppListItem$iconDrawable$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Drawable>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppInfo $appInfo;
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppListItemKt$AppListItem$iconDrawable$2$1(Context context, AppInfo appInfo, Continuation<? super AppListItemKt$AppListItem$iconDrawable$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$appInfo = appInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppListItemKt$AppListItem$iconDrawable$2$1 appListItemKt$AppListItem$iconDrawable$2$1 = new AppListItemKt$AppListItem$iconDrawable$2$1(this.$context, this.$appInfo, continuation);
        appListItemKt$AppListItem$iconDrawable$2$1.L$0 = obj;
        return appListItemKt$AppListItem$iconDrawable$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Drawable> produceStateScope, Continuation<? super Unit> continuation) {
        return ((AppListItemKt$AppListItem$iconDrawable$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Drawable drawable;
        ProduceStateScope $this$produceState = (ProduceStateScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    drawable = this.$context.getPackageManager().getApplicationIcon(this.$appInfo.getPackageName());
                } catch (Exception e) {
                    drawable = null;
                }
                $this$produceState.setValue(drawable);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

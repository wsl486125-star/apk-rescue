package com.privacyguard.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.ScanProgress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: AppScanRepository.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/privacyguard/data/model/ScanProgress;"}, k = 3, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.privacyguard.data.repository.AppScanRepository$scanAllApps$1", f = "AppScanRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {44, 81}, m = "invokeSuspend", n = {"$this$flow", "pm", "packages", "userApps", "result", "pkg", "appInfoObj", "appName", "total", "index", "$this$flow", "pm", "packages", "userApps", "result", "total"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
/* loaded from: classes11.dex */
final class AppScanRepository$scanAllApps$1 extends SuspendLambda implements Function2<FlowCollector<? super ScanProgress>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ AppScanRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppScanRepository$scanAllApps$1(AppScanRepository appScanRepository, Continuation<? super AppScanRepository$scanAllApps$1> continuation) {
        super(2, continuation);
        this.this$0 = appScanRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppScanRepository$scanAllApps$1 appScanRepository$scanAllApps$1 = new AppScanRepository$scanAllApps$1(this.this$0, continuation);
        appScanRepository$scanAllApps$1.L$0 = obj;
        return appScanRepository$scanAllApps$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super ScanProgress> flowCollector, Continuation<? super Unit> continuation) {
        return ((AppScanRepository$scanAllApps$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0297 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0298  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x014e -> B:10:0x0160). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r45) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.privacyguard.data.repository.AppScanRepository$scanAllApps$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.privacyguard.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: ReportExportHelper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/privacyguard/util/ReportExportHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "saveReportToFile", "Landroid/net/Uri;", "reportText", "", "shareReport", "", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class ReportExportHelper {
    public static final int $stable = 8;
    private final Context context;

    public ReportExportHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Uri saveReportToFile(String reportText) {
        Intrinsics.checkNotNullParameter(reportText, "reportText");
        try {
            String fileName = "隐私安全报告_" + new SimpleDateFormat("yyyyMMdd_HHmm", Locale.CHINA).format(new Date()) + ".txt";
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", fileName);
            contentValues.put("mime_type", "text/plain");
            contentValues.put("is_pending", (Integer) 1);
            ContentResolver resolver = this.context.getContentResolver();
            Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uri == null) {
                return null;
            }
            OutputStream openOutputStream = resolver.openOutputStream(uri);
            if (openOutputStream != null) {
                OutputStream outputStream = openOutputStream;
                try {
                    byte[] bytes = reportText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            resolver.update(uri, contentValues, null, null);
            return uri;
        } catch (Exception e) {
            return null;
        }
    }

    public final void shareReport(String reportText) {
        Intrinsics.checkNotNullParameter(reportText, "reportText");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", "手机隐私安全报告");
        intent.putExtra("android.intent.extra.TEXT", reportText);
        Context context = this.context;
        Intent createChooser = Intent.createChooser(intent, "分享隐私报告");
        createChooser.addFlags(268435456);
        context.startActivity(createChooser);
    }
}

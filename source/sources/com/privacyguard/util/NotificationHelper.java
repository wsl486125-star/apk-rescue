package com.privacyguard.util;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.privacyguard.MainActivity;
import com.privacyguard.data.model.PermCallEvent;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationHelper.kt */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/privacyguard/util/NotificationHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "createNotificationChannel", "", "sendPermCallNotification", NotificationCompat.CATEGORY_EVENT, "Lcom/privacyguard/data/model/PermCallEvent;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class NotificationHelper {
    public static final String CHANNEL_ID = "perm_call_channel";
    public static final String CHANNEL_NAME = "敏感权限调用提醒";
    private final Context context;
    public static final int $stable = 8;

    @Inject
    public NotificationHelper(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        createNotificationChannel();
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3);
        channel.setDescription("当应用使用摄像头、麦克风、定位等敏感权限时通知您");
        NotificationManager manager = (NotificationManager) this.context.getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);
    }

    public final void sendPermCallNotification(PermCallEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Build.VERSION.SDK_INT >= 33) {
            boolean hasPermission = ContextCompat.checkSelfPermission(this.context, "android.permission.POST_NOTIFICATIONS") == 0;
            if (!hasPermission) {
                return;
            }
        }
        Intent intent = new Intent(this.context, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("navigate_to", "monitor");
        PendingIntent pendingIntent = PendingIntent.getActivity(this.context, 0, intent, 201326592);
        Notification notification = new NotificationCompat.Builder(this.context, CHANNEL_ID).setSmallIcon(R.drawable.ic_lock_lock).setContentTitle("隐私预警").setContentText(event.getAppName() + " 刚刚使用了 " + event.getPermissionLabel()).setPriority(0).setContentIntent(pendingIntent).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        NotificationManagerCompat.from(this.context).notify(event.hashCode(), notification);
    }
}

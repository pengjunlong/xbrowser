package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a0$a */
    public static class C0001a implements InterfaceC0717y, InterfaceC0691x {

        /* renamed from: a */
        public Notification.Builder f6a;

        /* renamed from: b */
        public Bundle f7b;

        public C0001a(Context context, Notification notification, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, RemoteViews remoteViews, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2, Bitmap bitmap, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, CharSequence charSequence4, boolean z4, ArrayList<String> arrayList, Bundle bundle, String str, boolean z5, String str2) {
            PendingIntent pendingIntent3;
            boolean z6 = true;
            Notification.Builder deleteIntent = new Notification.Builder(context).setWhen(notification.when).setShowWhen(z2).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, remoteViews).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequence).setContentText(charSequence2).setSubText(charSequence4).setContentInfo(charSequence3).setContentIntent(pendingIntent).setDeleteIntent(notification.deleteIntent);
            if ((notification.flags & 128) != 0) {
                pendingIntent3 = pendingIntent2;
            } else {
                pendingIntent3 = pendingIntent2;
                z6 = false;
            }
            this.f6a = deleteIntent.setFullScreenIntent(pendingIntent3, z6).setLargeIcon(bitmap).setNumber(i).setUsesChronometer(z3).setPriority(i4).setProgress(i2, i3, z).setLocalOnly(z4).setGroup(str).setGroupSummary(z5).setSortKey(str2);
            Bundle bundle2 = new Bundle();
            this.f7b = bundle2;
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            this.f7b.putStringArray("android.people", (String[]) arrayList.toArray(new String[arrayList.size()]));
        }

        @Override // p000.InterfaceC0717y
        /* renamed from: a */
        public Notification mo4a() {
            this.f6a.setExtras(this.f7b);
            return this.f6a.build();
        }

        @Override // p000.InterfaceC0691x
        /* renamed from: b */
        public void mo5b(c0 c0Var) {
            a0.m3a(this.f6a, c0Var);
        }

        @Override // p000.InterfaceC0717y
        /* renamed from: c */
        public Notification.Builder mo6c() {
            return this.f6a;
        }
    }

    /* renamed from: a */
    public static void m3a(Notification.Builder builder, c0 c0Var) {
        Notification.Action.Builder builder2 = new Notification.Action.Builder(c0Var.mo375c(), c0Var.mo377e(), c0Var.mo373a());
        if (c0Var.mo376d() != null) {
            for (RemoteInput remoteInput : j0.m1783a(c0Var.mo376d())) {
                builder2.addRemoteInput(remoteInput);
            }
        }
        if (c0Var.mo374b() != null) {
            builder2.addExtras(c0Var.mo374b());
        }
        builder.addAction(builder2.build());
    }
}

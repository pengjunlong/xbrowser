package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h0 implements InterfaceC0717y, InterfaceC0691x {

    /* renamed from: a */
    public Notification.Builder f1573a;

    /* renamed from: b */
    public Bundle f1574b;

    /* renamed from: c */
    public List<Bundle> f1575c = new ArrayList();

    public h0(Context context, Notification notification, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, RemoteViews remoteViews, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2, Bitmap bitmap, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, CharSequence charSequence4, boolean z4, ArrayList<String> arrayList, Bundle bundle, String str, boolean z5, String str2) {
        PendingIntent pendingIntent3;
        boolean z6 = false;
        Notification.Builder deleteIntent = new Notification.Builder(context).setWhen(notification.when).setShowWhen(z2).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, remoteViews).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequence).setContentText(charSequence2).setSubText(charSequence4).setContentInfo(charSequence3).setContentIntent(pendingIntent).setDeleteIntent(notification.deleteIntent);
        if ((notification.flags & 128) != 0) {
            pendingIntent3 = pendingIntent2;
            z6 = true;
        } else {
            pendingIntent3 = pendingIntent2;
        }
        this.f1573a = deleteIntent.setFullScreenIntent(pendingIntent3, z6).setLargeIcon(bitmap).setNumber(i).setUsesChronometer(z3).setPriority(i4).setProgress(i2, i3, z);
        Bundle bundle2 = new Bundle();
        this.f1574b = bundle2;
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f1574b.putStringArray("android.people", (String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        if (z4) {
            this.f1574b.putBoolean("android.support.localOnly", true);
        }
        if (str != null) {
            this.f1574b.putString("android.support.groupKey", str);
            this.f1574b.putBoolean(z5 ? "android.support.isGroupSummary" : "android.support.useSideChannel", true);
        }
        if (str2 != null) {
            this.f1574b.putString("android.support.sortKey", str2);
        }
    }

    @Override // p000.InterfaceC0717y
    /* renamed from: a */
    public Notification mo4a() {
        SparseArray<Bundle> m1244d = g0.m1244d(this.f1575c);
        if (m1244d != null) {
            this.f1574b.putSparseParcelableArray("android.support.actionExtras", m1244d);
        }
        this.f1573a.setExtras(this.f1574b);
        return this.f1573a.build();
    }

    @Override // p000.InterfaceC0691x
    /* renamed from: b */
    public void mo5b(c0 c0Var) {
        this.f1575c.add(g0.m1246f(this.f1573a, c0Var));
    }

    @Override // p000.InterfaceC0717y
    /* renamed from: c */
    public Notification.Builder mo6c() {
        return this.f1573a;
    }
}

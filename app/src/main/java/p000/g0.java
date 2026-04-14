package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.widget.RemoteViews;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a */
    public static final Object f1421a = new Object();

    /* renamed from: b */
    public static Field f1422b;

    /* renamed from: c */
    public static boolean f1423c;

    /* renamed from: g0$a */
    public static class C0320a implements InterfaceC0717y, InterfaceC0691x {

        /* renamed from: a */
        public Notification.Builder f1424a;

        /* renamed from: b */
        public final Bundle f1425b;

        /* renamed from: c */
        public List<Bundle> f1426c = new ArrayList();

        public C0320a(Context context, Notification notification, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, RemoteViews remoteViews, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2, Bitmap bitmap, int i2, int i3, boolean z, boolean z2, int i4, CharSequence charSequence4, boolean z3, Bundle bundle, String str, boolean z4, String str2) {
            PendingIntent pendingIntent3;
            boolean z5 = false;
            Notification.Builder deleteIntent = new Notification.Builder(context).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, remoteViews).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequence).setContentText(charSequence2).setSubText(charSequence4).setContentInfo(charSequence3).setContentIntent(pendingIntent).setDeleteIntent(notification.deleteIntent);
            if ((notification.flags & 128) != 0) {
                pendingIntent3 = pendingIntent2;
                z5 = true;
            } else {
                pendingIntent3 = pendingIntent2;
            }
            this.f1424a = deleteIntent.setFullScreenIntent(pendingIntent3, z5).setLargeIcon(bitmap).setNumber(i).setUsesChronometer(z2).setPriority(i4).setProgress(i2, i3, z);
            Bundle bundle2 = new Bundle();
            this.f1425b = bundle2;
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            if (z3) {
                this.f1425b.putBoolean("android.support.localOnly", true);
            }
            if (str != null) {
                this.f1425b.putString("android.support.groupKey", str);
                this.f1425b.putBoolean(z4 ? "android.support.isGroupSummary" : "android.support.useSideChannel", true);
            }
            if (str2 != null) {
                this.f1425b.putString("android.support.sortKey", str2);
            }
        }

        @Override // p000.InterfaceC0717y
        /* renamed from: a */
        public Notification mo4a() {
            Notification build = this.f1424a.build();
            Bundle m1245e = g0.m1245e(build);
            Bundle bundle = new Bundle(this.f1425b);
            for (String str : this.f1425b.keySet()) {
                if (m1245e.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            m1245e.putAll(bundle);
            SparseArray<Bundle> m1244d = g0.m1244d(this.f1426c);
            if (m1244d != null) {
                g0.m1245e(build).putSparseParcelableArray("android.support.actionExtras", m1244d);
            }
            return build;
        }

        @Override // p000.InterfaceC0691x
        /* renamed from: b */
        public void mo5b(c0 c0Var) {
            this.f1426c.add(g0.m1246f(this.f1424a, c0Var));
        }

        @Override // p000.InterfaceC0717y
        /* renamed from: c */
        public Notification.Builder mo6c() {
            return this.f1424a;
        }
    }

    /* renamed from: a */
    public static void m1241a(InterfaceC0717y interfaceC0717y, CharSequence charSequence, boolean z, CharSequence charSequence2, Bitmap bitmap, Bitmap bitmap2, boolean z2) {
        Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(interfaceC0717y.mo6c()).setBigContentTitle(charSequence).bigPicture(bitmap);
        if (z2) {
            bigPicture.bigLargeIcon(bitmap2);
        }
        if (z) {
            bigPicture.setSummaryText(charSequence2);
        }
    }

    /* renamed from: b */
    public static void m1242b(InterfaceC0717y interfaceC0717y, CharSequence charSequence, boolean z, CharSequence charSequence2, CharSequence charSequence3) {
        Notification.BigTextStyle bigText = new Notification.BigTextStyle(interfaceC0717y.mo6c()).setBigContentTitle(charSequence).bigText(charSequence3);
        if (z) {
            bigText.setSummaryText(charSequence2);
        }
    }

    /* renamed from: c */
    public static void m1243c(InterfaceC0717y interfaceC0717y, CharSequence charSequence, boolean z, CharSequence charSequence2, ArrayList<CharSequence> arrayList) {
        Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(interfaceC0717y.mo6c()).setBigContentTitle(charSequence);
        if (z) {
            bigContentTitle.setSummaryText(charSequence2);
        }
        Iterator<CharSequence> it = arrayList.iterator();
        while (it.hasNext()) {
            bigContentTitle.addLine(it.next());
        }
    }

    /* renamed from: d */
    public static SparseArray<Bundle> m1244d(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    /* renamed from: e */
    public static Bundle m1245e(Notification notification) {
        String str;
        String str2;
        synchronized (f1421a) {
            if (f1423c) {
                return null;
            }
            try {
                if (f1422b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1423c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1422b = declaredField;
                }
                Bundle bundle = (Bundle) f1422b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1422b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                e = e;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1423c = true;
                return null;
            } catch (NoSuchFieldException e2) {
                e = e2;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1423c = true;
                return null;
            }
        }
    }

    /* renamed from: f */
    public static Bundle m1246f(Notification.Builder builder, c0 c0Var) {
        builder.addAction(c0Var.mo375c(), c0Var.mo377e(), c0Var.mo373a());
        Bundle bundle = new Bundle(c0Var.mo374b());
        if (c0Var.mo376d() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", l0.m2030b(c0Var.mo376d()));
        }
        return bundle;
    }
}

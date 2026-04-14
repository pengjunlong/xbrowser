package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import p000.a0;
import p000.g0;

/* renamed from: z */
/* loaded from: classes.dex */
public class C0739z {

    /* renamed from: a */
    public static final g f3703a;

    /* renamed from: z$a */
    public static class a extends c0 {

        /* renamed from: a */
        public final Bundle f3704a;

        /* renamed from: b */
        public final i0[] f3705b;

        /* renamed from: c */
        public int f3706c;

        /* renamed from: d */
        public CharSequence f3707d;

        /* renamed from: e */
        public PendingIntent f3708e;

        @Override // p000.c0
        /* renamed from: a */
        public PendingIntent mo373a() {
            return this.f3708e;
        }

        @Override // p000.c0
        /* renamed from: b */
        public Bundle mo374b() {
            return this.f3704a;
        }

        @Override // p000.c0
        /* renamed from: c */
        public int mo375c() {
            return this.f3706c;
        }

        @Override // p000.c0
        /* renamed from: e */
        public CharSequence mo377e() {
            return this.f3707d;
        }

        @Override // p000.c0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public i0[] mo376d() {
            return this.f3705b;
        }
    }

    /* renamed from: z$b */
    public static class b extends p {

        /* renamed from: d */
        public Bitmap f3709d;

        /* renamed from: e */
        public Bitmap f3710e;

        /* renamed from: f */
        public boolean f3711f;
    }

    /* renamed from: z$c */
    public static class c extends p {

        /* renamed from: d */
        public CharSequence f3712d;
    }

    /* renamed from: z$d */
    public static class d {

        /* renamed from: A */
        public Notification f3713A;

        /* renamed from: B */
        public Notification f3714B;

        /* renamed from: C */
        public ArrayList<String> f3715C;

        /* renamed from: a */
        public Context f3716a;

        /* renamed from: b */
        public CharSequence f3717b;

        /* renamed from: c */
        public CharSequence f3718c;

        /* renamed from: d */
        public PendingIntent f3719d;

        /* renamed from: e */
        public PendingIntent f3720e;

        /* renamed from: f */
        public RemoteViews f3721f;

        /* renamed from: g */
        public Bitmap f3722g;

        /* renamed from: h */
        public CharSequence f3723h;

        /* renamed from: i */
        public int f3724i;

        /* renamed from: j */
        public int f3725j;

        /* renamed from: l */
        public boolean f3727l;

        /* renamed from: m */
        public p f3728m;

        /* renamed from: n */
        public CharSequence f3729n;

        /* renamed from: o */
        public int f3730o;

        /* renamed from: p */
        public int f3731p;

        /* renamed from: q */
        public boolean f3732q;

        /* renamed from: r */
        public String f3733r;

        /* renamed from: s */
        public boolean f3734s;

        /* renamed from: t */
        public String f3735t;

        /* renamed from: w */
        public String f3738w;

        /* renamed from: x */
        public Bundle f3739x;

        /* renamed from: k */
        public boolean f3726k = true;

        /* renamed from: u */
        public ArrayList<a> f3736u = new ArrayList<>();

        /* renamed from: v */
        public boolean f3737v = false;

        /* renamed from: y */
        public int f3740y = 0;

        /* renamed from: z */
        public int f3741z = 0;

        public d(Context context) {
            Notification notification = new Notification();
            this.f3714B = notification;
            this.f3716a = context;
            notification.when = System.currentTimeMillis();
            this.f3714B.audioStreamType = -1;
            this.f3725j = 0;
            this.f3715C = new ArrayList<>();
        }

        /* renamed from: c */
        public static CharSequence m3638c(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* renamed from: a */
        public Notification m3639a() {
            return C0739z.f3703a.mo3649a(this, m3640b());
        }

        /* renamed from: b */
        public e m3640b() {
            return new e();
        }

        /* renamed from: d */
        public d m3641d(boolean z) {
            m3644g(16, z);
            return this;
        }

        /* renamed from: e */
        public d m3642e(PendingIntent pendingIntent) {
            this.f3719d = pendingIntent;
            return this;
        }

        /* renamed from: f */
        public d m3643f(CharSequence charSequence) {
            this.f3718c = m3638c(charSequence);
            return this;
        }

        /* renamed from: g */
        public final void m3644g(int i, boolean z) {
            Notification notification;
            int i2;
            if (z) {
                notification = this.f3714B;
                i2 = i | notification.flags;
            } else {
                notification = this.f3714B;
                i2 = (i ^ (-1)) & notification.flags;
            }
            notification.flags = i2;
        }

        /* renamed from: h */
        public d m3645h(boolean z) {
            m3644g(8, z);
            return this;
        }

        /* renamed from: i */
        public d m3646i(int i, int i2, boolean z) {
            this.f3730o = i;
            this.f3731p = i2;
            this.f3732q = z;
            return this;
        }

        /* renamed from: j */
        public d m3647j(int i) {
            this.f3714B.icon = i;
            return this;
        }
    }

    /* renamed from: z$e */
    public static class e {
        /* renamed from: a */
        public Notification m3648a(d dVar, InterfaceC0717y interfaceC0717y) {
            return interfaceC0717y.mo4a();
        }
    }

    /* renamed from: z$f */
    public static class f extends p {

        /* renamed from: d */
        public ArrayList<CharSequence> f3742d = new ArrayList<>();
    }

    /* renamed from: z$g */
    public interface g {
        /* renamed from: a */
        Notification mo3649a(d dVar, e eVar);
    }

    /* renamed from: z$h */
    public static class h extends o {
        @Override // p000.C0739z.o, p000.C0739z.n, p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            a0.C0001a c0001a = new a0.C0001a(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g, dVar.f3730o, dVar.f3731p, dVar.f3732q, dVar.f3726k, dVar.f3727l, dVar.f3725j, dVar.f3729n, dVar.f3737v, dVar.f3715C, dVar.f3739x, dVar.f3733r, dVar.f3734s, dVar.f3735t);
            C0739z.m3635d(c0001a, dVar.f3736u);
            C0739z.m3636e(c0001a, dVar.f3728m);
            return eVar.m3648a(dVar, c0001a);
        }
    }

    /* renamed from: z$i */
    public static class i extends h {
        @Override // p000.C0739z.h, p000.C0739z.o, p000.C0739z.n, p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            b0 b0Var = new b0(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g, dVar.f3730o, dVar.f3731p, dVar.f3732q, dVar.f3726k, dVar.f3727l, dVar.f3725j, dVar.f3729n, dVar.f3737v, dVar.f3738w, dVar.f3715C, dVar.f3739x, dVar.f3740y, dVar.f3741z, dVar.f3713A, dVar.f3733r, dVar.f3734s, dVar.f3735t);
            C0739z.m3635d(b0Var, dVar.f3736u);
            C0739z.m3636e(b0Var, dVar.f3728m);
            return eVar.m3648a(dVar, b0Var);
        }
    }

    /* renamed from: z$j */
    public static class j implements g {
        @Override // p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            Notification notification = dVar.f3714B;
            notification.setLatestEventInfo(dVar.f3716a, dVar.f3717b, dVar.f3718c, dVar.f3719d);
            if (dVar.f3725j > 0) {
                notification.flags |= 128;
            }
            return notification;
        }
    }

    /* renamed from: z$k */
    public static class k extends j {
        @Override // p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            Notification notification = dVar.f3714B;
            notification.setLatestEventInfo(dVar.f3716a, dVar.f3717b, dVar.f3718c, dVar.f3719d);
            d0.m902a(notification, dVar.f3716a, dVar.f3717b, dVar.f3718c, dVar.f3719d, dVar.f3720e);
            if (dVar.f3725j > 0) {
                notification.flags |= 128;
            }
            return notification;
        }
    }

    /* renamed from: z$l */
    public static class l extends j {
        @Override // p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            return e0.m1018a(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g);
        }
    }

    /* renamed from: z$m */
    public static class m extends j {
        @Override // p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            return eVar.m3648a(dVar, new f0(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g, dVar.f3730o, dVar.f3731p, dVar.f3732q));
        }
    }

    /* renamed from: z$n */
    public static class n extends j {
        @Override // p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            g0.C0320a c0320a = new g0.C0320a(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g, dVar.f3730o, dVar.f3731p, dVar.f3732q, dVar.f3727l, dVar.f3725j, dVar.f3729n, dVar.f3737v, dVar.f3739x, dVar.f3733r, dVar.f3734s, dVar.f3735t);
            C0739z.m3635d(c0320a, dVar.f3736u);
            C0739z.m3636e(c0320a, dVar.f3728m);
            return eVar.m3648a(dVar, c0320a);
        }
    }

    /* renamed from: z$o */
    public static class o extends n {
        @Override // p000.C0739z.n, p000.C0739z.j, p000.C0739z.g
        /* renamed from: a */
        public Notification mo3649a(d dVar, e eVar) {
            h0 h0Var = new h0(dVar.f3716a, dVar.f3714B, dVar.f3717b, dVar.f3718c, dVar.f3723h, dVar.f3721f, dVar.f3724i, dVar.f3719d, dVar.f3720e, dVar.f3722g, dVar.f3730o, dVar.f3731p, dVar.f3732q, dVar.f3726k, dVar.f3727l, dVar.f3725j, dVar.f3729n, dVar.f3737v, dVar.f3715C, dVar.f3739x, dVar.f3733r, dVar.f3734s, dVar.f3735t);
            C0739z.m3635d(h0Var, dVar.f3736u);
            C0739z.m3636e(h0Var, dVar.f3728m);
            return eVar.m3648a(dVar, h0Var);
        }
    }

    /* renamed from: z$p */
    public static abstract class p {

        /* renamed from: a */
        public CharSequence f3743a;

        /* renamed from: b */
        public CharSequence f3744b;

        /* renamed from: c */
        public boolean f3745c = false;
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        f3703a = i2 >= 21 ? new i() : i2 >= 20 ? new h() : i2 >= 19 ? new o() : i2 >= 16 ? new n() : i2 >= 14 ? new m() : i2 >= 11 ? new l() : i2 >= 9 ? new k() : new j();
    }

    /* renamed from: d */
    public static void m3635d(InterfaceC0691x interfaceC0691x, ArrayList<a> arrayList) {
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            interfaceC0691x.mo5b(it.next());
        }
    }

    /* renamed from: e */
    public static void m3636e(InterfaceC0717y interfaceC0717y, p pVar) {
        if (pVar != null) {
            if (pVar instanceof c) {
                c cVar = (c) pVar;
                g0.m1242b(interfaceC0717y, cVar.f3743a, cVar.f3745c, cVar.f3744b, cVar.f3712d);
            } else if (pVar instanceof f) {
                f fVar = (f) pVar;
                g0.m1243c(interfaceC0717y, fVar.f3743a, fVar.f3745c, fVar.f3744b, fVar.f3742d);
            } else if (pVar instanceof b) {
                b bVar = (b) pVar;
                g0.m1241a(interfaceC0717y, bVar.f3743a, bVar.f3745c, bVar.f3744b, bVar.f3709d, bVar.f3710e, bVar.f3711f);
            }
        }
    }
}

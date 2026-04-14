package p000;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import p000.k3;

/* loaded from: classes.dex */
public final class l3 extends ta<k3> {

    /* renamed from: j */
    public boolean f2084j;

    /* renamed from: k */
    public boolean f2085k;

    /* renamed from: l */
    public xa f2086l;

    /* renamed from: m */
    public BroadcastReceiver f2087m;

    /* renamed from: n */
    public va<ya> f2088n;

    /* renamed from: l3$a */
    public class C0435a extends BroadcastReceiver {
        public C0435a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            l3.this.m2041a();
        }
    }

    /* renamed from: l3$b */
    public class C0436b implements va<ya> {
        public C0436b() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo927a(ya yaVar) {
            if (yaVar.f3655b == wa.FOREGROUND) {
                l3.this.m2041a();
            }
        }
    }

    /* renamed from: l3$c */
    public class C0437c extends x5 {
        public C0437c() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            l3.this.f2085k = l3.m2034C();
            l3.this.m3070t(new k3(l3.m2032A(), l3.this.f2085k));
        }
    }

    /* renamed from: l3$d */
    public class C0438d extends x5 {
        public C0438d() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            boolean m2034C = l3.m2034C();
            if (l3.this.f2085k != m2034C) {
                l3.this.f2085k = m2034C;
                l3.this.m3070t(new k3(l3.m2032A(), l3.this.f2085k));
            }
        }
    }

    public l3(xa xaVar) {
        super("NetworkProvider");
        this.f2087m = new C0435a();
        this.f2088n = new C0436b();
        if (!g6.m1268d()) {
            this.f2085k = true;
            return;
        }
        m2040D();
        this.f2086l = xaVar;
        xaVar.mo37s(this.f2088n);
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: A */
    public static k3.EnumC0412a m2032A() {
        if (!g6.m1268d()) {
            return k3.EnumC0412a.NONE_OR_UNKNOWN;
        }
        NetworkInfo activeNetworkInfo = m2035E().getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return k3.EnumC0412a.NONE_OR_UNKNOWN;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type == 1) {
                return k3.EnumC0412a.WIFI;
            }
            if (type != 2 && type != 3 && type != 4 && type != 5) {
                return type != 8 ? k3.EnumC0412a.NETWORK_AVAILABLE : k3.EnumC0412a.NONE_OR_UNKNOWN;
            }
        }
        return k3.EnumC0412a.CELL;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: C */
    public static boolean m2034C() {
        if (!g6.m1268d()) {
            return true;
        }
        NetworkInfo activeNetworkInfo = m2035E().getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: E */
    public static ConnectivityManager m2035E() {
        return (ConnectivityManager) q3.m2766a().getSystemService("connectivity");
    }

    /* renamed from: D */
    public final synchronized void m2040D() {
        if (this.f2084j) {
            return;
        }
        this.f2085k = m2034C();
        q3.m2766a().registerReceiver(this.f2087m, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f2084j = true;
    }

    /* renamed from: a */
    public final void m2041a() {
        mo395l(new C0438d());
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<k3> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0437c());
    }
}

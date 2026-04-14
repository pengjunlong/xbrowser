package p000;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;

/* loaded from: classes.dex */
public final class j3 extends ta<i3> {

    /* renamed from: j */
    public boolean f1876j;

    /* renamed from: k */
    public boolean f1877k;

    /* renamed from: l */
    public Location f1878l;

    /* renamed from: m */
    public xa f1879m;

    /* renamed from: n */
    public va<ya> f1880n;

    /* renamed from: j3$a */
    public class C0397a implements va<ya> {
        public C0397a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo927a(ya yaVar) {
            if (yaVar.f3655b == wa.FOREGROUND) {
                j3.this.m1794a();
            }
        }
    }

    /* renamed from: j3$b */
    public class C0398b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f1882c;

        public C0398b(va vaVar) {
            this.f1882c = vaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            Location m1793A = j3.this.m1793A();
            if (m1793A != null) {
                j3.this.f1878l = m1793A;
            }
            this.f1882c.mo927a(new i3(j3.this.f1876j, j3.this.f1877k, j3.this.f1878l));
        }
    }

    public j3(xa xaVar) {
        super("LocationProvider");
        this.f1876j = true;
        this.f1877k = false;
        C0397a c0397a = new C0397a();
        this.f1880n = c0397a;
        this.f1879m = xaVar;
        xaVar.mo37s(c0397a);
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: A */
    public final Location m1793A() {
        if (!this.f1876j) {
            return null;
        }
        if (!g6.m1265a() && !g6.m1267c()) {
            this.f1877k = false;
            return null;
        }
        String str = g6.m1265a() ? "passive" : "network";
        this.f1877k = true;
        LocationManager locationManager = (LocationManager) q3.m2766a().getSystemService("location");
        if (locationManager != null) {
            return locationManager.getLastKnownLocation(str);
        }
        return null;
    }

    /* renamed from: a */
    public final void m1794a() {
        Location m1793A = m1793A();
        if (m1793A != null) {
            this.f1878l = m1793A;
        }
        m3070t(new i3(this.f1876j, this.f1877k, this.f1878l));
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<i3> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0398b(vaVar));
    }
}

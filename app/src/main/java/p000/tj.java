package p000;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.logging.Level;
import p000.ik;
import p000.nk;

/* loaded from: classes.dex */
public class tj {

    /* renamed from: a */
    public final lk f3101a;

    /* renamed from: b */
    public boolean f3102b;

    /* renamed from: c */
    public volatile boolean f3103c;

    /* renamed from: d */
    public nk f3104d;

    /* renamed from: e */
    public zl f3105e;

    /* renamed from: tj$b */
    public class C0627b implements ik.InterfaceC0394a {

        /* renamed from: a */
        public final int f3106a;

        /* renamed from: b */
        public final boolean f3107b;

        public C0627b(int i, nk nkVar, boolean z) {
            this.f3106a = i;
            this.f3107b = z;
        }

        @Override // p000.ik.InterfaceC0394a
        /* renamed from: a */
        public pk mo1701a(nk nkVar) {
            if (this.f3106a >= tj.this.f3101a.m2167w().size()) {
                return tj.this.m3139g(nkVar, this.f3107b);
            }
            C0627b c0627b = tj.this.new C0627b(this.f3106a + 1, nkVar, this.f3107b);
            ik ikVar = tj.this.f3101a.m2167w().get(this.f3106a);
            pk m1700a = ikVar.m1700a(c0627b);
            if (m1700a != null) {
                return m1700a;
            }
            throw new NullPointerException("application interceptor " + ikVar + " returned null");
        }
    }

    /* renamed from: tj$c */
    public final class C0628c extends wk {

        /* renamed from: b */
        public final uj f3109b;

        /* renamed from: c */
        public final boolean f3110c;

        public C0628c(uj ujVar, boolean z) {
            super("OkHttp %s", tj.this.f3104d.m2390p());
            this.f3109b = ujVar;
            this.f3110c = z;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            IOException e;
            pk m3140h;
            boolean z = true;
            try {
                try {
                    m3140h = tj.this.m3140h(this.f3110c);
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (tj.this.f3103c) {
                        this.f3109b.mo475a(tj.this.f3104d, new IOException("Canceled"));
                    } else {
                        this.f3109b.mo476b(m3140h);
                    }
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        uk.f3195a.log(Level.INFO, "Callback failure for " + tj.this.m3141i(), (Throwable) e);
                    } else {
                        this.f3109b.mo475a(tj.this.f3105e == null ? tj.this.f3104d : tj.this.f3105e.m3863l(), e);
                    }
                }
            } finally {
                tj.this.f3101a.m2154j().m535b(this);
            }
        }

        /* renamed from: e */
        public String m3142e() {
            return tj.this.f3104d.m2384j().m1546q();
        }
    }

    public tj(lk lkVar, nk nkVar) {
        this.f3101a = lkVar.m2146b();
        this.f3104d = nkVar;
    }

    /* renamed from: d */
    public void m3136d() {
        this.f3103c = true;
        zl zlVar = this.f3105e;
        if (zlVar != null) {
            zlVar.m3858e();
        }
    }

    /* renamed from: e */
    public void m3137e(uj ujVar) {
        m3138f(ujVar, false);
    }

    /* renamed from: f */
    public void m3138f(uj ujVar, boolean z) {
        synchronized (this) {
            if (this.f3102b) {
                throw new IllegalStateException("Already Executed");
            }
            this.f3102b = true;
        }
        this.f3101a.m2154j().m534a(new C0628c(ujVar, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pk m3139g(nk nkVar, boolean z) {
        pk m3864m;
        nk m3861j;
        km kmVar;
        ok m2380f = nkVar.m2380f();
        if (m2380f != null) {
            nk.C0490b m2387m = nkVar.m2387m();
            jk mo1943b = m2380f.mo1943b();
            if (mo1943b != null) {
                m2387m.m2398h("Content-Type", mo1943b.toString());
            }
            long mo1942a = m2380f.mo1942a();
            if (mo1942a != -1) {
                m2387m.m2398h("Content-Length", Long.toString(mo1942a));
                m2387m.m2401k("Transfer-Encoding");
            } else {
                m2387m.m2398h("Transfer-Encoding", "chunked");
                m2387m.m2401k("Content-Length");
            }
            nkVar = m2387m.m2397g();
        }
        this.f3105e = new zl(this.f3101a, nkVar, false, false, z, null, null, null);
        int i = 0;
        while (!this.f3103c) {
            boolean z2 = true;
            try {
                try {
                    try {
                        this.f3105e.m3875y();
                        this.f3105e.m3869s();
                        m3864m = this.f3105e.m3864m();
                        m3861j = this.f3105e.m3861j();
                    } catch (IOException e) {
                        zl m3872v = this.f3105e.m3872v(e, null);
                        if (m3872v == null) {
                            throw e;
                        }
                        try {
                            this.f3105e = m3872v;
                        } catch (Throwable th) {
                            th = th;
                            z2 = false;
                            if (z2) {
                                this.f3105e.m3859f().m1992o();
                            }
                            throw th;
                        }
                    }
                } catch (em e2) {
                    e2.m1101a();
                    throw null;
                } catch (hm e3) {
                    zl m3871u = this.f3105e.m3871u(e3);
                    if (m3871u == null) {
                        throw e3.m1577c();
                    }
                    this.f3105e = m3871u;
                }
                if (m3861j == null) {
                    if (!z) {
                        this.f3105e.m3873w();
                    }
                    return m3864m;
                }
                km m3859f = this.f3105e.m3859f();
                i++;
                if (i > 20) {
                    m3859f.m1992o();
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                if (this.f3105e.m3874x(m3861j.m2384j())) {
                    kmVar = m3859f;
                } else {
                    m3859f.m1992o();
                    kmVar = null;
                }
                this.f3105e = new zl(this.f3101a, m3861j, false, false, z, kmVar, null, m3864m);
            } catch (Throwable th2) {
                th = th2;
                if (z2) {
                }
                throw th;
            }
        }
        this.f3105e.m3873w();
        throw new IOException("Canceled");
    }

    /* renamed from: h */
    public final pk m3140h(boolean z) {
        return new C0627b(0, this.f3104d, z).mo1701a(this.f3104d);
    }

    /* renamed from: i */
    public final String m3141i() {
        return (this.f3103c ? "canceled call" : "call") + " to " + this.f3104d.m2384j().m1536D("/...");
    }
}

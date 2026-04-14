package p000;

import java.io.Closeable;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p000.gk;
import p000.ik;
import p000.nk;
import p000.pk;
import p000.ul;

/* loaded from: classes.dex */
public final class zl {

    /* renamed from: r */
    public static final qk f3882r = new C0782a();

    /* renamed from: a */
    public final lk f3883a;

    /* renamed from: b */
    public final km f3884b;

    /* renamed from: c */
    public final pk f3885c;

    /* renamed from: d */
    public bm f3886d;

    /* renamed from: e */
    public long f3887e = -1;

    /* renamed from: f */
    public boolean f3888f;

    /* renamed from: g */
    public final boolean f3889g;

    /* renamed from: h */
    public final nk f3890h;

    /* renamed from: i */
    public nk f3891i;

    /* renamed from: j */
    public pk f3892j;

    /* renamed from: k */
    public pk f3893k;

    /* renamed from: l */
    public jn f3894l;

    /* renamed from: m */
    public vm f3895m;

    /* renamed from: n */
    public final boolean f3896n;

    /* renamed from: o */
    public final boolean f3897o;

    /* renamed from: p */
    public tl f3898p;

    /* renamed from: q */
    public ul f3899q;

    /* renamed from: zl$a */
    public static class C0782a extends qk {
        @Override // p000.qk
        /* renamed from: N */
        public long mo1000N() {
            return 0L;
        }

        @Override // p000.qk
        /* renamed from: O */
        public jk mo1001O() {
            return null;
        }

        @Override // p000.qk
        /* renamed from: P */
        public wm mo1002P() {
            return new um();
        }
    }

    /* renamed from: zl$b */
    public class C0783b implements kn {

        /* renamed from: a */
        public boolean f3900a;

        /* renamed from: b */
        public final /* synthetic */ wm f3901b;

        /* renamed from: c */
        public final /* synthetic */ tl f3902c;

        /* renamed from: d */
        public final /* synthetic */ vm f3903d;

        public C0783b(zl zlVar, wm wmVar, tl tlVar, vm vmVar) {
            this.f3901b = wmVar;
            this.f3902c = tlVar;
            this.f3903d = vmVar;
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3900a && !al.m128g(this, 100, TimeUnit.MILLISECONDS)) {
                this.f3900a = true;
                this.f3902c.m3146a();
            }
            this.f3901b.close();
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return this.f3901b.mo370e();
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            try {
                long mo371v = this.f3901b.mo371v(umVar, j);
                if (mo371v != -1) {
                    umVar.m3236N(this.f3903d.mo1103c(), umVar.m3247Y() - mo371v, mo371v);
                    this.f3903d.mo1106q();
                    return mo371v;
                }
                if (!this.f3900a) {
                    this.f3900a = true;
                    this.f3903d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.f3900a) {
                    this.f3900a = true;
                    this.f3902c.m3146a();
                }
                throw e;
            }
        }
    }

    /* renamed from: zl$c */
    public class C0784c implements ik.InterfaceC0394a {

        /* renamed from: a */
        public final int f3904a;

        /* renamed from: b */
        public int f3905b;

        public C0784c(int i, nk nkVar) {
            this.f3904a = i;
        }

        @Override // p000.ik.InterfaceC0394a
        /* renamed from: a */
        public pk mo1701a(nk nkVar) {
            this.f3905b++;
            if (this.f3904a > 0) {
                ik ikVar = zl.this.f3883a.m2169y().get(this.f3904a - 1);
                pj m2912a = m3876b().mo2186a().m2912a();
                if (!nkVar.m2384j().m1546q().equals(m2912a.m2689k()) || nkVar.m2384j().m1534A() != m2912a.m2690l()) {
                    throw new IllegalStateException("network interceptor " + ikVar + " must retain the same host and port");
                }
                if (this.f3905b > 1) {
                    throw new IllegalStateException("network interceptor " + ikVar + " must call proceed() exactly once");
                }
            }
            if (this.f3904a < zl.this.f3883a.m2169y().size()) {
                C0784c c0784c = zl.this.new C0784c(this.f3904a + 1, nkVar);
                ik ikVar2 = zl.this.f3883a.m2169y().get(this.f3904a);
                pk m1700a = ikVar2.m1700a(c0784c);
                if (c0784c.f3905b != 1) {
                    throw new IllegalStateException("network interceptor " + ikVar2 + " must call proceed() exactly once");
                }
                if (m1700a != null) {
                    return m1700a;
                }
                throw new NullPointerException("network interceptor " + ikVar2 + " returned null");
            }
            zl.this.f3886d.mo361c(nkVar);
            zl.this.f3891i = nkVar;
            if (zl.this.m3867q(nkVar) && nkVar.m2380f() != null) {
                vm m1004b = dn.m1004b(zl.this.f3886d.mo360b(nkVar, nkVar.m2380f().mo1942a()));
                nkVar.m2380f().mo1944h(m1004b);
                m1004b.close();
            }
            pk m3868r = zl.this.m3868r();
            int m2705n = m3868r.m2705n();
            if ((m2705n != 204 && m2705n != 205) || m3868r.m2702k().mo1000N() <= 0) {
                return m3868r;
            }
            throw new ProtocolException("HTTP " + m2705n + " had non-zero Content-Length: " + m3868r.m2702k().mo1000N());
        }

        /* renamed from: b */
        public yj m3876b() {
            return zl.this.f3884b.m1980c();
        }
    }

    public zl(lk lkVar, nk nkVar, boolean z, boolean z2, boolean z3, km kmVar, gm gmVar, pk pkVar) {
        this.f3883a = lkVar;
        this.f3890h = nkVar;
        this.f3889g = z;
        this.f3896n = z2;
        this.f3897o = z3;
        this.f3884b = kmVar == null ? new km(lkVar.m2150f(), m3852i(lkVar, nkVar)) : kmVar;
        this.f3894l = gmVar;
        this.f3885c = pkVar;
    }

    /* renamed from: B */
    public static boolean m3847B(pk pkVar, pk pkVar2) {
        Date m1365c;
        if (pkVar2.m2705n() == 304) {
            return true;
        }
        Date m1365c2 = pkVar.m2709r().m1365c("Last-Modified");
        return (m1365c2 == null || (m1365c = pkVar2.m2709r().m1365c("Last-Modified")) == null || m1365c.getTime() >= m1365c2.getTime()) ? false : true;
    }

    /* renamed from: g */
    public static gk m3851g(gk gkVar, gk gkVar2) {
        gk.C0344b c0344b = new gk.C0344b();
        int m1368g = gkVar.m1368g();
        for (int i = 0; i < m1368g; i++) {
            String m1366d = gkVar.m1366d(i);
            String m1369h = gkVar.m1369h(i);
            if ((!"Warning".equalsIgnoreCase(m1366d) || !m1369h.startsWith("1")) && (!cm.m547f(m1366d) || gkVar2.m1364a(m1366d) == null)) {
                c0344b.m1371b(m1366d, m1369h);
            }
        }
        int m1368g2 = gkVar2.m1368g();
        for (int i2 = 0; i2 < m1368g2; i2++) {
            String m1366d2 = gkVar2.m1366d(i2);
            if (!"Content-Length".equalsIgnoreCase(m1366d2) && cm.m547f(m1366d2)) {
                c0344b.m1371b(m1366d2, gkVar2.m1369h(i2));
            }
        }
        return c0344b.m1374e();
    }

    /* renamed from: i */
    public static pj m3852i(lk lkVar, nk nkVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        vj vjVar;
        if (nkVar.m2385k()) {
            SSLSocketFactory m2165u = lkVar.m2165u();
            hostnameVerifier = lkVar.m2158n();
            sSLSocketFactory = m2165u;
            vjVar = lkVar.m2148d();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            vjVar = null;
        }
        return new pj(nkVar.m2384j().m1546q(), nkVar.m2384j().m1534A(), lkVar.m2155k(), lkVar.m2164t(), sSLSocketFactory, hostnameVerifier, vjVar, lkVar.m2147c(), lkVar.m2160p(), lkVar.m2159o(), lkVar.m2151g(), lkVar.m2161q());
    }

    /* renamed from: n */
    public static boolean m3853n(pk pkVar) {
        if (pkVar.m2712u().m2386l().equals("HEAD")) {
            return false;
        }
        int m2705n = pkVar.m2705n();
        return (((m2705n >= 100 && m2705n < 200) || m2705n == 204 || m2705n == 304) && cm.m546e(pkVar) == -1 && !"chunked".equalsIgnoreCase(pkVar.m2707p("Transfer-Encoding"))) ? false : true;
    }

    /* renamed from: z */
    public static pk m3854z(pk pkVar) {
        if (pkVar == null || pkVar.m2702k() == null) {
            return pkVar;
        }
        pk.C0538b m2711t = pkVar.m2711t();
        m2711t.m2724l(null);
        return m2711t.m2725m();
    }

    /* renamed from: A */
    public final pk m3855A(pk pkVar) {
        if (!this.f3888f || !"gzip".equalsIgnoreCase(this.f3893k.m2707p("Content-Encoding")) || pkVar.m2702k() == null) {
            return pkVar;
        }
        bn bnVar = new bn(pkVar.m2702k().mo1002P());
        gk.C0344b m1367e = pkVar.m2709r().m1367e();
        m1367e.m1376g("Content-Encoding");
        m1367e.m1376g("Content-Length");
        gk m1374e = m1367e.m1374e();
        pk.C0538b m2711t = pkVar.m2711t();
        m2711t.m2732t(m1374e);
        m2711t.m2724l(new dm(m1374e, dn.m1005c(bnVar)));
        return m2711t.m2725m();
    }

    /* renamed from: C */
    public void m3856C() {
        if (this.f3887e != -1) {
            throw new IllegalStateException();
        }
        this.f3887e = System.currentTimeMillis();
    }

    /* renamed from: d */
    public final pk m3857d(tl tlVar, pk pkVar) {
        jn m3147b;
        if (tlVar == null || (m3147b = tlVar.m3147b()) == null) {
            return pkVar;
        }
        C0783b c0783b = new C0783b(this, pkVar.m2702k().mo1002P(), tlVar, dn.m1004b(m3147b));
        pk.C0538b m2711t = pkVar.m2711t();
        m2711t.m2724l(new dm(pkVar.m2709r(), dn.m1005c(c0783b)));
        return m2711t.m2725m();
    }

    /* renamed from: e */
    public void m3858e() {
        this.f3884b.m1979b();
    }

    /* renamed from: f */
    public km m3859f() {
        Closeable closeable = this.f3895m;
        if (closeable != null || (closeable = this.f3894l) != null) {
            al.m124c(closeable);
        }
        pk pkVar = this.f3893k;
        if (pkVar != null) {
            al.m124c(pkVar.m2702k());
        } else {
            this.f3884b.m1981d();
        }
        return this.f3884b;
    }

    /* renamed from: h */
    public final bm m3860h() {
        return this.f3884b.m1988k(this.f3883a.m2149e(), this.f3883a.m2162r(), this.f3883a.m2166v(), this.f3883a.m2163s(), !this.f3891i.m2386l().equals("GET"));
    }

    /* renamed from: j */
    public nk m3861j() {
        String m2707p;
        hk m1536D;
        if (this.f3893k == null) {
            throw new IllegalStateException();
        }
        lm m1980c = this.f3884b.m1980c();
        rk mo2186a = m1980c != null ? m1980c.mo2186a() : null;
        Proxy m2913b = mo2186a != null ? mo2186a.m2913b() : this.f3883a.m2160p();
        int m2705n = this.f3893k.m2705n();
        String m2386l = this.f3890h.m2386l();
        if (m2705n != 307 && m2705n != 308) {
            if (m2705n != 401) {
                if (m2705n != 407) {
                    switch (m2705n) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else if (m2913b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
            }
            return cm.m549h(this.f3883a.m2147c(), this.f3893k, m2913b);
        }
        if (!m2386l.equals("GET") && !m2386l.equals("HEAD")) {
            return null;
        }
        if (!this.f3883a.m2156l() || (m2707p = this.f3893k.m2707p("Location")) == null || (m1536D = this.f3890h.m2384j().m1536D(m2707p)) == null) {
            return null;
        }
        if (!m1536D.m1537E().equals(this.f3890h.m2384j().m1537E()) && !this.f3883a.m2157m()) {
            return null;
        }
        nk.C0490b m2387m = this.f3890h.m2387m();
        if (am.m141b(m2386l)) {
            if (am.m142c(m2386l)) {
                m2387m.m2399i("GET", null);
            } else {
                m2387m.m2399i(m2386l, null);
            }
            m2387m.m2401k("Transfer-Encoding");
            m2387m.m2401k("Content-Length");
            m2387m.m2401k("Content-Type");
        }
        if (!m3874x(m1536D)) {
            m2387m.m2401k("Authorization");
        }
        m2387m.m2402l(m1536D);
        return m2387m.m2397g();
    }

    /* renamed from: k */
    public yj m3862k() {
        return this.f3884b.m1980c();
    }

    /* renamed from: l */
    public nk m3863l() {
        return this.f3890h;
    }

    /* renamed from: m */
    public pk m3864m() {
        pk pkVar = this.f3893k;
        if (pkVar != null) {
            return pkVar;
        }
        throw new IllegalStateException();
    }

    /* renamed from: o */
    public final void m3865o() {
        vk mo2175e = uk.f3196b.mo2175e(this.f3883a);
        if (mo2175e == null) {
            return;
        }
        if (ul.m3226a(this.f3893k, this.f3891i)) {
            this.f3898p = mo2175e.m3352f(m3854z(this.f3893k));
        } else if (am.m140a(this.f3891i.m2386l())) {
            try {
                mo2175e.m3351e(this.f3891i);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: p */
    public final nk m3866p(nk nkVar) {
        nk.C0490b m2387m = nkVar.m2387m();
        if (nkVar.m2382h("Host") == null) {
            m2387m.m2398h("Host", al.m130i(nkVar.m2384j()));
        }
        if (nkVar.m2382h("Connection") == null) {
            m2387m.m2398h("Connection", "Keep-Alive");
        }
        if (nkVar.m2382h("Accept-Encoding") == null) {
            this.f3888f = true;
            m2387m.m2398h("Accept-Encoding", "gzip");
        }
        CookieHandler m2152h = this.f3883a.m2152h();
        if (m2152h != null) {
            cm.m542a(m2387m, m2152h.get(nkVar.m2388n(), cm.m551j(m2387m.m2397g().m2383i(), null)));
        }
        if (nkVar.m2382h("User-Agent") == null) {
            m2387m.m2398h("User-Agent", bl.m358a());
        }
        return m2387m.m2397g();
    }

    /* renamed from: q */
    public boolean m3867q(nk nkVar) {
        return am.m141b(nkVar.m2386l());
    }

    /* renamed from: r */
    public final pk m3868r() {
        this.f3886d.mo359a();
        pk.C0538b mo363e = this.f3886d.mo363e();
        mo363e.m2737y(this.f3891i);
        mo363e.m2730r(this.f3884b.m1980c().m2194i());
        mo363e.m2731s(cm.f420c, Long.toString(this.f3887e));
        mo363e.m2731s(cm.f421d, Long.toString(System.currentTimeMillis()));
        pk m2725m = mo363e.m2725m();
        if (!this.f3897o) {
            pk.C0538b m2711t = m2725m.m2711t();
            m2711t.m2724l(this.f3886d.mo364f(m2725m));
            m2725m = m2711t.m2725m();
        }
        if ("close".equalsIgnoreCase(m2725m.m2712u().m2382h("Connection")) || "close".equalsIgnoreCase(m2725m.m2707p("Connection"))) {
            this.f3884b.m1989l();
        }
        return m2725m;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3869s() {
        pk mo1701a;
        pk pkVar;
        pk m2725m;
        if (this.f3893k != null) {
            return;
        }
        if (this.f3891i == null && this.f3892j == null) {
            throw new IllegalStateException("call sendRequest() first!");
        }
        nk nkVar = this.f3891i;
        if (nkVar == null) {
            return;
        }
        if (this.f3897o) {
            this.f3886d.mo361c(nkVar);
        } else {
            if (!this.f3896n) {
                mo1701a = new C0784c(0, nkVar).mo1701a(this.f3891i);
                m3870t(mo1701a.m2709r());
                pkVar = this.f3892j;
                if (pkVar != null) {
                    if (m3847B(pkVar, mo1701a)) {
                        pk.C0538b m2711t = this.f3892j.m2711t();
                        m2711t.m2737y(this.f3890h);
                        m2711t.m2735w(m3854z(this.f3885c));
                        m2711t.m2732t(m3851g(this.f3892j.m2709r(), mo1701a.m2709r()));
                        m2711t.m2726n(m3854z(this.f3892j));
                        m2711t.m2734v(m3854z(mo1701a));
                        this.f3893k = m2711t.m2725m();
                        mo1701a.m2702k().close();
                        m3873w();
                        vk mo2175e = uk.f3196b.mo2175e(this.f3883a);
                        mo2175e.m3349c();
                        mo2175e.m3350d(this.f3892j, m3854z(this.f3893k));
                        this.f3893k = m3855A(this.f3893k);
                        return;
                    }
                    al.m124c(this.f3892j.m2702k());
                }
                pk.C0538b m2711t2 = mo1701a.m2711t();
                m2711t2.m2737y(this.f3890h);
                m2711t2.m2735w(m3854z(this.f3885c));
                m2711t2.m2726n(m3854z(this.f3892j));
                m2711t2.m2734v(m3854z(mo1701a));
                m2725m = m2711t2.m2725m();
                this.f3893k = m2725m;
                if (m3853n(m2725m)) {
                    return;
                }
                m3865o();
                this.f3893k = m3855A(m3857d(this.f3898p, this.f3893k));
                return;
            }
            vm vmVar = this.f3895m;
            if (vmVar != null && vmVar.mo1103c().m3247Y() > 0) {
                this.f3895m.mo1102E();
            }
            if (this.f3887e == -1) {
                if (cm.m545d(this.f3891i) == -1) {
                    jn jnVar = this.f3894l;
                    if (jnVar instanceof gm) {
                        long m1416K = ((gm) jnVar).m1416K();
                        nk.C0490b m2387m = this.f3891i.m2387m();
                        m2387m.m2398h("Content-Length", Long.toString(m1416K));
                        this.f3891i = m2387m.m2397g();
                    }
                }
                this.f3886d.mo361c(this.f3891i);
            }
            jn jnVar2 = this.f3894l;
            if (jnVar2 != null) {
                vm vmVar2 = this.f3895m;
                if (vmVar2 != null) {
                    vmVar2.close();
                } else {
                    jnVar2.close();
                }
                jn jnVar3 = this.f3894l;
                if (jnVar3 instanceof gm) {
                    this.f3886d.mo365g((gm) jnVar3);
                }
            }
        }
        mo1701a = m3868r();
        m3870t(mo1701a.m2709r());
        pkVar = this.f3892j;
        if (pkVar != null) {
        }
        pk.C0538b m2711t22 = mo1701a.m2711t();
        m2711t22.m2737y(this.f3890h);
        m2711t22.m2735w(m3854z(this.f3885c));
        m2711t22.m2726n(m3854z(this.f3892j));
        m2711t22.m2734v(m3854z(mo1701a));
        m2725m = m2711t22.m2725m();
        this.f3893k = m2725m;
        if (m3853n(m2725m)) {
        }
    }

    /* renamed from: t */
    public void m3870t(gk gkVar) {
        CookieHandler m2152h = this.f3883a.m2152h();
        if (m2152h != null) {
            m2152h.put(this.f3890h.m2388n(), cm.m551j(gkVar, null));
        }
    }

    /* renamed from: u */
    public zl m3871u(hm hmVar) {
        if (!this.f3884b.m1990m(hmVar) || !this.f3883a.m2163s()) {
            return null;
        }
        return new zl(this.f3883a, this.f3890h, this.f3889g, this.f3896n, this.f3897o, m3859f(), (gm) this.f3894l, this.f3885c);
    }

    /* renamed from: v */
    public zl m3872v(IOException iOException, jn jnVar) {
        if (!this.f3884b.m1991n(iOException, jnVar) || !this.f3883a.m2163s()) {
            return null;
        }
        return new zl(this.f3883a, this.f3890h, this.f3889g, this.f3896n, this.f3897o, m3859f(), (gm) jnVar, this.f3885c);
    }

    /* renamed from: w */
    public void m3873w() {
        this.f3884b.m1992o();
    }

    /* renamed from: x */
    public boolean m3874x(hk hkVar) {
        hk m2384j = this.f3890h.m2384j();
        return m2384j.m1546q().equals(hkVar.m1546q()) && m2384j.m1534A() == hkVar.m1534A() && m2384j.m1537E().equals(hkVar.m1537E());
    }

    /* renamed from: y */
    public void m3875y() {
        pk.C0538b c0538b;
        jn mo360b;
        if (this.f3899q != null) {
            return;
        }
        if (this.f3886d != null) {
            throw new IllegalStateException();
        }
        nk m3866p = m3866p(this.f3890h);
        vk mo2175e = uk.f3196b.mo2175e(this.f3883a);
        pk m3347a = mo2175e != null ? mo2175e.m3347a(m3866p) : null;
        ul m3230c = new ul.C0641b(System.currentTimeMillis(), m3866p, m3347a).m3230c();
        this.f3899q = m3230c;
        this.f3891i = m3230c.f3197a;
        this.f3892j = m3230c.f3198b;
        if (mo2175e != null) {
            mo2175e.m3348b(m3230c);
        }
        if (m3347a != null && this.f3892j == null) {
            al.m124c(m3347a.m2702k());
        }
        if (this.f3891i == null) {
            pk pkVar = this.f3892j;
            if (pkVar != null) {
                c0538b = pkVar.m2711t();
                c0538b.m2737y(this.f3890h);
                c0538b.m2735w(m3854z(this.f3885c));
                c0538b.m2726n(m3854z(this.f3892j));
            } else {
                c0538b = new pk.C0538b();
                c0538b.m2737y(this.f3890h);
                c0538b.m2735w(m3854z(this.f3885c));
                c0538b.m2736x(mk.HTTP_1_1);
                c0538b.m2729q(504);
                c0538b.m2733u("Unsatisfiable Request (only-if-cached)");
                c0538b.m2724l(f3882r);
            }
            this.f3893k = c0538b.m2725m();
            this.f3893k = m3855A(this.f3893k);
            return;
        }
        bm m3860h = m3860h();
        this.f3886d = m3860h;
        m3860h.mo362d(this);
        if (this.f3896n && m3867q(this.f3891i) && this.f3894l == null) {
            long m545d = cm.m545d(m3866p);
            if (!this.f3889g) {
                this.f3886d.mo361c(this.f3891i);
                mo360b = this.f3886d.mo360b(this.f3891i, m545d);
            } else {
                if (m545d > 2147483647L) {
                    throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB.");
                }
                if (m545d != -1) {
                    this.f3886d.mo361c(this.f3891i);
                    this.f3894l = new gm((int) m545d);
                    return;
                }
                mo360b = new gm();
            }
            this.f3894l = mo360b;
        }
    }
}

package p000;

import java.net.CookieHandler;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p000.gk;

/* loaded from: classes.dex */
public class lk implements Cloneable {

    /* renamed from: A */
    public static SSLSocketFactory f2140A;

    /* renamed from: y */
    public static final List<mk> f2141y = al.m132k(mk.HTTP_2, mk.SPDY_3, mk.HTTP_1_1);

    /* renamed from: z */
    public static final List<ak> f2142z = al.m132k(ak.f76f, ak.f77g, ak.f78h);

    /* renamed from: a */
    public final zk f2143a;

    /* renamed from: b */
    public ck f2144b;

    /* renamed from: c */
    public Proxy f2145c;

    /* renamed from: d */
    public List<mk> f2146d;

    /* renamed from: e */
    public List<ak> f2147e;

    /* renamed from: f */
    public final List<ik> f2148f;

    /* renamed from: g */
    public final List<ik> f2149g;

    /* renamed from: h */
    public ProxySelector f2150h;

    /* renamed from: i */
    public CookieHandler f2151i;

    /* renamed from: j */
    public vk f2152j;

    /* renamed from: k */
    public rj f2153k;

    /* renamed from: l */
    public SocketFactory f2154l;

    /* renamed from: m */
    public SSLSocketFactory f2155m;

    /* renamed from: n */
    public HostnameVerifier f2156n;

    /* renamed from: o */
    public vj f2157o;

    /* renamed from: p */
    public qj f2158p;

    /* renamed from: q */
    public zj f2159q;

    /* renamed from: r */
    public dk f2160r;

    /* renamed from: s */
    public boolean f2161s;

    /* renamed from: t */
    public boolean f2162t;

    /* renamed from: u */
    public boolean f2163u;

    /* renamed from: v */
    public int f2164v;

    /* renamed from: w */
    public int f2165w;

    /* renamed from: x */
    public int f2166x;

    /* renamed from: lk$a */
    public static class C0447a extends uk {
        @Override // p000.uk
        /* renamed from: a */
        public void mo2171a(gk.C0344b c0344b, String str) {
            c0344b.m1372c(str);
        }

        @Override // p000.uk
        /* renamed from: b */
        public void mo2172b(ak akVar, SSLSocket sSLSocket, boolean z) {
            akVar.m106e(sSLSocket, z);
        }

        @Override // p000.uk
        /* renamed from: c */
        public boolean mo2173c(zj zjVar, lm lmVar) {
            return zjVar.m3840b(lmVar);
        }

        @Override // p000.uk
        /* renamed from: d */
        public lm mo2174d(zj zjVar, pj pjVar, km kmVar) {
            return zjVar.m3841c(pjVar, kmVar);
        }

        @Override // p000.uk
        /* renamed from: e */
        public vk mo2175e(lk lkVar) {
            return lkVar.m2168x();
        }

        @Override // p000.uk
        /* renamed from: f */
        public void mo2176f(zj zjVar, lm lmVar) {
            zjVar.m3843f(lmVar);
        }

        @Override // p000.uk
        /* renamed from: g */
        public zk mo2177g(zj zjVar) {
            return zjVar.f3879f;
        }
    }

    static {
        uk.f3196b = new C0447a();
    }

    public lk() {
        this.f2148f = new ArrayList();
        this.f2149g = new ArrayList();
        this.f2161s = true;
        this.f2162t = true;
        this.f2163u = true;
        this.f2164v = 10000;
        this.f2165w = 10000;
        this.f2166x = 10000;
        this.f2143a = new zk();
        this.f2144b = new ck();
    }

    public lk(lk lkVar) {
        this.f2148f = new ArrayList();
        this.f2149g = new ArrayList();
        this.f2161s = true;
        this.f2162t = true;
        this.f2163u = true;
        this.f2164v = 10000;
        this.f2165w = 10000;
        this.f2166x = 10000;
        this.f2143a = lkVar.f2143a;
        this.f2144b = lkVar.f2144b;
        this.f2145c = lkVar.f2145c;
        this.f2146d = lkVar.f2146d;
        this.f2147e = lkVar.f2147e;
        this.f2148f.addAll(lkVar.f2148f);
        this.f2149g.addAll(lkVar.f2149g);
        this.f2150h = lkVar.f2150h;
        this.f2151i = lkVar.f2151i;
        rj rjVar = lkVar.f2153k;
        this.f2153k = rjVar;
        this.f2152j = rjVar != null ? rjVar.f2866a : lkVar.f2152j;
        this.f2154l = lkVar.f2154l;
        this.f2155m = lkVar.f2155m;
        this.f2156n = lkVar.f2156n;
        this.f2157o = lkVar.f2157o;
        this.f2158p = lkVar.f2158p;
        this.f2159q = lkVar.f2159q;
        this.f2160r = lkVar.f2160r;
        this.f2161s = lkVar.f2161s;
        this.f2162t = lkVar.f2162t;
        this.f2163u = lkVar.f2163u;
        this.f2164v = lkVar.f2164v;
        this.f2165w = lkVar.f2165w;
        this.f2166x = lkVar.f2166x;
    }

    /* renamed from: A */
    public lk m2144A(List<mk> list) {
        List m131j = al.m131j(list);
        if (!m131j.contains(mk.HTTP_1_1)) {
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + m131j);
        }
        if (m131j.contains(mk.HTTP_1_0)) {
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + m131j);
        }
        if (m131j.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        this.f2146d = al.m131j(m131j);
        return this;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public lk clone() {
        return new lk(this);
    }

    /* renamed from: b */
    public lk m2146b() {
        lk lkVar = new lk(this);
        if (lkVar.f2150h == null) {
            lkVar.f2150h = ProxySelector.getDefault();
        }
        if (lkVar.f2151i == null) {
            lkVar.f2151i = CookieHandler.getDefault();
        }
        if (lkVar.f2154l == null) {
            lkVar.f2154l = SocketFactory.getDefault();
        }
        if (lkVar.f2155m == null) {
            lkVar.f2155m = m2153i();
        }
        if (lkVar.f2156n == null) {
            lkVar.f2156n = pm.f2678a;
        }
        if (lkVar.f2157o == null) {
            lkVar.f2157o = vj.f3271b;
        }
        if (lkVar.f2158p == null) {
            lkVar.f2158p = sl.f2999a;
        }
        if (lkVar.f2159q == null) {
            lkVar.f2159q = zj.m3838d();
        }
        if (lkVar.f2146d == null) {
            lkVar.f2146d = f2141y;
        }
        if (lkVar.f2147e == null) {
            lkVar.f2147e = f2142z;
        }
        if (lkVar.f2160r == null) {
            lkVar.f2160r = dk.f1110a;
        }
        return lkVar;
    }

    /* renamed from: c */
    public qj m2147c() {
        return this.f2158p;
    }

    /* renamed from: d */
    public vj m2148d() {
        return this.f2157o;
    }

    /* renamed from: e */
    public int m2149e() {
        return this.f2164v;
    }

    /* renamed from: f */
    public zj m2150f() {
        return this.f2159q;
    }

    /* renamed from: g */
    public List<ak> m2151g() {
        return this.f2147e;
    }

    /* renamed from: h */
    public CookieHandler m2152h() {
        return this.f2151i;
    }

    /* renamed from: i */
    public final synchronized SSLSocketFactory m2153i() {
        if (f2140A == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                f2140A = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        }
        return f2140A;
    }

    /* renamed from: j */
    public ck m2154j() {
        return this.f2144b;
    }

    /* renamed from: k */
    public dk m2155k() {
        return this.f2160r;
    }

    /* renamed from: l */
    public boolean m2156l() {
        return this.f2162t;
    }

    /* renamed from: m */
    public boolean m2157m() {
        return this.f2161s;
    }

    /* renamed from: n */
    public HostnameVerifier m2158n() {
        return this.f2156n;
    }

    /* renamed from: o */
    public List<mk> m2159o() {
        return this.f2146d;
    }

    /* renamed from: p */
    public Proxy m2160p() {
        return this.f2145c;
    }

    /* renamed from: q */
    public ProxySelector m2161q() {
        return this.f2150h;
    }

    /* renamed from: r */
    public int m2162r() {
        return this.f2165w;
    }

    /* renamed from: s */
    public boolean m2163s() {
        return this.f2163u;
    }

    /* renamed from: t */
    public SocketFactory m2164t() {
        return this.f2154l;
    }

    /* renamed from: u */
    public SSLSocketFactory m2165u() {
        return this.f2155m;
    }

    /* renamed from: v */
    public int m2166v() {
        return this.f2166x;
    }

    /* renamed from: w */
    public List<ik> m2167w() {
        return this.f2148f;
    }

    /* renamed from: x */
    public vk m2168x() {
        return this.f2152j;
    }

    /* renamed from: y */
    public List<ik> m2169y() {
        return this.f2149g;
    }

    /* renamed from: z */
    public tj m2170z(nk nkVar) {
        return new tj(this, nkVar);
    }
}

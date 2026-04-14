package p000;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import p000.gk;

/* loaded from: classes.dex */
public final class nk {

    /* renamed from: a */
    public final hk f2411a;

    /* renamed from: b */
    public final String f2412b;

    /* renamed from: c */
    public final gk f2413c;

    /* renamed from: d */
    public final ok f2414d;

    /* renamed from: e */
    public final Object f2415e;

    /* renamed from: f */
    public volatile URL f2416f;

    /* renamed from: g */
    public volatile URI f2417g;

    /* renamed from: h */
    public volatile sj f2418h;

    /* renamed from: nk$b */
    public static class C0490b {

        /* renamed from: a */
        public hk f2419a;

        /* renamed from: b */
        public String f2420b;

        /* renamed from: c */
        public gk.C0344b f2421c;

        /* renamed from: d */
        public ok f2422d;

        /* renamed from: e */
        public Object f2423e;

        public C0490b() {
            this.f2420b = "GET";
            this.f2421c = new gk.C0344b();
        }

        public C0490b(nk nkVar) {
            this.f2419a = nkVar.f2411a;
            this.f2420b = nkVar.f2412b;
            this.f2422d = nkVar.f2414d;
            this.f2423e = nkVar.f2415e;
            this.f2421c = nkVar.f2413c.m1367e();
        }

        /* renamed from: f */
        public C0490b m2396f(String str, String str2) {
            this.f2421c.m1371b(str, str2);
            return this;
        }

        /* renamed from: g */
        public nk m2397g() {
            if (this.f2419a != null) {
                return new nk(this);
            }
            throw new IllegalStateException("url == null");
        }

        /* renamed from: h */
        public C0490b m2398h(String str, String str2) {
            this.f2421c.m1377h(str, str2);
            return this;
        }

        /* renamed from: i */
        public C0490b m2399i(String str, ok okVar) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (okVar != null && !am.m141b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (okVar != null || !am.m143d(str)) {
                this.f2420b = str;
                this.f2422d = okVar;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* renamed from: j */
        public C0490b m2400j(ok okVar) {
            m2399i("POST", okVar);
            return this;
        }

        /* renamed from: k */
        public C0490b m2401k(String str) {
            this.f2421c.m1376g(str);
            return this;
        }

        /* renamed from: l */
        public C0490b m2402l(hk hkVar) {
            if (hkVar == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f2419a = hkVar;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C0490b m2403m(String str) {
            StringBuilder sb;
            int i;
            hk m1529u;
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            if (!str.regionMatches(true, 0, "ws:", 0, 3)) {
                if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i = 4;
                }
                m1529u = hk.m1529u(str);
                if (m1529u == null) {
                    m2402l(m1529u);
                    return this;
                }
                throw new IllegalArgumentException("unexpected url: " + str);
            }
            sb = new StringBuilder();
            sb.append("http:");
            i = 3;
            sb.append(str.substring(i));
            str = sb.toString();
            m1529u = hk.m1529u(str);
            if (m1529u == null) {
            }
        }
    }

    public nk(C0490b c0490b) {
        this.f2411a = c0490b.f2419a;
        this.f2412b = c0490b.f2420b;
        this.f2413c = c0490b.f2421c.m1374e();
        this.f2414d = c0490b.f2422d;
        this.f2415e = c0490b.f2423e != null ? c0490b.f2423e : this;
    }

    /* renamed from: f */
    public ok m2380f() {
        return this.f2414d;
    }

    /* renamed from: g */
    public sj m2381g() {
        sj sjVar = this.f2418h;
        if (sjVar != null) {
            return sjVar;
        }
        sj m3021k = sj.m3021k(this.f2413c);
        this.f2418h = m3021k;
        return m3021k;
    }

    /* renamed from: h */
    public String m2382h(String str) {
        return this.f2413c.m1364a(str);
    }

    /* renamed from: i */
    public gk m2383i() {
        return this.f2413c;
    }

    /* renamed from: j */
    public hk m2384j() {
        return this.f2411a;
    }

    /* renamed from: k */
    public boolean m2385k() {
        return this.f2411a.m1547r();
    }

    /* renamed from: l */
    public String m2386l() {
        return this.f2412b;
    }

    /* renamed from: m */
    public C0490b m2387m() {
        return new C0490b();
    }

    /* renamed from: n */
    public URI m2388n() {
        try {
            URI uri = this.f2417g;
            if (uri != null) {
                return uri;
            }
            URI m1538F = this.f2411a.m1538F();
            this.f2417g = m1538F;
            return m1538F;
        } catch (IllegalStateException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: o */
    public URL m2389o() {
        URL url = this.f2416f;
        if (url != null) {
            return url;
        }
        URL m1539G = this.f2411a.m1539G();
        this.f2416f = m1539G;
        return m1539G;
    }

    /* renamed from: p */
    public String m2390p() {
        return this.f2411a.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f2412b);
        sb.append(", url=");
        sb.append(this.f2411a);
        sb.append(", tag=");
        Object obj = this.f2415e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }
}

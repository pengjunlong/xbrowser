package p000;

import java.util.Collections;
import java.util.List;
import p000.gk;

/* loaded from: classes.dex */
public final class pk {

    /* renamed from: a */
    public final nk f2653a;

    /* renamed from: b */
    public final mk f2654b;

    /* renamed from: c */
    public final int f2655c;

    /* renamed from: d */
    public final String f2656d;

    /* renamed from: e */
    public final fk f2657e;

    /* renamed from: f */
    public final gk f2658f;

    /* renamed from: g */
    public final qk f2659g;

    /* renamed from: h */
    public pk f2660h;

    /* renamed from: i */
    public pk f2661i;

    /* renamed from: j */
    public final pk f2662j;

    /* renamed from: k */
    public volatile sj f2663k;

    /* renamed from: pk$b */
    public static class C0538b {

        /* renamed from: a */
        public nk f2664a;

        /* renamed from: b */
        public mk f2665b;

        /* renamed from: c */
        public int f2666c;

        /* renamed from: d */
        public String f2667d;

        /* renamed from: e */
        public fk f2668e;

        /* renamed from: f */
        public gk.C0344b f2669f;

        /* renamed from: g */
        public qk f2670g;

        /* renamed from: h */
        public pk f2671h;

        /* renamed from: i */
        public pk f2672i;

        /* renamed from: j */
        public pk f2673j;

        public C0538b() {
            this.f2666c = -1;
            this.f2669f = new gk.C0344b();
        }

        public C0538b(pk pkVar) {
            this.f2666c = -1;
            this.f2664a = pkVar.f2653a;
            this.f2665b = pkVar.f2654b;
            this.f2666c = pkVar.f2655c;
            this.f2667d = pkVar.f2656d;
            this.f2668e = pkVar.f2657e;
            this.f2669f = pkVar.f2658f.m1367e();
            this.f2670g = pkVar.f2659g;
            this.f2671h = pkVar.f2660h;
            this.f2672i = pkVar.f2661i;
            this.f2673j = pkVar.f2662j;
        }

        /* renamed from: k */
        public C0538b m2723k(String str, String str2) {
            this.f2669f.m1371b(str, str2);
            return this;
        }

        /* renamed from: l */
        public C0538b m2724l(qk qkVar) {
            this.f2670g = qkVar;
            return this;
        }

        /* renamed from: m */
        public pk m2725m() {
            if (this.f2664a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f2665b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f2666c >= 0) {
                return new pk(this);
            }
            throw new IllegalStateException("code < 0: " + this.f2666c);
        }

        /* renamed from: n */
        public C0538b m2726n(pk pkVar) {
            if (pkVar != null) {
                m2728p("cacheResponse", pkVar);
            }
            this.f2672i = pkVar;
            return this;
        }

        /* renamed from: o */
        public final void m2727o(pk pkVar) {
            if (pkVar.f2659g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: p */
        public final void m2728p(String str, pk pkVar) {
            if (pkVar.f2659g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (pkVar.f2660h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (pkVar.f2661i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (pkVar.f2662j == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        /* renamed from: q */
        public C0538b m2729q(int i) {
            this.f2666c = i;
            return this;
        }

        /* renamed from: r */
        public C0538b m2730r(fk fkVar) {
            this.f2668e = fkVar;
            return this;
        }

        /* renamed from: s */
        public C0538b m2731s(String str, String str2) {
            this.f2669f.m1377h(str, str2);
            return this;
        }

        /* renamed from: t */
        public C0538b m2732t(gk gkVar) {
            this.f2669f = gkVar.m1367e();
            return this;
        }

        /* renamed from: u */
        public C0538b m2733u(String str) {
            this.f2667d = str;
            return this;
        }

        /* renamed from: v */
        public C0538b m2734v(pk pkVar) {
            if (pkVar != null) {
                m2728p("networkResponse", pkVar);
            }
            this.f2671h = pkVar;
            return this;
        }

        /* renamed from: w */
        public C0538b m2735w(pk pkVar) {
            if (pkVar != null) {
                m2727o(pkVar);
            }
            this.f2673j = pkVar;
            return this;
        }

        /* renamed from: x */
        public C0538b m2736x(mk mkVar) {
            this.f2665b = mkVar;
            return this;
        }

        /* renamed from: y */
        public C0538b m2737y(nk nkVar) {
            this.f2664a = nkVar;
            return this;
        }
    }

    public pk(C0538b c0538b) {
        this.f2653a = c0538b.f2664a;
        this.f2654b = c0538b.f2665b;
        this.f2655c = c0538b.f2666c;
        this.f2656d = c0538b.f2667d;
        this.f2657e = c0538b.f2668e;
        this.f2658f = c0538b.f2669f.m1374e();
        this.f2659g = c0538b.f2670g;
        this.f2660h = c0538b.f2671h;
        this.f2661i = c0538b.f2672i;
        this.f2662j = c0538b.f2673j;
    }

    /* renamed from: k */
    public qk m2702k() {
        return this.f2659g;
    }

    /* renamed from: l */
    public sj m2703l() {
        sj sjVar = this.f2663k;
        if (sjVar != null) {
            return sjVar;
        }
        sj m3021k = sj.m3021k(this.f2658f);
        this.f2663k = m3021k;
        return m3021k;
    }

    /* renamed from: m */
    public List<wj> m2704m() {
        String str;
        int i = this.f2655c;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i != 407) {
                return Collections.emptyList();
            }
            str = "Proxy-Authenticate";
        }
        return cm.m548g(m2709r(), str);
    }

    /* renamed from: n */
    public int m2705n() {
        return this.f2655c;
    }

    /* renamed from: o */
    public fk m2706o() {
        return this.f2657e;
    }

    /* renamed from: p */
    public String m2707p(String str) {
        return m2708q(str, null);
    }

    /* renamed from: q */
    public String m2708q(String str, String str2) {
        String m1364a = this.f2658f.m1364a(str);
        return m1364a != null ? m1364a : str2;
    }

    /* renamed from: r */
    public gk m2709r() {
        return this.f2658f;
    }

    /* renamed from: s */
    public String m2710s() {
        return this.f2656d;
    }

    /* renamed from: t */
    public C0538b m2711t() {
        return new C0538b();
    }

    public String toString() {
        return "Response{protocol=" + this.f2654b + ", code=" + this.f2655c + ", message=" + this.f2656d + ", url=" + this.f2653a.m2390p() + '}';
    }

    /* renamed from: u */
    public nk m2712u() {
        return this.f2653a;
    }
}

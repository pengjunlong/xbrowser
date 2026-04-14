package p000;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p000.hk;

/* loaded from: classes.dex */
public final class pj {

    /* renamed from: a */
    public final hk f2642a;

    /* renamed from: b */
    public final dk f2643b;

    /* renamed from: c */
    public final SocketFactory f2644c;

    /* renamed from: d */
    public final qj f2645d;

    /* renamed from: e */
    public final List<mk> f2646e;

    /* renamed from: f */
    public final List<ak> f2647f;

    /* renamed from: g */
    public final ProxySelector f2648g;

    /* renamed from: h */
    public final Proxy f2649h;

    /* renamed from: i */
    public final SSLSocketFactory f2650i;

    /* renamed from: j */
    public final HostnameVerifier f2651j;

    /* renamed from: k */
    public final vj f2652k;

    public pj(String str, int i, dk dkVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, vj vjVar, qj qjVar, Proxy proxy, List<mk> list, List<ak> list2, ProxySelector proxySelector) {
        hk.C0368b c0368b = new hk.C0368b();
        c0368b.m1572u(sSLSocketFactory != null ? "https" : "http");
        c0368b.m1563i(str);
        c0368b.m1568p(i);
        this.f2642a = c0368b.m1560a();
        if (dkVar == null) {
            throw new IllegalArgumentException("dns == null");
        }
        this.f2643b = dkVar;
        if (socketFactory == null) {
            throw new IllegalArgumentException("socketFactory == null");
        }
        this.f2644c = socketFactory;
        if (qjVar == null) {
            throw new IllegalArgumentException("authenticator == null");
        }
        this.f2645d = qjVar;
        if (list == null) {
            throw new IllegalArgumentException("protocols == null");
        }
        this.f2646e = al.m131j(list);
        if (list2 == null) {
            throw new IllegalArgumentException("connectionSpecs == null");
        }
        this.f2647f = al.m131j(list2);
        if (proxySelector == null) {
            throw new IllegalArgumentException("proxySelector == null");
        }
        this.f2648g = proxySelector;
        this.f2649h = proxy;
        this.f2650i = sSLSocketFactory;
        this.f2651j = hostnameVerifier;
        this.f2652k = vjVar;
    }

    /* renamed from: a */
    public qj m2679a() {
        return this.f2645d;
    }

    /* renamed from: b */
    public vj m2680b() {
        return this.f2652k;
    }

    /* renamed from: c */
    public List<ak> m2681c() {
        return this.f2647f;
    }

    /* renamed from: d */
    public dk m2682d() {
        return this.f2643b;
    }

    /* renamed from: e */
    public HostnameVerifier m2683e() {
        return this.f2651j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof pj)) {
            return false;
        }
        pj pjVar = (pj) obj;
        return this.f2642a.equals(pjVar.f2642a) && this.f2643b.equals(pjVar.f2643b) && this.f2645d.equals(pjVar.f2645d) && this.f2646e.equals(pjVar.f2646e) && this.f2647f.equals(pjVar.f2647f) && this.f2648g.equals(pjVar.f2648g) && al.m129h(this.f2649h, pjVar.f2649h) && al.m129h(this.f2650i, pjVar.f2650i) && al.m129h(this.f2651j, pjVar.f2651j) && al.m129h(this.f2652k, pjVar.f2652k);
    }

    /* renamed from: f */
    public List<mk> m2684f() {
        return this.f2646e;
    }

    /* renamed from: g */
    public Proxy m2685g() {
        return this.f2649h;
    }

    /* renamed from: h */
    public ProxySelector m2686h() {
        return this.f2648g;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f2642a.hashCode()) * 31) + this.f2643b.hashCode()) * 31) + this.f2645d.hashCode()) * 31) + this.f2646e.hashCode()) * 31) + this.f2647f.hashCode()) * 31) + this.f2648g.hashCode()) * 31;
        Proxy proxy = this.f2649h;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f2650i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f2651j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        vj vjVar = this.f2652k;
        return hashCode4 + (vjVar != null ? vjVar.hashCode() : 0);
    }

    /* renamed from: i */
    public SocketFactory m2687i() {
        return this.f2644c;
    }

    /* renamed from: j */
    public SSLSocketFactory m2688j() {
        return this.f2650i;
    }

    @Deprecated
    /* renamed from: k */
    public String m2689k() {
        return this.f2642a.m1546q();
    }

    @Deprecated
    /* renamed from: l */
    public int m2690l() {
        return this.f2642a.m1534A();
    }

    /* renamed from: m */
    public hk m2691m() {
        return this.f2642a;
    }
}

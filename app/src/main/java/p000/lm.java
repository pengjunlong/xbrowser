package p000;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p000.fl;
import p000.nk;
import p000.pk;

/* loaded from: classes.dex */
public final class lm implements yj {

    /* renamed from: m */
    public static SSLSocketFactory f2174m;

    /* renamed from: n */
    public static rm f2175n;

    /* renamed from: a */
    public final rk f2176a;

    /* renamed from: b */
    public Socket f2177b;

    /* renamed from: c */
    public Socket f2178c;

    /* renamed from: d */
    public fk f2179d;

    /* renamed from: e */
    public mk f2180e;

    /* renamed from: f */
    public volatile fl f2181f;

    /* renamed from: g */
    public int f2182g;

    /* renamed from: h */
    public wm f2183h;

    /* renamed from: i */
    public vm f2184i;

    /* renamed from: k */
    public boolean f2186k;

    /* renamed from: j */
    public final List<Reference<km>> f2185j = new ArrayList();

    /* renamed from: l */
    public long f2187l = Long.MAX_VALUE;

    public lm(rk rkVar) {
        this.f2176a = rkVar;
    }

    /* renamed from: l */
    public static synchronized rm m2185l(SSLSocketFactory sSLSocketFactory) {
        rm rmVar;
        synchronized (lm.class) {
            if (sSLSocketFactory != f2174m) {
                f2175n = yk.m3616f().mo3624k(yk.m3616f().mo3623j(sSLSocketFactory));
                f2174m = sSLSocketFactory;
            }
            rmVar = f2175n;
        }
        return rmVar;
    }

    @Override // p000.yj
    /* renamed from: a */
    public rk mo2186a() {
        return this.f2176a;
    }

    /* renamed from: b */
    public int m2187b() {
        fl flVar = this.f2181f;
        if (flVar != null) {
            return flVar.k0();
        }
        return 1;
    }

    /* renamed from: c */
    public void m2188c() {
        al.m125d(this.f2177b);
    }

    /* renamed from: d */
    public void m2189d(int i, int i2, int i3, List<ak> list, boolean z) {
        Socket createSocket;
        if (this.f2180e != null) {
            throw new IllegalStateException("already connected");
        }
        tk tkVar = new tk(list);
        Proxy m2913b = this.f2176a.m2913b();
        pj m2912a = this.f2176a.m2912a();
        if (this.f2176a.m2912a().m2688j() == null && !list.contains(ak.f78h)) {
            throw new hm(new UnknownServiceException("CLEARTEXT communication not supported: " + list));
        }
        hm hmVar = null;
        while (this.f2180e == null) {
            try {
            } catch (IOException e) {
                al.m125d(this.f2178c);
                al.m125d(this.f2177b);
                this.f2178c = null;
                this.f2177b = null;
                this.f2183h = null;
                this.f2184i = null;
                this.f2179d = null;
                this.f2180e = null;
                if (hmVar == null) {
                    hmVar = new hm(e);
                } else {
                    hmVar.m1575a(e);
                }
                if (!z) {
                    throw hmVar;
                }
                if (!tkVar.m3144b(e)) {
                    throw hmVar;
                }
            }
            if (m2913b.type() != Proxy.Type.DIRECT && m2913b.type() != Proxy.Type.HTTP) {
                createSocket = new Socket(m2913b);
                this.f2177b = createSocket;
                m2190e(i, i2, i3, tkVar);
            }
            createSocket = m2912a.m2687i().createSocket();
            this.f2177b = createSocket;
            m2190e(i, i2, i3, tkVar);
        }
    }

    /* renamed from: e */
    public final void m2190e(int i, int i2, int i3, tk tkVar) {
        this.f2177b.setSoTimeout(i2);
        try {
            yk.m3616f().mo3620d(this.f2177b, this.f2176a.m2914c(), i);
            this.f2183h = dn.m1005c(dn.m1011i(this.f2177b));
            this.f2184i = dn.m1004b(dn.m1007e(this.f2177b));
            if (this.f2176a.m2912a().m2688j() != null) {
                m2191f(i2, i3, tkVar);
            } else {
                this.f2180e = mk.HTTP_1_1;
                this.f2178c = this.f2177b;
            }
            mk mkVar = this.f2180e;
            if (mkVar == mk.SPDY_3 || mkVar == mk.HTTP_2) {
                this.f2178c.setSoTimeout(0);
                fl.C0315h c0315h = new fl.C0315h(true);
                c0315h.m1215k(this.f2178c, this.f2176a.m2912a().m2691m().m1546q(), this.f2183h, this.f2184i);
                c0315h.m1214j(this.f2180e);
                fl m1213i = c0315h.m1213i();
                m1213i.u0();
                this.f2181f = m1213i;
            }
        } catch (ConnectException unused) {
            throw new ConnectException("Failed to connect to " + this.f2176a.m2914c());
        }
    }

    /* renamed from: f */
    public final void m2191f(int i, int i2, tk tkVar) {
        SSLSocket sSLSocket;
        if (this.f2176a.m2915d()) {
            m2192g(i, i2);
        }
        pj m2912a = this.f2176a.m2912a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) m2912a.m2688j().createSocket(this.f2177b, m2912a.m2689k(), m2912a.m2690l(), true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ak m3143a = tkVar.m3143a(sSLSocket);
            if (m3143a.m110j()) {
                yk.m3616f().mo3619c(sSLSocket, m2912a.m2689k(), m2912a.m2684f());
            }
            sSLSocket.startHandshake();
            fk m1185b = fk.m1185b(sSLSocket.getSession());
            if (!m2912a.m2683e().verify(m2912a.m2689k(), sSLSocket.getSession())) {
                X509Certificate x509Certificate = (X509Certificate) m1185b.m1187c().get(0);
                throw new SSLPeerUnverifiedException("Hostname " + m2912a.m2689k() + " not verified:\n    certificate: " + vj.m3341c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + pm.m2751a(x509Certificate));
            }
            if (m2912a.m2680b() != vj.f3271b) {
                m2912a.m2680b().m3343a(m2912a.m2689k(), new nm(m2185l(m2912a.m2688j())).m2407a(m1185b.m1187c()));
            }
            String mo3622h = m3143a.m110j() ? yk.m3616f().mo3622h(sSLSocket) : null;
            this.f2178c = sSLSocket;
            this.f2183h = dn.m1005c(dn.m1011i(sSLSocket));
            this.f2184i = dn.m1004b(dn.m1007e(this.f2178c));
            this.f2179d = m1185b;
            this.f2180e = mo3622h != null ? mk.m2260a(mo3622h) : mk.HTTP_1_1;
            if (sSLSocket != null) {
                yk.m3616f().mo3618a(sSLSocket);
            }
        } catch (AssertionError e2) {
            e = e2;
            if (!al.m136o(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                yk.m3616f().mo3618a(sSLSocket2);
            }
            al.m125d(sSLSocket2);
            throw th;
        }
    }

    /* renamed from: g */
    public final void m2192g(int i, int i2) {
        nk m2193h = m2193h();
        hk m2384j = m2193h.m2384j();
        String str = "CONNECT " + m2384j.m1546q() + ":" + m2384j.m1534A() + " HTTP/1.1";
        do {
            wl wlVar = new wl(null, this.f2183h, this.f2184i);
            this.f2183h.mo370e().mo150g(i, TimeUnit.MILLISECONDS);
            this.f2184i.mo1013e().mo150g(i2, TimeUnit.MILLISECONDS);
            wlVar.m3480w(m2193h.m2383i(), str);
            wlVar.mo359a();
            pk.C0538b m3479v = wlVar.m3479v();
            m3479v.m2737y(m2193h);
            pk m2725m = m3479v.m2725m();
            long m546e = cm.m546e(m2725m);
            if (m546e == -1) {
                m546e = 0;
            }
            kn m3476s = wlVar.m3476s(m546e);
            al.m138q(m3476s, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            m3476s.close();
            int m2705n = m2725m.m2705n();
            if (m2705n == 200) {
                if (!this.f2183h.mo1231c().mo1224B() || !this.f2184i.mo1103c().mo1224B()) {
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                return;
            } else {
                if (m2705n != 407) {
                    throw new IOException("Unexpected response code for CONNECT: " + m2725m.m2705n());
                }
                m2193h = cm.m549h(this.f2176a.m2912a().m2679a(), m2725m, this.f2176a.m2913b());
            }
        } while (m2193h != null);
        throw new IOException("Failed to authenticate with proxy");
    }

    /* renamed from: h */
    public final nk m2193h() {
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2402l(this.f2176a.m2912a().m2691m());
        c0490b.m2398h("Host", al.m130i(this.f2176a.m2912a().m2691m()));
        c0490b.m2398h("Proxy-Connection", "Keep-Alive");
        c0490b.m2398h("User-Agent", bl.m358a());
        return c0490b.m2397g();
    }

    /* renamed from: i */
    public fk m2194i() {
        return this.f2179d;
    }

    /* renamed from: j */
    public Socket m2195j() {
        return this.f2178c;
    }

    /* renamed from: k */
    public boolean m2196k(boolean z) {
        if (this.f2178c.isClosed() || this.f2178c.isInputShutdown() || this.f2178c.isOutputShutdown()) {
            return false;
        }
        if (this.f2181f == null && z) {
            try {
                int soTimeout = this.f2178c.getSoTimeout();
                try {
                    this.f2178c.setSoTimeout(1);
                    return !this.f2183h.mo1224B();
                } finally {
                    this.f2178c.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f2176a.m2912a().m2691m().m1546q());
        sb.append(":");
        sb.append(this.f2176a.m2912a().m2691m().m1534A());
        sb.append(", proxy=");
        sb.append(this.f2176a.m2913b());
        sb.append(" hostAddress=");
        sb.append(this.f2176a.m2914c());
        sb.append(" cipherSuite=");
        fk fkVar = this.f2179d;
        sb.append(fkVar != null ? fkVar.m1186a() : "none");
        sb.append(" protocol=");
        sb.append(this.f2180e);
        sb.append('}');
        return sb.toString();
    }
}

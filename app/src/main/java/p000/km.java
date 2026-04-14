package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class km {

    /* renamed from: a */
    public final pj f2076a;

    /* renamed from: b */
    public final zj f2077b;

    /* renamed from: c */
    public im f2078c;

    /* renamed from: d */
    public lm f2079d;

    /* renamed from: e */
    public boolean f2080e;

    /* renamed from: f */
    public boolean f2081f;

    /* renamed from: g */
    public bm f2082g;

    public km(zj zjVar, pj pjVar) {
        this.f2077b = zjVar;
        this.f2076a = pjVar;
    }

    /* renamed from: a */
    public void m1978a(lm lmVar) {
        lmVar.f2185j.add(new WeakReference(this));
    }

    /* renamed from: b */
    public void m1979b() {
        bm bmVar;
        lm lmVar;
        synchronized (this.f2077b) {
            this.f2081f = true;
            bmVar = this.f2082g;
            lmVar = this.f2079d;
        }
        if (bmVar != null) {
            bmVar.cancel();
        } else if (lmVar != null) {
            lmVar.m2188c();
        }
    }

    /* renamed from: c */
    public synchronized lm m1980c() {
        return this.f2079d;
    }

    /* renamed from: d */
    public void m1981d() {
        m1983f(true, false, true);
    }

    /* renamed from: e */
    public final void m1982e(IOException iOException) {
        synchronized (this.f2077b) {
            if (this.f2078c != null) {
                if (this.f2079d.f2182g == 0) {
                    this.f2078c.m1707a(this.f2079d.mo2186a(), iOException);
                } else {
                    this.f2078c = null;
                }
            }
        }
        m1981d();
    }

    /* renamed from: f */
    public final void m1983f(boolean z, boolean z2, boolean z3) {
        lm lmVar;
        lm lmVar2;
        synchronized (this.f2077b) {
            lmVar = null;
            if (z3) {
                try {
                    this.f2082g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                this.f2080e = true;
            }
            if (this.f2079d != null) {
                if (z) {
                    this.f2079d.f2186k = true;
                }
                if (this.f2082g == null && (this.f2080e || this.f2079d.f2186k)) {
                    m1993p(this.f2079d);
                    if (this.f2079d.f2182g > 0) {
                        this.f2078c = null;
                    }
                    if (this.f2079d.f2185j.isEmpty()) {
                        this.f2079d.f2187l = System.nanoTime();
                        if (uk.f3196b.mo2173c(this.f2077b, this.f2079d)) {
                            lmVar2 = this.f2079d;
                            this.f2079d = null;
                            lmVar = lmVar2;
                        }
                    }
                    lmVar2 = null;
                    this.f2079d = null;
                    lmVar = lmVar2;
                }
            }
        }
        if (lmVar != null) {
            al.m125d(lmVar.m2195j());
        }
    }

    /* renamed from: g */
    public final lm m1984g(int i, int i2, int i3, boolean z) {
        synchronized (this.f2077b) {
            if (this.f2080e) {
                throw new IllegalStateException("released");
            }
            if (this.f2082g != null) {
                throw new IllegalStateException("stream != null");
            }
            if (this.f2081f) {
                throw new IOException("Canceled");
            }
            lm lmVar = this.f2079d;
            if (lmVar != null && !lmVar.f2186k) {
                return lmVar;
            }
            lm mo2174d = uk.f3196b.mo2174d(this.f2077b, this.f2076a, this);
            if (mo2174d != null) {
                this.f2079d = mo2174d;
                return mo2174d;
            }
            if (this.f2078c == null) {
                this.f2078c = new im(this.f2076a, m1994q());
            }
            lm lmVar2 = new lm(this.f2078c.m1712g());
            m1978a(lmVar2);
            synchronized (this.f2077b) {
                uk.f3196b.mo2176f(this.f2077b, lmVar2);
                this.f2079d = lmVar2;
                if (this.f2081f) {
                    throw new IOException("Canceled");
                }
            }
            lmVar2.m2189d(i, i2, i3, this.f2076a.m2681c(), z);
            m1994q().m3844a(lmVar2.mo2186a());
            return lmVar2;
        }
    }

    /* renamed from: h */
    public final lm m1985h(int i, int i2, int i3, boolean z, boolean z2) {
        while (true) {
            lm m1984g = m1984g(i, i2, i3, z);
            synchronized (this.f2077b) {
                if (m1984g.f2182g == 0) {
                    return m1984g;
                }
                if (m1984g.m2196k(z2)) {
                    return m1984g;
                }
                m1981d();
            }
        }
    }

    /* renamed from: i */
    public final boolean m1986i(hm hmVar) {
        IOException m1577c = hmVar.m1577c();
        if (m1577c instanceof ProtocolException) {
            return false;
        }
        return m1577c instanceof InterruptedIOException ? m1577c instanceof SocketTimeoutException : (((m1577c instanceof SSLHandshakeException) && (m1577c.getCause() instanceof CertificateException)) || (m1577c instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* renamed from: j */
    public final boolean m1987j(IOException iOException) {
        return ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) ? false : true;
    }

    /* renamed from: k */
    public bm m1988k(int i, int i2, int i3, boolean z, boolean z2) {
        bm wlVar;
        try {
            lm m1985h = m1985h(i, i2, i3, z, z2);
            if (m1985h.f2181f != null) {
                wlVar = new xl(this, m1985h.f2181f);
            } else {
                m1985h.m2195j().setSoTimeout(i2);
                m1985h.f2183h.mo370e().mo150g(i2, TimeUnit.MILLISECONDS);
                m1985h.f2184i.mo1013e().mo150g(i3, TimeUnit.MILLISECONDS);
                wlVar = new wl(this, m1985h.f2183h, m1985h.f2184i);
            }
            synchronized (this.f2077b) {
                m1985h.f2182g++;
                this.f2082g = wlVar;
            }
            return wlVar;
        } catch (IOException e) {
            throw new hm(e);
        }
    }

    /* renamed from: l */
    public void m1989l() {
        m1983f(true, false, false);
    }

    /* renamed from: m */
    public boolean m1990m(hm hmVar) {
        if (this.f2079d != null) {
            m1982e(hmVar.m1577c());
        }
        im imVar = this.f2078c;
        return (imVar == null || imVar.m1708c()) && m1986i(hmVar);
    }

    /* renamed from: n */
    public boolean m1991n(IOException iOException, jn jnVar) {
        lm lmVar = this.f2079d;
        if (lmVar != null) {
            int i = lmVar.f2182g;
            m1982e(iOException);
            if (i == 1) {
                return false;
            }
        }
        boolean z = jnVar == null || (jnVar instanceof gm);
        im imVar = this.f2078c;
        return (imVar == null || imVar.m1708c()) && m1987j(iOException) && z;
    }

    /* renamed from: o */
    public void m1992o() {
        m1983f(false, true, false);
    }

    /* renamed from: p */
    public final void m1993p(lm lmVar) {
        int size = lmVar.f2185j.size();
        for (int i = 0; i < size; i++) {
            if (lmVar.f2185j.get(i).get() == this) {
                lmVar.f2185j.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: q */
    public final zk m1994q() {
        return uk.f3196b.mo2177g(this.f2077b);
    }

    /* renamed from: r */
    public void m1995r(bm bmVar) {
        synchronized (this.f2077b) {
            if (bmVar != null) {
                if (bmVar == this.f2082g) {
                }
            }
            throw new IllegalStateException("expected " + this.f2082g + " but was " + bmVar);
        }
        m1983f(false, false, true);
    }

    public String toString() {
        return this.f2076a.toString();
    }
}

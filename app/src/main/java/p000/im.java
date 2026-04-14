package p000;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class im {

    /* renamed from: a */
    public final pj f1808a;

    /* renamed from: b */
    public final zk f1809b;

    /* renamed from: c */
    public Proxy f1810c;

    /* renamed from: d */
    public InetSocketAddress f1811d;

    /* renamed from: f */
    public int f1813f;

    /* renamed from: h */
    public int f1815h;

    /* renamed from: e */
    public List<Proxy> f1812e = Collections.emptyList();

    /* renamed from: g */
    public List<InetSocketAddress> f1814g = Collections.emptyList();

    /* renamed from: i */
    public final List<rk> f1816i = new ArrayList();

    public im(pj pjVar, zk zkVar) {
        this.f1808a = pjVar;
        this.f1809b = zkVar;
        m1717l(pjVar.m2691m(), pjVar.m2685g());
    }

    /* renamed from: b */
    public static String m1706b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    /* renamed from: a */
    public void m1707a(rk rkVar, IOException iOException) {
        if (rkVar.m2913b().type() != Proxy.Type.DIRECT && this.f1808a.m2686h() != null) {
            this.f1808a.m2686h().connectFailed(this.f1808a.m2691m().m1538F(), rkVar.m2913b().address(), iOException);
        }
        this.f1809b.m3845b(rkVar);
    }

    /* renamed from: c */
    public boolean m1708c() {
        return m1709d() || m1711f() || m1710e();
    }

    /* renamed from: d */
    public final boolean m1709d() {
        return this.f1815h < this.f1814g.size();
    }

    /* renamed from: e */
    public final boolean m1710e() {
        return !this.f1816i.isEmpty();
    }

    /* renamed from: f */
    public final boolean m1711f() {
        return this.f1813f < this.f1812e.size();
    }

    /* renamed from: g */
    public rk m1712g() {
        if (!m1709d()) {
            if (!m1711f()) {
                if (m1710e()) {
                    return m1714i();
                }
                throw new NoSuchElementException();
            }
            this.f1810c = m1715j();
        }
        InetSocketAddress m1713h = m1713h();
        this.f1811d = m1713h;
        rk rkVar = new rk(this.f1808a, this.f1810c, m1713h);
        if (!this.f1809b.m3846c(rkVar)) {
            return rkVar;
        }
        this.f1816i.add(rkVar);
        return m1712g();
    }

    /* renamed from: h */
    public final InetSocketAddress m1713h() {
        if (m1709d()) {
            List<InetSocketAddress> list = this.f1814g;
            int i = this.f1815h;
            this.f1815h = i + 1;
            return list.get(i);
        }
        throw new SocketException("No route to " + this.f1808a.m2689k() + "; exhausted inet socket addresses: " + this.f1814g);
    }

    /* renamed from: i */
    public final rk m1714i() {
        return this.f1816i.remove(0);
    }

    /* renamed from: j */
    public final Proxy m1715j() {
        if (m1711f()) {
            List<Proxy> list = this.f1812e;
            int i = this.f1813f;
            this.f1813f = i + 1;
            Proxy proxy = list.get(i);
            m1716k(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f1808a.m2689k() + "; exhausted proxy configurations: " + this.f1812e);
    }

    /* renamed from: k */
    public final void m1716k(Proxy proxy) {
        String m2689k;
        int m2690l;
        this.f1814g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            m2689k = this.f1808a.m2689k();
            m2690l = this.f1808a.m2690l();
        } else {
            SocketAddress address = proxy.address();
            if (!(address instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
            m2689k = m1706b(inetSocketAddress);
            m2690l = inetSocketAddress.getPort();
        }
        if (m2690l < 1 || m2690l > 65535) {
            throw new SocketException("No route to " + m2689k + ":" + m2690l + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f1814g.add(InetSocketAddress.createUnresolved(m2689k, m2690l));
        } else {
            List<InetAddress> mo987a = this.f1808a.m2682d().mo987a(m2689k);
            int size = mo987a.size();
            for (int i = 0; i < size; i++) {
                this.f1814g.add(new InetSocketAddress(mo987a.get(i), m2690l));
            }
        }
        this.f1815h = 0;
    }

    /* renamed from: l */
    public final void m1717l(hk hkVar, Proxy proxy) {
        if (proxy != null) {
            this.f1812e = Collections.singletonList(proxy);
        } else {
            this.f1812e = new ArrayList();
            List<Proxy> select = this.f1808a.m2686h().select(hkVar.m1538F());
            if (select != null) {
                this.f1812e.addAll(select);
            }
            this.f1812e.removeAll(Collections.singleton(Proxy.NO_PROXY));
            this.f1812e.add(Proxy.NO_PROXY);
        }
        this.f1813f = 0;
    }
}

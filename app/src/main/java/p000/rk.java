package p000;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class rk {

    /* renamed from: a */
    public final pj f2867a;

    /* renamed from: b */
    public final Proxy f2868b;

    /* renamed from: c */
    public final InetSocketAddress f2869c;

    public rk(pj pjVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (pjVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f2867a = pjVar;
        this.f2868b = proxy;
        this.f2869c = inetSocketAddress;
    }

    /* renamed from: a */
    public pj m2912a() {
        return this.f2867a;
    }

    /* renamed from: b */
    public Proxy m2913b() {
        return this.f2868b;
    }

    /* renamed from: c */
    public InetSocketAddress m2914c() {
        return this.f2869c;
    }

    /* renamed from: d */
    public boolean m2915d() {
        return this.f2867a.f2650i != null && this.f2868b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof rk)) {
            return false;
        }
        rk rkVar = (rk) obj;
        return this.f2867a.equals(rkVar.f2867a) && this.f2868b.equals(rkVar.f2868b) && this.f2869c.equals(rkVar.f2869c);
    }

    public int hashCode() {
        return ((((527 + this.f2867a.hashCode()) * 31) + this.f2868b.hashCode()) * 31) + this.f2869c.hashCode();
    }
}

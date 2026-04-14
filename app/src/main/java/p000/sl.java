package p000;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.util.List;
import p000.nk;

/* loaded from: classes.dex */
public final class sl implements qj {

    /* renamed from: a */
    public static final qj f2999a = new sl();

    @Override // p000.qj
    /* renamed from: a */
    public nk mo2822a(Proxy proxy, pk pkVar) {
        PasswordAuthentication requestPasswordAuthentication;
        List<wj> m2704m = pkVar.m2704m();
        nk m2712u = pkVar.m2712u();
        hk m2384j = m2712u.m2384j();
        int size = m2704m.size();
        for (int i = 0; i < size; i++) {
            wj wjVar = m2704m.get(i);
            if ("Basic".equalsIgnoreCase(wjVar.m3464b()) && (requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(m2384j.m1546q(), m3037c(proxy, m2384j), m2384j.m1534A(), m2384j.m1537E(), wjVar.m3463a(), wjVar.m3464b(), m2384j.m1539G(), Authenticator.RequestorType.SERVER)) != null) {
                String m357a = bk.m357a(requestPasswordAuthentication.getUserName(), new String(requestPasswordAuthentication.getPassword()));
                nk.C0490b m2387m = m2712u.m2387m();
                m2387m.m2398h("Authorization", m357a);
                return m2387m.m2397g();
            }
        }
        return null;
    }

    @Override // p000.qj
    /* renamed from: b */
    public nk mo2823b(Proxy proxy, pk pkVar) {
        List<wj> m2704m = pkVar.m2704m();
        nk m2712u = pkVar.m2712u();
        hk m2384j = m2712u.m2384j();
        int size = m2704m.size();
        for (int i = 0; i < size; i++) {
            wj wjVar = m2704m.get(i);
            if ("Basic".equalsIgnoreCase(wjVar.m3464b())) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), m3037c(proxy, m2384j), inetSocketAddress.getPort(), m2384j.m1537E(), wjVar.m3463a(), wjVar.m3464b(), m2384j.m1539G(), Authenticator.RequestorType.PROXY);
                if (requestPasswordAuthentication != null) {
                    String m357a = bk.m357a(requestPasswordAuthentication.getUserName(), new String(requestPasswordAuthentication.getPassword()));
                    nk.C0490b m2387m = m2712u.m2387m();
                    m2387m.m2398h("Proxy-Authorization", m357a);
                    return m2387m.m2397g();
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final InetAddress m3037c(Proxy proxy, hk hkVar) {
        return (proxy == null || proxy.type() == Proxy.Type.DIRECT) ? InetAddress.getByName(hkVar.m1546q()) : ((InetSocketAddress) proxy.address()).getAddress();
    }
}

package p000;

import java.net.Proxy;

/* loaded from: classes.dex */
public final class fm {
    /* renamed from: a */
    public static String m1219a(nk nkVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(nkVar.m2386l());
        sb.append(' ');
        boolean m1220b = m1220b(nkVar, type);
        hk m2384j = nkVar.m2384j();
        if (m1220b) {
            sb.append(m2384j);
        } else {
            sb.append(m1221c(m2384j));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* renamed from: b */
    public static boolean m1220b(nk nkVar, Proxy.Type type) {
        return !nkVar.m2385k() && type == Proxy.Type.HTTP;
    }

    /* renamed from: c */
    public static String m1221c(hk hkVar) {
        String m1542m = hkVar.m1542m();
        String m1544o = hkVar.m1544o();
        if (m1544o == null) {
            return m1542m;
        }
        return m1542m + '?' + m1544o;
    }
}

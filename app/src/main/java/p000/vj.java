package p000;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class vj {

    /* renamed from: b */
    public static final vj f3271b = new C0653b().m3346b();

    /* renamed from: a */
    public final Map<String, Set<xm>> f3272a;

    /* renamed from: vj$b */
    public static final class C0653b {

        /* renamed from: a */
        public final Map<String, Set<xm>> f3273a = new LinkedHashMap();

        /* renamed from: b */
        public vj m3346b() {
            return new vj(this);
        }
    }

    public vj(C0653b c0653b) {
        this.f3272a = al.m133l(c0653b.f3273a);
    }

    /* renamed from: c */
    public static String m3341c(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha1/" + m3342d((X509Certificate) certificate).mo1718a();
    }

    /* renamed from: d */
    public static xm m3342d(X509Certificate x509Certificate) {
        return al.m137p(xm.m3567h(x509Certificate.getPublicKey().getEncoded()));
    }

    /* renamed from: a */
    public void m3343a(String str, List<Certificate> list) {
        Set<xm> m3344b = m3344b(str);
        if (m3344b == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (m3344b.contains(m3342d((X509Certificate) list.get(i)))) {
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            sb.append("\n    ");
            sb.append(m3341c(x509Certificate));
            sb.append(": ");
            sb.append(x509Certificate.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (xm xmVar : m3344b) {
            sb.append("\n    sha1/");
            sb.append(xmVar.mo1718a());
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    /* renamed from: b */
    public Set<xm> m3344b(String str) {
        Set<xm> set;
        Set<xm> set2 = this.f3272a.get(str);
        int indexOf = str.indexOf(46);
        if (indexOf != str.lastIndexOf(46)) {
            set = this.f3272a.get("*." + str.substring(indexOf + 1));
        } else {
            set = null;
        }
        if (set2 == null && set == null) {
            return null;
        }
        if (set2 == null || set == null) {
            return set2 != null ? set2 : set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(set2);
        linkedHashSet.addAll(set);
        return linkedHashSet;
    }
}

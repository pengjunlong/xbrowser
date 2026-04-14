package p000;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes.dex */
public final class qm implements rm {

    /* renamed from: a */
    public final Map<X500Principal, List<X509Certificate>> f2770a = new LinkedHashMap();

    public qm(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            List<X509Certificate> list = this.f2770a.get(subjectX500Principal);
            if (list == null) {
                list = new ArrayList<>(1);
                this.f2770a.put(subjectX500Principal, list);
            }
            list.add(x509Certificate);
        }
    }

    @Override // p000.rm
    /* renamed from: a */
    public X509Certificate mo2268a(X509Certificate x509Certificate) {
        List<X509Certificate> list = this.f2770a.get(x509Certificate.getIssuerX500Principal());
        if (list == null) {
            return null;
        }
        for (X509Certificate x509Certificate2 : list) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}

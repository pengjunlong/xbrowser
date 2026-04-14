package p000;

import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class fk {

    /* renamed from: a */
    public final String f1339a;

    /* renamed from: b */
    public final List<Certificate> f1340b;

    /* renamed from: c */
    public final List<Certificate> f1341c;

    public fk(String str, List<Certificate> list, List<Certificate> list2) {
        this.f1339a = str;
        this.f1340b = list;
        this.f1341c = list2;
    }

    /* renamed from: b */
    public static fk m1185b(SSLSession sSLSession) {
        Certificate[] certificateArr;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        try {
            certificateArr = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            certificateArr = null;
        }
        List m132k = certificateArr != null ? al.m132k(certificateArr) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new fk(cipherSuite, m132k, localCertificates != null ? al.m132k(localCertificates) : Collections.emptyList());
    }

    /* renamed from: a */
    public String m1186a() {
        return this.f1339a;
    }

    /* renamed from: c */
    public List<Certificate> m1187c() {
        return this.f1340b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof fk)) {
            return false;
        }
        fk fkVar = (fk) obj;
        return this.f1339a.equals(fkVar.f1339a) && this.f1340b.equals(fkVar.f1340b) && this.f1341c.equals(fkVar.f1341c);
    }

    public int hashCode() {
        return ((((527 + this.f1339a.hashCode()) * 31) + this.f1340b.hashCode()) * 31) + this.f1341c.hashCode();
    }
}

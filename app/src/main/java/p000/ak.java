package p000;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class ak {

    /* renamed from: e */
    public static final xj[] f75e = {xj.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, xj.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, xj.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, xj.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, xj.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, xj.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, xj.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, xj.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, xj.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, xj.TLS_RSA_WITH_AES_128_GCM_SHA256, xj.TLS_RSA_WITH_AES_128_CBC_SHA, xj.TLS_RSA_WITH_AES_256_CBC_SHA, xj.TLS_RSA_WITH_3DES_EDE_CBC_SHA};

    /* renamed from: f */
    public static final ak f76f;

    /* renamed from: g */
    public static final ak f77g;

    /* renamed from: h */
    public static final ak f78h;

    /* renamed from: a */
    public final boolean f79a;

    /* renamed from: b */
    public final boolean f80b;

    /* renamed from: c */
    public final String[] f81c;

    /* renamed from: d */
    public final String[] f82d;

    /* renamed from: ak$b */
    public static final class C0022b {

        /* renamed from: a */
        public boolean f83a;

        /* renamed from: b */
        public String[] f84b;

        /* renamed from: c */
        public String[] f85c;

        /* renamed from: d */
        public boolean f86d;

        public C0022b(ak akVar) {
            this.f83a = akVar.f79a;
            this.f84b = akVar.f81c;
            this.f85c = akVar.f82d;
            this.f86d = akVar.f80b;
        }

        public C0022b(boolean z) {
            this.f83a = z;
        }

        /* renamed from: e */
        public ak m116e() {
            return new ak(this);
        }

        /* renamed from: f */
        public C0022b m117f(xj... xjVarArr) {
            if (!this.f83a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[xjVarArr.length];
            for (int i = 0; i < xjVarArr.length; i++) {
                strArr[i] = xjVarArr[i].f3597a;
            }
            m118g(strArr);
            return this;
        }

        /* renamed from: g */
        public C0022b m118g(String... strArr) {
            if (!this.f83a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f84b = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: h */
        public C0022b m119h(boolean z) {
            if (!this.f83a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f86d = z;
            return this;
        }

        /* renamed from: i */
        public C0022b m120i(sk... skVarArr) {
            if (!this.f83a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[skVarArr.length];
            for (int i = 0; i < skVarArr.length; i++) {
                strArr[i] = skVarArr[i].f2998a;
            }
            m121j(strArr);
            return this;
        }

        /* renamed from: j */
        public C0022b m121j(String... strArr) {
            if (!this.f83a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f85c = (String[]) strArr.clone();
            return this;
        }
    }

    static {
        C0022b c0022b = new C0022b(true);
        c0022b.m117f(f75e);
        c0022b.m120i(sk.TLS_1_2, sk.TLS_1_1, sk.TLS_1_0);
        c0022b.m119h(true);
        ak m116e = c0022b.m116e();
        f76f = m116e;
        C0022b c0022b2 = new C0022b(m116e);
        c0022b2.m120i(sk.TLS_1_0);
        c0022b2.m119h(true);
        f77g = c0022b2.m116e();
        f78h = new C0022b(false).m116e();
    }

    public ak(C0022b c0022b) {
        this.f79a = c0022b.f83a;
        this.f81c = c0022b.f84b;
        this.f82d = c0022b.f85c;
        this.f80b = c0022b.f86d;
    }

    /* renamed from: h */
    public static boolean m105h(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (al.m127f(strArr2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m106e(SSLSocket sSLSocket, boolean z) {
        ak m109i = m109i(sSLSocket, z);
        String[] strArr = m109i.f82d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = m109i.f81c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ak)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ak akVar = (ak) obj;
        boolean z = this.f79a;
        if (z != akVar.f79a) {
            return false;
        }
        return !z || (Arrays.equals(this.f81c, akVar.f81c) && Arrays.equals(this.f82d, akVar.f82d) && this.f80b == akVar.f80b);
    }

    /* renamed from: f */
    public List<xj> m107f() {
        String[] strArr = this.f81c;
        if (strArr == null) {
            return null;
        }
        xj[] xjVarArr = new xj[strArr.length];
        int i = 0;
        while (true) {
            String[] strArr2 = this.f81c;
            if (i >= strArr2.length) {
                return al.m132k(xjVarArr);
            }
            xjVarArr[i] = xj.m3552a(strArr2[i]);
            i++;
        }
    }

    /* renamed from: g */
    public boolean m108g(SSLSocket sSLSocket) {
        if (!this.f79a) {
            return false;
        }
        String[] strArr = this.f82d;
        if (strArr != null && !m105h(strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f81c;
        return strArr2 == null || m105h(strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public int hashCode() {
        if (this.f79a) {
            return ((((527 + Arrays.hashCode(this.f81c)) * 31) + Arrays.hashCode(this.f82d)) * 31) + (!this.f80b ? 1 : 0);
        }
        return 17;
    }

    /* renamed from: i */
    public final ak m109i(SSLSocket sSLSocket, boolean z) {
        String[] strArr = this.f81c;
        String[] enabledCipherSuites = strArr != null ? (String[]) al.m135n(String.class, strArr, sSLSocket.getEnabledCipherSuites()) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = this.f82d;
        String[] enabledProtocols = strArr2 != null ? (String[]) al.m135n(String.class, strArr2, sSLSocket.getEnabledProtocols()) : sSLSocket.getEnabledProtocols();
        if (z && al.m127f(sSLSocket.getSupportedCipherSuites(), "TLS_FALLBACK_SCSV")) {
            enabledCipherSuites = al.m126e(enabledCipherSuites, "TLS_FALLBACK_SCSV");
        }
        C0022b c0022b = new C0022b(this);
        c0022b.m118g(enabledCipherSuites);
        c0022b.m121j(enabledProtocols);
        return c0022b.m116e();
    }

    /* renamed from: j */
    public boolean m110j() {
        return this.f80b;
    }

    /* renamed from: k */
    public List<sk> m111k() {
        String[] strArr = this.f82d;
        if (strArr == null) {
            return null;
        }
        sk[] skVarArr = new sk[strArr.length];
        int i = 0;
        while (true) {
            String[] strArr2 = this.f82d;
            if (i >= strArr2.length) {
                return al.m132k(skVarArr);
            }
            skVarArr[i] = sk.m3036a(strArr2[i]);
            i++;
        }
    }

    public String toString() {
        if (!this.f79a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f81c != null ? m107f().toString() : "[all enabled]") + ", tlsVersions=" + (this.f82d != null ? m111k().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f80b + ")";
    }
}

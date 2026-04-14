package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class kk {

    /* renamed from: e */
    public static final jk f2041e = jk.m1824c("multipart/mixed");

    /* renamed from: f */
    public static final jk f2042f;

    /* renamed from: g */
    public static final byte[] f2043g;

    /* renamed from: h */
    public static final byte[] f2044h;

    /* renamed from: i */
    public static final byte[] f2045i;

    /* renamed from: a */
    public final xm f2046a;

    /* renamed from: b */
    public jk f2047b;

    /* renamed from: c */
    public final List<gk> f2048c;

    /* renamed from: d */
    public final List<ok> f2049d;

    /* renamed from: kk$a */
    public static final class C0429a extends ok {

        /* renamed from: a */
        public final xm f2050a;

        /* renamed from: b */
        public final jk f2051b;

        /* renamed from: c */
        public final List<gk> f2052c;

        /* renamed from: d */
        public final List<ok> f2053d;

        /* renamed from: e */
        public long f2054e = -1;

        public C0429a(jk jkVar, xm xmVar, List<gk> list, List<ok> list2) {
            if (jkVar == null) {
                throw new NullPointerException("type == null");
            }
            this.f2050a = xmVar;
            this.f2051b = jk.m1824c(jkVar + "; boundary=" + xmVar.mo1726m());
            this.f2052c = al.m131j(list);
            this.f2053d = al.m131j(list2);
        }

        @Override // p000.ok
        /* renamed from: a */
        public long mo1942a() {
            long j = this.f2054e;
            if (j != -1) {
                return j;
            }
            long m1945i = m1945i(null, true);
            this.f2054e = m1945i;
            return m1945i;
        }

        @Override // p000.ok
        /* renamed from: b */
        public jk mo1943b() {
            return this.f2051b;
        }

        @Override // p000.ok
        /* renamed from: h */
        public void mo1944h(vm vmVar) {
            m1945i(vmVar, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: i */
        public final long m1945i(vm vmVar, boolean z) {
            um umVar;
            if (z) {
                vmVar = new um();
                umVar = vmVar;
            } else {
                umVar = 0;
            }
            int size = this.f2052c.size();
            long j = 0;
            for (int i = 0; i < size; i++) {
                gk gkVar = this.f2052c.get(i);
                ok okVar = this.f2053d.get(i);
                vmVar.write(kk.f2045i);
                vmVar.mo1104k(this.f2050a);
                vmVar.write(kk.f2044h);
                if (gkVar != null) {
                    int m1368g = gkVar.m1368g();
                    for (int i2 = 0; i2 < m1368g; i2++) {
                        vmVar.mo1108x(gkVar.m1366d(i2)).write(kk.f2043g).mo1108x(gkVar.m1369h(i2)).write(kk.f2044h);
                    }
                }
                jk mo1943b = okVar.mo1943b();
                if (mo1943b != null) {
                    vmVar.mo1108x("Content-Type: ").mo1108x(mo1943b.toString()).write(kk.f2044h);
                }
                long mo1942a = okVar.mo1942a();
                if (mo1942a != -1) {
                    vmVar.mo1108x("Content-Length: ").mo1109z(mo1942a).write(kk.f2044h);
                } else if (z) {
                    umVar.m3233K();
                    return -1L;
                }
                vmVar.write(kk.f2044h);
                if (z) {
                    j += mo1942a;
                } else {
                    this.f2053d.get(i).mo1944h(vmVar);
                }
                vmVar.write(kk.f2044h);
            }
            vmVar.write(kk.f2045i);
            vmVar.mo1104k(this.f2050a);
            vmVar.write(kk.f2045i);
            vmVar.write(kk.f2044h);
            if (!z) {
                return j;
            }
            long m3247Y = j + umVar.m3247Y();
            umVar.m3233K();
            return m3247Y;
        }
    }

    static {
        jk.m1824c("multipart/alternative");
        jk.m1824c("multipart/digest");
        jk.m1824c("multipart/parallel");
        f2042f = jk.m1824c("multipart/form-data");
        f2043g = new byte[]{58, 32};
        f2044h = new byte[]{13, 10};
        f2045i = new byte[]{45, 45};
    }

    public kk() {
        this(UUID.randomUUID().toString());
    }

    public kk(String str) {
        this.f2047b = f2041e;
        this.f2048c = new ArrayList();
        this.f2049d = new ArrayList();
        this.f2046a = xm.m3566d(str);
    }

    /* renamed from: f */
    public static StringBuilder m1937f(StringBuilder sb, String str) {
        String str2;
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                str2 = "%0A";
            } else if (charAt == '\r') {
                str2 = "%0D";
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                str2 = "%22";
            }
            sb.append(str2);
        }
        sb.append('\"');
        return sb;
    }

    /* renamed from: d */
    public kk m1938d(String str, String str2, ok okVar) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        StringBuilder sb = new StringBuilder("form-data; name=");
        m1937f(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            m1937f(sb, str2);
        }
        m1939e(gk.m1363f("Content-Disposition", sb.toString()), okVar);
        return this;
    }

    /* renamed from: e */
    public kk m1939e(gk gkVar, ok okVar) {
        if (okVar == null) {
            throw new NullPointerException("body == null");
        }
        if (gkVar != null && gkVar.m1364a("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (gkVar != null && gkVar.m1364a("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        this.f2048c.add(gkVar);
        this.f2049d.add(okVar);
        return this;
    }

    /* renamed from: g */
    public ok m1940g() {
        if (this.f2048c.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        return new C0429a(this.f2047b, this.f2046a, this.f2048c, this.f2049d);
    }

    /* renamed from: h */
    public kk m1941h(jk jkVar) {
        if (jkVar == null) {
            throw new NullPointerException("type == null");
        }
        if (jkVar.m1827d().equals("multipart")) {
            this.f2047b = jkVar;
            return this;
        }
        throw new IllegalArgumentException("multipart != " + jkVar);
    }
}

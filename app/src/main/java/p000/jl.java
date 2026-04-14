package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class jl {

    /* renamed from: a */
    public static final hl[] f1917a = {new hl(hl.f1659h, ""), new hl(hl.f1656e, "GET"), new hl(hl.f1656e, "POST"), new hl(hl.f1657f, "/"), new hl(hl.f1657f, "/index.html"), new hl(hl.f1658g, "http"), new hl(hl.f1658g, "https"), new hl(hl.f1655d, "200"), new hl(hl.f1655d, "204"), new hl(hl.f1655d, "206"), new hl(hl.f1655d, "304"), new hl(hl.f1655d, "400"), new hl(hl.f1655d, "404"), new hl(hl.f1655d, "500"), new hl("accept-charset", ""), new hl("accept-encoding", "gzip, deflate"), new hl("accept-language", ""), new hl("accept-ranges", ""), new hl("accept", ""), new hl("access-control-allow-origin", ""), new hl("age", ""), new hl("allow", ""), new hl("authorization", ""), new hl("cache-control", ""), new hl("content-disposition", ""), new hl("content-encoding", ""), new hl("content-language", ""), new hl("content-length", ""), new hl("content-location", ""), new hl("content-range", ""), new hl("content-type", ""), new hl("cookie", ""), new hl("date", ""), new hl("etag", ""), new hl("expect", ""), new hl("expires", ""), new hl("from", ""), new hl("host", ""), new hl("if-match", ""), new hl("if-modified-since", ""), new hl("if-none-match", ""), new hl("if-range", ""), new hl("if-unmodified-since", ""), new hl("last-modified", ""), new hl("link", ""), new hl("location", ""), new hl("max-forwards", ""), new hl("proxy-authenticate", ""), new hl("proxy-authorization", ""), new hl("range", ""), new hl("referer", ""), new hl("refresh", ""), new hl("retry-after", ""), new hl("server", ""), new hl("set-cookie", ""), new hl("strict-transport-security", ""), new hl("transfer-encoding", ""), new hl("user-agent", ""), new hl("vary", ""), new hl("via", ""), new hl("www-authenticate", "")};

    /* renamed from: b */
    public static final Map<xm, Integer> f1918b = m1832e();

    /* renamed from: jl$a */
    public static final class C0408a {

        /* renamed from: b */
        public final wm f1920b;

        /* renamed from: c */
        public int f1921c;

        /* renamed from: d */
        public int f1922d;

        /* renamed from: f */
        public int f1924f;

        /* renamed from: a */
        public final List<hl> f1919a = new ArrayList();

        /* renamed from: e */
        public hl[] f1923e = new hl[8];

        /* renamed from: g */
        public int f1925g = 0;

        /* renamed from: h */
        public int f1926h = 0;

        public C0408a(int i, kn knVar) {
            this.f1924f = r0.length - 1;
            this.f1921c = i;
            this.f1922d = i;
            this.f1920b = dn.m1005c(knVar);
        }

        /* renamed from: a */
        public final void m1833a() {
            int i = this.f1922d;
            int i2 = this.f1926h;
            if (i < i2) {
                if (i == 0) {
                    m1834b();
                } else {
                    m1836d(i2 - i);
                }
            }
        }

        /* renamed from: b */
        public final void m1834b() {
            this.f1919a.clear();
            Arrays.fill(this.f1923e, (Object) null);
            this.f1924f = this.f1923e.length - 1;
            this.f1925g = 0;
            this.f1926h = 0;
        }

        /* renamed from: c */
        public final int m1835c(int i) {
            return this.f1924f + 1 + i;
        }

        /* renamed from: d */
        public final int m1836d(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f1923e.length;
                while (true) {
                    length--;
                    if (length < this.f1924f || i <= 0) {
                        break;
                    }
                    hl[] hlVarArr = this.f1923e;
                    i -= hlVarArr[length].f1664c;
                    this.f1926h -= hlVarArr[length].f1664c;
                    this.f1925g--;
                    i2++;
                }
                hl[] hlVarArr2 = this.f1923e;
                int i3 = this.f1924f;
                System.arraycopy(hlVarArr2, i3 + 1, hlVarArr2, i3 + 1 + i2, this.f1925g);
                this.f1924f += i2;
            }
            return i2;
        }

        /* renamed from: e */
        public List<hl> m1837e() {
            ArrayList arrayList = new ArrayList(this.f1919a);
            this.f1919a.clear();
            return arrayList;
        }

        /* renamed from: f */
        public final xm m1838f(int i) {
            return (m1841i(i) ? jl.f1917a[i] : this.f1923e[m1835c(i - jl.f1917a.length)]).f1662a;
        }

        /* renamed from: g */
        public void m1839g(int i) {
            this.f1921c = i;
            this.f1922d = i;
            m1833a();
        }

        /* renamed from: h */
        public final void m1840h(int i, hl hlVar) {
            this.f1919a.add(hlVar);
            int i2 = hlVar.f1664c;
            if (i != -1) {
                i2 -= this.f1923e[m1835c(i)].f1664c;
            }
            int i3 = this.f1922d;
            if (i2 > i3) {
                m1834b();
                return;
            }
            int m1836d = m1836d((this.f1926h + i2) - i3);
            if (i == -1) {
                int i4 = this.f1925g + 1;
                hl[] hlVarArr = this.f1923e;
                if (i4 > hlVarArr.length) {
                    hl[] hlVarArr2 = new hl[hlVarArr.length * 2];
                    System.arraycopy(hlVarArr, 0, hlVarArr2, hlVarArr.length, hlVarArr.length);
                    this.f1924f = this.f1923e.length - 1;
                    this.f1923e = hlVarArr2;
                }
                int i5 = this.f1924f;
                this.f1924f = i5 - 1;
                this.f1923e[i5] = hlVar;
                this.f1925g++;
            } else {
                this.f1923e[i + m1835c(i) + m1836d] = hlVar;
            }
            this.f1926h += i2;
        }

        /* renamed from: i */
        public final boolean m1841i(int i) {
            return i >= 0 && i <= jl.f1917a.length - 1;
        }

        /* renamed from: j */
        public final int m1842j() {
            return this.f1920b.readByte() & 255;
        }

        /* renamed from: k */
        public xm m1843k() {
            int m1842j = m1842j();
            boolean z = (m1842j & 128) == 128;
            int m1846n = m1846n(m1842j, 127);
            return z ? xm.m3567h(ll.m2178d().m2181c(this.f1920b.mo1226G(m1846n))) : this.f1920b.mo1236w(m1846n);
        }

        /* renamed from: l */
        public void m1844l() {
            while (!this.f1920b.mo1224B()) {
                int readByte = this.f1920b.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                }
                if ((readByte & 128) == 128) {
                    m1845m(m1846n(readByte, 127) - 1);
                } else if (readByte == 64) {
                    m1848p();
                } else if ((readByte & 64) == 64) {
                    m1847o(m1846n(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    int m1846n = m1846n(readByte, 31);
                    this.f1922d = m1846n;
                    if (m1846n < 0 || m1846n > this.f1921c) {
                        throw new IOException("Invalid dynamic table size update " + this.f1922d);
                    }
                    m1833a();
                } else if (readByte == 16 || readByte == 0) {
                    m1850r();
                } else {
                    m1849q(m1846n(readByte, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final void m1845m(int i) {
            if (m1841i(i)) {
                this.f1919a.add(jl.f1917a[i]);
                return;
            }
            int m1835c = m1835c(i - jl.f1917a.length);
            if (m1835c >= 0) {
                hl[] hlVarArr = this.f1923e;
                if (m1835c <= hlVarArr.length - 1) {
                    this.f1919a.add(hlVarArr[m1835c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: n */
        public int m1846n(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int m1842j = m1842j();
                if ((m1842j & 128) == 0) {
                    return i2 + (m1842j << i4);
                }
                i2 += (m1842j & 127) << i4;
                i4 += 7;
            }
        }

        /* renamed from: o */
        public final void m1847o(int i) {
            m1840h(-1, new hl(m1838f(i), m1843k()));
        }

        /* renamed from: p */
        public final void m1848p() {
            xm m1843k = m1843k();
            jl.m1829b(m1843k);
            m1840h(-1, new hl(m1843k, m1843k()));
        }

        /* renamed from: q */
        public final void m1849q(int i) {
            this.f1919a.add(new hl(m1838f(i), m1843k()));
        }

        /* renamed from: r */
        public final void m1850r() {
            xm m1843k = m1843k();
            jl.m1829b(m1843k);
            this.f1919a.add(new hl(m1843k, m1843k()));
        }
    }

    /* renamed from: jl$b */
    public static final class C0409b {

        /* renamed from: a */
        public final um f1927a;

        public C0409b(um umVar) {
            this.f1927a = umVar;
        }

        /* renamed from: a */
        public void m1851a(xm xmVar) {
            m1853c(xmVar.mo1723j(), 127, 0);
            this.f1927a.c0(xmVar);
        }

        /* renamed from: b */
        public void m1852b(List<hl> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                xm mo1724k = list.get(i).f1662a.mo1724k();
                Integer num = (Integer) jl.f1918b.get(mo1724k);
                if (num != null) {
                    m1853c(num.intValue() + 1, 15, 0);
                } else {
                    this.f1927a.f0(0);
                    m1851a(mo1724k);
                }
                m1851a(list.get(i).f1663b);
            }
        }

        /* renamed from: c */
        public void m1853c(int i, int i2, int i3) {
            int i4;
            um umVar;
            if (i < i2) {
                umVar = this.f1927a;
                i4 = i | i3;
            } else {
                this.f1927a.f0(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.f1927a.f0(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                umVar = this.f1927a;
            }
            umVar.f0(i4);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ xm m1829b(xm xmVar) {
        m1831d(xmVar);
        return xmVar;
    }

    /* renamed from: d */
    public static xm m1831d(xm xmVar) {
        int mo1723j = xmVar.mo1723j();
        for (int i = 0; i < mo1723j; i++) {
            byte mo1719e = xmVar.mo1719e(i);
            if (mo1719e >= 65 && mo1719e <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + xmVar.mo1726m());
            }
        }
        return xmVar;
    }

    /* renamed from: e */
    public static Map<xm, Integer> m1832e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f1917a.length);
        int i = 0;
        while (true) {
            hl[] hlVarArr = f1917a;
            if (i >= hlVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(hlVarArr[i].f1662a)) {
                linkedHashMap.put(f1917a[i].f1662a, Integer.valueOf(i));
            }
            i++;
        }
    }
}

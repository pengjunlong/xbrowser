package p000;

import java.net.IDN;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class hk {

    /* renamed from: i */
    public static final char[] f1632i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f1633a;

    /* renamed from: b */
    public final String f1634b;

    /* renamed from: c */
    public final String f1635c;

    /* renamed from: d */
    public final String f1636d;

    /* renamed from: e */
    public final int f1637e;

    /* renamed from: f */
    public final List<String> f1638f;

    /* renamed from: g */
    public final String f1639g;

    /* renamed from: h */
    public final String f1640h;

    /* renamed from: hk$b */
    public static final class C0368b {

        /* renamed from: a */
        public String f1641a;

        /* renamed from: d */
        public String f1644d;

        /* renamed from: f */
        public final List<String> f1646f;

        /* renamed from: g */
        public List<String> f1647g;

        /* renamed from: h */
        public String f1648h;

        /* renamed from: b */
        public String f1642b = "";

        /* renamed from: c */
        public String f1643c = "";

        /* renamed from: e */
        public int f1645e = -1;

        /* renamed from: hk$b$a */
        public enum a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public C0368b() {
            ArrayList arrayList = new ArrayList();
            this.f1646f = arrayList;
            arrayList.add("");
        }

        /* renamed from: b */
        public static String m1550b(String str, int i, int i2) {
            String m1531w = hk.m1531w(str, i, i2, false);
            if (!m1531w.startsWith("[") || !m1531w.endsWith("]")) {
                return m1554f(m1531w);
            }
            InetAddress m1553e = m1553e(m1531w, 1, m1531w.length() - 1);
            if (m1553e == null) {
                return null;
            }
            byte[] address = m1553e.getAddress();
            if (address.length == 16) {
                return m1555j(address);
            }
            throw new AssertionError();
        }

        /* renamed from: c */
        public static boolean m1551c(String str) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public static boolean m1552d(String str, int i, int i2, byte[] bArr, int i3) {
            int i4 = i3;
            while (i < i2) {
                if (i4 == bArr.length) {
                    return false;
                }
                if (i4 != i3) {
                    if (str.charAt(i) != '.') {
                        return false;
                    }
                    i++;
                }
                int i5 = i;
                int i6 = 0;
                while (i5 < i2) {
                    char charAt = str.charAt(i5);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                        return false;
                    }
                    i5++;
                }
                if (i5 - i == 0) {
                    return false;
                }
                bArr[i4] = (byte) i6;
                i4++;
                i = i5;
            }
            return i4 == i3 + 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
        
            return null;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static InetAddress m1553e(String str, int i, int i2) {
            int i3;
            byte[] bArr = new byte[16];
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            while (true) {
                if (i < i2) {
                    if (i4 != 16) {
                        int i7 = i + 2;
                        if (i7 <= i2 && str.regionMatches(i, "::", 0, 2)) {
                            if (i5 == -1) {
                                i4 += 2;
                                i5 = i4;
                                if (i7 != i2) {
                                    i6 = i7;
                                    i = i6;
                                    int i8 = 0;
                                    while (i < i2) {
                                    }
                                    i3 = i - i6;
                                    if (i3 == 0) {
                                        break;
                                    }
                                    break;
                                }
                                break;
                            }
                            return null;
                        }
                        if (i4 != 0) {
                            if (str.regionMatches(i, ":", 0, 1)) {
                                i++;
                            } else {
                                if (!str.regionMatches(i, ".", 0, 1) || !m1552d(str, i6, i2, bArr, i4 - 2)) {
                                    return null;
                                }
                                i4 += 2;
                            }
                        }
                        i6 = i;
                        i = i6;
                        int i82 = 0;
                        while (i < i2) {
                            int m1525h = hk.m1525h(str.charAt(i));
                            if (m1525h == -1) {
                                break;
                            }
                            i82 = (i82 << 4) + m1525h;
                            i++;
                        }
                        i3 = i - i6;
                        if (i3 == 0 || i3 > 4) {
                            break;
                        }
                        int i9 = i4 + 1;
                        bArr[i4] = (byte) ((i82 >>> 8) & 255);
                        i4 = i9 + 1;
                        bArr[i9] = (byte) (i82 & 255);
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            if (i4 != 16) {
                if (i5 == -1) {
                    return null;
                }
                int i10 = i4 - i5;
                System.arraycopy(bArr, i5, bArr, 16 - i10, i10);
                Arrays.fill(bArr, i5, (16 - i4) + i5, (byte) 0);
            }
            try {
                return InetAddress.getByAddress(bArr);
            } catch (UnknownHostException unused) {
                throw new AssertionError();
            }
        }

        /* renamed from: f */
        public static String m1554f(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                if (m1551c(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: j */
        public static String m1555j(byte[] bArr) {
            int i = 0;
            int i2 = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < bArr.length) {
                int i5 = i3;
                while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                    i5 += 2;
                }
                int i6 = i5 - i3;
                if (i6 > i4) {
                    i2 = i3;
                    i4 = i6;
                }
                i3 = i5 + 2;
            }
            um umVar = new um();
            while (i < bArr.length) {
                if (i == i2) {
                    umVar.f0(58);
                    i += i4;
                    if (i == 16) {
                        umVar.f0(58);
                    }
                } else {
                    if (i > 0) {
                        umVar.f0(58);
                    }
                    umVar.h0(((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
                    i += 2;
                }
            }
            return umVar.m3244V();
        }

        /* renamed from: n */
        public static int m1556n(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(hk.m1522e(str, i, i2, "", false, false, true));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        /* renamed from: q */
        public static int m1557q(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        /* renamed from: v */
        public static int m1558v(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* renamed from: y */
        public static int m1559y(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        /* renamed from: a */
        public hk m1560a() {
            if (this.f1641a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f1644d != null) {
                return new hk(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* renamed from: g */
        public int m1561g() {
            int i = this.f1645e;
            return i != -1 ? i : hk.m1526i(this.f1641a);
        }

        /* renamed from: h */
        public C0368b m1562h(String str) {
            this.f1647g = str != null ? hk.m1517C(hk.m1523f(str, " \"'<>#", true, true, true)) : null;
            return this;
        }

        /* renamed from: i */
        public C0368b m1563i(String str) {
            if (str == null) {
                throw new IllegalArgumentException("host == null");
            }
            String m1550b = m1550b(str, 0, str.length());
            if (m1550b != null) {
                this.f1644d = m1550b;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: k */
        public final boolean m1564k(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: l */
        public final boolean m1565l(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: m */
        public a m1566m(hk hkVar, String str) {
            int m1527j;
            int i;
            int m1573w = m1573w(str, 0, str.length());
            int m1574x = m1574x(str, m1573w, str.length());
            if (m1558v(str, m1573w, m1574x) != -1) {
                if (str.regionMatches(true, m1573w, "https:", 0, 6)) {
                    this.f1641a = "https";
                    m1573w += 6;
                } else {
                    if (!str.regionMatches(true, m1573w, "http:", 0, 5)) {
                        return a.UNSUPPORTED_SCHEME;
                    }
                    this.f1641a = "http";
                    m1573w += 5;
                }
            } else {
                if (hkVar == null) {
                    return a.MISSING_SCHEME;
                }
                this.f1641a = hkVar.f1633a;
            }
            int m1559y = m1559y(str, m1573w, m1574x);
            char c = '?';
            char c2 = '#';
            if (m1559y >= 2 || hkVar == null || !hkVar.f1633a.equals(this.f1641a)) {
                int i2 = m1573w + m1559y;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    m1527j = hk.m1527j(str, i2, m1574x, "@/\\?#");
                    char charAt = m1527j != m1574x ? str.charAt(m1527j) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    }
                    if (charAt == '@') {
                        if (z) {
                            i = m1527j;
                            this.f1643c += "%40" + hk.m1522e(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                        } else {
                            int m1527j2 = hk.m1527j(str, i2, m1527j, ":");
                            i = m1527j;
                            String m1522e = hk.m1522e(str, i2, m1527j2, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                            if (z2) {
                                m1522e = this.f1642b + "%40" + m1522e;
                            }
                            this.f1642b = m1522e;
                            if (m1527j2 != i) {
                                this.f1643c = hk.m1522e(str, m1527j2 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                                z = true;
                            }
                            z2 = true;
                        }
                        i2 = i + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int m1557q = m1557q(str, i2, m1527j);
                int i3 = m1557q + 1;
                this.f1644d = m1550b(str, i2, m1557q);
                if (i3 < m1527j) {
                    int m1556n = m1556n(str, i3, m1527j);
                    this.f1645e = m1556n;
                    if (m1556n == -1) {
                        return a.INVALID_PORT;
                    }
                } else {
                    this.f1645e = hk.m1526i(this.f1641a);
                }
                if (this.f1644d == null) {
                    return a.INVALID_HOST;
                }
                m1573w = m1527j;
            } else {
                this.f1642b = hkVar.m1545p();
                this.f1643c = hkVar.m1541l();
                this.f1644d = hkVar.f1636d;
                this.f1645e = hkVar.f1637e;
                this.f1646f.clear();
                this.f1646f.addAll(hkVar.m1543n());
                if (m1573w == m1574x || str.charAt(m1573w) == '#') {
                    m1562h(hkVar.m1544o());
                }
            }
            int m1527j3 = hk.m1527j(str, m1573w, m1574x, "?#");
            m1571t(str, m1573w, m1527j3);
            if (m1527j3 < m1574x && str.charAt(m1527j3) == '?') {
                int m1527j4 = hk.m1527j(str, m1527j3, m1574x, "#");
                this.f1647g = hk.m1517C(hk.m1522e(str, m1527j3 + 1, m1527j4, " \"'<>#", true, true, true));
                m1527j3 = m1527j4;
            }
            if (m1527j3 < m1574x && str.charAt(m1527j3) == '#') {
                this.f1648h = hk.m1522e(str, 1 + m1527j3, m1574x, "", true, false, false);
            }
            return a.SUCCESS;
        }

        /* renamed from: o */
        public final void m1567o() {
            if (!this.f1646f.remove(r0.size() - 1).isEmpty() || this.f1646f.isEmpty()) {
                this.f1646f.add("");
            } else {
                this.f1646f.set(r0.size() - 1, "");
            }
        }

        /* renamed from: p */
        public C0368b m1568p(int i) {
            if (i > 0 && i <= 65535) {
                this.f1645e = i;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i);
        }

        /* renamed from: r */
        public final void m1569r(String str, int i, int i2, boolean z, boolean z2) {
            String m1522e = hk.m1522e(str, i, i2, " \"<>^`{}|/\\?#", z2, false, true);
            if (m1564k(m1522e)) {
                return;
            }
            if (m1565l(m1522e)) {
                m1567o();
                return;
            }
            if (this.f1646f.get(r9.size() - 1).isEmpty()) {
                this.f1646f.set(r9.size() - 1, m1522e);
            } else {
                this.f1646f.add(m1522e);
            }
            if (z) {
                this.f1646f.add("");
            }
        }

        /* renamed from: s */
        public C0368b m1570s() {
            int size = this.f1646f.size();
            for (int i = 0; i < size; i++) {
                this.f1646f.set(i, hk.m1523f(this.f1646f.get(i), "[]", true, false, true));
            }
            List<String> list = this.f1647g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f1647g.get(i2);
                    if (str != null) {
                        this.f1647g.set(i2, hk.m1523f(str, "\\^`{|}", true, true, true));
                    }
                }
            }
            String str2 = this.f1648h;
            if (str2 != null) {
                this.f1648h = hk.m1523f(str2, " \"#<>\\^`{|}", true, false, false);
            }
            return this;
        }

        /* renamed from: t */
        public final void m1571t(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char charAt = str.charAt(i);
            if (charAt == '/' || charAt == '\\') {
                this.f1646f.clear();
                this.f1646f.add("");
                i++;
            } else {
                List<String> list = this.f1646f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = hk.m1527j(str, i3, i2, "/\\");
                boolean z = i < i2;
                m1569r(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f1641a);
            sb.append("://");
            if (!this.f1642b.isEmpty() || !this.f1643c.isEmpty()) {
                sb.append(this.f1642b);
                if (!this.f1643c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f1643c);
                }
                sb.append('@');
            }
            if (this.f1644d.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f1644d);
                sb.append(']');
            } else {
                sb.append(this.f1644d);
            }
            int m1561g = m1561g();
            if (m1561g != hk.m1526i(this.f1641a)) {
                sb.append(':');
                sb.append(m1561g);
            }
            hk.m1530v(sb, this.f1646f);
            if (this.f1647g != null) {
                sb.append('?');
                hk.m1528s(sb, this.f1647g);
            }
            if (this.f1648h != null) {
                sb.append('#');
                sb.append(this.f1648h);
            }
            return sb.toString();
        }

        /* renamed from: u */
        public C0368b m1572u(String str) {
            if (str == null) {
                throw new IllegalArgumentException("scheme == null");
            }
            String str2 = "http";
            if (!str.equalsIgnoreCase("http")) {
                str2 = "https";
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f1641a = str2;
            return this;
        }

        /* renamed from: w */
        public final int m1573w(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i;
                }
                i++;
            }
            return i2;
        }

        /* renamed from: x */
        public final int m1574x(String str, int i, int i2) {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
            }
            return i;
        }
    }

    public hk(C0368b c0368b) {
        this.f1633a = c0368b.f1641a;
        this.f1634b = m1532x(c0368b.f1642b, false);
        this.f1635c = m1532x(c0368b.f1643c, false);
        this.f1636d = c0368b.f1644d;
        this.f1637e = c0368b.m1561g();
        m1549y(c0368b.f1646f, false);
        List<String> list = c0368b.f1647g;
        this.f1638f = list != null ? m1549y(list, true) : null;
        String str = c0368b.f1648h;
        this.f1639g = str != null ? m1532x(str, false) : null;
        this.f1640h = c0368b.toString();
    }

    /* renamed from: C */
    public static List<String> m1517C(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                str2 = null;
            } else {
                arrayList.add(str.substring(i, indexOf2));
                str2 = str.substring(indexOf2 + 1, indexOf);
            }
            arrayList.add(str2);
            i = indexOf + 1;
        }
        return arrayList;
    }

    /* renamed from: e */
    public static String m1522e(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z3) || str2.indexOf(codePointAt) != -1 || ((codePointAt == 37 && !z) || (codePointAt == 43 && z2)))) {
                um umVar = new um();
                umVar.l0(str, i, i3);
                m1524g(umVar, str, i3, i2, str2, z, z2, z3);
                return umVar.m3244V();
            }
            i3 += Character.charCount(codePointAt);
        }
        return str.substring(i, i2);
    }

    /* renamed from: f */
    public static String m1523f(String str, String str2, boolean z, boolean z2, boolean z3) {
        return m1522e(str, 0, str.length(), str2, z, z2, z3);
    }

    /* renamed from: g */
    public static void m1524g(um umVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3) {
        um umVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z2) {
                    umVar.k0(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z3) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && !z))) {
                    if (umVar2 == null) {
                        umVar2 = new um();
                    }
                    umVar2.m0(codePointAt);
                    while (!umVar2.mo1224B()) {
                        int readByte = umVar2.readByte() & 255;
                        umVar.f0(37);
                        umVar.f0(f1632i[(readByte >> 4) & 15]);
                        umVar.f0(f1632i[readByte & 15]);
                    }
                } else {
                    umVar.m0(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: h */
    public static int m1525h(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: i */
    public static int m1526i(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: j */
    public static int m1527j(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: s */
    public static void m1528s(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: u */
    public static hk m1529u(String str) {
        C0368b c0368b = new C0368b();
        if (c0368b.m1566m(null, str) == C0368b.a.SUCCESS) {
            return c0368b.m1560a();
        }
        return null;
    }

    /* renamed from: v */
    public static void m1530v(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    /* renamed from: w */
    public static String m1531w(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                um umVar = new um();
                umVar.l0(str, i, i3);
                m1533z(umVar, str, i3, i2, z);
                return umVar.m3244V();
            }
        }
        return str.substring(i, i2);
    }

    /* renamed from: x */
    public static String m1532x(String str, boolean z) {
        return m1531w(str, 0, str.length(), z);
    }

    /* renamed from: z */
    public static void m1533z(um umVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    umVar.f0(32);
                }
                umVar.m0(codePointAt);
            } else {
                int m1525h = m1525h(str.charAt(i + 1));
                int m1525h2 = m1525h(str.charAt(i3));
                if (m1525h != -1 && m1525h2 != -1) {
                    umVar.f0((m1525h << 4) + m1525h2);
                    i = i3;
                }
                umVar.m0(codePointAt);
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: A */
    public int m1534A() {
        return this.f1637e;
    }

    /* renamed from: B */
    public String m1535B() {
        if (this.f1638f == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m1528s(sb, this.f1638f);
        return sb.toString();
    }

    /* renamed from: D */
    public hk m1536D(String str) {
        C0368b c0368b = new C0368b();
        if (c0368b.m1566m(this, str) == C0368b.a.SUCCESS) {
            return c0368b.m1560a();
        }
        return null;
    }

    /* renamed from: E */
    public String m1537E() {
        return this.f1633a;
    }

    /* renamed from: F */
    public URI m1538F() {
        try {
            C0368b m1548t = m1548t();
            m1548t.m1570s();
            return new URI(m1548t.toString());
        } catch (URISyntaxException unused) {
            throw new IllegalStateException("not valid as a java.net.URI: " + this.f1640h);
        }
    }

    /* renamed from: G */
    public URL m1539G() {
        try {
            return new URL(this.f1640h);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof hk) && ((hk) obj).f1640h.equals(this.f1640h);
    }

    public int hashCode() {
        return this.f1640h.hashCode();
    }

    /* renamed from: k */
    public String m1540k() {
        if (this.f1639g == null) {
            return null;
        }
        return this.f1640h.substring(this.f1640h.indexOf(35) + 1);
    }

    /* renamed from: l */
    public String m1541l() {
        if (this.f1635c.isEmpty()) {
            return "";
        }
        return this.f1640h.substring(this.f1640h.indexOf(58, this.f1633a.length() + 3) + 1, this.f1640h.indexOf(64));
    }

    /* renamed from: m */
    public String m1542m() {
        int indexOf = this.f1640h.indexOf(47, this.f1633a.length() + 3);
        String str = this.f1640h;
        return this.f1640h.substring(indexOf, m1527j(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: n */
    public List<String> m1543n() {
        int indexOf = this.f1640h.indexOf(47, this.f1633a.length() + 3);
        String str = this.f1640h;
        int m1527j = m1527j(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < m1527j) {
            int i = indexOf + 1;
            int m1527j2 = m1527j(this.f1640h, i, m1527j, "/");
            arrayList.add(this.f1640h.substring(i, m1527j2));
            indexOf = m1527j2;
        }
        return arrayList;
    }

    /* renamed from: o */
    public String m1544o() {
        if (this.f1638f == null) {
            return null;
        }
        int indexOf = this.f1640h.indexOf(63) + 1;
        String str = this.f1640h;
        return this.f1640h.substring(indexOf, m1527j(str, indexOf + 1, str.length(), "#"));
    }

    /* renamed from: p */
    public String m1545p() {
        if (this.f1634b.isEmpty()) {
            return "";
        }
        int length = this.f1633a.length() + 3;
        String str = this.f1640h;
        return this.f1640h.substring(length, m1527j(str, length, str.length(), ":@"));
    }

    /* renamed from: q */
    public String m1546q() {
        return this.f1636d;
    }

    /* renamed from: r */
    public boolean m1547r() {
        return this.f1633a.equals("https");
    }

    /* renamed from: t */
    public C0368b m1548t() {
        C0368b c0368b = new C0368b();
        c0368b.f1641a = this.f1633a;
        c0368b.f1642b = m1545p();
        c0368b.f1643c = m1541l();
        c0368b.f1644d = this.f1636d;
        c0368b.f1645e = this.f1637e != m1526i(this.f1633a) ? this.f1637e : -1;
        c0368b.f1646f.clear();
        c0368b.f1646f.addAll(m1543n());
        c0368b.m1562h(m1544o());
        c0368b.f1648h = m1540k();
        return c0368b;
    }

    public String toString() {
        return this.f1640h;
    }

    /* renamed from: y */
    public final List<String> m1549y(List<String> list, boolean z) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(next != null ? m1532x(next, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }
}

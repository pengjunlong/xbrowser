package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public final class gk {

    /* renamed from: a */
    public final String[] f1540a;

    /* renamed from: gk$b */
    public static final class C0344b {

        /* renamed from: a */
        public final List<String> f1541a = new ArrayList(20);

        /* renamed from: b */
        public C0344b m1371b(String str, String str2) {
            m1375f(str, str2);
            m1373d(str, str2);
            return this;
        }

        /* renamed from: c */
        public C0344b m1372c(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                m1373d(str.substring(0, indexOf), str.substring(indexOf + 1));
                return this;
            }
            if (str.startsWith(":")) {
                m1373d("", str.substring(1));
                return this;
            }
            m1373d("", str);
            return this;
        }

        /* renamed from: d */
        public C0344b m1373d(String str, String str2) {
            this.f1541a.add(str);
            this.f1541a.add(str2.trim());
            return this;
        }

        /* renamed from: e */
        public gk m1374e() {
            return new gk(this);
        }

        /* renamed from: f */
        public final void m1375f(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
        }

        /* renamed from: g */
        public C0344b m1376g(String str) {
            int i = 0;
            while (i < this.f1541a.size()) {
                if (str.equalsIgnoreCase(this.f1541a.get(i))) {
                    this.f1541a.remove(i);
                    this.f1541a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: h */
        public C0344b m1377h(String str, String str2) {
            m1375f(str, str2);
            m1376g(str);
            m1373d(str, str2);
            return this;
        }
    }

    public gk(C0344b c0344b) {
        this.f1540a = (String[]) c0344b.f1541a.toArray(new String[c0344b.f1541a.size()]);
    }

    public gk(String[] strArr) {
        this.f1540a = strArr;
    }

    /* renamed from: b */
    public static String m1362b(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: f */
    public static gk m1363f(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            if (strArr2[i] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i] = strArr2[i].trim();
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str = strArr2[i2];
            String str2 = strArr2[i2 + 1];
            if (str.length() == 0 || str.indexOf(0) != -1 || str2.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str + ": " + str2);
            }
        }
        return new gk(strArr2);
    }

    /* renamed from: a */
    public String m1364a(String str) {
        return m1362b(this.f1540a, str);
    }

    /* renamed from: c */
    public Date m1365c(String str) {
        String m1364a = m1364a(str);
        if (m1364a != null) {
            return yl.m3628b(m1364a);
        }
        return null;
    }

    /* renamed from: d */
    public String m1366d(int i) {
        int i2 = i * 2;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.f1540a;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    /* renamed from: e */
    public C0344b m1367e() {
        C0344b c0344b = new C0344b();
        Collections.addAll(c0344b.f1541a, this.f1540a);
        return c0344b;
    }

    /* renamed from: g */
    public int m1368g() {
        return this.f1540a.length / 2;
    }

    /* renamed from: h */
    public String m1369h(int i) {
        int i2 = (i * 2) + 1;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.f1540a;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int m1368g = m1368g();
        for (int i = 0; i < m1368g; i++) {
            sb.append(m1366d(i));
            sb.append(": ");
            sb.append(m1369h(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}

package p000;

import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class jm {

    /* renamed from: a */
    public final mk f1928a;

    /* renamed from: b */
    public final int f1929b;

    /* renamed from: c */
    public final String f1930c;

    public jm(mk mkVar, int i, String str) {
        this.f1928a = mkVar;
        this.f1929b = i;
        this.f1930c = str;
    }

    /* renamed from: a */
    public static jm m1854a(String str) {
        mk mkVar;
        String str2;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                mkVar = mk.HTTP_1_0;
            } else {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                mkVar = mk.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            mkVar = mk.HTTP_1_0;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        try {
            int parseInt = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                str2 = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                str2 = str.substring(i + 4);
            }
            return new jm(mkVar, parseInt, str2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1928a == mk.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f1929b);
        if (this.f1930c != null) {
            sb.append(' ');
            sb.append(this.f1930c);
        }
        return sb.toString();
    }
}

package p000;

import javax.security.auth.x500.X500Principal;

/* loaded from: classes.dex */
public final class om {

    /* renamed from: a */
    public final String f2514a;

    /* renamed from: b */
    public final int f2515b;

    /* renamed from: c */
    public int f2516c;

    /* renamed from: d */
    public int f2517d;

    /* renamed from: e */
    public int f2518e;

    /* renamed from: f */
    public int f2519f;

    /* renamed from: g */
    public char[] f2520g;

    public om(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f2514a = name;
        this.f2515b = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        return new java.lang.String(r1, r2, r8.f2519f - r2);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m2588a() {
        int i = this.f2516c;
        this.f2517d = i;
        this.f2518e = i;
        while (true) {
            int i2 = this.f2516c;
            if (i2 < this.f2515b) {
                char[] cArr = this.f2520g;
                char c = cArr[i2];
                if (c == ' ') {
                    int i3 = this.f2518e;
                    this.f2519f = i3;
                    this.f2516c = i2 + 1;
                    this.f2518e = i3 + 1;
                    cArr[i3] = ' ';
                    while (true) {
                        int i4 = this.f2516c;
                        if (i4 >= this.f2515b) {
                            break;
                        }
                        char[] cArr2 = this.f2520g;
                        if (cArr2[i4] != ' ') {
                            break;
                        }
                        int i5 = this.f2518e;
                        this.f2518e = i5 + 1;
                        cArr2[i5] = ' ';
                        this.f2516c = i4 + 1;
                    }
                    int i6 = this.f2516c;
                    if (i6 == this.f2515b) {
                        break;
                    }
                    char[] cArr3 = this.f2520g;
                    if (cArr3[i6] == ',' || cArr3[i6] == '+' || cArr3[i6] == ';') {
                        break;
                    }
                } else {
                    if (c == ';') {
                        break;
                    }
                    if (c == '\\') {
                        int i7 = this.f2518e;
                        this.f2518e = i7 + 1;
                        cArr[i7] = m2591d();
                        i2 = this.f2516c;
                    } else {
                        if (c == '+' || c == ',') {
                            break;
                        }
                        int i8 = this.f2518e;
                        this.f2518e = i8 + 1;
                        cArr[i8] = cArr[i2];
                    }
                    this.f2516c = i2 + 1;
                }
            } else {
                char[] cArr4 = this.f2520g;
                int i9 = this.f2517d;
                return new String(cArr4, i9, this.f2518e - i9);
            }
        }
        char[] cArr5 = this.f2520g;
        int i10 = this.f2517d;
        return new String(cArr5, i10, this.f2518e - i10);
    }

    /* renamed from: b */
    public String m2589b(String str) {
        this.f2516c = 0;
        this.f2517d = 0;
        this.f2518e = 0;
        this.f2519f = 0;
        this.f2520g = this.f2514a.toCharArray();
        String m2594g = m2594g();
        if (m2594g == null) {
            return null;
        }
        do {
            int i = this.f2516c;
            if (i == this.f2515b) {
                return null;
            }
            char c = this.f2520g[i];
            String m2588a = c != '\"' ? c != '#' ? (c == '+' || c == ',' || c == ';') ? "" : m2588a() : m2593f() : m2595h();
            if (str.equalsIgnoreCase(m2594g)) {
                return m2588a;
            }
            int i2 = this.f2516c;
            if (i2 >= this.f2515b) {
                return null;
            }
            char[] cArr = this.f2520g;
            if (cArr[i2] != ',' && cArr[i2] != ';' && cArr[i2] != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f2514a);
            }
            this.f2516c++;
            m2594g = m2594g();
        } while (m2594g != null);
        throw new IllegalStateException("Malformed DN: " + this.f2514a);
    }

    /* renamed from: c */
    public final int m2590c(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f2515b) {
            throw new IllegalStateException("Malformed DN: " + this.f2514a);
        }
        char c = this.f2520g[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f2514a);
            }
            i2 = c - '7';
        }
        char c2 = this.f2520g[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f2514a);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* renamed from: d */
    public final char m2591d() {
        int i = this.f2516c + 1;
        this.f2516c = i;
        if (i == this.f2515b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
        }
        char c = this.f2520g[i];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
            switch (c) {
                case '*':
                case '+':
                case ',':
                    break;
                default:
                    switch (c) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            return m2592e();
                    }
            }
        }
        return this.f2520g[this.f2516c];
    }

    /* renamed from: e */
    public final char m2592e() {
        int i;
        int i2;
        int m2590c = m2590c(this.f2516c);
        this.f2516c++;
        if (m2590c < 128) {
            return (char) m2590c;
        }
        if (m2590c < 192 || m2590c > 247) {
            return '?';
        }
        if (m2590c <= 223) {
            i2 = m2590c & 31;
            i = 1;
        } else if (m2590c <= 239) {
            i = 2;
            i2 = m2590c & 15;
        } else {
            i = 3;
            i2 = m2590c & 7;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = this.f2516c + 1;
            this.f2516c = i4;
            if (i4 == this.f2515b || this.f2520g[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.f2516c = i5;
            int m2590c2 = m2590c(i5);
            this.f2516c++;
            if ((m2590c2 & 192) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (m2590c2 & 63);
        }
        return (char) i2;
    }

    /* renamed from: f */
    public final String m2593f() {
        int i = this.f2516c;
        if (i + 4 >= this.f2515b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
        }
        this.f2517d = i;
        while (true) {
            this.f2516c = i + 1;
            int i2 = this.f2516c;
            if (i2 == this.f2515b) {
                break;
            }
            char[] cArr = this.f2520g;
            if (cArr[i2] == '+' || cArr[i2] == ',' || cArr[i2] == ';') {
                break;
            }
            if (cArr[i2] == ' ') {
                this.f2518e = i2;
                do {
                    this.f2516c = i2 + 1;
                    i2 = this.f2516c;
                    if (i2 >= this.f2515b) {
                        break;
                    }
                } while (this.f2520g[i2] == ' ');
            } else {
                if (cArr[i2] >= 'A' && cArr[i2] <= 'F') {
                    cArr[i2] = (char) (cArr[i2] + ' ');
                }
                i = this.f2516c;
            }
        }
        this.f2518e = this.f2516c;
        int i3 = this.f2518e;
        int i4 = this.f2517d;
        int i5 = i3 - i4;
        if (i5 < 5 || (i5 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
        }
        int i6 = i5 / 2;
        byte[] bArr = new byte[i6];
        int i7 = i4 + 1;
        for (int i8 = 0; i8 < i6; i8++) {
            bArr[i8] = (byte) m2590c(i7);
            i7 += 2;
        }
        return new String(this.f2520g, this.f2517d, i5);
    }

    /* renamed from: g */
    public final String m2594g() {
        char[] cArr;
        while (true) {
            int i = this.f2516c;
            if (i >= this.f2515b || this.f2520g[i] != ' ') {
                break;
            }
            this.f2516c = i + 1;
        }
        int i2 = this.f2516c;
        if (i2 == this.f2515b) {
            return null;
        }
        this.f2517d = i2;
        do {
            this.f2516c = i2 + 1;
            i2 = this.f2516c;
            if (i2 >= this.f2515b) {
                break;
            }
            cArr = this.f2520g;
            if (cArr[i2] == '=') {
                break;
            }
        } while (cArr[i2] != ' ');
        int i3 = this.f2516c;
        if (i3 >= this.f2515b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
        }
        this.f2518e = i3;
        if (this.f2520g[i3] == ' ') {
            while (true) {
                int i4 = this.f2516c;
                if (i4 >= this.f2515b) {
                    break;
                }
                char[] cArr2 = this.f2520g;
                if (cArr2[i4] == '=' || cArr2[i4] != ' ') {
                    break;
                }
                this.f2516c = i4 + 1;
            }
            char[] cArr3 = this.f2520g;
            int i5 = this.f2516c;
            if (cArr3[i5] != '=' || i5 == this.f2515b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
            }
        }
        int i6 = this.f2516c;
        do {
            this.f2516c = i6 + 1;
            i6 = this.f2516c;
            if (i6 >= this.f2515b) {
                break;
            }
        } while (this.f2520g[i6] == ' ');
        int i7 = this.f2518e;
        int i8 = this.f2517d;
        if (i7 - i8 > 4) {
            char[] cArr4 = this.f2520g;
            if (cArr4[i8 + 3] == '.' && (cArr4[i8] == 'O' || cArr4[i8] == 'o')) {
                char[] cArr5 = this.f2520g;
                int i9 = this.f2517d;
                if (cArr5[i9 + 1] == 'I' || cArr5[i9 + 1] == 'i') {
                    char[] cArr6 = this.f2520g;
                    int i10 = this.f2517d;
                    if (cArr6[i10 + 2] == 'D' || cArr6[i10 + 2] == 'd') {
                        this.f2517d += 4;
                    }
                }
            }
        }
        char[] cArr7 = this.f2520g;
        int i11 = this.f2517d;
        return new String(cArr7, i11, this.f2518e - i11);
    }

    /* renamed from: h */
    public final String m2595h() {
        int i = this.f2516c + 1;
        this.f2516c = i;
        this.f2517d = i;
        while (true) {
            this.f2518e = i;
            int i2 = this.f2516c;
            if (i2 == this.f2515b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f2514a);
            }
            char[] cArr = this.f2520g;
            if (cArr[i2] == '\"') {
                do {
                    this.f2516c = i2 + 1;
                    i2 = this.f2516c;
                    if (i2 >= this.f2515b) {
                        break;
                    }
                } while (this.f2520g[i2] == ' ');
                char[] cArr2 = this.f2520g;
                int i3 = this.f2517d;
                return new String(cArr2, i3, this.f2518e - i3);
            }
            if (cArr[i2] == '\\') {
                cArr[this.f2518e] = m2591d();
            } else {
                cArr[this.f2518e] = cArr[i2];
            }
            this.f2516c++;
            i = this.f2518e + 1;
        }
    }
}

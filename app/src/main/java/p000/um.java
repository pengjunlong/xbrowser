package p000;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final class um implements wm, vm, Cloneable {

    /* renamed from: c */
    public static final byte[] f3211c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: a */
    public gn f3212a;

    /* renamed from: b */
    public long f3213b;

    /* renamed from: um$a */
    public class C0642a extends InputStream {
        public C0642a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(um.this.f3213b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            um umVar = um.this;
            if (umVar.f3213b > 0) {
                return umVar.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return um.this.m3240R(bArr, i, i2);
        }

        public String toString() {
            return um.this + ".inputStream()";
        }
    }

    @Override // p000.wm
    /* renamed from: A */
    public void mo1223A(long j) {
        while (j > 0) {
            if (this.f3212a == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, r0.f1568c - r0.f1567b);
            long j2 = min;
            this.f3213b -= j2;
            j -= j2;
            gn gnVar = this.f3212a;
            int i = gnVar.f1567b + min;
            gnVar.f1567b = i;
            if (i == gnVar.f1568c) {
                this.f3212a = gnVar.m1419b();
                hn.m1578a(gnVar);
            }
        }
    }

    @Override // p000.wm
    /* renamed from: B */
    public boolean mo1224B() {
        return this.f3213b == 0;
    }

    @Override // p000.vm
    /* renamed from: E */
    public vm mo1102E() {
        return this;
    }

    @Override // p000.wm
    /* renamed from: F */
    public long mo1225F(byte b) {
        return m3239Q(b, 0L);
    }

    @Override // p000.wm
    /* renamed from: G */
    public byte[] mo1226G(long j) {
        mn.m2270b(this.f3213b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            m3242T(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[EDGE_INSN: B:41:0x00a3->B:38:0x00a3 BREAK  A[LOOP:0: B:4:0x000b->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    @Override // p000.wm
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo1227H() {
        int i;
        int i2;
        if (this.f3213b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j = 0;
        boolean z = false;
        do {
            gn gnVar = this.f3212a;
            byte[] bArr = gnVar.f1566a;
            int i4 = gnVar.f1567b;
            int i5 = gnVar.f1568c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b < 48 || b > 57) {
                    if (b >= 97 && b <= 102) {
                        i = b - 97;
                    } else if (b >= 65 && b <= 70) {
                        i = b - 65;
                    } else {
                        if (i3 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                        }
                        z = true;
                        if (i4 != i5) {
                            this.f3212a = gnVar.m1419b();
                            hn.m1578a(gnVar);
                        } else {
                            gnVar.f1567b = i4;
                        }
                        if (!z) {
                            break;
                        }
                    }
                    i2 = i + 10;
                } else {
                    i2 = b - 48;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    um umVar = new um();
                    umVar.h0(j);
                    umVar.f0(b);
                    throw new NumberFormatException("Number too large: " + umVar.m3244V());
                }
                j = (j << 4) | i2;
                i4++;
                i3++;
            }
            if (i4 != i5) {
            }
            if (!z) {
            }
        } while (this.f3212a != null);
        this.f3213b -= i3;
        return j;
    }

    @Override // p000.wm
    /* renamed from: I */
    public InputStream mo1228I() {
        return new C0642a();
    }

    /* renamed from: K */
    public void m3233K() {
        try {
            mo1223A(this.f3213b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public um clone() {
        um umVar = new um();
        if (this.f3213b == 0) {
            return umVar;
        }
        gn gnVar = new gn(this.f3212a);
        umVar.f3212a = gnVar;
        gnVar.f1572g = gnVar;
        gnVar.f1571f = gnVar;
        gn gnVar2 = this.f3212a;
        while (true) {
            gnVar2 = gnVar2.f1571f;
            if (gnVar2 == this.f3212a) {
                umVar.f3213b = this.f3213b;
                return umVar;
            }
            umVar.f3212a.f1572g.m1420c(new gn(gnVar2));
        }
    }

    /* renamed from: M */
    public long m3235M() {
        long j = this.f3213b;
        if (j == 0) {
            return 0L;
        }
        gn gnVar = this.f3212a.f1572g;
        return (gnVar.f1568c >= 2048 || !gnVar.f1570e) ? j : j - (r3 - gnVar.f1567b);
    }

    /* renamed from: N */
    public um m3236N(um umVar, long j, long j2) {
        if (umVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        mn.m2270b(this.f3213b, j, j2);
        if (j2 == 0) {
            return this;
        }
        umVar.f3213b += j2;
        gn gnVar = this.f3212a;
        while (true) {
            int i = gnVar.f1568c;
            int i2 = gnVar.f1567b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            gnVar = gnVar.f1571f;
        }
        while (j2 > 0) {
            gn gnVar2 = new gn(gnVar);
            int i3 = (int) (gnVar2.f1567b + j);
            gnVar2.f1567b = i3;
            gnVar2.f1568c = Math.min(i3 + ((int) j2), gnVar2.f1568c);
            gn gnVar3 = umVar.f3212a;
            if (gnVar3 == null) {
                gnVar2.f1572g = gnVar2;
                gnVar2.f1571f = gnVar2;
                umVar.f3212a = gnVar2;
            } else {
                gnVar3.f1572g.m1420c(gnVar2);
            }
            j2 -= gnVar2.f1568c - gnVar2.f1567b;
            gnVar = gnVar.f1571f;
            j = 0;
        }
        return this;
    }

    /* renamed from: O */
    public um m3237O() {
        return this;
    }

    /* renamed from: P */
    public byte m3238P(long j) {
        mn.m2270b(this.f3213b, j, 1L);
        gn gnVar = this.f3212a;
        while (true) {
            int i = gnVar.f1568c;
            int i2 = gnVar.f1567b;
            long j2 = i - i2;
            if (j < j2) {
                return gnVar.f1566a[i2 + ((int) j)];
            }
            j -= j2;
            gnVar = gnVar.f1571f;
        }
    }

    /* renamed from: Q */
    public long m3239Q(byte b, long j) {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        gn gnVar = this.f3212a;
        if (gnVar == null) {
            return -1L;
        }
        long j3 = j;
        long j4 = 0;
        while (true) {
            int i = gnVar.f1568c;
            int i2 = gnVar.f1567b;
            long j5 = i - i2;
            if (j3 >= j5) {
                j2 = j3 - j5;
            } else {
                byte[] bArr = gnVar.f1566a;
                for (int i3 = (int) (i2 + j3); i3 < i; i3++) {
                    if (bArr[i3] == b) {
                        return (j4 + i3) - gnVar.f1567b;
                    }
                }
                j2 = 0;
            }
            j4 += j5;
            gnVar = gnVar.f1571f;
            if (gnVar == this.f3212a) {
                return -1L;
            }
            j3 = j2;
        }
    }

    /* renamed from: R */
    public int m3240R(byte[] bArr, int i, int i2) {
        mn.m2270b(bArr.length, i, i2);
        gn gnVar = this.f3212a;
        if (gnVar == null) {
            return -1;
        }
        int min = Math.min(i2, gnVar.f1568c - gnVar.f1567b);
        System.arraycopy(gnVar.f1566a, gnVar.f1567b, bArr, i, min);
        int i3 = gnVar.f1567b + min;
        gnVar.f1567b = i3;
        this.f3213b -= min;
        if (i3 == gnVar.f1568c) {
            this.f3212a = gnVar.m1419b();
            hn.m1578a(gnVar);
        }
        return min;
    }

    /* renamed from: S */
    public xm m3241S() {
        return new xm(mo1234t());
    }

    /* renamed from: T */
    public void m3242T(byte[] bArr) {
        int i = 0;
        while (i < bArr.length) {
            int m3240R = m3240R(bArr, i, bArr.length - i);
            if (m3240R == -1) {
                throw new EOFException();
            }
            i += m3240R;
        }
    }

    /* renamed from: U */
    public String m3243U(long j, Charset charset) {
        mn.m2270b(this.f3213b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        gn gnVar = this.f3212a;
        if (gnVar.f1567b + j > gnVar.f1568c) {
            return new String(mo1226G(j), charset);
        }
        String str = new String(gnVar.f1566a, gnVar.f1567b, (int) j, charset);
        int i = (int) (gnVar.f1567b + j);
        gnVar.f1567b = i;
        this.f3213b -= j;
        if (i == gnVar.f1568c) {
            this.f3212a = gnVar.m1419b();
            hn.m1578a(gnVar);
        }
        return str;
    }

    /* renamed from: V */
    public String m3244V() {
        try {
            return m3243U(this.f3213b, mn.f2294a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: W */
    public String m3245W(long j) {
        return m3243U(j, mn.f2294a);
    }

    /* renamed from: X */
    public String m3246X(long j) {
        String m3245W;
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (m3238P(j3) == 13) {
                m3245W = m3245W(j3);
                j2 = 2;
                mo1223A(j2);
                return m3245W;
            }
        }
        m3245W = m3245W(j);
        mo1223A(j2);
        return m3245W;
    }

    /* renamed from: Y */
    public long m3247Y() {
        return this.f3213b;
    }

    /* renamed from: Z */
    public xm m3248Z() {
        long j = this.f3213b;
        if (j <= 2147483647L) {
            return a0((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f3213b);
    }

    public xm a0(int i) {
        return i == 0 ? xm.f3619e : new in(this, i);
    }

    public gn b0(int i) {
        if (i < 1 || i > 2048) {
            throw new IllegalArgumentException();
        }
        gn gnVar = this.f3212a;
        if (gnVar == null) {
            gn m1579b = hn.m1579b();
            this.f3212a = m1579b;
            m1579b.f1572g = m1579b;
            m1579b.f1571f = m1579b;
            return m1579b;
        }
        gn gnVar2 = gnVar.f1572g;
        if (gnVar2.f1568c + i <= 2048 && gnVar2.f1570e) {
            return gnVar2;
        }
        gn m1579b2 = hn.m1579b();
        gnVar2.m1420c(m1579b2);
        return m1579b2;
    }

    @Override // p000.wm
    /* renamed from: c */
    public um mo1231c() {
        return this;
    }

    public um c0(xm xmVar) {
        if (xmVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        xmVar.mo1727n(this);
        return this;
    }

    @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public um d0(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        e0(bArr, 0, bArr.length);
        return this;
    }

    @Override // p000.kn
    /* renamed from: e */
    public ln mo370e() {
        return ln.f2188d;
    }

    public um e0(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        mn.m2270b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            gn b0 = b0(1);
            int min = Math.min(i3 - i, 2048 - b0.f1568c);
            System.arraycopy(bArr, i, b0.f1566a, b0.f1568c, min);
            i += min;
            b0.f1568c += min;
        }
        this.f3213b += j;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um)) {
            return false;
        }
        um umVar = (um) obj;
        long j = this.f3213b;
        if (j != umVar.f3213b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        gn gnVar = this.f3212a;
        gn gnVar2 = umVar.f3212a;
        int i = gnVar.f1567b;
        int i2 = gnVar2.f1567b;
        while (j2 < this.f3213b) {
            long min = Math.min(gnVar.f1568c - i, gnVar2.f1568c - i2);
            int i3 = 0;
            while (i3 < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (gnVar.f1566a[i] != gnVar2.f1566a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == gnVar.f1568c) {
                gnVar = gnVar.f1571f;
                i = gnVar.f1567b;
            }
            if (i2 == gnVar2.f1568c) {
                gnVar2 = gnVar2.f1571f;
                i2 = gnVar2.f1567b;
            }
            j2 += min;
        }
        return true;
    }

    public um f0(int i) {
        gn b0 = b0(1);
        byte[] bArr = b0.f1566a;
        int i2 = b0.f1568c;
        b0.f1568c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f3213b++;
        return this;
    }

    @Override // p000.jn, java.io.Flushable
    public void flush() {
    }

    public um g0(long j) {
        if (j == 0) {
            f0(48);
            return this;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                k0("-9223372036854775808");
                return this;
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        gn b0 = b0(i);
        byte[] bArr = b0.f1566a;
        int i2 = b0.f1568c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f3211c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        b0.f1568c += i;
        this.f3213b += i;
        return this;
    }

    @Override // p000.jn
    /* renamed from: h */
    public void mo1014h(um umVar, long j) {
        if (umVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (umVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        mn.m2270b(umVar.f3213b, 0L, j);
        while (j > 0) {
            gn gnVar = umVar.f3212a;
            if (j < gnVar.f1568c - gnVar.f1567b) {
                gn gnVar2 = this.f3212a;
                gn gnVar3 = gnVar2 != null ? gnVar2.f1572g : null;
                if (gnVar3 != null && gnVar3.f1570e) {
                    if ((gnVar3.f1568c + j) - (gnVar3.f1569d ? 0 : gnVar3.f1567b) <= 2048) {
                        umVar.f3212a.m1422e(gnVar3, (int) j);
                        umVar.f3213b -= j;
                        this.f3213b += j;
                        return;
                    }
                }
                umVar.f3212a = umVar.f3212a.m1421d((int) j);
            }
            gn gnVar4 = umVar.f3212a;
            long j2 = gnVar4.f1568c - gnVar4.f1567b;
            umVar.f3212a = gnVar4.m1419b();
            gn gnVar5 = this.f3212a;
            if (gnVar5 == null) {
                this.f3212a = gnVar4;
                gnVar4.f1572g = gnVar4;
                gnVar4.f1571f = gnVar4;
            } else {
                gnVar5.f1572g.m1420c(gnVar4);
                gnVar4.m1418a();
            }
            umVar.f3213b -= j2;
            this.f3213b += j2;
            j -= j2;
        }
    }

    public um h0(long j) {
        if (j == 0) {
            f0(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        gn b0 = b0(numberOfTrailingZeros);
        byte[] bArr = b0.f1566a;
        int i = b0.f1568c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f3211c[(int) (15 & j)];
            j >>>= 4;
        }
        b0.f1568c += numberOfTrailingZeros;
        this.f3213b += numberOfTrailingZeros;
        return this;
    }

    public int hashCode() {
        gn gnVar = this.f3212a;
        if (gnVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = gnVar.f1568c;
            for (int i3 = gnVar.f1567b; i3 < i2; i3++) {
                i = (i * 31) + gnVar.f1566a[i3];
            }
            gnVar = gnVar.f1571f;
        } while (gnVar != this.f3212a);
        return i;
    }

    public um i0(int i) {
        gn b0 = b0(4);
        byte[] bArr = b0.f1566a;
        int i2 = b0.f1568c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        b0.f1568c = i5 + 1;
        this.f3213b += 4;
        return this;
    }

    public um j0(int i) {
        gn b0 = b0(2);
        byte[] bArr = b0.f1566a;
        int i2 = b0.f1568c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        b0.f1568c = i3 + 1;
        this.f3213b += 2;
        return this;
    }

    @Override // p000.vm
    /* renamed from: k */
    public /* bridge */ /* synthetic */ vm mo1104k(xm xmVar) {
        c0(xmVar);
        return this;
    }

    public um k0(String str) {
        l0(str, 0, str.length());
        return this;
    }

    @Override // p000.wm
    /* renamed from: l */
    public short mo1232l() {
        return mn.m2272d(readShort());
    }

    public um l0(String str, int i, int i2) {
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                gn b0 = b0(1);
                byte[] bArr = b0.f1566a;
                int i4 = b0.f1568c - i;
                int min = Math.min(i2, 2048 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) charAt;
                while (i5 < min) {
                    char charAt2 = str.charAt(i5);
                    if (charAt2 >= 128) {
                        break;
                    }
                    bArr[i5 + i4] = (byte) charAt2;
                    i5++;
                }
                int i6 = b0.f1568c;
                int i7 = (i4 + i5) - i6;
                b0.f1568c = i6 + i7;
                this.f3213b += i7;
                i = i5;
            } else {
                if (charAt < 2048) {
                    i3 = (charAt >> 6) | 192;
                } else if (charAt < 55296 || charAt > 57343) {
                    f0((charAt >> '\f') | 224);
                    i3 = ((charAt >> 6) & 63) | 128;
                } else {
                    int i8 = i + 1;
                    char charAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        f0(63);
                        i = i8;
                    } else {
                        int i9 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        f0((i9 >> 18) | 240);
                        f0(((i9 >> 12) & 63) | 128);
                        f0(((i9 >> 6) & 63) | 128);
                        f0((i9 & 63) | 128);
                        i += 2;
                    }
                }
                f0(i3);
                f0((charAt & '?') | 128);
                i++;
            }
        }
        return this;
    }

    public um m0(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i >= 55296 && i <= 57343) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    i2 = (i >> 12) | 224;
                } else {
                    if (i > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    f0((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                f0(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            f0(i3);
            i = (i & 63) | 128;
        }
        f0(i);
        return this;
    }

    @Override // p000.wm
    /* renamed from: o */
    public String mo1233o() {
        long mo1225F = mo1225F((byte) 10);
        if (mo1225F != -1) {
            return m3246X(mo1225F);
        }
        um umVar = new um();
        m3236N(umVar, 0L, Math.min(32L, this.f3213b));
        throw new EOFException("\\n not found: size=" + m3247Y() + " content=" + umVar.m3241S().mo1720f() + "...");
    }

    @Override // p000.vm
    /* renamed from: p */
    public long mo1105p(kn knVar) {
        if (knVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long mo371v = knVar.mo371v(this, 2048L);
            if (mo371v == -1) {
                return j;
            }
            j += mo371v;
        }
    }

    @Override // p000.vm
    /* renamed from: q */
    public /* bridge */ /* synthetic */ vm mo1106q() {
        m3237O();
        return this;
    }

    @Override // p000.vm
    /* renamed from: r */
    public /* bridge */ /* synthetic */ vm mo1107r(long j) {
        h0(j);
        return this;
    }

    @Override // p000.wm
    public byte readByte() {
        long j = this.f3213b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        gn gnVar = this.f3212a;
        int i = gnVar.f1567b;
        int i2 = gnVar.f1568c;
        int i3 = i + 1;
        byte b = gnVar.f1566a[i];
        this.f3213b = j - 1;
        if (i3 == i2) {
            this.f3212a = gnVar.m1419b();
            hn.m1578a(gnVar);
        } else {
            gnVar.f1567b = i3;
        }
        return b;
    }

    @Override // p000.wm
    public int readInt() {
        long j = this.f3213b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f3213b);
        }
        gn gnVar = this.f3212a;
        int i = gnVar.f1567b;
        int i2 = gnVar.f1568c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = gnVar.f1566a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.f3213b = j - 4;
        if (i8 == i2) {
            this.f3212a = gnVar.m1419b();
            hn.m1578a(gnVar);
        } else {
            gnVar.f1567b = i8;
        }
        return i9;
    }

    @Override // p000.wm
    public short readShort() {
        long j = this.f3213b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f3213b);
        }
        gn gnVar = this.f3212a;
        int i = gnVar.f1567b;
        int i2 = gnVar.f1568c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = gnVar.f1566a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.f3213b = j - 2;
        if (i4 == i2) {
            this.f3212a = gnVar.m1419b();
            hn.m1578a(gnVar);
        } else {
            gnVar.f1567b = i4;
        }
        return (short) i5;
    }

    @Override // p000.wm
    /* renamed from: t */
    public byte[] mo1234t() {
        try {
            return mo1226G(this.f3213b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String toString() {
        long j = this.f3213b;
        if (j == 0) {
            return "Buffer[size=0]";
        }
        if (j <= 16) {
            return String.format("Buffer[size=%s data=%s]", Long.valueOf(this.f3213b), clone().m3241S().mo1720f());
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(this.f3212a.f1566a, this.f3212a.f1567b, this.f3212a.f1568c - this.f3212a.f1567b);
            gn gnVar = this.f3212a;
            while (true) {
                gnVar = gnVar.f1571f;
                if (gnVar == this.f3212a) {
                    return String.format("Buffer[size=%s md5=%s]", Long.valueOf(this.f3213b), xm.m3567h(messageDigest.digest()).mo1720f());
                }
                messageDigest.update(gnVar.f1566a, gnVar.f1567b, gnVar.f1568c - gnVar.f1567b);
            }
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // p000.wm
    /* renamed from: u */
    public void mo1235u(long j) {
        if (this.f3213b < j) {
            throw new EOFException();
        }
    }

    @Override // p000.kn
    /* renamed from: v */
    public long mo371v(um umVar, long j) {
        if (umVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.f3213b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        umVar.mo1014h(this, j);
        return j;
    }

    @Override // p000.wm
    /* renamed from: w */
    public xm mo1236w(long j) {
        return new xm(mo1226G(j));
    }

    @Override // p000.vm
    public /* bridge */ /* synthetic */ vm write(byte[] bArr) {
        d0(bArr);
        return this;
    }

    @Override // p000.vm
    public /* bridge */ /* synthetic */ vm write(byte[] bArr, int i, int i2) {
        e0(bArr, i, i2);
        return this;
    }

    @Override // p000.vm
    public /* bridge */ /* synthetic */ vm writeByte(int i) {
        f0(i);
        return this;
    }

    @Override // p000.vm
    public /* bridge */ /* synthetic */ vm writeInt(int i) {
        i0(i);
        return this;
    }

    @Override // p000.vm
    public /* bridge */ /* synthetic */ vm writeShort(int i) {
        j0(i);
        return this;
    }

    @Override // p000.vm
    /* renamed from: x */
    public /* bridge */ /* synthetic */ vm mo1108x(String str) {
        k0(str);
        return this;
    }

    @Override // p000.wm
    /* renamed from: y */
    public int mo1237y() {
        return mn.m2271c(readInt());
    }

    @Override // p000.vm
    /* renamed from: z */
    public /* bridge */ /* synthetic */ vm mo1109z(long j) {
        g0(j);
        return this;
    }
}

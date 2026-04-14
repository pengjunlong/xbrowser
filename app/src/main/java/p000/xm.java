package p000;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes.dex */
public class xm implements Serializable, Comparable<xm> {

    /* renamed from: d */
    public static final char[] f3618d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e */
    public static final xm f3619e = m3567h(new byte[0]);

    /* renamed from: a */
    public final byte[] f3620a;

    /* renamed from: b */
    public transient int f3621b;

    /* renamed from: c */
    public transient String f3622c;

    public xm(byte[] bArr) {
        this.f3620a = bArr;
    }

    /* renamed from: d */
    public static xm m3566d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        xm xmVar = new xm(str.getBytes(mn.f2294a));
        xmVar.f3622c = str;
        return xmVar;
    }

    /* renamed from: h */
    public static xm m3567h(byte... bArr) {
        if (bArr != null) {
            return new xm((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: a */
    public String mo1718a() {
        return tm.m3148a(this.f3620a);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(xm xmVar) {
        int mo1723j = mo1723j();
        int mo1723j2 = xmVar.mo1723j();
        int min = Math.min(mo1723j, mo1723j2);
        for (int i = 0; i < min; i++) {
            int mo1719e = mo1719e(i) & 255;
            int mo1719e2 = xmVar.mo1719e(i) & 255;
            if (mo1719e != mo1719e2) {
                return mo1719e < mo1719e2 ? -1 : 1;
            }
        }
        if (mo1723j == mo1723j2) {
            return 0;
        }
        return mo1723j < mo1723j2 ? -1 : 1;
    }

    /* renamed from: c */
    public final xm m3569c(String str) {
        try {
            return m3567h(MessageDigest.getInstance(str).digest(this.f3620a));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public byte mo1719e(int i) {
        return this.f3620a[i];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xm) {
            xm xmVar = (xm) obj;
            int mo1723j = xmVar.mo1723j();
            byte[] bArr = this.f3620a;
            if (mo1723j == bArr.length && xmVar.mo1722i(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public String mo1720f() {
        byte[] bArr = this.f3620a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f3618d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: g */
    public xm mo1721g() {
        return m3569c("MD5");
    }

    public int hashCode() {
        int i = this.f3621b;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.f3620a);
        this.f3621b = hashCode;
        return hashCode;
    }

    /* renamed from: i */
    public boolean mo1722i(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.f3620a;
        return i <= bArr2.length - i3 && i2 <= bArr.length - i3 && mn.m2269a(bArr2, i, bArr, i2, i3);
    }

    /* renamed from: j */
    public int mo1723j() {
        return this.f3620a.length;
    }

    /* renamed from: k */
    public xm mo1724k() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f3620a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new xm(bArr2);
            }
            i++;
        }
    }

    /* renamed from: l */
    public byte[] mo1725l() {
        return (byte[]) this.f3620a.clone();
    }

    /* renamed from: m */
    public String mo1726m() {
        String str = this.f3622c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f3620a, mn.f2294a);
        this.f3622c = str2;
        return str2;
    }

    /* renamed from: n */
    public void mo1727n(um umVar) {
        byte[] bArr = this.f3620a;
        umVar.e0(bArr, 0, bArr.length);
    }

    public String toString() {
        byte[] bArr = this.f3620a;
        return bArr.length == 0 ? "ByteString[size=0]" : bArr.length <= 16 ? String.format("ByteString[size=%s data=%s]", Integer.valueOf(bArr.length), mo1720f()) : String.format("ByteString[size=%s md5=%s]", Integer.valueOf(bArr.length), mo1721g().mo1720f());
    }
}

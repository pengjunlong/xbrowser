package p000;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class in extends xm {

    /* renamed from: f */
    public final transient byte[][] f1817f;

    /* renamed from: g */
    public final transient int[] f1818g;

    public in(um umVar, int i) {
        super(null);
        mn.m2270b(umVar.f3213b, 0L, i);
        gn gnVar = umVar.f3212a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = gnVar.f1568c;
            int i6 = gnVar.f1567b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            gnVar = gnVar.f1571f;
        }
        this.f1817f = new byte[i4][];
        this.f1818g = new int[i4 * 2];
        gn gnVar2 = umVar.f3212a;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f1817f;
            bArr[i7] = gnVar2.f1566a;
            int i8 = gnVar2.f1568c;
            int i9 = gnVar2.f1567b;
            i2 += i8 - i9;
            int[] iArr = this.f1818g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            gnVar2.f1569d = true;
            i7++;
            gnVar2 = gnVar2.f1571f;
        }
    }

    @Override // p000.xm
    /* renamed from: a */
    public String mo1718a() {
        return m1730q().mo1718a();
    }

    @Override // p000.xm
    /* renamed from: e */
    public byte mo1719e(int i) {
        mn.m2270b(this.f1818g[this.f1817f.length - 1], i, 1L);
        int m1729p = m1729p(i);
        int i2 = m1729p == 0 ? 0 : this.f1818g[m1729p - 1];
        int[] iArr = this.f1818g;
        byte[][] bArr = this.f1817f;
        return bArr[m1729p][(i - i2) + iArr[bArr.length + m1729p]];
    }

    @Override // p000.xm
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xm) {
            xm xmVar = (xm) obj;
            if (xmVar.mo1723j() == mo1723j() && m1728o(0, xmVar, 0, mo1723j())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.xm
    /* renamed from: f */
    public String mo1720f() {
        return m1730q().mo1720f();
    }

    @Override // p000.xm
    /* renamed from: g */
    public xm mo1721g() {
        return m1730q().mo1721g();
    }

    @Override // p000.xm
    public int hashCode() {
        int i = this.f3621b;
        if (i != 0) {
            return i;
        }
        int length = this.f1817f.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.f1817f[i2];
            int[] iArr = this.f1818g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.f3621b = i4;
        return i4;
    }

    @Override // p000.xm
    /* renamed from: i */
    public boolean mo1722i(int i, byte[] bArr, int i2, int i3) {
        if (i > mo1723j() - i3 || i2 > bArr.length - i3) {
            return false;
        }
        int m1729p = m1729p(i);
        while (i3 > 0) {
            int i4 = m1729p == 0 ? 0 : this.f1818g[m1729p - 1];
            int min = Math.min(i3, ((this.f1818g[m1729p] - i4) + i4) - i);
            int[] iArr = this.f1818g;
            byte[][] bArr2 = this.f1817f;
            if (!mn.m2269a(bArr2[m1729p], (i - i4) + iArr[bArr2.length + m1729p], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            m1729p++;
        }
        return true;
    }

    @Override // p000.xm
    /* renamed from: j */
    public int mo1723j() {
        return this.f1818g[this.f1817f.length - 1];
    }

    @Override // p000.xm
    /* renamed from: k */
    public xm mo1724k() {
        return m1730q().mo1724k();
    }

    @Override // p000.xm
    /* renamed from: l */
    public byte[] mo1725l() {
        int[] iArr = this.f1818g;
        byte[][] bArr = this.f1817f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f1818g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f1817f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // p000.xm
    /* renamed from: m */
    public String mo1726m() {
        return m1730q().mo1726m();
    }

    @Override // p000.xm
    /* renamed from: n */
    public void mo1727n(um umVar) {
        int length = this.f1817f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f1818g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            gn gnVar = new gn(this.f1817f[i], i3, (i3 + i4) - i2);
            gn gnVar2 = umVar.f3212a;
            if (gnVar2 == null) {
                gnVar.f1572g = gnVar;
                gnVar.f1571f = gnVar;
                umVar.f3212a = gnVar;
            } else {
                gnVar2.f1572g.m1420c(gnVar);
            }
            i++;
            i2 = i4;
        }
        umVar.f3213b += i2;
    }

    /* renamed from: o */
    public boolean m1728o(int i, xm xmVar, int i2, int i3) {
        if (i > mo1723j() - i3) {
            return false;
        }
        int m1729p = m1729p(i);
        while (i3 > 0) {
            int i4 = m1729p == 0 ? 0 : this.f1818g[m1729p - 1];
            int min = Math.min(i3, ((this.f1818g[m1729p] - i4) + i4) - i);
            int[] iArr = this.f1818g;
            byte[][] bArr = this.f1817f;
            if (!xmVar.mo1722i(i2, bArr[m1729p], (i - i4) + iArr[bArr.length + m1729p], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            m1729p++;
        }
        return true;
    }

    /* renamed from: p */
    public final int m1729p(int i) {
        int binarySearch = Arrays.binarySearch(this.f1818g, 0, this.f1817f.length, i + 1);
        return binarySearch >= 0 ? binarySearch : binarySearch ^ (-1);
    }

    /* renamed from: q */
    public final xm m1730q() {
        return new xm(mo1725l());
    }

    @Override // p000.xm
    public String toString() {
        return m1730q().toString();
    }
}

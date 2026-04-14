package p000;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class pl {

    /* renamed from: a */
    public int f2674a;

    /* renamed from: b */
    public int f2675b;

    /* renamed from: c */
    public int f2676c;

    /* renamed from: d */
    public final int[] f2677d = new int[10];

    /* renamed from: a */
    public void m2738a() {
        this.f2676c = 0;
        this.f2675b = 0;
        this.f2674a = 0;
        Arrays.fill(this.f2677d, 0);
    }

    /* renamed from: b */
    public int m2739b(int i) {
        int i2 = m2745h(i) ? 2 : 0;
        return m2748k(i) ? i2 | 1 : i2;
    }

    /* renamed from: c */
    public int m2740c(int i) {
        return this.f2677d[i];
    }

    /* renamed from: d */
    public int m2741d() {
        if ((this.f2674a & 2) != 0) {
            return this.f2677d[1];
        }
        return -1;
    }

    /* renamed from: e */
    public int m2742e(int i) {
        return (this.f2674a & 128) != 0 ? this.f2677d[7] : i;
    }

    /* renamed from: f */
    public int m2743f(int i) {
        return (this.f2674a & 16) != 0 ? this.f2677d[4] : i;
    }

    /* renamed from: g */
    public int m2744g(int i) {
        return (this.f2674a & 32) != 0 ? this.f2677d[5] : i;
    }

    /* renamed from: h */
    public boolean m2745h(int i) {
        return ((1 << i) & this.f2676c) != 0;
    }

    /* renamed from: i */
    public boolean m2746i(int i) {
        return ((1 << i) & this.f2674a) != 0;
    }

    /* renamed from: j */
    public void m2747j(pl plVar) {
        for (int i = 0; i < 10; i++) {
            if (plVar.m2746i(i)) {
                m2749l(i, plVar.m2739b(i), plVar.m2740c(i));
            }
        }
    }

    /* renamed from: k */
    public boolean m2748k(int i) {
        return ((1 << i) & this.f2675b) != 0;
    }

    /* renamed from: l */
    public pl m2749l(int i, int i2, int i3) {
        if (i >= this.f2677d.length) {
            return this;
        }
        int i4 = 1 << i;
        this.f2674a |= i4;
        this.f2675b = (i2 & 1) != 0 ? this.f2675b | i4 : this.f2675b & (i4 ^ (-1));
        this.f2676c = (i2 & 2) != 0 ? this.f2676c | i4 : this.f2676c & (i4 ^ (-1));
        this.f2677d[i] = i3;
        return this;
    }

    /* renamed from: m */
    public int m2750m() {
        return Integer.bitCount(this.f2674a);
    }
}

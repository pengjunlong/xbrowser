package p000;

/* loaded from: classes.dex */
public final class gn {

    /* renamed from: a */
    public final byte[] f1566a;

    /* renamed from: b */
    public int f1567b;

    /* renamed from: c */
    public int f1568c;

    /* renamed from: d */
    public boolean f1569d;

    /* renamed from: e */
    public boolean f1570e;

    /* renamed from: f */
    public gn f1571f;

    /* renamed from: g */
    public gn f1572g;

    public gn() {
        this.f1566a = new byte[2048];
        this.f1570e = true;
        this.f1569d = false;
    }

    public gn(gn gnVar) {
        this(gnVar.f1566a, gnVar.f1567b, gnVar.f1568c);
        gnVar.f1569d = true;
    }

    public gn(byte[] bArr, int i, int i2) {
        this.f1566a = bArr;
        this.f1567b = i;
        this.f1568c = i2;
        this.f1570e = false;
        this.f1569d = true;
    }

    /* renamed from: a */
    public void m1418a() {
        gn gnVar = this.f1572g;
        if (gnVar == this) {
            throw new IllegalStateException();
        }
        if (gnVar.f1570e) {
            int i = this.f1568c - this.f1567b;
            if (i > (2048 - gnVar.f1568c) + (gnVar.f1569d ? 0 : gnVar.f1567b)) {
                return;
            }
            m1422e(this.f1572g, i);
            m1419b();
            hn.m1578a(this);
        }
    }

    /* renamed from: b */
    public gn m1419b() {
        gn gnVar = this.f1571f;
        if (gnVar == this) {
            gnVar = null;
        }
        gn gnVar2 = this.f1572g;
        gnVar2.f1571f = this.f1571f;
        this.f1571f.f1572g = gnVar2;
        this.f1571f = null;
        this.f1572g = null;
        return gnVar;
    }

    /* renamed from: c */
    public gn m1420c(gn gnVar) {
        gnVar.f1572g = this;
        gnVar.f1571f = this.f1571f;
        this.f1571f.f1572g = gnVar;
        this.f1571f = gnVar;
        return gnVar;
    }

    /* renamed from: d */
    public gn m1421d(int i) {
        if (i <= 0 || i > this.f1568c - this.f1567b) {
            throw new IllegalArgumentException();
        }
        gn gnVar = new gn(this);
        gnVar.f1568c = gnVar.f1567b + i;
        this.f1567b += i;
        this.f1572g.m1420c(gnVar);
        return gnVar;
    }

    /* renamed from: e */
    public void m1422e(gn gnVar, int i) {
        if (!gnVar.f1570e) {
            throw new IllegalArgumentException();
        }
        int i2 = gnVar.f1568c;
        if (i2 + i > 2048) {
            if (gnVar.f1569d) {
                throw new IllegalArgumentException();
            }
            int i3 = gnVar.f1567b;
            if ((i2 + i) - i3 > 2048) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = gnVar.f1566a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            gnVar.f1568c -= gnVar.f1567b;
            gnVar.f1567b = 0;
        }
        System.arraycopy(this.f1566a, this.f1567b, gnVar.f1566a, gnVar.f1568c, i);
        gnVar.f1568c += i;
        this.f1567b += i;
    }
}

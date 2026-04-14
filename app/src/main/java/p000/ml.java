package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public class ml {

    /* renamed from: a */
    public final cn f2288a;

    /* renamed from: b */
    public int f2289b;

    /* renamed from: c */
    public final wm f2290c;

    /* renamed from: ml$a */
    public class C0472a extends zm {
        public C0472a(kn knVar) {
            super(knVar);
        }

        @Override // p000.zm, p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (ml.this.f2289b == 0) {
                return -1L;
            }
            long mo371v = super.mo371v(umVar, Math.min(j, ml.this.f2289b));
            if (mo371v == -1) {
                return -1L;
            }
            ml.this.f2289b = (int) (r8.f2289b - mo371v);
            return mo371v;
        }
    }

    /* renamed from: ml$b */
    public class C0473b extends Inflater {
        public C0473b(ml mlVar) {
        }

        @Override // java.util.zip.Inflater
        public int inflate(byte[] bArr, int i, int i2) {
            int inflate = super.inflate(bArr, i, i2);
            if (inflate != 0 || !needsDictionary()) {
                return inflate;
            }
            setDictionary(ql.f2761a);
            return super.inflate(bArr, i, i2);
        }
    }

    public ml(wm wmVar) {
        cn cnVar = new cn(new C0472a(wmVar), new C0473b(this));
        this.f2288a = cnVar;
        this.f2290c = dn.m1005c(cnVar);
    }

    /* renamed from: c */
    public void m2263c() {
        this.f2290c.close();
    }

    /* renamed from: d */
    public final void m2264d() {
        if (this.f2289b > 0) {
            this.f2288a.m553K();
            if (this.f2289b == 0) {
                return;
            }
            throw new IOException("compressedLimit > 0: " + this.f2289b);
        }
    }

    /* renamed from: e */
    public final xm m2265e() {
        return this.f2290c.mo1236w(this.f2290c.readInt());
    }

    /* renamed from: f */
    public List<hl> m2266f(int i) {
        this.f2289b += i;
        int readInt = this.f2290c.readInt();
        if (readInt < 0) {
            throw new IOException("numberOfPairs < 0: " + readInt);
        }
        if (readInt > 1024) {
            throw new IOException("numberOfPairs > 1024: " + readInt);
        }
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            xm mo1724k = m2265e().mo1724k();
            xm m2265e = m2265e();
            if (mo1724k.mo1723j() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new hl(mo1724k, m2265e));
        }
        m2264d();
        return arrayList;
    }
}

package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class bn implements kn {

    /* renamed from: b */
    public final wm f262b;

    /* renamed from: c */
    public final Inflater f263c;

    /* renamed from: d */
    public final cn f264d;

    /* renamed from: a */
    public int f261a = 0;

    /* renamed from: e */
    public final CRC32 f265e = new CRC32();

    public bn(kn knVar) {
        if (knVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f263c = new Inflater(true);
        wm m1005c = dn.m1005c(knVar);
        this.f262b = m1005c;
        this.f264d = new cn(m1005c, this.f263c);
    }

    /* renamed from: K */
    public final void m366K(String str, int i, int i2) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    /* renamed from: L */
    public final void m367L() {
        this.f262b.mo1235u(10L);
        byte m3238P = this.f262b.mo1231c().m3238P(3L);
        boolean z = ((m3238P >> 1) & 1) == 1;
        if (z) {
            m369N(this.f262b.mo1231c(), 0L, 10L);
        }
        m366K("ID1ID2", 8075, this.f262b.readShort());
        this.f262b.mo1223A(8L);
        if (((m3238P >> 2) & 1) == 1) {
            this.f262b.mo1235u(2L);
            if (z) {
                m369N(this.f262b.mo1231c(), 0L, 2L);
            }
            long mo1232l = this.f262b.mo1231c().mo1232l();
            this.f262b.mo1235u(mo1232l);
            if (z) {
                m369N(this.f262b.mo1231c(), 0L, mo1232l);
            }
            this.f262b.mo1223A(mo1232l);
        }
        if (((m3238P >> 3) & 1) == 1) {
            long mo1225F = this.f262b.mo1225F((byte) 0);
            if (mo1225F == -1) {
                throw new EOFException();
            }
            if (z) {
                m369N(this.f262b.mo1231c(), 0L, mo1225F + 1);
            }
            this.f262b.mo1223A(mo1225F + 1);
        }
        if (((m3238P >> 4) & 1) == 1) {
            long mo1225F2 = this.f262b.mo1225F((byte) 0);
            if (mo1225F2 == -1) {
                throw new EOFException();
            }
            if (z) {
                m369N(this.f262b.mo1231c(), 0L, mo1225F2 + 1);
            }
            this.f262b.mo1223A(mo1225F2 + 1);
        }
        if (z) {
            m366K("FHCRC", this.f262b.mo1232l(), (short) this.f265e.getValue());
            this.f265e.reset();
        }
    }

    /* renamed from: M */
    public final void m368M() {
        m366K("CRC", this.f262b.mo1237y(), (int) this.f265e.getValue());
        m366K("ISIZE", this.f262b.mo1237y(), this.f263c.getTotalOut());
    }

    /* renamed from: N */
    public final void m369N(um umVar, long j, long j2) {
        gn gnVar = umVar.f3212a;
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
            int min = (int) Math.min(gnVar.f1568c - r7, j2);
            this.f265e.update(gnVar.f1566a, (int) (gnVar.f1567b + j), min);
            j2 -= min;
            gnVar = gnVar.f1571f;
            j = 0;
        }
    }

    @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f264d.close();
    }

    @Override // p000.kn
    /* renamed from: e */
    public ln mo370e() {
        return this.f262b.mo370e();
    }

    @Override // p000.kn
    /* renamed from: v */
    public long mo371v(um umVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f261a == 0) {
            m367L();
            this.f261a = 1;
        }
        if (this.f261a == 1) {
            long j2 = umVar.f3213b;
            long mo371v = this.f264d.mo371v(umVar, j);
            if (mo371v != -1) {
                m369N(umVar, j2, mo371v);
                return mo371v;
            }
            this.f261a = 2;
        }
        if (this.f261a == 2) {
            m368M();
            this.f261a = 3;
            if (!this.f262b.mo1224B()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}

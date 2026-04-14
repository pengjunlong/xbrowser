package p000;

import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class gm implements jn {

    /* renamed from: a */
    public boolean f1563a;

    /* renamed from: b */
    public final int f1564b;

    /* renamed from: c */
    public final um f1565c;

    public gm() {
        this(-1);
    }

    public gm(int i) {
        this.f1565c = new um();
        this.f1564b = i;
    }

    /* renamed from: K */
    public long m1416K() {
        return this.f1565c.m3247Y();
    }

    /* renamed from: L */
    public void m1417L(jn jnVar) {
        um umVar = new um();
        um umVar2 = this.f1565c;
        umVar2.m3236N(umVar, 0L, umVar2.m3247Y());
        jnVar.mo1014h(umVar, umVar.m3247Y());
    }

    @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1563a) {
            return;
        }
        this.f1563a = true;
        if (this.f1565c.m3247Y() >= this.f1564b) {
            return;
        }
        throw new ProtocolException("content-length promised " + this.f1564b + " bytes, but received " + this.f1565c.m3247Y());
    }

    @Override // p000.jn
    /* renamed from: e */
    public ln mo1013e() {
        return ln.f2188d;
    }

    @Override // p000.jn, java.io.Flushable
    public void flush() {
    }

    @Override // p000.jn
    /* renamed from: h */
    public void mo1014h(um umVar, long j) {
        if (this.f1563a) {
            throw new IllegalStateException("closed");
        }
        al.m122a(umVar.m3247Y(), 0L, j);
        if (this.f1564b == -1 || this.f1565c.m3247Y() <= this.f1564b - j) {
            this.f1565c.mo1014h(umVar, j);
            return;
        }
        throw new ProtocolException("exceeded content-length limit of " + this.f1564b + " bytes");
    }
}

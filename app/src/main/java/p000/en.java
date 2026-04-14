package p000;

/* loaded from: classes.dex */
public final class en implements vm {

    /* renamed from: a */
    public final um f1213a;

    /* renamed from: b */
    public final jn f1214b;

    /* renamed from: c */
    public boolean f1215c;

    public en(jn jnVar) {
        this(jnVar, new um());
    }

    public en(jn jnVar, um umVar) {
        if (jnVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.f1213a = umVar;
        this.f1214b = jnVar;
    }

    @Override // p000.vm
    /* renamed from: E */
    public vm mo1102E() {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        long m3247Y = this.f1213a.m3247Y();
        if (m3247Y > 0) {
            this.f1214b.mo1014h(this.f1213a, m3247Y);
        }
        return this;
    }

    @Override // p000.vm
    /* renamed from: c */
    public um mo1103c() {
        return this.f1213a;
    }

    @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1215c) {
            return;
        }
        try {
            if (this.f1213a.f3213b > 0) {
                this.f1214b.mo1014h(this.f1213a, this.f1213a.f3213b);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f1214b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f1215c = true;
        if (th == null) {
            return;
        }
        mn.m2273e(th);
        throw null;
    }

    @Override // p000.jn
    /* renamed from: e */
    public ln mo1013e() {
        return this.f1214b.mo1013e();
    }

    @Override // p000.jn, java.io.Flushable
    public void flush() {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        um umVar = this.f1213a;
        long j = umVar.f3213b;
        if (j > 0) {
            this.f1214b.mo1014h(umVar, j);
        }
        this.f1214b.flush();
    }

    @Override // p000.jn
    /* renamed from: h */
    public void mo1014h(um umVar, long j) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.mo1014h(umVar, j);
        mo1106q();
    }

    @Override // p000.vm
    /* renamed from: k */
    public vm mo1104k(xm xmVar) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.c0(xmVar);
        mo1106q();
        return this;
    }

    @Override // p000.vm
    /* renamed from: p */
    public long mo1105p(kn knVar) {
        if (knVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long mo371v = knVar.mo371v(this.f1213a, 2048L);
            if (mo371v == -1) {
                return j;
            }
            j += mo371v;
            mo1106q();
        }
    }

    @Override // p000.vm
    /* renamed from: q */
    public vm mo1106q() {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        long m3235M = this.f1213a.m3235M();
        if (m3235M > 0) {
            this.f1214b.mo1014h(this.f1213a, m3235M);
        }
        return this;
    }

    @Override // p000.vm
    /* renamed from: r */
    public vm mo1107r(long j) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.h0(j);
        return mo1106q();
    }

    public String toString() {
        return "buffer(" + this.f1214b + ")";
    }

    @Override // p000.vm
    public vm write(byte[] bArr) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.d0(bArr);
        mo1106q();
        return this;
    }

    @Override // p000.vm
    public vm write(byte[] bArr, int i, int i2) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.e0(bArr, i, i2);
        mo1106q();
        return this;
    }

    @Override // p000.vm
    public vm writeByte(int i) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.f0(i);
        return mo1106q();
    }

    @Override // p000.vm
    public vm writeInt(int i) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.i0(i);
        return mo1106q();
    }

    @Override // p000.vm
    public vm writeShort(int i) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.j0(i);
        mo1106q();
        return this;
    }

    @Override // p000.vm
    /* renamed from: x */
    public vm mo1108x(String str) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.k0(str);
        return mo1106q();
    }

    @Override // p000.vm
    /* renamed from: z */
    public vm mo1109z(long j) {
        if (this.f1215c) {
            throw new IllegalStateException("closed");
        }
        this.f1213a.g0(j);
        mo1106q();
        return this;
    }
}

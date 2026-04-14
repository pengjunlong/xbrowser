package p000;

/* loaded from: classes.dex */
public abstract class zm implements kn {

    /* renamed from: a */
    public final kn f3907a;

    public zm(kn knVar) {
        if (knVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f3907a = knVar;
    }

    @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3907a.close();
    }

    @Override // p000.kn
    /* renamed from: e */
    public ln mo370e() {
        return this.f3907a.mo370e();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f3907a.toString() + ")";
    }

    @Override // p000.kn
    /* renamed from: v */
    public long mo371v(um umVar, long j) {
        return this.f3907a.mo371v(umVar, j);
    }
}

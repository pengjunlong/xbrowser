package p000;

import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* loaded from: classes.dex */
public final class ym implements jn {

    /* renamed from: a */
    public final vm f3700a;

    /* renamed from: b */
    public final Deflater f3701b;

    /* renamed from: c */
    public boolean f3702c;

    public ym(jn jnVar, Deflater deflater) {
        this(dn.m1004b(jnVar), deflater);
    }

    public ym(vm vmVar, Deflater deflater) {
        if (vmVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f3700a = vmVar;
        this.f3701b = deflater;
    }

    @IgnoreJRERequirement
    /* renamed from: K */
    public final void m3630K(boolean z) {
        gn b0;
        um mo1103c = this.f3700a.mo1103c();
        while (true) {
            b0 = mo1103c.b0(1);
            Deflater deflater = this.f3701b;
            byte[] bArr = b0.f1566a;
            int i = b0.f1568c;
            int i2 = 2048 - i;
            int deflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (deflate > 0) {
                b0.f1568c += deflate;
                mo1103c.f3213b += deflate;
                this.f3700a.mo1106q();
            } else if (this.f3701b.needsInput()) {
                break;
            }
        }
        if (b0.f1567b == b0.f1568c) {
            mo1103c.f3212a = b0.m1419b();
            hn.m1578a(b0);
        }
    }

    /* renamed from: L */
    public void m3631L() {
        this.f3701b.finish();
        m3630K(false);
    }

    @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f3702c) {
            return;
        }
        try {
            m3631L();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f3701b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f3700a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f3702c = true;
        if (th == null) {
            return;
        }
        mn.m2273e(th);
        throw null;
    }

    @Override // p000.jn
    /* renamed from: e */
    public ln mo1013e() {
        return this.f3700a.mo1013e();
    }

    @Override // p000.jn, java.io.Flushable
    public void flush() {
        m3630K(true);
        this.f3700a.flush();
    }

    @Override // p000.jn
    /* renamed from: h */
    public void mo1014h(um umVar, long j) {
        mn.m2270b(umVar.f3213b, 0L, j);
        while (j > 0) {
            gn gnVar = umVar.f3212a;
            int min = (int) Math.min(j, gnVar.f1568c - gnVar.f1567b);
            this.f3701b.setInput(gnVar.f1566a, gnVar.f1567b, min);
            m3630K(false);
            long j2 = min;
            umVar.f3213b -= j2;
            int i = gnVar.f1567b + min;
            gnVar.f1567b = i;
            if (i == gnVar.f1568c) {
                umVar.f3212a = gnVar.m1419b();
                hn.m1578a(gnVar);
            }
            j -= j2;
        }
    }

    public String toString() {
        return "DeflaterSink(" + this.f3700a + ")";
    }
}

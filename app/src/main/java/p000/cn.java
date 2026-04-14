package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class cn implements kn {

    /* renamed from: a */
    public final wm f422a;

    /* renamed from: b */
    public final Inflater f423b;

    /* renamed from: c */
    public int f424c;

    /* renamed from: d */
    public boolean f425d;

    public cn(kn knVar, Inflater inflater) {
        this(dn.m1005c(knVar), inflater);
    }

    public cn(wm wmVar, Inflater inflater) {
        if (wmVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f422a = wmVar;
        this.f423b = inflater;
    }

    /* renamed from: K */
    public boolean m553K() {
        if (!this.f423b.needsInput()) {
            return false;
        }
        m554L();
        if (this.f423b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f422a.mo1224B()) {
            return true;
        }
        gn gnVar = this.f422a.mo1231c().f3212a;
        int i = gnVar.f1568c;
        int i2 = gnVar.f1567b;
        int i3 = i - i2;
        this.f424c = i3;
        this.f423b.setInput(gnVar.f1566a, i2, i3);
        return false;
    }

    /* renamed from: L */
    public final void m554L() {
        int i = this.f424c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f423b.getRemaining();
        this.f424c -= remaining;
        this.f422a.mo1223A(remaining);
    }

    @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f425d) {
            return;
        }
        this.f423b.end();
        this.f425d = true;
        this.f422a.close();
    }

    @Override // p000.kn
    /* renamed from: e */
    public ln mo370e() {
        return this.f422a.mo370e();
    }

    @Override // p000.kn
    /* renamed from: v */
    public long mo371v(um umVar, long j) {
        boolean m553K;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f425d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            m553K = m553K();
            try {
                gn b0 = umVar.b0(1);
                int inflate = this.f423b.inflate(b0.f1566a, b0.f1568c, 2048 - b0.f1568c);
                if (inflate > 0) {
                    b0.f1568c += inflate;
                    long j2 = inflate;
                    umVar.f3213b += j2;
                    return j2;
                }
                if (!this.f423b.finished() && !this.f423b.needsDictionary()) {
                }
                m554L();
                if (b0.f1567b != b0.f1568c) {
                    return -1L;
                }
                umVar.f3212a = b0.m1419b();
                hn.m1578a(b0);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!m553K);
        throw new EOFException("source exhausted prematurely");
    }
}

package p000;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class ln {

    /* renamed from: d */
    public static final ln f2188d = new C0449a();

    /* renamed from: a */
    public boolean f2189a;

    /* renamed from: b */
    public long f2190b;

    /* renamed from: c */
    public long f2191c;

    /* renamed from: ln$a */
    public static class C0449a extends ln {
        @Override // p000.ln
        /* renamed from: d */
        public ln mo147d(long j) {
            return this;
        }

        @Override // p000.ln
        /* renamed from: f */
        public void mo149f() {
        }

        @Override // p000.ln
        /* renamed from: g */
        public ln mo150g(long j, TimeUnit timeUnit) {
            return this;
        }
    }

    /* renamed from: a */
    public ln mo144a() {
        this.f2189a = false;
        return this;
    }

    /* renamed from: b */
    public ln mo145b() {
        this.f2191c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo146c() {
        if (this.f2189a) {
            return this.f2190b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public ln mo147d(long j) {
        this.f2189a = true;
        this.f2190b = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo148e() {
        return this.f2189a;
    }

    /* renamed from: f */
    public void mo149f() {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.f2189a && this.f2190b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public ln mo150g(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.f2191c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    /* renamed from: h */
    public long mo151h() {
        return this.f2191c;
    }
}

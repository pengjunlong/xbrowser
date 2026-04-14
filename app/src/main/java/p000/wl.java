package p000;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p000.gk;
import p000.pk;

/* loaded from: classes.dex */
public final class wl implements bm {

    /* renamed from: a */
    public final km f3402a;

    /* renamed from: b */
    public final wm f3403b;

    /* renamed from: c */
    public final vm f3404c;

    /* renamed from: d */
    public zl f3405d;

    /* renamed from: e */
    public int f3406e = 0;

    /* renamed from: wl$b */
    public abstract class AbstractC0685b implements kn {

        /* renamed from: a */
        public final an f3407a;

        /* renamed from: b */
        public boolean f3408b;

        public AbstractC0685b() {
            this.f3407a = new an(wl.this.f3403b.mo370e());
        }

        /* renamed from: K */
        public final void m3481K() {
            if (wl.this.f3406e != 5) {
                throw new IllegalStateException("state: " + wl.this.f3406e);
            }
            wl.this.m3471n(this.f3407a);
            wl.this.f3406e = 6;
            if (wl.this.f3402a != null) {
                wl.this.f3402a.m1995r(wl.this);
            }
        }

        /* renamed from: L */
        public final void m3482L() {
            if (wl.this.f3406e == 6) {
                return;
            }
            wl.this.f3406e = 6;
            if (wl.this.f3402a != null) {
                wl.this.f3402a.m1989l();
                wl.this.f3402a.m1995r(wl.this);
            }
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return this.f3407a;
        }
    }

    /* renamed from: wl$c */
    public final class C0686c implements jn {

        /* renamed from: a */
        public final an f3410a;

        /* renamed from: b */
        public boolean f3411b;

        public C0686c() {
            this.f3410a = new an(wl.this.f3404c.mo1013e());
        }

        @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f3411b) {
                return;
            }
            this.f3411b = true;
            wl.this.f3404c.mo1108x("0\r\n\r\n");
            wl.this.m3471n(this.f3410a);
            wl.this.f3406e = 3;
        }

        @Override // p000.jn
        /* renamed from: e */
        public ln mo1013e() {
            return this.f3410a;
        }

        @Override // p000.jn, java.io.Flushable
        public synchronized void flush() {
            if (this.f3411b) {
                return;
            }
            wl.this.f3404c.flush();
        }

        @Override // p000.jn
        /* renamed from: h */
        public void mo1014h(um umVar, long j) {
            if (this.f3411b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            wl.this.f3404c.mo1107r(j);
            wl.this.f3404c.mo1108x("\r\n");
            wl.this.f3404c.mo1014h(umVar, j);
            wl.this.f3404c.mo1108x("\r\n");
        }
    }

    /* renamed from: wl$d */
    public class C0687d extends AbstractC0685b {

        /* renamed from: d */
        public long f3413d;

        /* renamed from: e */
        public boolean f3414e;

        /* renamed from: f */
        public final zl f3415f;

        public C0687d(zl zlVar) {
            super();
            this.f3413d = -1L;
            this.f3414e = true;
            this.f3415f = zlVar;
        }

        /* renamed from: M */
        public final void m3483M() {
            if (this.f3413d != -1) {
                wl.this.f3403b.mo1233o();
            }
            try {
                this.f3413d = wl.this.f3403b.mo1227H();
                String trim = wl.this.f3403b.mo1233o().trim();
                if (this.f3413d < 0 || !(trim.isEmpty() || trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f3413d + trim + "\"");
                }
                if (this.f3413d == 0) {
                    this.f3414e = false;
                    this.f3415f.m3870t(wl.this.m3478u());
                    m3481K();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3408b) {
                return;
            }
            if (this.f3414e && !al.m128g(this, 100, TimeUnit.MILLISECONDS)) {
                m3482L();
            }
            this.f3408b = true;
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.f3408b) {
                throw new IllegalStateException("closed");
            }
            if (!this.f3414e) {
                return -1L;
            }
            long j2 = this.f3413d;
            if (j2 == 0 || j2 == -1) {
                m3483M();
                if (!this.f3414e) {
                    return -1L;
                }
            }
            long mo371v = wl.this.f3403b.mo371v(umVar, Math.min(j, this.f3413d));
            if (mo371v != -1) {
                this.f3413d -= mo371v;
                return mo371v;
            }
            m3482L();
            throw new ProtocolException("unexpected end of stream");
        }
    }

    /* renamed from: wl$e */
    public final class C0688e implements jn {

        /* renamed from: a */
        public final an f3417a;

        /* renamed from: b */
        public boolean f3418b;

        /* renamed from: c */
        public long f3419c;

        public C0688e(long j) {
            this.f3417a = new an(wl.this.f3404c.mo1013e());
            this.f3419c = j;
        }

        @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3418b) {
                return;
            }
            this.f3418b = true;
            if (this.f3419c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            wl.this.m3471n(this.f3417a);
            wl.this.f3406e = 3;
        }

        @Override // p000.jn
        /* renamed from: e */
        public ln mo1013e() {
            return this.f3417a;
        }

        @Override // p000.jn, java.io.Flushable
        public void flush() {
            if (this.f3418b) {
                return;
            }
            wl.this.f3404c.flush();
        }

        @Override // p000.jn
        /* renamed from: h */
        public void mo1014h(um umVar, long j) {
            if (this.f3418b) {
                throw new IllegalStateException("closed");
            }
            al.m122a(umVar.m3247Y(), 0L, j);
            if (j <= this.f3419c) {
                wl.this.f3404c.mo1014h(umVar, j);
                this.f3419c -= j;
                return;
            }
            throw new ProtocolException("expected " + this.f3419c + " bytes but received " + j);
        }
    }

    /* renamed from: wl$f */
    public class C0689f extends AbstractC0685b {

        /* renamed from: d */
        public long f3421d;

        public C0689f(long j) {
            super();
            this.f3421d = j;
            if (j == 0) {
                m3481K();
            }
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3408b) {
                return;
            }
            if (this.f3421d != 0 && !al.m128g(this, 100, TimeUnit.MILLISECONDS)) {
                m3482L();
            }
            this.f3408b = true;
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.f3408b) {
                throw new IllegalStateException("closed");
            }
            if (this.f3421d == 0) {
                return -1L;
            }
            long mo371v = wl.this.f3403b.mo371v(umVar, Math.min(this.f3421d, j));
            if (mo371v == -1) {
                m3482L();
                throw new ProtocolException("unexpected end of stream");
            }
            long j2 = this.f3421d - mo371v;
            this.f3421d = j2;
            if (j2 == 0) {
                m3481K();
            }
            return mo371v;
        }
    }

    /* renamed from: wl$g */
    public class C0690g extends AbstractC0685b {

        /* renamed from: d */
        public boolean f3423d;

        public C0690g() {
            super();
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3408b) {
                return;
            }
            if (!this.f3423d) {
                m3482L();
            }
            this.f3408b = true;
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.f3408b) {
                throw new IllegalStateException("closed");
            }
            if (this.f3423d) {
                return -1L;
            }
            long mo371v = wl.this.f3403b.mo371v(umVar, j);
            if (mo371v != -1) {
                return mo371v;
            }
            this.f3423d = true;
            m3481K();
            return -1L;
        }
    }

    public wl(km kmVar, wm wmVar, vm vmVar) {
        this.f3402a = kmVar;
        this.f3403b = wmVar;
        this.f3404c = vmVar;
    }

    @Override // p000.bm
    /* renamed from: a */
    public void mo359a() {
        this.f3404c.flush();
    }

    @Override // p000.bm
    /* renamed from: b */
    public jn mo360b(nk nkVar, long j) {
        if ("chunked".equalsIgnoreCase(nkVar.m2382h("Transfer-Encoding"))) {
            return m3473p();
        }
        if (j != -1) {
            return m3475r(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // p000.bm
    /* renamed from: c */
    public void mo361c(nk nkVar) {
        this.f3405d.m3856C();
        m3480w(nkVar.m2383i(), fm.m1219a(nkVar, this.f3405d.m3862k().mo2186a().m2913b().type()));
    }

    @Override // p000.bm
    public void cancel() {
        lm m1980c = this.f3402a.m1980c();
        if (m1980c != null) {
            m1980c.m2188c();
        }
    }

    @Override // p000.bm
    /* renamed from: d */
    public void mo362d(zl zlVar) {
        this.f3405d = zlVar;
    }

    @Override // p000.bm
    /* renamed from: e */
    public pk.C0538b mo363e() {
        return m3479v();
    }

    @Override // p000.bm
    /* renamed from: f */
    public qk mo364f(pk pkVar) {
        return new dm(pkVar.m2709r(), dn.m1005c(m3472o(pkVar)));
    }

    @Override // p000.bm
    /* renamed from: g */
    public void mo365g(gm gmVar) {
        if (this.f3406e == 1) {
            this.f3406e = 3;
            gmVar.m1417L(this.f3404c);
        } else {
            throw new IllegalStateException("state: " + this.f3406e);
        }
    }

    /* renamed from: n */
    public final void m3471n(an anVar) {
        ln m152i = anVar.m152i();
        anVar.m153j(ln.f2188d);
        m152i.mo144a();
        m152i.mo145b();
    }

    /* renamed from: o */
    public final kn m3472o(pk pkVar) {
        if (!zl.m3853n(pkVar)) {
            return m3476s(0L);
        }
        if ("chunked".equalsIgnoreCase(pkVar.m2707p("Transfer-Encoding"))) {
            return m3474q(this.f3405d);
        }
        long m546e = cm.m546e(pkVar);
        return m546e != -1 ? m3476s(m546e) : m3477t();
    }

    /* renamed from: p */
    public jn m3473p() {
        if (this.f3406e == 1) {
            this.f3406e = 2;
            return new C0686c();
        }
        throw new IllegalStateException("state: " + this.f3406e);
    }

    /* renamed from: q */
    public kn m3474q(zl zlVar) {
        if (this.f3406e == 4) {
            this.f3406e = 5;
            return new C0687d(zlVar);
        }
        throw new IllegalStateException("state: " + this.f3406e);
    }

    /* renamed from: r */
    public jn m3475r(long j) {
        if (this.f3406e == 1) {
            this.f3406e = 2;
            return new C0688e(j);
        }
        throw new IllegalStateException("state: " + this.f3406e);
    }

    /* renamed from: s */
    public kn m3476s(long j) {
        if (this.f3406e == 4) {
            this.f3406e = 5;
            return new C0689f(j);
        }
        throw new IllegalStateException("state: " + this.f3406e);
    }

    /* renamed from: t */
    public kn m3477t() {
        if (this.f3406e != 4) {
            throw new IllegalStateException("state: " + this.f3406e);
        }
        km kmVar = this.f3402a;
        if (kmVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f3406e = 5;
        kmVar.m1989l();
        return new C0690g();
    }

    /* renamed from: u */
    public gk m3478u() {
        gk.C0344b c0344b = new gk.C0344b();
        while (true) {
            String mo1233o = this.f3403b.mo1233o();
            if (mo1233o.length() == 0) {
                return c0344b.m1374e();
            }
            uk.f3196b.mo2171a(c0344b, mo1233o);
        }
    }

    /* renamed from: v */
    public pk.C0538b m3479v() {
        jm m1854a;
        pk.C0538b c0538b;
        int i = this.f3406e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.f3406e);
        }
        do {
            try {
                m1854a = jm.m1854a(this.f3403b.mo1233o());
                c0538b = new pk.C0538b();
                c0538b.m2736x(m1854a.f1928a);
                c0538b.m2729q(m1854a.f1929b);
                c0538b.m2733u(m1854a.f1930c);
                c0538b.m2732t(m3478u());
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f3402a);
                iOException.initCause(e);
                throw iOException;
            }
        } while (m1854a.f1929b == 100);
        this.f3406e = 4;
        return c0538b;
    }

    /* renamed from: w */
    public void m3480w(gk gkVar, String str) {
        if (this.f3406e != 0) {
            throw new IllegalStateException("state: " + this.f3406e);
        }
        this.f3404c.mo1108x(str).mo1108x("\r\n");
        int m1368g = gkVar.m1368g();
        for (int i = 0; i < m1368g; i++) {
            this.f3404c.mo1108x(gkVar.m1366d(i)).mo1108x(": ").mo1108x(gkVar.m1369h(i)).mo1108x("\r\n");
        }
        this.f3404c.mo1108x("\r\n");
        this.f3406e = 1;
    }
}

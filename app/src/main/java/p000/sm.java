package p000;

import java.io.IOException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public class sm extends ln {

    /* renamed from: h */
    public static sm f3000h;

    /* renamed from: e */
    public boolean f3001e;

    /* renamed from: f */
    public sm f3002f;

    /* renamed from: g */
    public long f3003g;

    /* renamed from: sm$a */
    public class C0604a implements jn {

        /* renamed from: a */
        public final /* synthetic */ jn f3004a;

        public C0604a(jn jnVar) {
            this.f3004a = jnVar;
        }

        @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            sm.this.m3042l();
            try {
                try {
                    this.f3004a.close();
                    sm.this.m3044n(true);
                } catch (IOException e) {
                    throw sm.this.m3043m(e);
                }
            } catch (Throwable th) {
                sm.this.m3044n(false);
                throw th;
            }
        }

        @Override // p000.jn
        /* renamed from: e */
        public ln mo1013e() {
            return sm.this;
        }

        @Override // p000.jn, java.io.Flushable
        public void flush() {
            sm.this.m3042l();
            try {
                try {
                    this.f3004a.flush();
                    sm.this.m3044n(true);
                } catch (IOException e) {
                    throw sm.this.m3043m(e);
                }
            } catch (Throwable th) {
                sm.this.m3044n(false);
                throw th;
            }
        }

        @Override // p000.jn
        /* renamed from: h */
        public void mo1014h(um umVar, long j) {
            sm.this.m3042l();
            try {
                try {
                    this.f3004a.mo1014h(umVar, j);
                    sm.this.m3044n(true);
                } catch (IOException e) {
                    throw sm.this.m3043m(e);
                }
            } catch (Throwable th) {
                sm.this.m3044n(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f3004a + ")";
        }
    }

    /* renamed from: sm$b */
    public class C0605b implements kn {

        /* renamed from: a */
        public final /* synthetic */ kn f3006a;

        public C0605b(kn knVar) {
            this.f3006a = knVar;
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                try {
                    this.f3006a.close();
                    sm.this.m3044n(true);
                } catch (IOException e) {
                    throw sm.this.m3043m(e);
                }
            } catch (Throwable th) {
                sm.this.m3044n(false);
                throw th;
            }
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return sm.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f3006a + ")";
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            sm.this.m3042l();
            try {
                try {
                    long mo371v = this.f3006a.mo371v(umVar, j);
                    sm.this.m3044n(true);
                    return mo371v;
                } catch (IOException e) {
                    throw sm.this.m3043m(e);
                }
            } catch (Throwable th) {
                sm.this.m3044n(false);
                throw th;
            }
        }
    }

    /* renamed from: sm$c */
    public static final class C0606c extends Thread {
        public C0606c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    sm m3039j = sm.m3039j();
                    if (m3039j != null) {
                        m3039j.mo1016u();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: j */
    public static synchronized sm m3039j() {
        synchronized (sm.class) {
            sm smVar = f3000h.f3002f;
            if (smVar == null) {
                sm.class.wait();
                return null;
            }
            long m3046q = smVar.m3046q(System.nanoTime());
            if (m3046q > 0) {
                long j = m3046q / 1000000;
                Long.signum(j);
                sm.class.wait(j, (int) (m3046q - (1000000 * j)));
                return null;
            }
            f3000h.f3002f = smVar.f3002f;
            smVar.f3002f = null;
            return smVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x000b, code lost:
    
        r1.f3002f = r3.f3002f;
        r3.f3002f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0012, code lost:
    
        r3 = false;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean m3040k(sm smVar) {
        boolean z;
        synchronized (sm.class) {
            sm smVar2 = f3000h;
            while (true) {
                if (smVar2 == null) {
                    z = true;
                    break;
                }
                if (smVar2.f3002f == smVar) {
                    break;
                }
                smVar2 = smVar2.f3002f;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:12:0x003c, B:13:0x0042, B:15:0x0046, B:17:0x0051, B:20:0x0054, B:22:0x005e, B:31:0x0036, B:32:0x0063, B:33:0x0068), top: B:3:0x0003 }] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m3041r(sm smVar, long j, boolean z) {
        sm smVar2;
        synchronized (sm.class) {
            if (f3000h == null) {
                f3000h = new sm();
                new C0606c().start();
            }
            long nanoTime = System.nanoTime();
            if (j != 0 && z) {
                j = Math.min(j, smVar.mo146c() - nanoTime);
            } else if (j == 0) {
                if (!z) {
                    throw new AssertionError();
                }
                smVar.f3003g = smVar.mo146c();
                long m3046q = smVar.m3046q(nanoTime);
                smVar2 = f3000h;
                while (smVar2.f3002f != null && m3046q >= smVar2.f3002f.m3046q(nanoTime)) {
                    smVar2 = smVar2.f3002f;
                }
                smVar.f3002f = smVar2.f3002f;
                smVar2.f3002f = smVar;
                if (smVar2 == f3000h) {
                    sm.class.notify();
                }
            }
            smVar.f3003g = j + nanoTime;
            long m3046q2 = smVar.m3046q(nanoTime);
            smVar2 = f3000h;
            while (smVar2.f3002f != null) {
                smVar2 = smVar2.f3002f;
            }
            smVar.f3002f = smVar2.f3002f;
            smVar2.f3002f = smVar;
            if (smVar2 == f3000h) {
            }
        }
    }

    /* renamed from: l */
    public final void m3042l() {
        if (this.f3001e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long mo151h = mo151h();
        boolean mo148e = mo148e();
        if (mo151h != 0 || mo148e) {
            this.f3001e = true;
            m3041r(this, mo151h, mo148e);
        }
    }

    /* renamed from: m */
    public final IOException m3043m(IOException iOException) {
        return !m3045o() ? iOException : mo1015p(iOException);
    }

    /* renamed from: n */
    public final void m3044n(boolean z) {
        if (m3045o() && z) {
            throw mo1015p(null);
        }
    }

    /* renamed from: o */
    public final boolean m3045o() {
        if (!this.f3001e) {
            return false;
        }
        this.f3001e = false;
        return m3040k(this);
    }

    /* renamed from: p */
    public IOException mo1015p(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: q */
    public final long m3046q(long j) {
        return this.f3003g - j;
    }

    /* renamed from: s */
    public final jn m3047s(jn jnVar) {
        return new C0604a(jnVar);
    }

    /* renamed from: t */
    public final kn m3048t(kn knVar) {
        return new C0605b(knVar);
    }

    /* renamed from: u */
    public void mo1016u() {
    }
}

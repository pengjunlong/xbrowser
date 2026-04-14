package p000;

import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zj {

    /* renamed from: g */
    public static final zj f3873g;

    /* renamed from: a */
    public final Executor f3874a;

    /* renamed from: b */
    public final int f3875b;

    /* renamed from: c */
    public final long f3876c;

    /* renamed from: d */
    public Runnable f3877d;

    /* renamed from: e */
    public final Deque<lm> f3878e;

    /* renamed from: f */
    public final zk f3879f;

    /* renamed from: zj$a */
    public class RunnableC0781a implements Runnable {
        public RunnableC0781a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long m3839a = zj.this.m3839a(System.nanoTime());
                if (m3839a == -1) {
                    return;
                }
                if (m3839a > 0) {
                    long j = m3839a / 1000000;
                    long j2 = m3839a - (1000000 * j);
                    synchronized (zj.this) {
                        try {
                            zj.this.wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static {
        zj zjVar;
        String property = System.getProperty("http.keepAlive");
        String property2 = System.getProperty("http.keepAliveDuration");
        String property3 = System.getProperty("http.maxConnections");
        long parseLong = property2 != null ? Long.parseLong(property2) : 300000L;
        if (property == null || Boolean.parseBoolean(property)) {
            zjVar = property3 != null ? new zj(Integer.parseInt(property3), parseLong) : new zj(5, parseLong);
        } else {
            zjVar = new zj(0, parseLong);
        }
        f3873g = zjVar;
    }

    public zj(int i, long j) {
        this(i, j, TimeUnit.MILLISECONDS);
    }

    public zj(int i, long j, TimeUnit timeUnit) {
        this.f3874a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), al.m139r("OkHttp ConnectionPool", true));
        this.f3877d = new RunnableC0781a();
        this.f3878e = new ArrayDeque();
        this.f3879f = new zk();
        this.f3875b = i;
        this.f3876c = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    /* renamed from: d */
    public static zj m3838d() {
        return f3873g;
    }

    /* renamed from: a */
    public long m3839a(long j) {
        synchronized (this) {
            int i = 0;
            long j2 = Long.MIN_VALUE;
            lm lmVar = null;
            int i2 = 0;
            for (lm lmVar2 : this.f3878e) {
                if (m3842e(lmVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - lmVar2.f2187l;
                    if (j3 > j2) {
                        lmVar = lmVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f3876c && i <= this.f3875b) {
                if (i > 0) {
                    return this.f3876c - j2;
                }
                if (i2 <= 0) {
                    return -1L;
                }
                return this.f3876c;
            }
            this.f3878e.remove(lmVar);
            al.m125d(lmVar.m2195j());
            return 0L;
        }
    }

    /* renamed from: b */
    public boolean m3840b(lm lmVar) {
        if (lmVar.f2186k || this.f3875b == 0) {
            this.f3878e.remove(lmVar);
            return true;
        }
        notifyAll();
        return false;
    }

    /* renamed from: c */
    public lm m3841c(pj pjVar, km kmVar) {
        for (lm lmVar : this.f3878e) {
            if (lmVar.f2185j.size() < lmVar.m2187b() && pjVar.equals(lmVar.mo2186a().f2867a) && !lmVar.f2186k) {
                kmVar.m1978a(lmVar);
                return lmVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final int m3842e(lm lmVar, long j) {
        List<Reference<km>> list = lmVar.f2185j;
        int i = 0;
        while (i < list.size()) {
            if (list.get(i).get() != null) {
                i++;
            } else {
                uk.f3195a.warning("A connection to " + lmVar.mo2186a().m2912a().m2691m() + " was leaked. Did you forget to close a response body?");
                list.remove(i);
                lmVar.f2186k = true;
                if (list.isEmpty()) {
                    lmVar.f2187l = j - this.f3876c;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* renamed from: f */
    public void m3843f(lm lmVar) {
        if (this.f3878e.isEmpty()) {
            this.f3874a.execute(this.f3877d);
        }
        this.f3878e.add(lmVar);
    }
}

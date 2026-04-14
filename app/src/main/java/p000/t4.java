package p000;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.y5;

/* loaded from: classes.dex */
public class t4<T extends y5> {

    /* renamed from: a */
    public final q4<Object, T> f3015a = new q4<>();

    /* renamed from: b */
    public final HashMap<T, Object> f3016b = new HashMap<>();

    /* renamed from: c */
    public final HashMap<T, Future<?>> f3017c = new HashMap<>();

    /* renamed from: d */
    public final ThreadPoolExecutor f3018d;

    /* renamed from: t4$a */
    public class C0608a extends ThreadPoolExecutor {

        /* renamed from: t4$a$a */
        public class a extends x5 {
            public a(C0608a c0608a, y5 y5Var) {
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
            }
        }

        /* renamed from: t4$a$b */
        public class b extends x5 {
            public b(C0608a c0608a, y5 y5Var) {
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
            }
        }

        public C0608a(TimeUnit timeUnit, BlockingQueue blockingQueue) {
            super(0, 5, 5000L, timeUnit, blockingQueue);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            y5 m3051a = t4.m3051a(runnable);
            if (m3051a == null) {
                return;
            }
            synchronized (t4.this.f3017c) {
                t4.this.f3017c.remove(m3051a);
            }
            t4.this.m3052b(m3051a);
            new b(this, m3051a).run();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            y5 m3051a = t4.m3051a(runnable);
            if (m3051a == null) {
                return;
            }
            new a(this, m3051a).run();
        }

        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
            s4 s4Var = new s4(runnable, v);
            synchronized (t4.this.f3017c) {
                t4.this.f3017c.put((y5) runnable, s4Var);
            }
            return s4Var;
        }

        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
            throw new UnsupportedOperationException("Callable not supported");
        }
    }

    /* renamed from: t4$b */
    public class C0609b extends ThreadPoolExecutor.DiscardPolicy {

        /* renamed from: t4$b$a */
        public class a extends x5 {
            public a(C0609b c0609b, y5 y5Var) {
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
            }
        }

        public C0609b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            super.rejectedExecution(runnable, threadPoolExecutor);
            y5 m3051a = t4.m3051a(runnable);
            if (m3051a == null) {
                return;
            }
            synchronized (t4.this.f3017c) {
                t4.this.f3017c.remove(m3051a);
            }
            t4.this.m3052b(m3051a);
            new a(this, m3051a).run();
        }
    }

    public t4(String str, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        C0608a c0608a = new C0608a(timeUnit, blockingQueue);
        this.f3018d = c0608a;
        c0608a.setRejectedExecutionHandler(new C0609b());
        this.f3018d.setThreadFactory(new r5(str));
    }

    /* renamed from: a */
    public static /* synthetic */ y5 m3051a(Runnable runnable) {
        if (runnable instanceof s4) {
            runnable = ((s4) runnable).m2976a();
        } else if (!(runnable instanceof y5)) {
            v4.m3280c(6, "TrackedThreadPoolExecutor", "Unknown runnable class: " + runnable.getClass().getName());
            return null;
        }
        return (y5) runnable;
    }

    /* renamed from: b */
    public final synchronized void m3052b(T t) {
        m3054d(this.f3016b.get(t), t);
    }

    /* renamed from: c */
    public final synchronized void m3053c(Object obj, T t) {
        if (obj == null) {
            return;
        }
        m3055e(obj, t);
        this.f3018d.submit(t);
    }

    /* renamed from: d */
    public final synchronized void m3054d(Object obj, T t) {
        List<T> m2769b;
        q4<Object, T> q4Var = this.f3015a;
        if (obj != null && (m2769b = q4Var.m2769b(obj, false)) != null) {
            m2769b.remove(t);
            if (m2769b.size() == 0) {
                q4Var.f2702a.remove(obj);
            }
        }
        this.f3016b.remove(t);
    }

    /* renamed from: e */
    public final synchronized void m3055e(Object obj, T t) {
        this.f3015a.m2770c(obj, t);
        this.f3016b.put(t, obj);
    }
}

package p000;

import java.util.TimerTask;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public abstract class x7 {

    /* renamed from: d */
    public static Runnable f3451d = new RunnableC0700a();

    /* renamed from: a */
    public final x7 f3452a;

    /* renamed from: b */
    public final boolean f3453b;

    /* renamed from: c */
    public final boolean f3454c;

    /* renamed from: x7$a */
    public static class RunnableC0700a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* renamed from: x7$b */
    public class C0701b extends FutureTask<Void> {

        /* renamed from: a */
        public final x7 f3455a;

        /* renamed from: b */
        public TimerTask f3456b;

        /* renamed from: c */
        public int f3457c;

        public C0701b(x7 x7Var, x7 x7Var2, Runnable runnable) {
            super(runnable, null);
            this.f3455a = x7Var2;
            this.f3457c = runnable == x7.f3451d ? 0 : 1;
        }

        /* renamed from: a */
        public final synchronized boolean m3492a() {
            return this.f3457c == 0;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
        public synchronized boolean cancel(boolean z) {
            super.cancel(z);
            if (this.f3456b != null) {
                this.f3456b.cancel();
            }
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public synchronized void run() {
            if (this.f3457c != 1) {
                super.run();
                return;
            }
            this.f3457c = 2;
            if (!this.f3455a.mo396m(this)) {
                this.f3455a.m3491o(this);
            }
            this.f3457c = 1;
        }
    }

    public x7(String str, x7 x7Var, boolean z) {
        this(str, x7Var, z, x7Var == null ? false : x7Var.f3454c);
    }

    public x7(String str, x7 x7Var, boolean z, boolean z2) {
        this.f3452a = x7Var;
        this.f3453b = z;
        this.f3454c = z2;
    }

    /* renamed from: k */
    public abstract void mo394k(Runnable runnable);

    /* renamed from: l */
    public abstract Future<Void> mo395l(Runnable runnable);

    /* renamed from: m */
    public abstract boolean mo396m(Runnable runnable);

    /* renamed from: n */
    public void mo397n(Runnable runnable) {
    }

    /* renamed from: o */
    public final boolean m3491o(Runnable runnable) {
        synchronized (this) {
            for (x7 x7Var = this.f3452a; x7Var != null; x7Var = x7Var.f3452a) {
                if (x7Var.mo396m(runnable)) {
                    return true;
                }
            }
            runnable.run();
            return true;
        }
    }

    /* renamed from: p */
    public abstract void mo3067p(Runnable runnable);
}

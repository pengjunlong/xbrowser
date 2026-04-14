package p000;

import java.util.concurrent.Future;
import p000.x7;

/* loaded from: classes.dex */
public class c6 extends t8 {

    /* renamed from: h */
    public static final ThreadLocal<c6> f300h = new ThreadLocal<>();

    /* renamed from: g */
    public Thread f301g;

    public c6(String str, x7 x7Var) {
        super(str, x7Var, false);
    }

    @Override // p000.t8, p000.x7
    /* renamed from: k */
    public final void mo394k(Runnable runnable) {
        synchronized (this) {
            if (this.f301g != Thread.currentThread()) {
                super.mo394k(runnable);
                return;
            }
            if (!(runnable instanceof x7.C0701b)) {
                runnable.run();
            } else if (this.f3452a != null) {
                this.f3452a.mo394k(runnable);
            }
        }
    }

    @Override // p000.t8, p000.x7
    /* renamed from: l */
    public final Future<Void> mo395l(Runnable runnable) {
        return super.mo395l(runnable);
    }

    @Override // p000.t8, p000.x7
    /* renamed from: m */
    public final boolean mo396m(Runnable runnable) {
        c6 c6Var;
        Thread thread;
        synchronized (this) {
            c6Var = f300h.get();
            f300h.set(this);
            thread = this.f301g;
            this.f301g = Thread.currentThread();
        }
        try {
            m3491o(runnable);
            synchronized (this) {
                this.f301g = thread;
                f300h.set(c6Var);
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                this.f301g = thread;
                f300h.set(c6Var);
                throw th;
            }
        }
    }

    @Override // p000.x7
    /* renamed from: n */
    public final void mo397n(Runnable runnable) {
        if (Thread.currentThread() == this.f301g) {
            runnable.run();
        }
    }
}

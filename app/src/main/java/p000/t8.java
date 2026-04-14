package p000;

import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import p000.x7;

/* loaded from: classes.dex */
public class t8 extends x7 {

    /* renamed from: e */
    public final Deque<x7.C0701b> f3029e;

    /* renamed from: f */
    public x7.C0701b f3030f;

    /* renamed from: t8$a */
    public class C0612a extends x7.C0701b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0612a(t8 t8Var, t8 t8Var2, x7 x7Var, Runnable runnable) {
            super(t8Var2, x7Var, runnable);
            t8Var2.getClass();
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            this.f3455a.mo3067p(this);
        }
    }

    public t8(String str, x7 x7Var, boolean z) {
        super(str, x7Var, z);
        this.f3029e = new LinkedList();
    }

    /* renamed from: a */
    private synchronized void m3066a() {
        if (this.f3453b) {
            while (this.f3029e.size() > 0) {
                x7.C0701b remove = this.f3029e.remove();
                if (!remove.isDone()) {
                    this.f3030f = remove;
                    if (!mo3068q(remove)) {
                        this.f3030f = null;
                        this.f3029e.addFirst(remove);
                        return;
                    }
                }
            }
        } else if (this.f3030f == null && this.f3029e.size() > 0) {
            x7.C0701b remove2 = this.f3029e.remove();
            if (!remove2.isDone()) {
                this.f3030f = remove2;
                if (!mo3068q(remove2)) {
                    this.f3030f = null;
                    this.f3029e.addFirst(remove2);
                }
            }
        }
    }

    @Override // p000.x7
    /* renamed from: k */
    public void mo394k(Runnable runnable) {
        x7.C0701b c0701b = new x7.C0701b(this, this, x7.f3451d);
        synchronized (this) {
            this.f3029e.add(c0701b);
            m3066a();
        }
        if (this.f3454c) {
            for (x7 x7Var = this.f3452a; x7Var != null; x7Var = x7Var.f3452a) {
                x7Var.mo397n(c0701b);
            }
        }
        while (!c0701b.isDone()) {
            try {
                c0701b.get();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
        if (!mo396m(runnable)) {
            m3491o(runnable);
        }
        mo3067p(c0701b);
    }

    @Override // p000.x7
    /* renamed from: l */
    public Future<Void> mo395l(Runnable runnable) {
        x7.C0701b c0612a = runnable instanceof x7.C0701b ? (x7.C0701b) runnable : new C0612a(this, this, this, runnable);
        synchronized (this) {
            this.f3029e.add(c0612a);
            m3066a();
        }
        return c0612a;
    }

    @Override // p000.x7
    /* renamed from: m */
    public boolean mo396m(Runnable runnable) {
        return false;
    }

    @Override // p000.x7
    /* renamed from: p */
    public final void mo3067p(Runnable runnable) {
        synchronized (this) {
            if (this.f3030f == runnable) {
                this.f3030f = null;
            }
        }
        m3066a();
    }

    /* renamed from: q */
    public boolean mo3068q(x7.C0701b c0701b) {
        x7 x7Var = this.f3452a;
        if (x7Var == null) {
            return true;
        }
        x7Var.mo395l(c0701b);
        return true;
    }
}

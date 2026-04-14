package p000;

import java.util.Timer;
import java.util.concurrent.Executor;
import p000.x7;

/* loaded from: classes.dex */
public final class u5 extends c7 {

    /* renamed from: g */
    public Executor f3130g;

    static {
        new Timer("ExecutorQueue Global Timer", true);
    }

    public u5(Executor executor, String str) {
        super(str);
        this.f3130g = executor;
    }

    @Override // p000.t8
    /* renamed from: q */
    public final synchronized boolean mo3068q(x7.C0701b c0701b) {
        boolean z;
        try {
            if (c0701b.m3492a()) {
                c0701b.run();
            } else {
                this.f3130g.execute(c0701b);
            }
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        return z;
    }
}

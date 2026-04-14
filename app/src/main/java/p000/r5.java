package p000;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class r5 implements ThreadFactory {

    /* renamed from: a */
    public final ThreadGroup f2779a;

    /* renamed from: b */
    public final int f2780b = 1;

    public r5(String str) {
        this.f2779a = new ThreadGroup(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f2779a, runnable);
        thread.setName(this.f2779a.getName() + ":" + thread.getId());
        thread.setPriority(this.f2780b);
        return thread;
    }
}

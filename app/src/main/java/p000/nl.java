package p000;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class nl {

    /* renamed from: a */
    public final CountDownLatch f2424a = new CountDownLatch(1);

    /* renamed from: b */
    public long f2425b = -1;

    /* renamed from: c */
    public long f2426c = -1;

    /* renamed from: a */
    public void m2404a() {
        if (this.f2426c == -1) {
            long j = this.f2425b;
            if (j != -1) {
                this.f2426c = j - 1;
                this.f2424a.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public void m2405b() {
        if (this.f2426c != -1 || this.f2425b == -1) {
            throw new IllegalStateException();
        }
        this.f2426c = System.nanoTime();
        this.f2424a.countDown();
    }

    /* renamed from: c */
    public void m2406c() {
        if (this.f2425b != -1) {
            throw new IllegalStateException();
        }
        this.f2425b = System.nanoTime();
    }
}

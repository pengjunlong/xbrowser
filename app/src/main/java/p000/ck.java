package p000;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.tj;

/* loaded from: classes.dex */
public final class ck {

    /* renamed from: c */
    public ExecutorService f393c;

    /* renamed from: a */
    public int f391a = 64;

    /* renamed from: b */
    public int f392b = 5;

    /* renamed from: d */
    public final Deque<tj.C0628c> f394d = new ArrayDeque();

    /* renamed from: e */
    public final Deque<tj.C0628c> f395e = new ArrayDeque();

    public ck() {
        new ArrayDeque();
    }

    /* renamed from: a */
    public synchronized void m534a(tj.C0628c c0628c) {
        if (this.f395e.size() >= this.f391a || m538e(c0628c) >= this.f392b) {
            this.f394d.add(c0628c);
        } else {
            this.f395e.add(c0628c);
            m536c().execute(c0628c);
        }
    }

    /* renamed from: b */
    public synchronized void m535b(tj.C0628c c0628c) {
        if (!this.f395e.remove(c0628c)) {
            throw new AssertionError("AsyncCall wasn't running!");
        }
        m537d();
    }

    /* renamed from: c */
    public synchronized ExecutorService m536c() {
        if (this.f393c == null) {
            this.f393c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), al.m139r("OkHttp Dispatcher", false));
        }
        return this.f393c;
    }

    /* renamed from: d */
    public final void m537d() {
        if (this.f395e.size() < this.f391a && !this.f394d.isEmpty()) {
            Iterator<tj.C0628c> it = this.f394d.iterator();
            while (it.hasNext()) {
                tj.C0628c next = it.next();
                if (m538e(next) < this.f392b) {
                    it.remove();
                    this.f395e.add(next);
                    m536c().execute(next);
                }
                if (this.f395e.size() >= this.f391a) {
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public final int m538e(tj.C0628c c0628c) {
        Iterator<tj.C0628c> it = this.f395e.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().m3142e().equals(c0628c.m3142e())) {
                i++;
            }
        }
        return i;
    }
}

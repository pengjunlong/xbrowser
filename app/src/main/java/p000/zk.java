package p000;

import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class zk {

    /* renamed from: a */
    public final Set<rk> f3881a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m3844a(rk rkVar) {
        this.f3881a.remove(rkVar);
    }

    /* renamed from: b */
    public synchronized void m3845b(rk rkVar) {
        this.f3881a.add(rkVar);
    }

    /* renamed from: c */
    public synchronized boolean m3846c(rk rkVar) {
        return this.f3881a.contains(rkVar);
    }
}

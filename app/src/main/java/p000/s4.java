package p000;

import java.lang.ref.WeakReference;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class s4<V> extends FutureTask<V> {

    /* renamed from: a */
    public final WeakReference<Runnable> f2936a;

    public s4(Runnable runnable, V v) {
        super(runnable, v);
        new WeakReference(null);
        this.f2936a = new WeakReference<>(runnable);
    }

    /* renamed from: a */
    public final Runnable m2976a() {
        return this.f2936a.get();
    }
}

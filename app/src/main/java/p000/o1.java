package p000;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class o1 {

    /* renamed from: a */
    public DataSetObservable f2461a = new DataSetObservable();

    /* renamed from: a */
    public abstract void mo2460a(ViewGroup viewGroup, int i, Object obj);

    /* renamed from: b */
    public void m2461b(View view) {
    }

    /* renamed from: c */
    public void m2462c(ViewGroup viewGroup) {
        m2461b(viewGroup);
    }

    /* renamed from: d */
    public abstract int mo2463d();

    /* renamed from: e */
    public int m2464e(Object obj) {
        return -1;
    }

    /* renamed from: f */
    public float m2465f(int i) {
        return 1.0f;
    }

    /* renamed from: g */
    public abstract Object mo2466g(ViewGroup viewGroup, int i);

    /* renamed from: h */
    public abstract boolean mo2467h(View view, Object obj);

    /* renamed from: i */
    public void m2468i() {
        this.f2461a.notifyChanged();
    }

    /* renamed from: j */
    public void m2469j(DataSetObserver dataSetObserver) {
        this.f2461a.registerObserver(dataSetObserver);
    }

    /* renamed from: k */
    public void m2470k(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: l */
    public Parcelable m2471l() {
        return null;
    }

    /* renamed from: m */
    public void m2472m(View view, int i, Object obj) {
    }

    /* renamed from: n */
    public void m2473n(ViewGroup viewGroup, int i, Object obj) {
        m2472m(viewGroup, i, obj);
    }

    /* renamed from: o */
    public void m2474o(View view) {
    }

    /* renamed from: p */
    public void m2475p(ViewGroup viewGroup) {
        m2474o(viewGroup);
    }

    /* renamed from: q */
    public void m2476q(DataSetObserver dataSetObserver) {
        this.f2461a.unregisterObserver(dataSetObserver);
    }
}

package p000;

import android.content.Context;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class ub<T> implements bc<T> {

    /* renamed from: a */
    public String f3165a;

    /* renamed from: b */
    public String f3166b;

    /* renamed from: c */
    public String f3167c;

    /* renamed from: d */
    public Context f3168d;

    /* renamed from: e */
    public SoftReference<ArrayList<T>> f3169e;

    /* renamed from: f */
    public ArrayList<T> f3170f;

    /* renamed from: g */
    public boolean f3171g;

    public ub() {
        this(false);
    }

    public ub(boolean z) {
        this.f3165a = null;
        this.f3166b = null;
        this.f3167c = null;
        this.f3168d = null;
        this.f3169e = null;
        this.f3170f = null;
        this.f3171g = false;
        this.f3171g = z;
    }

    @Override // p000.bc
    /* renamed from: a */
    public void mo308a(String str) {
        this.f3166b = str;
    }

    @Override // p000.bc
    /* renamed from: b */
    public String mo309b() {
        String str = this.f3165a;
        return str == null ? this.f3167c : str;
    }

    @Override // p000.bc
    /* renamed from: c */
    public String mo310c() {
        return this.f3166b;
    }

    @Override // p000.bc
    /* renamed from: d */
    public String mo311d() {
        String str = this.f3167c;
        return str == null ? getClass().getName() : str;
    }

    @Override // p000.bc
    /* renamed from: e */
    public int mo312e() {
        return 1;
    }

    @Override // p000.bc
    /* renamed from: f */
    public ArrayList<T> mo313f() {
        ArrayList<T> arrayList;
        if (this.f3171g) {
            return this.f3170f;
        }
        SoftReference<ArrayList<T>> softReference = this.f3169e;
        if (softReference == null || (arrayList = softReference.get()) == null) {
            return null;
        }
        return arrayList;
    }

    @Override // p000.bc
    /* renamed from: g */
    public boolean mo314g(Object obj, int i) {
        try {
            ArrayList<T> mo95j = mo95j(obj, i);
            if (mo95j == null) {
                return false;
            }
            if (this.f3171g) {
                this.f3170f = mo95j;
                return true;
            }
            this.f3169e = new SoftReference<>(mo95j);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000.bc
    /* renamed from: h */
    public void mo315h(Context context) {
        this.f3168d = context;
    }

    @Override // p000.bc
    /* renamed from: i */
    public void mo316i(String str) {
        this.f3165a = str;
    }

    /* renamed from: j */
    public abstract ArrayList<T> mo95j(Object obj, int i);

    /* renamed from: k */
    public Context m3179k() {
        return this.f3168d;
    }

    /* renamed from: l */
    public void m3180l(String str) {
        this.f3167c = str;
    }

    public String toString() {
        return ((("============= datasource ==============\n  dataSourceType:" + this.f3167c + "\n") + "  dataSourceName:" + this.f3165a + "\n") + "  url:" + this.f3166b + "\n") + "=============== end ================= \n";
    }
}

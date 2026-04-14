package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: m */
/* loaded from: classes.dex */
public abstract class AbstractC0450m<E> extends AbstractC0410k {

    /* renamed from: a */
    public final Activity f2192a;

    /* renamed from: b */
    public final Context f2193b;

    /* renamed from: c */
    public final Handler f2194c;

    /* renamed from: d */
    public final C0491o f2195d;

    /* renamed from: e */
    public z0<String, AbstractC0629u> f2196e;

    /* renamed from: f */
    public C0643v f2197f;

    /* renamed from: g */
    public boolean f2198g;

    /* renamed from: h */
    public boolean f2199h;

    public AbstractC0450m(Activity activity, Context context, Handler handler, int i) {
        this.f2195d = new C0491o();
        this.f2192a = activity;
        this.f2193b = context;
        this.f2194c = handler;
    }

    public AbstractC0450m(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, fragmentActivity.f93a, 0);
    }

    /* renamed from: c */
    public void m2197c() {
        C0643v c0643v = this.f2197f;
        if (c0643v == null) {
            return;
        }
        c0643v.m3250b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r1.f3219d == false) goto L7;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2198d() {
        if (this.f2199h) {
            return;
        }
        this.f2199h = true;
        C0643v c0643v = this.f2197f;
        if (c0643v == null) {
            if (!this.f2198g) {
                c0643v = m2205k("(root)", true, false);
                this.f2197f = c0643v;
                if (c0643v != null) {
                }
            }
            this.f2198g = true;
        }
        c0643v.m3254f();
        this.f2198g = true;
    }

    /* renamed from: e */
    public void m2199e(boolean z) {
        C0643v c0643v = this.f2197f;
        if (c0643v != null && this.f2199h) {
            this.f2199h = false;
            if (z) {
                c0643v.m3253e();
            } else {
                c0643v.m3255g();
            }
        }
    }

    /* renamed from: f */
    public void m2200f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mLoadersStarted=");
        printWriter.println(this.f2199h);
        if (this.f2197f != null) {
            printWriter.print(str);
            printWriter.print("Loader Manager ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this.f2197f)));
            printWriter.println(":");
            this.f2197f.m3256h(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: g */
    public Activity m2201g() {
        return this.f2192a;
    }

    /* renamed from: h */
    public Context m2202h() {
        return this.f2193b;
    }

    /* renamed from: i */
    public C0491o m2203i() {
        return this.f2195d;
    }

    /* renamed from: j */
    public Handler m2204j() {
        return this.f2194c;
    }

    /* renamed from: k */
    public C0643v m2205k(String str, boolean z, boolean z2) {
        if (this.f2196e == null) {
            this.f2196e = new z0<>();
        }
        C0643v c0643v = (C0643v) this.f2196e.get(str);
        if (c0643v != null) {
            c0643v.m3259k(this);
            return c0643v;
        }
        if (!z2) {
            return c0643v;
        }
        C0643v c0643v2 = new C0643v(str, this, z);
        this.f2196e.put(str, c0643v2);
        return c0643v2;
    }

    /* renamed from: l */
    public void m2206l(String str) {
        C0643v c0643v;
        z0<String, AbstractC0629u> z0Var = this.f2196e;
        if (z0Var == null || (c0643v = (C0643v) z0Var.get(str)) == null || c0643v.f3220e) {
            return;
        }
        c0643v.m3250b();
        this.f2196e.remove(str);
    }

    /* renamed from: m */
    public abstract void mo168m(ComponentCallbacksC0395j componentCallbacksC0395j);

    /* renamed from: n */
    public abstract void mo169n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: o */
    public abstract LayoutInflater mo170o();

    /* renamed from: p */
    public abstract int mo171p();

    /* renamed from: q */
    public abstract boolean mo172q();

    /* renamed from: r */
    public abstract boolean mo173r(ComponentCallbacksC0395j componentCallbacksC0395j);

    /* renamed from: s */
    public abstract void mo174s();

    /* renamed from: t */
    public void m2207t() {
        z0<String, AbstractC0629u> z0Var = this.f2196e;
        if (z0Var != null) {
            int size = z0Var.size();
            C0643v[] c0643vArr = new C0643v[size];
            for (int i = size - 1; i >= 0; i--) {
                c0643vArr[i] = (C0643v) this.f2196e.m3660k(i);
            }
            for (int i2 = 0; i2 < size; i2++) {
                C0643v c0643v = c0643vArr[i2];
                c0643v.m3257i();
                c0643v.m3252d();
            }
        }
    }

    /* renamed from: u */
    public void m2208u(z0<String, AbstractC0629u> z0Var) {
        this.f2196e = z0Var;
    }

    /* renamed from: v */
    public z0<String, AbstractC0629u> m2209v() {
        z0<String, AbstractC0629u> z0Var = this.f2196e;
        int i = 0;
        if (z0Var != null) {
            int size = z0Var.size();
            C0643v[] c0643vArr = new C0643v[size];
            for (int i2 = size - 1; i2 >= 0; i2--) {
                c0643vArr[i2] = (C0643v) this.f2196e.m3660k(i2);
            }
            int i3 = 0;
            while (i < size) {
                C0643v c0643v = c0643vArr[i];
                if (c0643v.f3220e) {
                    i3 = 1;
                } else {
                    c0643v.m3250b();
                    this.f2196e.remove(c0643v.f3218c);
                }
                i++;
            }
            i = i3;
        }
        if (i != 0) {
            return this.f2196e;
        }
        return null;
    }
}

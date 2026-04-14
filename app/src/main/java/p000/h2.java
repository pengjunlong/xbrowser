package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;

/* loaded from: classes.dex */
public class h2 {

    /* renamed from: b */
    public static final InterfaceC0356c f1577b;

    /* renamed from: a */
    public Object f1578a;

    /* renamed from: h2$a */
    public static class C0354a implements InterfaceC0356c {
        @Override // p000.h2.InterfaceC0356c
        /* renamed from: a */
        public boolean mo1431a(Object obj, float f) {
            return false;
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: b */
        public Object mo1432b(Context context) {
            return null;
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: c */
        public boolean mo1433c(Object obj, Canvas canvas) {
            return false;
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: d */
        public boolean mo1434d(Object obj) {
            return false;
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: e */
        public boolean mo1435e(Object obj) {
            return true;
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: f */
        public void mo1436f(Object obj) {
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: g */
        public void mo1437g(Object obj, int i, int i2) {
        }
    }

    /* renamed from: h2$b */
    public static class C0355b implements InterfaceC0356c {
        @Override // p000.h2.InterfaceC0356c
        /* renamed from: a */
        public boolean mo1431a(Object obj, float f) {
            return i2.m1585e(obj, f);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: b */
        public Object mo1432b(Context context) {
            return i2.m1584d(context);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: c */
        public boolean mo1433c(Object obj, Canvas canvas) {
            return i2.m1581a(obj, canvas);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: d */
        public boolean mo1434d(Object obj) {
            return i2.m1586f(obj);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: e */
        public boolean mo1435e(Object obj) {
            return i2.m1583c(obj);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: f */
        public void mo1436f(Object obj) {
            i2.m1582b(obj);
        }

        @Override // p000.h2.InterfaceC0356c
        /* renamed from: g */
        public void mo1437g(Object obj, int i, int i2) {
            i2.m1587g(obj, i, i2);
        }
    }

    /* renamed from: h2$c */
    public interface InterfaceC0356c {
        /* renamed from: a */
        boolean mo1431a(Object obj, float f);

        /* renamed from: b */
        Object mo1432b(Context context);

        /* renamed from: c */
        boolean mo1433c(Object obj, Canvas canvas);

        /* renamed from: d */
        boolean mo1434d(Object obj);

        /* renamed from: e */
        boolean mo1435e(Object obj);

        /* renamed from: f */
        void mo1436f(Object obj);

        /* renamed from: g */
        void mo1437g(Object obj, int i, int i2);
    }

    /* renamed from: h2$d */
    public static class C0357d extends C0355b {
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f1577b = i >= 21 ? new C0357d() : i >= 14 ? new C0355b() : new C0354a();
    }

    public h2(Context context) {
        this.f1578a = f1577b.mo1432b(context);
    }

    /* renamed from: a */
    public boolean m1425a(Canvas canvas) {
        return f1577b.mo1433c(this.f1578a, canvas);
    }

    /* renamed from: b */
    public void m1426b() {
        f1577b.mo1436f(this.f1578a);
    }

    /* renamed from: c */
    public boolean m1427c() {
        return f1577b.mo1435e(this.f1578a);
    }

    /* renamed from: d */
    public boolean m1428d(float f) {
        return f1577b.mo1431a(this.f1578a, f);
    }

    /* renamed from: e */
    public boolean m1429e() {
        return f1577b.mo1434d(this.f1578a);
    }

    /* renamed from: f */
    public void m1430f(int i, int i2) {
        f1577b.mo1437g(this.f1578a, i, i2);
    }
}

package p000;

import android.os.Build;
import android.view.LayoutInflater;

/* loaded from: classes.dex */
public class h1 {

    /* renamed from: a */
    public static final InterfaceC0350a f1576a;

    /* renamed from: h1$a */
    public interface InterfaceC0350a {
        /* renamed from: a */
        void mo1424a(LayoutInflater layoutInflater, l1 l1Var);
    }

    /* renamed from: h1$b */
    public static class C0351b implements InterfaceC0350a {
        @Override // p000.h1.InterfaceC0350a
        /* renamed from: a */
        public void mo1424a(LayoutInflater layoutInflater, l1 l1Var) {
            i1.m1580a(layoutInflater, l1Var);
        }
    }

    /* renamed from: h1$c */
    public static class C0352c extends C0351b {
        @Override // p000.h1.C0351b, p000.h1.InterfaceC0350a
        /* renamed from: a */
        public void mo1424a(LayoutInflater layoutInflater, l1 l1Var) {
            j1.m1785b(layoutInflater, l1Var);
        }
    }

    /* renamed from: h1$d */
    public static class C0353d extends C0352c {
        @Override // p000.h1.C0352c, p000.h1.C0351b, p000.h1.InterfaceC0350a
        /* renamed from: a */
        public void mo1424a(LayoutInflater layoutInflater, l1 l1Var) {
            k1.m1860a(layoutInflater, l1Var);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f1576a = i >= 21 ? new C0353d() : i >= 11 ? new C0352c() : new C0351b();
    }

    /* renamed from: a */
    public static void m1423a(LayoutInflater layoutInflater, l1 l1Var) {
        f1576a.mo1424a(layoutInflater, l1Var);
    }
}

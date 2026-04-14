package p000;

import android.graphics.Paint;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class s1 {

    /* renamed from: a */
    public static final InterfaceC0581k f2893a;

    /* renamed from: s1$a */
    public static class C0571a implements InterfaceC0581k {
        @Override // p000.s1.InterfaceC0581k
        /* renamed from: a */
        public void mo2950a(View view, b1 b1Var) {
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: b */
        public int mo2951b(View view) {
            return 2;
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: c */
        public void mo2952c(View view) {
            view.invalidate();
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: d */
        public int mo2953d(View view) {
            return 0;
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: e */
        public boolean mo2954e(View view) {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.s1.InterfaceC0581k
        /* renamed from: f */
        public boolean mo2955f(View view, int i) {
            return (view instanceof p1) && m2961l((p1) view, i);
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: g */
        public void mo2956g(View view, Runnable runnable) {
            view.postDelayed(runnable, mo2962m());
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: h */
        public int mo2957h(View view) {
            return 0;
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: i */
        public void mo2958i(View view, int i) {
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: j */
        public void mo2959j(View view, boolean z) {
        }

        @Override // p000.s1.InterfaceC0581k
        /* renamed from: k */
        public void mo2960k(View view, int i, Paint paint) {
        }

        /* renamed from: l */
        public final boolean m2961l(p1 p1Var, int i) {
            int m2604a = p1Var.m2604a();
            int m2605b = p1Var.m2605b() - p1Var.m2606c();
            if (m2605b == 0) {
                return false;
            }
            return i < 0 ? m2604a > 0 : m2604a < m2605b - 1;
        }

        /* renamed from: m */
        public long mo2962m() {
            return 10L;
        }
    }

    /* renamed from: s1$b */
    public static class C0572b extends C0571a {
    }

    /* renamed from: s1$c */
    public static class C0573c extends C0572b {
        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: b */
        public int mo2951b(View view) {
            return t1.m3050a(view);
        }
    }

    /* renamed from: s1$d */
    public static class C0574d extends C0573c {
        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: h */
        public int mo2957h(View view) {
            return u1.m3165b(view);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: j */
        public void mo2959j(View view, boolean z) {
            u1.m3167d(view, z);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: k */
        public void mo2960k(View view, int i, Paint paint) {
            u1.m3166c(view, i, paint);
        }

        @Override // p000.s1.C0571a
        /* renamed from: m */
        public long mo2962m() {
            return u1.m3164a();
        }
    }

    /* renamed from: s1$e */
    public static class C0575e extends C0574d {
        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: a */
        public void mo2950a(View view, b1 b1Var) {
            v1.m3273b(view, b1Var == null ? null : b1Var.m256c());
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: f */
        public boolean mo2955f(View view, int i) {
            return v1.m3272a(view, i);
        }
    }

    /* renamed from: s1$f */
    public static class C0576f extends C0575e {
        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: c */
        public void mo2952c(View view) {
            w1.m3360c(view);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: d */
        public int mo2953d(View view) {
            return w1.m3358a(view);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: e */
        public boolean mo2954e(View view) {
            return w1.m3359b(view);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: g */
        public void mo2956g(View view, Runnable runnable) {
            w1.m3361d(view, runnable);
        }

        @Override // p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: i */
        public void mo2958i(View view, int i) {
            if (i == 4) {
                i = 2;
            }
            w1.m3362e(view, i);
        }
    }

    /* renamed from: s1$g */
    public static class C0577g extends C0576f {
    }

    /* renamed from: s1$h */
    public static class C0578h extends C0577g {
    }

    /* renamed from: s1$i */
    public static class C0579i extends C0578h {
        @Override // p000.s1.C0576f, p000.s1.C0571a, p000.s1.InterfaceC0581k
        /* renamed from: i */
        public void mo2958i(View view, int i) {
            w1.m3362e(view, i);
        }
    }

    /* renamed from: s1$j */
    public static class C0580j extends C0579i {
    }

    /* renamed from: s1$k */
    public interface InterfaceC0581k {
        /* renamed from: a */
        void mo2950a(View view, b1 b1Var);

        /* renamed from: b */
        int mo2951b(View view);

        /* renamed from: c */
        void mo2952c(View view);

        /* renamed from: d */
        int mo2953d(View view);

        /* renamed from: e */
        boolean mo2954e(View view);

        /* renamed from: f */
        boolean mo2955f(View view, int i);

        /* renamed from: g */
        void mo2956g(View view, Runnable runnable);

        /* renamed from: h */
        int mo2957h(View view);

        /* renamed from: i */
        void mo2958i(View view, int i);

        /* renamed from: j */
        void mo2959j(View view, boolean z);

        /* renamed from: k */
        void mo2960k(View view, int i, Paint paint);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f2893a = i >= 21 ? new C0580j() : i >= 19 ? new C0579i() : i >= 17 ? new C0577g() : i >= 16 ? new C0576f() : i >= 14 ? new C0575e() : i >= 11 ? new C0574d() : i >= 9 ? new C0573c() : i >= 7 ? new C0572b() : new C0571a();
    }

    /* renamed from: a */
    public static boolean m2939a(View view, int i) {
        return f2893a.mo2955f(view, i);
    }

    /* renamed from: b */
    public static int m2940b(View view) {
        return f2893a.mo2953d(view);
    }

    /* renamed from: c */
    public static int m2941c(View view) {
        return f2893a.mo2957h(view);
    }

    /* renamed from: d */
    public static int m2942d(View view) {
        return f2893a.mo2951b(view);
    }

    /* renamed from: e */
    public static boolean m2943e(View view) {
        return f2893a.mo2954e(view);
    }

    /* renamed from: f */
    public static void m2944f(View view) {
        f2893a.mo2952c(view);
    }

    /* renamed from: g */
    public static void m2945g(View view, Runnable runnable) {
        f2893a.mo2956g(view, runnable);
    }

    /* renamed from: h */
    public static void m2946h(View view, b1 b1Var) {
        f2893a.mo2950a(view, b1Var);
    }

    /* renamed from: i */
    public static void m2947i(View view, int i) {
        f2893a.mo2958i(view, i);
    }

    /* renamed from: j */
    public static void m2948j(View view, int i, Paint paint) {
        f2893a.mo2960k(view, i, paint);
    }

    /* renamed from: k */
    public static void m2949k(View view, boolean z) {
        f2893a.mo2959j(view, z);
    }
}

package p000;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import p000.c1;
import p000.d1;

/* loaded from: classes.dex */
public class b1 {

    /* renamed from: b */
    public static final InterfaceC0044b f183b;

    /* renamed from: c */
    public static final Object f184c;

    /* renamed from: a */
    public final Object f185a = f183b.mo261a(this);

    /* renamed from: b1$a */
    public static class C0043a extends C0046d {

        /* renamed from: b1$a$a */
        public class a implements c1.InterfaceC0060b {

            /* renamed from: a */
            public final /* synthetic */ b1 f186a;

            public a(C0043a c0043a, b1 b1Var) {
                this.f186a = b1Var;
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: a */
            public boolean mo270a(View view, AccessibilityEvent accessibilityEvent) {
                return this.f186a.m254a(view, accessibilityEvent);
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: b */
            public void mo271b(View view, Object obj) {
                this.f186a.mo241e(view, new z1(obj));
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: c */
            public void mo272c(View view, AccessibilityEvent accessibilityEvent) {
                this.f186a.m257f(view, accessibilityEvent);
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: d */
            public void mo273d(View view, AccessibilityEvent accessibilityEvent) {
                this.f186a.m260j(view, accessibilityEvent);
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: e */
            public void mo274e(View view, AccessibilityEvent accessibilityEvent) {
                this.f186a.mo240d(view, accessibilityEvent);
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: f */
            public boolean mo275f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                return this.f186a.m258g(viewGroup, view, accessibilityEvent);
            }

            @Override // p000.c1.InterfaceC0060b
            /* renamed from: g */
            public void mo276g(View view, int i) {
                this.f186a.m259i(view, i);
            }
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: a */
        public Object mo261a(b1 b1Var) {
            return c1.m379b(new a(this, b1Var));
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: b */
        public Object mo262b() {
            return c1.m380c();
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: d */
        public void mo263d(Object obj, View view, z1 z1Var) {
            c1.m382e(obj, view, z1Var.m3668h());
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: e */
        public void mo264e(Object obj, View view, AccessibilityEvent accessibilityEvent) {
            c1.m383f(obj, view, accessibilityEvent);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: f */
        public boolean mo265f(Object obj, View view, AccessibilityEvent accessibilityEvent) {
            return c1.m378a(obj, view, accessibilityEvent);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: g */
        public void mo266g(Object obj, View view, AccessibilityEvent accessibilityEvent) {
            c1.m386i(obj, view, accessibilityEvent);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: i */
        public void mo267i(Object obj, View view, AccessibilityEvent accessibilityEvent) {
            c1.m381d(obj, view, accessibilityEvent);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: j */
        public void mo268j(Object obj, View view, int i) {
            c1.m385h(obj, view, i);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: k */
        public boolean mo269k(Object obj, ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return c1.m384g(obj, viewGroup, view, accessibilityEvent);
        }
    }

    /* renamed from: b1$b */
    public interface InterfaceC0044b {
        /* renamed from: a */
        Object mo261a(b1 b1Var);

        /* renamed from: b */
        Object mo262b();

        /* renamed from: c */
        boolean mo277c(Object obj, View view, int i, Bundle bundle);

        /* renamed from: d */
        void mo263d(Object obj, View view, z1 z1Var);

        /* renamed from: e */
        void mo264e(Object obj, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: f */
        boolean mo265f(Object obj, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: g */
        void mo266g(Object obj, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: h */
        c2 mo278h(Object obj, View view);

        /* renamed from: i */
        void mo267i(Object obj, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: j */
        void mo268j(Object obj, View view, int i);

        /* renamed from: k */
        boolean mo269k(Object obj, ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent);
    }

    /* renamed from: b1$c */
    public static class C0045c extends C0043a {

        /* renamed from: b1$c$a */
        public class a implements d1.InterfaceC0221b {

            /* renamed from: a */
            public final /* synthetic */ b1 f187a;

            public a(C0045c c0045c, b1 b1Var) {
                this.f187a = b1Var;
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: a */
            public boolean mo279a(View view, AccessibilityEvent accessibilityEvent) {
                return this.f187a.m254a(view, accessibilityEvent);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: b */
            public void mo280b(View view, Object obj) {
                this.f187a.mo241e(view, new z1(obj));
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: c */
            public void mo281c(View view, AccessibilityEvent accessibilityEvent) {
                this.f187a.m257f(view, accessibilityEvent);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: d */
            public void mo282d(View view, AccessibilityEvent accessibilityEvent) {
                this.f187a.m260j(view, accessibilityEvent);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: e */
            public void mo283e(View view, AccessibilityEvent accessibilityEvent) {
                this.f187a.mo240d(view, accessibilityEvent);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: f */
            public boolean mo284f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                return this.f187a.m258g(viewGroup, view, accessibilityEvent);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: g */
            public void mo285g(View view, int i) {
                this.f187a.m259i(view, i);
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: h */
            public Object mo286h(View view) {
                c2 m255b = this.f187a.m255b(view);
                if (m255b != null) {
                    return m255b.m387a();
                }
                return null;
            }

            @Override // p000.d1.InterfaceC0221b
            /* renamed from: i */
            public boolean mo287i(View view, int i, Bundle bundle) {
                return this.f187a.mo242h(view, i, bundle);
            }
        }

        @Override // p000.b1.C0043a, p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: a */
        public Object mo261a(b1 b1Var) {
            return d1.m904b(new a(this, b1Var));
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: c */
        public boolean mo277c(Object obj, View view, int i, Bundle bundle) {
            return d1.m905c(obj, view, i, bundle);
        }

        @Override // p000.b1.C0046d, p000.b1.InterfaceC0044b
        /* renamed from: h */
        public c2 mo278h(Object obj, View view) {
            Object m903a = d1.m903a(obj, view);
            if (m903a != null) {
                return new c2(m903a);
            }
            return null;
        }
    }

    /* renamed from: b1$d */
    public static class C0046d implements InterfaceC0044b {
        @Override // p000.b1.InterfaceC0044b
        /* renamed from: a */
        public Object mo261a(b1 b1Var) {
            return null;
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: b */
        public Object mo262b() {
            return null;
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: c */
        public boolean mo277c(Object obj, View view, int i, Bundle bundle) {
            return false;
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: d */
        public void mo263d(Object obj, View view, z1 z1Var) {
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: e */
        public void mo264e(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: f */
        public boolean mo265f(Object obj, View view, AccessibilityEvent accessibilityEvent) {
            return false;
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: g */
        public void mo266g(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: h */
        public c2 mo278h(Object obj, View view) {
            return null;
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: i */
        public void mo267i(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: j */
        public void mo268j(Object obj, View view, int i) {
        }

        @Override // p000.b1.InterfaceC0044b
        /* renamed from: k */
        public boolean mo269k(Object obj, ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return true;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f183b = i >= 16 ? new C0045c() : i >= 14 ? new C0043a() : new C0046d();
        f184c = f183b.mo262b();
    }

    /* renamed from: a */
    public boolean m254a(View view, AccessibilityEvent accessibilityEvent) {
        return f183b.mo265f(f184c, view, accessibilityEvent);
    }

    /* renamed from: b */
    public c2 m255b(View view) {
        return f183b.mo278h(f184c, view);
    }

    /* renamed from: c */
    public Object m256c() {
        return this.f185a;
    }

    /* renamed from: d */
    public void mo240d(View view, AccessibilityEvent accessibilityEvent) {
        f183b.mo267i(f184c, view, accessibilityEvent);
    }

    /* renamed from: e */
    public void mo241e(View view, z1 z1Var) {
        f183b.mo263d(f184c, view, z1Var);
    }

    /* renamed from: f */
    public void m257f(View view, AccessibilityEvent accessibilityEvent) {
        f183b.mo264e(f184c, view, accessibilityEvent);
    }

    /* renamed from: g */
    public boolean m258g(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return f183b.mo269k(f184c, viewGroup, view, accessibilityEvent);
    }

    /* renamed from: h */
    public boolean mo242h(View view, int i, Bundle bundle) {
        return f183b.mo277c(f184c, view, i, bundle);
    }

    /* renamed from: i */
    public void m259i(View view, int i) {
        f183b.mo268j(f184c, view, i);
    }

    /* renamed from: j */
    public void m260j(View view, AccessibilityEvent accessibilityEvent) {
        f183b.mo266g(f184c, view, accessibilityEvent);
    }
}

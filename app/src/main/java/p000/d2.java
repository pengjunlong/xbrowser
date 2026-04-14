package p000;

import android.os.Build;

/* loaded from: classes.dex */
public class d2 {

    /* renamed from: b */
    public static final InterfaceC0224c f915b;

    /* renamed from: a */
    public final Object f916a;

    /* renamed from: d2$a */
    public static class C0222a extends C0226e {
        @Override // p000.d2.C0226e, p000.d2.InterfaceC0224c
        /* renamed from: a */
        public void mo911a(Object obj, boolean z) {
            e2.m1036d(obj, z);
        }

        @Override // p000.d2.C0226e, p000.d2.InterfaceC0224c
        /* renamed from: b */
        public void mo912b(Object obj, int i) {
            e2.m1034b(obj, i);
        }

        @Override // p000.d2.C0226e, p000.d2.InterfaceC0224c
        /* renamed from: c */
        public void mo913c(Object obj, int i) {
            e2.m1035c(obj, i);
        }

        @Override // p000.d2.C0226e, p000.d2.InterfaceC0224c
        /* renamed from: d */
        public void mo914d(Object obj, int i) {
            e2.m1037e(obj, i);
        }

        @Override // p000.d2.C0226e, p000.d2.InterfaceC0224c
        /* renamed from: e */
        public Object mo915e() {
            return e2.m1033a();
        }
    }

    /* renamed from: d2$b */
    public static class C0223b extends C0222a {
    }

    /* renamed from: d2$c */
    public interface InterfaceC0224c {
        /* renamed from: a */
        void mo911a(Object obj, boolean z);

        /* renamed from: b */
        void mo912b(Object obj, int i);

        /* renamed from: c */
        void mo913c(Object obj, int i);

        /* renamed from: d */
        void mo914d(Object obj, int i);

        /* renamed from: e */
        Object mo915e();
    }

    /* renamed from: d2$d */
    public static class C0225d extends C0223b {
    }

    /* renamed from: d2$e */
    public static class C0226e implements InterfaceC0224c {
        @Override // p000.d2.InterfaceC0224c
        /* renamed from: a */
        public void mo911a(Object obj, boolean z) {
        }

        @Override // p000.d2.InterfaceC0224c
        /* renamed from: b */
        public void mo912b(Object obj, int i) {
        }

        @Override // p000.d2.InterfaceC0224c
        /* renamed from: c */
        public void mo913c(Object obj, int i) {
        }

        @Override // p000.d2.InterfaceC0224c
        /* renamed from: d */
        public void mo914d(Object obj, int i) {
        }

        @Override // p000.d2.InterfaceC0224c
        /* renamed from: e */
        public Object mo915e() {
            return null;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f915b = i >= 16 ? new C0225d() : i >= 15 ? new C0223b() : i >= 14 ? new C0222a() : new C0226e();
    }

    public d2(Object obj) {
        this.f916a = obj;
    }

    /* renamed from: a */
    public static d2 m906a() {
        return new d2(f915b.mo915e());
    }

    /* renamed from: b */
    public void m907b(int i) {
        f915b.mo912b(this.f916a, i);
    }

    /* renamed from: c */
    public void m908c(int i) {
        f915b.mo913c(this.f916a, i);
    }

    /* renamed from: d */
    public void m909d(boolean z) {
        f915b.mo911a(this.f916a, z);
    }

    /* renamed from: e */
    public void m910e(int i) {
        f915b.mo914d(this.f916a, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d2.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f916a;
        Object obj3 = ((d2) obj).f916a;
        if (obj2 == null) {
            if (obj3 != null) {
                return false;
            }
        } else if (!obj2.equals(obj3)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f916a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}

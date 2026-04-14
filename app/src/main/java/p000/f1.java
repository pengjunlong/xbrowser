package p000;

import android.os.Build;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public class f1 {

    /* renamed from: a */
    public static final InterfaceC0300d f1265a;

    /* renamed from: f1$a */
    public static class C0297a implements InterfaceC0300d {
        /* renamed from: c */
        public static int m1146c(int i, int i2, int i3, int i4, int i5) {
            int i6;
            boolean z = (i2 & i3) != 0;
            int i7 = i4 | i5;
            boolean z2 = (i2 & i7) != 0;
            if (z) {
                if (z2) {
                    throw new IllegalArgumentException("bad arguments");
                }
                i6 = i7 ^ (-1);
            } else {
                if (!z2) {
                    return i;
                }
                i6 = i3 ^ (-1);
            }
            return i & i6;
        }

        @Override // p000.f1.InterfaceC0300d
        /* renamed from: a */
        public boolean mo1147a(int i) {
            return (mo1149d(i) & 247) == 0;
        }

        @Override // p000.f1.InterfaceC0300d
        /* renamed from: b */
        public boolean mo1148b(int i, int i2) {
            return m1146c(m1146c(mo1149d(i) & 247, i2, 1, 64, 128), i2, 2, 16, 32) == i2;
        }

        /* renamed from: d */
        public int mo1149d(int i) {
            if ((i & 192) != 0) {
                i |= 1;
            }
            if ((i & 48) != 0) {
                i |= 2;
            }
            return i & 247;
        }
    }

    /* renamed from: f1$b */
    public static class C0298b extends C0297a {
    }

    /* renamed from: f1$c */
    public static class C0299c extends C0298b {
        @Override // p000.f1.C0297a, p000.f1.InterfaceC0300d
        /* renamed from: a */
        public boolean mo1147a(int i) {
            return g1.m1248b(i);
        }

        @Override // p000.f1.C0297a, p000.f1.InterfaceC0300d
        /* renamed from: b */
        public boolean mo1148b(int i, int i2) {
            return g1.m1247a(i, i2);
        }

        @Override // p000.f1.C0297a
        /* renamed from: d */
        public int mo1149d(int i) {
            return g1.m1249c(i);
        }
    }

    /* renamed from: f1$d */
    public interface InterfaceC0300d {
        /* renamed from: a */
        boolean mo1147a(int i);

        /* renamed from: b */
        boolean mo1148b(int i, int i2);
    }

    static {
        f1265a = Build.VERSION.SDK_INT >= 11 ? new C0299c() : new C0297a();
    }

    /* renamed from: a */
    public static boolean m1144a(KeyEvent keyEvent, int i) {
        return f1265a.mo1148b(keyEvent.getMetaState(), i);
    }

    /* renamed from: b */
    public static boolean m1145b(KeyEvent keyEvent) {
        return f1265a.mo1147a(keyEvent.getMetaState());
    }
}

package p000;

import android.os.Build;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class x1 {

    /* renamed from: a */
    public static final InterfaceC0696e f3427a;

    /* renamed from: x1$a */
    public static class C0692a implements InterfaceC0696e {
        @Override // p000.x1.InterfaceC0696e
        /* renamed from: a */
        public int mo3486a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledTouchSlop();
        }
    }

    /* renamed from: x1$b */
    public static class C0693b extends C0692a {
        @Override // p000.x1.C0692a, p000.x1.InterfaceC0696e
        /* renamed from: a */
        public int mo3486a(ViewConfiguration viewConfiguration) {
            return y1.m3581a(viewConfiguration);
        }
    }

    /* renamed from: x1$c */
    public static class C0694c extends C0693b {
    }

    /* renamed from: x1$d */
    public static class C0695d extends C0694c {
    }

    /* renamed from: x1$e */
    public interface InterfaceC0696e {
        /* renamed from: a */
        int mo3486a(ViewConfiguration viewConfiguration);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f3427a = i >= 14 ? new C0695d() : i >= 11 ? new C0694c() : i >= 8 ? new C0693b() : new C0692a();
    }

    /* renamed from: a */
    public static int m3485a(ViewConfiguration viewConfiguration) {
        return f3427a.mo3486a(viewConfiguration);
    }
}

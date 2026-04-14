package p000;

import android.os.Build;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public class m1 {

    /* renamed from: a */
    public static final InterfaceC0455e f2200a;

    /* renamed from: m1$a */
    public static class C0451a implements InterfaceC0455e {
        @Override // p000.m1.InterfaceC0455e
        /* renamed from: a */
        public int mo2219a(MotionEvent motionEvent, int i) {
            if (i == 0) {
                return 0;
            }
            throw new IndexOutOfBoundsException("Pre-Eclair does not support multiple pointers");
        }

        @Override // p000.m1.InterfaceC0455e
        /* renamed from: b */
        public int mo2220b(MotionEvent motionEvent) {
            return 1;
        }

        @Override // p000.m1.InterfaceC0455e
        /* renamed from: c */
        public float mo2221c(MotionEvent motionEvent, int i) {
            if (i == 0) {
                return motionEvent.getY();
            }
            throw new IndexOutOfBoundsException("Pre-Eclair does not support multiple pointers");
        }

        @Override // p000.m1.InterfaceC0455e
        /* renamed from: d */
        public float mo2222d(MotionEvent motionEvent, int i) {
            if (i == 0) {
                return motionEvent.getX();
            }
            throw new IndexOutOfBoundsException("Pre-Eclair does not support multiple pointers");
        }

        @Override // p000.m1.InterfaceC0455e
        /* renamed from: e */
        public int mo2223e(MotionEvent motionEvent, int i) {
            return i == 0 ? 0 : -1;
        }
    }

    /* renamed from: m1$b */
    public static class C0452b extends C0451a {
        @Override // p000.m1.C0451a, p000.m1.InterfaceC0455e
        /* renamed from: a */
        public int mo2219a(MotionEvent motionEvent, int i) {
            return n1.m2280c(motionEvent, i);
        }

        @Override // p000.m1.C0451a, p000.m1.InterfaceC0455e
        /* renamed from: b */
        public int mo2220b(MotionEvent motionEvent) {
            return n1.m2279b(motionEvent);
        }

        @Override // p000.m1.C0451a, p000.m1.InterfaceC0455e
        /* renamed from: c */
        public float mo2221c(MotionEvent motionEvent, int i) {
            return n1.m2282e(motionEvent, i);
        }

        @Override // p000.m1.C0451a, p000.m1.InterfaceC0455e
        /* renamed from: d */
        public float mo2222d(MotionEvent motionEvent, int i) {
            return n1.m2281d(motionEvent, i);
        }

        @Override // p000.m1.C0451a, p000.m1.InterfaceC0455e
        /* renamed from: e */
        public int mo2223e(MotionEvent motionEvent, int i) {
            return n1.m2278a(motionEvent, i);
        }
    }

    /* renamed from: m1$c */
    public static class C0453c extends C0452b {
    }

    /* renamed from: m1$d */
    public static class C0454d extends C0453c {
    }

    /* renamed from: m1$e */
    public interface InterfaceC0455e {
        /* renamed from: a */
        int mo2219a(MotionEvent motionEvent, int i);

        /* renamed from: b */
        int mo2220b(MotionEvent motionEvent);

        /* renamed from: c */
        float mo2221c(MotionEvent motionEvent, int i);

        /* renamed from: d */
        float mo2222d(MotionEvent motionEvent, int i);

        /* renamed from: e */
        int mo2223e(MotionEvent motionEvent, int i);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f2200a = i >= 12 ? new C0454d() : i >= 9 ? new C0453c() : i >= 5 ? new C0452b() : new C0451a();
    }

    /* renamed from: a */
    public static int m2213a(MotionEvent motionEvent, int i) {
        return f2200a.mo2223e(motionEvent, i);
    }

    /* renamed from: b */
    public static int m2214b(MotionEvent motionEvent) {
        return (motionEvent.getAction() & 65280) >> 8;
    }

    /* renamed from: c */
    public static int m2215c(MotionEvent motionEvent) {
        return f2200a.mo2220b(motionEvent);
    }

    /* renamed from: d */
    public static int m2216d(MotionEvent motionEvent, int i) {
        return f2200a.mo2219a(motionEvent, i);
    }

    /* renamed from: e */
    public static float m2217e(MotionEvent motionEvent, int i) {
        return f2200a.mo2222d(motionEvent, i);
    }

    /* renamed from: f */
    public static float m2218f(MotionEvent motionEvent, int i) {
        return f2200a.mo2221c(motionEvent, i);
    }
}

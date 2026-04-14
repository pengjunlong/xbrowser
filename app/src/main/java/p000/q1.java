package p000;

import android.os.Build;
import android.view.VelocityTracker;

/* loaded from: classes.dex */
public class q1 {

    /* renamed from: a */
    public static final InterfaceC0543c f2692a;

    /* renamed from: q1$a */
    public static class C0541a implements InterfaceC0543c {
        @Override // p000.q1.InterfaceC0543c
        /* renamed from: a */
        public float mo2764a(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getYVelocity();
        }

        @Override // p000.q1.InterfaceC0543c
        /* renamed from: b */
        public float mo2765b(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getXVelocity();
        }
    }

    /* renamed from: q1$b */
    public static class C0542b implements InterfaceC0543c {
        @Override // p000.q1.InterfaceC0543c
        /* renamed from: a */
        public float mo2764a(VelocityTracker velocityTracker, int i) {
            return r1.m2840b(velocityTracker, i);
        }

        @Override // p000.q1.InterfaceC0543c
        /* renamed from: b */
        public float mo2765b(VelocityTracker velocityTracker, int i) {
            return r1.m2839a(velocityTracker, i);
        }
    }

    /* renamed from: q1$c */
    public interface InterfaceC0543c {
        /* renamed from: a */
        float mo2764a(VelocityTracker velocityTracker, int i);

        /* renamed from: b */
        float mo2765b(VelocityTracker velocityTracker, int i);
    }

    static {
        f2692a = Build.VERSION.SDK_INT >= 11 ? new C0542b() : new C0541a();
    }

    /* renamed from: a */
    public static float m2762a(VelocityTracker velocityTracker, int i) {
        return f2692a.mo2765b(velocityTracker, i);
    }

    /* renamed from: b */
    public static float m2763b(VelocityTracker velocityTracker, int i) {
        return f2692a.mo2764a(velocityTracker, i);
    }
}

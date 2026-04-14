package p000;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public class n1 {
    /* renamed from: a */
    public static int m2278a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    /* renamed from: b */
    public static int m2279b(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    /* renamed from: c */
    public static int m2280c(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    /* renamed from: d */
    public static float m2281d(MotionEvent motionEvent, int i) {
        return motionEvent.getX(i);
    }

    /* renamed from: e */
    public static float m2282e(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }
}

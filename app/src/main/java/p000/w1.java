package p000;

import android.view.View;

/* loaded from: classes.dex */
public class w1 {
    /* renamed from: a */
    public static int m3358a(View view) {
        return view.getImportantForAccessibility();
    }

    /* renamed from: b */
    public static boolean m3359b(View view) {
        return view.hasOverlappingRendering();
    }

    /* renamed from: c */
    public static void m3360c(View view) {
        view.postInvalidateOnAnimation();
    }

    /* renamed from: d */
    public static void m3361d(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: e */
    public static void m3362e(View view, int i) {
        view.setImportantForAccessibility(i);
    }
}

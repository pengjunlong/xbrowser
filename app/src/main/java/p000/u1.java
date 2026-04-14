package p000;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.view.View;

/* loaded from: classes.dex */
public class u1 {
    /* renamed from: a */
    public static long m3164a() {
        return ValueAnimator.getFrameDelay();
    }

    /* renamed from: b */
    public static int m3165b(View view) {
        return view.getLayerType();
    }

    /* renamed from: c */
    public static void m3166c(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    /* renamed from: d */
    public static void m3167d(View view, boolean z) {
        view.setSaveFromParentEnabled(z);
    }
}

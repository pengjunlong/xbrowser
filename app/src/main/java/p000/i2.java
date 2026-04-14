package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public class i2 {
    /* renamed from: a */
    public static boolean m1581a(Object obj, Canvas canvas) {
        return ((EdgeEffect) obj).draw(canvas);
    }

    /* renamed from: b */
    public static void m1582b(Object obj) {
        ((EdgeEffect) obj).finish();
    }

    /* renamed from: c */
    public static boolean m1583c(Object obj) {
        return ((EdgeEffect) obj).isFinished();
    }

    /* renamed from: d */
    public static Object m1584d(Context context) {
        return new EdgeEffect(context);
    }

    /* renamed from: e */
    public static boolean m1585e(Object obj, float f) {
        ((EdgeEffect) obj).onPull(f);
        return true;
    }

    /* renamed from: f */
    public static boolean m1586f(Object obj) {
        EdgeEffect edgeEffect = (EdgeEffect) obj;
        edgeEffect.onRelease();
        return edgeEffect.isFinished();
    }

    /* renamed from: g */
    public static void m1587g(Object obj, int i, int i2) {
        ((EdgeEffect) obj).setSize(i, i2);
    }
}

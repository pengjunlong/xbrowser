package p000;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public final class v4 {

    /* renamed from: a */
    public static boolean f3244a = false;

    /* renamed from: b */
    public static int f3245b = 5;

    /* renamed from: c */
    public static boolean f3246c = false;

    /* renamed from: a */
    public static void m3278a() {
        f3244a = true;
    }

    /* renamed from: b */
    public static void m3279b(int i) {
        f3245b = i;
    }

    /* renamed from: c */
    public static void m3280c(int i, String str, String str2) {
        m3290m(i, str, str2);
    }

    /* renamed from: d */
    public static void m3281d(int i, String str, String str2, Throwable th) {
        m3290m(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* renamed from: e */
    public static void m3282e(String str, String str2) {
        m3285h(3, str, str2);
    }

    /* renamed from: f */
    public static void m3283f(String str, String str2, Throwable th) {
        m3286i(6, str, str2, th);
    }

    /* renamed from: g */
    public static void m3284g() {
        f3244a = false;
    }

    /* renamed from: h */
    public static void m3285h(int i, String str, String str2) {
        if (f3244a || f3245b > i) {
            return;
        }
        m3288k(i, str, str2);
    }

    /* renamed from: i */
    public static void m3286i(int i, String str, String str2, Throwable th) {
        m3285h(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* renamed from: j */
    public static void m3287j(String str, String str2) {
        m3285h(6, str, str2);
    }

    /* renamed from: k */
    public static void m3288k(int i, String str, String str2) {
        if (!f3246c) {
            str = "FlurryAgent";
        }
        int i2 = 0;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        while (i2 < length) {
            int i3 = 4000 > length - i2 ? length : i2 + 4000;
            if (Log.println(i, str, str2.substring(i2, i3)) <= 0) {
                return;
            } else {
                i2 = i3;
            }
        }
    }

    /* renamed from: l */
    public static void m3289l(String str, String str2) {
        m3285h(4, str, str2);
    }

    /* renamed from: m */
    public static void m3290m(int i, String str, String str2) {
        if (f3246c) {
            m3288k(i, str, str2);
        }
    }

    /* renamed from: n */
    public static void m3291n(String str, String str2) {
        m3285h(2, str, str2);
    }

    /* renamed from: o */
    public static void m3292o(String str, String str2) {
        m3285h(5, str, str2);
    }
}

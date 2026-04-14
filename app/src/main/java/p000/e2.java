package p000;

import android.view.accessibility.AccessibilityRecord;

/* loaded from: classes.dex */
public class e2 {
    /* renamed from: a */
    public static Object m1033a() {
        return AccessibilityRecord.obtain();
    }

    /* renamed from: b */
    public static void m1034b(Object obj, int i) {
        ((AccessibilityRecord) obj).setFromIndex(i);
    }

    /* renamed from: c */
    public static void m1035c(Object obj, int i) {
        ((AccessibilityRecord) obj).setItemCount(i);
    }

    /* renamed from: d */
    public static void m1036d(Object obj, boolean z) {
        ((AccessibilityRecord) obj).setScrollable(z);
    }

    /* renamed from: e */
    public static void m1037e(Object obj, int i) {
        ((AccessibilityRecord) obj).setToIndex(i);
    }
}

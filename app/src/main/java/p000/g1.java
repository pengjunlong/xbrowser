package p000;

import android.view.KeyEvent;

/* loaded from: classes.dex */
public class g1 {
    /* renamed from: a */
    public static boolean m1247a(int i, int i2) {
        return KeyEvent.metaStateHasModifiers(i, i2);
    }

    /* renamed from: b */
    public static boolean m1248b(int i) {
        return KeyEvent.metaStateHasNoModifiers(i);
    }

    /* renamed from: c */
    public static int m1249c(int i) {
        return KeyEvent.normalizeMetaState(i);
    }
}

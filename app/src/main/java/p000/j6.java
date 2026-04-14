package p000;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class j6 {
    /* renamed from: a */
    public static boolean m1795a(Object... objArr) {
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m1796b(String... strArr) {
        for (int i = 0; i < 4; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                return false;
            }
        }
        return true;
    }
}

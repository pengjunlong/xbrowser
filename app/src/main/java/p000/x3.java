package p000;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class x3 extends ta<w3> {

    /* renamed from: j */
    public static boolean f3432j = false;

    public x3() {
        super("FlurryErrorProvider");
    }

    /* renamed from: g */
    public final void m3487g(String str) {
        m3490y(str, Collections.emptyMap());
    }

    /* renamed from: w */
    public final void m3488w(String str, String str2, Throwable th) {
        m3489x(str, str2, th, Collections.emptyMap());
    }

    /* renamed from: x */
    public final void m3489x(String str, String str2, Throwable th, Map<String, String> map) {
        if (f3432j) {
            m3070t(new w3(str, str2, th, map));
        }
    }

    /* renamed from: y */
    public final void m3490y(String str, Map<String, String> map) {
        if (f3432j) {
            m3070t(new w3(str, map));
        }
    }
}

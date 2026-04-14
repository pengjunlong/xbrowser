package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class z5 {

    /* renamed from: a */
    public static boolean f3767a;

    /* renamed from: b */
    public static boolean f3768b;

    /* renamed from: a */
    public static synchronized void m3712a() {
        synchronized (z5.class) {
            if (f3767a) {
                return;
            }
            try {
                y4.m3591c(Class.forName("com.flurry.android.bridge.FlurryBridgeModule"));
            } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                v4.m3280c(3, "FlurrySDK", "Ads module not available");
            }
            f3767a = true;
        }
    }

    /* renamed from: b */
    public static synchronized void m3713b(Context context) {
        synchronized (z5.class) {
            y4.m3592d(context);
        }
    }

    /* renamed from: c */
    public static synchronized void m3714c(List<n2> list) {
        synchronized (z5.class) {
            if (f3768b) {
                return;
            }
            if (list != null) {
                Iterator<n2> it = list.iterator();
                while (it.hasNext()) {
                    y4.m3590b((z4) it.next());
                }
            }
            f3768b = true;
        }
    }
}

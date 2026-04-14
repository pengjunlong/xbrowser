package p000;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class y4 {

    /* renamed from: c */
    public static List<w4> f3646c;

    /* renamed from: e */
    public static List<String> f3648e;

    /* renamed from: a */
    public static List<z4> f3644a = new ArrayList();

    /* renamed from: b */
    public static final Map<Class<? extends z4>, w4> f3645b = new LinkedHashMap();

    /* renamed from: d */
    public static final Map<Class<? extends z4>, z4> f3647d = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f3648e = arrayList;
        arrayList.add("com.flurry.android.marketing.core.FlurryMarketingCoreModule");
        f3648e.add("com.flurry.android.marketing.FlurryMarketingModule");
        f3648e.add("com.flurry.android.config.killswitch.FlurryKillSwitchModule");
        f3648e.add("com.flurry.android.nativecrash.FlurryNativeCrashModule");
        f3648e.add("com.flurry.android.nativecrash.internal.FlurryNativeCrashModuleStreamingImpl");
        f3648e.add("com.flurry.android.FlurryAdModule");
        f3648e.add("com.flurry.android.ymadlite.YahooAdModule");
    }

    /* renamed from: a */
    public static void m3589a(Context context) {
        ArrayList<w4> arrayList;
        v4.m3280c(3, "FlurryModuleManager", "Init Ads");
        synchronized (f3645b) {
            arrayList = new ArrayList(f3645b.values());
            f3646c = arrayList;
        }
        for (w4 w4Var : arrayList) {
            v4.m3280c(5, "FlurryModuleManager", "registration ".concat(String.valueOf(w4Var)));
            try {
                if (w4Var.f3293a != null && Build.VERSION.SDK_INT >= w4Var.f3294b) {
                    z4 newInstance = w4Var.f3293a.newInstance();
                    newInstance.m3711a(context);
                    f3647d.put(w4Var.f3293a, newInstance);
                }
            } catch (Exception e) {
                v4.m3281d(5, "FlurryModuleManager", "Flurry Module for class " + w4Var.f3293a + " is not available:", e);
            }
        }
    }

    /* renamed from: b */
    public static void m3590b(z4 z4Var) {
        v4.m3280c(3, "FlurryModuleManager", "Register Add-On ".concat(String.valueOf(z4Var)));
        if (z4Var == null) {
            v4.m3280c(5, "FlurryModuleManager", "Module is null, cannot register it");
            return;
        }
        boolean z = false;
        Iterator<z4> it = f3644a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().getClass().getSimpleName().equals(z4Var.getClass().getSimpleName())) {
                z = true;
                break;
            }
        }
        if (!z) {
            f3644a.add(z4Var);
            return;
        }
        v4.m3280c(3, "FlurryModuleManager", z4Var + " has been register already as addOn module");
    }

    /* renamed from: c */
    public static void m3591c(Class<? extends z4> cls) {
        v4.m3280c(3, "FlurryModuleManager", "Register Ads ".concat(String.valueOf(cls)));
        if (cls == null) {
            return;
        }
        synchronized (f3645b) {
            f3645b.put(cls, new w4(cls));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m3592d(Context context) {
        int i;
        String str;
        String str2;
        v4.m3280c(2, "FlurryModuleManager", "Init Add on modules");
        synchronized (f3647d) {
            for (z4 z4Var : f3644a) {
                try {
                    v4.m3280c(2, "FlurryModuleManager", "Module list: ".concat(String.valueOf(z4Var)));
                    if (f3647d.containsKey(z4Var.getClass())) {
                        i = 5;
                        str = "FlurryModuleManager";
                        str2 = z4Var.getClass() + " has been initialized";
                    } else {
                        z4Var.m3711a(context);
                        f3647d.put(z4Var.getClass(), z4Var);
                        i = 3;
                        str = "FlurryModuleManager";
                        str2 = "Initialized modules: " + z4Var.getClass();
                    }
                    v4.m3280c(i, str, str2);
                } catch (x4 e) {
                    v4.m3287j("FlurryModuleManager", e.getMessage());
                }
            }
        }
    }
}

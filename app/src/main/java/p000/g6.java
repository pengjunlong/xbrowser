package p000;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class g6 {

    /* renamed from: a */
    public static AtomicBoolean f1461a;

    /* renamed from: b */
    public static AtomicBoolean f1462b;

    /* renamed from: c */
    public static AtomicBoolean f1463c;

    /* renamed from: a */
    public static boolean m1265a() {
        AtomicBoolean atomicBoolean = f1461a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m1266b("android.permission.ACCESS_FINE_LOCATION"));
        f1461a = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: b */
    public static boolean m1266b(String str) {
        Context m2766a = q3.m2766a();
        if (m2766a != null) {
            return m2766a.checkCallingOrSelfPermission(str) == 0;
        }
        v4.m3280c(6, "PermissionUtil", "Context is null when checking permission.");
        return false;
    }

    /* renamed from: c */
    public static boolean m1267c() {
        AtomicBoolean atomicBoolean = f1462b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m1266b("android.permission.ACCESS_COARSE_LOCATION"));
        f1462b = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* renamed from: d */
    public static boolean m1268d() {
        AtomicBoolean atomicBoolean = f1463c;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(m1266b("android.permission.ACCESS_NETWORK_STATE"));
        f1463c = atomicBoolean2;
        return atomicBoolean2.get();
    }
}

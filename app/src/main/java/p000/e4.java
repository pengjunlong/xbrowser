package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes.dex */
public final class e4 {

    /* renamed from: c */
    public static e4 f1160c;

    /* renamed from: a */
    public String f1161a;

    /* renamed from: b */
    public String f1162b;

    public e4() {
        String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", 311, 12, 2, 0, "", "");
    }

    /* renamed from: a */
    public static synchronized e4 m1038a() {
        e4 e4Var;
        synchronized (e4.class) {
            if (f1160c == null) {
                f1160c = new e4();
            }
            e4Var = f1160c;
        }
        return e4Var;
    }

    /* renamed from: c */
    public static String m1039c() {
        try {
            Context m2766a = q3.m2766a();
            PackageInfo packageInfo = m2766a.getPackageManager().getPackageInfo(m2766a.getPackageName(), 0);
            return packageInfo.versionName != null ? packageInfo.versionName : packageInfo.versionCode != 0 ? Integer.toString(packageInfo.versionCode) : "Unknown";
        } catch (Throwable th) {
            v4.m3281d(6, "VersionProvider", "", th);
            return "Unknown";
        }
    }

    /* renamed from: b */
    public final synchronized String m1040b() {
        if (!TextUtils.isEmpty(this.f1161a)) {
            return this.f1161a;
        }
        if (!TextUtils.isEmpty(this.f1162b)) {
            return this.f1162b;
        }
        String m1039c = m1039c();
        this.f1162b = m1039c;
        return m1039c;
    }
}

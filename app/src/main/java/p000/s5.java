package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public final class s5 {
    /* renamed from: a */
    public static String m2977a(Context context) {
        String str;
        PackageInfo m2978b = m2978b(context);
        return (m2978b == null || (str = m2978b.packageName) == null) ? "" : str;
    }

    /* renamed from: b */
    public static PackageInfo m2978b(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                v4.m3282e("ContextUtil", "Cannot find package info for package: " + context.getPackageName());
            }
        }
        return null;
    }
}

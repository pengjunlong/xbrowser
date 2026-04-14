package p000;

import android.content.SharedPreferences;
import java.util.Locale;

/* loaded from: classes.dex */
public final class h6 {
    /* renamed from: a */
    public static void m1446a(String str) {
        q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit().remove(str).apply();
    }

    /* renamed from: b */
    public static void m1447b(String str, int i) {
        SharedPreferences.Editor edit = q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
        edit.apply();
    }

    /* renamed from: c */
    public static void m1448c(String str, long j) {
        SharedPreferences.Editor edit = q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
        edit.apply();
    }

    /* renamed from: d */
    public static void m1449d(String str, String str2) {
        SharedPreferences.Editor edit = q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
        edit.apply();
    }

    /* renamed from: e */
    public static int m1450e(String str, int i) {
        return q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
    }

    /* renamed from: f */
    public static long m1451f(String str, long j) {
        return q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
    }

    /* renamed from: g */
    public static String m1452g(String str, String str2) {
        return q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
    }
}

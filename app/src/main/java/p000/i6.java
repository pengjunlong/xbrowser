package p000;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class i6 {

    /* renamed from: i6$a */
    public static class C0377a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ Pattern f1689a;

        public C0377a(Pattern pattern) {
            this.f1689a = pattern;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return this.f1689a.matcher(str).matches();
        }
    }

    /* renamed from: a */
    public static boolean m1603a() {
        File file = new File(m1609g());
        if (file.exists()) {
            return true;
        }
        return file.mkdirs();
    }

    /* renamed from: b */
    public static boolean m1604b(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    /* renamed from: c */
    public static String m1605c() {
        return m1609g() + File.separator + "fCompleted";
    }

    /* renamed from: d */
    public static boolean m1606d(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* renamed from: e */
    public static String m1607e() {
        return String.format(Locale.US, "completed-%d", Long.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: f */
    public static String m1608f() {
        return m1609g() + File.separator + "fInProgress";
    }

    /* renamed from: g */
    public static String m1609g() {
        return t5.m3056a().toString() + File.separator + ".fstreaming";
    }
}

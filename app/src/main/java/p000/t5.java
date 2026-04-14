package p000;

import android.annotation.TargetApi;
import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class t5 {

    /* renamed from: a */
    public static String f3021a = "FileUtil";

    /* renamed from: t5$a */
    public static class C0610a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ Pattern f3022a;

        public C0610a(Pattern pattern) {
            this.f3022a = pattern;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return this.f3022a.matcher(str).matches();
        }
    }

    /* renamed from: a */
    public static File m3056a() {
        return q3.m2766a().getFilesDir();
    }

    /* renamed from: b */
    public static void m3057b(File file, String str) {
        if (file == null) {
            v4.m3280c(4, f3021a, "No persistent file specified.");
            return;
        }
        if (str == null) {
            v4.m3280c(4, f3021a, "No data specified; deleting persistent file: " + file.getAbsolutePath());
            file.delete();
            return;
        }
        v4.m3280c(4, f3021a, "Writing persistent data: " + file.getAbsolutePath());
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(str.getBytes());
                v5.m3298f(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    v4.m3281d(6, f3021a, "Error writing persistent file", th);
                } finally {
                    v5.m3298f(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: c */
    public static boolean m3058c(File file) {
        if (file == null || file.getAbsoluteFile() == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.mkdirs() || parentFile.isDirectory()) {
            return true;
        }
        v4.m3280c(6, f3021a, "Unable to create persistent dir: ".concat(String.valueOf(parentFile)));
        return false;
    }

    /* renamed from: d */
    public static String[] m3059d(File file, Pattern pattern) {
        if (!file.exists()) {
            return new String[0];
        }
        String[] list = file.list(new C0610a(pattern));
        return list == null ? new String[0] : list;
    }

    @TargetApi(21)
    /* renamed from: e */
    public static File m3060e() {
        File file;
        Context m2766a = q3.m2766a();
        if (v5.m3299g(21)) {
            file = m2766a.getNoBackupFilesDir();
        } else {
            file = new File(m2766a.getFilesDir().getPath() + File.separator + "no_backup");
        }
        return new File(file.getPath() + File.separator + ".flurryNoBackup");
    }

    /* renamed from: f */
    public static boolean m3061f(File file) {
        if (file == null || !file.isDirectory()) {
            return false;
        }
        for (String str : file.list()) {
            if (!m3061f(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b A[RETURN] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3062g(File file) {
        FileInputStream fileInputStream;
        StringBuilder sb;
        if (file == null || !file.exists()) {
            v4.m3280c(4, f3021a, "Persistent file doesn't exist.");
            return null;
        }
        v4.m3280c(4, f3021a, "Loading persistent data: " + file.getAbsolutePath());
        try {
            fileInputStream = new FileInputStream(file);
            try {
                sb = new StringBuilder();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, read));
                }
            } catch (Throwable th) {
                th = th;
                try {
                    v4.m3281d(6, f3021a, "Error when loading persistent file", th);
                    v5.m3298f(fileInputStream);
                    sb = null;
                    if (sb == null) {
                    }
                } finally {
                    v5.m3298f(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        if (sb == null) {
            return sb.toString();
        }
        return null;
    }
}

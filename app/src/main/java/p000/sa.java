package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class sa<T> {

    /* renamed from: a */
    public final File f2947a;

    /* renamed from: b */
    public final n5<T> f2948b;

    public sa(File file, String str, int i, q5<T> q5Var) {
        this.f2947a = file;
        this.f2948b = new l5(new p5(str, i, q5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T m2981a() {
        FileInputStream fileInputStream;
        File file = this.f2947a;
        T t = (T) null;
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            v4.m3280c(5, "VersionedDataFile", "No data to read for file:" + this.f2947a.getName());
            return null;
        }
        boolean z = false;
        try {
            fileInputStream = new FileInputStream(this.f2947a);
            try {
                try {
                    t = this.f2948b.mo1444b(fileInputStream);
                } catch (Exception e) {
                    e = e;
                    v4.m3281d(3, "VersionedDataFile", "Error reading data file:" + this.f2947a.getName(), e);
                    z = true;
                    v5.m3298f(fileInputStream);
                    if (z) {
                    }
                    return (T) t;
                }
            } catch (Throwable th) {
                th = th;
                t = (T) fileInputStream;
                v5.m3298f(t);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            v5.m3298f(t);
            throw th;
        }
        v5.m3298f(fileInputStream);
        if (z) {
            v4.m3280c(3, "VersionedDataFile", "Deleting data file:" + this.f2947a.getName());
            this.f2947a.delete();
        }
        return (T) t;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2982b(T t) {
        boolean z;
        FileOutputStream fileOutputStream = null;
        try {
            try {
            } catch (Exception e) {
                e = e;
            }
            if (!t5.m3058c(this.f2947a)) {
                throw new IOException("Cannot create parent directory!");
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.f2947a);
            try {
                this.f2948b.mo1443a(fileOutputStream2, t);
                v5.m3298f(fileOutputStream2);
                z = false;
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = fileOutputStream2;
                v4.m3281d(3, "VersionedDataFile", "Error writing data file:" + this.f2947a.getName(), e);
                z = true;
                v5.m3298f(fileOutputStream);
                if (z) {
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                v5.m3298f(fileOutputStream);
                throw th;
            }
            if (z) {
                return;
            }
            v4.m3280c(3, "VersionedDataFile", "Deleting data file:" + this.f2947a.getName());
            this.f2947a.delete();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: c */
    public final boolean m2983c() {
        File file = this.f2947a;
        if (file == null) {
            return false;
        }
        return file.delete();
    }
}

package p000;

import android.text.TextUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: a */
    public String f3239a;

    /* renamed from: b */
    public final Set<String> f3240b;

    /* renamed from: v2$a */
    public class C0644a implements FilenameFilter {
        public C0644a(v2 v2Var) {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".flurryagent.");
        }
    }

    public v2() {
        HashSet hashSet = new HashSet();
        hashSet.add("");
        hashSet.add(null);
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        this.f3240b = Collections.unmodifiableSet(hashSet);
        this.f3239a = "";
    }

    /* renamed from: a */
    public static String m3274a() {
        DataInputStream dataInputStream;
        File fileStreamPath = q3.m2766a().getFileStreamPath(".flurryb.");
        String str = null;
        if (fileStreamPath == null || !fileStreamPath.exists()) {
            return null;
        }
        try {
            dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
            try {
                if (1 == dataInputStream.readInt()) {
                    str = dataInputStream.readUTF();
                }
            } catch (Throwable th) {
                th = th;
                try {
                    v4.m3281d(6, "DeviceIdProvider", "Error when loading deviceId", th);
                    return str;
                } finally {
                    v5.m3298f(dataInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            dataInputStream = null;
        }
        return str;
    }

    /* renamed from: b */
    public static void m3275b(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File fileStreamPath = q3.m2766a().getFileStreamPath(".flurryb.");
        if (t5.m3058c(fileStreamPath)) {
            DataOutputStream dataOutputStream2 = null;
            try {
                dataOutputStream = new DataOutputStream(new FileOutputStream(fileStreamPath));
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(1);
                dataOutputStream.writeUTF(str);
                v5.m3298f(dataOutputStream);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                try {
                    v4.m3281d(6, "DeviceIdProvider", "Error when saving deviceId", th);
                } finally {
                    v5.m3298f(dataOutputStream2);
                }
            }
        }
    }

    /* renamed from: c */
    public final String m3276c() {
        String[] list;
        DataInputStream dataInputStream;
        File filesDir = q3.m2766a().getFilesDir();
        String str = null;
        if (filesDir != null && (list = filesDir.list(new C0644a(this))) != null && list.length != 0) {
            File fileStreamPath = q3.m2766a().getFileStreamPath(list[0]);
            if (fileStreamPath != null && fileStreamPath.exists()) {
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    try {
                        if (46586 == dataInputStream.readUnsignedShort() && 2 == dataInputStream.readUnsignedShort()) {
                            dataInputStream.readUTF();
                            str = dataInputStream.readUTF();
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            v4.m3281d(6, "DeviceIdProvider", "Error when loading deviceId", th);
                            return str;
                        } finally {
                            v5.m3298f(dataInputStream);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = null;
                }
                return str;
            }
        }
        return null;
    }
}

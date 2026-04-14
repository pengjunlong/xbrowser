package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class na {
    /* renamed from: a */
    public static boolean m2293a(ma maVar) {
        return new File(maVar.f2232a, maVar.f2233b).delete();
    }

    /* renamed from: b */
    public static boolean m2294b(ma maVar, ma maVar2) {
        if (!j6.m1795a(maVar, maVar2) || !j6.m1796b(maVar.f2232a, maVar.f2233b, maVar2.f2232a, maVar2.f2233b)) {
            return false;
        }
        boolean m2297e = m2297e(maVar, maVar2);
        return m2297e ? m2293a(maVar) : m2297e;
    }

    /* renamed from: c */
    public static boolean m2295c(File file, File file2) {
        FileChannel fileChannel;
        FileChannel channel;
        FileChannel fileChannel2 = null;
        try {
            file2.getParentFile().mkdirs();
            file2.delete();
            file2.createNewFile();
            channel = new FileInputStream(file).getChannel();
        } catch (Exception e) {
            e = e;
            fileChannel = null;
        } catch (Throwable th) {
            th = th;
            fileChannel = null;
        }
        try {
            fileChannel2 = new FileOutputStream(file2).getChannel();
            fileChannel2.transferFrom(channel, 0L, channel.size());
            v5.m3298f(channel);
            v5.m3298f(fileChannel2);
            return true;
        } catch (Exception e2) {
            e = e2;
            FileChannel fileChannel3 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel3;
            try {
                v4.m3280c(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                v5.m3298f(fileChannel2);
                v5.m3298f(fileChannel);
                return false;
            } catch (Throwable th2) {
                th = th2;
                v5.m3298f(fileChannel2);
                v5.m3298f(fileChannel);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            FileChannel fileChannel4 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel4;
            v5.m3298f(fileChannel2);
            v5.m3298f(fileChannel);
            throw th;
        }
    }

    /* renamed from: d */
    public static boolean m2296d(ma maVar, ma maVar2) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        FileChannel fileChannel3 = null;
        try {
            File file = new File(maVar.f2232a, maVar.f2233b);
            FileChannel channel = new FileInputStream(new File(maVar2.f2232a, maVar2.f2233b)).getChannel();
            try {
                fileChannel3 = new FileOutputStream(file, true).getChannel();
                fileChannel3.transferFrom(channel, fileChannel3.size(), channel.size());
                v5.m3298f(channel);
                v5.m3298f(fileChannel3);
                return true;
            } catch (Exception unused) {
                FileChannel fileChannel4 = fileChannel3;
                fileChannel3 = channel;
                fileChannel2 = fileChannel4;
                v5.m3298f(fileChannel3);
                v5.m3298f(fileChannel2);
                return false;
            } catch (Throwable th) {
                th = th;
                FileChannel fileChannel5 = fileChannel3;
                fileChannel3 = channel;
                fileChannel = fileChannel5;
                v5.m3298f(fileChannel3);
                v5.m3298f(fileChannel);
                throw th;
            }
        } catch (Exception unused2) {
            fileChannel2 = null;
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
    }

    /* renamed from: e */
    public static boolean m2297e(ma maVar, ma maVar2) {
        FileChannel fileChannel;
        File file;
        FileChannel channel;
        FileChannel fileChannel2 = null;
        try {
            File file2 = new File(maVar.f2232a, maVar.f2233b);
            file = new File(maVar2.f2232a, maVar2.f2233b);
            file.getParentFile().mkdirs();
            file.delete();
            channel = new FileInputStream(file2).getChannel();
        } catch (Exception e) {
            e = e;
            fileChannel = null;
        } catch (Throwable th) {
            th = th;
            fileChannel = null;
        }
        try {
            fileChannel2 = new FileOutputStream(file).getChannel();
            fileChannel2.transferFrom(channel, 0L, channel.size());
            v5.m3298f(channel);
            v5.m3298f(fileChannel2);
            return true;
        } catch (Exception e2) {
            e = e2;
            FileChannel fileChannel3 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel3;
            try {
                v4.m3280c(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                v5.m3298f(fileChannel2);
                v5.m3298f(fileChannel);
                return false;
            } catch (Throwable th2) {
                th = th2;
                v5.m3298f(fileChannel2);
                v5.m3298f(fileChannel);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            FileChannel fileChannel4 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel4;
            v5.m3298f(fileChannel2);
            v5.m3298f(fileChannel);
            throw th;
        }
    }
}

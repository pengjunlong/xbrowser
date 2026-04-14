package p000;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public class xc {
    /* renamed from: a */
    public static String m3510a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (str.endsWith("/")) {
            return str;
        }
        return str + '/';
    }

    /* renamed from: b */
    public static void m3511b(String str, String str2) {
        String[] split = str.split("/");
        if (split.length <= 1) {
            return;
        }
        for (int i = 0; i < split.length - 1; i++) {
            str2 = str2 + split[i] + "/";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    /* renamed from: c */
    public static void m3512c(ZipOutputStream zipOutputStream, File file, String str) {
        StringBuilder sb;
        String str2;
        if (file.isDirectory()) {
            Log.i("ZipHelper", "the file is dir name -->>" + file.getName() + " the baseDir-->>>" + str);
            for (File file2 : file.listFiles()) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        str = file.getName() + File.separator + file2.getName() + File.separator;
                        sb = new StringBuilder();
                        str2 = "basDir111-->>";
                    } else {
                        sb = new StringBuilder();
                        str2 = "basDir222-->>";
                    }
                    sb.append(str2);
                    sb.append(str);
                    Log.i("ZipHelper", sb.toString());
                    m3512c(zipOutputStream, file2, str);
                }
            }
            return;
        }
        Log.i("ZipHelper", "the file name is -->>" + file.getName() + " the base dir -->>" + str);
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        zipOutputStream.putNextEntry(new ZipEntry(str + file.getName()));
        while (true) {
            int read = bufferedInputStream.read(bArr);
            if (read == -1) {
                bufferedInputStream.close();
                return;
            }
            zipOutputStream.write(bArr, 0, read);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd A[Catch: IOException -> 0x00b9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b9, blocks: (B:44:0x00b2, B:37:0x00bd), top: B:43:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3513d(String str, String str2) {
        BufferedOutputStream bufferedOutputStream;
        String m3510a = m3510a(str);
        boolean z = false;
        ZipInputStream zipInputStream = null;
        r1 = null;
        r1 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(str2)));
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry == null) {
                            break;
                        }
                        String name = nextEntry.getName();
                        m3511b(name, m3510a);
                        if (nextEntry.isDirectory()) {
                            File file = new File(m3510a + name);
                            if (file.getCanonicalPath().startsWith(m3510a)) {
                                file.mkdirs();
                            }
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(m3510a + name));
                            while (true) {
                                try {
                                    int read = zipInputStream2.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    bufferedOutputStream.write(bArr, 0, read);
                                } catch (IOException e) {
                                    e = e;
                                    zipInputStream = zipInputStream2;
                                    try {
                                        e.printStackTrace();
                                        if (zipInputStream != null) {
                                            zipInputStream.closeEntry();
                                            zipInputStream.close();
                                        }
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                        return z;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (zipInputStream != null) {
                                            try {
                                                zipInputStream.closeEntry();
                                                zipInputStream.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    zipInputStream = zipInputStream2;
                                    if (zipInputStream != null) {
                                    }
                                    if (bufferedOutputStream != null) {
                                    }
                                    throw th;
                                }
                            }
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                            bufferedOutputStream2 = bufferedOutputStream;
                        }
                    }
                    z = true;
                    zipInputStream2.closeEntry();
                    zipInputStream2.close();
                    if (bufferedOutputStream2 != null) {
                        bufferedOutputStream2.close();
                    }
                } catch (IOException e3) {
                    e = e3;
                    bufferedOutputStream = bufferedOutputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (IOException e5) {
            e = e5;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083 A[Catch: IOException -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x0052, blocks: (B:26:0x004b, B:38:0x0083), top: B:3:0x0005 }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0053 -> B:24:0x0089). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3514e(File[] fileArr, String str) {
        ZipOutputStream zipOutputStream;
        ZipOutputStream zipOutputStream2;
        ?? r0;
        String str2;
        if (fileArr == null) {
            throw new NullPointerException("fs == null");
        }
        ZipOutputStream zipOutputStream3 = null;
        ZipOutputStream zipOutputStream4 = null;
        zipOutputStream3 = null;
        boolean z = true;
        try {
            try {
                try {
                    zipOutputStream2 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(str)));
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    try {
                        int length = fileArr.length;
                        r0 = 0;
                        while (r0 < length) {
                            File file = fileArr[r0];
                            if (file != null && file.exists()) {
                                if (file.isDirectory()) {
                                    str2 = file.getName() + File.separator;
                                } else {
                                    str2 = "";
                                }
                                m3512c(zipOutputStream2, file, str2);
                            }
                            r0++;
                        }
                    } catch (Exception e) {
                        e = e;
                        zipOutputStream4 = zipOutputStream2;
                        z = false;
                        zipOutputStream = zipOutputStream4;
                        e.printStackTrace();
                        Log.e("ZipHelper", "zip file failed err: " + e.getMessage());
                        zipOutputStream3 = zipOutputStream;
                        if (zipOutputStream != null) {
                            zipOutputStream.closeEntry();
                            zipOutputStream.close();
                            zipOutputStream3 = zipOutputStream;
                        }
                        return z;
                    }
                    try {
                        zipOutputStream2.flush();
                        zipOutputStream2.closeEntry();
                        zipOutputStream2.close();
                        zipOutputStream3 = r0;
                    } catch (Exception e2) {
                        e = e2;
                        zipOutputStream = zipOutputStream2;
                        e.printStackTrace();
                        Log.e("ZipHelper", "zip file failed err: " + e.getMessage());
                        zipOutputStream3 = zipOutputStream;
                        if (zipOutputStream != null) {
                        }
                        return z;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    zipOutputStream3 = zipOutputStream2;
                    if (zipOutputStream3 != null) {
                        try {
                            zipOutputStream3.closeEntry();
                            zipOutputStream3.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
            zipOutputStream3 = zipOutputStream3;
        }
        return z;
    }
}

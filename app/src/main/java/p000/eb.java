package p000;

import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class eb {
    /* renamed from: a */
    public static Map<String, String> m1050a() {
        HashMap hashMap = new HashMap();
        m1051b(hashMap);
        m1052c(hashMap);
        m1054e(hashMap);
        m1057h(hashMap);
        m1058i(hashMap);
        m1053d(hashMap);
        m1055f(hashMap);
        m1056g(hashMap);
        return hashMap;
    }

    /* renamed from: b */
    public static void m1051b(Map<String, String> map) {
        try {
            map.put("mem.java.max", Long.toString(Runtime.getRuntime().maxMemory()));
        } catch (RuntimeException e) {
            v4.m3281d(6, "CrashParameterCollector", "Error retrieving max memory", e);
        }
    }

    /* renamed from: c */
    public static void m1052c(Map<String, String> map) {
        try {
            Debug.getMemoryInfo(new Debug.MemoryInfo());
            map.put("mem.pss", Long.toString(r0.getTotalPss() * 1024));
        } catch (RuntimeException e) {
            v4.m3281d(6, "CrashParameterCollector", "Error retrieving pss memory", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0093, code lost:
    
        if (r7 == 1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (r7 == 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
    
        r4 = "mem.virt.max";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        r4 = "mem.virt";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1053d(Map<String, String> map) {
        Object obj;
        Object obj2;
        Closeable closeable;
        Pattern compile = Pattern.compile("^Vm(RSS|Size|Peak):\\s+(\\d+)\\s+kB$");
        ?? file = new File(new File("/proc/" + Integer.toString(Process.myPid())), "status");
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream((File) file);
                try {
                    file = new BufferedReader(new InputStreamReader(fileInputStream2));
                    while (true) {
                        try {
                            String readLine = file.readLine();
                            if (readLine == null) {
                                break;
                            }
                            Matcher matcher = compile.matcher(readLine);
                            if (matcher.find()) {
                                String group = matcher.group(1);
                                String group2 = matcher.group(2);
                                if (!TextUtils.isEmpty(group) && !TextUtils.isEmpty(group2)) {
                                    char c = 65535;
                                    int hashCode = group.hashCode();
                                    if (hashCode != 81458) {
                                        if (hashCode != 2483455) {
                                            if (hashCode == 2577441 && group.equals("Size")) {
                                                c = 1;
                                            }
                                        } else if (group.equals("Peak")) {
                                            c = 2;
                                        }
                                    } else if (group.equals("RSS")) {
                                        c = 0;
                                    }
                                    String str = "mem.rss";
                                    map.put(str, group2);
                                }
                            }
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileInputStream = fileInputStream2;
                            obj2 = file;
                            e.printStackTrace();
                            file = obj2;
                            v5.m3298f(fileInputStream);
                            closeable = file;
                            v5.m3298f(closeable);
                        } catch (IOException e2) {
                            e = e2;
                            fileInputStream = fileInputStream2;
                            obj = file;
                            e.printStackTrace();
                            file = obj;
                            v5.m3298f(fileInputStream);
                            closeable = file;
                            v5.m3298f(closeable);
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            v5.m3298f(fileInputStream);
                            v5.m3298f(file);
                            throw th;
                        }
                    }
                    v5.m3298f(fileInputStream2);
                    closeable = file;
                } catch (FileNotFoundException e3) {
                    e = e3;
                    file = 0;
                } catch (IOException e4) {
                    e = e4;
                    file = 0;
                } catch (Throwable th2) {
                    th = th2;
                    file = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            obj2 = null;
        } catch (IOException e6) {
            e = e6;
            obj = null;
        } catch (Throwable th4) {
            th = th4;
            file = 0;
        }
        v5.m3298f(closeable);
    }

    /* renamed from: e */
    public static void m1054e(Map<String, String> map) {
        map.put("application.state", Integer.toString(ua.m3178a().f3156i.m3495x().f3313a));
    }

    /* renamed from: f */
    public static void m1055f(Map<String, String> map) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        map.put("disk.size.free", Long.toString((Build.VERSION.SDK_INT >= 18 ? statFs.getAvailableBlocksLong() : statFs.getAvailableBlocks()) * (Build.VERSION.SDK_INT >= 18 ? statFs.getBlockSizeLong() : statFs.getBlockSize())));
    }

    /* renamed from: g */
    public static void m1056g(Map<String, String> map) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        map.put("disk.size.total", Long.toString((Build.VERSION.SDK_INT >= 18 ? statFs.getBlockCountLong() : statFs.getBlockCount()) * (Build.VERSION.SDK_INT >= 18 ? statFs.getBlockSizeLong() : statFs.getBlockSize())));
    }

    /* renamed from: h */
    public static void m1057h(Map<String, String> map) {
        ua.m3178a();
        map.put("net.status", Integer.toString(l3.m2032A().ordinal()));
    }

    /* renamed from: i */
    public static void m1058i(Map<String, String> map) {
        map.put("orientation", Integer.toString(ua.m3178a().f3150c.f1268j));
    }
}

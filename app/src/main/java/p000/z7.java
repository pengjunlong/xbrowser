package p000;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class z7 extends ha {
    public z7(ja jaVar) {
        super(jaVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd  */
    @TargetApi(18)
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, Map<String, String>> m3715h(y3 y3Var) {
        int i;
        int i2;
        c3 c3Var;
        Intent registerReceiver;
        long availableBlocks;
        Map<String, String> m3716i;
        HashMap hashMap = new HashMap();
        new HashMap();
        if (y3Var.f3642a) {
            hashMap.put("boot.time", m3716i(Long.toString(System.currentTimeMillis() - SystemClock.elapsedRealtime())));
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 18) {
                hashMap.put("disk.size.total.internal", m3716i(Long.toString(statFs.getAvailableBlocksLong())));
                availableBlocks = statFs.getAvailableBlocksLong();
            } else {
                hashMap.put("disk.size.total.internal", m3716i(Long.toString(statFs.getAvailableBlocks())));
                availableBlocks = statFs.getAvailableBlocks();
            }
            hashMap.put("disk.size.available.internal", m3716i(Long.toString(availableBlocks)));
            c3 c3Var2 = y3Var.f3643b;
            if (c3Var2 != null && !c3Var2.f268a) {
                try {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
                    if (Build.VERSION.SDK_INT >= 18) {
                        hashMap.put("disk.size.total.external", m3716i(Long.toString(statFs2.getAvailableBlocksLong())));
                        m3716i = m3716i(Long.toString(statFs2.getAvailableBlocksLong()));
                    } else {
                        hashMap.put("disk.size.total.external", m3716i(Long.toString(statFs2.getAvailableBlocks())));
                        m3716i = m3716i(Long.toString(statFs2.getAvailableBlocks()));
                    }
                    hashMap.put("disk.size.available.external", m3716i);
                } catch (Exception e) {
                    v4.m3280c(5, "SessionPropertiesFrame", e.getMessage());
                }
            }
            d4.m928a();
            TelephonyManager telephonyManager = (TelephonyManager) q3.m2766a().getSystemService("phone");
            hashMap.put("carrier.name", m3716i(telephonyManager == null ? null : telephonyManager.getNetworkOperatorName()));
            d4.m928a();
            TelephonyManager telephonyManager2 = (TelephonyManager) q3.m2766a().getSystemService("phone");
            hashMap.put("carrier.details", m3716i(telephonyManager2 == null ? null : telephonyManager2.getNetworkOperator()));
        }
        ActivityManager activityManager = (ActivityManager) q3.m2766a().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        Map<String, String> m3716i2 = m3716i(Long.toString(memoryInfo.availMem));
        StringBuilder sb = new StringBuilder("memory.available");
        sb.append(y3Var.f3642a ? ".start" : ".end");
        hashMap.put(sb.toString(), m3716i2);
        if (Build.VERSION.SDK_INT >= 16) {
            Map<String, String> m3716i3 = m3716i(Long.toString(memoryInfo.availMem));
            StringBuilder sb2 = new StringBuilder("memory.total");
            sb2.append(y3Var.f3642a ? ".start" : ".end");
            hashMap.put(sb2.toString(), m3716i3);
        }
        int i3 = -1;
        try {
            registerReceiver = q3.m2766a().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e2) {
            e = e2;
            i = -1;
        }
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("status", -1);
            r1 = intExtra == 2 || intExtra == 5;
            i = registerReceiver.getIntExtra("level", -1);
            try {
                i2 = registerReceiver.getIntExtra("scale", -1);
                i3 = i;
            } catch (Exception e3) {
                e = e3;
                v4.m3280c(5, "SessionPropertiesFrame", "Error getting battery status: ".concat(String.valueOf(e)));
                i3 = i;
                i2 = -1;
                float f = i3 / i2;
                Map<String, String> m3716i4 = m3716i(Boolean.toString(r1));
                StringBuilder sb3 = new StringBuilder("battery.charging");
                sb3.append(y3Var.f3642a ? ".start" : ".end");
                hashMap.put(sb3.toString(), m3716i4);
                Map<String, String> m3716i5 = m3716i(Float.toString(f));
                StringBuilder sb4 = new StringBuilder("battery.remaining");
                sb4.append(y3Var.f3642a ? ".start" : ".end");
                hashMap.put(sb4.toString(), m3716i5);
                c3Var = y3Var.f3643b;
                if (c3Var != null) {
                }
                return hashMap;
            }
            float f2 = i3 / i2;
            Map<String, String> m3716i42 = m3716i(Boolean.toString(r1));
            StringBuilder sb32 = new StringBuilder("battery.charging");
            sb32.append(y3Var.f3642a ? ".start" : ".end");
            hashMap.put(sb32.toString(), m3716i42);
            Map<String, String> m3716i52 = m3716i(Float.toString(f2));
            StringBuilder sb42 = new StringBuilder("battery.remaining");
            sb42.append(y3Var.f3642a ? ".start" : ".end");
            hashMap.put(sb42.toString(), m3716i52);
            c3Var = y3Var.f3643b;
            if (c3Var != null && c3Var.f268a) {
                hashMap.put("instantapp.name", m3716i(c3Var.f269b));
            }
            return hashMap;
        }
        i2 = -1;
        float f22 = i3 / i2;
        Map<String, String> m3716i422 = m3716i(Boolean.toString(r1));
        StringBuilder sb322 = new StringBuilder("battery.charging");
        sb322.append(y3Var.f3642a ? ".start" : ".end");
        hashMap.put(sb322.toString(), m3716i422);
        Map<String, String> m3716i522 = m3716i(Float.toString(f22));
        StringBuilder sb422 = new StringBuilder("battery.remaining");
        sb422.append(y3Var.f3642a ? ".start" : ".end");
        hashMap.put(sb422.toString(), m3716i522);
        c3Var = y3Var.f3643b;
        if (c3Var != null) {
            hashMap.put("instantapp.name", m3716i(c3Var.f269b));
        }
        return hashMap;
    }

    /* renamed from: i */
    public static Map<String, String> m3716i(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("value", str);
        return hashMap;
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.SESSION_PROPERTIES;
    }
}

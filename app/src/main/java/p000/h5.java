package p000;

import android.app.ActivityManager;
import android.content.Context;

/* loaded from: classes.dex */
public final class h5 {
    /* renamed from: a */
    public static ActivityManager.MemoryInfo m1445a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }
}

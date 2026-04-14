package p000;

import android.content.Context;
import android.os.Process;

/* loaded from: classes.dex */
public class o0 {
    /* renamed from: a */
    public static int m2459a(Context context, String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }
}

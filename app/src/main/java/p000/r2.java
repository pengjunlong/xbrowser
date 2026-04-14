package p000;

import java.lang.Thread;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class r2 extends ta<q2> implements Thread.UncaughtExceptionHandler {

    /* renamed from: j */
    public db f2771j;

    /* renamed from: k */
    public boolean f2772k;

    public r2() {
        super("FlurryErrorProvider");
        this.f2771j = new db();
        this.f2772k = false;
        gb m1270a = gb.m1270a();
        synchronized (m1270a.f1467b) {
            m1270a.f1467b.put(this, null);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String message;
        th.printStackTrace();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f2772k) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace == null || stackTrace.length <= 0) {
                message = th.getMessage() != null ? th.getMessage() : "";
            } else {
                StringBuilder sb = new StringBuilder();
                if (th.getMessage() != null) {
                    sb.append(" (");
                    sb.append(th.getMessage());
                    sb.append(")\n");
                }
                message = sb.toString();
            }
            m3070t(new q2(fb.UNCAUGHT_EXCEPTION_ID.f1297a, currentTimeMillis, message, th.getClass().getName(), th, eb.m1050a(), null, this.f2771j.m952b()));
        }
    }

    /* renamed from: w */
    public final void m2841w(String str, long j, String str2, String str3, Throwable th, Map<String, String> map, Map<String, String> map2) {
        m3070t(new q2(str, j, str2, str3, th, map, map2, Collections.emptyList()));
    }
}

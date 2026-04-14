package p000;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class j7 extends ha {

    /* renamed from: e */
    public static final AtomicInteger f1885e = new AtomicInteger(0);

    /* renamed from: j7$a */
    public enum EnumC0400a {
        RECOVERABLE_ERROR(1),
        CAUGHT_EXCEPTION(2),
        UNRECOVERABLE_CRASH(3);


        /* renamed from: a */
        public int f1890a;

        EnumC0400a(int i) {
            this.f1890a = i;
        }
    }

    /* renamed from: j7$b */
    public enum EnumC0401b {
        NO_LOG(0),
        ANDROID_LOG_ATTACHED(2),
        NATIVE_CRASH_ATTACHED(3);


        /* renamed from: a */
        public int f1895a;

        EnumC0401b(int i) {
            this.f1895a = i;
        }
    }

    public j7(ja jaVar) {
        super(jaVar);
    }

    /* renamed from: h */
    public static m2 m1797h(q2 q2Var) {
        EnumC0400a enumC0400a;
        if (q2Var == null) {
            v4.m3291n("StreamingErrorFrame", "Error is null, do not send the frame.");
            return m2.kFlurryEventFailed;
        }
        boolean equals = fb.UNCAUGHT_EXCEPTION_ID.f1297a.equals(q2Var.f2693a);
        List<cb> list = equals ? q2Var.f2700h : null;
        int incrementAndGet = f1885e.incrementAndGet();
        String str = q2Var.f2693a;
        long j = q2Var.f2694b;
        String str2 = q2Var.f2695c;
        String str3 = q2Var.f2696d;
        String m1799j = m1799j(q2Var.f2697e);
        String str4 = q2Var.f2693a;
        if (q2Var.f2697e != null) {
            if (!fb.UNCAUGHT_EXCEPTION_ID.f1297a.equals(str4)) {
                enumC0400a = EnumC0400a.CAUGHT_EXCEPTION;
            }
            enumC0400a = EnumC0400a.UNRECOVERABLE_CRASH;
        } else {
            if (!fb.NATIVE_CRASH.f1297a.equals(str4)) {
                enumC0400a = EnumC0400a.RECOVERABLE_ERROR;
            }
            enumC0400a = EnumC0400a.UNRECOVERABLE_CRASH;
        }
        j7 j7Var = new j7(new k7(incrementAndGet, str, j, str2, str3, m1799j, enumC0400a.f1890a, (q2Var.f2697e == null ? EnumC0401b.NO_LOG : EnumC0401b.ANDROID_LOG_ATTACHED).f1895a, q2Var.f2698f, q2Var.f2699g, db.m950c(), list, "", ""));
        if (equals) {
            e6.m1041a().f1172a.f2093a.m2845c(j7Var);
        } else {
            e6.m1041a().m1042b(j7Var);
        }
        return m2.kFlurryEventRecorded;
    }

    /* renamed from: i */
    public static j7 m1798i(k7 k7Var) {
        return new j7(k7Var);
    }

    /* renamed from: j */
    public static String m1799j(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement);
            sb.append(f6.f1282a);
        }
        if (th.getCause() != null) {
            sb.append(f6.f1282a);
            sb.append("Caused by: ");
            for (StackTraceElement stackTraceElement2 : th.getCause().getStackTrace()) {
                sb.append(stackTraceElement2);
                sb.append(f6.f1282a);
            }
        }
        return sb.toString();
    }

    /* renamed from: k */
    public static AtomicInteger m1800k() {
        return f1885e;
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.ANALYTICS_ERROR;
    }
}

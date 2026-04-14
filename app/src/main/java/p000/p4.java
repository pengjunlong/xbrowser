package p000;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class p4 extends t4<c5> {

    /* renamed from: e */
    public static p4 f2552e;

    public p4() {
        super("HttpRequestManager", TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new r4()));
    }

    /* renamed from: f */
    public static synchronized p4 m2610f() {
        p4 p4Var;
        synchronized (p4.class) {
            if (f2552e == null) {
                f2552e = new p4();
            }
            p4Var = f2552e;
        }
        return p4Var;
    }
}

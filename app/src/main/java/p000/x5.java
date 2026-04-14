package p000;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class x5 implements Runnable {

    /* renamed from: a */
    public PrintStream f3433a;

    /* renamed from: b */
    public PrintWriter f3434b;

    /* renamed from: a */
    public abstract void mo38a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo38a();
        } catch (Throwable th) {
            PrintStream printStream = this.f3433a;
            if (printStream != null) {
                th.printStackTrace(printStream);
            } else {
                PrintWriter printWriter = this.f3434b;
                if (printWriter != null) {
                    th.printStackTrace(printWriter);
                } else {
                    th.printStackTrace();
                }
            }
            v4.m3281d(6, "SafeRunnable", "", th);
            ua.m3178a().f3163p.m3488w("SafeRunnableException", "Exception caught by SafeRunnable", th);
        }
    }
}

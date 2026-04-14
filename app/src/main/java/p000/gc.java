package p000;

import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class gc {

    /* renamed from: a */
    public static HandlerThread f1469a;

    /* renamed from: b */
    public static ExecutorService f1470b;

    static {
        HandlerThread handlerThread = new HandlerThread("BackgroundHandler", 1);
        f1469a = handlerThread;
        handlerThread.start();
        f1470b = Executors.newCachedThreadPool();
    }

    /* renamed from: a */
    public static void m1272a(Runnable runnable) {
        f1470b.execute(runnable);
    }
}

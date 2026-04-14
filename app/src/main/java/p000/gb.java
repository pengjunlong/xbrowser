package p000;

import java.lang.Thread;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class gb {

    /* renamed from: c */
    public static gb f1465c;

    /* renamed from: b */
    public final Map<Thread.UncaughtExceptionHandler, Void> f1467b = new WeakHashMap();

    /* renamed from: a */
    public final Thread.UncaughtExceptionHandler f1466a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: gb$a */
    public final class C0330a implements Thread.UncaughtExceptionHandler {
        public C0330a() {
        }

        public /* synthetic */ C0330a(gb gbVar, byte b) {
            this();
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            Iterator<Thread.UncaughtExceptionHandler> it = gb.this.m1271b().iterator();
            while (it.hasNext()) {
                try {
                    it.next().uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = gb.this.f1466a;
            if (uncaughtExceptionHandler != null) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public gb() {
        Thread.setDefaultUncaughtExceptionHandler(new C0330a(this, (byte) 0));
    }

    /* renamed from: a */
    public static synchronized gb m1270a() {
        gb gbVar;
        synchronized (gb.class) {
            if (f1465c == null) {
                f1465c = new gb();
            }
            gbVar = f1465c;
        }
        return gbVar;
    }

    /* renamed from: b */
    public final Set<Thread.UncaughtExceptionHandler> m1271b() {
        Set<Thread.UncaughtExceptionHandler> keySet;
        synchronized (this.f1467b) {
            keySet = this.f1467b.keySet();
        }
        return keySet;
    }
}

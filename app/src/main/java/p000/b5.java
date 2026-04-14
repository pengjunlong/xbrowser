package p000;

import java.util.Timer;
import java.util.TimerTask;
import p000.c5.C0061a;

/* loaded from: classes.dex */
public final class b5 {

    /* renamed from: a */
    public Timer f195a;

    /* renamed from: b */
    public C0047a f196b;

    /* renamed from: c */
    public c5 f197c;

    /* renamed from: b5$a */
    public class C0047a extends TimerTask {
        public C0047a() {
        }

        public /* synthetic */ C0047a(b5 b5Var, byte b) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            v4.m3280c(3, "HttpRequestTimeoutTimer", "HttpRequest timed out. Cancelling.");
            c5 c5Var = b5.this.f197c;
            v4.m3280c(3, "HttpStreamRequest", "Timeout (" + (System.currentTimeMillis() - c5Var.f284q) + "MS) for url: " + c5Var.f274g);
            c5Var.f285r = 629;
            c5Var.f290w = true;
            c5Var.m390c();
            v4.m3280c(3, "HttpStreamRequest", "Cancelling http request: " + c5Var.f274g);
            synchronized (c5Var.f273f) {
                c5Var.f282o = true;
            }
            if (c5Var.f281n) {
                return;
            }
            c5Var.f281n = true;
            if (c5Var.f280m != null) {
                c5Var.new C0061a().start();
            }
        }
    }

    public b5(c5 c5Var) {
        this.f197c = c5Var;
    }

    /* renamed from: a */
    public final synchronized void m293a() {
        if (this.f195a != null) {
            this.f195a.cancel();
            this.f195a = null;
            v4.m3280c(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer stopped.");
        }
        this.f196b = null;
    }

    /* renamed from: b */
    public final synchronized void m294b(long j) {
        byte b = 0;
        if (this.f195a != null) {
            m293a();
        }
        this.f195a = new Timer("HttpRequestTimeoutTimer");
        C0047a c0047a = new C0047a(this, b);
        this.f196b = c0047a;
        this.f195a.schedule(c0047a, j);
        v4.m3280c(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer started: " + j + "MS");
    }
}

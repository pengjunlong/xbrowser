package p000;

import android.app.Activity;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.Map;
import p000.g5;

/* loaded from: classes.dex */
public final class i5 {

    /* renamed from: i */
    public static i5 f1677i;

    /* renamed from: a */
    public g5.InterfaceC0328b f1678a;

    /* renamed from: b */
    public e5 f1679b;

    /* renamed from: d */
    public boolean f1681d = false;

    /* renamed from: e */
    public long f1682e = 0;

    /* renamed from: f */
    public long f1683f = 0;

    /* renamed from: g */
    public int f1684g = 0;

    /* renamed from: h */
    public boolean f1685h = false;

    /* renamed from: c */
    public Map<String, e5> f1680c = new HashMap();

    /* renamed from: i5$a */
    public class C0376a implements g5.InterfaceC0328b {

        /* renamed from: i5$a$a */
        public class a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            public final /* synthetic */ Activity f1687a;

            public a(Activity activity) {
                this.f1687a = activity;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                e5 e5Var;
                this.f1687a.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                i5 i5Var = i5.this;
                if (!i5Var.f1681d || (e5Var = i5Var.f1679b) == null) {
                    return;
                }
                double nanoTime = System.nanoTime() - i5.this.f1682e;
                Double.isNaN(nanoTime);
                e5Var.f1170h = (long) (nanoTime / 1000000.0d);
                v4.m3280c(3, "ScreenTimeMonitor", "Start timed event for activity: " + i5.this.f1679b.f1164b);
                e5 e5Var2 = i5.this.f1679b;
                if (e5Var2.f1168f) {
                    return;
                }
                v4.m3280c(4, "ActivityScreenData", "Start timed activity event: " + e5Var2.f1164b);
                String str = e5Var2.f1163a;
                String str2 = e5Var2.f1165c;
                if (str2 != null) {
                    e5Var2.f1167e.put("fl.previous.screen", str2);
                }
                e5Var2.f1167e.put("fl.current.screen", e5Var2.f1164b);
                e5Var2.f1167e.put("fl.resume.time", Long.toString(e5Var2.f1169g));
                e5Var2.f1167e.put("fl.layout.time", Long.toString(e5Var2.f1170h));
                k2.m1866f(str, e5Var2.f1167e, true);
                e5Var2.f1168f = true;
            }
        }

        public C0376a() {
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: a */
        public final void mo1161a() {
            i5.this.f1682e = System.nanoTime();
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: b */
        public final void mo1162b(Activity activity) {
            e5 e5Var;
            i5 i5Var = i5.this;
            if (!i5Var.f1681d || (e5Var = i5Var.f1679b) == null) {
                return;
            }
            double nanoTime = System.nanoTime() - i5.this.f1682e;
            Double.isNaN(nanoTime);
            e5Var.f1169g = (long) (nanoTime / 1000000.0d);
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: c */
        public final void mo1163c(Activity activity) {
            e5 remove = i5.this.f1680c.remove(activity.toString());
            i5.this.f1685h = activity.isChangingConfigurations();
            i5 i5Var = i5.this;
            int i = i5Var.f1684g - 1;
            i5Var.f1684g = i;
            if (i == 0 && !i5Var.f1685h) {
                v4.m3280c(3, "ScreenTimeMonitor", "onBackground for activity: " + activity.toString());
                long nanoTime = System.nanoTime();
                i5 i5Var2 = i5.this;
                double d = nanoTime - i5Var2.f1683f;
                Double.isNaN(d);
                long j = (long) (d / 1000000.0d);
                i5Var2.f1683f = nanoTime;
                if (i5Var2.f1681d) {
                    i5.m1601b("fl.foreground.time", activity.getClass().getSimpleName(), j);
                }
            }
            if (!i5.this.f1681d || remove == null) {
                return;
            }
            v4.m3280c(3, "ScreenTimeMonitor", "End timed event: " + remove.f1164b);
            if (remove.f1168f) {
                v4.m3280c(4, "ActivityScreenData", "End timed activity event: " + remove.f1164b);
                String str = remove.f1163a;
                double nanoTime2 = (double) (System.nanoTime() - remove.f1166d);
                Double.isNaN(nanoTime2);
                remove.f1167e.put("fl.duration", Long.toString((long) (nanoTime2 / 1000000.0d)));
                k2.m1863c(str, remove.f1167e);
                remove.f1168f = false;
            }
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: d */
        public final void mo1164d(Activity activity) {
            v4.m3280c(3, "ScreenTimeMonitor", "onActivityStarted for activity: " + activity.toString());
            i5 i5Var = i5.this;
            e5 e5Var = i5Var.f1679b;
            i5Var.f1679b = new e5(activity.getClass().getSimpleName(), e5Var == null ? null : e5Var.f1164b);
            i5.this.f1680c.put(activity.toString(), i5.this.f1679b);
            i5 i5Var2 = i5.this;
            int i = i5Var2.f1684g + 1;
            i5Var2.f1684g = i;
            if (i == 1 && !i5Var2.f1685h) {
                v4.m3280c(3, "ScreenTimeMonitor", "onForeground for activity: " + activity.toString());
                long nanoTime = System.nanoTime();
                i5 i5Var3 = i5.this;
                double d = nanoTime - i5Var3.f1683f;
                Double.isNaN(d);
                long j = (long) (d / 1000000.0d);
                i5Var3.f1683f = nanoTime;
                i5Var3.f1682e = nanoTime;
                if (i5Var3.f1681d) {
                    i5.m1601b("fl.background.time", activity.getClass().getSimpleName(), j);
                }
            }
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new a(activity));
        }
    }

    /* renamed from: a */
    public static synchronized i5 m1600a() {
        i5 i5Var;
        synchronized (i5.class) {
            if (f1677i == null) {
                f1677i = new i5();
            }
            i5Var = f1677i;
        }
        return i5Var;
    }

    /* renamed from: b */
    public static /* synthetic */ void m1601b(String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.current.screen", str2);
        hashMap.put(str, Long.toString(j));
        k2.m1865e("Flurry.ForegroundTime", hashMap);
    }

    /* renamed from: c */
    public final void m1602c() {
        if (this.f1678a != null) {
            return;
        }
        v4.m3280c(3, "ScreenTimeMonitor", "Register Screen Time metrics.");
        long nanoTime = System.nanoTime();
        this.f1683f = nanoTime;
        this.f1682e = nanoTime;
        this.f1678a = new C0376a();
        g5.m1262a().m1264c(this.f1678a);
    }
}

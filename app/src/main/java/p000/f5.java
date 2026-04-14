package p000;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.Map;
import p000.g5;

/* loaded from: classes.dex */
public final class f5 {

    /* renamed from: h */
    public static f5 f1270h;

    /* renamed from: i */
    public static final long f1271i = System.nanoTime();

    /* renamed from: a */
    public long f1272a;

    /* renamed from: b */
    public long f1273b;

    /* renamed from: c */
    public long f1274c;

    /* renamed from: e */
    public g5.InterfaceC0328b f1276e;

    /* renamed from: f */
    public boolean f1277f = false;

    /* renamed from: g */
    public boolean f1278g = false;

    /* renamed from: d */
    public Map<String, String> f1275d = new HashMap();

    /* renamed from: f5$a */
    public class C0301a implements g5.InterfaceC0328b {

        /* renamed from: f5$a$a */
        public class a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            public final /* synthetic */ Activity f1280a;

            public a(Activity activity) {
                this.f1280a = activity;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f1280a.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                f5 f5Var = f5.this;
                this.f1280a.getApplication();
                f5.m1153d(f5Var);
                f5.this.m1159c(this.f1280a, "onGlobalLayout", "fl.layout.time", "fl.layout.runtime.memory", "fl.layout.system.memory");
                f5.m1155g(f5.this);
                if (f5.this.f1277f) {
                    f5.this.m1160f();
                }
            }
        }

        public C0301a() {
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: a */
        public final void mo1161a() {
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: b */
        public final void mo1162b(Activity activity) {
            f5.this.m1159c(activity, "onActivityResumed", "fl.resume.time", "fl.resume.runtime.memory", "fl.resume.system.memory");
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: c */
        public final void mo1163c(Activity activity) {
        }

        @Override // p000.g5.InterfaceC0328b
        /* renamed from: d */
        public final void mo1164d(Activity activity) {
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new a(activity));
        }
    }

    /* renamed from: a */
    public static synchronized f5 m1152a() {
        f5 f5Var;
        synchronized (f5.class) {
            if (f1270h == null) {
                f1270h = new f5();
            }
            f5Var = f1270h;
        }
        return f5Var;
    }

    /* renamed from: d */
    public static /* synthetic */ void m1153d(f5 f5Var) {
        if (f5Var.f1276e != null) {
            g5 m1262a = g5.m1262a();
            g5.InterfaceC0328b interfaceC0328b = f5Var.f1276e;
            synchronized (m1262a.f1459b) {
                m1262a.f1459b.remove(interfaceC0328b);
            }
            f5Var.f1276e = null;
        }
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m1155g(f5 f5Var) {
        f5Var.f1278g = true;
        return true;
    }

    /* renamed from: b */
    public final void m1158b(Context context, Cursor cursor) {
        if (this.f1276e != null) {
            return;
        }
        if (cursor != null) {
            cursor.moveToFirst();
            this.f1272a = cursor.getLong(0);
            this.f1273b = cursor.getLong(1);
            this.f1274c = cursor.getLong(2);
            cursor.close();
        } else {
            Runtime runtime = Runtime.getRuntime();
            ActivityManager.MemoryInfo m1445a = h5.m1445a(context);
            this.f1272a = f1271i;
            this.f1273b = runtime.totalMemory() - runtime.freeMemory();
            this.f1274c = m1445a.totalMem - m1445a.availMem;
        }
        StringBuilder sb = new StringBuilder("Registered with Content Provider: ");
        sb.append(cursor != null);
        sb.append(", start time: ");
        sb.append(this.f1272a);
        sb.append(", runtime memory: ");
        sb.append(this.f1273b);
        sb.append(", system memory: ");
        sb.append(this.f1274c);
        v4.m3280c(3, "ColdStartMonitor", sb.toString());
        this.f1276e = new C0301a();
        g5.m1262a().m1264c(this.f1276e);
    }

    /* renamed from: c */
    public final void m1159c(Context context, String str, String str2, String str3, String str4) {
        double nanoTime = System.nanoTime() - this.f1272a;
        Double.isNaN(nanoTime);
        long j = (long) (nanoTime / 1000000.0d);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.totalMemory() - runtime.freeMemory();
        long j2 = freeMemory - this.f1273b;
        if (j2 < 0) {
            j2 = 0;
        }
        ActivityManager.MemoryInfo m1445a = h5.m1445a(context);
        long j3 = m1445a.totalMem - m1445a.availMem;
        long j4 = j3 - this.f1274c;
        long j5 = j4 >= 0 ? j4 : 0L;
        v4.m3280c(3, "ColdStartMonitor", str + " time: " + j + ", runtime memory usage: " + freeMemory + ", system memory usage: " + j3);
        this.f1275d.put(str2, Long.toString(j));
        this.f1275d.put(str3, Long.toString(j2));
        this.f1275d.put(str4, Long.toString(j5));
    }

    /* renamed from: f */
    public final synchronized void m1160f() {
        if (this.f1275d.isEmpty()) {
            return;
        }
        v4.m3280c(4, "ColdStartMonitor", "Log Cold Start time event: " + this.f1275d);
        k2.m1865e("Flurry.ColdStartTime", this.f1275d);
        this.f1275d.clear();
    }
}

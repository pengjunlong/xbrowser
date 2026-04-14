package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class g5 {

    /* renamed from: c */
    public static g5 f1457c;

    /* renamed from: a */
    public Application.ActivityLifecycleCallbacks f1458a;

    /* renamed from: b */
    public final List<InterfaceC0328b> f1459b = new ArrayList();

    /* renamed from: g5$a */
    public class C0327a implements Application.ActivityLifecycleCallbacks {
        public C0327a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            v4.m3280c(3, "PerformanceMonitor", "onActivityPaused for activity: " + activity.toString());
            Iterator<InterfaceC0328b> it = g5.this.f1459b.iterator();
            while (it.hasNext()) {
                it.next().mo1161a();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            v4.m3280c(3, "PerformanceMonitor", "onActivityResumed for activity: " + activity.toString());
            Iterator<InterfaceC0328b> it = g5.this.f1459b.iterator();
            while (it.hasNext()) {
                it.next().mo1162b(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            v4.m3280c(3, "PerformanceMonitor", "onActivityStarted for activity: " + activity.toString());
            Iterator<InterfaceC0328b> it = g5.this.f1459b.iterator();
            while (it.hasNext()) {
                it.next().mo1164d(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            v4.m3280c(3, "PerformanceMonitor", "onActivityStopped for activity: " + activity.toString());
            Iterator<InterfaceC0328b> it = g5.this.f1459b.iterator();
            while (it.hasNext()) {
                it.next().mo1163c(activity);
            }
        }
    }

    /* renamed from: g5$b */
    public interface InterfaceC0328b {
        /* renamed from: a */
        void mo1161a();

        /* renamed from: b */
        void mo1162b(Activity activity);

        /* renamed from: c */
        void mo1163c(Activity activity);

        /* renamed from: d */
        void mo1164d(Activity activity);
    }

    /* renamed from: a */
    public static synchronized g5 m1262a() {
        g5 g5Var;
        synchronized (g5.class) {
            if (f1457c == null) {
                f1457c = new g5();
            }
            g5Var = f1457c;
        }
        return g5Var;
    }

    /* renamed from: b */
    public final void m1263b(Context context, Cursor cursor) {
        if (this.f1458a == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                f5.m1152a().m1158b(applicationContext, cursor);
                i5.m1600a().m1602c();
                C0327a c0327a = new C0327a();
                this.f1458a = c0327a;
                ((Application) applicationContext).registerActivityLifecycleCallbacks(c0327a);
            }
        }
    }

    /* renamed from: c */
    public final void m1264c(InterfaceC0328b interfaceC0328b) {
        synchronized (this.f1459b) {
            this.f1459b.add(interfaceC0328b);
        }
    }
}

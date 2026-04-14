package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import p000.e3;

/* loaded from: classes.dex */
public final class f3 extends ta<e3> implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: l */
    public static String f1267l;

    /* renamed from: j */
    public int f1268j;

    /* renamed from: k */
    public final Set<String> f1269k;

    public f3() {
        super("ApplicationLifecycleProvider");
        this.f1268j = 0;
        Application application = (Application) q3.m2766a();
        if (application != null) {
            this.f1268j = application.getResources().getConfiguration().orientation;
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this);
        } else {
            v4.m3280c(6, "ApplicationLifecycleProvider", "Context is null when initializing.");
        }
        this.f1269k = new HashSet();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m1151x(activity, e3.EnumC0282a.CREATED);
        synchronized (this) {
            if (f1267l == null) {
                f1267l = activity.getClass().getName();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m1151x(activity, e3.EnumC0282a.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m1151x(activity, e3.EnumC0282a.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m1151x(activity, e3.EnumC0282a.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m1151x(activity, e3.EnumC0282a.SAVE_STATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f1269k.add(activity.toString());
        m1151x(activity, e3.EnumC0282a.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f1269k.remove(activity.toString());
        m1151x(activity, e3.EnumC0282a.STOPPED);
        if (this.f1269k.isEmpty()) {
            m1151x(activity, e3.EnumC0282a.APP_BACKGROUND);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        if (this.f1268j != i) {
            this.f1268j = i;
            Bundle bundle = new Bundle();
            bundle.putInt("orientation_name", this.f1268j);
            m3070t(new e3(e3.EnumC0282a.APP_ORIENTATION_CHANGE, bundle));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        m1150w(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        m1150w(i);
    }

    /* renamed from: w */
    public final void m1150w(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("trim_memory_level", i);
        m3070t(new e3(e3.EnumC0282a.TRIM_MEMORY, bundle));
    }

    /* renamed from: x */
    public final void m1151x(Activity activity, e3.EnumC0282a enumC0282a) {
        Bundle bundle = new Bundle();
        bundle.putString("activity_name", activity.getLocalClassName());
        e3 e3Var = new e3(enumC0282a, bundle);
        e3Var.f1148c = new WeakReference<>(activity);
        m3070t(e3Var);
    }
}

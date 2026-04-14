package p000;

import android.app.Activity;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class e3 {

    /* renamed from: a */
    public final EnumC0282a f1146a;

    /* renamed from: b */
    public final Bundle f1147b;

    /* renamed from: c */
    public WeakReference<Activity> f1148c;

    /* renamed from: e3$a */
    public enum EnumC0282a {
        CREATED,
        STARTED,
        RESUMED,
        PAUSED,
        STOPPED,
        DESTROYED,
        SAVE_STATE,
        APP_ORIENTATION_CHANGE,
        APP_BACKGROUND,
        TRIM_MEMORY
    }

    public e3(EnumC0282a enumC0282a, Bundle bundle) {
        this.f1146a = enumC0282a;
        this.f1147b = bundle;
    }
}

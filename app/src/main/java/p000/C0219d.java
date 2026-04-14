package p000;

import android.app.Activity;

/* renamed from: d */
/* loaded from: classes.dex */
public class C0219d {

    /* renamed from: d$a */
    public interface a {
        /* renamed from: a */
        void mo155a(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m901a(Activity activity, String[] strArr, int i) {
        if (activity instanceof a) {
            ((a) activity).mo155a(i);
        }
        activity.requestPermissions(strArr, i);
    }
}

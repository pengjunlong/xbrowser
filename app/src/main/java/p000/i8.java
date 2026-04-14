package p000;

import android.app.Activity;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p000.e3;

/* loaded from: classes.dex */
public final class i8 implements va<e3> {
    /* renamed from: b */
    public static void m1610b(Activity activity) {
        Bundle extras;
        String str;
        if (activity == null) {
            v4.m3280c(3, "LifecycleObserver", "Activity null adding Launch Options");
            return;
        }
        if (!(activity instanceof Activity) || (extras = activity.getIntent().getExtras()) == null) {
            return;
        }
        v4.m3280c(3, "LifecycleObserver", "Launch Options Bundle is present " + extras.toString());
        for (String str2 : extras.keySet()) {
            if (str2 != null) {
                Object obj = extras.get(str2);
                String obj2 = obj != null ? obj.toString() : "null";
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj2);
                if (str2 == null || str2.isEmpty()) {
                    str = "Launch option key is empty, do not send the frame.";
                } else if (arrayList.size() == 0) {
                    str = "Launch option values is empty, do not send the frame.";
                } else {
                    e6.m1041a().m1042b(new n9(new o9(str2, arrayList)));
                    v4.m3280c(3, "LifecycleObserver", "Launch options Key: " + str2 + ". Its value: " + obj2);
                }
                v4.m3280c(2, "LaunchOptionsFrame", str);
                v4.m3280c(3, "LifecycleObserver", "Launch options Key: " + str2 + ". Its value: " + obj2);
            }
        }
    }

    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(e3 e3Var) {
        Bundle bundle;
        e3 e3Var2 = e3Var;
        if (e3.EnumC0282a.APP_ORIENTATION_CHANGE.equals(e3Var2.f1146a) && (bundle = e3Var2.f1147b) != null && bundle.containsKey("orientation_name")) {
            int i = bundle.getInt("orientation_name");
            x8.m3493h(i);
            v4.m3280c(5, "LifecycleObserver", e3Var2.f1146a.name() + " orientation: " + i);
        }
        if (e3.EnumC0282a.CREATED.equals(e3Var2.f1146a)) {
            WeakReference<Activity> weakReference = e3Var2.f1148c;
            if (weakReference != null) {
                m1610b(weakReference.get());
                return;
            }
            v4.m3280c(3, "LifecycleObserver", "Activity reference null on " + e3Var2.f1146a.name());
        }
    }
}

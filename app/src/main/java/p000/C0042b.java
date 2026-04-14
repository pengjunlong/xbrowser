package p000;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* renamed from: b */
/* loaded from: classes.dex */
public class C0042b extends o0 {

    /* renamed from: b$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String[] f179a;

        /* renamed from: b */
        public final /* synthetic */ Activity f180b;

        /* renamed from: c */
        public final /* synthetic */ int f181c;

        public a(String[] strArr, Activity activity, int i) {
            this.f179a = strArr;
            this.f180b = activity;
            this.f181c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f179a.length];
            PackageManager packageManager = this.f180b.getPackageManager();
            String packageName = this.f180b.getPackageName();
            int length = this.f179a.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f179a[i], packageName);
            }
            ((b) this.f180b).onRequestPermissionsResult(this.f181c, this.f179a, iArr);
        }
    }

    /* renamed from: b$b */
    public interface b {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* renamed from: b */
    public static void m252b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            C0058c.m372a(activity);
        } else {
            activity.finish();
        }
    }

    /* renamed from: c */
    public static void m253c(Activity activity, String[] strArr, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            C0219d.m901a(activity, strArr, i);
        } else if (activity instanceof b) {
            new Handler(Looper.getMainLooper()).post(new a(strArr, activity, i));
        }
    }
}

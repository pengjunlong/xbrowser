package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class v8 extends ha {
    public v8(ja jaVar) {
        super(jaVar);
    }

    /* renamed from: h */
    public static void m3306h() {
        String m1040b = e4.m1038a().m1040b();
        String str = e4.m1038a().f1161a;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Context m2766a = q3.m2766a();
        int i = 0;
        try {
            i = m2766a.getPackageManager().getPackageInfo(m2766a.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        e6.m1041a().m1042b(new v8(new w8(m1040b, str, String.valueOf(i), s5.m2977a(q3.m2766a()))));
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.APP_INFO;
    }
}

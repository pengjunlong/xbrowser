package p000;

import android.os.Bundle;

/* loaded from: classes.dex */
public class l0 {
    /* renamed from: a */
    public static Bundle m2029a(k0 k0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", k0Var.m1859e());
        bundle.putCharSequence("label", k0Var.m1858d());
        bundle.putCharSequenceArray("choices", k0Var.m1856b());
        bundle.putBoolean("allowFreeFormInput", k0Var.m1855a());
        bundle.putBundle("extras", k0Var.m1857c());
        return bundle;
    }

    /* renamed from: b */
    public static Bundle[] m2030b(k0[] k0VarArr) {
        if (k0VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[k0VarArr.length];
        for (int i = 0; i < k0VarArr.length; i++) {
            bundleArr[i] = m2029a(k0VarArr[i]);
        }
        return bundleArr;
    }
}

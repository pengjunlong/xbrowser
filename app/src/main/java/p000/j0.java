package p000;

import android.app.RemoteInput;

/* loaded from: classes.dex */
public class j0 {
    /* renamed from: a */
    public static RemoteInput[] m1783a(k0[] k0VarArr) {
        if (k0VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[k0VarArr.length];
        for (int i = 0; i < k0VarArr.length; i++) {
            k0 k0Var = k0VarArr[i];
            remoteInputArr[i] = new RemoteInput.Builder(k0Var.m1859e()).setLabel(k0Var.m1858d()).setChoices(k0Var.m1856b()).setAllowFreeFormInput(k0Var.m1855a()).addExtras(k0Var.m1857c()).build();
        }
        return remoteInputArr;
    }
}

package p000;

/* loaded from: classes.dex */
public final class q8 implements va<w3> {

    /* renamed from: q8$a */
    public static /* synthetic */ class C0544a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2706a;

        static {
            int[] iArr = new int[v3.m3277a().length];
            f2706a = iArr;
            try {
                iArr[v3.f3242b - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2706a[v3.f3241a - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(w3 w3Var) {
        w3 w3Var2 = w3Var;
        int i = C0544a.f2706a[w3Var2.f3292e - 1];
        if (i == 1) {
            k2.m1865e(w3Var2.f3288a, w3Var2.f3289b);
            v4.m3280c(4, "SDKLogObserver", "Log SDK internal events. " + w3Var2.f3288a + "SDKLogProvider");
            return;
        }
        if (i != 2) {
            return;
        }
        k2.m1867g(w3Var2.f3288a, w3Var2.f3290c, w3Var2.f3291d, w3Var2.f3289b);
        v4.m3280c(4, "SDKLogObserver", "Log SDK internal errors. " + w3Var2.f3290c + "SDKLogProvider");
    }
}

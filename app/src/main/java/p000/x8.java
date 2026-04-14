package p000;

/* loaded from: classes.dex */
public final class x8 extends ha {

    /* renamed from: e */
    public static int f3458e;

    public x8(ja jaVar) {
        super(jaVar);
    }

    /* renamed from: h */
    public static void m3493h(int i) {
        if (i == 0 || f3458e == i) {
            return;
        }
        f3458e = i;
        e6.m1041a().m1042b(new x8(new y8(i)));
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.APP_ORIENTATION;
    }
}

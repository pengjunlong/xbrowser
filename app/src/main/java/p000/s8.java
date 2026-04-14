package p000;

/* loaded from: classes.dex */
public final class s8 implements va<y3> {
    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(y3 y3Var) {
        y3 y3Var2 = y3Var;
        v4.m3280c(3, "SessionPropertyObserver", "Log session property frame");
        if (y3Var2 == null) {
            v4.m3280c(2, "SessionPropertiesFrame", "Session property data is null, do not send the frame.");
        } else {
            e6.m1041a().m1042b(new z7(new a8(z7.m3715h(y3Var2))));
        }
    }
}

package p000;

/* loaded from: classes.dex */
public final class j8 implements va<g3> {
    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(g3 g3Var) {
        g3 g3Var2 = g3Var;
        String str = g3Var2.f1429a;
        String str2 = g3Var2.f1430b;
        if ((str == null || str.isEmpty()) && (str2 == null || str2.isEmpty())) {
            v4.m3280c(2, "LocaleFrame", "Locale is empty, do not send the frame.");
        } else {
            e6.m1041a().m1042b(new p7(new q7(str, str2)));
        }
        v4.m3280c(4, "LocaleObserver", "Locale language: " + g3Var2.f1429a + ". Locale country: " + g3Var2.f1430b);
    }
}

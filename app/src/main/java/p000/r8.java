package p000;

import p000.f6;

/* loaded from: classes.dex */
public final class r8 implements va<t2> {
    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(t2 t2Var) {
        t2 t2Var2 = t2Var;
        if (t2Var2 == null) {
            v4.m3280c(2, "SessionInfoFrame", "Session info data is null, do not send the frame.");
        } else {
            e4.m1038a();
            int i = f6.EnumC0302a.AGENT_REPORT_TYPE_MAIN_DEVICE.f1287a;
            c3 c3Var = t2Var2.f3011d;
            if (c3Var != null && c3Var.f268a) {
                i = f6.EnumC0302a.AGENT_REPORT_TYPE_INSTANT_APP.f1287a;
            }
            e6.m1041a().m1042b(new ea(new fa(t2Var2.f3008a, i, t2Var2.f3009b, t2Var2.f3010c)));
        }
        v4.m3280c(4, "SessionInfoObserver", "SessionInfoData".concat(String.valueOf(t2Var2)));
    }
}

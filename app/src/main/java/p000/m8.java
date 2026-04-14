package p000;

/* loaded from: classes.dex */
public final class m8 implements va<m3> {

    /* renamed from: a */
    public String f2230a;

    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(m3 m3Var) {
        m3 m3Var2 = m3Var;
        String str = m3Var2.f2209a;
        boolean z = m3Var2.f2210b;
        if (str == null || str.equals(this.f2230a) || !z) {
            return;
        }
        ua.m3178a().f3163p.m3487g("Log Notification Frame");
        this.f2230a = str;
        e6.m1041a().m1042b(new r9(new s9(str, z)));
    }
}

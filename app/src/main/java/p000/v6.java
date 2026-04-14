package p000;

import p000.x6;

/* loaded from: classes.dex */
public final class v6 implements x6 {

    /* renamed from: g */
    public int f3247g = 0;

    @Override // p000.x6
    /* renamed from: a */
    public final void mo3304a() {
        this.f3247g = 0;
    }

    @Override // p000.x6
    /* renamed from: b */
    public final x6.C0698a mo3305b(ka kaVar) {
        if (kaVar.mo55a().equals(ia.FLUSH_FRAME)) {
            return new x6.C0698a(x6.EnumC0699b.DO_NOT_DROP, new t7(new u7(this.f3247g)));
        }
        if (!kaVar.mo55a().equals(ia.ANALYTICS_ERROR)) {
            return x6.f3435a;
        }
        if (fb.UNCAUGHT_EXCEPTION_ID.f1297a.equals(((k7) kaVar.mo1454b()).f1953b)) {
            return x6.f3435a;
        }
        int i = this.f3247g;
        this.f3247g = i + 1;
        return i >= 50 ? x6.f3440f : x6.f3435a;
    }
}

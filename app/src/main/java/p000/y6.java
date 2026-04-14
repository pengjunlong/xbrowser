package p000;

import java.util.HashSet;
import java.util.Set;
import p000.x6;

/* loaded from: classes.dex */
public final class y6 implements x6 {

    /* renamed from: g */
    public static final Set<String> f3650g = new HashSet();

    @Override // p000.x6
    /* renamed from: a */
    public final void mo3304a() {
    }

    @Override // p000.x6
    /* renamed from: b */
    public final x6.C0698a mo3305b(ka kaVar) {
        if (!kaVar.mo55a().equals(ia.ORIGIN_ATTRIBUTE)) {
            return x6.f3435a;
        }
        String str = ((v9) kaVar.mo1454b()).f3248a;
        if (f3650g.size() < 10 || f3650g.contains(str)) {
            f3650g.add(str);
            return x6.f3435a;
        }
        v4.m3292o("OriginAttributeDropRule", "MaxOrigins exceeded: " + f3650g.size());
        return x6.f3438d;
    }
}

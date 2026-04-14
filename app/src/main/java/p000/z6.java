package p000;

import java.util.HashSet;
import java.util.Set;
import p000.x6;

/* loaded from: classes.dex */
public final class z6 implements x6 {

    /* renamed from: g */
    public static final Set<String> f3769g = new HashSet();

    @Override // p000.x6
    /* renamed from: a */
    public final void mo3304a() {
        f3769g.clear();
    }

    @Override // p000.x6
    /* renamed from: b */
    public final x6.C0698a mo3305b(ka kaVar) {
        if (!kaVar.mo55a().equals(ia.SESSION_PROPERTIES_PARAMS)) {
            return x6.f3435a;
        }
        String str = ((y7) kaVar.mo1454b()).f3651a;
        if (f3769g.size() < 10 || f3769g.contains(str)) {
            f3769g.add(str);
            return x6.f3435a;
        }
        v4.m3292o("SessionPropertiesParamsDropRule", "MaxSessionPropertiesParams exceeded: 10");
        return x6.f3438d;
    }
}

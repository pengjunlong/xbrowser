package p000;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class o8 implements va<o3> {
    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(o3 o3Var) {
        o3 o3Var2 = o3Var;
        String str = o3Var2.f2465a;
        String str2 = o3Var2.f2466b;
        Map map = o3Var2.f2467c;
        if (map == null) {
            map = new HashMap();
        }
        map.put("fl.origin.attribute.version", str2);
        if (map.size() > 10) {
            int size = map.size();
            v4.m3291n("OriginAttributeFrame", "MaxOriginParams exceeded: ".concat(String.valueOf(size)));
            map.clear();
            map.put("fl.parameter.limit.exceeded", String.valueOf(size));
        }
        e6.m1041a().m1042b(new t9(new v9(str, map)));
        v4.m3280c(4, "OriginAttributeObserver", "Origin attribute name: " + o3Var2.f2465a + ". Origin attribute version: " + o3Var2.f2466b + ". Origin attribute params: " + o3Var2.f2467c);
    }
}

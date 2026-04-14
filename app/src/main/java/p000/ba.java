package p000;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ba extends ga {

    /* renamed from: a */
    public final Map<b3, String> f215a;

    /* renamed from: b */
    public final boolean f216b;

    public ba(Map<b3, String> map, boolean z) {
        this.f215a = new HashMap(map);
        this.f216b = z;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<b3, String> entry : this.f215a.entrySet()) {
            jSONObject2.put(entry.getKey().name(), entry.getValue());
        }
        jSONObject.put("fl.reported.id", jSONObject2);
        jSONObject.put("fl.ad.tracking", this.f216b);
        return jSONObject;
    }
}

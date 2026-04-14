package p000;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e9 extends ga {

    /* renamed from: a */
    public boolean f1184a;

    /* renamed from: b */
    public Map<String, String> f1185b;

    public e9(boolean z, Map<String, String> map) {
        this.f1184a = z;
        this.f1185b = map;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.consent.isGdprScope", this.f1184a);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry : this.f1185b.entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("fl.consent.strings", jSONObject2);
        return jSONObject;
    }
}

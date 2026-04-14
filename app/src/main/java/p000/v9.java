package p000;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v9 extends ga {

    /* renamed from: a */
    public final String f3248a;

    /* renamed from: b */
    public final Map<String, String> f3249b;

    public v9(String str, Map<String, String> map) {
        this.f3248a = str;
        this.f3249b = map == null ? new HashMap<>() : map;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject m3368a = w5.m3368a(this.f3249b);
        jSONObject.put("fl.origin.attribute.name", this.f3248a);
        jSONObject.put("fl.origin.attribute.parameters", m3368a);
        return jSONObject;
    }
}

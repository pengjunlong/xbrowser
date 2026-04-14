package p000;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g9 extends ga {

    /* renamed from: a */
    public final Map<String, String> f1464a;

    public g9(Map<String, String> map) {
        this.f1464a = new HashMap(map);
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.device.properties", w5.m3368a(this.f1464a));
        return jSONObject;
    }
}

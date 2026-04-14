package p000;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a8 extends ga {

    /* renamed from: a */
    public final Map<String, Map<String, String>> f36a;

    public a8(Map<String, Map<String, String>> map) {
        this.f36a = new HashMap(map);
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.session.property", w5.m3369b(this.f36a));
        return jSONObject;
    }
}

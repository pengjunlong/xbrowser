package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i9 extends ga {

    /* renamed from: a */
    public final boolean f1690a = true;

    /* renamed from: b */
    public final String f1691b;

    public i9(String str) {
        this.f1691b = str;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.background.enabled", this.f1690a);
        jSONObject.put("fl.sdk.version.code", this.f1691b);
        return jSONObject;
    }
}

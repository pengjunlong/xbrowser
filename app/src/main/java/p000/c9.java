package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c9 extends ga {

    /* renamed from: a */
    public final boolean f303a;

    public c9(boolean z) {
        this.f303a = z;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.ccpa.optout", this.f303a);
        return jSONObject;
    }
}

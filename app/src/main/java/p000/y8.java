package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y8 extends ga {

    /* renamed from: a */
    public final int f3653a;

    public y8(int i) {
        this.f3653a = i < 0 ? 0 : i;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.app.orientation", this.f3653a);
        return jSONObject;
    }
}

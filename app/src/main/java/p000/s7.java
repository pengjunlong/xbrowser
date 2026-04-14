package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s7 extends ga {

    /* renamed from: a */
    public final int f2944a;

    public s7(int i) {
        this.f2944a = i < 0 ? -1 : i;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.network.status", this.f2944a);
        return jSONObject;
    }
}

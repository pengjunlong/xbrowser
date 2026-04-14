package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x9 extends ga {

    /* renamed from: a */
    public final boolean f3459a;

    public x9(boolean z) {
        this.f3459a = z;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.report.previous.success", this.f3459a);
        return jSONObject;
    }
}

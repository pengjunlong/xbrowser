package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u7 extends ga {

    /* renamed from: a */
    public final int f3145a;

    public u7(int i) {
        this.f3145a = i;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.error.count", this.f3145a);
        return jSONObject;
    }
}

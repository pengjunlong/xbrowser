package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k9 extends ga {

    /* renamed from: a */
    public int f1966a;

    /* renamed from: b */
    public String f1967b;

    public k9(int i, String str) {
        this.f1966a = 0;
        this.f1967b = "Unknown";
        this.f1966a = i;
        this.f1967b = str;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.flush.frame.code", this.f1966a);
        jSONObject.put("fl.flush.frame.reason", this.f1967b);
        return jSONObject;
    }
}

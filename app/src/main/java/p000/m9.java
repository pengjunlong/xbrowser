package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m9 extends ga {

    /* renamed from: a */
    public final long f2231a;

    public m9(long j) {
        this.f2231a = j;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.frame.log.counter", this.f2231a);
        return jSONObject;
    }
}

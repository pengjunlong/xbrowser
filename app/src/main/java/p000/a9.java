package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a9 extends ga {

    /* renamed from: a */
    public final int f37a;

    /* renamed from: b */
    public final int f38b;

    public a9(int i, int i2) {
        this.f38b = i < 0 ? wa.UNKNOWN.f3313a : i;
        this.f37a = i2 < 0 ? wa.UNKNOWN.f3313a : i2;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.app.current.state", this.f37a);
        jSONObject.put("fl.app.previous.state", this.f38b);
        return jSONObject;
    }
}

package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o7 extends ga {

    /* renamed from: a */
    public final int f2472a;

    /* renamed from: b */
    public final boolean f2473b;

    public o7(int i, boolean z) {
        this.f2472a = i;
        this.f2473b = z;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.event.count", this.f2472a);
        jSONObject.put("fl.event.set.complete", this.f2473b);
        return jSONObject;
    }
}

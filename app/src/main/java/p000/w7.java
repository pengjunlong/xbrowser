package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w7 extends ga {

    /* renamed from: a */
    public final u3 f3298a;

    /* renamed from: b */
    public final long f3299b;

    /* renamed from: c */
    public final long f3300c;

    /* renamed from: d */
    public final long f3301d;

    /* renamed from: e */
    public final t3 f3302e;

    /* renamed from: f */
    public final boolean f3303f;

    public w7(r3 r3Var) {
        this.f3298a = r3Var.f2773a;
        this.f3299b = r3Var.f2774b;
        this.f3300c = r3Var.f2775c;
        this.f3301d = r3Var.f2776d;
        this.f3302e = r3Var.f2777e;
        this.f3303f = r3Var.f2778f;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.session.timestamp", this.f3299b);
        jSONObject.put("fl.initial.timestamp", this.f3300c);
        jSONObject.put("fl.continue.session.millis", this.f3301d);
        jSONObject.put("fl.session.state", this.f3298a.f3126a);
        jSONObject.put("fl.session.event", this.f3302e.name());
        jSONObject.put("fl.session.manual", this.f3303f);
        return jSONObject;
    }
}

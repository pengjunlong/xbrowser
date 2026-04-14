package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class da extends ga {

    /* renamed from: a */
    public final long f953a;

    /* renamed from: b */
    public final long f954b;

    /* renamed from: c */
    public final long f955c;

    /* renamed from: d */
    public final int f956d;

    public da(long j, long j2, long j3, int i) {
        this.f953a = j;
        this.f954b = j2;
        this.f955c = j3;
        this.f956d = i;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.session.id", this.f953a);
        jSONObject.put("fl.session.elapsed.start.time", this.f954b);
        long j = this.f955c;
        if (j >= this.f954b) {
            jSONObject.put("fl.session.elapsed.end.time", j);
        }
        jSONObject.put("fl.session.id.current.state", this.f956d);
        return jSONObject;
    }
}

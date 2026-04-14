package p000;

import org.json.JSONObject;
import p000.s2;

/* loaded from: classes.dex */
public final class fa extends ga {

    /* renamed from: a */
    public final int f1288a = 3;

    /* renamed from: b */
    public final int f1289b = 311;

    /* renamed from: c */
    public final String f1290c;

    /* renamed from: d */
    public final int f1291d;

    /* renamed from: e */
    public final boolean f1292e;

    /* renamed from: f */
    public final s2.EnumC0585d f1293f;

    public fa(String str, int i, boolean z, s2.EnumC0585d enumC0585d) {
        this.f1290c = str;
        this.f1291d = i;
        this.f1292e = z;
        this.f1293f = enumC0585d;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.agent.version", this.f1289b);
        jSONObject.put("fl.agent.platform", this.f1288a);
        jSONObject.put("fl.apikey", this.f1290c);
        jSONObject.put("fl.agent.report.key", this.f1291d);
        jSONObject.put("fl.background.session.metrics", this.f1292e);
        jSONObject.put("fl.play.service.availability", this.f1293f.f2916a);
        return jSONObject;
    }
}

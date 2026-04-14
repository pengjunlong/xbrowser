package p000;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w8 extends ga {

    /* renamed from: a */
    public final String f3304a;

    /* renamed from: b */
    public final String f3305b;

    /* renamed from: c */
    public final String f3306c;

    /* renamed from: d */
    public final String f3307d;

    /* renamed from: e */
    public final int f3308e;

    public w8(String str, String str2, String str3, String str4) {
        this.f3304a = str;
        this.f3305b = str2 == null ? "" : str2;
        this.f3306c = str3;
        this.f3307d = str4;
        this.f3308e = 3;
    }

    /* renamed from: b */
    public static void m3371b(JSONObject jSONObject, String str, String str2) {
        if (str2 != null) {
            jSONObject.put(str, str2);
        }
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        m3371b(jSONObject, "fl.app.version", this.f3304a);
        m3371b(jSONObject, "fl.app.version.override", this.f3305b);
        m3371b(jSONObject, "fl.app.version.code", this.f3306c);
        m3371b(jSONObject, "fl.bundle.id", this.f3307d);
        jSONObject.put("fl.build.environment", this.f3308e);
        return jSONObject;
    }
}

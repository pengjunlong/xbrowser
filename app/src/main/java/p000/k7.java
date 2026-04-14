package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k7 extends ga {

    /* renamed from: a */
    public final int f1952a;

    /* renamed from: b */
    public final String f1953b;

    /* renamed from: c */
    public final long f1954c;

    /* renamed from: d */
    public final String f1955d;

    /* renamed from: e */
    public final String f1956e;

    /* renamed from: f */
    public final String f1957f;

    /* renamed from: g */
    public final int f1958g;

    /* renamed from: h */
    public final int f1959h;

    /* renamed from: i */
    public final String f1960i;

    /* renamed from: j */
    public final String f1961j;

    /* renamed from: k */
    public final Map<String, String> f1962k;

    /* renamed from: l */
    public final Map<String, String> f1963l;

    /* renamed from: m */
    public int f1964m;

    /* renamed from: n */
    public List<cb> f1965n;

    public k7(int i, String str, long j, String str2, String str3, String str4, int i2, int i3, Map<String, String> map, Map<String, String> map2, int i4, List<cb> list, String str5, String str6) {
        this.f1952a = i;
        this.f1953b = str;
        this.f1954c = j;
        this.f1955d = str2 == null ? "" : str2;
        this.f1956e = str3 == null ? "" : str3;
        this.f1957f = str4 == null ? "" : str4;
        this.f1958g = i2;
        this.f1959h = i3;
        this.f1962k = map == null ? new HashMap<>() : map;
        this.f1963l = map2 == null ? new HashMap<>() : map2;
        this.f1964m = i4;
        this.f1965n = list == null ? new ArrayList<>() : list;
        this.f1960i = str5 != null ? v5.m3300h(str5) : "";
        this.f1961j = str6 == null ? "" : str6;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.error.id", this.f1952a);
        jSONObject.put("fl.error.name", this.f1953b);
        jSONObject.put("fl.error.timestamp", this.f1954c);
        jSONObject.put("fl.error.message", this.f1955d);
        jSONObject.put("fl.error.class", this.f1956e);
        jSONObject.put("fl.error.type", this.f1958g);
        jSONObject.put("fl.crash.report", this.f1957f);
        jSONObject.put("fl.crash.platform", this.f1959h);
        jSONObject.put("fl.error.user.crash.parameter", w5.m3368a(this.f1963l));
        jSONObject.put("fl.error.sdk.crash.parameter", w5.m3368a(this.f1962k));
        jSONObject.put("fl.breadcrumb.version", this.f1964m);
        JSONArray jSONArray = new JSONArray();
        List<cb> list = this.f1965n;
        if (list != null) {
            for (cb cbVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("fl.breadcrumb.message", cbVar.f305a);
                jSONObject2.put("fl.breadcrumb.timestamp", cbVar.f306b);
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("fl.breadcrumb", jSONArray);
        jSONObject.put("fl.nativecrash.minidump", this.f1960i);
        jSONObject.put("fl.nativecrash.logcat", this.f1961j);
        return jSONObject;
    }
}

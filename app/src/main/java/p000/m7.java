package p000;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m7 extends ga {

    /* renamed from: a */
    public final String f2217a;

    /* renamed from: b */
    public int f2218b;

    /* renamed from: c */
    public final Map<String, String> f2219c;

    /* renamed from: d */
    public final Map<String, String> f2220d;

    /* renamed from: e */
    public final boolean f2221e;

    /* renamed from: f */
    public final boolean f2222f;

    /* renamed from: g */
    public long f2223g;

    /* renamed from: h */
    public final EnumC0459a f2224h;

    /* renamed from: i */
    public final long f2225i;

    /* renamed from: j */
    public final long f2226j;

    /* renamed from: m7$a */
    public enum EnumC0459a {
        CUSTOM_EVENT,
        PURCHASE_EVENT
    }

    public m7(String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2, long j3) {
        this.f2217a = str;
        this.f2218b = i;
        this.f2224h = EnumC0459a.CUSTOM_EVENT;
        this.f2219c = map;
        this.f2220d = map2;
        this.f2221e = true;
        this.f2222f = false;
        this.f2225i = j;
        this.f2226j = j2;
        this.f2223g = j3;
    }

    public m7(String str, int i, EnumC0459a enumC0459a, Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2, long j, long j2) {
        this.f2217a = v5.m3300h(v5.m3294b(str));
        this.f2218b = i;
        this.f2224h = enumC0459a;
        this.f2219c = map != null ? m2228b(map, list) : new HashMap<>();
        this.f2220d = map2 != null ? m2228b(map2, list) : new HashMap<>();
        this.f2221e = z;
        this.f2222f = z2;
        this.f2225i = j;
        this.f2226j = j2;
        this.f2223g = 0L;
    }

    /* renamed from: b */
    public static Map<String, String> m2228b(Map<String, String> map, List<String> list) {
        String m3300h;
        String value;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (list.contains(entry.getKey())) {
                m3300h = v5.m3300h(entry.getKey());
                value = entry.getValue();
            } else {
                m3300h = v5.m3300h(entry.getKey());
                value = v5.m3300h(entry.getValue());
            }
            if (!TextUtils.isEmpty(m3300h)) {
                hashMap.put(m3300h, value);
            }
        }
        return hashMap;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.event.name", this.f2217a);
        jSONObject.put("fl.event.id", this.f2218b);
        jSONObject.put("fl.event.type", this.f2224h.toString());
        jSONObject.put("fl.event.timed", this.f2221e);
        jSONObject.put("fl.timed.event.starting", this.f2222f);
        long j = this.f2223g;
        if (j > 0) {
            jSONObject.put("fl.timed.event.duration", j);
        }
        jSONObject.put("fl.event.timestamp", this.f2225i);
        jSONObject.put("fl.event.uptime", this.f2226j);
        jSONObject.put("fl.event.user.parameters", w5.m3368a(this.f2219c));
        jSONObject.put("fl.event.flurry.parameters", w5.m3368a(this.f2220d));
        return jSONObject;
    }
}

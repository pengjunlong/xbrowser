package p000;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z9 extends ga {

    /* renamed from: a */
    public final Map<String, List<String>> f3770a;

    public z9(Map<String, List<String>> map) {
        this.f3770a = map == null ? new HashMap<>() : map;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, List<String>> entry : this.f3770a.entrySet()) {
            JSONArray jSONArray = new JSONArray();
            for (String str : entry.getValue()) {
                if (!TextUtils.isEmpty(str)) {
                    jSONArray.put(str);
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject2.put(entry.getKey(), jSONArray);
            }
        }
        if (jSONObject2.length() > 0) {
            jSONObject.put("fl.referrer.map", jSONObject2);
        }
        return jSONObject;
    }
}

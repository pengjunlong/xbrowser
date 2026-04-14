package p000;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o9 extends ga {

    /* renamed from: a */
    public final String f2474a;

    /* renamed from: b */
    public final List<String> f2475b;

    public o9(String str, List<String> list) {
        this.f2474a = str;
        this.f2475b = list;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f2475b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("fl.launch.options.key", this.f2474a);
        jSONObject.put("fl.launch.options.values", jSONArray);
        return jSONObject;
    }
}

package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xg extends ub<ph> {
    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.resource_map";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<ph> mo95j(Object obj, int i) {
        ArrayList<ph> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                ph phVar = new ph();
                phVar.f2639a = jSONObject.getString("resource_key");
                phVar.f2640b = jSONObject.getString("resource_value");
                phVar.f2641c = jSONObject.getInt("resource_type");
                arrayList.add(phVar);
                ee.m1062d().m1076o(phVar.f2639a, phVar.f2640b, phVar.f2641c);
                m3541m(phVar.f2639a);
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public final void m3541m(String str) {
        str.equals("proxy_node");
    }
}

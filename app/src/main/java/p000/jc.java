package p000;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class jc extends ub<lc> {
    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<lc> mo95j(Object obj, int i) {
        ArrayList<lc> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONObject jSONObject = new JSONObject((String) obj);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                lc lcVar = new lc();
                JSONObject jSONObject2 = jSONObject.getJSONObject(keys.next());
                lcVar.m2108d(jSONObject2.getString("service_code"));
                lcVar.m2109e(jSONObject2.getString("service_url"));
                lcVar.m2110f(jSONObject2.getString("updated_at"));
                arrayList.add(lcVar);
            }
        }
        return arrayList;
    }
}

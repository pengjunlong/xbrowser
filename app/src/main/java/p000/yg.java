package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class yg extends ub<rh> {
    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.sug.topsite";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<rh> mo95j(Object obj, int i) {
        ArrayList<rh> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                rh rhVar = new rh();
                rhVar.m2908c(jSONObject.getString("title"));
                rhVar.m2909d(jSONObject.getString("url"));
                arrayList.add(rhVar);
            }
        }
        return arrayList;
    }
}

package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class sg extends ub<jh> {
    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.conf";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<jh> mo95j(Object obj, int i) {
        ArrayList<jh> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                jh jhVar = new jh();
                jhVar.f1908a = jSONObject.getString("attr_name");
                jhVar.f1909b = jSONObject.getString("attr_value");
                arrayList.add(jhVar);
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jh jhVar2 = arrayList.get(i3);
            rd.m2851M().A0(jhVar2.f1908a, jhVar2.f1909b);
        }
        m3020m();
        rd.m2851M().Y0();
        return arrayList;
    }

    /* renamed from: m */
    public void m3020m() {
    }
}

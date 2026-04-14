package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class rg extends ub<ih> {
    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.cmd";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<ih> mo95j(Object obj, int i) {
        ArrayList<ih> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                ih ihVar = new ih();
                ihVar.f1797a = jSONObject.getString("command");
                ihVar.f1798b = jSONObject.getString("params");
                ihVar.f1800d = jSONObject.getString("update_id");
                arrayList.add(ihVar);
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m2905m(arrayList.get(i3));
        }
        return arrayList;
    }

    /* renamed from: m */
    public final void m2905m(ih ihVar) {
        String str = ihVar.f1797a + ".update_id";
        if (Integer.parseInt(ihVar.f1800d) > Integer.parseInt(rd.m2851M().m2879T(str, "0"))) {
            we.m3403b().m3404a(m3179k(), ihVar);
        }
        rd.m2851M().A0(str, ihVar.f1800d);
    }
}

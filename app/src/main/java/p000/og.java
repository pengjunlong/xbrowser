package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class og extends ub<nh> {
    public og(boolean z) {
        super(z);
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<nh> mo95j(Object obj, int i) {
        ArrayList<nh> arrayList = new ArrayList<>();
        if (i == 1) {
            try {
                JSONArray jSONArray = new JSONObject((String) obj).getJSONObject("result").getJSONArray("topwords");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    nh nhVar = new nh();
                    nhVar.f2392a = jSONObject.getString("keyword");
                    arrayList.add(nhVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }
}

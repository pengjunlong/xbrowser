package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ng extends ub<nh> {
    public ng(boolean z) {
        super(z);
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<nh> mo95j(Object obj, int i) {
        String str;
        ArrayList<nh> arrayList = new ArrayList<>();
        if (i == 1 && (str = (String) obj) != null) {
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    nh nhVar = new nh();
                    nhVar.f2392a = jSONObject.getString("title");
                    jSONObject.getString("curl");
                    arrayList.add(nhVar);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }
}

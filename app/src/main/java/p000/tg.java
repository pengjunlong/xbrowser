package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class tg extends ub<nh> {
    public tg(boolean z) {
        super(z);
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<nh> mo95j(Object obj, int i) {
        ArrayList<nh> arrayList = new ArrayList<>();
        String str = (String) obj;
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    nh nhVar = new nh();
                    nhVar.f2392a = jSONObject.getString("keyword");
                    jSONObject.getString("clickUrl");
                    arrayList.add(nhVar);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }
}

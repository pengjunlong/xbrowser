package p000;

import com.mmbox.xbrowser.BrowserActivity;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class mg extends ub<fh> {
    @Override // p000.ub, p000.bc
    /* renamed from: b */
    public String mo309b() {
        return "browser.addon";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.addon";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<fh> mo95j(Object obj, int i) {
        JSONArray jSONArray = new JSONArray((String) obj);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            fh fhVar = new fh();
            fhVar.f1321a = jSONObject.getString("title");
            fhVar.f1322b = jSONObject.getString("intro");
            fhVar.f1323c = jSONObject.getString("addon_id");
            fhVar.f1326f = jSONObject.getInt("addon_type");
            jSONObject.getInt("ext_point");
        }
        if (BrowserActivity.M0() == null) {
            return null;
        }
        BrowserActivity.M0().l1();
        return null;
    }
}

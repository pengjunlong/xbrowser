package p000;

import android.content.ContentValues;
import com.mmbox.xbrowser.provider.BrowserProvider;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class lg extends ub<eh> {
    @Override // p000.ub, p000.bc
    /* renamed from: b */
    public String mo309b() {
        return "browser.ad_rule";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.ad_rule";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<eh> mo95j(Object obj, int i) {
        ArrayList<eh> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                eh ehVar = new eh();
                ehVar.f1205a = jSONObject.getInt("rule_type");
                ehVar.f1206b = jSONObject.getString("rule_data");
                arrayList.add(ehVar);
            }
        }
        uh.s0().E0();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m2118m(arrayList.get(i3));
        }
        return arrayList;
    }

    /* renamed from: m */
    public final void m2118m(eh ehVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("rule_type", Integer.valueOf(ehVar.f1205a));
        contentValues.put("rule_data", ehVar.f1206b);
        contentValues.put("rule_hash", wc.m3376e(ehVar.f1206b));
        m3179k().getContentResolver().insert(BrowserProvider.f890i, contentValues);
    }
}

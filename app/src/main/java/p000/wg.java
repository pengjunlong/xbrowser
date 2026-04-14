package p000;

import android.content.ContentValues;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class wg extends ub<oh> {
    @Override // p000.ub, p000.bc
    /* renamed from: b */
    public String mo309b() {
        return "browser.qa";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.qa";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<oh> mo95j(Object obj, int i) {
        ArrayList<oh> arrayList = new ArrayList<>();
        if (i == 1) {
            JSONArray jSONArray = new JSONArray((String) obj);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                oh ohVar = new oh();
                ohVar.m2571f(jSONObject.getString("title"));
                ohVar.m2573h(jSONObject.getString("url"));
                ohVar.m2570e(jSONObject.getString("guid"));
                ohVar.m2569d(jSONObject.getString("created_at"));
                ohVar.m2572g(jSONObject.getString("updated_at"));
                arrayList.add(ohVar);
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m3418m(arrayList.get(i3));
        }
        if (BrowserActivity.M0() != null) {
            BrowserActivity.M0().l1();
        }
        return arrayList;
    }

    /* renamed from: m */
    public final void m3418m(oh ohVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", ohVar.m2567b());
        contentValues.put("url", ohVar.m2568c());
        contentValues.put("guid", ohVar.m2566a());
        m3179k().getContentResolver().insert(BrowserProvider.f888g, contentValues);
    }
}

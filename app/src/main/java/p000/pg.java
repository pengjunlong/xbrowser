package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class pg extends ub<nh> {

    /* renamed from: h */
    public static final Pattern f2638h = Pattern.compile("window\\.baidu\\.sug\\((.*)\\);");

    public pg(boolean z) {
        super(z);
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<nh> mo95j(Object obj, int i) {
        ArrayList<nh> arrayList = new ArrayList<>();
        if (i == 1) {
            Matcher matcher = f2638h.matcher((String) obj);
            String group = matcher.matches() ? matcher.group(1) : null;
            if (group != null) {
                Log.i("test", ">>> baidu json string:" + group);
                try {
                    JSONArray jSONArray = new JSONObject(group).getJSONArray("s");
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        String string = jSONArray.getString(i2);
                        nh nhVar = new nh();
                        nhVar.f2392a = string;
                        arrayList.add(nhVar);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return arrayList;
    }
}

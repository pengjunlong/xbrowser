package p000;

import android.content.ContentValues;
import android.database.Cursor;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ti extends li {
    public ti(String str) {
        super(str, false);
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        Cursor query = BrowserActivity.M0().getContentResolver().query(BrowserProvider.f891j, null, null, null, null);
        JSONArray jSONArray = new JSONArray();
        try {
            if (query != null) {
                try {
                    query.moveToFirst();
                    do {
                        String string = query.getString(query.getColumnIndex("host"));
                        int i = query.getInt(query.getColumnIndex("host_type"));
                        String string2 = query.getString(query.getColumnIndex("extra"));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("host", string);
                        jSONObject.put("host_type", i);
                        jSONObject.put("extra", string2);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                    query.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            query.close();
            return jSONArray.toString();
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                ContentValues contentValues = new ContentValues();
                contentValues.put("host", jSONObject.getString("host"));
                contentValues.put("host_type", Integer.valueOf(jSONObject.getInt("host_type")));
                contentValues.put("extra", jSONObject.getString("extra"));
                uh.s0().m3211L(contentValues);
            }
            if (this.f2138i) {
                uh.s0().q0("host_list", true);
            } else {
                uh.s0().q0("host_list", false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package p000;

import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class si extends li {
    public si(String str) {
        super(str, false);
        this.f2139j = false;
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = uh.s0().getReadableDatabase().query("history", th.f3086a, null, null, null, null, "last_visit DESC", "2000");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("title"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        long j = query.getLong(query.getColumnIndex("last_visit"));
                        jSONObject.put("title", string);
                        jSONObject.put("url", string2);
                        jSONObject.put("last_visit", j);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", jSONObject.getString("title"));
                contentValues.put("url", jSONObject.getString("url"));
                contentValues.put("last_visit", jSONObject.getString("last_visit"));
                uh.s0().m3211L(contentValues);
            }
            if (this.f2138i) {
                uh.s0().q0("history", true);
            } else {
                uh.s0().q0("history", false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

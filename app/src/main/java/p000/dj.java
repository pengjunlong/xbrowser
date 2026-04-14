package p000;

import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class dj extends li {
    public dj(String str) {
        super(str, false);
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        JSONArray jSONArray;
        Cursor cursor;
        JSONObject jSONObject;
        String str = "status";
        String str2 = "create_at";
        String str3 = "source";
        String str4 = "create_by";
        String str5 = "version";
        Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, null, null, null, null, null);
        String str6 = "auto_run_at";
        JSONArray jSONArray2 = new JSONArray();
        if (query != null) {
            try {
                try {
                    query.moveToFirst();
                    while (true) {
                        JSONArray jSONArray3 = jSONArray2;
                        try {
                            String string = query.getString(query.getColumnIndex("script_id"));
                            String string2 = query.getString(query.getColumnIndex("title"));
                            String string3 = query.getString(query.getColumnIndex("script_desc"));
                            String string4 = query.getString(query.getColumnIndex("script_data"));
                            String string5 = query.getString(query.getColumnIndex("ex_point"));
                            String string6 = query.getString(query.getColumnIndex("include_script"));
                            String string7 = query.getString(query.getColumnIndex("icon_url"));
                            String string8 = query.getString(query.getColumnIndex("resources"));
                            String string9 = query.getString(query.getColumnIndex(str5));
                            String string10 = query.getString(query.getColumnIndex("exclude"));
                            String str7 = str5;
                            String string11 = query.getString(query.getColumnIndex(str4));
                            String str8 = str4;
                            String string12 = query.getString(query.getColumnIndex(str3));
                            String str9 = str3;
                            long j = query.getLong(query.getColumnIndex(str2));
                            String str10 = str2;
                            String str11 = str6;
                            int i = query.getInt(query.getColumnIndex(str11));
                            int i2 = query.getInt(query.getColumnIndex(str));
                            cursor = query;
                            try {
                                try {
                                    jSONObject = new JSONObject();
                                    jSONObject.put("script_id", string);
                                    jSONObject.put("title", string2);
                                    jSONObject.put("script_desc", string3);
                                    jSONObject.put("script_data", string4);
                                    jSONObject.put("ex_point", string5);
                                    jSONObject.put("include_script", string6);
                                    jSONObject.put("exclude", string10);
                                    jSONObject.put("icon_url", string7);
                                    jSONObject.put("resources", string8);
                                    jSONObject.put(str7, string9);
                                    jSONObject.put(str8, string11);
                                    jSONObject.put(str10, j);
                                    jSONObject.put(str11, i);
                                    jSONObject.put(str9, string12);
                                    str = str;
                                    jSONObject.put(str, i2);
                                    jSONArray = jSONArray3;
                                } catch (Exception e) {
                                    e = e;
                                    jSONArray = jSONArray3;
                                    e.printStackTrace();
                                    cursor.close();
                                    return jSONArray.toString();
                                }
                                try {
                                    jSONArray.put(jSONObject);
                                    if (!cursor.moveToNext()) {
                                        break;
                                    }
                                    query = cursor;
                                    str4 = str8;
                                    str6 = str11;
                                    str2 = str10;
                                    str5 = str7;
                                    str3 = str9;
                                    jSONArray2 = jSONArray;
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    cursor.close();
                                    return jSONArray.toString();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor.close();
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            cursor = query;
                        }
                    }
                    cursor.close();
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    cursor.close();
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                jSONArray = jSONArray2;
                cursor = query;
            }
        } else {
            jSONArray = jSONArray2;
            cursor = query;
        }
        cursor.close();
        return jSONArray.toString();
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        String str2 = "version";
        String str3 = "include_script";
        String str4 = "title";
        try {
            String str5 = "status";
            JSONArray jSONArray = new JSONArray(str);
            String str6 = "auto_run_at";
            int i = 0;
            while (i < jSONArray.length()) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                JSONArray jSONArray2 = jSONArray;
                ContentValues contentValues = new ContentValues();
                int i2 = i;
                contentValues.put("script_id", jSONObject.getString("script_id"));
                contentValues.put(str4, jSONObject.getString(str4));
                String str7 = str4;
                contentValues.put("script_desc", tc.m3093i(jSONObject, "script_desc", null));
                contentValues.put("script_data", jSONObject.getString("script_data"));
                contentValues.put("ex_point", jSONObject.getString("ex_point"));
                contentValues.put(str3, tc.m3093i(jSONObject, str3, null));
                contentValues.put(str2, tc.m3093i(jSONObject, str2, null));
                String m3093i = tc.m3093i(jSONObject, "icon_url", null);
                String str8 = str2;
                String m3093i2 = tc.m3093i(jSONObject, "resources", null);
                String str9 = str3;
                String m3093i3 = tc.m3093i(jSONObject, "source", null);
                contentValues.put("icon_url", m3093i);
                contentValues.put("resources", m3093i2);
                contentValues.put("source", m3093i3);
                contentValues.put("exclude", tc.m3093i(jSONObject, "exclude", null));
                contentValues.put("create_by", tc.m3093i(jSONObject, "create_by", null));
                contentValues.put("create_at", Long.valueOf(jSONObject.getLong("create_at")));
                String str10 = str6;
                contentValues.put(str10, Integer.valueOf(jSONObject.getInt(str10)));
                String str11 = str5;
                contentValues.put(str11, Integer.valueOf(jSONObject.getInt(str11)));
                uh.s0().m3211L(contentValues);
                ch.m419X().m459o(m3093i);
                ch.m419X().m462r(m3093i2);
                str6 = str10;
                i = i2 + 1;
                str5 = str11;
                jSONArray = jSONArray2;
                str4 = str7;
                str2 = str8;
                str3 = str9;
            }
            try {
                if (this.f2138i) {
                    uh.s0().q0("user_script", true);
                } else {
                    uh.s0().q0("user_script", false);
                }
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}

package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.Log;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class oi extends li {
    public oi(String str) {
        super(str, false);
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        Cursor cursor;
        int i;
        JSONObject jSONObject;
        Cursor query = BrowserActivity.M0().getContentResolver().query(BrowserProvider.f885d, null, null, null, null);
        JSONArray jSONArray = new JSONArray();
        if (query != null) {
            try {
                try {
                    query.moveToFirst();
                    while (true) {
                        String string = query.getString(query.getColumnIndex("title"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        String string3 = query.getString(query.getColumnIndex("parent"));
                        int i2 = query.getInt(query.getColumnIndex("type"));
                        int i3 = query.getInt(query.getColumnIndex("item_order"));
                        long j = query.getLong(query.getColumnIndex("last_visit"));
                        JSONArray jSONArray2 = jSONArray;
                        try {
                            i = query.getInt(query.getColumnIndex("status"));
                            cursor = query;
                        } catch (Exception e) {
                            e = e;
                            cursor = query;
                        }
                        try {
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("title", string);
                                jSONObject.put("url", string2);
                                jSONObject.put("parent", string3);
                                jSONObject.put("type", i2);
                                jSONObject.put("item_order", i3);
                                jSONObject.put("last_visit", j);
                                jSONObject.put("status", i);
                                jSONArray = jSONArray2;
                            } catch (Throwable th) {
                                th = th;
                                cursor.close();
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            jSONArray = jSONArray2;
                            e.printStackTrace();
                            cursor.close();
                            Log.i("xsync", ">>>>>>> do export bookmark >>>>>>>>>>>>>.");
                            return jSONArray.toString();
                        }
                        try {
                            jSONArray.put(jSONObject);
                            if (!cursor.moveToNext()) {
                                break;
                            }
                            query = cursor;
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            cursor.close();
                            Log.i("xsync", ">>>>>>> do export bookmark >>>>>>>>>>>>>.");
                            return jSONArray.toString();
                        }
                    }
                    cursor.close();
                } catch (Exception e4) {
                    e = e4;
                    cursor = query;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                cursor.close();
                throw th;
            }
        } else {
            cursor = query;
        }
        cursor.close();
        Log.i("xsync", ">>>>>>> do export bookmark >>>>>>>>>>>>>.");
        return jSONArray.toString();
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        int i;
        int i2;
        int i3;
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i4);
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", jSONObject.getString("title"));
                contentValues.put("url", jSONObject.getString("url"));
                String str2 = "/";
                try {
                    str2 = jSONObject.getString("parent");
                    i = jSONObject.getInt("type");
                    try {
                        i2 = jSONObject.getInt("item_order");
                        try {
                            i3 = tc.m3088d(jSONObject, "status", 0);
                        } catch (Exception unused) {
                            i3 = 0;
                            long m3090f = tc.m3090f(jSONObject, "last_visit");
                            contentValues.put("parent", str2);
                            contentValues.put("type", Integer.valueOf(i));
                            contentValues.put("item_order", Integer.valueOf(i2));
                            contentValues.put("last_visit", Long.valueOf(m3090f));
                            contentValues.put("status", Integer.valueOf(i3));
                            uh.s0().m3211L(contentValues);
                        }
                    } catch (Exception unused2) {
                        i2 = 0;
                        i3 = 0;
                        long m3090f2 = tc.m3090f(jSONObject, "last_visit");
                        contentValues.put("parent", str2);
                        contentValues.put("type", Integer.valueOf(i));
                        contentValues.put("item_order", Integer.valueOf(i2));
                        contentValues.put("last_visit", Long.valueOf(m3090f2));
                        contentValues.put("status", Integer.valueOf(i3));
                        uh.s0().m3211L(contentValues);
                    }
                } catch (Exception unused3) {
                    i = 0;
                }
                long m3090f22 = tc.m3090f(jSONObject, "last_visit");
                contentValues.put("parent", str2);
                contentValues.put("type", Integer.valueOf(i));
                contentValues.put("item_order", Integer.valueOf(i2));
                contentValues.put("last_visit", Long.valueOf(m3090f22));
                contentValues.put("status", Integer.valueOf(i3));
                uh.s0().m3211L(contentValues);
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            if (this.f2138i) {
                uh.s0().q0("bookmark", true);
            } else {
                uh.s0().q0("bookmark", false);
            }
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
        }
    }
}

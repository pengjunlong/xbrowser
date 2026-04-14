package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mmbox.xbrowser.BrowserActivity;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ug extends ub<mh> {
    @Override // p000.ub, p000.bc
    /* renamed from: b */
    public String mo309b() {
        return "browser.h5store";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.h5store";
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<mh> mo95j(Object obj, int i) {
        ArrayList<mh> arrayList = new ArrayList<>();
        JSONArray jSONArray = new JSONArray((String) obj);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            mh mhVar = new mh();
            mhVar.f2266a = jSONObject.getString("cateid");
            mhVar.f2267b = jSONObject.getString("title");
            mhVar.f2268c = jSONObject.getString("intro");
            mhVar.f2269d = jSONObject.getString("url");
            mhVar.f2270e = jSONObject.getInt("ctr_flag");
            mhVar.f2273h = jSONObject.getString("created_at");
            arrayList.add(mhVar);
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m3208m(arrayList.get(i3));
        }
        if (BrowserActivity.M0() != null) {
            BrowserActivity.M0().l1();
        }
        return arrayList;
    }

    /* renamed from: m */
    public final void m3208m(mh mhVar) {
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("cate_id", mhVar.f2266a);
        contentValues.put("title", mhVar.f2267b);
        contentValues.put("intro", mhVar.f2268c);
        contentValues.put("url", mhVar.f2269d);
        contentValues.put("ctr_flag", Integer.valueOf(mhVar.f2270e));
        contentValues.put("created_at", mhVar.f2273h);
        contentValues.put("score", Integer.valueOf(mhVar.f2271f));
        contentValues.put("status", Integer.valueOf(mhVar.f2272g));
        if (m3209n(mhVar.f2269d, writableDatabase, contentValues) == -1) {
            writableDatabase.insert("h5store", null, contentValues);
        }
    }

    /* renamed from: n */
    public final long m3209n(String str, SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        Cursor query = sQLiteDatabase.query("h5store", th.f3095j, "url= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            contentValues.put("cate_id", contentValues.getAsString("cate_id"));
            contentValues.put("intro", contentValues.getAsString("intro"));
            contentValues.put("ctr_flag", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("ctr_flag"))));
            contentValues.put("score", contentValues.getAsInteger("score"));
            contentValues.put("status", contentValues.getAsInteger("status"));
            sQLiteDatabase.update("h5store", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }
}

package p000;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.mmbox.xbrowser.provider.BrowserProvider;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.nk;

/* loaded from: classes.dex */
public class re implements ve {
    @Override // p000.ve
    /* renamed from: a */
    public void mo2804a(Context context, ih ihVar) {
        new lk();
        ek ekVar = new ek();
        m2903b(context);
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(ihVar.f1799c);
        c0490b.m2400j(ekVar.m1089b());
        c0490b.m2397g();
    }

    /* renamed from: b */
    public final String m2903b(Context context) {
        Cursor query = context.getContentResolver().query(BrowserProvider.f892k, null, null, null, null);
        JSONArray jSONArray = new JSONArray();
        try {
            if (query != null) {
                try {
                    query.moveToFirst();
                    do {
                        int i = query.getInt(query.getColumnIndex("maxhost"));
                        String string = query.getString(query.getColumnIndex("host"));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("count", i);
                        jSONObject.put("host", string);
                        jSONObject.put("country", nc.m2298A().m2324i());
                        jSONObject.put("lang", nc.m2298A().m2301D());
                        jSONArray.put(jSONObject);
                        Log.i("testsuite", "host count:" + i + "\nhistory host:" + string + "\n");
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
}

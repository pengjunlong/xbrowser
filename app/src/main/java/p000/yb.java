package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class yb implements vb {

    /* renamed from: a */
    public Context f3656a;

    /* renamed from: yb$a */
    public class RunnableC0724a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ub f3657a;

        public RunnableC0724a(ub ubVar) {
            this.f3657a = ubVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> queryIntentActivities = yb.this.f3656a.getPackageManager().queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < queryIntentActivities.size(); i++) {
                gh ghVar = new gh();
                ResolveInfo resolveInfo = queryIntentActivities.get(i);
                resolveInfo.activityInfo.loadLabel(yb.this.f3656a.getPackageManager()).toString();
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                ghVar.f1532a = activityInfo.packageName;
                ghVar.f1534c = activityInfo.loadIcon(yb.this.f3656a.getPackageManager());
                ghVar.f1533b = resolveInfo.activityInfo.name;
                arrayList.add(ghVar);
            }
            this.f3657a.mo314g(arrayList, 5);
        }
    }

    /* renamed from: yb$b */
    public class RunnableC0725b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3659a;

        /* renamed from: b */
        public final /* synthetic */ ub f3660b;

        /* renamed from: c */
        public final /* synthetic */ cc f3661c;

        /* renamed from: d */
        public final /* synthetic */ String f3662d;

        public RunnableC0725b(String str, ub ubVar, cc ccVar, String str2) {
            this.f3659a = str;
            this.f3660b = ubVar;
            this.f3661c = ccVar;
            this.f3662d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            cc ccVar;
            if (this.f3659a.equals("last_visit")) {
                if (!this.f3660b.mo314g(yb.this.m3595d(), 6) || (ccVar = this.f3661c) == null) {
                    return;
                }
            } else if (!this.f3659a.equals("query_match") || TextUtils.isEmpty(this.f3662d) || !this.f3660b.mo314g(yb.this.m3596e(this.f3662d.toLowerCase()), 6) || (ccVar = this.f3661c) == null) {
                return;
            }
            ccVar.mo399a(this.f3660b);
        }
    }

    public yb(Context context) {
        this.f3656a = null;
        this.f3656a = context;
    }

    @Override // p000.vb
    /* renamed from: a */
    public void mo57a(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        Runnable runnableC0725b;
        String host = Uri.parse(str).getHost();
        ub ubVar = (ub) dc.m953e().m962j(str);
        if (ubVar == null) {
            throw new IllegalStateException("the data source not register");
        }
        if (ubVar.mo313f() != null && ccVar != null && z) {
            ccVar.mo399a(ubVar);
            return;
        }
        if (host.equals("mobile.apps")) {
            runnableC0725b = new RunnableC0724a(ubVar);
        } else if (!host.equals("browser.sug")) {
            return;
        } else {
            runnableC0725b = new RunnableC0725b((String) hashMap.get("action"), ubVar, ccVar, (String) hashMap.get("keyword"));
        }
        gc.m1272a(runnableC0725b);
    }

    /* renamed from: d */
    public final ArrayList<qh> m3595d() {
        Cursor rawQuery;
        ArrayList<qh> arrayList = new ArrayList<>();
        if (!rd.m2851M().f2803D) {
            SQLiteDatabase readableDatabase = uh.s0().getReadableDatabase();
            try {
                if (!rd.m2851M().f2844s && (rawQuery = readableDatabase.rawQuery("SELECT title,url,visits,last_visit FROM history ORDER BY last_visit DESC LIMIT 10", null)) != null) {
                    if (rawQuery.moveToFirst()) {
                        do {
                            int i = rawQuery.getInt(rawQuery.getColumnIndex("visits"));
                            String string = rawQuery.getString(rawQuery.getColumnIndex("title"));
                            String string2 = rawQuery.getString(rawQuery.getColumnIndex("url"));
                            long j = rawQuery.getLong(rawQuery.getColumnIndex("last_visit"));
                            qh qhVar = new qh();
                            qhVar.f2753c = i;
                            qhVar.f2751a = string;
                            qhVar.f2752b = string2;
                            qhVar.f2754d = j;
                            qhVar.f2755e = 0;
                            arrayList.add(qhVar);
                        } while (rawQuery.moveToNext());
                    }
                    rawQuery.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final ArrayList<qh> m3596e(String str) {
        String str2;
        String[] strArr;
        Cursor rawQuery;
        Cursor rawQuery2;
        ArrayList<qh> arrayList = new ArrayList<>();
        SQLiteDatabase readableDatabase = uh.s0().getReadableDatabase();
        String str3 = "SELECT title,url,visits,last_visit FROM history WHERE title LIKE '%" + str + "%' OR host LIKE '%" + str + "%' ORDER BY last_visit DESC LIMIT 30";
        String str4 = "SELECT * FROM bookmark WHERE type=0 AND title LIKE '%" + str + "%' OR url LIKE '%" + str + "%' ORDER BY last_visit DESC LIMIT 30";
        String str5 = "SELECT * FROM quick_access WHERE title LIKE '%" + str + "%' OR url LIKE '%" + str + "%'";
        try {
            String str6 = "visits";
            if (rd.m2851M().f2844s || rd.m2851M().f2803D || (rawQuery2 = readableDatabase.rawQuery(str3, null)) == null) {
                str2 = "visits";
            } else {
                if (rawQuery2.moveToFirst()) {
                    while (true) {
                        int i = rawQuery2.getInt(rawQuery2.getColumnIndex(str6));
                        String string = rawQuery2.getString(rawQuery2.getColumnIndex("title"));
                        String string2 = rawQuery2.getString(rawQuery2.getColumnIndex("url"));
                        str2 = str6;
                        long j = rawQuery2.getLong(rawQuery2.getColumnIndex("last_visit"));
                        qh qhVar = new qh();
                        qhVar.f2753c = i;
                        qhVar.f2751a = string;
                        qhVar.f2752b = string2;
                        qhVar.f2754d = j;
                        qhVar.f2755e = 0;
                        arrayList.add(qhVar);
                        if (!rawQuery2.moveToNext()) {
                            break;
                        }
                        str6 = str2;
                    }
                } else {
                    str2 = "visits";
                }
                rawQuery2.close();
            }
            if (rd.m2851M().f2804E || (rawQuery = readableDatabase.rawQuery(str4, null)) == null) {
                strArr = null;
            } else {
                if (rawQuery.moveToFirst()) {
                    while (true) {
                        String u0 = uh.s0().u0();
                        String str7 = str2;
                        int i2 = rawQuery.getInt(rawQuery.getColumnIndex(str7));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("title"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("url"));
                        long j2 = rawQuery.getLong(rawQuery.getColumnIndex("last_visit"));
                        String string5 = rawQuery.getString(rawQuery.getColumnIndex("parent"));
                        qh qhVar2 = new qh();
                        if (rd.m2851M().a0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(string5) || string5.equals("/") || u0.indexOf(string5) < 0) {
                            qhVar2.f2753c = i2;
                            qhVar2.f2751a = string3;
                            qhVar2.f2752b = string4;
                            qhVar2.f2754d = j2;
                            qhVar2.f2755e = 1;
                            arrayList.add(qhVar2);
                        }
                        if (!rawQuery.moveToNext()) {
                            break;
                        }
                        str2 = str7;
                    }
                }
                rawQuery.close();
                strArr = null;
            }
            Cursor rawQuery3 = readableDatabase.rawQuery(str5, strArr);
            if (rawQuery3 != null) {
                if (rawQuery3.moveToFirst()) {
                    do {
                        String string6 = rawQuery3.getString(rawQuery3.getColumnIndex("title"));
                        String string7 = rawQuery3.getString(rawQuery3.getColumnIndex("url"));
                        qh qhVar3 = new qh();
                        qhVar3.f2751a = string6;
                        qhVar3.f2752b = string7;
                        qhVar3.f2755e = 0;
                        arrayList.add(qhVar3);
                    } while (rawQuery3.moveToNext());
                }
                rawQuery3.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }
}

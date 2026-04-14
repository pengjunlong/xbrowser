package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* loaded from: classes.dex */
public class zb implements vb {

    /* renamed from: a */
    public Context f3776a;

    /* renamed from: zb$a */
    public class RunnableC0752a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ HashMap f3777a;

        /* renamed from: b */
        public final /* synthetic */ String f3778b;

        /* renamed from: c */
        public final /* synthetic */ ub f3779c;

        /* renamed from: d */
        public final /* synthetic */ cc f3780d;

        public RunnableC0752a(HashMap hashMap, String str, ub ubVar, cc ccVar) {
            this.f3777a = hashMap;
            this.f3778b = str;
            this.f3779c = ubVar;
            this.f3780d = ccVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String[] strArr;
            String str;
            String[] strArr2;
            String str2;
            HashMap hashMap = this.f3777a;
            if (hashMap != null) {
                String str3 = (String) hashMap.get("selection");
                strArr2 = (String[]) this.f3777a.get("args");
                str = str3;
                strArr = (String[]) this.f3777a.get("projection");
                str2 = (String) this.f3777a.get("sort_order");
            } else {
                strArr = null;
                str = null;
                strArr2 = null;
                str2 = null;
            }
            Cursor query = zb.this.f3776a.getContentResolver().query(Uri.parse(this.f3778b), strArr, str, strArr2, str2);
            if (query == null) {
                Log.w("database", "failed obtain cursor");
                return;
            }
            try {
                try {
                    Log.i("database", "got a cursor total :" + query.getCount());
                    if (this.f3779c.mo314g(query, 4) && this.f3780d != null) {
                        this.f3780d.mo399a(this.f3779c);
                    }
                } catch (Exception e) {
                    if (this.f3780d != null) {
                        this.f3780d.mo400b(this.f3779c);
                    }
                    e.printStackTrace();
                }
            } finally {
                query.close();
            }
        }
    }

    public zb(Context context) {
        this.f3776a = null;
        this.f3776a = context;
    }

    @Override // p000.vb
    /* renamed from: a */
    public void mo57a(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        ub ubVar = (ub) dc.m953e().m962j(str);
        if (ubVar == null) {
            throw new IllegalStateException("the data source not register");
        }
        gc.m1272a(new RunnableC0752a(hashMap, str, ubVar, ccVar));
    }
}

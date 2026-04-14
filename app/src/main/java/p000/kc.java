package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class kc implements cc {

    /* renamed from: f */
    public static kc f1989f;

    /* renamed from: a */
    public Context f1990a = null;

    /* renamed from: b */
    public SharedPreferences f1991b = null;

    /* renamed from: c */
    public String f1992c = null;

    /* renamed from: d */
    public int f1993d = 1;

    /* renamed from: e */
    public HashMap<String, String> f1994e = new HashMap<>(5);

    /* renamed from: c */
    public static kc m1902c() {
        if (f1989f == null) {
            f1989f = new kc();
        }
        return f1989f;
    }

    @Override // p000.cc
    /* renamed from: a */
    public void mo399a(bc<?> bcVar) {
        try {
            if (!bcVar.mo309b().equals("mcms_services")) {
                String mo311d = bcVar.mo311d();
                Log.d("mcms", "service :" + mo311d + " update successed");
                this.f1991b.edit().putString(mo311d + ".updated_at", this.f1994e.get(mo311d)).apply();
                this.f1991b.edit().putString(mo311d + ".service_url", bcVar.mo310c()).apply();
                qi.m2813d().m2818f(53, mo311d);
                return;
            }
            ArrayList<?> mo313f = bcVar.mo313f();
            if (mo313f != null) {
                Iterator<?> it = mo313f.iterator();
                while (it.hasNext()) {
                    lc lcVar = (lc) it.next();
                    String m2105a = lcVar.m2105a();
                    this.f1994e.put(m2105a, lcVar.m2107c());
                    bc<?> m956c = dc.m953e().m956c(m2105a);
                    if (m956c != null) {
                        m956c.mo316i(lcVar.m2105a());
                        m956c.mo308a(lcVar.m2106b());
                        dc.m953e().m963k(m956c);
                        Log.d("mcms", ">>>>>>> registered new  data source [" + m956c.mo309b() + "] update-at:" + lcVar.m2107c() + "url:" + lcVar.m2106b());
                        m1905f(lcVar.m2105a());
                    } else {
                        Log.d("mcms", ">>>>>>> not found [" + m2105a + "] corresponding data source implementation");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p000.cc
    /* renamed from: b */
    public void mo400b(bc<?> bcVar) {
        Log.d("mcms", ">>>>>>>>>>   receive data fail " + bcVar.mo309b());
        int i = this.f1993d - 1;
        this.f1993d = i;
        if (i == 0) {
            m1904e(this.f1992c, true);
        }
    }

    /* renamed from: d */
    public void m1903d(Context context, String str) {
        this.f1990a = context;
        this.f1991b = context.getSharedPreferences("mcms_services", 0);
        this.f1992c = str;
        m1904e(str, false);
    }

    /* renamed from: e */
    public final void m1904e(String str, boolean z) {
        Log.d("mcms", "main service url:" + str);
        jc jcVar = new jc();
        jcVar.mo316i("mcms_services");
        jcVar.mo308a(str);
        dc.m953e().m963k(jcVar);
        dc.m953e().m954a(jcVar, z, this, null);
    }

    /* renamed from: f */
    public void m1905f(String str) {
        String string = this.f1991b.getString(str + ".updated_at", "");
        if (string.equals("") || !string.equals(this.f1994e.get(str))) {
            Log.i("mcms", ">>>> found new update service:" + str);
            dc.m953e().m960h(str, this);
            if (str.equals("browser.qa")) {
                rd.m2851M().x0("home_load_times", 0);
            }
        }
    }
}

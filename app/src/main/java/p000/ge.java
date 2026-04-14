package p000;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public class ge {

    /* renamed from: c */
    public static ge f1514c;

    /* renamed from: a */
    public long f1515a;

    /* renamed from: b */
    public Random f1516b = null;

    /* renamed from: ge$a */
    public class C0335a implements Comparator<nh> {
        public C0335a(ge geVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(nh nhVar, nh nhVar2) {
            return nhVar.f2392a.compareTo(nhVar2.f2392a);
        }
    }

    /* renamed from: e */
    public static ge m1328e() {
        if (f1514c == null) {
            f1514c = new ge();
        }
        return f1514c;
    }

    /* renamed from: a */
    public final void m1329a(ArrayList<nh> arrayList, int i, String str) {
        ArrayList mo313f;
        ub ubVar = (ub) dc.m953e().m957d(str);
        if (ubVar == null || (mo313f = ubVar.mo313f()) == null) {
            return;
        }
        int size = mo313f.size();
        if (mo313f == null || size <= 0) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            nh nhVar = (nh) mo313f.get(this.f1516b.nextInt(size));
            if (!arrayList.contains(nhVar)) {
                arrayList.add(nhVar);
                i2++;
            }
            if (i2 >= i) {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m1330b(ArrayList<nh> arrayList, int i) {
        try {
            Cursor query = uh.s0().getReadableDatabase().query("search_his", th.f3094i, null, null, null, null, "last_search DESC", i + "");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(query.getColumnIndex("key_words"));
                        nh nhVar = new nh();
                        nhVar.f2392a = string;
                        arrayList.add(nhVar);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final nh m1331c(String str, String str2) {
        ArrayList mo313f;
        ub ubVar = (ub) dc.m953e().m957d(str2);
        if (ubVar == null || (mo313f = ubVar.mo313f()) == null) {
            return null;
        }
        for (int i = 0; i < mo313f.size(); i++) {
            nh nhVar = (nh) mo313f.get(i);
            if (nhVar.f2392a.equals(str)) {
                return nhVar;
            }
        }
        return null;
    }

    /* renamed from: d */
    public nh m1332d(String str) {
        nh m1331c = m1331c(str, "browser.hotword.baidu_std");
        return m1331c == null ? m1331c(str, "browser.hotword.baidu_ad") : m1331c;
    }

    /* renamed from: f */
    public nh m1333f() {
        return m1344q(nc.m2298A().m2310M() ? this.f1516b.nextInt(5) == 3 ? "browser.hotword.baidu_ad" : "browser.hotword.baidu_std" : "browser.hotword.global");
    }

    /* renamed from: g */
    public ArrayList<nh> m1334g() {
        ArrayList<nh> arrayList = new ArrayList<>();
        m1330b(arrayList, 5);
        return arrayList;
    }

    /* renamed from: h */
    public String m1335h() {
        return nc.m2298A().m2340y().equals("zh-CN") ? "browser.sug.baidu" : "browser.sug.bing";
    }

    /* renamed from: i */
    public ArrayList<nh> m1336i() {
        ArrayList<nh> arrayList = new ArrayList<>();
        m1342o(arrayList);
        return arrayList;
    }

    /* renamed from: j */
    public void m1337j() {
        this.f1516b = new Random();
        m1339l();
        m1338k();
    }

    /* renamed from: k */
    public final void m1338k() {
        og ogVar = new og(true);
        ogVar.mo308a("http://top.baidu.com/mobile_v2/buzz/hotspot");
        ogVar.mo316i("browser.hotword.baidu_std");
        dc.m953e().m963k(ogVar);
        ng ngVar = new ng(true);
        ngVar.mo308a("http://m.hao123.com/hao123_api/api/cpc/cms/?tn=1013843g");
        ngVar.mo316i("browser.hotword.baidu_ad");
        dc.m953e().m963k(ngVar);
        tg tgVar = new tg(true);
        tgVar.mo308a("http://trends.mobitech-search.xyz/mobitech/trends?p_key=FSTMINBR8513CE34&user_id=%user_id%&c=%country%");
        tgVar.mo316i("browser.hotword.global");
        dc.m953e().m963k(tgVar);
    }

    /* renamed from: l */
    public final void m1339l() {
        bc<?> ahVar;
        String str;
        if (nc.m2298A().m2340y().equals("zh-CN")) {
            ahVar = new pg(true);
            ahVar.mo308a("http://suggestion.baidu.com/su?from=1013843g&wd=%wd%&json=1");
            str = "browser.sug.baidu";
        } else {
            ahVar = new ah(true);
            ahVar.mo308a("http://sugg.search.yahoo.net/sg/?output=json&nresults=10&command=%wd%");
            str = "browser.sug.bing";
        }
        ahVar.mo316i(str);
        dc.m953e().m963k(ahVar);
    }

    /* renamed from: m */
    public final void m1340m() {
        dc.m953e().m959g("browser.hotword.baidu_std");
        dc.m953e().m959g("browser.hotword.baidu_ad");
    }

    /* renamed from: n */
    public final void m1341n() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("user_id", cj.m496z().m498B().m339K());
        String m2325j = nc.m2298A().m2325j();
        if (m2325j == null) {
            m2325j = "";
        }
        hashMap.put("country", m2325j);
        dc.m953e().m961i("browser.hotword.global", null, hashMap);
    }

    /* renamed from: o */
    public void m1342o(ArrayList<nh> arrayList) {
        int i;
        String str;
        if (rd.m2851M().f2800A) {
            return;
        }
        if (nc.m2298A().m2310M()) {
            m1329a(arrayList, 5, "browser.hotword.baidu_std");
            i = 1;
            str = "browser.hotword.baidu_ad";
        } else {
            i = 7;
            str = "browser.hotword.global";
        }
        m1329a(arrayList, i, str);
        Collections.sort(arrayList, new C0335a(this));
    }

    /* renamed from: p */
    public void m1343p() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f1515a >= 600000) {
            String m2340y = nc.m2298A().m2340y();
            if (!rd.m2851M().f2800A && m1345r()) {
                if (m2340y.equals("zh-CN")) {
                    m1340m();
                } else {
                    m1341n();
                }
            }
            this.f1515a = currentTimeMillis;
        }
    }

    /* renamed from: q */
    public final nh m1344q(String str) {
        ArrayList mo313f;
        int size;
        ub ubVar = (ub) dc.m953e().m957d(str);
        if (ubVar == null || (mo313f = ubVar.mo313f()) == null || (size = mo313f.size()) <= 1) {
            return null;
        }
        return (nh) mo313f.get(this.f1516b.nextInt(size));
    }

    /* renamed from: r */
    public boolean m1345r() {
        return nc.m2298A().m2310M();
    }
}

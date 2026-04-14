package p000;

import android.text.TextUtils;
import com.mmbox.xbrowser.BrowserActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.nk;

/* loaded from: classes.dex */
public class ke {

    /* renamed from: g */
    public static ke f2002g;

    /* renamed from: a */
    public final Pattern f2003a = Pattern.compile("[\\u1100-\\u11ff\\uac00-\\ud7af\\u3130–\\u318F\\u3200–\\u32FF\\uA960–\\uA97F\\uD7B0–\\uD7FF\\uFF00–\\uFFEF]");

    /* renamed from: b */
    public final Pattern f2004b = Pattern.compile("[\\u4e00-\\u9fa5]");

    /* renamed from: c */
    public final Pattern f2005c = Pattern.compile("^[\\u0000-\\u007f]+$");

    /* renamed from: d */
    public final Pattern f2006d = Pattern.compile("[А-Яа-яЁё]");

    /* renamed from: e */
    public final Pattern f2007e = Pattern.compile("^[\\u3040-\\u30ff\\u31f0-\\u31ff]+$");

    /* renamed from: f */
    public lk f2008f;

    /* renamed from: ke$a */
    public class C0423a implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0425c f2009a;

        public C0423a(InterfaceC0425c interfaceC0425c) {
            this.f2009a = interfaceC0425c;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p.indexOf("application/json") >= 0 || m2707p.indexOf("text/json") >= 0) {
                try {
                    try {
                        this.f2009a.mo58a(ke.this.m1917g(pkVar.m2702k().m2827Q()));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } finally {
                    pkVar.m2702k().close();
                }
            }
        }
    }

    /* renamed from: ke$b */
    public class C0424b implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0425c f2011a;

        public C0424b(ke keVar, InterfaceC0425c interfaceC0425c) {
            this.f2011a = interfaceC0425c;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null) {
                return;
            }
            if (m2707p.indexOf("application/json") >= 0 || m2707p.indexOf("text/json") >= 0) {
                try {
                    try {
                        this.f2011a.mo58a(new JSONObject(pkVar.m2702k().m2827Q()).getJSONArray("trans").getJSONObject(0).getString("dst"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } finally {
                    pkVar.m2702k().close();
                }
            }
        }
    }

    /* renamed from: ke$c */
    public interface InterfaceC0425c {
        /* renamed from: a */
        void mo58a(String str);
    }

    public ke() {
        this.f2008f = null;
        this.f2008f = new lk();
    }

    /* renamed from: a */
    public static long m1910a(long j, String str) {
        for (int i = 0; i < str.length() - 2; i += 3) {
            long charAt = str.charAt(i + 2);
            int parseInt = (int) (97 <= charAt ? charAt - 87 : Integer.parseInt(((char) charAt) + ""));
            long j2 = '+' == str.charAt(i + 1) ? j >>> parseInt : j << parseInt;
            j = '+' == str.charAt(i) ? (j + j2) & 4294967295L : j ^ j2;
        }
        return j;
    }

    /* renamed from: b */
    public static String m1911b(long j, long j2, String str, boolean z) {
        int i;
        int length;
        ArrayList arrayList = new ArrayList();
        if (z && (length = str.length()) > 30) {
            int i2 = (length / 2) - 5;
            int i3 = length - 10;
            str = "" + str.substring(0, 10) + str.substring(i2, i2 + 10) + str.substring(i3, i3 + 10);
        }
        int i4 = 0;
        while (i4 < str.length()) {
            int charAt = str.charAt(i4);
            if (128 <= charAt) {
                if (2048 > charAt) {
                    charAt = (charAt >> 6) | 192;
                } else {
                    if (55296 == (charAt & 64512) && (i = i4 + 1) < str.length() && 56320 == (64512 & str.charAt(i))) {
                        charAt = ((charAt & 1023) << 10) + 65536 + (str.charAt(i) & 1023);
                        arrayList.add(Integer.valueOf((charAt >> 18) | 240));
                        arrayList.add(Integer.valueOf(((charAt >> 12) & 63) | 128));
                        i4 = i;
                    } else {
                        arrayList.add(Integer.valueOf((charAt >> 12) | 224));
                        arrayList.add(Integer.valueOf(((charAt >> 6) & 63) | 128));
                    }
                    charAt = (charAt & 63) | 128;
                }
            }
            arrayList.add(Integer.valueOf(charAt));
            i4++;
        }
        long j3 = j;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            j3 = m1910a(j3 + ((Integer) arrayList.get(i5)).intValue(), "+-a^+6");
        }
        long m1910a = j2 ^ m1910a(j3, "+-3^+b+-f");
        if (m1910a < 0) {
            m1910a = (m1910a & 2147483647L) + 2147483648L;
        }
        double d = m1910a;
        Double.isNaN(d);
        long j4 = (long) (d % 1000000.0d);
        return j4 + "." + (j ^ j4);
    }

    /* renamed from: h */
    public static ke m1913h() {
        if (f2002g == null) {
            f2002g = new ke();
        }
        return f2002g;
    }

    /* renamed from: d */
    public String m1914d(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 0) {
            return "unknown";
        }
        Matcher matcher = this.f2007e.matcher(str);
        if (matcher != null && matcher.find()) {
            return "jp";
        }
        Matcher matcher2 = this.f2003a.matcher(str);
        if (matcher2 != null && matcher2.find()) {
            return "kor";
        }
        Matcher matcher3 = this.f2006d.matcher(str);
        if (matcher3 != null && matcher3.find()) {
            return "ru";
        }
        Matcher matcher4 = this.f2005c.matcher(str);
        if (matcher4 != null && matcher4.find()) {
            return "en";
        }
        Matcher matcher5 = this.f2004b.matcher(str);
        return (matcher5 == null || !matcher5.find()) ? "unknown" : "zh";
    }

    /* renamed from: e */
    public final void m1915e(String str, InterfaceC0425c interfaceC0425c, int i) {
        String m1918i = m1918i(str);
        String m1911b = m1911b(320305L, 131321201L, str, true);
        try {
            ek ekVar = new ek();
            ekVar.m1088a("from", m1914d(str));
            ekVar.m1088a("to", m1918i);
            ekVar.m1088a("query", str);
            ekVar.m1088a("token", "d7fd3b512305f8531393abee1233e4b0");
            ekVar.m1088a("sign", m1911b);
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m("https://fanyi.baidu.com/basetrans");
            c0490b.m2396f("User-Agent", od.f2484e);
            c0490b.m2396f("Cookie", "BAIDUID=D7CF30ED3DC2BAF711A287954C39B4DF:FG=1");
            c0490b.m2400j(ekVar.m1089b());
            this.f2008f.m2170z(c0490b.m2397g()).m3137e(new C0424b(this, interfaceC0425c));
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public final void m1916f(String str, InterfaceC0425c interfaceC0425c, int i) {
        String m1918i = m1918i(str);
        String m2301D = nc.m2298A().m2301D();
        String m1911b = m1911b(406398L, 2087938574L, str, false);
        if (m1918i.equals("do_not_tran")) {
            return;
        }
        String replace = (!nc.m2298A().m2310M() ? "http://translate.google.com/translate_a/single?client=t&sl=auto&tl=%to%&hl=%local%&dt=at&dt=bd&dt=ex&dt=ld&dt=md&dt=qca&dt=rw&dt=rm&dt=ss&dt=t&ie=UTF-8&oe=UTF-8&source=btn&ssel=0&tsel=0&kc=0&tk=%tk%" : "http://translate.google.cn/translate_a/single?client=t&sl=auto&tl=%to%&hl=%local%&dt=at&dt=bd&dt=ex&dt=ld&dt=md&dt=qca&dt=rw&dt=rm&dt=ss&dt=t&ie=UTF-8&oe=UTF-8&source=btn&ssel=0&tsel=0&kc=0&tk=%tk%").replace("%to%", m1918i).replace("%tk%", m1911b).replace("%local%", m2301D);
        ek ekVar = new ek();
        ekVar.m1088a("q", str);
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(replace);
        c0490b.m2400j(ekVar.m1089b());
        this.f2008f.m2170z(c0490b.m2397g()).m3137e(new C0423a(interfaceC0425c));
    }

    /* renamed from: g */
    public final String m1917g(String str) {
        try {
            return new JSONArray(str).getJSONArray(0).getJSONArray(0).getString(0);
        } catch (JSONException e) {
            e.printStackTrace();
            return "no result ,Please give feedback to browser author";
        }
    }

    /* renamed from: i */
    public String m1918i(String str) {
        String m1914d = m1914d(str);
        String m2301D = nc.m2298A().m2301D();
        if (m2301D.indexOf(m1914d) < 0) {
            return m2301D;
        }
        String m2879T = rd.m2851M().m2879T("the_second_lan", null);
        return m2879T != null ? m2879T : "en";
    }

    /* renamed from: j */
    public void m1919j(String str) {
        String m1918i = m1918i(str);
        if (m1918i == null) {
            m1918i = "en";
        }
        nc.m2298A().m2310M();
        BrowserActivity.M0().i1("http://translate.google.cn/m/translate#auto/%to%/%text%".replace("%to%", m1918i).replace("%text%", str), true, 0);
    }

    /* renamed from: k */
    public void m1920k(String str, InterfaceC0425c interfaceC0425c, int i) {
        if (nc.m2298A().m2310M()) {
            m1915e(str, interfaceC0425c, i);
        } else {
            m1916f(str, interfaceC0425c, i);
        }
    }
}

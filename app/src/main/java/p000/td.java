package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mmbox.xbrowser.BrowserActivity;
import p000.rd;

/* loaded from: classes.dex */
public class td {

    /* renamed from: d */
    public static td f3067d;

    /* renamed from: a */
    public String f3068a = null;

    /* renamed from: b */
    public long f3069b = 0;

    /* renamed from: c */
    public String f3070c = null;

    /* renamed from: td$a */
    public class C0622a {

        /* renamed from: a */
        public String f3071a = null;

        public C0622a(td tdVar) {
        }
    }

    /* renamed from: s */
    public static td m3094s() {
        if (f3067d == null) {
            f3067d = new td();
        }
        return f3067d;
    }

    /* renamed from: A */
    public boolean m3095A(String str) {
        C0622a m3124r = m3124r(15, str);
        return m3124r != null && m3124r.f3071a.equals("true");
    }

    /* renamed from: B */
    public boolean m3096B(String str) {
        C0622a m3124r = m3124r(12, str);
        return m3124r == null || m3124r.f3071a.equals("true");
    }

    /* renamed from: C */
    public boolean m3097C(String str) {
        C0622a m3124r = m3124r(9, str);
        return m3124r != null && m3124r.f3071a.equals("true");
    }

    /* renamed from: D */
    public String m3098D() {
        Cursor query = uh.s0().getReadableDatabase().query("host_list", th.f3093h, "host_type= ?", new String[]{"9"}, null, null, null);
        String str = "";
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    do {
                        boolean z = query.getString(query.getColumnIndexOrThrow("extra")).equals("true");
                        if (TextUtils.isEmpty(str)) {
                            if (z) {
                                str = query.getString(query.getColumnIndexOrThrow("host"));
                            }
                        } else if (z) {
                            str = str + "," + query.getString(query.getColumnIndexOrThrow("host"));
                        }
                    } while (query.moveToNext());
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                query.close();
                throw th;
            }
            query.close();
        }
        return str;
    }

    /* renamed from: E */
    public void m3099E(String str, boolean z) {
        m3107a(12, str, z ? "true" : "false");
    }

    /* renamed from: F */
    public void m3100F() {
        this.f3068a = null;
    }

    /* renamed from: G */
    public void m3101G(int i, String str) {
        uh.s0().getWritableDatabase().delete("host_list", "host = ? AND host_type = ? ", new String[]{str, i + ""});
        if (i != 0 && i == 1) {
            id.d0().c1(str);
        }
        BrowserActivity.M0().m666Z("native_call_delete_host('" + str + "')");
    }

    /* renamed from: H */
    public void m3102H(String str) {
        uh.s0().getWritableDatabase().delete("host_list", "host = ?", new String[]{str});
        BrowserActivity.M0().l1();
    }

    /* renamed from: I */
    public void m3103I(int i) {
        uh.s0().getWritableDatabase().delete("host_list", "host_type = ? ", new String[]{i + ""});
        BrowserActivity.M0().m666Z("native_call_clearHosts()");
    }

    /* renamed from: J */
    public void m3104J(String str, boolean z) {
        m3107a(14, str, z ? "true" : "false");
    }

    /* renamed from: K */
    public final long m3105K(SQLiteDatabase sQLiteDatabase, int i, String str, String str2) {
        Cursor query = sQLiteDatabase.query("host_list", th.f3093h, "host= ? AND host_type= ?", new String[]{str, i + ""}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    long j = query.getLong(query.getColumnIndexOrThrow("_id"));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("host_type", Integer.valueOf(i));
                    contentValues.put("host", str);
                    contentValues.put("extra", str2);
                    sQLiteDatabase.update("host_list", contentValues, "_id=" + j, null);
                    return j;
                }
            } finally {
                query.close();
            }
        }
        zi.m3821k().m3825m("syncable_host").m2133p();
        return -1L;
    }

    /* renamed from: L */
    public boolean m3106L(String str) {
        C0622a m3124r = m3124r(11, str);
        return m3124r != null && m3124r.f3071a.equals("true");
    }

    /* renamed from: a */
    public void m3107a(int i, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("host_type", Integer.valueOf(i));
        contentValues.put("host", str);
        contentValues.put("extra", str2);
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        if (m3105K(writableDatabase, i, str, str2) < 0) {
            writableDatabase.insert("host_list", null, contentValues);
        }
        if (i != 0 && i == 1) {
            id.d0().m1641E(str);
        }
        m3100F();
        zi.m3821k().m3825m("syncable_host").m2133p();
    }

    /* renamed from: b */
    public void m3108b(String str, boolean z) {
        m3107a(16, str, z ? "true" : "false");
    }

    /* renamed from: c */
    public boolean m3109c(String str) {
        C0622a m3124r = m3124r(14, str);
        return m3124r != null && m3124r.f3071a.equals("true");
    }

    /* renamed from: d */
    public void m3110d(String str, boolean z) {
        m3107a(3, str, z ? "true" : "false");
    }

    /* renamed from: e */
    public void m3111e(String str, boolean z) {
        m3107a(5, str, z ? "true" : "false");
    }

    /* renamed from: f */
    public void m3112f(String str, boolean z) {
        m3107a(4, str, z ? "true" : "false");
    }

    /* renamed from: g */
    public void m3113g(String str, boolean z) {
        m3107a(13, str, z ? "true" : "false");
    }

    /* renamed from: h */
    public void m3114h(String str, boolean z) {
        m3107a(10, str, z ? "true" : "false");
    }

    /* renamed from: i */
    public final void m3115i(boolean z) {
        if (CookieManager.getInstance().acceptCookie() != z) {
            CookieManager.getInstance().setAcceptCookie(z);
        }
    }

    /* renamed from: j */
    public final void m3116j(WebSettings webSettings, boolean z) {
        if (webSettings.getJavaScriptEnabled() != z) {
            webSettings.setJavaScriptEnabled(z);
        }
    }

    /* renamed from: k */
    public final void m3117k(WebView webView, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        WebSettings settings;
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f3069b;
        Log.i("domain-set", ">>>>>> cur:" + currentTimeMillis + " mLastChangeTime:" + this.f3069b + " val:" + j);
        StringBuilder sb = new StringBuilder();
        sb.append("current domain:");
        sb.append(this.f3068a);
        sb.append("new domain:");
        sb.append(str);
        Log.i("domain-set", sb.toString());
        Log.i("domain-set", "current ua:" + webView.getSettings().getUserAgentString());
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f3068a) || (!this.f3068a.equals(str) && j > 1000)) {
            this.f3068a = str;
            this.f3069b = currentTimeMillis;
            Cursor query = uh.s0().getReadableDatabase().query("host_list", th.f3093h, "host = ? ", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        z = false;
                        z2 = false;
                        z3 = false;
                        do {
                            int i = query.getInt(query.getColumnIndexOrThrow("host_type"));
                            String string = query.getString(query.getColumnIndexOrThrow("extra"));
                            if (i == 2) {
                                if (string == null) {
                                    string = null;
                                }
                                if (!rd.m2851M().m2867F().equals(string)) {
                                    str2 = rd.m2851M().e0(string);
                                    settings = webView.getSettings();
                                    m3118l(settings, str2);
                                    z = true;
                                }
                            } else if (i == 4) {
                                Log.i("domain-set", "change js settings by " + str + "js-enable:" + string);
                                if (string.equals("false")) {
                                    m3116j(webView.getSettings(), false);
                                } else if (string.equals("true")) {
                                    m3116j(webView.getSettings(), true);
                                }
                                z2 = true;
                            } else if (i == 5) {
                                if (string.equals("false")) {
                                    Log.i("domain-set", "change cookies settings by " + str);
                                    m3115i(false);
                                    z3 = true;
                                }
                            } else if (i == 11) {
                                if (string.equals("true")) {
                                    Log.i("domain-set", "view in desktop mode :" + str);
                                    str2 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.61 Safari/537.36";
                                    settings = webView.getSettings();
                                    m3118l(settings, str2);
                                    z = true;
                                }
                            } else if (i == 7 && !TextUtils.isEmpty(string)) {
                                int i2 = 100;
                                try {
                                    i2 = Integer.parseInt(string);
                                } catch (Exception unused) {
                                }
                                webView.getSettings().setTextZoom(i2);
                            }
                        } while (query.moveToNext());
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                    if (!z) {
                        m3118l(webView.getSettings(), rd.m2851M().m2868G());
                    }
                    if (!z2) {
                        m3116j(webView.getSettings(), rd.m2851M().g0);
                    }
                    if (z3) {
                        return;
                    }
                    m3115i((!rd.m2851M().f2844s || rd.m2851M().f2849x) ? rd.m2851M().i0 : false);
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* renamed from: l */
    public final void m3118l(WebSettings webSettings, String str) {
        String str2;
        String userAgentString = webSettings.getUserAgentString();
        if (str == null || !userAgentString.equals(str)) {
            if (str == null && (str2 = this.f3070c) != null && str2.equals(webSettings.getUserAgentString())) {
                return;
            }
            if (!rd.m2851M().f2843r) {
                webSettings.setUserAgentString(str);
            }
            if (str == null) {
                this.f3070c = webSettings.getUserAgentString();
            }
            Log.i("domain-set", "ua changed current ua string:" + webSettings.getUserAgentString());
        }
    }

    /* renamed from: m */
    public void m3119m(WebView webView, String str) {
        m3120n(webView, str, false);
    }

    /* renamed from: n */
    public void m3120n(WebView webView, String str, boolean z) {
        if (z) {
            this.f3068a = null;
        }
        if (str.startsWith("http")) {
            m3117k(webView, ee.m1062d().m1063a(str, 1004));
        } else if (str.startsWith("file:///")) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        if (str.indexOf("xbext.com") > 0) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
    }

    /* renamed from: o */
    public void m3121o(String str, boolean z) {
        m3107a(15, str, z ? "true" : "false");
    }

    /* renamed from: p */
    public void m3122p(String str, boolean z) {
        m3107a(9, str, z ? "true" : "false");
    }

    /* renamed from: q */
    public void m3123q(String str, boolean z) {
        m3107a(11, str, z ? "true" : "false");
    }

    /* renamed from: r */
    public C0622a m3124r(int i, String str) {
        C0622a c0622a = null;
        if (str == null) {
            return null;
        }
        Cursor query = uh.s0().getReadableDatabase().query("host_list", th.f3093h, "host_type= ? AND host = ?", new String[]{i + "", str}, null, null, null);
        if (query != null) {
            try {
                try {
                    if (query.moveToFirst()) {
                        C0622a c0622a2 = new C0622a(this);
                        try {
                            c0622a2.f3071a = query.getString(query.getColumnIndexOrThrow("extra"));
                        } catch (Exception unused) {
                        }
                        c0622a = c0622a2;
                    }
                } catch (Exception unused2) {
                }
            } finally {
                query.close();
            }
        }
        return c0622a;
    }

    /* renamed from: t */
    public String m3125t(String str) {
        rd.C0564c f0;
        C0622a m3124r = m3124r(2, str);
        return (m3124r == null || m3124r.f3071a == null || (f0 = rd.m2851M().f0(m3124r.f3071a)) == null) ? rd.m2851M().f0("ua_default").f2855b : f0.f2855b;
    }

    /* renamed from: u */
    public boolean m3126u(String str) {
        C0622a m3124r = m3124r(16, str);
        return m3124r == null ? rd.m2851M().f2817R : m3124r.f3071a.equals("true");
    }

    /* renamed from: v */
    public boolean m3127v(String str) {
        C0622a m3124r = m3124r(3, str);
        return m3124r == null || m3124r.f3071a.equals("true");
    }

    /* renamed from: w */
    public boolean m3128w(String str) {
        C0622a m3124r = m3124r(5, str);
        return m3124r == null ? rd.m2851M().i0 : m3124r.f3071a.equals("true");
    }

    /* renamed from: x */
    public boolean m3129x(String str) {
        C0622a m3124r = m3124r(4, str);
        return m3124r == null ? rd.m2851M().g0 : m3124r.f3071a.equals("true");
    }

    /* renamed from: y */
    public boolean m3130y(String str) {
        C0622a m3124r = m3124r(13, str);
        return m3124r == null || m3124r.f3071a.equals("true");
    }

    /* renamed from: z */
    public boolean m3131z(String str) {
        C0622a m3124r = m3124r(10, str);
        return m3124r == null || m3124r.f3071a.equals("true");
    }
}

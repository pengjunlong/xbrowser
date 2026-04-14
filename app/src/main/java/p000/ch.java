package p000;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.xbrowser.play.R;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.ec;
import p000.nk;
import p000.xb;

/* loaded from: classes.dex */
public class ch {

    /* renamed from: e */
    public static ch f337e;

    /* renamed from: a */
    public u0<String, String> f338a = new u0<>();

    /* renamed from: b */
    public u0<String, String> f339b = new u0<>();

    /* renamed from: c */
    public u0<String, String> f340c = null;

    /* renamed from: d */
    public u0<String, String> f341d = null;

    /* renamed from: ch$a */
    public class C0076a implements MessageQueue.IdleHandler {
        public C0076a() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            ch.this.i0();
            return false;
        }
    }

    /* renamed from: ch$b */
    public class C0077b implements ec.InterfaceC0287b {
        public C0077b(ch chVar) {
        }

        @Override // p000.ec.InterfaceC0287b
        /* renamed from: a */
        public void mo471a(Drawable drawable) {
            Log.i("user-script", "download icon success");
        }

        @Override // p000.ec.InterfaceC0287b
        /* renamed from: b */
        public void mo472b() {
        }
    }

    /* renamed from: ch$c */
    public class C0078c implements xb.InterfaceC0708d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f343a;

        public C0078c(ch chVar, CountDownLatch countDownLatch) {
            this.f343a = countDownLatch;
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: a */
        public void mo93a() {
            this.f343a.countDown();
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: b */
        public void mo94b(String str, String str2) {
            this.f343a.countDown();
        }
    }

    /* renamed from: ch$d */
    public class C0079d implements MessageBoxBase.InterfaceC0102b {

        /* renamed from: a */
        public final /* synthetic */ String f344a;

        public C0079d(ch chVar, String str) {
            this.f344a = str;
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: a */
        public void mo473a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("methodName", "GM_notification");
                jSONObject.put("callbackName", "onclick");
                String quote = JSONObject.quote(jSONObject.toString());
                BrowserActivity.M0().m666Z("nav_call_exec_gm_callback('" + this.f344a + "'," + quote + ")");
            } catch (Exception unused) {
            }
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: b */
        public void mo474b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        public void onDismiss() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("methodName", "GM_notification");
                jSONObject.put("callbackName", "ondone");
                String quote = JSONObject.quote(jSONObject.toString());
                BrowserActivity.M0().m666Z("nav_call_exec_gm_callback('" + this.f344a + "'," + quote + ")");
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ch$e */
    public class C0080e implements uj {

        /* renamed from: a */
        public final /* synthetic */ String f345a;

        /* renamed from: b */
        public final /* synthetic */ String f346b;

        /* renamed from: c */
        public final /* synthetic */ String f347c;

        public C0080e(String str, String str2, String str3) {
            this.f345a = str;
            this.f346b = str2;
            this.f347c = str3;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            try {
                ch.this.m470z(this.f345a, this.f346b, -1);
            } catch (Exception unused) {
            }
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0061 -> B:6:0x0061). Please report as a decompilation issue!!! */
        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            try {
                try {
                    try {
                        if (pkVar.m2705n() < 400) {
                            ch.this.m426C(this.f345a, this.f346b, 2);
                            ch.this.m424A(this.f345a, this.f346b, pkVar, this.f347c);
                            ch.this.m426C(this.f345a, this.f346b, 4);
                        } else {
                            ch.this.m470z(this.f345a, this.f346b, pkVar.m2705n());
                        }
                    } catch (JSONException unused) {
                    }
                } catch (IOException unused2) {
                    ch.this.m470z(this.f345a, this.f346b, -1);
                } catch (IllegalStateException unused3) {
                    ch.this.m470z(this.f345a, this.f346b, -3);
                } catch (JSONException unused4) {
                    ch.this.m470z(this.f345a, this.f346b, -2);
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: ch$f */
    public class C0081f implements uj {

        /* renamed from: a */
        public final /* synthetic */ String f349a;

        public C0081f(String str) {
            this.f349a = str;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2827Q;
            int m3088d;
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null || m2707p.indexOf("application/json") < 0) {
                BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
                return;
            }
            try {
                try {
                    m2827Q = pkVar.m2702k().m2827Q();
                    m3088d = tc.m3088d(new JSONObject(m2827Q), "status", -1);
                } catch (Exception unused) {
                    BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
                }
                if (m3088d != 1 && m3088d != 2 && m3088d != 0 && m3088d != 3) {
                    BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
                }
                String e0 = ch.this.e0(this.f349a, m2827Q, 0);
                BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_success));
                BrowserActivity.M0().m666Z("nav_call_update_btn_state('" + e0 + "')");
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: ch$g */
    public class C0082g implements uj {

        /* renamed from: a */
        public final /* synthetic */ String f351a;

        /* renamed from: ch$g$a */
        public class a implements Runnable {

            /* renamed from: ch$g$a$a, reason: collision with other inner class name */
            public class C0786a implements MessageBoxBase.InterfaceC0102b {
                public C0786a(a aVar) {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: a */
                public void mo473a() {
                    String m339K = cj.m496z().m498B().m339K();
                    try {
                        m339K = URLEncoder.encode(m339K, "utf-8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                    BrowserActivity.M0().f1(he.m1471k().m1487o() + "&user_id=" + m339K);
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: b */
                public void mo474b() {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                public void onDismiss() {
                }
            }

            public a(C0082g c0082g) {
            }

            @Override // java.lang.Runnable
            public void run() {
                dd.m965b().m973i(BrowserActivity.M0().v0(), BrowserActivity.M0().getString(R.string.toast_post_script_success), BrowserActivity.M0().getString(R.string.btn_text_view), new C0786a(this), false);
            }
        }

        public C0082g(String str) {
            this.f351a = str;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            BrowserActivity.M0().B1("Netwrok error!");
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            BrowserActivity M0;
            String string;
            if (pkVar.m2705n() != 200) {
                BrowserActivity.M0().B1("Upload fail server status code:" + pkVar.m2705n());
                return;
            }
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null || m2707p.indexOf("application/json") < 0) {
                return;
            }
            try {
                int i = new JSONObject(pkVar.m2702k().m2827Q()).getInt("status");
                if (i == 1) {
                    BrowserActivity.M0().runOnUiThread(new a(this));
                } else if (i == 2) {
                    ch.this.v0(this.f351a, BrowserActivity.M0().getString(R.string.share_script_title) + "[" + ch.this.m443T(this.f351a) + "]");
                } else {
                    if (i == 3) {
                        M0 = BrowserActivity.M0();
                        string = BrowserActivity.M0().getString(R.string.toast_script_under_review);
                    } else if (i == 4) {
                        M0 = BrowserActivity.M0();
                        string = BrowserActivity.M0().getString(R.string.toast_script_not_approved);
                    } else if (i == 0) {
                        M0 = BrowserActivity.M0();
                        string = BrowserActivity.M0().getString(R.string.toast_script_exist);
                    }
                    M0.B1(string);
                }
            } catch (JSONException unused) {
            } catch (Throwable th) {
                pkVar.m2702k().close();
                throw th;
            }
            pkVar.m2702k().close();
        }
    }

    /* renamed from: ch$h */
    public class C0083h implements uj {

        /* renamed from: a */
        public final /* synthetic */ String f353a;

        public C0083h(String str) {
            this.f353a = str;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
            BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if ((m2707p == null || m2707p.indexOf("text/javascript") < 0) && m2707p.indexOf("text/plain") < 0 && m2707p.indexOf("application/javascript") < 0) {
                BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_failed));
                return;
            }
            try {
                try {
                    ch.this.e0(this.f353a, pkVar.m2702k().m2827Q(), 1);
                    BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_success));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: ch$i */
    public class RunnableC0084i implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f355a;

        /* renamed from: ch$i$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                RunnableC0084i runnableC0084i = RunnableC0084i.this;
                ch.this.m430G(runnableC0084i.f355a);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0084i(String str) {
            this.f355a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m973i(BrowserActivity.M0().v0(), BrowserActivity.M0().getString(R.string.toast_found_tampermonkey_script), BrowserActivity.M0().getString(R.string.btn_text_install), new a(), false);
        }
    }

    /* renamed from: ch$j */
    public class C0085j {

        /* renamed from: a */
        public HashMap<String, String> f358a = new HashMap<>();

        public C0085j(ch chVar) {
        }

        /* renamed from: a */
        public final String m477a(String[] strArr) {
            String str;
            String str2;
            String str3 = null;
            for (int i = 0; i < strArr.length; i++) {
                String str4 = strArr[i];
                if (str4.indexOf("://") > 0) {
                    str = Uri.parse(strArr[i]).getPath();
                    str2 = Uri.parse(strArr[i]).getHost();
                } else {
                    str = null;
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    str4 = !str2.equals("*") ? str2 : (TextUtils.isEmpty(str) || str.equals("/*")) ? "*" : str;
                }
                str3 = str3 == null ? str4 : str3 + "," + str4;
                if (str4.equals("*")) {
                    return "*";
                }
            }
            return str3;
        }

        /* renamed from: b */
        public String m478b() {
            String str = this.f358a.get("description:" + nc.m2298A().m2340y());
            if (str == null) {
                str = this.f358a.get("description:" + nc.m2298A().m2301D());
            }
            return str == null ? this.f358a.get("description") : str;
        }

        /* renamed from: c */
        public String m479c() {
            String str = this.f358a.get("match");
            String m477a = str != null ? m477a(str.split(",")) : null;
            if (TextUtils.isEmpty(m477a) || !m477a.equals("*")) {
                String str2 = this.f358a.get("include");
                if (!TextUtils.isEmpty(str2)) {
                    String m477a2 = m477a(str2.split(","));
                    if (TextUtils.isEmpty(m477a)) {
                        m477a = m477a2;
                    } else {
                        m477a = m477a + "," + m477a2;
                    }
                }
            }
            return TextUtils.isEmpty(m477a) ? "*" : m477a;
        }

        /* renamed from: d */
        public String m480d(String str) {
            return this.f358a.get(str);
        }

        /* renamed from: e */
        public String m481e() {
            String str = this.f358a.get("name:" + nc.m2298A().m2340y());
            if (str == null) {
                str = this.f358a.get("name:" + nc.m2298A().m2301D());
            }
            return str == null ? this.f358a.get("name") : str;
        }

        /* renamed from: f */
        public final int m482f(String str) {
            if (TextUtils.isEmpty(str) || str.equals("raw-script")) {
                return 2;
            }
            return str.equals("bookmarklet") ? 3 : 0;
        }

        /* renamed from: g */
        public int m483g() {
            if (this.f358a.size() > 0) {
                return m482f(m480d("type"));
            }
            return 0;
        }

        /* renamed from: h */
        public void m484h(String str, String str2) {
            String str3;
            if ((str.equals("include") || str.equals("match") || str.equals("require") || str.equals("exclude") || str.equals("resource")) && (str3 = this.f358a.get(str)) != null) {
                str2 = str3 + (str.equals("resource") ? "`" : ",") + str2;
            }
            this.f358a.put(str, str2);
        }
    }

    /* renamed from: X */
    public static ch m419X() {
        if (f337e == null) {
            f337e = new ch();
        }
        return f337e;
    }

    /* renamed from: A */
    public final void m424A(String str, String str2, pk pkVar, String str3) {
        String encodeToString;
        String str4;
        String str5 = str3;
        String url = pkVar.m2712u().m2389o().toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", "GM_xmlhttpRequest");
        jSONObject.put("callbackName", "onload");
        jSONObject.put("readyState", 4);
        jSONObject.put("status", pkVar.m2705n());
        jSONObject.put("statusText", pkVar.m2710s());
        jSONObject.put("finalUrl", url);
        String m2707p = pkVar.m2707p("Content-Type");
        if (TextUtils.isEmpty(m2707p)) {
            m2707p = "text/plain";
        }
        gk m2709r = pkVar.m2709r();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i = 0; i < m2709r.m1368g(); i++) {
            String m1366d = m2709r.m1366d(i);
            String m1369h = m2709r.m1369h(i);
            Log.i("user-script", "name:" + m1366d + " val: " + m1369h);
            stringBuffer.append(m1366d);
            stringBuffer.append(": ");
            stringBuffer.append(URLDecoder.decode(m1369h));
            stringBuffer.append("\r\n");
            if (m1366d.toLowerCase().equals("set-cookie")) {
                String[] split = m1369h.split(";");
                if (stringBuffer2.length() == 0) {
                    str4 = split[0];
                } else {
                    stringBuffer2.append("; ");
                    str4 = split[0];
                }
                stringBuffer2.append(str4);
            }
        }
        m463s(stringBuffer2, url);
        jSONObject.put("responseHeaders", stringBuffer.toString());
        if (str5.equals("json")) {
            jSONObject.put("response", new JSONObject(pkVar.m2702k().m2827Q()));
        } else {
            if (!str5.equals("document") && m2707p.indexOf("text/html") < 0 && m2707p.indexOf("xml") < 0) {
                if (str5.equals("blob")) {
                    encodeToString = Base64.encodeToString(pkVar.m2702k().m2825L(), 0);
                } else if (str5.equals("arraybuffer")) {
                    encodeToString = Base64.encodeToString(pkVar.m2702k().m2825L(), 0);
                } else if (!TextUtils.isEmpty(str3) && !str5.equals("text")) {
                    jSONObject.put("responseText", pkVar.m2702k().m2827Q());
                    str5 = "text";
                }
                jSONObject.put("response", "");
                jSONObject.put("response_base64", encodeToString);
            }
            jSONObject.put("responseText", pkVar.m2702k().m2827Q());
        }
        jSONObject.put("responseType", str5);
        String quote = JSONObject.quote(jSONObject.toString());
        BrowserActivity M0 = BrowserActivity.M0();
        M0.m666Z("nav_call_exec_gm_callback('" + ("_" + str + "_" + str2 + "_GM_xmlhttpRequest") + "'," + quote + ")");
    }

    /* renamed from: B */
    public final void m425B(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", "GM_xmlhttpRequest");
        jSONObject.put("callbackName", "onloadstart");
        jSONObject.put("status", 0);
        String quote = JSONObject.quote(jSONObject.toString());
        String str3 = "_" + str + "_" + str2 + "_GM_xmlhttpRequest";
        BrowserActivity.M0().m666Z("nav_call_exec_gm_callback('" + str3 + "'," + quote + ")");
    }

    /* renamed from: C */
    public final void m426C(String str, String str2, int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", "GM_xmlhttpRequest");
        jSONObject.put("callbackName", "onreadystatechange");
        jSONObject.put("readyState", i);
        String quote = JSONObject.quote(jSONObject.toString());
        String str3 = "_" + str + "_" + str2 + "_GM_xmlhttpRequest";
        BrowserActivity.M0().m666Z("nav_call_exec_gm_callback('" + str3 + "'," + quote + ")");
    }

    /* renamed from: D */
    public void m427D(String str) {
        String str2 = this.f339b.get(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        BrowserActivity.M0().m666Z(str2);
    }

    /* renamed from: E */
    public void m428E(String str) {
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "script_id= ?", new String[]{str}, null, null, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("script_data"));
                    if (query.getInt(query.getColumnIndex("type")) == 3) {
                        m465u(string);
                    } else {
                        m466v(str, string);
                    }
                }
                query.close();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: F */
    public void m429F(String str) {
        Toast.makeText(BrowserActivity.M0(), R.string.toast_installing_script, 0).show();
        String str2 = he.m1471k().m1483j() + "?resource_id=" + str;
        lk lkVar = new lk();
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str2);
        lkVar.m2170z(c0490b.m2397g()).m3137e(new C0081f(str2));
    }

    /* renamed from: G */
    public void m430G(String str) {
        Toast.makeText(BrowserActivity.M0(), R.string.toast_installing_script, 0).show();
        lk lkVar = new lk();
        lkVar.m2144A(Arrays.asList(mk.HTTP_1_1));
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str);
        rd.m2851M();
        c0490b.m2396f("User-Agent", rd.H0);
        lkVar.m2170z(c0490b.m2397g()).m3137e(new C0083h(str));
    }

    /* renamed from: H */
    public String m431H(String str) {
        return "/" + od.f2480a + "/" + str;
    }

    /* renamed from: I */
    public final int m432I(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.equals("document-start") || str.equals("document-body")) {
            return 2;
        }
        if (str.equals("document-end")) {
            return 1;
        }
        if (str.equals("document-idle")) {
            return 0;
        }
        if (str.equals("main-menu")) {
            return 3;
        }
        if (str.equals("context-menu")) {
            return 4;
        }
        return str.equals("tool-menu") ? 5 : 0;
    }

    /* renamed from: J */
    public final String m433J(String str) {
        if (this.f340c == null) {
            return null;
        }
        return this.f340c.get(Uri.parse(str).getHost());
    }

    /* renamed from: K */
    public String m434K() {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.f338a.size(); i++) {
            new JSONArray().put(this.f338a.get(Integer.valueOf(i)) + "_main");
        }
        return jSONObject.toString();
    }

    /* renamed from: L */
    public final String m435L(String str) {
        ee m1062d;
        String str2;
        String str3 = "lib.eruda.main";
        if (str.equals("lib.eruda.main")) {
            m1062d = ee.m1062d();
            str2 = "https://cdn.jsdelivr.net/gh/examplecode/third-party-res-for-xbrowser@master/eruda.js";
        } else {
            str3 = "lib.eruda.dom";
            if (str.equals("lib.eruda.dom")) {
                m1062d = ee.m1062d();
                str2 = "https://cdn.jsdelivr.net/npm/eruda-dom";
            } else {
                str3 = "lib.gt.el.cn";
                if (str.equals("lib.gt.el.cn")) {
                    m1062d = ee.m1062d();
                    str2 = "https://en.xbext.com/download/element.js";
                } else {
                    str3 = "lib.gt.el.main";
                    if (str.equals("lib.gt.el.main")) {
                        m1062d = ee.m1062d();
                        str2 = "https://en.xbext.com/download/element_main.js";
                    } else {
                        str3 = "res.gt.css";
                        if (str.equals("res.gt.css")) {
                            m1062d = ee.m1062d();
                            str2 = "https://en.xbext.com/download/translateelement.css";
                        } else {
                            str3 = "lib.gt.lan.cn";
                            if (!str.equals("lib.gt.lan.cn")) {
                                return "";
                            }
                            m1062d = ee.m1062d();
                            str2 = "https://cdn.jsdelivr.net/gh/examplecode/third-party-res-for-xbrowser@master/google_tran_lan_cn.js";
                        }
                    }
                }
            }
        }
        return m1062d.m1068g(str3, str2);
    }

    /* renamed from: M */
    public final String m436M(String str) {
        return nc.m2298A().m2307J() + "/" + Math.abs(("XMonkey_1.0.4_" + str).hashCode());
    }

    /* renamed from: N */
    public final String m437N(String str) {
        try {
            return new String(m438O(str), "utf-8");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: O */
    public final byte[] m438O(String str) {
        String m1063a = ee.m1062d().m1063a(str, 1);
        if (qc.m2785l(m1063a)) {
            return qc.m2795v(m1063a);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!qc.m2785l(m1063a)) {
            xb.m3499l().m3505j(str, new C0078c(this, countDownLatch), 1);
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        return qc.m2795v(m1063a);
    }

    /* renamed from: P */
    public String m439P(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String m441R = m441R(str);
        if (TextUtils.isEmpty(m441R)) {
            return "";
        }
        try {
            return new JSONObject(m441R).getString(str2);
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: Q */
    public String m440Q(String str) {
        String str2 = nc.m2298A().m2307J() + "/" + str;
        if (qc.m2785l(str2)) {
            return qc.m2794u(str2);
        }
        return "mbrowser.showToast('lost lib:" + str + "');";
    }

    /* renamed from: R */
    public final String m441R(String str) {
        String[] strArr = {str};
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "script_id= ?", strArr, null, null, null);
            if (query != null) {
                r9 = query.moveToFirst() ? query.getString(query.getColumnIndex("resources")) : null;
                query.close();
            }
        } catch (Exception unused) {
        }
        return r9;
    }

    /* renamed from: S */
    public String m442S(String str) {
        String[] strArr = {str};
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "script_id= ?", strArr, null, null, null);
            if (query != null) {
                r9 = query.moveToFirst() ? query.getString(query.getColumnIndex("source")) : null;
                query.close();
            }
        } catch (Exception unused) {
        }
        return r9;
    }

    /* renamed from: T */
    public String m443T(String str) {
        try {
            return tc.m3093i(new JSONObject(m445V(str)), "title", "");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: U */
    public String m444U(String str) {
        String m436M = m436M(str);
        return qc.m2785l(m436M) ? qc.m2794u(m436M) : "(function() { mbrowser.showToast('Load user script failed');})();";
    }

    /* renamed from: V */
    public String m445V(String str) {
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "script_id= ?", new String[]{str}, null, null, "create_at DESC");
            if (query != null) {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("title"));
                    String string2 = query.getString(query.getColumnIndex("script_desc"));
                    String string3 = query.getString(query.getColumnIndex("script_data"));
                    String string4 = query.getString(query.getColumnIndex("create_by"));
                    String string5 = query.getString(query.getColumnIndex("ex_point"));
                    int i = query.getInt(query.getColumnIndex("status"));
                    cursor = query;
                    jSONObject.put("id", oc.m2537n(str));
                    jSONObject.put("script_id", str);
                    if (TextUtils.isEmpty(string)) {
                        string = "unnamed";
                    }
                    jSONObject.put("title", string);
                    if (TextUtils.isEmpty(string2)) {
                        string2 = "";
                    }
                    jSONObject.put("script_desc", string2);
                    jSONObject.put("script_data", string3);
                    if (string4 == null) {
                        string4 = "";
                    }
                    jSONObject.put("create_by", string4);
                    jSONObject.put("ex_point", string5);
                    jSONObject.put("status", i);
                } else {
                    cursor = query;
                }
                cursor.close();
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: W */
    public String m446W() {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, null, null, null, null, "create_at DESC");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("script_id"));
                        String string2 = query.getString(query.getColumnIndex("title"));
                        String string3 = query.getString(query.getColumnIndex("script_desc"));
                        String string4 = query.getString(query.getColumnIndex("icon_url"));
                        int i = query.getInt(query.getColumnIndex("type"));
                        if (TextUtils.isEmpty(string4)) {
                            string4 = m464t(i);
                        }
                        int i2 = query.getInt(query.getColumnIndex("status"));
                        jSONObject.put("id", oc.m2537n(string));
                        jSONObject.put("script_id", string);
                        if (TextUtils.isEmpty(string2)) {
                            string2 = "Unnamed";
                        }
                        jSONObject.put("title", string2);
                        if (TextUtils.isEmpty(string3)) {
                            string3 = "Empty";
                        }
                        jSONObject.put("script_desc", string3);
                        jSONObject.put("icon_url", string4);
                        jSONObject.put("status", i2);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: Y */
    public final boolean m447Y(String str, String str2) {
        String str3 = str + str2;
        u0<String, String> u0Var = this.f341d;
        return (u0Var == null || u0Var.get(str3) == null) ? false : true;
    }

    /* renamed from: Z */
    public void m448Z(String str) {
        Toast.makeText(BrowserActivity.M0(), R.string.toast_installing_script, 0).show();
        try {
            e0(str, qc.m2794u(str), 2);
            BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_install_script_success));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m449a(String str) {
        try {
            uh.s0().getWritableDatabase().execSQL("DELETE FROM resource_map WHERE resource_key='" + str + "'");
        } catch (Exception unused) {
        }
    }

    public void a0() {
        Looper.myQueue().addIdleHandler(new C0076a());
    }

    /* renamed from: b */
    public String m450b(String str, String str2) {
        String m439P = m439P(str, str2);
        try {
            return !TextUtils.isEmpty(m439P) ? new String(m438O(m439P), "utf-8") : "";
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public void b0(kb kbVar, String str) {
        ld m2075p;
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "ex_point= ? AND status= ?", new String[]{str, "1"}, null, null, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(query.getColumnIndex("script_id"));
                        CharSequence string2 = query.getString(query.getColumnIndex("title"));
                        String string3 = query.getString(query.getColumnIndex("icon_url"));
                        int i = query.getInt(query.getColumnIndex("type"));
                        Drawable drawable = null;
                        if (TextUtils.isEmpty(string3)) {
                            string3 = m464t(i);
                        }
                        boolean z = (TextUtils.isEmpty(string3) || (drawable = vd.m3309c().m3313e(string3, string3, 5)) == null) ? false : true;
                        int hashCode = string.hashCode();
                        if (drawable == null) {
                            drawable = BrowserActivity.M0().getResources().getDrawable(R.drawable.ic_script);
                        }
                        if (z) {
                            kbVar.mo1880g(string2, drawable, hashCode, Integer.MAX_VALUE, string).mo2500n();
                        } else {
                            kbVar.mo1880g(string2, drawable, hashCode, Integer.MAX_VALUE, string);
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
            if (str.equals("ep.menu.tool") && (m2075p = BrowserActivity.M0().l0().m2075p()) != null && (m2075p instanceof WebViewBrowserController)) {
                ((WebViewBrowserController) m2075p).Q0(kbVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public String m451c(String str, String str2) {
        byte[] bArr;
        String m439P = m439P(str, str2);
        String m2994k = sc.m2994k(m439P);
        try {
            bArr = m438O(m439P);
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr == null) {
            return "";
        }
        return "data:" + m2994k + ";base64," + Base64.encodeToString(bArr, 0);
    }

    public void c0(WebView webView) {
        boolean z = rd.m2851M().f2835j;
    }

    /* renamed from: d */
    public void m452d(String str, String str2) {
        dd.m965b().m972h(BrowserActivity.M0().v0(), tc.m3092h(new JSONObject(str2), "text"), BrowserActivity.M0().getString(R.string.btn_text_ok), new C0079d(this, "_" + str + "_GM_notification"));
    }

    public void d0(WebView webView) {
        m468x(webView, "inject_nightmode.js");
    }

    /* renamed from: e */
    public void m453e(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject(str3);
        String m3092h = tc.m3092h(jSONObject, "url");
        JSONObject m3089e = tc.m3089e(jSONObject, "headers");
        String m3092h2 = tc.m3092h(jSONObject, "data");
        String m3093i = tc.m3093i(jSONObject, "responseType", "text");
        lk lkVar = new lk();
        lkVar.m2144A(Arrays.asList(mk.HTTP_1_1));
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(m3092h);
        String m2868G = rd.m2851M().m2868G();
        if (m2868G == null) {
            m2868G = rd.H0;
        }
        c0490b.m2396f("User-Agent", m2868G);
        c0490b.m2396f("Accept-Language", "zh-CN,zh;q=0.9,en;q=0.8");
        c0490b.m2396f("Accept", "*/*");
        String m433J = m433J(m3092h);
        String cookie = CookieManager.getInstance().getCookie(m3092h);
        if (!TextUtils.isEmpty(cookie)) {
            if (TextUtils.isEmpty(m433J)) {
                m433J = cookie;
            } else {
                m433J = m433J + "; " + cookie;
            }
        }
        if (!TextUtils.isEmpty(m433J)) {
            c0490b.m2396f("Cookie", m433J.trim());
        }
        if (m3089e != null) {
            Iterator<String> keys = m3089e.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                c0490b.m2398h(next, m3089e.getString(next));
            }
        }
        if (!TextUtils.isEmpty(m3092h2)) {
            c0490b.m2400j(ok.m2580d(jk.m1824c(m3089e != null ? tc.m3093i(m3089e, "Content-type", "application/x-www-form-urlencoded") : "application/x-www-form-urlencoded"), m3092h2));
        }
        nk m2397g = c0490b.m2397g();
        m425B(str, str2);
        lkVar.m2170z(m2397g).m3137e(new C0080e(str, str2, m3093i));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String e0(String str, String str2, int i) {
        String str3;
        String str4;
        String str5;
        SQLiteDatabase writableDatabase;
        if (i == 0) {
            return w0(str2, str);
        }
        if (i != 1 && i != 2) {
            throw new IllegalStateException("unknown source type");
        }
        String m336H = cj.m496z().m498B().m336H();
        String m3376e = wc.m3376e(str);
        C0085j n0 = n0(str2);
        String m481e = n0.m481e() == null ? "unknown" : n0.m481e();
        String m478b = n0.m478b() == null ? m481e : n0.m478b();
        if (n0.m480d("author") != null) {
            m336H = n0.m480d("author");
        }
        String str6 = m336H;
        String m480d = n0.m480d("require") == null ? null : n0.m480d("require");
        String m480d2 = n0.m480d("exclude") == null ? null : n0.m480d("exclude");
        String m480d3 = n0.m480d("icon") == null ? null : n0.m480d("icon");
        String m479c = n0.m479c();
        String m0 = m0(n0.m480d("resource") == null ? null : n0.m480d("resource"));
        String m480d4 = n0.m480d("version") == null ? "1.0" : n0.m480d("version");
        String m480d5 = n0.m480d("include") == null ? null : n0.m480d("include");
        String m480d6 = n0.m480d("match") != null ? n0.m480d("match") : null;
        int m432I = m432I(n0.m480d("run-at"));
        int m483g = n0.m483g();
        if (m432I == 3) {
            str4 = "ep.menu.main";
        } else if (m432I == 4) {
            str4 = "ep.menu.context";
        } else {
            if (m432I != 5) {
                str3 = m479c;
                if (TextUtils.isEmpty(m480d3)) {
                    m480d3 = m464t(m483g);
                }
                str5 = m480d3;
                m459o(str5);
                writableDatabase = uh.s0().getWritableDatabase();
                String str7 = m478b;
                if (x0(writableDatabase, m3376e, m481e, m478b, str5, str6, str2, str3, m480d, m480d2, m0, m480d5, m480d6, m480d4, m432I, m483g) < 0) {
                    k0(writableDatabase, m3376e, m481e, str7, str6, str2, str3, m480d, m480d2, str5, str, m0, m480d5, m480d6, m480d4, m432I, m483g);
                }
                BrowserActivity.M0().m666Z("native_call_notify_add_new('" + oc.m2537n(m3376e) + "','" + m3376e + "','" + str5 + "','" + m481e + "','" + str7 + "',1)");
                zi.m3821k().m3825m("syncable_user_script").m2133p();
                return m3376e;
            }
            str4 = "ep.menu.tool";
        }
        str3 = str4;
        if (TextUtils.isEmpty(m480d3)) {
        }
        str5 = m480d3;
        m459o(str5);
        writableDatabase = uh.s0().getWritableDatabase();
        String str72 = m478b;
        if (x0(writableDatabase, m3376e, m481e, m478b, str5, str6, str2, str3, m480d, m480d2, m0, m480d5, m480d6, m480d4, m432I, m483g) < 0) {
        }
        BrowserActivity.M0().m666Z("native_call_notify_add_new('" + oc.m2537n(m3376e) + "','" + m3376e + "','" + str5 + "','" + m481e + "','" + str72 + "',1)");
        zi.m3821k().m3825m("syncable_user_script").m2133p();
        return m3376e;
    }

    public final String f0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "[]";
        }
        String[] split = str.split("[,`]");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        for (int i = 0; i < split.length; i++) {
            String str2 = split[i];
            if (i == 0) {
                stringBuffer.append("'");
            } else {
                stringBuffer.append(",'");
            }
            stringBuffer.append(str2);
            stringBuffer.append("'");
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x015c A[Catch: Exception -> 0x0175, TryCatch #0 {Exception -> 0x0175, blocks: (B:12:0x006e, B:14:0x007d, B:17:0x0084, B:19:0x00e9, B:22:0x0167, B:27:0x00f1, B:31:0x0154, B:34:0x015c, B:35:0x0163, B:36:0x0160, B:37:0x00f9, B:40:0x0100, B:41:0x0107, B:43:0x010a, B:45:0x0112, B:47:0x0129, B:49:0x0141, B:51:0x0147, B:56:0x014e, B:63:0x0171), top: B:11:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0160 A[Catch: Exception -> 0x0175, TryCatch #0 {Exception -> 0x0175, blocks: (B:12:0x006e, B:14:0x007d, B:17:0x0084, B:19:0x00e9, B:22:0x0167, B:27:0x00f1, B:31:0x0154, B:34:0x015c, B:35:0x0163, B:36:0x0160, B:37:0x00f9, B:40:0x0100, B:41:0x0107, B:43:0x010a, B:45:0x0112, B:47:0x0129, B:49:0x0141, B:51:0x0147, B:56:0x014e, B:63:0x0171), top: B:11:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g0(String str, int i) {
        if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
            String host = Uri.parse(str).getHost();
            if (td.m3094s().m3131z(host)) {
                String m3003t = sc.m3003t(str);
                try {
                    Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "status= ? AND auto_run_at= ? AND (ex_point= ? OR ex_point LIKE ?)", new String[]{"1", i + "", "*", "%" + m3003t + "%"}, null, null, null);
                    if (query != null) {
                        if (query.moveToFirst()) {
                            boolean z = false;
                            do {
                                String string = query.getString(query.getColumnIndex("script_id"));
                                query.getString(query.getColumnIndex("include_script"));
                                String string2 = query.getString(query.getColumnIndex("script_data"));
                                String string3 = query.getString(query.getColumnIndex("exclude"));
                                String string4 = query.getString(query.getColumnIndex("ex_point"));
                                query.getString(query.getColumnIndex("title"));
                                query.getString(query.getColumnIndex("script_desc"));
                                query.getString(query.getColumnIndex("create_by"));
                                query.getString(query.getColumnIndex("version"));
                                int i2 = query.getInt(query.getColumnIndex("type"));
                                if (TextUtils.isEmpty(string3) || string3.indexOf(host) < 0) {
                                    if (!string4.equals("*") && string4.indexOf(host) < 0) {
                                        String[] split = string4.split(",");
                                        for (String str2 : split) {
                                            if (!str2.equals(m3003t)) {
                                                if (!str2.equals("." + m3003t)) {
                                                    if (!str2.equals("*." + m3003t) && (!str2.startsWith("*") || str2.indexOf(m3003t) <= 0)) {
                                                    }
                                                }
                                            }
                                        }
                                        if (z && !m447Y(str, string)) {
                                            if (i2 != 3) {
                                                m465u(string2);
                                            } else {
                                                m466v(string, string2);
                                            }
                                            j0(str, string);
                                            z = false;
                                        }
                                    }
                                    z = true;
                                    if (z) {
                                        if (i2 != 3) {
                                        }
                                        j0(str, string);
                                        z = false;
                                    }
                                }
                            } while (query.moveToNext());
                        }
                        query.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final String h0(String str, Context context) {
        if (!str.startsWith("http") && str.indexOf(47) < 0) {
            try {
                return oc.m2522T(context.getAssets().open("js/" + str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final void i0() {
        m460p("lib.eruda.main");
        m460p("lib.eruda.dom");
        m460p("lib.gt.el.cn");
        m460p("lib.gt.el.main");
        m460p("res.gt.css");
        m460p("lib.gt.lan.cn");
    }

    /* renamed from: j */
    public final void m454j(StringBuffer stringBuffer) {
        stringBuffer.append("})();\n");
    }

    public final void j0(String str, String str2) {
        if (this.f341d != null) {
            String str3 = str + str2;
            this.f341d.put(str3, str3);
        }
    }

    /* renamed from: k */
    public final void m455k(StringBuffer stringBuffer) {
        stringBuffer.append("function GM_addStyle (cssStr) {\n    var D               = document;\n    var newNode         = D.createElement ('style');\n    newNode.textContent = cssStr;\n    var targ    = D.getElementsByTagName ('head')[0] || D.body || D.documentElement;\n    targ.appendChild (newNode);\n    return newNode;\n}\n");
        stringBuffer.append("function GM_addElement(p1, p2, p3) {\n    if(typeof p1 == 'object') {\n        var e = document.createElement(p2);\n        for(var i in p3) {\n            if(i == 'textContent') {\n                e.innerHTML = p3[i];\n            } else {\n                e.setAttribute(i,p3[i]);\n            }\n\n        }\n        p1.appendChild(e);\n        return e;\n\n    } else if(typeof p1 =='string'){\n        var head = document.getElementsByTagName('head').item(0);\n        var e = document.createElement(p1);\n        for(var i in p2) {\n            if(i == 'textContent') {\n                e.innerHTML = p2[i];\n            } else {\n                e.setAttribute(i,p2[i]);\n            }\n        }\n        head.appendChild(e);\n        return e;\n    } \n    return p1;\n}\n");
        stringBuffer.append("function GM_getValue(name,defaultVal) {\n    var s = mbrowser.GM_getValue(user_script_id,name);\n    if(!s) {\n        return defaultVal ;\n    }\n    try {\n     let o =  JSON.parse(s);\n     return o.value;\n    } catch(e) {\n        return defaultVal;\n    }\n}\n");
        stringBuffer.append("function GM_setValue(name,value) {\n    var o = { \"name\":name,\"value\":value};\n    var val = JSON.stringify(o);\n    var oldValue = GM_getValue(name);\n    if(oldValue && oldValue != value) {\n        for(var i = 0; i < value_change_listeners.length; i++) {\n            var l = value_change_listeners[i];\n            if(l.name == name && l.callback) {\n                l.callback(name,oldValue,value,false);\n            }\n        }\n    }\n    mbrowser.GM_setValue(user_script_id,name,val);\n}\n");
        stringBuffer.append("function GM_listValues() {\n    var values = [];\n    var s =  mbrowser.GM_listValueKeys(user_script_id);\n    try {\n        let keys =  JSON.parse(s);\n        for (var i=0, len = keys.length; i < len; i++){\n            values.push(GM_getValue(keys[i]));\n        }\n    } catch(e) {\n        return values;\n    }\n    return values;\n}\n");
        stringBuffer.append("function GM_deleteValue(name) {\n    mbrowser.GM_deleteValue(user_script_id,name);\n}\n");
        stringBuffer.append("function GM_addValueChangeListener(name,callback) {\n    var listener = {};\n    listener.listener_id = uuid();\n    listener.name = name;\n    listener.callback = callback;\n    value_change_listeners.push(listener);\n    return  listener.listener_id ;\n}");
        stringBuffer.append("function GM_removeValueChangeListener(listener_id) {\n    var newListeners = [];\n    for(var i = 0; i < value_change_listeners.length; i++) {\n        var listener = value_change_listeners[i];\n        if(listener.listener_id != listener_id) {\n            newListeners.push(listener);\n        }\n    }\n    value_change_listeners = newListeners;\n}");
        stringBuffer.append("function GM_log(message) {\n    console.log(message);\n}\n");
        stringBuffer.append("function GM_notification(message,title,image,onclick) {\n    \n    if(typeof message == 'object') {\n        g_gm_callback_map[\"_\" + user_script_id + \"_GM_notification\"] = message;\n        mbrowser.GM_notification(user_script_id,JSON.stringify(message))\n    } else if(onclick) {\n       let req = { \"text\" : message, \"onclick\" : onclick };\n       g_gm_callback_map[\"_\" + user_script_id + \"_GM_notification\"] = req;\n       mbrowser.GM_notification(user_script_id,JSON.stringify(req));\n    } else {\n        mbrowser.showToast(message);\n    }\n}\n");
        stringBuffer.append("function GM_registerMenuCommand(title,callback) {\n    console.log(\">>>>> register menu command>>> \" + title + \" function:\" + callback);\n    var cmd = {};\n    cmd.title = title;\n    cmd.callback = callback;\n    g_ctx_menu_cmd.push(cmd);\n    mbrowser.GM_registerMenuCommand(title);\n    return title;\n}\n");
        stringBuffer.append("function GM_unregisterMenuCommand(commandid) {\n    var pos = -1;\n    for(var i = 0; i < g_ctx_menu_cmd.length; i ++) {\n        var cmd = g_ctx_menu_cmd[i];\n        if(cmd.title == commandid) {\n            pos = i;\n        }\n    }\n    if(pos >= 0) {\n        g_ctx_menu_cmd.splice(pos,1);\n        mbrowser.GM_unregisterMenuCommand(commandid);\n    }  \n}\n");
        stringBuffer.append("function GM_openInTab(url,detail) {\n    var active = true;\n    if(typeof detail == 'object') {\n        active = detail.active;\n    }     else if(detail == undefined) {       active = false;    }    else {\n        active = !detail;\n    }\n    if(active) {\n        mbrowser.openUrlOnNewTab(url,0);\n    } else {\n        mbrowser.openUrlOnNewTab(url,-1);\n    } \n}\n");
        stringBuffer.append("function GM_download(detail,name) {\n    \n    if(typeof detail == 'object') {\n        var url = detail.url;\n        var name = detail.name;\n        var _confirm = detail.confirm!=undefined?detail.confirm:true;\n        var tag = detail.tag;\n        mbrowser.GM_download(url,name,_confirm,tag == undefined?\"\":tag);\n    } else {\n        mbrowser.GM_download(detail,name == undefined?null:name,true,null);\n    }\n}\n");
        stringBuffer.append("function GM_batch_download(urls,package_name) {\n    alert('this method not implement now');\n}\n");
        stringBuffer.append("function GM_setClipboard(data) {\n    mbrowser.copyToClipboard(data);\n}\n");
        stringBuffer.append("function GM_getResourceText(name) {\n    return mbrowser.GM_getResourceText(user_script_id,name);\n}\n");
        stringBuffer.append("function GM_getResourceURL(name) {\n    return mbrowser.GM_getResourceURL(user_script_id,name);\n}\n");
        stringBuffer.append("function GM_getResourceValue(name) {\n    return mbrowser.GM_getResourceValue(user_script_id,name);\n}\n");
        stringBuffer.append("function GM_xmlhttpRequest(req) {\n    var cross = false;\n    var trans_id = uuid();\n    if(req.url.startsWith(\"http\")) {\n        var reqUrl = new URL(req.url);\n        cross = reqUrl.host != window.location.host \n        || reqUrl.protocol !=  window.location.protocol\n        || reqUrl.port !=  window.location.port;\n    } \n    if(cross) {         \n        g_gm_callback_map[\"_\" + user_script_id + \"_\" + trans_id + \"_GM_xmlhttpRequest\"] = req;\n        if(req.data) {\n           if(req.headers) {\n                if(!req.headers['Content-type']) {\n                    req.headers[\"Content-type\"] = \"application/x-www-form-urlencoded\";\n                }\n            } else {\n                req.headers = { \"Content-type\" : \"application/x-www-form-urlencoded\" };\n            }\n            if(typeof req.data == 'object') {\n                var _formData = null;\n                for(key of req.data.keys()) {\n                    if(!_formData) {\n                        _formData = `${key}=${req.data.get(key)}`\n                    } else {\n                        _formData += `&${key}=${req.data.get(key)}`\n                    }\n                }\n                req.data = _formData;\n            } \n        }\n        mbrowser.GM_xmlhttpRequest(user_script_id,trans_id,JSON.stringify(req));  \n    } \n    else {\n        console.log(\"======== do XMLHttpRequest =========\" + req.url);\n        var xhr = new XMLHttpRequest();\n        xhr.timeout = req.timeout;\n        if(req.responseType) {\n            xhr.responseType = req.responseType;\n        }\n        if(req.onload) {\n            xhr.onload = function() {\n                req.onload(xhr);\n            };\n        }\n        if(req.onerror) {\n            xhr.onerror = function() {\n                req.onerror(xhr);\n            };\n        }\n        if(req.onabort) {\n            xhr.onabort = function() {\n                req.onabort(xhr);\n            };\n        }\n        if(req.onloadstart) {\n            xhr.onloadstart = function() {\n                req.onloadstart(xhr);\n            };\n        }\n        if(req.ontimeout) {\n            xhr.ontimeout = function() {\n                req.ontimeout(xhr);\n            };\n        }\n        if(req.onreadystatechange) {\n            xhr.onreadystatechange = function() {\n                req.onreadystatechange(xhr);\n            };\n        }\n        xhr.open(req.method,req.url);\n        var headers = req.headers;\n        for(var key in headers){\n            xhr.setRequestHeader(key,headers[key]);\n        }\n        xhr.send(req.data);\n    }\n}");
        stringBuffer.append("if (typeof GM == 'undefined') {\n  this.GM = {\n    \"addStyle\" : GM_addStyle,\n    \"deleteValue\" : GM_deleteValue,\n    \"getResourceUrl\" : GM_getResourceURL,\n    \"getValue\" : GM_getValue,\n    \"listValues\" : GM_listValues,\n    \"notification\" : GM_notification,\n    \"openInTab\" : GM_openInTab,\n    \"registerMenuCommand\" : GM_registerMenuCommand,\n    \"setClipboard\" : GM_setClipboard,\n    \"setValue\" : GM_setValue,\n    \"xmlHttpRequest\" : GM_xmlhttpRequest,\n    \"getResourceText\" : GM_getResourceText,\n\n  };\n}\n");
        stringBuffer.append("\nObject.entries(GM).forEach(([name, fun]) => {\n  let old = fun;\n  if (old) {\n    GM[name] = function(...args) {\n      return new Promise((resolve, reject) => {\n        try {\n          resolve(old.apply(this, args));\n        } catch (e) {\n          reject(e);\n        }\n      });\n    };\n  }\n});\n");
    }

    public void k0(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, int i2) {
        ContentValues contentValues;
        try {
            contentValues = new ContentValues();
            try {
                contentValues.put("script_id", str);
                try {
                    contentValues.put("title", str2);
                    try {
                        contentValues.put("script_desc", str3);
                    } catch (Exception unused) {
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                    } catch (Throwable th) {
                        th = th;
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                        throw th;
                    }
                } catch (Exception unused2) {
                    p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                } catch (Throwable th2) {
                    th = th2;
                    p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                    throw th;
                }
            } catch (Exception unused3) {
                p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
            } catch (Throwable th3) {
                th = th3;
                p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                throw th;
            }
        } catch (Exception unused4) {
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            contentValues.put("create_by", str4);
            try {
                contentValues.put("script_data", str5);
                contentValues.put("ex_point", str6);
                try {
                    contentValues.put("include_script", str7);
                    try {
                        contentValues.put("exclude", str8);
                    } catch (Exception unused5) {
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                    } catch (Throwable th5) {
                        th = th5;
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                        throw th;
                    }
                    try {
                        contentValues.put("resources", str11);
                        try {
                            contentValues.put("version", str14);
                            contentValues.put("auto_run_at", Integer.valueOf(i));
                            contentValues.put("icon_url", str9);
                            contentValues.put("source", str10);
                            contentValues.put("auto_run_at", Integer.valueOf(i));
                            contentValues.put("type", Integer.valueOf(i2));
                            contentValues.put("create_at", Long.valueOf(System.currentTimeMillis()));
                            sQLiteDatabase.insert("user_script", null, contentValues);
                        } catch (Exception unused6) {
                        } catch (Throwable th6) {
                            th = th6;
                            p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                            throw th;
                        }
                    } catch (Exception unused7) {
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                    } catch (Throwable th7) {
                        th = th7;
                        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                        throw th;
                    }
                } catch (Exception unused8) {
                    p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                } catch (Throwable th8) {
                    th = th8;
                    p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                    throw th;
                }
            } catch (Exception unused9) {
                p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
            } catch (Throwable th9) {
                th = th9;
                p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
                throw th;
            }
        } catch (Exception unused10) {
            p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
        } catch (Throwable th10) {
            th = th10;
            p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
            throw th;
        }
        p0(str, str2, str3, str4, str5, str7, str11, str8, str12, str13, str14);
    }

    /* renamed from: l */
    public final void m456l(StringBuffer stringBuffer, String str) {
        stringBuffer.append("/* ============ Main script ============ */\n");
        stringBuffer.append(str.replaceAll("CryptoJS", "_CryptoJS"));
        stringBuffer.append("\n");
    }

    public void l0(String str) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0084i(str));
    }

    /* renamed from: m */
    public final void m457m(StringBuffer stringBuffer, String str) {
        for (String str2 : str.split(",")) {
            stringBuffer.append("/*" + str2 + "*/\n");
            String m437N = m437N(str2);
            if (m437N != null) {
                stringBuffer.append(m437N);
            }
        }
        stringBuffer.append("var _CryptoJS = null;\nif(typeof CryptoJS != 'undefined') {\n    _CryptoJS = CryptoJS;\n}\n");
    }

    public final String m0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{}";
        }
        String[] split = str.split("`");
        JSONObject jSONObject = new JSONObject();
        for (String str2 : split) {
            try {
                String[] split2 = str2.split("[ \t]{1,12}");
                String str3 = split2[1];
                jSONObject.put(split2[0], str3);
                m461q(str3);
            } catch (Exception unused) {
            }
        }
        return jSONObject.toString();
    }

    /* renamed from: n */
    public final void m458n(StringBuffer stringBuffer, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        String m2990g = sc.m2990g(str10);
        String quote = TextUtils.isEmpty(str2) ? "\"\"" : JSONObject.quote(str2);
        String quote2 = TextUtils.isEmpty(str3) ? "\"\"" : JSONObject.quote(str3);
        String quote3 = TextUtils.isEmpty(str4) ? "\"\"" : JSONObject.quote(str4);
        String quote4 = TextUtils.isEmpty(str5) ? "\"\"" : JSONObject.quote(str5);
        String quote5 = JSONObject.quote(m2990g);
        stringBuffer.append("(function(){\nvar unsafeWindow = window;\n");
        stringBuffer.append("var user_script_id =\"" + str + "\";\n");
        stringBuffer.append("var value_change_listeners = [];\n");
        stringBuffer.append("var GM_info = {\n                  \"script\": {\n                      \"author\": " + quote3 + ",\n                      \"version\": " + quote4 + ",\n                      \"copyright\": \"\",\n                      \"includes\": " + f0(str8) + ",\n                      \"matches\": " + f0(str9) + ",\n                      \"excludes\": " + f0(str7) + ",\n                      \"resources\": " + t0(str6) + ",\n                      \"description\": " + quote2 + ",\n                      \"homepage\": \"\",\n                      \"name\": " + quote + ",\n                      \"namespace\": \"\"\n                  },\n                  \"version\": \"1.0.4\",\n                  \"scriptMetaStr\": " + quote5 + ",\n                  \"scriptHandler\": \"XMonkey\"\n              };\n");
        stringBuffer.append("function uuid() {\n    var s = [];\n    var hexDigits = \"0123456789abcdef\";\n    for (var i = 0; i < 36; i++) {\n        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);\n    }\n    s[14] = \"4\"; \n    s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1);\n    s[8] = s[13] = s[18] = s[23] = \"-\";\n \n    var uuid = s.join(\"\");\n    return uuid;\n}");
    }

    public final C0085j n0(String str) {
        C0085j c0085j = new C0085j(this);
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes("utf-8"))));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.indexOf("//") >= 0) {
                    if (readLine.indexOf("==/UserScript==") >= 0) {
                        break;
                    }
                    String[] m2991h = sc.m2991h(readLine);
                    if (m2991h != null) {
                        c0085j.m484h(m2991h[0], m2991h[1].trim());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c0085j;
    }

    /* renamed from: o */
    public void m459o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http")) {
            ec.m1059a().m1060b(str, new C0077b(this));
            return;
        }
        if (str.startsWith("data:image")) {
            String[] m3002s = sc.m3002s(str);
            if (m3002s.length > 0) {
                String str2 = m3002s[1];
                String str3 = m3002s[2];
                String m1063a = ee.m1062d().m1063a(str, 1);
                if (str2 == null || !str2.equals("base64")) {
                    return;
                }
                qc.m2797x(Base64.decode(str3, 0), m1063a);
            }
        }
    }

    public void o0(String str, boolean z) {
        StringBuilder sb;
        String m445V = m445V(str);
        lk lkVar = new lk();
        String str2 = he.m1471k().m1485m() + "?resource_id=" + str + "&user_id=" + cj.m496z().m498B().m339K();
        if (z) {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("&forward=true");
        } else {
            sb = nc.m2298A().m2310M() ? new StringBuilder() : new StringBuilder();
            sb.append(str2);
            sb.append("&pub=false");
        }
        String sb2 = sb.toString();
        try {
            ok m2582f = ok.m2582f(jk.m1824c("text/json"), m445V.getBytes("utf-8"));
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(sb2);
            c0490b.m2400j(m2582f);
            lkVar.m2170z(c0490b.m2397g()).m3137e(new C0082g(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: p */
    public final void m460p(String str) {
        if (qc.m2785l(nc.m2298A().m2307J() + "/" + str)) {
            return;
        }
        xb.m3499l().m3501f(nc.m2298A().m2307J(), m435L(str), str, null);
    }

    public final void p0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        StringBuffer stringBuffer = new StringBuffer(512);
        m458n(stringBuffer, str, str2, str3, str4, str11, str7, str8, str9, str10, str5);
        m455k(stringBuffer);
        if (!TextUtils.isEmpty(str6)) {
            m457m(stringBuffer, str6);
        }
        m456l(stringBuffer, str5);
        m454j(stringBuffer);
        String m436M = m436M(str);
        byte[] bytes = stringBuffer.toString().getBytes("UTF-8");
        if (bytes != null) {
            Log.i("user-script", "============ precompiled file ==================\n" + m436M);
            qc.m2797x(bytes, m436M);
        }
    }

    /* renamed from: q */
    public final void m461q(String str) {
        if (qc.m2785l(ee.m1062d().m1063a(str, 9))) {
            return;
        }
        xb.m3499l().m3503h(str);
    }

    public void q0() {
        u0<String, String> u0Var = this.f341d;
        if (u0Var == null) {
            this.f341d = new u0<>();
        } else {
            u0Var.clear();
        }
    }

    /* renamed from: r */
    public void m462r(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            m461q(jSONObject.getString(keys.next()));
        }
    }

    public void r0(String str, String str2) {
        this.f339b.put(str, str2);
    }

    /* renamed from: s */
    public final void m463s(StringBuffer stringBuffer, String str) {
        if (this.f340c == null) {
            this.f340c = new u0<>();
        }
        String host = Uri.parse(str).getHost();
        String stringBuffer2 = stringBuffer.toString();
        if (TextUtils.isEmpty(stringBuffer2)) {
            return;
        }
        this.f340c.put(host, stringBuffer2);
        Log.i("user-script", ">>>> prepare send cookies:" + stringBuffer2);
    }

    public void s0(String str) {
        uh.s0().getWritableDatabase().delete("user_script", "script_id= ?", new String[]{str});
    }

    /* renamed from: t */
    public final String m464t(int i) {
        return i == 0 ? "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAFQAAABUCAMAAAArteDzAAAAq1BMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA0NbREAAAAOHRSTlMAQMAg+4MEAVXTntukYDzq3q9rTy307snGq443MygazZmTiXVbSffiubWVfHFDFRMPCMF/ZuU/CunDbGYAAALUSURBVFjD7ZjZUsIwFIZTWmjLDi2r7ILIDoKa938yczpI6Eyb81e9cYbvKpkcf5P0bEE8ePB/OYYWxuAEKtrTpYRx/PWiwGs+v8iM1Jqc7ET+gFJo3qf8ES8V0306ZNLwRsJuqUHdFWZO4bznSCJgDt+MhhUaVgTPqBztdZi27tL2ZteJr8ZvAiFPqt201QE5yeE68ch0D6lGe12kLAZqbfw9KdC2PUj0VFemrymLXuwYveguIOgPnWPy2kKt+bGrKrN6+lRB+p22b7Ommq0ERkPZblO8QypuvnmJLgqjr2z7Kacg0dH3bEM+ZWEUlW1RJNNWawP9oTJgEPXv/M2t/ZHo211oVuWvRfWJn3WY/I3oNPqIKGMs5DaMvyPOqcFdM/u5gihOUahM9HizJ6pjNIDTSAcozzpOAcjp3oFsgyZmvQWg6lMK0/UW2YLN25WU2U6gvCvrKm/WVWZzWLTDWDP+bIpqlnWsLpVzyVTuUvOUFz3HEkNJJpO/rm+pneFFo7oEi3pU0rE47WCieABSkCx11FrJ2PeFsgAFiSNQXAfy/qNUHGFVancs3oz+9xBTxGOlriMPbPc2WOR5sOhMWa+xOG1iEYW3WxNyQ8xP8fJD/eMEEdVtIhanDVh0T7MTVMy6UEQRLuaBH/R8EhB4pRgqqxYumoMeWwedI1DvP/NmsRwBOksytnWDWt0nWLRpaL76MkYAiy4M3j+VMS6waEhvXUMR1ejEg33Xz+S1InlnLqLOlF28Uqx17G1jTSdU0/hyP1fDHCx6NvwocNEFfJepmR4bGp+hfj+GWDbTO0hPKMvbm2CfIU4LvrFBz5O/RYHk6k1zuA1pLJOfNTp1SEMaDRDN40oyLySPDFpz/ehlCepSUdvzv8d1KzaQIgv2btORhGPOPaeVzE67yl37zJEZGdtAyunILPieKxAGs+7SwQ5e/HAFzsFiqQ4Prnjw4F/zBSBrIiFFx651AAAAAElFTkSuQmCC" : "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAA8FBMVEUAAAB4SSB3QhR7TSd6US2JSQ59RRN7Rhl4PQpzPQ2GSQ+GSBFuOg5/SBh8SRx/PgdtOgl3PQuFRxBmOQvtzpGPRgLw1p/03a3iwYJ1OQKAPwXatXUdTA3SrGvMo2KNUhWbYSXn1p+7ik/z4rzCllmnczexf0MhVRFrOgbiyoyfCgSSFAQoYRa9vYjay5dkfEOURR/JxpOIlFtZi0FRazM8YSU3WR+PLRGhwYvhrYSXomXQg2S+X0a2UTs7eiTl37agrXBKfi+vNSatGhPE2rbPl3DIdFh1jlSdUirpwJSytYAubRueKhjg7NaGonO1bUtNntHaAAAAFHRSTlMAPncsHOudY9u618WShVHw6sqvypFNNF0AAAVnSURBVFjD5ZdpW9pAFIVNwiIiUJVgZmLIQhKRRYsLCsV9X9r+/3/Te+8MmfAARdQvfXqMmDC5L+eemcSw8o9Ly3wJJlNa1b6CUy6yb18AMnJZ/gUgo5Q1OQPQZzFrJnAAZHwqYx0wxGGrxicw+WKWOATKfHyqCEOcJmMF2WnpA1NljjmIWheBcX1JTh7DUX6aTV3kvmRUxmZWcYRy5JDrH7Gj/DBuiryWMqSRHRJhGOd0QIaWtiMNEUYdV7SlJ4vEEaIEB8XycnbmK5vLvGcpg52F2jTesZTN96ioLWprvh0vCoIg9lxJAk/lXGkeT5/LiepWFWXZgUBtZvDkNe2vflwvhk+PvATjBoiRsj1KvJhFd8VZuWtZWWXLTw/HqLCalhWJNy0Hxksz5kvkHNlTJUGKojzFtLNmTJrJayu6S8NWqqJWjRFNe0p7VcfF9OHMwDT1NCeXhVW2Rn6sqpVgakRy7RrJVyjim3Ww7Jmb6ZArkAz58WxFIQEpBEZyJGTZLnZMxKyRDsetYxw0pkDSR227lpYgebLlupktp2crFENuyhBtoG3YiCXfEOMB2sfc3VRIOuZmufQZe5OGiEEcf3+f/EiFIm0sK6moOcyk7FpxlBu0c3Z0fXAoUTVqyeQE8nguARV4KEH1FMfvDh8Pu4AB1YYXRxed3QMk+WTLxiBwfidB9WmQf3V9cdE5uSJQ7/ro7qjT2RnKqOTp9iQos8Ed9DgGiYy710dnR53dfg/8bF9dnP2Eg50DX06ciNTBv9MgDiAVzxBqr6F2iI6uXs/uTuDgWA6q023OdNUaQ4Anw5YpH77e3b1C7SFwGi+dx1+wv3PsJ2sJQSGEzlhezRrDqzuCeYgJRKzDztmvXag9aGw3Gt1OB/d3TvZFSOpzo2bqoWmdISDmtFbleq4Nd0/6WHtwCaAecPCgDyCUWEjcDR3eLGTUgmx6OAIgb9wa5AuFWHt82Wg0/BPYG4N8QQo4566LDwSJtG/chm4RZCWgF6SMQZcHtC9mzceVRHGDmluGAmW2GHTrAMhVoF5f1gIIQiJLJ1115WJzANrChFRITdeq2a4C0bRRZ/1ug9R7PD5+7In8fB8wtIR4pUwA1VszsmJIL6gqkH/Y3909fiHMNsj3t/HSo9aqpIglDwLKUtMDo64lp19cq/vdHhQTiEQc0PPvHwSqc27mJ0HGFj7+8AiHKUwiTQnfhEkbtM4JZLtc3oyUtC0GyQUEIhLdg6ZAorVR67c/DkmClIwigOiahQQESHIatJEEPrg9daokj/Fxa0o5aNghUHAzqCmSEgXkD0a3rYjubXuWyyrlmSCbQD8gghkp1VCDh5t2G5etaG3W45sOrdli/K19PkCO/KENSc/3o7dW+zQAPySH87XMFKhckSAI4bR1O7q3wEBi5nlw/3D+1gJM1E3+3waMb854cFzlPJTn3H9vt1u3N+ejhx+gh9H5zc1tq91un36PbWJgQHixMZW1UoHTOiJTVvB02gaYVJsgXuDIcAACqvPZj9w6rexEdhh7T0/fUU9eFIQJJJHH+frMZ3ToLSDb8gX9k+hIQpQgoTlflnOcgaW9PcBYSFFbut6Wr6FLt/15lmILXcyXPRZwONxkZ6tkwsRNlY5/EzmwxZzxDW3us3oBhkMqtGfLEQo9xhkENFfaBoPupsuV6rCFkckYK8znUEyMcS90ZLmqTwSLAmxztujriAbLElBBXQFSkCDycJixjfzi7zTrFcbQVhQH4RgQhkEceS7HAUxZBzuLVS7g+VTjSkF1om8FhVlkKp9bZVMi9mpB15b7hp1f36hMICqrGzk9b6wsr4xRzuv6Oqqk58uakVn5T/UHcaonOO1JaeYAAAAASUVORK5CYII=";
    }

    public final String t0(String str) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String string = jSONObject.getString(next);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", next);
            jSONObject2.put("url", string);
            jSONArray.put(jSONObject2);
        }
        return jSONArray.toString();
    }

    /* renamed from: u */
    public final void m465u(String str) {
        BrowserActivity.M0().K0(str);
    }

    public int u0(String str) {
        String[] strArr = {str};
        try {
            Cursor query = uh.s0().getReadableDatabase().query("user_script", th.f3099n, "script_id= ?", strArr, null, null, null);
            if (query != null) {
                r9 = query.moveToFirst() ? query.getInt(query.getColumnIndex("status")) : -1;
                query.close();
            }
        } catch (Exception unused) {
        }
        return r9;
    }

    /* renamed from: v */
    public final void m466v(String str, String str2) {
        Log.i("user-script", ">>>>>>> execute script: " + str + "=================");
        if (!qc.m2785l(m436M(str))) {
            try {
                C0085j n0 = n0(str2);
                String str3 = "";
                String m481e = n0.m481e() == null ? "" : n0.m481e();
                String m478b = n0.m478b() == null ? m481e : n0.m478b();
                if (n0.m480d("author") != null) {
                    str3 = n0.m480d("author");
                }
                String str4 = null;
                String m480d = n0.m480d("require") == null ? null : n0.m480d("require");
                String m0 = m0(n0.m480d("resource") == null ? null : n0.m480d("resource"));
                String m480d2 = n0.m480d("version") == null ? "1.0" : n0.m480d("version");
                String m480d3 = n0.m480d("include") == null ? null : n0.m480d("include");
                String m480d4 = n0.m480d("include") == null ? null : n0.m480d("include");
                if (n0.m480d("match") != null) {
                    str4 = n0.m480d("match");
                }
                p0(str, m481e, m478b, str3, str2, m480d, m0, m480d3, m480d4, str4, m480d2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String m431H = m431H(str);
        String str5 = "!(function() {\n    var head = document.getElementsByTagName('html').item(0);\n    var script = document.createElement(\"script\");\n    script.type = \"text/javascript\";\n    script.src= \"" + m431H + "\";\n    if (head) head.appendChild(script);\n    return script;\n})();";
        BrowserActivity.M0().K0("!(function() {\n    var head = document.getElementsByTagName('html').item(0);\n    var script = document.createElement(\"script\");\n    script.type = \"text/javascript\";\n    script.src = \"" + m431H + "\";\n    if (head) {\n        head.appendChild(script);\n     } else {\n       setTimeout(\"_x_inject_script('" + m431H + "')\",25);\n    }\n    return script;\n})();");
    }

    public void v0(String str, String str2) {
        oc.m2521S(BrowserActivity.M0(), str2, he.m1471k().m1492t() + "&filter=forward&resource_id=" + str, "", null, null, null);
    }

    /* renamed from: w */
    public void m467w(String str, boolean z) {
        String[] strArr = {str};
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(z ? 1 : 0));
        writableDatabase.update("user_script", contentValues, "script_id= ?", strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0156 A[Catch: Exception -> 0x0192, TryCatch #2 {Exception -> 0x0192, blocks: (B:36:0x00d1, B:39:0x00dc, B:41:0x00e2, B:42:0x00ed, B:45:0x00fb, B:49:0x0121, B:51:0x0156, B:52:0x017d), top: B:35:0x00d1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String w0(String str, String str2) {
        String string;
        String m3093i;
        C0085j n0;
        String str3;
        String m478b;
        String m480d;
        String m480d2;
        String m480d3;
        String m480d4;
        String m480d5;
        String m0;
        String m480d6;
        String m480d7;
        String m480d8;
        String m3376e;
        String str4;
        String str5;
        String str6;
        SQLiteDatabase writableDatabase;
        String str7 = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string2 = jSONObject.getString("title");
            String string3 = jSONObject.getString("description");
            String string4 = jSONObject.getString("nick_name");
            string = jSONObject.getString("content");
            String m3093i2 = tc.m3093i(jSONObject, "resource_id", null);
            try {
                m3093i = tc.m3093i(jSONObject, "extra", null);
                if (TextUtils.isEmpty(m3093i)) {
                    m3093i = "*";
                }
                n0 = n0(string);
                if (TextUtils.isEmpty(string2)) {
                    string2 = n0.m481e();
                }
                str3 = string2;
                m478b = TextUtils.isEmpty(string3) ? n0.m478b() : string3;
                m480d = n0.m480d("author") == null ? string4 : n0.m480d("author");
                m480d2 = n0.m480d("require");
                m480d3 = n0.m480d("exclude");
                m480d4 = n0.m480d("icon");
                m480d5 = n0.m480d("source");
                m0 = m0(n0.m480d("resource") == null ? null : n0.m480d("resource"));
                m480d6 = n0.m480d("include") == null ? null : n0.m480d("include");
                m480d7 = n0.m480d("match") == null ? null : n0.m480d("match");
                m480d8 = n0.m480d("version") == null ? "1.0" : n0.m480d("version");
                m3376e = TextUtils.isEmpty(m3093i2) ? wc.m3376e(string) : m3093i2;
            } catch (Exception e) {
                e = e;
                str7 = m3093i2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            String str8 = TextUtils.isEmpty(m480d5) ? str2 : m480d5;
            String m464t = TextUtils.isEmpty(m480d4) ? m464t(n0.m483g()) : m480d4;
            m459o(m464t);
            String m479c = n0.m479c();
            if (m479c.equals("*")) {
                m479c = m3093i;
            }
            int m432I = m432I(n0.m480d("run-at"));
            int m483g = n0.m483g();
            if (m432I == 3) {
                str6 = "ep.menu.main";
            } else if (m432I == 4) {
                str6 = "ep.menu.context";
            } else {
                if (m432I != 5) {
                    str4 = m479c;
                    str5 = m3093i;
                    writableDatabase = uh.s0().getWritableDatabase();
                    String str9 = m464t;
                    if (x0(writableDatabase, m3376e, str3, m478b, m464t, m480d, string, str5, m480d2, m480d3, m0, m480d6, m480d7, m480d8, m432I, m483g) < 0) {
                        k0(writableDatabase, m3376e, str3, m478b, m480d, string, str4, m480d2, m480d3, str9, str8, m0, m480d6, m480d7, m480d8, m432I, m483g);
                    }
                    zi.m3821k().m3825m("syncable_user_script").m2133p();
                    xd.m3515i().m3534t();
                    return m3376e;
                }
                str6 = "ep.menu.tool";
            }
            str5 = str6;
            str4 = str5;
            writableDatabase = uh.s0().getWritableDatabase();
            String str92 = m464t;
            if (x0(writableDatabase, m3376e, str3, m478b, m464t, m480d, string, str5, m480d2, m480d3, m0, m480d6, m480d7, m480d8, m432I, m483g) < 0) {
            }
            zi.m3821k().m3825m("syncable_user_script").m2133p();
            xd.m3515i().m3534t();
            return m3376e;
        } catch (Exception e3) {
            e = e3;
            str7 = m3376e;
            e.printStackTrace();
            return str7;
        }
    }

    /* renamed from: x */
    public void m468x(WebView webView, String str) {
        if (str.lastIndexOf(".js") < 0) {
            str = str + ".js";
        }
        String h0 = h0(str, webView.getContext());
        if (h0 != null) {
            webView.loadUrl("javascript:" + h0);
        }
    }

    public long x0(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, int i2) {
        Cursor query = sQLiteDatabase.query("user_script", th.f3099n, "script_id= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                query.close();
                p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            try {
                contentValues.put("title", str2);
                try {
                    contentValues.put("script_desc", str3);
                    contentValues.put("icon_url", str4);
                    try {
                        contentValues.put("create_by", str5);
                        try {
                            contentValues.put("script_data", str6);
                            contentValues.put("ex_point", str7);
                        } catch (Throwable th) {
                            th = th;
                            query.close();
                            p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        query.close();
                        p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    query.close();
                    p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                query.close();
                p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                throw th;
            }
            try {
                contentValues.put("include_script", str8);
                try {
                    contentValues.put("resources", str10);
                    contentValues.put("version", str13);
                    try {
                        contentValues.put("exclude", str9);
                        contentValues.put("auto_run_at", Integer.valueOf(i));
                        contentValues.put("type", Integer.valueOf(i2));
                        contentValues.put("create_at", Long.valueOf(System.currentTimeMillis()));
                        sQLiteDatabase.update("user_script", contentValues, "_id=" + j, null);
                        query.close();
                        p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                        return j;
                    } catch (Throwable th5) {
                        th = th5;
                        query.close();
                        p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                query.close();
                p0(str, str2, str3, str5, str6, str8, str10, str9, str11, str12, str13);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* renamed from: y */
    public void m469y(int i) {
        ld m2075p = BrowserActivity.M0().l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((WebViewBrowserController) m2075p).x0(i);
    }

    /* renamed from: z */
    public final void m470z(String str, String str2, int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", "GM_xmlhttpRequest");
        jSONObject.put("callbackName", "onerror");
        jSONObject.put("readyState", -1);
        jSONObject.put("status", i);
        String quote = JSONObject.quote(jSONObject.toString());
        String str3 = "_" + str + "_" + str2 + "_GM_xmlhttpRequest";
        BrowserActivity.M0().m666Z("nav_call_exec_gm_callback('" + str3 + "'," + quote + ")");
    }
}

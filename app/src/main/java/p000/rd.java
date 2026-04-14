package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import com.xbrowser.play.R;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.le;

/* loaded from: classes.dex */
public class rd implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static String H0 = "Mozilla/5.0 (Linux; Android 8.1.0; MI 8 Build/OPM1.171019.011; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/62.0.3202.84 Mobile Safari/537.36";
    public static String[] I0 = {"long_press_back_btn", "long_press_forward_btn", "long_press_home", "long_press_multi_tab", "long_press_menu", "double_click_blank"};
    public static boolean J0 = false;
    public static rd K0;
    public int A0;
    public int B0;

    /* renamed from: V */
    public int f2821V;

    /* renamed from: W */
    public int f2822W;

    /* renamed from: X */
    public int f2823X;

    /* renamed from: b */
    public LinkedList<WeakReference<WebSettings>> f2827b;

    /* renamed from: c */
    public le f2828c;

    /* renamed from: f */
    public String f2831f;

    /* renamed from: h */
    public SharedPreferences f2833h;
    public boolean m0;

    /* renamed from: a */
    public ArrayList<C0564c> f2826a = null;

    /* renamed from: d */
    public boolean f2829d = true;

    /* renamed from: e */
    public float f2830e = 1.0f;

    /* renamed from: g */
    public Context f2832g = null;

    /* renamed from: i */
    public boolean f2834i = false;

    /* renamed from: j */
    public boolean f2835j = false;

    /* renamed from: k */
    public boolean f2836k = false;

    /* renamed from: l */
    public boolean f2837l = false;

    /* renamed from: m */
    public boolean f2838m = false;

    /* renamed from: n */
    public boolean f2839n = true;

    /* renamed from: o */
    public boolean f2840o = false;

    /* renamed from: p */
    public boolean f2841p = false;

    /* renamed from: q */
    public boolean f2842q = true;

    /* renamed from: r */
    public boolean f2843r = false;

    /* renamed from: s */
    public boolean f2844s = false;

    /* renamed from: t */
    public boolean f2845t = false;

    /* renamed from: u */
    public boolean f2846u = false;

    /* renamed from: v */
    public boolean f2847v = false;

    /* renamed from: w */
    public boolean f2848w = false;

    /* renamed from: x */
    public boolean f2849x = false;

    /* renamed from: y */
    public boolean f2850y = true;

    /* renamed from: z */
    public boolean f2851z = false;

    /* renamed from: A */
    public boolean f2800A = false;

    /* renamed from: B */
    public boolean f2801B = false;

    /* renamed from: C */
    public boolean f2802C = false;

    /* renamed from: D */
    public boolean f2803D = false;

    /* renamed from: E */
    public boolean f2804E = false;

    /* renamed from: F */
    public boolean f2805F = false;

    /* renamed from: G */
    public boolean f2806G = false;

    /* renamed from: H */
    public boolean f2807H = false;

    /* renamed from: I */
    public boolean f2808I = true;

    /* renamed from: J */
    public boolean f2809J = true;

    /* renamed from: K */
    public boolean f2810K = false;

    /* renamed from: L */
    public boolean f2811L = false;

    /* renamed from: M */
    public boolean f2812M = false;

    /* renamed from: N */
    public boolean f2813N = false;

    /* renamed from: O */
    public boolean f2814O = false;

    /* renamed from: P */
    public boolean f2815P = false;

    /* renamed from: Q */
    public boolean f2816Q = false;

    /* renamed from: R */
    public boolean f2817R = true;

    /* renamed from: S */
    public boolean f2818S = false;

    /* renamed from: T */
    public boolean f2819T = true;

    /* renamed from: U */
    public boolean f2820U = false;

    /* renamed from: Y */
    public String f2824Y = null;

    /* renamed from: Z */
    public String f2825Z = null;
    public boolean a0 = false;
    public String b0 = null;
    public int c0 = 30;
    public String d0 = null;
    public boolean e0 = false;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean h0 = false;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean k0 = false;
    public boolean l0 = false;
    public int n0 = 3;
    public boolean o0 = true;
    public boolean p0 = true;
    public boolean q0 = false;
    public boolean r0 = false;
    public boolean s0 = false;
    public boolean t0 = true;
    public boolean u0 = false;
    public boolean v0 = false;
    public boolean w0 = false;
    public String x0 = null;
    public String y0 = null;
    public boolean z0 = true;
    public String C0 = "ua_default";
    public int D0 = 0;
    public int E0 = 0;
    public int F0 = 0;
    public Runnable G0 = new RunnableC0562a();

    /* renamed from: rd$a */
    public class RunnableC0562a implements Runnable {
        public RunnableC0562a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rd rdVar;
            int i;
            DisplayMetrics displayMetrics = rd.this.f2832g.getResources().getDisplayMetrics();
            rd.this.f2830e = displayMetrics.scaledDensity / displayMetrics.density;
            rd.this.f2828c = new le(rd.this.f2832g, new le.C0443c(rd.this.m2902z()), new le.C0444d(rd.this.m2902z()));
            rd.this.f2833h.registerOnSharedPreferenceChangeListener(rd.this);
            if (Build.VERSION.CODENAME.equals("REL")) {
                rd.this.N0(false);
            }
            if (rd.this.f2833h.contains("text_size")) {
                int i2 = C0563b.f2853a[rd.this.c0().ordinal()];
                if (i2 == 1) {
                    rdVar = rd.this;
                    i = 50;
                } else if (i2 == 2) {
                    rdVar = rd.this;
                    i = 75;
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        rdVar = rd.this;
                        i = 200;
                    }
                    rd.this.f2833h.edit().remove("text_size").apply();
                } else {
                    rdVar = rd.this;
                    i = 150;
                }
                rdVar.R0(i);
                rd.this.f2833h.edit().remove("text_size").apply();
            }
            synchronized (rd.class) {
                boolean unused = rd.J0 = true;
                rd.class.notifyAll();
            }
        }
    }

    /* renamed from: rd$b */
    public static /* synthetic */ class C0563b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2853a;

        static {
            int[] iArr = new int[WebSettings.TextSize.values().length];
            f2853a = iArr;
            try {
                iArr[WebSettings.TextSize.SMALLEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2853a[WebSettings.TextSize.SMALLER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2853a[WebSettings.TextSize.LARGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2853a[WebSettings.TextSize.LARGEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: rd$c */
    public class C0564c {

        /* renamed from: a */
        public String f2854a;

        /* renamed from: b */
        public String f2855b;

        /* renamed from: c */
        public String f2856c;

        public C0564c(rd rdVar) {
        }
    }

    public static void E0() {
        synchronized (rd.class) {
            while (!J0) {
                try {
                    rd.class.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: M */
    public static rd m2851M() {
        if (K0 == null) {
            K0 = new rd();
        }
        return K0;
    }

    /* renamed from: Q */
    public static int m2852Q(int i) {
        return (i * 5) + 50;
    }

    /* renamed from: W */
    public static int m2853W(int i) {
        return ((i - 100) / 5) + 10;
    }

    /* renamed from: x */
    public static int m2861x(int i) {
        int i2 = i + 1;
        return i2 > 1 ? i2 + 3 : i2;
    }

    /* renamed from: A */
    public String m2862A() {
        return nc.m2298A().m2305H("app_type", "browser");
    }

    public void A0(String str, String str2) {
        B0(str, str2, false);
    }

    /* renamed from: B */
    public final String m2863B() {
        return m2879T("backup_search_url", "https://wap.sogou.com/web/sl?bid=sogou-mobb-f30402d250ee0d24&keyword=%keywords%");
    }

    public void B0(String str, String str2, boolean z) {
        if (z) {
            this.f2833h.edit().putString(str, str2).commit();
        } else {
            this.f2833h.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: C */
    public final String m2864C() {
        return m2879T("backup_search_url2", "https://m.baidu.com/s?from=1023722n&word=%keywords%");
    }

    public void C0(WebSettings webSettings) {
        webSettings.setSavePassword(true);
        webSettings.setSaveFormData(true);
        CookieManager.getInstance().setAcceptCookie(this.i0);
    }

    /* renamed from: D */
    public String m2865D(String str) {
        String string = this.f2833h.getString("baidu_qa_feecode", "1023722j");
        if (TextUtils.isEmpty(this.y0)) {
            this.y0 = str.replaceAll("from=[a-z0-9_]{1,20}", "from=" + string);
        }
        return this.y0;
    }

    public boolean D0() {
        return this.f2833h.getBoolean("remember_passwords", true);
    }

    /* renamed from: E */
    public int m2866E() {
        return this.f2822W;
    }

    /* renamed from: F */
    public String m2867F() {
        return this.C0;
    }

    public void F0() {
        w0("active-ad-block", false);
        w0("enable-smart-adb", false);
        w0("block-pop-window", false);
        w0("support-instant-tran", false);
        w0("show-ad-block-toast", true);
        w0("enter-night-mode", false);
        w0("follow-sys-dark-mode", true);
        w0("enter-desktop-mode", false);
        w0("enter-private-mode", false);
        w0("use-public-download-dir", false);
        w0("open-search-in-new-tab", false);
        w0("confirm-when-close-tabs", false);
        w0("close-tab-in-order", false);
        w0("force-open-in-bg", false);
        w0("force-open-in-new-tab", false);
        w0("support-cookies-in-priv", true);
        w0("support-super-cache", false);
        w0("auto-clean-web-cache", true);
        w0("support_adjust_brightness", false);
        w0("support-multi-win", false);
        w0("support-quick-gesture", false);
        w0("support-switch-tab-gesture", true);
        w0("disable-pull-to-refresh-gesture", false);
        w0("keep-screen-on", false);
        w0("open-unclose-tab", true);
        w0("clean-web-cache-on-exit", false);
        w0("force-user-scalable", false);
        w0("auto-wrap-when-scaled", false);
        w0("enter_fullscreen_mode", false);
        w0("disable-search-bar-hotword", false);
        w0("do-not-show-search-his", false);
        w0("do-not-show-browser-his", false);
        w0("do-not-show-clipboard-content", false);
        w0("disable-search-suggestion", false);
        w0("support-lookup-words", false);
        w0("support-touch-page-down", false);
        w0("support-volume-page-down", false);
        w0("show-confirm-dlg-on-exit", false);
        w0("return_to_browser", true);
        w0("disable-read-mode", false);
        w0("first-sniff-media", false);
        w0("enable_javascript", true);
        w0("enable_call_app", true);
        w0("enable-dnt", false);
        w0("enable-remote-debug", false);
        w0("disable-third-cookies", false);
        w0("save-user-password", true);
        w0("unlock-to-view-his", false);
        w0("play-video-with-fullscreen", false);
        w0("auto-sniff-media", false);
        w0("deep-sniff-media", false);
        w0("accept_cookies", true);
        w0("remember_passwords", true);
        w0("save_formdata", true);
        w0("show_security_warnings", true);
        w0("hide-add-qa-btn", false);
        w0("autofit_pages", true);
        w0("block_popup_windows", true);
        w0("load_page", true);
        w0("load_images", true);
        w0("enable_light_touch", false);
        w0("normal_layout", false);
        w0("small_screen", false);
        w0("dont-upload-user-exp-data", false);
        w0("enable_geolocation", true);
        w0("show_security_warnings", true);
        w0("clean_history_checked", false);
        w0("clean_search_his_checked", false);
        w0("clean_web_cache_checked", false);
        w0("clean_web_app_cache_checked", false);
        w0("clean_web_cookies_checked", false);
        w0("clean_form_data_checked", false);
        w0("app_crashed", false);
        A0("default_lang_code", null);
        A0("default_text_encoding", null);
        A0("default_zoom", "MEDIUM");
        A0("plugin_state", "ON");
        A0("text_size", "NORMAL");
        A0("user_agent", "ua_default");
        A0("status_bar_style_new", "-1");
        A0("browser_theme", nc.m2298A().m2305H("browser_theme", "default"));
        A0("home_page_bg", null);
        A0("user_download_dir", Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + Environment.DIRECTORY_DOWNLOADS);
        A0("share_message", "");
        A0("review_message", "");
        A0("screen_orientation", nc.m2298A().m2305H("screen_orientation", "portrait"));
        A0("user_search_url", null);
        A0("trans_engine_url", null);
        A0("home_page", null);
        A0("default_downloader", "");
        A0("bind_default_downloader", "");
        x0("good_for_eye_color", 0);
        x0("default_brightness", -1);
        x0("night_brightness", -1);
        x0("back-forward-gesture-trigger-type", 2);
        x0("toolbar_layout_type", 1);
        x0("browser_layout_type", 32772);
        x0("ad_rule_update_circle", 0);
        x0("recovery_tab_type", 0);
        x0("home_icon_style", 0);
        x0("min_font_size", 0);
        x0("text_zoom", 10);
        x0("double_tap_zoom", 5);
        x0("home_icon_alpha", 255);
        x0("save_traffic_strategy", 0);
        x0("last_float_btn_x", -1);
        x0("last_float_btn_y", -1);
        x0("strong_block_hits", 0);
        X0();
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    /* renamed from: G */
    public String m2868G() {
        return e0(this.f2843r ? "ua_destop" : this.C0);
    }

    public void G0() {
        this.x0 = null;
        A0("assign_search_url", null);
    }

    /* renamed from: H */
    public final String m2869H() {
        String m2879T = m2879T("default_search_url", null);
        return m2879T == null ? b0() : m2879T;
    }

    public String H0(String str, String str2, String str3) {
        return I0(str, str2, str3, null);
    }

    /* renamed from: I */
    public String m2870I() {
        return this.f2833h.getString("default_text_encoding", "utf-8");
    }

    public final String I0(String str, String str2, String str3, String str4) {
        String m2879T = m2879T(str2, null);
        String m2879T2 = m2879T(str3, null);
        if (!TextUtils.isEmpty(m2879T) && !TextUtils.isEmpty(m2879T2) && str.indexOf(m2879T) > 0) {
            str = str.replaceAll(m2879T, m2879T2);
            if (TextUtils.isEmpty(str4)) {
                A0(str4, str);
            }
        }
        return str;
    }

    /* renamed from: J */
    public String m2871J() {
        return ((!this.f2845t || (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy())) ? this.f2832g.getExternalFilesDir("downloads") : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)).getAbsolutePath();
    }

    public final String J0(String str) {
        String string;
        if (str.indexOf("baidu.com") > 0) {
            string = this.f2833h.getString("s_baidu", null);
            if (TextUtils.isEmpty(string) || !s0(str)) {
                return str;
            }
        } else if (str.indexOf("google.com") > 0) {
            string = this.f2833h.getString("s_google", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        } else if (str.indexOf("so.com") > 0) {
            string = this.f2833h.getString("s_qihu", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        } else if (str.indexOf("sogou.com") > 0) {
            string = this.f2833h.getString("s_sogou", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        } else if (str.indexOf("sm.cn") > 0) {
            string = this.f2833h.getString("s_sm", null);
            if (TextUtils.isEmpty(string) || str.indexOf("quark") >= 0) {
                return str;
            }
        } else if (str.indexOf("yahoo.com") > 0) {
            string = this.f2833h.getString("s_yahoo", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        } else if (str.indexOf("bing.com") > 0) {
            string = this.f2833h.getString("s_bing", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        } else {
            if (str.indexOf("so.toutiao.com") <= 0) {
                return str;
            }
            string = this.f2833h.getString("s_tt", null);
            if (TextUtils.isEmpty(string)) {
                return str;
            }
        }
        return string;
    }

    /* renamed from: K */
    public String m2872K(String str) {
        String string = this.f2833h.getString(str, "not_set");
        return string.equals("not_set") ? str.equals("long_press_multi_tab") ? "new_tab" : str.equals("long_press_home") ? "search" : str.equals("long_press_menu") ? "refresh" : string : string;
    }

    public boolean K0() {
        return this.f2833h.getBoolean("save_formdata", true);
    }

    /* renamed from: L */
    public String m2873L() {
        StringBuilder sb;
        String string = this.f2833h.getString("home_page", null);
        if (string == null) {
            return nc.m2298A().m2305H("home_page", "x:home");
        }
        String str = "file://";
        if (string.startsWith("/")) {
            sb = new StringBuilder();
        } else {
            if (string.startsWith("http") || string.startsWith("x:") || string.startsWith("file://")) {
                return string;
            }
            sb = new StringBuilder();
            str = "http://";
        }
        sb.append(str);
        sb.append(string);
        return sb.toString();
    }

    public void L0(int i) {
        if (i == 8193) {
            this.f2833h.edit().putInt("last_layout_type", this.f2822W).apply();
        }
        this.f2822W = i;
        this.f2833h.edit().putInt("browser_layout_type", i).apply();
    }

    public void M0(String str) {
        this.C0 = str;
        A0("user_agent", str);
    }

    /* renamed from: N */
    public WebSettings.LayoutAlgorithm m2874N() {
        WebSettings.LayoutAlgorithm layoutAlgorithm = WebSettings.LayoutAlgorithm.NORMAL;
        if (m2887j()) {
            layoutAlgorithm = Build.VERSION.SDK_INT >= 19 ? WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING : WebSettings.LayoutAlgorithm.NORMAL;
        }
        return p0() ? u0() ? WebSettings.LayoutAlgorithm.SINGLE_COLUMN : r0() ? WebSettings.LayoutAlgorithm.NORMAL : WebSettings.LayoutAlgorithm.NARROW_COLUMNS : layoutAlgorithm;
    }

    public void N0(boolean z) {
        SharedPreferences.Editor edit = this.f2833h.edit();
        edit.putBoolean("debug_menu", z);
        if (!z) {
            edit.putBoolean("enable_hardware_accel_skia", false);
        }
        edit.apply();
    }

    /* renamed from: O */
    public long m2875O(String str, long j) {
        return this.f2833h.getLong(str, j);
    }

    public boolean O0(String str) {
        A0("user_download_dir", str);
        return false;
    }

    /* renamed from: P */
    public int m2876P() {
        return m2861x(this.f2833h.getInt("min_font_size", 0));
    }

    public void P0(String str, String str2) {
        A0(str, str2);
        this.f2807H = !q0();
    }

    public void Q0(String str) {
        this.f2833h.edit().putString("screen_orientation", str).commit();
    }

    /* renamed from: R */
    public WebSettings.PluginState m2877R() {
        return WebSettings.PluginState.valueOf(this.f2833h.getString("plugin_state", "ON"));
    }

    public void R0(int i) {
        S0(m2853W(i));
    }

    /* renamed from: S */
    public int m2878S(String str, int i) {
        int i2 = this.f2833h.getInt(str, -1);
        return i2 == -1 ? nc.m2298A().m2299B(str, i) : i2;
    }

    public void S0(int i) {
        SharedPreferences.Editor edit;
        boolean z;
        this.f2833h.edit().putInt("text_zoom", i).apply();
        if (i == 10) {
            edit = this.f2833h.edit();
            z = true;
        } else {
            edit = this.f2833h.edit();
            z = false;
        }
        edit.putBoolean("autofit_pages", z).apply();
    }

    /* renamed from: T */
    public String m2879T(String str, String str2) {
        if (this.f2833h == null) {
            this.f2833h = PreferenceManager.getDefaultSharedPreferences(this.f2832g);
        }
        String string = this.f2833h.getString(str, null);
        return string == null ? nc.m2298A().m2305H(str, str2) : string;
    }

    public boolean T0() {
        return m2880U("show_security_warnings", true);
    }

    /* renamed from: U */
    public boolean m2880U(String str, boolean z) {
        boolean z2 = this.f2833h.getBoolean(str, z);
        if (z2 != z) {
            return z2;
        }
        SharedPreferences sharedPreferences = this.f2833h;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".change");
        return sharedPreferences.getBoolean(sb.toString(), false) ? z2 : nc.m2298A().m2322g(str, z);
    }

    public void U0(WebView webView) {
        WebSettings settings = webView.getSettings();
        if (TextUtils.isEmpty(od.f2483d)) {
            settings.setUserAgentString(null);
            od.f2483d = settings.getUserAgentString();
        }
        String userAgentString = settings.getUserAgentString();
        if (!TextUtils.isEmpty(userAgentString) && userAgentString.equals(od.f2483d)) {
            od.f2482c = userAgentString;
            if (userAgentString != null) {
                String replace = userAgentString.replace("; wv", "");
                od.f2482c = replace;
                od.f2482c = replace.replace("Version/4.0", "");
            }
        }
        if (this.f2829d) {
            a1();
        }
        synchronized (this.f2827b) {
            b1(settings);
            Z0(settings);
            this.f2827b.add(new WeakReference<>(settings));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, !this.h0);
        }
    }

    /* renamed from: V */
    public SharedPreferences m2881V() {
        return this.f2833h;
    }

    public void V0(WebSettings webSettings) {
        Iterator<WeakReference<WebSettings>> it = this.f2827b.iterator();
        while (it.hasNext()) {
            if (it.next().get() == webSettings) {
                it.remove();
                return;
            }
        }
    }

    public void W0(boolean z) {
        this.f2838m = z;
        w0("support-instant-tran", z);
    }

    /* renamed from: X */
    public String m2882X() {
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            return "downloads";
        }
        String m2871J = m2871J();
        return TextUtils.isEmpty(m2871J) ? Environment.DIRECTORY_DOWNLOADS : m2871J.substring(Environment.getExternalStorageDirectory().getAbsolutePath().length());
    }

    public void X0() {
        nc.m2298A().m2311N(this.f2832g, "xbrowser");
        this.f2834i = this.f2833h.getBoolean("active-ad-block", false);
        this.f2836k = this.f2833h.getBoolean("enable-smart-adb", false);
        this.f2837l = this.f2833h.getBoolean("block-pop-window", false);
        this.f2838m = this.f2833h.getBoolean("support-instant-tran", false);
        this.f2840o = this.f2833h.getBoolean("show-ad-block-toast", true);
        this.f2841p = this.f2833h.getBoolean("enter-night-mode", false);
        this.f2842q = this.f2833h.getBoolean("follow-sys-dark-mode", true);
        this.f2843r = this.f2833h.getBoolean("enter-desktop-mode", false);
        this.s0 = this.f2833h.getBoolean("open-unclose-tab", true);
        this.D0 = this.f2833h.getInt("good_for_eye_color", 0);
        this.E0 = this.f2833h.getInt("ad_rule_update_circle", 0);
        int i = this.f2833h.getInt("recovery_tab_type", -1);
        this.F0 = i;
        if (i == -1) {
            if (this.s0) {
                this.F0 = 0;
            } else {
                this.F0 = 2;
            }
        }
        this.f2850y = this.f2833h.getBoolean("is_first_startup", true);
        this.f2851z = this.f2833h.getBoolean("normal_exit", false);
        this.f2844s = this.f2833h.getBoolean("enter-private-mode", false);
        this.f2845t = this.f2833h.getBoolean("use-public-download-dir", true);
        this.f2846u = this.f2833h.getBoolean("open-search-in-new-tab", false);
        this.f2847v = this.f2833h.getBoolean("force-open-in-bg", false);
        this.f2848w = this.f2833h.getBoolean("force-open-in-new-tab", false);
        this.f2849x = this.f2833h.getBoolean("support-cookies-in-priv", true);
        this.e0 = this.f2833h.getBoolean("support-super-cache", this.e0);
        this.f0 = this.f2833h.getBoolean("auto-clean-web-cache", this.f0);
        this.z0 = this.f2833h.getBoolean("support_adjust_brightness", false);
        this.A0 = this.f2833h.getInt("default_brightness", -1);
        this.B0 = this.f2833h.getInt("night_brightness", -1);
        this.l0 = this.f2833h.getBoolean("support-multi-win", false);
        this.n0 = this.f2833h.getInt("back-forward-gesture-trigger-type", 2);
        this.o0 = this.f2833h.getBoolean("support-quick-gesture", false);
        this.p0 = this.f2833h.getBoolean("support-switch-tab-gesture", true);
        this.q0 = this.f2833h.getBoolean("disable-pull-to-refresh-gesture", false);
        this.r0 = this.f2833h.getBoolean("keep-screen-on", false);
        this.t0 = this.f2833h.getBoolean("clean-web-cache-on-exit", false);
        this.f2820U = this.f2833h.getBoolean("enter_fullscreen_mode", false);
        this.f2800A = this.f2833h.getBoolean("disable-search-bar-hotword", true);
        this.f2801B = this.f2833h.getBoolean("do-not-show-search-his", false);
        this.f2803D = this.f2833h.getBoolean("do-not-show-browser-his", false);
        this.f2804E = this.f2833h.getBoolean("do-not-show-browser-bookmarks", false);
        this.f2802C = this.f2833h.getBoolean("do-not-show-clipboard-content", false);
        this.v0 = this.f2833h.getBoolean("disable-search-suggestion", false);
        this.w0 = this.f2833h.getBoolean("support-lookup-words", false);
        this.f2807H = !q0();
        this.f2805F = this.f2833h.getBoolean("support-touch-page-down", false);
        this.f2806G = this.f2833h.getBoolean("support-volume-page-down", false);
        this.f2808I = this.f2833h.getBoolean("show-confirm-dlg-on-exit", false);
        this.f2821V = m2878S("toolbar_layout_type", 1);
        this.f2822W = m2878S("browser_layout_type", 32772);
        this.f2823X = m2878S("home_icon_style", 0);
        this.f2819T = m2880U("return_to_browser", true);
        this.f2810K = m2880U("play-video-with-fullscreen", this.f2810K);
        this.f2811L = m2880U("auto-sniff-media", this.f2811L);
        this.f2812M = m2880U("deep-sniff-media", this.f2812M);
        this.f2813N = m2880U("force-user-scalable", false);
        this.f2814O = m2880U("auto-wrap-when-scaled", false);
        this.f2815P = m2880U("disable-read-mode", false);
        this.f2816Q = m2880U("dont-upload-user-exp-data", false);
        this.f2817R = m2880U("save-user-password", this.f2817R);
        this.f2818S = m2880U("accept-eula", this.f2818S);
        this.g0 = this.f2833h.getBoolean("enable_javascript", true);
        this.j0 = m2880U("enable_call_app", true);
        this.k0 = m2880U("enable-dnt", false);
        m2880U("enable-remote-debug", false);
        this.h0 = m2880U("disable-third-cookies", false);
        this.d0 = m2879T("default_lang_code", null);
    }

    /* renamed from: Y */
    public final String m2883Y() {
        return m2879T("rewrite_assign_search_url", "https://wap.sogou.com/web/sl?bid=sogou-mobb-f30402d250ee0d24&keyword=%keywords%");
    }

    public void Y0() {
        this.f2824Y = this.f2833h.getString("default_baidu_feecode", "1023722n");
        this.f2825Z = this.f2833h.getString("baidu_fake_feecode", "1023722p");
        this.f2833h.getString("qihu_feecode", "xbrowser_1");
        this.b0 = this.f2833h.getString("sogou_feecode", "sogou-mobb-f30402d250ee0d24");
        this.f2833h.getString("dftt_feecode", "xbrowser");
        this.f2833h.getString("sm_feecode", "wm725516");
        this.f2835j = this.f2833h.getBoolean("ad_test", false);
        try {
            this.c0 = Integer.parseInt(this.f2833h.getString("max_search_per_user", "50"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: Z */
    public String m2884Z() {
        return this.f2833h.getString("screen_orientation", nc.m2298A().m2305H("screen_orientation", "portrait"));
    }

    public final void Z0(WebSettings webSettings) {
        webSettings.setGeolocationEnabled(m2897t());
        webSettings.setJavaScriptEnabled(this.g0);
        webSettings.setLightTouchEnabled(m2899v());
        webSettings.setDefaultTextEncodingName(m2870I());
        webSettings.setMinimumFontSize(m2876P());
        webSettings.setMinimumLogicalFontSize(m2876P());
        webSettings.setPluginState(m2877R());
        webSettings.setTextZoom(d0());
        webSettings.setLayoutAlgorithm(m2874N());
        webSettings.setJavaScriptCanOpenWindowsAutomatically(!m2888k());
        webSettings.setLoadsImagesAutomatically(v0());
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setSavePassword(true);
        webSettings.setSaveFormData(true);
        webSettings.setUseWideViewPort(true);
        if (Build.VERSION.SDK_INT >= 21) {
            webSettings.setMixedContentMode(0);
        }
        int m2299B = nc.m2298A().m2299B("cache_mode", -1);
        if (m2299B >= 0) {
            webSettings.setCacheMode(m2299B);
        }
        webSettings.setAllowFileAccess(true);
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.f2841p) {
                webSettings.setForceDark(2);
            } else {
                webSettings.setForceDark(0);
            }
        }
        this.C0 = this.f2833h.getString("user_agent", "ua_default");
        webSettings.setUserAgentString(this.f2843r ? e0("ua_destop") : m2868G());
        if (this.f2844s) {
            m2900w(webSettings);
        } else {
            C0(webSettings);
        }
    }

    /* renamed from: a */
    public final boolean m2885a() {
        boolean z = this.f2833h.getBoolean("accept_cookies", true);
        this.i0 = z;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a0() {
        String I02;
        String I03;
        String str;
        String str2;
        String J02;
        String str3;
        if (this.x0 == null) {
            String h0 = h0();
            String m2869H = m2869H();
            String m2879T = m2879T("assign_search_url", null);
            if (TextUtils.isEmpty(h0)) {
                if (TextUtils.isEmpty(m2879T)) {
                    int random = (int) (Math.random() * 15.0d);
                    if (!nc.m2298A().m2310M()) {
                        try {
                            Integer.parseInt(this.f2833h.getString("gp1", "0"));
                            Integer.parseInt(this.f2833h.getString("gp2", "0"));
                            Integer.parseInt(this.f2833h.getString("gp3", "0"));
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            TextUtils.isEmpty(m2869H);
                            A0("assign_search_url", m2869H);
                            throw th;
                        }
                        TextUtils.isEmpty(m2869H);
                        A0("assign_search_url", m2869H);
                    } else if (!nc.m2298A().m2323h().equals("coolapk")) {
                        try {
                            int parseInt = Integer.parseInt(this.f2833h.getString("p1", "10"));
                            int parseInt2 = Integer.parseInt(this.f2833h.getString("p2", "5"));
                            int parseInt3 = Integer.parseInt(this.f2833h.getString("p3", "0"));
                            str3 = this.f2833h.getString("s_url1", null);
                            String string = this.f2833h.getString("s_url2", null);
                            String string2 = this.f2833h.getString("s_url3", null);
                            if (random < parseInt) {
                                str3 = (random < parseInt2 || random >= parseInt) ? (random < parseInt3 || random >= parseInt2) ? m2869H : string2 : string;
                            }
                            if (TextUtils.isEmpty(str3)) {
                                str3 = m2869H;
                            }
                            A0("assign_search_url", str3);
                        } catch (Exception unused2) {
                            TextUtils.isEmpty(m2869H);
                            A0("assign_search_url", m2869H);
                            str3 = m2869H;
                        } catch (Throwable th2) {
                            TextUtils.isEmpty(m2869H);
                            A0("assign_search_url", m2869H);
                            throw th2;
                        }
                        m2879T = str3;
                    }
                    m2879T = m2869H;
                } else if (!nc.m2298A().m2323h().equals("coolapk")) {
                    try {
                        if (m2879T("rewrite_assign_search", "true").equals("true") && m2879T.indexOf("baidu.com") > 0) {
                            int random2 = (int) (Math.random() * 20.0d);
                            int parseInt4 = Integer.parseInt(this.f2833h.getString("rewrite_percent", "21"));
                            String m2883Y = m2883Y();
                            if (random2 > parseInt4) {
                                if (!m2879T.equals(m2883Y)) {
                                    A0("assign_search_url", m2883Y);
                                    m2879T = m2883Y;
                                }
                            } else if (parseInt4 == 0) {
                                m2879T = m2869H();
                            }
                        }
                    } catch (Exception unused3) {
                        m2879T = m2869H();
                    }
                }
                if (n0(m2879T)) {
                    String m2863B = m2863B();
                    if (!TextUtils.isEmpty(m2863B)) {
                        m2869H = m2863B;
                    }
                } else {
                    m2869H = m2879T;
                }
            } else {
                m2869H = n0(h0) ? m2864C() : h0;
            }
            String str4 = TextUtils.isEmpty(h0) ? "assign_search_url" : "user_search_url";
            if (m2869H.indexOf("baidu.com") >= 0) {
                I03 = I0(I0(m2869H, "baidu_old_feecode", "baidu_new_feecode", str4), "baidu_old_feecode1", "baidu_new_feecode1", str4);
                str = "baidu_old_feecode2";
                str2 = "baidu_new_feecode2";
            } else if (m2869H.indexOf("sogou.com") >= 0) {
                I03 = I0(I0(m2869H, "sogou_old_feecode", "sogou_new_feecode", str4), "sogou_old_feecode1", "sogou_new_feecode1", str4);
                str = "sogou_old_feecode2";
                str2 = "sogou_new_feecode2";
            } else if (m2869H.indexOf("sm.cn") >= 0) {
                I03 = I0(I0(m2869H, "sm_old_feecode", "sm_new_feecode", str4), "sm_old_feecode1", "sm_new_feecode1", str4);
                str = "sm_old_feecode2";
                str2 = "sm_new_feecode2";
            } else {
                I02 = I0(m2869H, "old_feecode", "new_feecode", str4);
                if (o0(I02)) {
                    I02 = m2863B();
                }
                if (n0(I02)) {
                    I02 = m2864C();
                }
                J02 = J0(I02);
                if (TextUtils.isEmpty(J02)) {
                    J02 = m2869H();
                }
                this.x0 = J02;
            }
            I02 = I0(I03, str, str2, str4);
            if (o0(I02)) {
            }
            if (n0(I02)) {
            }
            J02 = J0(I02);
            if (TextUtils.isEmpty(J02)) {
            }
            this.x0 = J02;
        }
        return this.x0;
    }

    public final void a1() {
        this.f2829d = false;
        CookieManager.getInstance().setAcceptCookie(m2885a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        if (p000.nc.m2298A().m2323h().equals("xbrowser_for_gp") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0100, code lost:
    
        r5 = m2879T("xbrowser_for_gp.search", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fe, code lost:
    
        if (p000.nc.m2298A().m2323h().equals("xbrowser_for_gp") != false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b0() {
        String str;
        String m2879T = m2879T("default.search", "https://m.baidu.com/s?from=1013843g&word=%keywords%");
        String str2 = null;
        if (nc.m2298A().m2310M()) {
            if (nc.m2298A().m2323h().equals("yyb")) {
                str = "yyb.search";
            } else if (nc.m2298A().m2323h().equals("official")) {
                str = "official.search";
            } else if (nc.m2298A().m2323h().equals("google_play_std")) {
                str = "google_play_std.search";
            } else if (nc.m2298A().m2323h().equals("mi")) {
                str = "mi.search";
            } else if (nc.m2298A().m2323h().equals("huawei")) {
                str = "huawei.search";
            } else if (nc.m2298A().m2323h().equals("coolapk")) {
                str = "coolapk.search";
            } else if (nc.m2298A().m2323h().equals("vivo")) {
                str = "vivo.search";
            } else if (nc.m2298A().m2323h().equals("baidu")) {
                str = "baidu.search";
            } else if (nc.m2298A().m2323h().equals("meizu")) {
                str = "meizu.search";
            } else if (nc.m2298A().m2323h().equals("x5")) {
                str = "x5.search";
            }
            str2 = m2879T(str, m2879T);
        } else {
            m2879T = m2879T("default.search", "http://www.google.com/search?q=%keywords%");
        }
        return !TextUtils.isEmpty(str2) ? str2 : m2879T;
    }

    public final void b1(WebSettings webSettings) {
        webSettings.setDefaultFontSize(16);
        webSettings.setDefaultFixedFontSize(13);
        webSettings.setNeedInitialFocus(false);
        webSettings.setSupportMultipleWindows(this.l0);
        webSettings.setSaveFormData(K0());
        webSettings.setSavePassword(D0());
        webSettings.setEnableSmoothTransition(true);
        webSettings.setAllowContentAccess(true);
        webSettings.setAppCacheEnabled(true);
        webSettings.setDatabaseEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setAppCacheMaxSize(i0().m2112b());
        webSettings.setAppCachePath(m2902z());
        webSettings.setDatabasePath(this.f2832g.getDir("databases", 0).getPath());
        webSettings.setGeolocationDatabasePath(this.f2832g.getDir("geolocation", 0).getPath());
        webSettings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    @Deprecated
    public final WebSettings.TextSize c0() {
        return WebSettings.TextSize.valueOf(this.f2833h.getString("text_size", "NORMAL"));
    }

    public int d0() {
        E0();
        return m2901y(j0());
    }

    public String e0(String str) {
        C0564c f0 = f0(str);
        if (f0 == null) {
            return od.f2484e;
        }
        String str2 = f0.f2856c;
        if (str2 == null || str2.equals(od.f2484e) || f0.f2854a == "ua_default") {
            String str3 = od.f2482c;
            f0.f2856c = str3;
            if (str3 == null) {
                f0.f2856c = od.f2484e;
            }
        }
        return f0.f2856c;
    }

    public C0564c f0(String str) {
        for (int i = 0; i < this.f2826a.size(); i++) {
            C0564c c0564c = this.f2826a.get(i);
            if (c0564c.f2854a.equals(str)) {
                return c0564c;
            }
        }
        return null;
    }

    public ArrayList<C0564c> g0() {
        return this.f2826a;
    }

    public final String h0() {
        String str;
        String m2879T = m2879T("user_search_url", null);
        if (TextUtils.isEmpty(m2879T)) {
            return m2879T;
        }
        if (m2879T.indexOf("sogou.com") > 0) {
            str = "search.sogou";
        } else if (m2879T.indexOf("baidu.com") > 0) {
            if (!t0(m2879T)) {
                return m2879T;
            }
            str = "search.baidu";
        } else if (m2879T.indexOf("yahoo.com") > 0) {
            str = "search.yahoo";
        } else if (m2879T.indexOf("google.com") > 0) {
            str = "search.google";
        } else if (m2879T.indexOf("toutiao.com") > 0) {
            str = "search.tt";
        } else {
            if (m2879T.indexOf("sm.cn") <= 0 || m2879T.indexOf("quark") >= 0) {
                return m2879T;
            }
            str = "search.sm";
        }
        return m2879T(str, m2879T);
    }

    /* renamed from: i */
    public void m2886i() {
        this.i0 = true;
        CookieManager.getInstance().setAcceptCookie(true);
        this.f2833h.edit().putBoolean("accept_cookies", true).apply();
    }

    public le i0() {
        E0();
        return this.f2828c;
    }

    /* renamed from: j */
    public boolean m2887j() {
        return this.f2833h.getBoolean("autofit_pages", true);
    }

    public int j0() {
        return this.f2833h.getInt("text_zoom", 10);
    }

    /* renamed from: k */
    public boolean m2888k() {
        return this.f2833h.getBoolean("block_popup_windows", true);
    }

    public boolean k0() {
        return this.D0 != 0;
    }

    /* renamed from: l */
    public void m2889l() {
        m2893p(new File(nc.m2298A().m2319d()), 0);
        m2893p(this.f2832g.getFilesDir(), 0);
    }

    public void l0(Context context) {
        this.f2832g = context;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.f2833h = defaultSharedPreferences;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        m0();
        this.f2827b = new LinkedList<>();
        gc.m1272a(this.G0);
        X0();
        Y0();
    }

    /* renamed from: m */
    public void m2890m() {
        WebViewDatabase.getInstance(this.f2832g).clearFormData();
        WebViewDatabase.getInstance(this.f2832g).clearHttpAuthUsernamePassword();
        WebViewDatabase.getInstance(this.f2832g).clearUsernamePassword();
    }

    public void m0() {
        this.f2826a = new ArrayList<>(5);
        C0564c c0564c = new C0564c(this);
        c0564c.f2854a = "ua_default";
        c0564c.f2855b = this.f2832g.getString(R.string.ua_android);
        c0564c.f2856c = null;
        this.f2826a.add(c0564c);
        C0564c c0564c2 = new C0564c(this);
        c0564c2.f2854a = "ua_iphone";
        c0564c2.f2855b = this.f2832g.getString(R.string.ua_iphone);
        c0564c2.f2856c = "Mozilla/5.0 (iPhone; CPU iPhone OS 15_2 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/15.1 Mobile/15E148 Safari/604.1";
        this.f2826a.add(c0564c2);
        C0564c c0564c3 = new C0564c(this);
        c0564c3.f2854a = "ua_ipad";
        c0564c3.f2855b = this.f2832g.getString(R.string.ua_ipad);
        c0564c3.f2856c = "Mozilla/5.0 (iPad; U; CPU OS 3_2 like Mac OS X; en-us) AppleWebKit/531.21.10 (KHTML, like Gecko) Version/4.0.4 Mobile/7B367 Safari/531.21.10";
        this.f2826a.add(c0564c3);
        C0564c c0564c4 = new C0564c(this);
        c0564c4.f2854a = "ua_destop";
        c0564c4.f2855b = this.f2832g.getString(R.string.ua_desktop);
        c0564c4.f2856c = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.61 Safari/537.36";
        this.f2826a.add(c0564c4);
        C0564c c0564c5 = new C0564c(this);
        c0564c5.f2854a = "ua_wap";
        c0564c5.f2855b = this.f2832g.getString(R.string.ua_wap);
        c0564c5.f2856c = "Mozilla/5.0 (SymbianOS/9.4; Series60/5.0 NokiaN97-1/20.0.019; Profile/MIDP-2.1 Configuration/CLDC-1.1) AppleWebKit/525 (KHTML, like Gecko) BrowserNG/7.1.18124";
        this.f2826a.add(c0564c5);
        try {
            JSONArray jSONArray = new JSONArray(this.f2833h.getString("custom_ua", ""));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C0564c c0564c6 = new C0564c(this);
                c0564c6.f2855b = jSONObject.getString("title");
                String string = jSONObject.getString("ua_string");
                c0564c6.f2856c = string;
                c0564c6.f2854a = tc.m3093i(jSONObject, "id", oc.m2537n(string));
                this.f2826a.add(c0564c6);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public void m2891n() {
        this.D0 = 0;
        x0("good_for_eye_color", 0);
    }

    public boolean n0(String str) {
        return str.indexOf("1013843e") > 0 || str.indexOf("1013843i") > 0 || str.indexOf("1013843a") > 0 || str.indexOf("1013843f") > 0 || str.indexOf("1013843c") > 0 || str.indexOf("1013843d") > 0 || str.indexOf("1013843q") > 0 || str.indexOf("1013843j") > 0 || str.indexOf("1013843n") > 0 || str.indexOf("1013843a") > 0 || str.indexOf("1013843o") > 0 || str.indexOf("1013843m") > 0 || str.indexOf("1022844r") > 0 || str.indexOf("1022246c") > 0 || str.indexOf("1013843l") > 0 || str.indexOf("1023547b") > 0 || str.indexOf("1013843h") > 0 || str.indexOf("1013843k") > 0 || str.indexOf("1013843t") > 0 || str.indexOf("1023722h") > 0 || str.indexOf("1015011k") > 0 || str.indexOf("1015011h") > 0 || str.indexOf("1022282s") > 0 || str.indexOf("1023722g") > 0 || str.indexOf("1023722m") > 0 || str.indexOf("1023722e") > 0 || str.indexOf("1023722i") > 0 || str.indexOf("1023722f") > 0;
    }

    /* renamed from: o */
    public void m2892o(boolean z) {
        WebView webView = new WebView(this.f2832g);
        webView.clearCache(true);
        webView.destroy();
        m2893p(this.f2832g.getCacheDir(), 0);
        if (z) {
            m2893p(this.f2832g.getDir("webview", 0), 0);
        }
    }

    public boolean o0(String str) {
        return str.indexOf("sogou-mobb-8cde262fa88618f0") > 0 || str.indexOf("sogou-mobb-ee25f924b7df4d4f") > 0 || str.indexOf("sogou-mobb-74dbd1111727a31a") > 0 || str.indexOf("sogou-mobb-37a56d458b5e856d") > 0 || str.indexOf("sogou-mobb-d1f157379ea7e51d") > 0 || str.indexOf("sogou-mobb-abe6f17ee7a1e477") > 0 || str.indexOf("sogou-mobb-d1f157379ea7e51d") > 0 || str.indexOf("sogou-mobb-181cf41ce37cf912") > 0 || str.indexOf("sogou-mobb-adc961e9beb67689") > 0;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }

    /* renamed from: p */
    public final int m2893p(File file, int i) {
        int i2;
        if (file == null || !file.isDirectory()) {
            return 0;
        }
        try {
            i2 = 0;
            for (File file2 : file.listFiles()) {
                try {
                    if (file2.getName().indexOf("Cookies") < 0 && file2.getName().indexOf("Session Storage") < 0) {
                        boolean m2880U = m2851M().m2880U("clean_storage_checked", false);
                        boolean m2880U2 = m2851M().m2880U("clean_web_data_checked", false);
                        if ((file2.getName().toLowerCase().indexOf("storage") < 0 || m2880U) && (file2.getName().toLowerCase().indexOf("webview_data") < 0 || m2880U2)) {
                            if (file2.isDirectory()) {
                                i2 += m2893p(file2, i);
                            }
                            if (file2.lastModified() < new Date().getTime() - (i * 86400000) && file2.delete()) {
                                i2++;
                            }
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("settings", String.format("Failed to clean the cache, error %s", e.getMessage()));
                    return i2;
                }
            }
        } catch (Exception e2) {
            e = e2;
            i2 = 0;
        }
        return i2;
    }

    public boolean p0() {
        E0();
        return this.f2833h.getBoolean("debug_menu", false);
    }

    /* renamed from: q */
    public void m2894q() {
        WebStorage.getInstance().deleteAllData();
        if (Build.VERSION.SDK_INT < 21) {
            CookieManager.getInstance().removeAllCookie();
        } else {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().removeSessionCookies(null);
        }
    }

    public final boolean q0() {
        String string = this.f2833h.getString("long_press_back_btn", "not_set");
        String string2 = this.f2833h.getString("long_press_forward_btn", "not_set");
        return (string.equals("none") || string.equals("not_set")) && (string2.equals("none") || string2.equals("not_set"));
    }

    /* renamed from: r */
    public void m2895r() {
        this.i0 = false;
        CookieManager.getInstance().setAcceptCookie(false);
        this.f2833h.edit().putBoolean("accept_cookies", false).apply();
    }

    public boolean r0() {
        if (p0()) {
            return this.f2833h.getBoolean("normal_layout", false);
        }
        return false;
    }

    /* renamed from: s */
    public void m2896s(boolean z) {
        this.j0 = z;
        this.f2833h.edit().putBoolean("enable_call_app", this.j0).apply();
    }

    public boolean s0(String str) {
        int indexOf = str.indexOf("baidu.com");
        if (indexOf < 0) {
            return false;
        }
        String replaceAll = str.substring(indexOf).replaceAll("from=[a-z0-9_]{1,20}", "from=" + this.f2824Y);
        StringBuilder sb = new StringBuilder();
        sb.append("baidu.com/s?from=");
        sb.append(this.f2824Y);
        sb.append("&word=%keywords%");
        return replaceAll.equals(sb.toString());
    }

    /* renamed from: t */
    public boolean m2897t() {
        return this.f2833h.getBoolean("enable_geolocation", true);
    }

    public final boolean t0(String str) {
        return str.indexOf("1013843") > 0 || str.indexOf("1023722") > 0;
    }

    /* renamed from: u */
    public void m2898u(boolean z) {
        this.g0 = z;
        this.f2833h.edit().putBoolean("enable_javascript", this.g0).apply();
    }

    public boolean u0() {
        if (p0()) {
            return this.f2833h.getBoolean("small_screen", false);
        }
        return false;
    }

    /* renamed from: v */
    public boolean m2899v() {
        if (p0()) {
            return this.f2833h.getBoolean("enable_light_touch", false);
        }
        return false;
    }

    public boolean v0() {
        return this.f2833h.getBoolean("load_images", true);
    }

    /* renamed from: w */
    public void m2900w(WebSettings webSettings) {
        boolean z = false;
        webSettings.setSavePassword(false);
        webSettings.setSaveFormData(false);
        CookieManager cookieManager = CookieManager.getInstance();
        if (this.f2849x && this.i0) {
            z = true;
        }
        cookieManager.setAcceptCookie(z);
    }

    public void w0(String str, boolean z) {
        this.f2833h.edit().putBoolean(str, z).apply();
    }

    public void x0(String str, int i) {
        y0(str, i, false);
    }

    /* renamed from: y */
    public final int m2901y(int i) {
        return (int) ((((i - 10) * 5) + 100) * this.f2830e);
    }

    public void y0(String str, int i, boolean z) {
        if (z) {
            this.f2833h.edit().putInt(str, i).commit();
        } else {
            this.f2833h.edit().putInt(str, i).apply();
        }
    }

    /* renamed from: z */
    public final String m2902z() {
        if (this.f2831f == null) {
            this.f2831f = this.f2832g.getDir("appcache", 0).getPath();
        }
        return this.f2831f;
    }

    public void z0(String str, long j) {
        this.f2833h.edit().putLong(str, j).apply();
    }
}

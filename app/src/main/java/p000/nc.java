package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Properties;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class nc {

    /* renamed from: p */
    public static String f2323p = "";

    /* renamed from: q */
    public static nc f2324q;

    /* renamed from: r */
    public static int f2325r;

    /* renamed from: k */
    public Point f2336k;

    /* renamed from: a */
    public Context f2326a = null;

    /* renamed from: b */
    public String f2327b = null;

    /* renamed from: c */
    public String f2328c = null;

    /* renamed from: d */
    public String f2329d = null;

    /* renamed from: e */
    public String f2330e = null;

    /* renamed from: f */
    public String f2331f = null;

    /* renamed from: g */
    public String f2332g = null;

    /* renamed from: h */
    public int f2333h = 0;

    /* renamed from: i */
    public String f2334i = "";

    /* renamed from: j */
    public String f2335j = null;

    /* renamed from: l */
    public String f2337l = null;

    /* renamed from: m */
    public boolean f2338m = false;

    /* renamed from: n */
    public String f2339n = null;

    /* renamed from: o */
    public JSONObject f2340o = null;

    /* renamed from: A */
    public static nc m2298A() {
        if (f2324q == null) {
            f2324q = new nc();
        }
        return f2324q;
    }

    /* renamed from: B */
    public int m2299B(String str, int i) {
        JSONObject jSONObject = this.f2340o;
        if (jSONObject == null) {
            return i;
        }
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return i;
        }
    }

    /* renamed from: C */
    public int m2300C(String str) {
        int identifier = this.f2326a.getResources().getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return this.f2326a.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: D */
    public String m2301D() {
        if (this.f2330e == null) {
            this.f2330e = Locale.getDefault().getLanguage();
        }
        return this.f2330e;
    }

    /* renamed from: E */
    public int m2302E() {
        return this.f2326a.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: F */
    public int m2303F() {
        return this.f2326a.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: G */
    public String m2304G() {
        if (TextUtils.isEmpty(this.f2339n)) {
            Signature[] m2545v = oc.m2545v(this.f2326a);
            if (m2545v.length > 0) {
                this.f2339n = wc.m3376e(m2545v[0].toCharsString());
            }
        }
        return this.f2339n;
    }

    /* renamed from: H */
    public String m2305H(String str, String str2) {
        JSONObject jSONObject = this.f2340o;
        if (jSONObject == null) {
            return str2;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    /* renamed from: I */
    public final String m2306I(String str) {
        String str2 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f2326a.getResources().getAssets().open(str)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return str2;
                }
                str2 = str2 + readLine;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* renamed from: J */
    public String m2307J() {
        return this.f2326a.getFilesDir().getAbsolutePath();
    }

    /* renamed from: K */
    public int m2308K() {
        if (this.f2333h == 0) {
            try {
                return this.f2326a.getPackageManager().getPackageInfo(this.f2326a.getPackageName(), 8192).versionCode;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.f2333h;
    }

    /* renamed from: L */
    public String m2309L() {
        if (this.f2335j == null) {
            try {
                this.f2335j = this.f2326a.getPackageManager().getPackageInfo(this.f2326a.getPackageName(), 8192).versionName;
            } catch (Exception e) {
                e.printStackTrace();
                this.f2335j = "1.0";
            }
        }
        return this.f2335j;
    }

    /* renamed from: M */
    public boolean m2310M() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage().equals("zh") || locale.getCountry().toLowerCase().equals("cn");
    }

    /* renamed from: N */
    public void m2311N(Context context, String str) {
        this.f2326a = context;
        this.f2337l = str;
        String m2306I = m2306I("app_default_conf.json");
        if (!TextUtils.isEmpty(m2306I)) {
            try {
                this.f2340o = new JSONObject(m2306I);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        this.f2336k = point;
        defaultDisplay.getSize(point);
        m2305H("cache_dir", "cache");
        m2317b();
        this.f2338m = rd.m2851M().m2880U("sd_card_state", false);
    }

    /* renamed from: O */
    public boolean m2312O() {
        return m2298A().m2323h().equals("google_play") || m2298A().m2323h().equals("google_play_new") || m2298A().m2323h().equals("xbrowser_for_gp") || m2298A().m2323h().equals("xbrowser_for_gp_beta") || m2298A().m2323h().equals("google_play_fmb") || m2298A().m2323h().equals("webshuttle") || m2298A().m2323h().equals("google_play_std");
    }

    /* renamed from: P */
    public boolean m2313P() {
        try {
            return (this.f2326a.getPackageManager().getPackageInfo(this.f2326a.getPackageName(), 0).applicationInfo.flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: Q */
    public boolean m2314Q() {
        return true;
    }

    /* renamed from: R */
    public void m2315R(boolean z) {
        rd.m2851M().w0("sd_card_state", z);
        this.f2338m = z;
    }

    /* renamed from: a */
    public boolean m2316a() {
        return this.f2338m;
    }

    /* renamed from: b */
    public final void m2317b() {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            if (properties.getProperty("ro.miui.ui.version.code", null) != null || properties.getProperty("ro.miui.ui.version.name", null) != null || properties.getProperty("ro.miui.internal.storage", null) != null) {
                f2325r = 1;
            }
        } catch (Exception unused) {
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.display.id", "");
            f2323p = str;
            if (TextUtils.isEmpty(str) || f2323p.toLowerCase().indexOf("flyme") < 0) {
                return;
            }
            f2325r = 2;
        } catch (Exception unused2) {
        }
    }

    /* renamed from: c */
    public String m2318c() {
        return Settings.Secure.getString(this.f2326a.getContentResolver(), "android_id");
    }

    /* renamed from: d */
    public String m2319d() {
        return this.f2326a.getCacheDir().getAbsolutePath();
    }

    /* renamed from: e */
    public String m2320e() {
        try {
            return m2321f("UMENG_APPKEY");
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: f */
    public final String m2321f(String str) {
        return this.f2326a.getPackageManager().getApplicationInfo(this.f2326a.getPackageName(), 128).metaData.getString(str);
    }

    /* renamed from: g */
    public boolean m2322g(String str, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        JSONObject jSONObject = this.f2340o;
        if (jSONObject != null) {
            try {
                valueOf = Boolean.valueOf(jSONObject.getBoolean(str));
            } catch (JSONException unused) {
            }
        }
        return valueOf.booleanValue();
    }

    /* renamed from: h */
    public String m2323h() {
        if (this.f2327b == null) {
            String m2879T = rd.m2851M().m2879T("channel_code", null);
            if (m2879T == null) {
                try {
                    m2879T = m2321f("UMENG_CHANNEL");
                    rd.m2851M().A0("channel_code", m2879T);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                if (m2879T == null) {
                    m2879T = "official";
                }
            }
            this.f2327b = m2879T;
        }
        return this.f2327b;
    }

    /* renamed from: i */
    public String m2324i() {
        if (this.f2328c == null) {
            this.f2328c = Locale.getDefault().getCountry();
        }
        return this.f2328c;
    }

    /* renamed from: j */
    public String m2325j() {
        String networkCountryIso;
        String lowerCase;
        if (this.f2329d == null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) this.f2326a.getSystemService("phone");
                String simCountryIso = telephonyManager.getSimCountryIso();
                if (simCountryIso != null && simCountryIso.length() == 2) {
                    lowerCase = simCountryIso.toLowerCase(Locale.US);
                } else if (telephonyManager.getPhoneType() != 2 && (networkCountryIso = telephonyManager.getNetworkCountryIso()) != null && networkCountryIso.length() == 2) {
                    lowerCase = networkCountryIso.toLowerCase(Locale.US);
                }
                this.f2329d = lowerCase;
            } catch (Exception unused) {
            }
        }
        return this.f2329d;
    }

    /* renamed from: k */
    public String m2326k() {
        int i = this.f2326a.getResources().getDisplayMetrics().densityDpi;
        return i == 480 ? "xxhdpi" : i == 640 ? "xxxdpi" : i == 320 ? "xhdpi" : i == 240 ? "hdpi" : i == 160 ? "mdpi" : i == 120 ? "ldpi" : "unknown";
    }

    /* renamed from: l */
    public String m2327l() {
        if (this.f2332g == null) {
            this.f2332g = Build.MODEL;
        }
        return this.f2332g;
    }

    /* renamed from: m */
    public String m2328m() {
        String str = this.f2334i;
        if (str == null) {
            if (TextUtils.isEmpty(str)) {
                this.f2334i = m2318c();
            }
            if (TextUtils.isEmpty(this.f2334i)) {
                String m2879T = rd.m2851M().m2879T("devices_id", "");
                this.f2334i = m2879T;
                if (TextUtils.isEmpty(m2879T)) {
                    this.f2334i = UUID.randomUUID().toString();
                    rd.m2851M().A0("devices_id", this.f2334i);
                }
            }
        }
        return this.f2334i;
    }

    /* renamed from: n */
    public String m2329n() {
        return this.f2337l + "/ad_rules";
    }

    /* renamed from: o */
    public String m2330o() {
        return this.f2337l + "/.backup";
    }

    /* renamed from: p */
    public String m2331p() {
        return this.f2337l + "/cache";
    }

    /* renamed from: q */
    public String m2332q() {
        return (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) ? rd.m2851M().m2871J() : this.f2326a.getExternalFilesDir("downloads").getAbsolutePath();
    }

    /* renamed from: r */
    public String m2333r() {
        if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
            boolean z = rd.m2851M().f2818S;
        }
        return this.f2326a.getExternalFilesDir(".backup").getAbsolutePath();
    }

    /* renamed from: s */
    public String m2334s() {
        if (Build.VERSION.SDK_INT >= 29) {
            Environment.isExternalStorageLegacy();
        }
        return this.f2326a.getExternalFilesDir("crash").getAbsolutePath();
    }

    /* renamed from: t */
    public String m2335t() {
        return this.f2326a.getExternalFilesDir("recovery").getAbsolutePath();
    }

    /* renamed from: u */
    public String m2336u() {
        File file;
        if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
            boolean z = rd.m2851M().f2818S;
        } else if (!m2316a()) {
            file = this.f2326a.getDir("offline", 0);
            return file.getAbsolutePath();
        }
        file = this.f2326a.getExternalFilesDir("offlines");
        return file.getAbsolutePath();
    }

    /* renamed from: v */
    public String m2337v() {
        if (this.f2338m) {
            return (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) ? this.f2326a.getExternalFilesDir("ad_rules").getAbsolutePath() : this.f2326a.getExternalFilesDir("ad_rules").getAbsolutePath();
        }
        return this.f2326a.getFilesDir().getAbsolutePath() + "/" + m2329n();
    }

    /* renamed from: w */
    public String m2338w() {
        boolean z = rd.m2851M().f2818S;
        return this.f2326a.getExternalFilesDir("resources").getAbsolutePath();
    }

    /* renamed from: x */
    public String m2339x() {
        if (Build.VERSION.SDK_INT >= 29) {
            Environment.isExternalStorageLegacy();
        }
        return this.f2326a.getExternalFilesDir("").getAbsolutePath();
    }

    /* renamed from: y */
    public String m2340y() {
        if (this.f2331f == null) {
            Locale locale = Locale.getDefault();
            this.f2331f = locale.getLanguage() + "-" + locale.getCountry().toUpperCase();
        }
        return this.f2331f;
    }

    /* renamed from: z */
    public String m2341z() {
        return "0000000000000000000";
    }
}

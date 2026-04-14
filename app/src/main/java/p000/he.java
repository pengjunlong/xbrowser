package p000;

import android.content.Context;
import android.text.TextUtils;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public class he {

    /* renamed from: o */
    public static he f1595o;

    /* renamed from: a */
    public Context f1596a = null;

    /* renamed from: b */
    public String f1597b = null;

    /* renamed from: c */
    public String f1598c = null;

    /* renamed from: d */
    public String f1599d = null;

    /* renamed from: e */
    public String f1600e = null;

    /* renamed from: f */
    public String f1601f = null;

    /* renamed from: g */
    public String f1602g = null;

    /* renamed from: h */
    public String f1603h = null;

    /* renamed from: i */
    public String f1604i = null;

    /* renamed from: j */
    public String f1605j = null;

    /* renamed from: k */
    public String f1606k = null;

    /* renamed from: l */
    public String f1607l = null;

    /* renamed from: m */
    public String f1608m = null;

    /* renamed from: n */
    public String f1609n = null;

    /* renamed from: k */
    public static he m1471k() {
        if (f1595o == null) {
            f1595o = new he();
        }
        return f1595o;
    }

    /* renamed from: A */
    public String m1472A() {
        if (this.f1600e == null) {
            this.f1600e = m1474a("%server_base_uri%/touch_icons");
            this.f1600e += "/48x48";
        }
        return this.f1600e;
    }

    /* renamed from: B */
    public void m1473B(Context context) {
        this.f1596a = context;
    }

    /* renamed from: a */
    public String m1474a(String str) {
        return m1475b(str, nc.m2298A().m2310M() ? "https://www.xbext.com" : "https://en.xbext.com");
    }

    /* renamed from: b */
    public final String m1475b(String str, String str2) {
        try {
            return str.replaceAll("%server_base_uri%", str2).replaceAll("%device_id%", URLEncoder.encode(nc.m2298A().m2328m(), "UTF-8")).replaceAll("%device_code%", URLEncoder.encode(nc.m2298A().m2327l(), "UTF-8")).replaceAll("%channel_code%", URLEncoder.encode(nc.m2298A().m2323h(), "UTF-8")).replaceAll("%version_code%", URLEncoder.encode(nc.m2298A().m2308K() + "", "UTF-8")).replaceAll("%country_code%", URLEncoder.encode(nc.m2298A().m2324i(), "UTF-8")).replaceAll("%language_code%", URLEncoder.encode(nc.m2298A().m2301D(), "UTF-8")).replaceAll("%density%", URLEncoder.encode(nc.m2298A().m2326k(), "UTF-8")).replaceAll("%package_name%", URLEncoder.encode(this.f1596a.getPackageName(), "UTF-8")).replaceAll("%app_tag%", nc.m2298A().m2305H("alias", "xbrowser")).replaceAll("%locale%", nc.m2298A().m2310M() ? "zh" : "en").replaceAll("%timestamp%", System.currentTimeMillis() + "");
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: c */
    public String m1476c() {
        if (this.f1597b == null) {
            this.f1597b = m1474a("%server_base_uri%/addons");
        }
        return this.f1597b;
    }

    /* renamed from: d */
    public String m1477d() {
        if (this.f1607l == null) {
            this.f1607l = m1474a("%server_base_uri%/user");
        }
        return this.f1607l;
    }

    /* renamed from: e */
    public String m1478e() {
        if (this.f1599d == null) {
            this.f1599d = m1474a("%server_base_uri%/avatars");
        }
        return this.f1599d;
    }

    /* renamed from: f */
    public String m1479f() {
        return nc.m2298A().m2310M() ? "https://www.xbext.com/changelogs/?check-update=true" : "https://en.xbext.com/changelogs/?check-update=true";
    }

    /* renamed from: g */
    public String m1480g() {
        if (this.f1606k == null) {
            this.f1606k = m1474a("%server_base_uri%/api/check_update?package_name=%package_name%&app_tag=%app_tag%");
        }
        return this.f1606k;
    }

    /* renamed from: h */
    public String m1481h() {
        return m1474a("%server_base_uri%/app_users/destroy_account");
    }

    /* renamed from: i */
    public String m1482i() {
        if (this.f1602g == null) {
            this.f1602g = m1474a("%server_base_uri%/user_exchange_code");
        }
        return this.f1602g;
    }

    /* renamed from: j */
    public String m1483j() {
        return m1474a("%server_base_uri%/mobile/fetch_share_script");
    }

    /* renamed from: l */
    public String m1484l() {
        if (this.f1605j == null) {
            this.f1605j = m1474a("%server_base_uri%/api/service_hash?country_code=%country_code%&language_code=%language_code%&channel_code=%channel_code%&device_code=%device_code%&density=%density%&version_code=%version_code%&timestamp=%timestamp%");
        }
        return this.f1605j;
    }

    /* renamed from: m */
    public String m1485m() {
        return m1474a("%server_base_uri%/mobile/post_share_script");
    }

    /* renamed from: n */
    public String m1486n() {
        return m1474a("%server_base_uri%/mobile/post_share_rule");
    }

    /* renamed from: o */
    public String m1487o() {
        return m1474a("%server_base_uri%/mobile/pub_scripts?locale=%locale%");
    }

    /* renamed from: p */
    public String m1488p() {
        if (this.f1608m == null) {
            this.f1608m = m1474a("%server_base_uri%/client_res");
        }
        return this.f1608m;
    }

    /* renamed from: q */
    public String m1489q() {
        return m1474a("%server_base_uri%/api/save_page_as");
    }

    /* renamed from: r */
    public String m1490r() {
        return m1474a("%server_base_uri%/mobile/article_list_for_xb_readmode_v5.html?version=v5.0");
    }

    /* renamed from: s */
    public String m1491s() {
        return m1474a("%server_base_uri%/mobile/share_ad_rules?locale=%locale%");
    }

    /* renamed from: t */
    public String m1492t() {
        return m1474a("%server_base_uri%/mobile/share_scripts?locale=%locale%");
    }

    /* renamed from: u */
    public String m1493u() {
        String str;
        if (this.f1601f == null) {
            if (nc.m2298A().m2310M()) {
                str = m1474a("https://www.xbext.com");
            } else {
                str = "https://play.google.com/store/apps/details?id=" + this.f1596a.getPackageName();
            }
            this.f1601f = str;
        }
        return this.f1601f;
    }

    /* renamed from: v */
    public String m1494v() {
        if (this.f1603h == null) {
            this.f1603h = m1474a("%server_base_uri%/user_data");
        }
        return this.f1603h;
    }

    /* renamed from: w */
    public String m1495w() {
        StringBuilder sb;
        String str;
        if (this.f1598c == null) {
            int i = this.f1596a.getResources().getDisplayMetrics().densityDpi;
            String m1474a = m1474a("%server_base_uri%/touch_icons");
            String m2879T = rd.m2851M().m2879T("icon_base_url_backup", m1474a);
            if (TextUtils.isEmpty(m2879T)) {
                m1474a = m2879T;
            }
            if (i <= 640 && i >= 560) {
                sb = new StringBuilder();
                sb.append(m1474a);
                str = "/192x192";
            } else if (i <= 480 && i >= 400) {
                sb = new StringBuilder();
                sb.append(m1474a);
                str = "/144x144";
            } else if (i <= 320 && i >= 280) {
                sb = new StringBuilder();
                sb.append(m1474a);
                str = "/96x96";
            } else if (i <= 240) {
                sb = new StringBuilder();
                sb.append(m1474a);
                str = "/72x72";
            } else {
                sb = new StringBuilder();
                sb.append(m1474a);
                str = "/114x114";
            }
            sb.append(str);
            this.f1598c = sb.toString();
        }
        return this.f1598c;
    }

    /* renamed from: x */
    public String m1496x() {
        if (this.f1609n == null) {
            this.f1609n = m1474a("%server_base_uri%/api/upload");
        }
        return this.f1609n;
    }

    /* renamed from: y */
    public String m1497y() {
        if (this.f1604i == null) {
            this.f1604i = m1474a("%server_base_uri%/user_event/query");
        }
        return this.f1604i;
    }

    /* renamed from: z */
    public String m1498z() {
        return m1474a("%server_base_uri%/mobile/view_pic_list.html");
    }
}

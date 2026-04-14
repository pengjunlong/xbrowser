package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ee {

    /* renamed from: b */
    public static ee f1195b;

    /* renamed from: a */
    public HashMap<String, String> f1196a = new HashMap<>();

    /* renamed from: d */
    public static ee m1062d() {
        if (f1195b == null) {
            f1195b = new ee();
        }
        return f1195b;
    }

    /* renamed from: a */
    public String m1063a(String str, int i) {
        if (i == 0) {
            return m1069h(str);
        }
        if (i == 7) {
            return m1070i(str);
        }
        if (i == 1) {
            return m1065c(str);
        }
        if (i == 9) {
            return m1066e(str);
        }
        if (i != 2) {
            if (i == 8) {
                return this.f1196a.get(str);
            }
            if (i == 4) {
                return m1064b(str, 4);
            }
            if (i == 5) {
                return m1064b(str, 5);
            }
            if (i != 6) {
                return i == 1004 ? m1078q(str) : m1067f(str);
            }
            return he.m1471k().m1476c() + "/" + str + ".png";
        }
        String str2 = null;
        int indexOf = str.indexOf(63);
        if (indexOf > 0) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf);
            String str3 = this.f1196a.get(substring);
            if (str3 != null) {
                str2 = str3 + substring2;
            } else if (substring.equals("x:s") || substring.equals("x://s")) {
                str2 = rd.m2851M().a0().replace("%keywords%", sc.m2998o("q", str));
            }
        } else {
            str2 = this.f1196a.get(str);
        }
        if (str2 != null) {
            return str2;
        }
        if (!str.equals("x:s") && !str.equals("x://s")) {
            return str;
        }
        String a0 = rd.m2851M().a0();
        int indexOf2 = a0.indexOf(63);
        return indexOf2 > 0 ? a0.substring(0, indexOf2) : a0;
    }

    /* renamed from: b */
    public final String m1064b(String str, int i) {
        StringBuilder sb;
        String str2;
        String m1476c = he.m1471k().m1476c();
        if (i == 4) {
            sb = new StringBuilder();
            sb.append(m1476c);
            sb.append("/");
            sb.append(str);
            str2 = ".apk";
        } else {
            if (i != 5) {
                return "";
            }
            sb = new StringBuilder();
            sb.append(m1476c);
            sb.append("/");
            sb.append(str);
            str2 = ".zip";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: c */
    public final String m1065c(String str) {
        return nc.m2298A().m2319d() + "/" + Math.abs(str.hashCode());
    }

    /* renamed from: e */
    public final String m1066e(String str) {
        return nc.m2298A().m2338w() + "/" + Math.abs(str.hashCode());
    }

    /* renamed from: f */
    public String m1067f(String str) {
        try {
            Cursor rawQuery = uh.s0().getReadableDatabase().rawQuery("SELECT resource_value FROM  resource_map WHERE resource_key='" + str + "'", null);
            if (rawQuery != null && rawQuery.moveToFirst()) {
                return rawQuery.getString(rawQuery.getColumnIndex("resource_value"));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: g */
    public String m1068g(String str, String str2) {
        String m1063a = m1063a("resource_url", 1007);
        if (TextUtils.isEmpty(m1063a)) {
            return str2;
        }
        try {
            String string = new JSONObject(m1063a).getString(str);
            return !TextUtils.isEmpty(string) ? string : str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: h */
    public final String m1069h(String str) {
        return he.m1471k().m1495w() + "/" + m1079r(str);
    }

    /* renamed from: i */
    public final String m1070i(String str) {
        return he.m1471k().m1472A() + "/" + m1079r(str);
    }

    /* renamed from: j */
    public void m1071j() {
        m1072k();
    }

    /* renamed from: k */
    public final void m1072k() {
        String str;
        HashMap<String, String> hashMap;
        String str2;
        HashMap<String, String> hashMap2;
        String str3;
        this.f1196a.put("x:history", "file:///android_asset/history.html");
        this.f1196a.put("x:bookmark", "file:///android_asset/bookmark.html");
        this.f1196a.put("x:bm", "file:///android_asset/bookmark.html");
        this.f1196a.put("x:dl", "file:///android_asset/download.html");
        this.f1196a.put("x:settings", "file:///android_asset/setting.html");
        this.f1196a.put("x:as", "file:///android_asset/adv_setting.html");
        this.f1196a.put("x:add-qa", "file:///android_asset/h5store.html");
        this.f1196a.put("file:///android_asset/h5store.html", "x:add-qa");
        this.f1196a.put("x:ua", "file:///android_asset/custom_ua_string.html");
        this.f1196a.put("file:///android_asset/custom_ua_string.html", "x:ua");
        this.f1196a.put("x:se", "file:///android_asset/custom_search.html");
        this.f1196a.put("file:///android_asset/custom_search.html", "x:se");
        this.f1196a.put("x:cr", "file:///android_asset/custom_rule.html");
        this.f1196a.put("file:///android_asset/custom_rule.html", "x:cr");
        if (nc.m2298A().m2310M()) {
            str = "x:settings";
            this.f1196a.put("x:sh", "https://www.xbext.com/docs/#user_script");
            this.f1196a.put("https://www.xbext.com/docs/#user_script", "x:sh");
            this.f1196a.put("x:rh", "https://www.xbext.com/docs/#ad_block");
            this.f1196a.put("https://www.xbext.com/docs/#ad_block", "x:rh");
            this.f1196a.put("x:help", "https://www.xbext.com/docs/#faq");
            this.f1196a.put("https://www.xbext.com/docs/#faq", "x:help");
            this.f1196a.put("x:pp", "https://www.xbext.com/docs/privacy-policy.html");
            this.f1196a.put("https://www.xbext.com/docs/privacy-policy.html", "x:pp");
            this.f1196a.put("x:fb", "https://www.xbext.com/feedback/");
            this.f1196a.put("https://www.xbext.com/feedback/", "x:fb");
            this.f1196a.put("x:thk", "https://www.xbext.com/thanks/");
            this.f1196a.put("https://www.xbext.com/thanks/", "x:thk");
            this.f1196a.put("x:hp", "https://www.xbext.com/");
            this.f1196a.put("https://www.xbext.com/", "https://www.xbext.com/");
            this.f1196a.put("x:plyr", "file:///android_asset/xplayer.html");
            this.f1196a.put("https://www.xbext.com/tags/%E6%89%A9%E5%B1%95/", "x:addon");
            hashMap = this.f1196a;
            str2 = "https://www.xbext.com/tags/%E6%89%A9%E5%B1%95/";
        } else {
            str = "x:settings";
            this.f1196a.put("x:sh", "https://en.xbext.com/docs/#user_script");
            this.f1196a.put("https://en.xbext.com/docs/#user_script", "x:sh");
            this.f1196a.put("x:rh", "https://en.xbext.com/docs/tutorials/write-adblock-rule-for-xbrowser/");
            this.f1196a.put("https://en.xbext.com/docs/tutorials/write-adblock-rule-for-xbrowser/", "x:rh");
            this.f1196a.put("x:help", "https://en.xbext.com/docs/#faq");
            this.f1196a.put("https://en.xbext.com/docs/#faq", "x:help");
            this.f1196a.put("x:pp", "https://en.xbext.com/docs/privacy-policy.html");
            this.f1196a.put("https://en.xbext.com/docs/privacy-policy.html", "x:pp");
            this.f1196a.put("x:fb", "https://en.xbext.com/feedback/");
            this.f1196a.put("https://en.xbext.com/feedback/", "x:fb");
            this.f1196a.put("x:hp", "https://en.xbext.com/");
            this.f1196a.put("https://en.xbext.com/", "https://en.xbext.com/");
            this.f1196a.put("x:thk", "https://en.xbext.com/thanks/");
            this.f1196a.put("https://en.xbext.com/thanks/", "x:thk");
            this.f1196a.put("x:plyr", "file:///android_asset/xplayer_en.html");
            this.f1196a.put("https://en.xbext.com/tags/Extension/", "x:addon");
            hashMap = this.f1196a;
            str2 = "https://en.xbext.com/tags/Extension/";
        }
        hashMap.put("x:addon", str2);
        this.f1196a.put("x:sc", "file:///android_asset/myscript.html");
        this.f1196a.put("file:///android_asset/myscript.html", "x:sc");
        this.f1196a.put("x:sf", "file:///android_asset/sf.html");
        this.f1196a.put("file:///android_asset/sf.html", "x:sf");
        this.f1196a.put("x:log", "file:///android_asset/log.html");
        this.f1196a.put("file:///android_asset/log.html", "x:log");
        this.f1196a.put("x:donate", "file:///android_asset/donation.html");
        this.f1196a.put("file:///android_asset/donation.html", "x:donate");
        this.f1196a.put("x:sd", "file:///android_asset/files.html");
        this.f1196a.put("file:///android_asset/files.html", "x:sd");
        this.f1196a.put("x:site", "file:///android_asset/site.html");
        this.f1196a.put("file:///android_asset/site.html", "x:site");
        if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
            this.f1196a.put("x:rl", "file:///android_asset/files.html?path=xbrowser/offlines");
            hashMap2 = this.f1196a;
            str3 = "file:///android_asset/files.html?path=xbrowser/offlines";
        } else {
            this.f1196a.put("x:rl", "file:///android_asset/files.html?path=offlines");
            hashMap2 = this.f1196a;
            str3 = "file:///android_asset/files.html?path=offlines";
        }
        hashMap2.put(str3, "x:rl");
        this.f1196a.put("x:theme", "file:///android_asset/theme.html");
        this.f1196a.put("file:///android_asset/theme.html", "x:theme");
        this.f1196a.put("x:adb", "file:///android_asset/adblock_setting.html");
        this.f1196a.put("file:///android_asset/adblock_setting.html", "x:adb");
        this.f1196a.put("x:rf", "file:///android_asset/rf.html");
        this.f1196a.put("file:///android_asset/rf.html", "x:rf");
        this.f1196a.put("x:res", "file:///android_asset/res.html");
        this.f1196a.put("file:///android_asset/res.html", "x:res");
        this.f1196a.put("x:mc", "file:///android_asset/menu_conf.html");
        this.f1196a.put("file:///android_asset/menu_conf.html", "x:mc");
        this.f1196a.put("x:gs", "file:///android_asset/gesture_setting.html");
        this.f1196a.put("file:///android_asset/gesture_setting.html", "x:gs");
        this.f1196a.put("x:hi", "file:///android_asset/modify_home_icon.html");
        this.f1196a.put("file:///android_asset/modify_home_icon.html", "x:hi");
        this.f1196a.put("x:custom", "file:///android_asset/custom.html");
        this.f1196a.put("file:///android_asset/custom.html", "x:custom");
        this.f1196a.put("x:gens", "file:///android_asset/general_set.html");
        this.f1196a.put("file:///android_asset/general_set.html", "x:gens");
        this.f1196a.put("x:me", "file:///android_asset/user_center.html");
        this.f1196a.put("file:///android_asset/user_center.html", "x:me");
        this.f1196a.put("x:sp", "file:///android_asset/privacy_set.html");
        this.f1196a.put("file:///android_asset/privacy_set.html", "x:sp");
        this.f1196a.put("x:about", "file:///android_asset/about.html");
        this.f1196a.put("file:///android_asset/about.html", "x:about");
        this.f1196a.put("x:adb-log", "file:///android_asset/adb_log.html");
        this.f1196a.put("file:///android_asset/adb_log.html", "x:adb-log");
        this.f1196a.put("x:info", "file:///android_asset/info.html");
        this.f1196a.put("x:hosts", "file:///android_asset/hosts.html");
        this.f1196a.put("file:///android_asset/hosts.html", "x:hosts");
        this.f1196a.put("x:block-rule", "file:///android_asset/user_ad_rule.html");
        this.f1196a.put("x:t", "file:///android_asset/test.html");
        this.f1196a.put("file:///android_asset/history.html", "x:history");
        this.f1196a.put("file:///android_asset/bookmark.html", "x:bookmark");
        this.f1196a.put("file:///android_asset/bookmark.html", "x:bm");
        this.f1196a.put("file:///android_asset/setting.html", str);
        this.f1196a.put("file:///android_asset/adv_setting.html", "x:as");
        this.f1196a.put("file:///android_asset/download.html", "x:dl");
        this.f1196a.put("file:///android_asset/info.html", "x:info");
        this.f1196a.put("file:///android_asset/user_ad_rule.html", "x:block-rule");
        this.f1196a.put("file:///android_asset/test.html", "x:t");
    }

    /* renamed from: l */
    public final boolean m1073l(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query("resource_map", th.f3096k, "resource_key= ?", new String[]{str}, null, null, null);
        long j = -1;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    j = query.getLong(query.getColumnIndexOrThrow("_id"));
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return j >= 0;
    }

    /* renamed from: m */
    public final String m1074m(String str) {
        Uri parse = Uri.parse(str);
        String path = parse.getPath();
        return path.length() > 0 ? path.substring(1).replaceAll("/", ".") : parse.getHost();
    }

    /* renamed from: n */
    public void m1075n(String str, String str2) {
        String str3;
        try {
            SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
            if (m1073l(writableDatabase, str)) {
                str3 = "UPDATE resource_map SET resource_value ='" + str2 + "' WHERE resource_key='" + str + "'";
            } else {
                str3 = "INSERT INTO resource_map(resource_key,resource_value ) VALUES ('" + str + "', '" + str2 + "')";
            }
            writableDatabase.execSQL(str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    public void m1076o(String str, String str2, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("resource_key", str);
        contentValues.put("resource_value", str2);
        contentValues.put("resource_type", Integer.valueOf(i));
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        if (m1077p(str, str2) < 0) {
            writableDatabase.insert("resource_map", null, contentValues);
        }
    }

    /* renamed from: p */
    public final long m1077p(String str, String str2) {
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        Cursor query = writableDatabase.query("resource_map", th.f3096k, "resource_key= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("resource_value", str2);
            writableDatabase.update("resource_map", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    /* renamed from: q */
    public final String m1078q(String str) {
        return str.indexOf("article_list_for_xb_readmode") > 0 ? "x.readmode" : Uri.parse(str).getHost();
    }

    /* renamed from: r */
    public final String m1079r(String str) {
        String m2996m;
        if (str.startsWith("x:")) {
            m2996m = str.replaceAll(":", ".");
        } else if (str.indexOf("xbext.com") > 0 || str.startsWith("https://lkbx.me")) {
            m2996m = m1074m(str);
        } else if (str.startsWith("https://ai.m.taobao.com/bu.html")) {
            m2996m = "tj.taobao.com";
        } else if (str.startsWith("https://s.click.taobao.com/t")) {
            m2996m = "tmall.com";
        } else {
            String host = Uri.parse(str).getHost();
            m2996m = host != null ? sc.m2996m(host) : "default_icon";
        }
        return m2996m + ".png";
    }
}

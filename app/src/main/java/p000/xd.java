package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xd {

    /* renamed from: i */
    public static xd f3488i;

    /* renamed from: a */
    public ArrayList<C0710b> f3489a = new ArrayList<>();

    /* renamed from: b */
    public ArrayList<C0710b> f3490b = new ArrayList<>();

    /* renamed from: c */
    public ArrayList<C0710b> f3491c = new ArrayList<>();

    /* renamed from: d */
    public JSONArray f3492d = new JSONArray();

    /* renamed from: e */
    public JSONArray f3493e = new JSONArray();

    /* renamed from: f */
    public JSONArray f3494f = new JSONArray();

    /* renamed from: g */
    public Context f3495g = null;

    /* renamed from: h */
    public boolean f3496h = false;

    /* renamed from: xd$a */
    public class C0709a implements Comparator<C0710b> {
        public C0709a(xd xdVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0710b c0710b, C0710b c0710b2) {
            return c0710b.f3501e - c0710b2.f3501e;
        }
    }

    /* renamed from: xd$b */
    public static class C0710b {

        /* renamed from: a */
        public String f3497a;

        /* renamed from: b */
        public String f3498b;

        /* renamed from: c */
        public Drawable f3499c;

        /* renamed from: d */
        public int f3500d;

        /* renamed from: e */
        public int f3501e;

        /* renamed from: f */
        public boolean f3502f = true;
    }

    /* renamed from: i */
    public static xd m3515i() {
        if (f3488i == null) {
            f3488i = new xd();
        }
        return f3488i;
    }

    /* renamed from: a */
    public final void m3516a(String str, String str2, String str3, Drawable drawable, int i) {
        m3517b(str, str2, str3, drawable, i, true);
    }

    /* renamed from: b */
    public final void m3517b(String str, String str2, String str3, Drawable drawable, int i, boolean z) {
        ArrayList<C0710b> arrayList;
        C0710b c0710b = new C0710b();
        c0710b.f3497a = str2;
        c0710b.f3498b = str3;
        c0710b.f3500d = i;
        c0710b.f3499c = drawable;
        c0710b.f3502f = z;
        if (str.equals("main_menu")) {
            arrayList = this.f3489a;
        } else if (str.equals("tool_menu")) {
            arrayList = this.f3490b;
        } else if (!str.equals("context_menu")) {
            return;
        } else {
            arrayList = this.f3491c;
        }
        arrayList.add(c0710b);
    }

    /* renamed from: c */
    public void m3518c(kd kdVar, String str, int i) {
        C0710b m3521f;
        if ((kdVar instanceof kd) && (m3521f = m3521f(i)) != null && m3521f.f3502f) {
            kdVar.m1878e(str, i, m3521f.f3501e);
        }
    }

    /* renamed from: d */
    public final JSONObject m3519d(C0710b c0710b) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c0710b.f3497a);
        jSONObject.put("title", c0710b.f3498b);
        jSONObject.put("order", c0710b.f3501e);
        jSONObject.put("active", c0710b.f3502f);
        return jSONObject;
    }

    /* renamed from: e */
    public final void m3520e(ArrayList<C0710b> arrayList, JSONArray jSONArray) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m3538x(jSONArray, arrayList.get(i));
        }
    }

    /* renamed from: f */
    public final C0710b m3521f(int i) {
        Iterator<C0710b> it = this.f3491c.iterator();
        while (it.hasNext()) {
            C0710b next = it.next();
            if (next.f3500d == i) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: g */
    public String m3522g(String str) {
        JSONArray jSONArray;
        if (str.equals("main_menu")) {
            jSONArray = this.f3492d;
        } else if (str.equals("tool_menu")) {
            jSONArray = this.f3493e;
        } else {
            if (!str.equals("context_menu")) {
                return "[]";
            }
            jSONArray = this.f3494f;
        }
        return jSONArray.toString();
    }

    /* renamed from: h */
    public String m3523h() {
        return this.f3494f.toString();
    }

    /* renamed from: j */
    public String m3524j() {
        return this.f3492d.toString();
    }

    /* renamed from: k */
    public String m3525k(String str) {
        return this.f3495g.getFilesDir().getAbsolutePath() + "/" + str;
    }

    /* renamed from: l */
    public ArrayList<C0710b> m3526l(String str) {
        C0709a c0709a = new C0709a(this);
        if (str.equals("main_menu")) {
            Collections.sort(this.f3489a, c0709a);
            return this.f3489a;
        }
        if (str.equals("tool_menu")) {
            return this.f3490b;
        }
        if (str.equals("context_menu")) {
            return this.f3491c;
        }
        return null;
    }

    /* renamed from: m */
    public String m3527m() {
        return this.f3493e.toString();
    }

    /* renamed from: n */
    public boolean m3528n() {
        return this.f3496h;
    }

    /* renamed from: o */
    public void m3529o(Context context) {
        this.f3495g = context;
        m3535u();
        m3531q();
        m3532r();
        m3530p();
    }

    /* renamed from: p */
    public final void m3530p() {
        this.f3491c.clear();
        m3516a("context_menu", "open_in_new_tab", this.f3495g.getString(R.string.context_menu_open_new), null, R.string.context_menu_open_new);
        m3516a("context_menu", "open_with_full_screen", this.f3495g.getString(R.string.context_menu_open_with_fullscreen), null, R.string.context_menu_open_with_fullscreen);
        m3516a("context_menu", "open_by_incognito", this.f3495g.getString(R.string.context_menu_open_by_incognito), null, R.string.context_menu_open_by_incognito);
        m3516a("context_menu", "open_in_bg", this.f3495g.getString(R.string.context_menu_open_in_bg), null, R.string.context_menu_open_in_bg);
        m3516a("context_menu", "copy_link", this.f3495g.getString(R.string.context_menu_copy_link), null, R.string.context_menu_copy_link);
        m3516a("context_menu", "copy_img_link", this.f3495g.getString(R.string.context_menu_copy_image_link), null, R.string.context_menu_copy_image_link);
        m3516a("context_menu", "copy_text", this.f3495g.getString(R.string.context_menu_copy_text), null, R.string.context_menu_copy_text);
        m3516a("context_menu", "select_text", this.f3495g.getString(R.string.context_menu_select_text), null, R.string.context_menu_select_text);
        m3516a("context_menu", "save_image", this.f3495g.getString(R.string.context_menu_save_image), null, R.string.context_menu_save_image);
        m3516a("context_menu", "image_mode", this.f3495g.getString(R.string.context_menu_image_mode), null, R.string.context_menu_image_mode);
        m3516a("context_menu", "mark_ad", this.f3495g.getString(R.string.context_menu_mark_ad), null, R.string.context_menu_mark_ad);
        m3516a("context_menu", "save_image", this.f3495g.getString(R.string.context_menu_save_image), null, R.string.context_menu_save_image);
        m3516a("context_menu", "share_image", this.f3495g.getString(R.string.context_menu_share_image), null, R.string.context_menu_share_image);
        m3516a("context_menu", "mark_ad", this.f3495g.getString(R.string.context_menu_mark_ad), null, R.string.context_menu_mark_ad);
        m3516a("context_menu", "recognize_qrcode", this.f3495g.getString(R.string.context_menu_recognize_qrcode), null, R.string.context_menu_recognize_qrcode);
        m3516a("context_menu", "select_text", this.f3495g.getString(R.string.context_menu_select_text), null, R.string.context_menu_select_text);
        m3516a("context_menu", "inspect_element", this.f3495g.getString(R.string.inspect_element), null, R.string.inspect_element);
        m3516a("context_menu", "page_info", this.f3495g.getString(R.string.page_info_view), null, R.string.page_info_view);
        m3520e(this.f3491c, this.f3494f);
    }

    /* renamed from: q */
    public final void m3531q() {
        this.f3489a.clear();
        m3516a("main_menu", "bm", this.f3495g.getString(R.string.menu_bookmarks), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_bookmark), R.string.menu_bookmarks);
        m3516a("main_menu", "his", this.f3495g.getString(R.string.menu_histories), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_history), R.string.menu_histories);
        m3516a("main_menu", "night", this.f3495g.getString(R.string.menu_night_mode), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_night), R.string.menu_night_mode);
        m3516a("main_menu", "nopic", this.f3495g.getString(R.string.menu_no_pic), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_no_pic), R.string.menu_no_pic);
        m3516a("main_menu", "addbm", this.f3495g.getString(R.string.menu_new_bookmark), this.f3495g.getResources().getDrawable(R.drawable.ic_add_bm), R.string.menu_new_bookmark);
        m3516a("main_menu", "dl", this.f3495g.getString(R.string.menu_downloads), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_downloads), R.string.menu_downloads);
        m3516a("main_menu", "markad", this.f3495g.getString(R.string.menu_mark_ad), this.f3495g.getResources().getDrawable(R.drawable.ic_mark_ad), R.string.menu_mark_ad);
        m3516a("main_menu", "adb", this.f3495g.getString(R.string.menu_ad_block), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_ad_block), R.string.menu_ad_block);
        m3516a("main_menu", "pcmode", this.f3495g.getString(R.string.menu_pc_mode), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_pc_mode), R.string.menu_pc_mode);
        m3516a("main_menu", "privmode", this.f3495g.getString(R.string.menu_private_mode), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_incognito), R.string.menu_private_mode);
        m3516a("main_menu", "toolbox", this.f3495g.getString(R.string.menu_toolbox), this.f3495g.getResources().getDrawable(R.drawable.ic_toolbox), R.string.menu_toolbox);
        m3516a("main_menu", "refresh", this.f3495g.getString(R.string.menu_refresh), this.f3495g.getResources().getDrawable(R.drawable.ic_refresh), R.string.menu_refresh);
        m3516a("main_menu", "good_for_eye", this.f3495g.getString(R.string.menu_good_for_eye), this.f3495g.getResources().getDrawable(R.drawable.ic_good_for_eye), R.string.menu_good_for_eye);
        if (Build.VERSION.SDK_INT >= 19) {
            m3516a("main_menu", "offlines", this.f3495g.getString(R.string.menu_offline_page), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_offline_page), R.string.menu_offline_page);
        }
        m3516a("main_menu", "fullscreen", this.f3495g.getString(R.string.menu_full_screen), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_fullscreen), R.string.menu_full_screen);
        m3516a("main_menu", "js", this.f3495g.getString(R.string.web_str_setting_disable_js), this.f3495g.getResources().getDrawable(R.drawable.ic_js), R.string.web_str_setting_disable_js);
        m3516a("main_menu", "supervis", this.f3495g.getString(R.string.menu_super_visable), this.f3495g.getResources().getDrawable(R.drawable.ic_main_menu_super_visable), R.string.menu_super_visable);
        m3516a("main_menu", "sd", this.f3495g.getString(R.string.menu_sd_card), this.f3495g.getResources().getDrawable(R.drawable.ic_sd), R.string.menu_sd_card);
        m3516a("main_menu", "ua", this.f3495g.getString(R.string.web_str_choose_ua), this.f3495g.getResources().getDrawable(R.drawable.ic_ua), R.string.web_str_choose_ua);
        m3516a("main_menu", "sr", this.f3495g.getString(R.string.menu_screen_rotation), this.f3495g.getResources().getDrawable(R.drawable.ic_screen_rotation_), R.string.menu_screen_rotation);
        m3516a("main_menu", "instran", this.f3495g.getString(R.string.menu_instant_tran), this.f3495g.getResources().getDrawable(R.drawable.ic_translated), R.string.menu_instant_tran);
        m3516a("main_menu", "font_size", this.f3495g.getString(R.string.menu_font_size), this.f3495g.getResources().getDrawable(R.drawable.ic_font_size), R.string.menu_font_size);
        m3517b("main_menu", "share", this.f3495g.getString(R.string.pop_menu_share), this.f3495g.getResources().getDrawable(R.drawable.ic_share), R.string.pop_menu_share, false);
        m3516a("main_menu", "clean_up", this.f3495g.getString(R.string.menu_clean_up), this.f3495g.getResources().getDrawable(R.drawable.ic_clean_up), R.string.menu_clean_up);
        m3520e(this.f3489a, this.f3492d);
    }

    /* renamed from: r */
    public final void m3532r() {
        this.f3490b.clear();
        m3516a("tool_menu", "add_bm", this.f3495g.getString(R.string.pop_menu_add_bookmark), this.f3495g.getResources().getDrawable(R.drawable.ic_add_bm), R.string.pop_menu_add_bookmark);
        m3516a("tool_menu", "add_qa", this.f3495g.getString(R.string.pop_menu_add_to_quick_access), this.f3495g.getResources().getDrawable(R.drawable.ic_context_menu_qa), R.string.pop_menu_add_to_quick_access);
        m3516a("tool_menu", "site_conf", this.f3495g.getString(R.string.pop_menu_site_conf), this.f3495g.getResources().getDrawable(R.drawable.ic_setting), R.string.pop_menu_site_conf);
        if (Build.VERSION.SDK_INT >= 19) {
            m3516a("tool_menu", "save_page", this.f3495g.getString(R.string.pop_menu_offline_reading), this.f3495g.getResources().getDrawable(R.drawable.ic_download_page), R.string.pop_menu_offline_reading);
        }
        m3516a("tool_menu", "share", this.f3495g.getString(R.string.pop_menu_share), this.f3495g.getResources().getDrawable(R.drawable.ic_share), R.string.pop_menu_share);
        m3516a("tool_menu", "find", this.f3495g.getString(R.string.pop_menu_find_in_page), this.f3495g.getResources().getDrawable(R.drawable.ic_context_menu_find), R.string.pop_menu_find_in_page);
        m3517b("tool_menu", "send_desktop", this.f3495g.getString(R.string.context_menu_send_to_destop), this.f3495g.getResources().getDrawable(R.drawable.ic_shortcut), R.string.context_menu_send_to_destop, false);
        m3516a("tool_menu", "trans", this.f3495g.getString(R.string.pop_menu_translate), this.f3495g.getResources().getDrawable(R.drawable.ic_translated), R.string.pop_menu_translate);
        m3516a("tool_menu", "sniff_res", this.f3495g.getString(R.string.pop_menu_sniff_res), this.f3495g.getResources().getDrawable(R.drawable.ic_sniff_res), R.string.pop_menu_sniff_res);
        m3516a("tool_menu", "view_res", this.f3495g.getString(R.string.pop_menu_view_res), this.f3495g.getResources().getDrawable(R.drawable.ic_view_res), R.string.pop_menu_view_res);
        m3516a("tool_menu", "view_source", this.f3495g.getString(R.string.pop_menu_view_source), this.f3495g.getResources().getDrawable(R.drawable.ic_code), R.string.pop_menu_view_source);
        m3516a("tool_menu", "dev_tool", this.f3495g.getString(R.string.pop_menu_dev_tools), this.f3495g.getResources().getDrawable(R.drawable.ic_dev_tool), R.string.pop_menu_dev_tools);
        m3516a("tool_menu", "gen_qrcode", this.f3495g.getString(R.string.pop_menu_gen_qrcode), this.f3495g.getResources().getDrawable(R.drawable.ic_gen_qrcode), R.string.pop_menu_gen_qrcode);
        m3517b("tool_menu", "scan_qrcode", this.f3495g.getString(R.string.pop_menu_scan_qrcode), this.f3495g.getResources().getDrawable(R.drawable.ic_qrcode), R.string.pop_menu_scan_qrcode, false);
        m3517b("tool_menu", "page_info", this.f3495g.getString(R.string.page_info_view), this.f3495g.getResources().getDrawable(R.drawable.ic_info_outline), R.string.page_info_view, false);
        m3520e(this.f3490b, this.f3493e);
    }

    /* renamed from: s */
    public void m3533s() {
        m3535u();
        m3531q();
        m3532r();
        m3530p();
    }

    /* renamed from: t */
    public void m3534t() {
        this.f3496h = true;
    }

    /* renamed from: u */
    public final void m3535u() {
        try {
            if (qc.m2785l(m3525k("main_menu"))) {
                this.f3492d = new JSONArray(qc.m2794u(m3525k("main_menu")));
            }
            if (qc.m2785l(m3525k("tool_menu"))) {
                this.f3493e = new JSONArray(qc.m2794u(m3525k("tool_menu")));
            }
            if (qc.m2785l(m3525k("context_menu"))) {
                this.f3494f = new JSONArray(qc.m2794u(m3525k("context_menu")));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: v */
    public void m3536v(String str, String str2) {
        try {
            if (str.equals("main_menu")) {
                this.f3492d = new JSONArray(str2);
                m3531q();
            } else if (str.equals("tool_menu")) {
                this.f3493e = new JSONArray(str2);
                m3532r();
            } else if (str.equals("context_menu")) {
                this.f3494f = new JSONArray(str2);
                m3530p();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        zi.m3821k().m3825m("syncable_menu").m2133p();
        zi.m3821k().m3825m("syncable_tool_menu").m2133p();
        zi.m3821k().m3825m("syncable_context_menu").m2133p();
        this.f3496h = true;
    }

    /* renamed from: w */
    public void m3537w() {
        try {
            qc.m2797x(this.f3492d.toString().getBytes("utf-8"), m3525k("main_menu"));
            qc.m2797x(this.f3493e.toString().getBytes("utf-8"), m3525k("tool_menu"));
            qc.m2797x(this.f3494f.toString().getBytes("utf-8"), m3525k("context_menu"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: x */
    public final void m3538x(JSONArray jSONArray, C0710b c0710b) {
        if (jSONArray != null) {
            boolean z = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject.getString("id").equals(c0710b.f3497a)) {
                        c0710b.f3501e = jSONObject.getInt("order");
                        c0710b.f3502f = jSONObject.getBoolean("active");
                        jSONObject.put("title", c0710b.f3498b);
                        if (c0710b.f3497a.equals("view_res")) {
                            if (c0710b.f3502f) {
                                rd.m2851M().f2839n = true;
                            } else {
                                rd.m2851M().f2839n = false;
                            }
                        }
                        z = true;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            if (z) {
                return;
            }
            c0710b.f3501e = jSONArray.length();
            jSONArray.put(m3519d(c0710b));
        }
    }
}

package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.controllers.HomeBrowserController;
import com.xbrowser.play.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zh {

    /* renamed from: o */
    public static zh f3830o;

    /* renamed from: m */
    public int f3843m;

    /* renamed from: a */
    public BrowserActivity f3831a = null;

    /* renamed from: b */
    public ArrayList<Integer> f3832b = new ArrayList<>(5);

    /* renamed from: c */
    public HashMap<String, hi> f3833c = new HashMap<>(5);

    /* renamed from: d */
    public ArrayList<View> f3834d = new ArrayList<>(3);

    /* renamed from: e */
    public String f3835e = null;

    /* renamed from: f */
    public String f3836f = "light";

    /* renamed from: g */
    public String f3837g = "-1";

    /* renamed from: h */
    public Drawable f3838h = null;

    /* renamed from: i */
    public String f3839i = null;

    /* renamed from: j */
    public int f3840j = 255;

    /* renamed from: k */
    public boolean f3841k = false;

    /* renamed from: l */
    public int f3842l = -1;

    /* renamed from: n */
    public boolean f3844n = true;

    /* renamed from: K */
    public static zh m3761K() {
        if (f3830o == null) {
            f3830o = new zh();
        }
        return f3830o;
    }

    /* renamed from: a */
    public static boolean m3762a(Window window, boolean z) {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i2 | i : (i ^ (-1)) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m3763b(Activity activity, boolean z) {
        Window window = activity.getWindow();
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
                try {
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (z) {
                            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
                        } else {
                            activity.getWindow().getDecorView().setSystemUiVisibility(0);
                        }
                    }
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    /* renamed from: A */
    public hi m3764A() {
        hi hiVar = this.f3833c.get(this.f3835e);
        if (hiVar != null) {
            return hiVar;
        }
        if (this.f3833c.containsKey("chameleon")) {
            this.f3835e = "chameleon";
            return this.f3833c.get("chameleon");
        }
        throw new IllegalStateException("not found theme:" + this.f3835e);
    }

    /* renamed from: B */
    public View m3765B(int i) {
        View view;
        Iterator<View> it = this.f3834d.iterator();
        while (true) {
            if (!it.hasNext()) {
                view = null;
                break;
            }
            view = it.next();
            if (view.getId() == i) {
                break;
            }
        }
        return view == null ? this.f3831a.findViewById(i) : view;
    }

    /* renamed from: C */
    public String m3766C() {
        return this.f3837g.equals("-1") ? m3764A().mo1181o() : this.f3837g;
    }

    /* renamed from: D */
    public hi m3767D() {
        return this.f3833c.get(this.f3836f);
    }

    /* renamed from: E */
    public String m3768E() {
        return this.f3836f;
    }

    /* renamed from: F */
    public String m3769F() {
        return nc.m2298A().m2338w() + "/" + m3764A().mo326j().hashCode();
    }

    /* renamed from: G */
    public int m3770G() {
        return this.f3840j;
    }

    /* renamed from: H */
    public Drawable m3771H() {
        return this.f3838h;
    }

    /* renamed from: I */
    public int m3772I() {
        return this.f3842l;
    }

    /* renamed from: J */
    public Drawable m3773J(int i, int i2) {
        return m3764A().mo1506g(i, i2);
    }

    /* renamed from: L */
    public hi m3774L(String str) {
        return this.f3833c.get(str);
    }

    /* renamed from: M */
    public String m3775M() {
        JSONArray jSONArray = new JSONArray();
        try {
            String[] strArr = {"chameleon", "chameleon2", "default2", "colorful_green", "colorful_purple", "almost", "light", "default"};
            for (int i = 0; i < 8; i++) {
                JSONObject jSONObject = new JSONObject();
                hi hiVar = this.f3833c.get(strArr[i]);
                jSONObject.put("theme_id", hiVar.mo97p());
                jSONObject.put("title", hiVar.mo96a());
                jSONObject.put("intro", hiVar.mo98q());
                jSONObject.put("active", hiVar.mo97p().equals(this.f3835e));
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray.toString();
    }

    /* renamed from: N */
    public boolean m3776N() {
        String str;
        if (this.f3838h != null && (str = this.f3839i) != null) {
            if (str.indexOf("1092658100") > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O */
    public boolean m3777O() {
        return this.f3838h != null;
    }

    /* renamed from: P */
    public void m3778P(boolean z) {
        this.f3841k = z;
        rd.m2851M().w0("hide-add-qa-btn", z);
    }

    /* renamed from: Q */
    public void m3779Q() {
        m3780R(false);
    }

    /* renamed from: R */
    public void m3780R(boolean z) {
        this.f3831a.v0().c0(false);
        View decorView = this.f3831a.getWindow().getDecorView();
        if (!z && oc.m2548y(this.f3831a)) {
            decorView.setSystemUiVisibility(4098);
            return;
        }
        this.f3831a.getWindow().setFlags(1024, 1024);
        decorView.setSystemUiVisibility(3846);
        this.f3844n = false;
        View m3765B = m3765B(4664);
        if (m3765B != null) {
            m3765B.setVisibility(4);
        }
    }

    /* renamed from: S */
    public boolean m3781S() {
        if (this.f3831a.l0() == null || this.f3831a.l0().m2075p() == null) {
            return false;
        }
        return this.f3831a.l0().m2075p() instanceof HomeBrowserController;
    }

    /* renamed from: T */
    public void m3782T(BrowserActivity browserActivity) {
        this.f3831a = browserActivity;
        this.f3832b.add(Integer.valueOf(R.id.main_root));
        this.f3832b.add(4664);
        this.f3832b.add(Integer.valueOf(R.id.home_view_container));
        this.f3832b.add(Integer.valueOf(R.id.search_box_container));
        this.f3832b.add(Integer.valueOf(R.id.toolbar_container));
        this.f3832b.add(Integer.valueOf(R.id.main_menu_container));
        this.f3832b.add(Integer.valueOf(R.id.context_menu_container));
        this.f3832b.add(Integer.valueOf(R.id.pop_menu_container));
        this.f3832b.add(Integer.valueOf(R.id.muti_window_container));
        this.f3832b.add(Integer.valueOf(R.id.find_in_page_box));
        this.f3832b.add(Integer.valueOf(R.id.back_indicator));
        this.f3832b.add(Integer.valueOf(R.id.forward_indicator));
        j0();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3843m = this.f3831a.getWindow().getNavigationBarColor();
        }
    }

    /* renamed from: U */
    public boolean m3783U() {
        return m3784V(this.f3842l);
    }

    /* renamed from: V */
    public boolean m3784V(int i) {
        return ((((float) Color.red(i)) * 0.299f) + (((float) Color.green(i)) * 0.587f)) + (((float) Color.blue(i)) * 0.114f) > 210.0f;
    }

    /* renamed from: W */
    public boolean m3785W() {
        return m3784V(m3764A().mo1507h());
    }

    /* renamed from: X */
    public final boolean m3786X() {
        return TextUtils.isEmpty(nc.f2323p) && nc.f2323p.length() >= 7 && nc.f2323p.toLowerCase().substring(0, 7).compareTo("flyme 8") < 0;
    }

    /* renamed from: Y */
    public boolean m3787Y() {
        return m3764A().mo1360r();
    }

    /* renamed from: Z */
    public final boolean m3788Z(String str) {
        Bitmap m1616f;
        if (str == null || !qc.m2785l(str) || (m1616f = ic.m1611d().m1616f(str)) == null) {
            return false;
        }
        this.f3842l = m1616f.getPixel(10, 10);
        this.f3838h = new BitmapDrawable(m1616f);
        return true;
    }

    public void a0() {
        b0(m3764A().mo1505f());
    }

    public void b0(int i) {
        m3764A().mo328m(i);
    }

    /* renamed from: c */
    public final void m3789c(View view) {
        if (this.f3834d.contains(view)) {
            return;
        }
        this.f3834d.add(view);
    }

    public void c0(hi hiVar) {
        this.f3833c.put(hiVar.mo97p(), hiVar);
    }

    /* renamed from: d */
    public boolean m3790d() {
        return this.f3841k;
    }

    public void d0(String str) {
        this.f3836f = str;
    }

    /* renamed from: e */
    public void m3791e(String str) {
        this.f3835e = str;
        if (!str.equals("night") && !str.equals("good_for_eye")) {
            this.f3836f = str;
        }
        hi hiVar = this.f3833c.get(str);
        if (!m3776N()) {
            if (TextUtils.isEmpty(hiVar.mo326j())) {
                this.f3838h = null;
            } else {
                String m3769F = m3769F();
                this.f3839i = m3769F;
                if (!m3788Z(m3769F)) {
                    qi.m2813d().m2819g(51, hiVar.mo326j(), null);
                }
            }
        }
        if (hiVar != null) {
            Iterator<Integer> it = this.f3832b.iterator();
            while (it.hasNext()) {
                View m3765B = m3765B(it.next().intValue());
                if (m3765B != null) {
                    hiVar.mo1508k(m3765B);
                }
            }
        }
    }

    public void e0(int i) {
        this.f3840j = i;
        rd.m2851M().x0("home_icon_alpha", i);
    }

    /* renamed from: f */
    public void m3792f() {
        l0(m3766C());
    }

    public void f0(String str) {
        g0(str, true);
    }

    /* renamed from: g */
    public View m3793g() {
        View inflate = View.inflate(this.f3831a, R.layout.toolbar_layout_adjust_order, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void g0(String str, boolean z) {
        BrowserActivity browserActivity;
        int i;
        this.f3839i = str;
        if (str == null) {
            this.f3838h = null;
            if (z) {
                browserActivity = this.f3831a;
                i = R.string.toast_set_home_bg_has_clean;
                Toast.makeText(browserActivity, i, 0).show();
            }
        } else if (m3788Z(str) && z) {
            browserActivity = this.f3831a;
            i = R.string.toast_set_home_bg_has_set;
            Toast.makeText(browserActivity, i, 0).show();
        }
        rd.m2851M().A0("home_page_bg", str);
        View m3765B = m3765B(R.id.main_root);
        if (m3765B != null) {
            m3764A().mo1508k(m3765B);
        }
        this.f3831a.m666Z("native_call_update_btn(0)");
    }

    /* renamed from: h */
    public View m3794h() {
        View inflate = View.inflate(this.f3831a, R.layout.context_menu_item, null);
        inflate.setLayoutParams(new AbsListView.LayoutParams(-1, (int) this.f3831a.getResources().getDimension(R.dimen.context_menu_item_height)));
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void h0(String str) {
        this.f3837g = str;
        rd.m2851M().A0("status_bar_style_new", str);
    }

    /* renamed from: i */
    public View m3795i(Context context) {
        View inflate = View.inflate(context, R.layout.context_menu_view, null);
        m3789c(inflate);
        return inflate;
    }

    public void i0() {
        this.f3831a.getWindow().clearFlags(1024);
        this.f3844n = true;
        m3792f();
        View m3765B = m3765B(4664);
        if (m3765B != null) {
            m3765B.setVisibility(0);
        }
    }

    /* renamed from: j */
    public View m3796j() {
        View inflate = View.inflate(this.f3831a, R.layout.float_control_box, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void j0() {
        this.f3835e = rd.m2851M().m2879T("browser_theme", "default");
        this.f3837g = rd.m2851M().m2879T("status_bar_style_new", "-1");
        this.f3840j = rd.m2851M().m2878S("home_icon_alpha", 255);
        this.f3841k = rd.m2851M().m2880U("hide-add-qa-btn", false);
        String m2879T = rd.m2851M().m2879T("home_page_bg", null);
        this.f3839i = m2879T;
        if (m2879T != null) {
            m3788Z(m2879T);
        }
    }

    /* renamed from: k */
    public View m3797k() {
        m3787Y();
        hi m3764A = m3764A();
        View mo486b = m3764A.mo486b();
        m3764A.mo1508k(mo486b);
        return mo486b;
    }

    public void k0(int i) {
        m0(m3766C(), i);
    }

    /* renamed from: l */
    public View m3798l() {
        hi m3764A = m3764A();
        View mo1359i = m3764A.mo1359i();
        m3764A.mo1508k(mo1359i);
        return mo1359i;
    }

    public void l0(String str) {
        m0(str, m3764A().mo1507h());
    }

    /* renamed from: m */
    public View m3799m() {
        View inflate = View.inflate(this.f3831a, R.layout.suggestion_hotword, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void m0(String str, int i) {
        hi m3764A;
        if (!rd.m2851M().f2820U && this.f3844n) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 23) {
                if (i2 >= 19) {
                    View m3765B = m3765B(4664);
                    if (m3765B == null) {
                        m3765B = m3810x();
                        ((ViewGroup) this.f3831a.getWindow().getDecorView()).addView(m3765B);
                    }
                    if (str.equals("0")) {
                        this.f3831a.v0().c0(false);
                        this.f3831a.getWindow().clearFlags(67109888);
                        this.f3831a.getWindow().getDecorView().setSystemUiVisibility(0);
                    } else {
                        if (!str.equals("2")) {
                            if ((str.equals("3") || str.equals("1") || str.equals("4")) && !rd.m2851M().f2820U) {
                                this.f3831a.getWindow().addFlags(67108864);
                                this.f3831a.getWindow().getDecorView().setSystemUiVisibility(0);
                                this.f3831a.v0().c0(true);
                                if (m3784V(i)) {
                                    int i3 = nc.f2325r;
                                    if (i3 == 1) {
                                        m3763b(this.f3831a, true);
                                    } else if (i3 == 2 && m3786X()) {
                                        m3762a(this.f3831a.getWindow(), true);
                                    }
                                } else {
                                    int i4 = nc.f2325r;
                                    if (i4 == 1) {
                                        m3763b(this.f3831a, false);
                                    } else if (i4 == 2 && m3786X()) {
                                        m3762a(this.f3831a.getWindow(), false);
                                    }
                                }
                                m3765B.setBackgroundColor(i);
                                return;
                            }
                            return;
                        }
                        this.f3831a.v0().c0(false);
                        this.f3831a.getWindow().clearFlags(67108864);
                        this.f3831a.getWindow().addFlags(1024);
                    }
                    m3765B.setVisibility(4);
                    return;
                }
                return;
            }
            if (str.equals("2")) {
                this.f3831a.v0().c0(false);
                this.f3831a.getWindow().clearFlags(67108864);
                this.f3831a.getWindow().addFlags(1024);
                return;
            }
            Window window = this.f3831a.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            if (!str.equals("1") && !str.equals("3") && !str.equals("4")) {
                window.setStatusBarColor(-16777216);
                if (Build.VERSION.SDK_INT >= 21) {
                    this.f3831a.getWindow().setNavigationBarColor(-16777216);
                }
                int i5 = nc.f2325r;
                if (i5 == 1) {
                    m3763b(this.f3831a, false);
                } else if (i5 == 2 && m3786X()) {
                    m3762a(this.f3831a.getWindow(), false);
                }
                this.f3831a.v0().c0(false);
                this.f3831a.getWindow().getDecorView().setSystemUiVisibility(0);
                this.f3831a.getWindow().clearFlags(67108864);
                return;
            }
            if (this.f3831a.v0() != null) {
                this.f3831a.v0().c0(true);
            }
            if (p0(i)) {
                int i6 = nc.f2325r;
                if (i6 == 1) {
                    m3763b(this.f3831a, true);
                } else if (i6 == 2 && m3786X()) {
                    m3762a(this.f3831a.getWindow(), true);
                } else {
                    window.getDecorView().setSystemUiVisibility(9216);
                }
            } else {
                int i7 = nc.f2325r;
                if (i7 == 1) {
                    m3763b(this.f3831a, false);
                } else if (i7 == 2 && m3786X()) {
                    m3762a(this.f3831a.getWindow(), false);
                }
                this.f3831a.getWindow().getDecorView().setSystemUiVisibility(1024);
            }
            window.setStatusBarColor(i);
            if (rd.m2851M().f2841p) {
                m3764A().mo1504e(-16777216);
                return;
            }
            if (m3777O() && m3781S()) {
                m3764A().mo1504e(0);
                return;
            }
            if (this.f3837g.equals("4")) {
                m3764A = m3764A();
            } else {
                m3764A = m3764A();
                i = m3764A().mo327l();
            }
            m3764A.mo1504e(i);
        }
    }

    /* renamed from: n */
    public View m3800n(ViewGroup viewGroup) {
        View inflate = View.inflate(this.f3831a, R.layout.main_menu_item, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void n0(View view) {
        hi hiVar = this.f3833c.get(this.f3835e);
        if (hiVar != null) {
            hiVar.mo1508k(view);
        }
    }

    /* renamed from: o */
    public View m3801o() {
        BrowserActivity browserActivity;
        int i;
        if (rd.m2851M().f2821V == 1) {
            browserActivity = this.f3831a;
            i = R.layout.main_menu_container;
        } else {
            browserActivity = this.f3831a;
            i = R.layout.main_menu_container2;
        }
        View inflate = View.inflate(browserActivity, i, null);
        m3789c(inflate);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public void o0() {
        m3791e(this.f3836f);
    }

    /* renamed from: p */
    public View m3802p() {
        View inflate = View.inflate(this.f3831a, R.layout.toolbar_layout_mark_ad, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    public boolean p0(int i) {
        if (m3781S() && m3777O() && !this.f3831a.k0().m732z().m3330N()) {
            i = this.f3842l;
        }
        return m3784V(i);
    }

    /* renamed from: q */
    public View m3803q(Context context, int i) {
        if (i == 1) {
            View inflate = View.inflate(context, R.layout.default_message_bar, null);
            m3764A().mo1508k(inflate);
            return inflate;
        }
        if (i != 2) {
            if (i == 3) {
                return View.inflate(context, R.layout.tiny_message_bar, null);
            }
            if (i != 4) {
                return null;
            }
        }
        View inflate2 = View.inflate(context, R.layout.default_message_bar2, null);
        m3764A().mo1508k(inflate2);
        return inflate2;
    }

    /* renamed from: r */
    public View m3804r(ViewGroup viewGroup) {
        View inflate = View.inflate(this.f3831a, R.layout.muti_window_item, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: s */
    public View m3805s() {
        View inflate = View.inflate(this.f3831a, R.layout.muti_window_list, null);
        m3789c(inflate);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: t */
    public View m3806t() {
        View inflate = View.inflate(this.f3831a, R.layout.video_open_menu_item, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: u */
    public View m3807u() {
        View inflate = View.inflate(this.f3831a, R.layout.pop_video_play_settings, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: v */
    public View m3808v() {
        View inflate = View.inflate(this.f3831a, R.layout.pop_menu_item, null);
        inflate.setLayoutParams(new AbsListView.LayoutParams(-1, (int) this.f3831a.getResources().getDimension(R.dimen.context_menu_item_height)));
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: w */
    public View m3809w() {
        View inflate = View.inflate(this.f3831a, R.layout.pop_menu_view, null);
        m3789c(inflate);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: x */
    public View m3810x() {
        int m2300C = nc.m2298A().m2300C("status_bar_height");
        View view = new View(this.f3831a);
        view.setId(4664);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, m2300C);
        layoutParams.gravity = 48;
        view.setLayoutParams(layoutParams);
        return view;
    }

    /* renamed from: y */
    public View m3811y(ViewGroup viewGroup, int i) {
        Context context;
        int i2;
        if (i == 1) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_item_normal;
        } else if (i == 7) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_item_tab;
        } else if (i == 2) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_item_trans;
        } else if (i == 3) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_item_clipboard;
        } else if (i == 0) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_hotwords_container;
        } else if (i == 4) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_search_his_container;
        } else if (i == 5) {
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_keywords_container;
        } else {
            if (i != 6) {
                throw new IllegalStateException("invalid item type");
            }
            context = viewGroup.getContext();
            i2 = R.layout.suggestion_item_current_url;
        }
        View inflate = View.inflate(context, i2, null);
        m3764A().mo1508k(inflate);
        return inflate;
    }

    /* renamed from: z */
    public WebView m3812z() {
        WebView m2241a = me.m2241a(this.f3831a, 0);
        m2241a.setId(4663);
        m3764A().mo1508k(m2241a);
        return m2241a;
    }
}

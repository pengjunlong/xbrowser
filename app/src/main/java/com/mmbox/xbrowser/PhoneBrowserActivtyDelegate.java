package com.mmbox.xbrowser;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import com.mmbox.widget.IndicatorImageButton;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.xbrowser.play.R;
import java.util.Iterator;
import p000.ae;
import p000.ag;
import p000.ai;
import p000.bh;
import p000.bi;
import p000.ch;
import p000.ci;
import p000.cj;
import p000.di;
import p000.ee;
import p000.ei;
import p000.fi;
import p000.gg;
import p000.gi;
import p000.hb;
import p000.he;
import p000.hi;
import p000.ic;
import p000.id;
import p000.ii;
import p000.jd;
import p000.je;
import p000.jg;
import p000.ji;
import p000.kd;
import p000.kf;
import p000.ld;
import p000.lf;
import p000.mb;
import p000.nc;
import p000.nf;
import p000.o0;
import p000.ob;
import p000.oc;
import p000.oe;
import p000.pb;
import p000.pd;
import p000.pf;
import p000.qc;
import p000.qd;
import p000.qi;
import p000.rd;
import p000.sc;
import p000.td;
import p000.uf;
import p000.vd;
import p000.vh;
import p000.wd;
import p000.wf;
import p000.xd;
import p000.yd;
import p000.yh;
import p000.zd;
import p000.zh;

/* loaded from: classes.dex */
public class PhoneBrowserActivtyDelegate extends BrowserActivityDelegate implements ob.InterfaceC0493a, pb, View.OnLongClickListener {

    /* renamed from: h */
    public BrowserActivity f714h;

    /* renamed from: i */
    public qd f715i;

    /* renamed from: j */
    public je f716j;

    /* renamed from: k */
    public yd f717k;

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$a */
    public class DialogC0171a extends nf {

        /* renamed from: e */
        public final /* synthetic */ String f718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0171a(Context context, String str) {
            super(context);
            this.f718e = str;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            Toast.makeText(PhoneBrowserActivtyDelegate.this.f714h, R.string.toast_uploading_script, 1).show();
            ch.m419X().o0(this.f718e, false);
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$b */
    public class C0172b implements pd.InterfaceC0532m {
        public C0172b(PhoneBrowserActivtyDelegate phoneBrowserActivtyDelegate) {
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            pd.m2624s().m2635K(str, null, null, sc.m3000q(str, str3, str2), str2, j);
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$c */
    public class DialogC0173c extends nf {
        public DialogC0173c(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            PhoneBrowserActivtyDelegate.this.f714h.f1(cj.m496z().m529w() + "&callback=x:rf");
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$d */
    public class DialogC0174d extends jg {
        public DialogC0174d(BrowserActivity browserActivity, int i) {
            super(browserActivity, i);
        }

        @Override // p000.jg
        /* renamed from: b */
        public void mo798b(String str) {
            if (TextUtils.isEmpty(str) || !sc.m2999p(str)) {
                Toast.makeText(PhoneBrowserActivtyDelegate.this.f714h, R.string.toast_invalid_url, 0).show();
            } else {
                ch.m419X().m430G(str);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$e */
    public class RunnableC0175e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f722a;

        /* renamed from: b */
        public final /* synthetic */ View f723b;

        /* renamed from: c */
        public final /* synthetic */ String f724c;

        public RunnableC0175e(String str, View view, String str2) {
            this.f722a = str;
            this.f723b = view;
            this.f724c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m3311b = vd.m3309c().m3311b(this.f722a);
            if (!qc.m2785l(m3311b)) {
                m3311b = ee.m1062d().m1063a(this.f722a, 1);
                ic.m1611d().m1612a(this.f723b, m3311b);
            }
            Intent intent = new Intent("com.x.addon.wechatshare");
            intent.addCategory("x.category.addon");
            intent.putExtra("image", m3311b);
            intent.putExtra("title", this.f724c);
            intent.putExtra("url", this.f722a);
            PhoneBrowserActivtyDelegate.this.f714h.startActivity(intent);
            if (this.f722a.startsWith("x:")) {
                qi.m2813d().m2817e(13);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$f */
    public class RunnableC0176f implements Runnable {
        public RunnableC0176f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhoneBrowserActivtyDelegate.this.a0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$g */
    public class ViewOnClickListenerC0177g implements View.OnClickListener {
        public ViewOnClickListenerC0177g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhoneBrowserActivtyDelegate.this.f714h.f1("x:me");
            PhoneBrowserActivtyDelegate.this.f715i.m1891u();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$h */
    public class C0178h implements BrowserFrameLayout.InterfaceC0169s {
        public C0178h() {
        }

        @Override // com.mmbox.xbrowser.BrowserFrameLayout.InterfaceC0169s
        /* renamed from: a */
        public void mo683a() {
            PhoneBrowserActivtyDelegate.this.m732z().mo840d().requestFocus();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$i */
    public class RunnableC0179i implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ld f729a;

        /* renamed from: b */
        public final /* synthetic */ Bitmap f730b;

        public RunnableC0179i(PhoneBrowserActivtyDelegate phoneBrowserActivtyDelegate, ld ldVar, Bitmap bitmap) {
            this.f729a = ldVar;
            this.f730b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m3006w = sc.m3006w(this.f729a.mo810b());
            if (m3006w != null) {
                oc.m2515M(this.f730b, ee.m1062d().m1063a(m3006w, 1));
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$j */
    public class ViewOnClickListenerC0180j implements View.OnClickListener {
        public ViewOnClickListenerC0180j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhoneBrowserActivtyDelegate.this.f715i.m1891u();
            PhoneBrowserActivtyDelegate.this.f714h.i1("x:settings", true, 0);
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$k */
    public class ViewOnClickListenerC0181k implements View.OnClickListener {
        public ViewOnClickListenerC0181k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhoneBrowserActivtyDelegate.this.f715i.m1891u();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$l */
    public class ViewOnClickListenerC0182l implements View.OnClickListener {
        public ViewOnClickListenerC0182l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhoneBrowserActivtyDelegate.this.f715i.m1891u();
            PhoneBrowserActivtyDelegate.this.f714h.b0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$m */
    public class C0183m implements ob.InterfaceC0493a {

        /* renamed from: a */
        public final /* synthetic */ WebViewBrowserController f734a;

        public C0183m(WebViewBrowserController webViewBrowserController) {
            this.f734a = webViewBrowserController;
        }

        @Override // p000.ob.InterfaceC0493a
        /* renamed from: D */
        public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
            int intValue = ((Integer) obVar.mo2497k()).intValue();
            if (intValue >= 0) {
                PhoneBrowserActivtyDelegate.this.f714h.l0().m2068i(intValue);
                return;
            }
            Log.i("back-menu", "go to step:" + intValue);
            this.f734a.z0().goBackOrForward(intValue);
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$n */
    public class RunnableC0184n implements Runnable {
        public RunnableC0184n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhoneBrowserActivtyDelegate.this.mo710T();
        }
    }

    /* renamed from: com.mmbox.xbrowser.PhoneBrowserActivtyDelegate$o */
    public class DialogC0185o extends nf {
        public DialogC0185o(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            PhoneBrowserActivtyDelegate.this.f714h.f1(cj.m496z().m529w() + "&callback=x:sc");
        }
    }

    public PhoneBrowserActivtyDelegate(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f714h = null;
        this.f715i = null;
        this.f716j = null;
        this.f717k = null;
        this.f714h = browserActivity;
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: C */
    public void mo694C(mb mbVar) {
        super.mo694C(mbVar);
        String o0 = this.f714h.o0();
        if (TextUtils.isEmpty(o0) || !this.f617e.m3331P(o0)) {
            return;
        }
        b0(o0);
        this.f617e.m3339Y(this.f619g);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0857  */
    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
        BrowserActivity browserActivity;
        int i;
        BrowserActivity browserActivity2;
        StringBuilder sb;
        String str;
        Dialog lfVar;
        String sb2;
        Toast toast;
        int i2;
        String m2879T;
        BrowserActivity browserActivity3;
        StringBuilder sb3;
        String str2;
        ob m2801I;
        BrowserActivity browserActivity4;
        String str3;
        boolean z;
        String m1887o;
        BrowserActivity browserActivity5;
        StringBuilder sb4;
        String str4;
        String m1887o2;
        boolean z2;
        BrowserActivity browserActivity6;
        String str5;
        wf wfVar;
        int i3;
        BrowserActivity browserActivity7;
        String str6;
        nf dialogC0173c;
        BrowserActivity browserActivity8;
        StringBuilder sb5;
        String str7;
        int i4;
        BrowserActivity browserActivity9;
        String str8;
        ld m2075p = this.f714h.l0().m2075p();
        if (m2075p != null) {
            String mo809a = m2075p.mo809a();
            String mo810b = m2075p.mo810b();
            String m1887o3 = this.f716j.m1887o("download_id");
            String m1887o4 = this.f716j.m1887o("rule_source");
            String m1887o5 = this.f716j.m1887o("script_id");
            String m1887o6 = this.f716j.m1887o("script_source_url");
            pd.C0531l m2650p = m1887o3 != null ? pd.m2624s().m2650p(m1887o3) : null;
            int mo2502p = obVar.mo2502p();
            switch (mo2502p) {
                case R.string.addon_wechat_share_host_title /* 2131427337 */:
                    this.f714h.r0().post(new RunnableC0175e(mo810b, m2075p.mo840d(), mo809a));
                    break;
                case R.string.context_menu_send_to_destop /* 2131427403 */:
                    this.f714h.L0(mo810b, mo809a, 0);
                    break;
                case R.string.des_btn_back /* 2131427409 */:
                    if (!this.f714h.m676v()) {
                        mo723o();
                        break;
                    } else {
                        this.f714h.y0();
                        break;
                    }
                case R.string.menu_ad_block /* 2131427500 */:
                    ob m2801I2 = this.f715i.m2801I(R.string.menu_ad_block);
                    if (rd.m2851M().f2834i && rd.m2851M().f2836k) {
                        id.d0().m1663r(false);
                        m2801I2.mo2488b(false);
                        m2801I2.mo2491e(this.f714h.getString(R.string.menu_ad_block));
                        id.d0().m1654R(false);
                    } else if (rd.m2851M().f2834i) {
                        id.d0().m1663r(true);
                        id.d0().m1654R(true);
                        m2801I2.mo2488b(true);
                        m2801I2.mo2491e(this.f714h.getString(R.string.menu_strong_ad_block));
                        Toast.makeText(this.f714h, R.string.toast_enter_strong_ad_block, 1).show();
                    } else {
                        id.d0().m1663r(true);
                        m2801I2.mo2488b(true);
                        m2801I2.mo2491e(this.f714h.getString(R.string.menu_ad_block));
                    }
                    this.f715i.m2803K(m2801I2.mo2502p());
                    break;
                case R.string.page_info_view /* 2131427553 */:
                    this.f714h.z1();
                    break;
                case R.string.pop_menu_add_bookmark /* 2131427557 */:
                    if (!this.f714h.N0(mo810b)) {
                        new wf(this.f714h).m3417n(mo809a, mo810b);
                        break;
                    } else {
                        this.f714h.m654N(mo810b);
                        browserActivity = this.f714h;
                        i = R.string.toast_canceled_bookmark;
                        i2 = 0;
                        toast = Toast.makeText(browserActivity, i, i2);
                        toast.show();
                        break;
                    }
                case R.string.pop_menu_add_to_quick_access /* 2131427559 */:
                    new pf(this.f714h).m2678b(mo809a, mo810b);
                    break;
                case R.string.pop_menu_allow_res_url /* 2131427561 */:
                    String m1887o7 = this.f716j.m1887o("url");
                    String m1887o8 = this.f716j.m1887o("origin_host");
                    String m1887o9 = this.f716j.m1887o("id");
                    id.d0().a1(m1887o8, m1887o7, 0);
                    id.d0().a1(m1887o8, m1887o7, 1);
                    id.d0().a1(m1887o8, m1887o7, 2);
                    browserActivity2 = this.f714h;
                    sb = new StringBuilder();
                    sb.append("native_call_update_res_by_id(\"");
                    sb.append(m1887o9);
                    str = "\",false,1)";
                    sb.append(str);
                    sb2 = sb.toString();
                    browserActivity2.m666Z(sb2);
                    break;
                case R.string.pop_menu_copy_url /* 2131427573 */:
                    oc.m2530g(this.f714h, this.f716j.m1887o("url"));
                    browserActivity = this.f714h;
                    i = R.string.toast_copy_to_clip_board;
                    i2 = 0;
                    toast = Toast.makeText(browserActivity, i, i2);
                    toast.show();
                    break;
                case R.string.pop_menu_play /* 2131427604 */:
                    wd.m3379k().m3396t(this.f716j.m1887o("url"));
                    break;
                case R.string.pop_menu_share /* 2131427627 */:
                    this.f714h.x1();
                    break;
                case R.string.web_str_choose_ua /* 2131427953 */:
                    lfVar = new lf(this.f714h);
                    lfVar.show();
                    break;
                case R.string.web_str_setting_disable_js /* 2131428128 */:
                    ob m2801I3 = this.f715i.m2801I(R.string.web_str_setting_disable_js);
                    if (rd.m2851M().g0) {
                        m2801I3.mo2488b(true);
                        rd.m2851M().m2898u(false);
                    } else {
                        m2801I3.mo2488b(false);
                        rd.m2851M().m2898u(true);
                    }
                    this.f714h.G1();
                    break;
                default:
                    switch (mo2502p) {
                        case R.string.menu_bookmarks /* 2131427502 */:
                            m2879T = rd.m2851M().m2879T("bm_order", "default");
                            browserActivity3 = this.f714h;
                            sb3 = new StringBuilder();
                            str2 = "x:bm?sort=";
                            sb3.append(str2);
                            sb3.append(m2879T);
                            browserActivity3.b1(sb3.toString());
                            break;
                        case R.string.menu_clean_up /* 2131427503 */:
                            this.f714h.m652L();
                            break;
                        case R.string.menu_downloads /* 2131427504 */:
                            n0();
                            break;
                        case R.string.menu_exit /* 2131427505 */:
                            this.f714h.b0();
                            break;
                        case R.string.menu_font_size /* 2131427506 */:
                            this.f714h.m643C();
                            break;
                        case R.string.menu_full_screen /* 2131427507 */:
                            m2801I = this.f715i.m2801I(R.string.menu_full_screen);
                            if (rd.m2851M().m2866E() == 8193) {
                                this.f714h.m644D(rd.m2851M().m2878S("last_layout_type", 8194));
                                z = false;
                                m2801I.mo2488b(z);
                                break;
                            } else {
                                this.f714h.m644D(8193);
                                z = true;
                                m2801I.mo2488b(z);
                            }
                        case R.string.menu_good_for_eye /* 2131427508 */:
                            if (!rd.m2851M().f2841p) {
                                lfVar = new uf(this.f714h);
                                lfVar.show();
                                break;
                            } else {
                                toast = Toast.makeText(this.f714h, "Pls turn off night-mode first", 0);
                                toast.show();
                                break;
                            }
                        case R.string.menu_histories /* 2131427509 */:
                            browserActivity4 = this.f714h;
                            str3 = "x:history";
                            browserActivity4.b1(str3);
                            break;
                        case R.string.menu_instant_tran /* 2131427510 */:
                            ob m2801I4 = this.f715i.m2801I(R.string.menu_instant_tran);
                            if (!rd.m2851M().f2838m) {
                                m2801I4.mo2488b(true);
                                this.f714h.E1(true);
                                break;
                            } else {
                                this.f714h.E1(false);
                                m2801I4.mo2488b(false);
                                break;
                            }
                        case R.string.menu_mark_ad /* 2131427511 */:
                            String host = Uri.parse(mo810b).getHost();
                            if (!TextUtils.isEmpty(host) && id.d0().t0(host)) {
                                browserActivity = this.f714h;
                                i = R.string.toast_current_page_not_support_ad_mark;
                                i2 = 0;
                                toast = Toast.makeText(browserActivity, i, i2);
                                toast.show();
                                break;
                            } else {
                                this.f714h.O0(0);
                                break;
                            }
                            break;
                        case R.string.menu_new_bookmark /* 2131427512 */:
                            break;
                        case R.string.menu_night_mode /* 2131427513 */:
                            ob m2801I5 = this.f715i.m2801I(R.string.menu_night_mode);
                            if (!m2801I5.mo2499m()) {
                                m2801I5.mo2488b(true);
                                this.f714h.m661U(true, true);
                                break;
                            } else {
                                m2801I5.mo2488b(false);
                                this.f714h.m661U(false, true);
                                break;
                            }
                        case R.string.menu_no_pic /* 2131427514 */:
                            ob m2801I6 = this.f715i.m2801I(R.string.menu_no_pic);
                            int m2878S = rd.m2851M().m2878S("save_traffic_strategy", 0);
                            if (m2878S == 0) {
                                this.f714h.m645E(1);
                            } else if (m2878S == 1) {
                                this.f714h.m645E(2);
                                Toast.makeText(this.f714h, R.string.toast_enter_smart_no_pic, 0).show();
                            } else {
                                this.f714h.m645E(0);
                            }
                            p0(m2801I6);
                            this.f715i.m2803K(m2801I6.mo2502p());
                            this.f714h.G1();
                            break;
                        case R.string.menu_offline_page /* 2131427515 */:
                            m2879T = rd.m2851M().m2879T("file_order", "date");
                            browserActivity3 = this.f714h;
                            sb3 = new StringBuilder();
                            str2 = "x:sd?path=offlines&sort=";
                            sb3.append(str2);
                            sb3.append(m2879T);
                            browserActivity3.b1(sb3.toString());
                            break;
                        case R.string.menu_pc_mode /* 2131427516 */:
                            ob m2801I7 = this.f715i.m2801I(R.string.menu_pc_mode);
                            if (!rd.m2851M().f2843r) {
                                rd.m2851M().w0("enter-desktop-mode", true);
                                rd.m2851M().f2843r = true;
                                m2801I7.mo2488b(true);
                                this.f714h.G1();
                                this.f714h.m1(true);
                                break;
                            } else {
                                m2801I7.mo2488b(false);
                                rd.m2851M().w0("enter-desktop-mode", false);
                                rd.m2851M().f2843r = false;
                                this.f714h.G1();
                                this.f714h.m1(false);
                                break;
                            }
                        case R.string.menu_private_mode /* 2131427517 */:
                            this.f714h.m666Z("say_hello()");
                            ob m2801I8 = this.f715i.m2801I(R.string.menu_private_mode);
                            boolean z3 = !rd.m2851M().f2844s;
                            m2801I8.mo2488b(z3);
                            this.f714h.m662V(z3);
                            break;
                        case R.string.menu_refresh /* 2131427518 */:
                            this.f714h.l1();
                            break;
                        case R.string.menu_screen_rotation /* 2131427519 */:
                            this.f714h.m650J();
                            break;
                        case R.string.menu_sd_card /* 2131427520 */:
                            m2879T = rd.m2851M().m2879T("file_order", "default");
                            browserActivity3 = this.f714h;
                            sb3 = new StringBuilder();
                            str2 = "x:sd?sort=";
                            sb3.append(str2);
                            sb3.append(m2879T);
                            browserActivity3.b1(sb3.toString());
                            break;
                        case R.string.menu_settings /* 2131427521 */:
                            browserActivity4 = this.f714h;
                            str3 = "x:settings";
                            browserActivity4.b1(str3);
                            break;
                        default:
                            switch (mo2502p) {
                                case R.string.menu_super_visable /* 2131427525 */:
                                    m2801I = this.f715i.m2801I(R.string.menu_super_visable);
                                    if (rd.m2851M().f2820U) {
                                        this.f714h.f0();
                                        z = false;
                                        m2801I.mo2488b(z);
                                        break;
                                    } else {
                                        this.f714h.m664X();
                                        z = true;
                                        m2801I.mo2488b(z);
                                    }
                                case R.string.menu_theme /* 2131427526 */:
                                    browserActivity4 = this.f714h;
                                    str3 = "x:theme";
                                    browserActivity4.b1(str3);
                                    break;
                                case R.string.menu_toolbox /* 2131427527 */:
                                    if (mo810b.startsWith("http")) {
                                        mo711U();
                                        break;
                                    }
                                    browserActivity = this.f714h;
                                    i = R.string.toast_not_support_this_operation;
                                    i2 = 0;
                                    toast = Toast.makeText(browserActivity, i, i2);
                                    toast.show();
                                    break;
                                default:
                                    switch (mo2502p) {
                                        case R.string.pop_menu_auto_fill_copy /* 2131427563 */:
                                            m1887o = this.f716j.m1887o("host");
                                            browserActivity5 = this.f714h;
                                            sb4 = new StringBuilder();
                                            str4 = "nav_call_copy_auto_fill('";
                                            sb4.append(str4);
                                            sb4.append(m1887o);
                                            sb4.append("')");
                                            browserActivity5.m666Z(sb4.toString());
                                            break;
                                        case R.string.pop_menu_auto_fill_del /* 2131427564 */:
                                            td.m3094s().m3101G(6, this.f716j.m1887o("host"));
                                            break;
                                        case R.string.pop_menu_auto_fill_edit /* 2131427565 */:
                                            m1887o = this.f716j.m1887o("host");
                                            browserActivity5 = this.f714h;
                                            sb4 = new StringBuilder();
                                            str4 = "nav_call_edit_auto_fill('";
                                            sb4.append(str4);
                                            sb4.append(m1887o);
                                            sb4.append("')");
                                            browserActivity5.m666Z(sb4.toString());
                                            break;
                                        case R.string.pop_menu_block_res_host /* 2131427566 */:
                                            String m1887o10 = this.f716j.m1887o("url");
                                            String m1887o11 = this.f716j.m1887o("origin_host");
                                            m1887o2 = this.f716j.m1887o("id");
                                            id.d0().m1671z(m1887o10, m1887o11, 0);
                                            browserActivity2 = this.f714h;
                                            sb = new StringBuilder();
                                            sb.append("native_call_update_res_by_id(\"");
                                            sb.append(m1887o2);
                                            sb.append("\",true,0)");
                                            sb2 = sb.toString();
                                            browserActivity2.m666Z(sb2);
                                            break;
                                        case R.string.pop_menu_block_res_host_global /* 2131427567 */:
                                            String m1887o12 = this.f716j.m1887o("url");
                                            String m1887o13 = this.f716j.m1887o("origin_host");
                                            m1887o2 = this.f716j.m1887o("id");
                                            id.d0().m1671z(m1887o12, m1887o13, 2);
                                            browserActivity2 = this.f714h;
                                            sb = new StringBuilder();
                                            sb.append("native_call_update_res_by_id(\"");
                                            sb.append(m1887o2);
                                            sb.append("\",true,0)");
                                            sb2 = sb.toString();
                                            browserActivity2.m666Z(sb2);
                                            break;
                                        case R.string.pop_menu_block_res_url /* 2131427568 */:
                                            String m1887o14 = this.f716j.m1887o("url");
                                            String m1887o15 = this.f716j.m1887o("origin_host");
                                            String m1887o16 = this.f716j.m1887o("id");
                                            id.d0().m1671z(m1887o14, m1887o15, 1);
                                            browserActivity2 = this.f714h;
                                            sb = new StringBuilder();
                                            sb.append("native_call_update_res_by_id(\"");
                                            sb.append(m1887o16);
                                            str = "\",true,1)";
                                            sb.append(str);
                                            sb2 = sb.toString();
                                            browserActivity2.m666Z(sb2);
                                            break;
                                        default:
                                            switch (mo2502p) {
                                                case R.string.pop_menu_dev_tools /* 2131427578 */:
                                                    this.f714h.a1();
                                                    break;
                                                case R.string.pop_menu_dl_copy_url /* 2131427579 */:
                                                    if (m2650p != null) {
                                                        oc.m2530g(this.f714h, m2650p.f2605c);
                                                        browserActivity = this.f714h;
                                                        i = R.string.toast_copy_to_clip_board;
                                                        i2 = 0;
                                                        toast = Toast.makeText(browserActivity, i, i2);
                                                        toast.show();
                                                        break;
                                                    }
                                                    break;
                                                case R.string.pop_menu_dl_open /* 2131427580 */:
                                                    if (m1887o3 != null) {
                                                        pd.m2624s().m2626B(m1887o3);
                                                        break;
                                                    }
                                                    break;
                                                case R.string.pop_menu_dl_re_download /* 2131427581 */:
                                                    if (m1887o3 != null) {
                                                        pd.m2624s().m2629E(m1887o3);
                                                        break;
                                                    }
                                                    break;
                                                case R.string.pop_menu_dl_remove /* 2131427582 */:
                                                    if (m1887o3 != null) {
                                                        pd.m2624s().m2632H(m1887o3);
                                                        break;
                                                    }
                                                    break;
                                                case R.string.pop_menu_dl_share /* 2131427583 */:
                                                    if (m2650p != null) {
                                                        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                                                            oc.m2524a(this.f714h, m2650p.f2609g, m2650p.f2608f);
                                                            break;
                                                        } else {
                                                            oc.m2517O(this.f714h, m2650p.f2604b);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                case R.string.pop_menu_download /* 2131427584 */:
                                                    pd.m2624s().m2642h(this.f716j.m1887o("url"), null, new C0172b(this));
                                                    break;
                                                default:
                                                    switch (mo2502p) {
                                                        case R.string.pop_menu_export_bm /* 2131427586 */:
                                                            cj.m496z().m527u();
                                                            break;
                                                        case R.string.pop_menu_find_in_page /* 2131427587 */:
                                                            this.f714h.k0().m705O();
                                                            break;
                                                        case R.string.pop_menu_gen_qrcode /* 2131427588 */:
                                                            if (o0.m2459a(this.f714h, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                                                this.f714h.o1(this.f714h.getResources().getString(R.string.perm_this_feature));
                                                                break;
                                                            } else {
                                                                if (!oe.m2550g().m2552b(nc.m2298A().m2312O() ? "com.x.addon.qrscan.play" : "com.x.addon.qrscan")) {
                                                                    this.f714h.W0();
                                                                    break;
                                                                } else {
                                                                    Intent intent = new Intent("com.x.addon.qrscan.GEN");
                                                                    intent.addCategory("x.category.addon");
                                                                    intent.putExtra("url", mo810b);
                                                                    this.f714h.startActivityForResult(intent, 69);
                                                                    break;
                                                                }
                                                            }
                                                        case R.string.pop_menu_import_bm /* 2131427589 */:
                                                            this.f714h.F0();
                                                            break;
                                                        case R.string.pop_menu_import_by_tampermonkey /* 2131427590 */:
                                                            lfVar = new DialogC0174d(this.f714h, R.string.str_import_script_hint);
                                                            lfVar.show();
                                                            break;
                                                        case R.string.pop_menu_import_from_greasyfork /* 2131427591 */:
                                                            if (nc.m2298A().m2310M()) {
                                                                browserActivity6 = this.f714h;
                                                                str5 = "https://greasyfork.org/zh-CN/scripts";
                                                                z2 = true;
                                                            } else {
                                                                z2 = true;
                                                                browserActivity6 = this.f714h;
                                                                str5 = "https://greasyfork.org/en/scripts";
                                                            }
                                                            browserActivity6.i1(str5, z2, 0);
                                                            break;
                                                        case R.string.pop_menu_import_script_from_file /* 2131427592 */:
                                                            this.f714h.G0();
                                                            break;
                                                        default:
                                                            switch (mo2502p) {
                                                                case R.string.pop_menu_new_bm /* 2131427594 */:
                                                                    String m1887o17 = this.f716j.m1887o("current_path");
                                                                    wfVar = new wf(this.f714h);
                                                                    wfVar.m3414k(m1887o17);
                                                                    i3 = 0;
                                                                    wfVar.m3415l(i3);
                                                                    break;
                                                                case R.string.pop_menu_new_bm_dir /* 2131427595 */:
                                                                    String m1887o18 = this.f716j.m1887o("current_path");
                                                                    wfVar = new wf(this.f714h);
                                                                    wfVar.m3414k(m1887o18);
                                                                    i3 = 1;
                                                                    wfVar.m3415l(i3);
                                                                    break;
                                                                default:
                                                                    switch (mo2502p) {
                                                                        case R.string.pop_menu_new_script /* 2131427597 */:
                                                                            browserActivity7 = this.f714h;
                                                                            str6 = "x:sf";
                                                                            browserActivity7.f1(str6);
                                                                            break;
                                                                        case R.string.pop_menu_new_script_by_sharing /* 2131427598 */:
                                                                            browserActivity7 = this.f714h;
                                                                            str6 = he.m1471k().m1492t();
                                                                            browserActivity7.f1(str6);
                                                                            break;
                                                                        case R.string.pop_menu_offline_reading /* 2131427599 */:
                                                                            if (!TextUtils.isEmpty(mo810b) && !mo810b.startsWith("x:")) {
                                                                                lfVar = new ag(this.f714h);
                                                                                lfVar.show();
                                                                                break;
                                                                            } else {
                                                                                browserActivity = this.f714h;
                                                                                i = R.string.toast_not_support_add_to_rt;
                                                                                i2 = 0;
                                                                                toast = Toast.makeText(browserActivity, i, i2);
                                                                                toast.show();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            switch (mo2502p) {
                                                                                case R.string.pop_menu_rf_delete /* 2131427606 */:
                                                                                    id.d0().b1(m1887o4);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_import_file /* 2131427607 */:
                                                                                    this.f714h.E0();
                                                                                    break;
                                                                                case R.string.pop_menu_rf_import_shares /* 2131427608 */:
                                                                                    browserActivity7 = this.f714h;
                                                                                    str6 = he.m1471k().m1491s();
                                                                                    browserActivity7.f1(str6);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_import_url /* 2131427609 */:
                                                                                    browserActivity2 = this.f714h;
                                                                                    sb2 = "native_call_show_import_url_dlg()";
                                                                                    browserActivity2.m666Z(sb2);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_off /* 2131427610 */:
                                                                                    id.d0().m1664s(m1887o4, false);
                                                                                    browserActivity2 = this.f714h;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("native_call_active_rule_file('");
                                                                                    sb.append(oc.m2537n(m1887o4));
                                                                                    str = "',false)";
                                                                                    sb.append(str);
                                                                                    sb2 = sb.toString();
                                                                                    browserActivity2.m666Z(sb2);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_on /* 2131427611 */:
                                                                                    id.d0().m1664s(m1887o4, true);
                                                                                    browserActivity2 = this.f714h;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("native_call_active_rule_file('");
                                                                                    sb.append(oc.m2537n(m1887o4));
                                                                                    str = "',true)";
                                                                                    sb.append(str);
                                                                                    sb2 = sb.toString();
                                                                                    browserActivity2.m666Z(sb2);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_reload /* 2131427612 */:
                                                                                    id.d0().X0(m1887o4);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_share /* 2131427613 */:
                                                                                    id.d0().f1(m1887o4);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_share_source /* 2131427614 */:
                                                                                    if (!cj.m496z().m501E()) {
                                                                                        dialogC0173c = new DialogC0173c(this.f714h);
                                                                                        str8 = this.f714h.getString(R.string.dlg_need_login);
                                                                                        browserActivity9 = this.f714h;
                                                                                        i4 = R.string.dlg_need_login_text;
                                                                                        dialogC0173c.m2364d(str8, browserActivity9.getString(i4));
                                                                                        break;
                                                                                    } else {
                                                                                        new gg(this.f714h).m1355c(m1887o4);
                                                                                        break;
                                                                                    }
                                                                                case R.string.pop_menu_rf_update /* 2131427615 */:
                                                                                    id.d0().m1(m1887o4);
                                                                                    break;
                                                                                case R.string.pop_menu_rf_view /* 2131427616 */:
                                                                                    id.d0().S0(m1887o4);
                                                                                    break;
                                                                                case R.string.pop_menu_scan_qrcode /* 2131427617 */:
                                                                                    oe.m2550g().m2563n();
                                                                                    break;
                                                                                case R.string.pop_menu_script_del /* 2131427618 */:
                                                                                    m1887o = oc.m2537n(m1887o5);
                                                                                    ch.m419X().s0(m1887o5);
                                                                                    browserActivity5 = this.f714h;
                                                                                    sb4 = new StringBuilder();
                                                                                    str4 = "deleteUserScriptItem('";
                                                                                    sb4.append(str4);
                                                                                    sb4.append(m1887o);
                                                                                    sb4.append("')");
                                                                                    browserActivity5.m666Z(sb4.toString());
                                                                                    break;
                                                                                case R.string.pop_menu_script_edit /* 2131427619 */:
                                                                                    browserActivity7 = this.f714h;
                                                                                    str6 = "x:sf?script_id=" + m1887o5;
                                                                                    browserActivity7.f1(str6);
                                                                                    break;
                                                                                case R.string.pop_menu_script_off /* 2131427620 */:
                                                                                    ch.m419X().m467w(m1887o5, false);
                                                                                    String m2537n = oc.m2537n(m1887o5);
                                                                                    browserActivity8 = this.f714h;
                                                                                    sb5 = new StringBuilder();
                                                                                    sb5.append("updateScriptStatus('");
                                                                                    sb5.append(m2537n);
                                                                                    str7 = "',0)";
                                                                                    sb5.append(str7);
                                                                                    browserActivity8.m666Z(sb5.toString());
                                                                                    break;
                                                                                case R.string.pop_menu_script_on /* 2131427621 */:
                                                                                    ch.m419X().m467w(m1887o5, true);
                                                                                    String m2537n2 = oc.m2537n(m1887o5);
                                                                                    browserActivity8 = this.f714h;
                                                                                    sb5 = new StringBuilder();
                                                                                    sb5.append("updateScriptStatus('");
                                                                                    sb5.append(m2537n2);
                                                                                    str7 = "',1)";
                                                                                    sb5.append(str7);
                                                                                    browserActivity8.m666Z(sb5.toString());
                                                                                    break;
                                                                                case R.string.pop_menu_script_review /* 2131427622 */:
                                                                                    i0(m1887o6, m1887o5);
                                                                                    break;
                                                                                case R.string.pop_menu_script_share /* 2131427623 */:
                                                                                    if (!cj.m496z().m501E()) {
                                                                                        dialogC0173c = new DialogC0185o(this.f714h);
                                                                                        str8 = this.f714h.getString(R.string.dlg_need_login);
                                                                                        browserActivity9 = this.f714h;
                                                                                        i4 = R.string.dlg_need_login_text;
                                                                                        dialogC0173c.m2364d(str8, browserActivity9.getString(i4));
                                                                                        break;
                                                                                    } else {
                                                                                        dialogC0173c = new DialogC0171a(this.f714h, m1887o5);
                                                                                        str8 = this.f714h.getString(R.string.str_share_sc_dlg_title);
                                                                                        browserActivity9 = this.f714h;
                                                                                        i4 = R.string.str_share_sc_dlg_message;
                                                                                        dialogC0173c.m2364d(str8, browserActivity9.getString(i4));
                                                                                    }
                                                                                case R.string.pop_menu_script_share_to_friend /* 2131427624 */:
                                                                                    if (!TextUtils.isEmpty(m1887o6) && m1887o6.startsWith("http") && m1887o6.indexOf("fetch_share_script") < 0) {
                                                                                        oc.m2520R(this.f714h, BrowserActivity.M0().getString(R.string.share_script_title) + "[" + ch.m419X().m443T(m1887o5) + "]", m1887o6, "", "");
                                                                                        break;
                                                                                    } else {
                                                                                        ch.m419X().o0(m1887o5, true);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case R.string.pop_menu_script_update /* 2131427625 */:
                                                                                    if (!TextUtils.isEmpty(m1887o6) && m1887o6.indexOf("fetch_share_script") < 0) {
                                                                                        if (!sc.m2999p(m1887o6)) {
                                                                                            browserActivity = this.f714h;
                                                                                            i = R.string.toast_invalid_url;
                                                                                            i2 = 0;
                                                                                            toast = Toast.makeText(browserActivity, i, i2);
                                                                                            toast.show();
                                                                                            break;
                                                                                        } else {
                                                                                            ch.m419X().m430G(m1887o6);
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        ch.m419X().m429F(m1887o5);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    switch (mo2502p) {
                                                                                        case R.string.pop_menu_site_conf /* 2131427629 */:
                                                                                            this.f714h.e1();
                                                                                            break;
                                                                                        case R.string.pop_menu_sniff_res /* 2131427630 */:
                                                                                            String host2 = Uri.parse(mo810b).getHost();
                                                                                            if (TextUtils.isEmpty(mo810b) || mo810b.startsWith("x:")) {
                                                                                                i2 = 0;
                                                                                                browserActivity = this.f714h;
                                                                                                i = R.string.toast_not_support_this_operation;
                                                                                                toast = Toast.makeText(browserActivity, i, i2);
                                                                                                toast.show();
                                                                                                break;
                                                                                            } else if (nc.m2298A().m2312O() || !wd.m3379k().m3388l(host2)) {
                                                                                                this.f714h.m657Q();
                                                                                                break;
                                                                                            } else {
                                                                                                browserActivity = this.f714h;
                                                                                                i = R.string.toast_not_support_media_sniffing;
                                                                                                i2 = 0;
                                                                                                toast = Toast.makeText(browserActivity, i, i2);
                                                                                                toast.show();
                                                                                            }
                                                                                            break;
                                                                                        case R.string.pop_menu_swith_to_page /* 2131427631 */:
                                                                                            this.f714h.r0().postDelayed(new RunnableC0184n(), 200L);
                                                                                            break;
                                                                                        case R.string.pop_menu_translate /* 2131427632 */:
                                                                                            if (nc.m2298A().m2310M()) {
                                                                                                ae.m66m().m83t();
                                                                                            }
                                                                                            browserActivity2 = this.f714h;
                                                                                            sb2 = "inject_google_trans_widget()";
                                                                                            browserActivity2.m666Z(sb2);
                                                                                            break;
                                                                                        case R.string.pop_menu_view_res /* 2131427633 */:
                                                                                            if (!TextUtils.isEmpty(mo810b) && !mo810b.startsWith("x:")) {
                                                                                                String host3 = Uri.parse(mo810b).getHost();
                                                                                                this.f714h.m666Z("native_call_add_tag_to_resource()");
                                                                                                this.f714h.i1("x:res?host=" + host3 + "&type=all", true, 32);
                                                                                                break;
                                                                                            }
                                                                                            browserActivity = this.f714h;
                                                                                            i = R.string.toast_not_support_this_operation;
                                                                                            i2 = 0;
                                                                                            toast = Toast.makeText(browserActivity, i, i2);
                                                                                            toast.show();
                                                                                            break;
                                                                                        case R.string.pop_menu_view_source /* 2131427634 */:
                                                                                            this.f714h.i1("view-source:" + mo810b, true, 0);
                                                                                            break;
                                                                                        default:
                                                                                            String str9 = (String) obVar.mo2497k();
                                                                                            if (!str9.equals("user-script-callback")) {
                                                                                                ch.m419X().m428E(str9);
                                                                                                break;
                                                                                            } else {
                                                                                                ch.m419X().m469y(obVar.mo2502p());
                                                                                                break;
                                                                                            }
                                                                                    }
                                                                            }
                                                                            break;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                            break;
                    }
                    break;
            }
        }
        hb.m1460g().mo1463c("menu_item_click", "menu_item_title", obVar.mo2487a().toString());
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: E */
    public void mo695E(Bundle bundle) {
        m698H(R.layout.main_frame);
        this.f617e = new vh(this.f714h);
        this.f618f = new bh(this.f714h);
        g0();
        m0();
        f0();
        k0();
        l0();
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: I */
    public void mo699I() {
        je jeVar = this.f716j;
        if (jeVar == null) {
            l0();
        } else {
            jeVar.mo1884k();
        }
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_new_script), R.string.pop_menu_new_script);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_new_script_by_sharing), R.string.pop_menu_new_script_by_sharing);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_import_by_tampermonkey), R.string.pop_menu_import_by_tampermonkey);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_import_script_from_file), R.string.pop_menu_import_script_from_file);
        if (nc.m2298A().m2312O()) {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_import_from_greasyfork), R.string.pop_menu_import_from_greasyfork);
        }
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: K */
    public void mo701K(String str) {
        je jeVar = this.f716j;
        if (jeVar == null) {
            l0();
        } else {
            jeVar.mo1884k();
        }
        this.f716j.m1894y("host", str);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_auto_fill_edit), R.string.pop_menu_auto_fill_edit);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_auto_fill_del), R.string.pop_menu_auto_fill_del);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_auto_fill_copy), R.string.pop_menu_auto_fill_copy);
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: L */
    public boolean mo702L() {
        ld m2075p = this.f714h.l0().m2075p();
        if (!(m2075p instanceof WebViewBrowserController)) {
            return false;
        }
        WebViewBrowserController webViewBrowserController = (WebViewBrowserController) m2075p;
        WebBackForwardList copyBackForwardList = webViewBrowserController.z0().copyBackForwardList();
        if (copyBackForwardList.getSize() == 0) {
            return false;
        }
        new jd(this.f714h, new C0183m(webViewBrowserController), copyBackForwardList, (int) this.f714h.getResources().getDimension(R.dimen.ctx_menu_width), -2).mo1875E(((int) this.f714h.getResources().getDimension(R.dimen.back_list_menu_margin_x)) + 0, this.f714h.findViewById(R.id.bottom_content).getHeight() + ((int) this.f714h.getResources().getDimension(R.dimen.back_list_menu_margin_y)), 83, false);
        return true;
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: M */
    public void mo703M(String str) {
        je jeVar = this.f716j;
        if (jeVar == null) {
            l0();
        } else {
            jeVar.mo1884k();
        }
        this.f716j.m1894y("current_path", str);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_new_bm), R.string.pop_menu_new_bm);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_new_bm_dir), R.string.pop_menu_new_bm_dir);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_import_bm), R.string.pop_menu_import_bm);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_export_bm), R.string.pop_menu_export_bm);
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: N */
    public void mo704N(String str) {
        je jeVar = this.f716j;
        if (jeVar == null) {
            l0();
        } else {
            jeVar.mo1884k();
        }
        this.f716j.m1894y("download_id", str);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_dl_open), R.string.pop_menu_dl_open);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_dl_re_download), R.string.pop_menu_dl_re_download);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_dl_remove), R.string.pop_menu_dl_remove);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_dl_copy_url), R.string.pop_menu_dl_copy_url);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_dl_share), R.string.pop_menu_dl_share);
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: P */
    public void mo706P() {
        mo707Q(null, -1, -1);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: Q */
    public void mo707Q(FrameLayout frameLayout, int i, int i2) {
        boolean z;
        int dimension = (int) this.f714h.getResources().getDimension(R.dimen.ctx_menu_width);
        if (frameLayout == null) {
            this.f716j = new je((FrameLayout) this.f714h.findViewById(R.id.main_root), this, dimension, -2);
            z = false;
        } else {
            this.f716j = new je(frameLayout, this, dimension, -2);
            z = true;
        }
        if (i == -1) {
            i = this.f714h.v0().f652C;
        }
        if (i2 == -1) {
            i2 = this.f714h.v0().f653D;
        }
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_add_to_quick_access), R.string.pop_menu_add_to_quick_access);
        this.f716j.m1877d(this.f714h.getString(R.string.context_menu_send_to_destop), R.string.context_menu_send_to_destop);
        if (!z) {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_swith_to_page), R.string.pop_menu_swith_to_page);
        }
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_share), R.string.pop_menu_share);
        this.f716j.m1877d(this.f714h.getString(R.string.des_btn_back), R.string.des_btn_back);
        this.f716j.m1877d(this.f714h.getString(R.string.menu_refresh), R.string.menu_refresh);
        this.f716j.mo1874C(i, i2, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: R */
    public void mo708R() {
        je jeVar = this.f716j;
        if (jeVar == null) {
            l0();
        } else {
            jeVar.mo1884k();
        }
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_import_file), R.string.pop_menu_rf_import_file);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_import_url), R.string.pop_menu_rf_import_url);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_import_shares), R.string.pop_menu_rf_import_shares);
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: S */
    public void mo709S() {
        qd qdVar = this.f715i;
        if (qdVar != null && qdVar.m1892v()) {
            this.f715i.m1891u();
            return;
        }
        j0();
        this.f714h.v0().m783r();
        oc.m2510H();
        this.f715i.mo1874C(0, 0, 83);
        oc.m2509G();
        ImageButton imageButton = (ImageButton) this.f714h.findViewById(R.id.menu_bottom_setting);
        if (imageButton != null) {
            imageButton.setOnClickListener(new ViewOnClickListenerC0180j());
        }
        ImageButton imageButton2 = (ImageButton) this.f714h.findViewById(R.id.menu_bottom_close_menu);
        if (imageButton2 != null) {
            imageButton2.setOnClickListener(new ViewOnClickListenerC0181k());
        }
        ImageButton imageButton3 = (ImageButton) this.f714h.findViewById(R.id.menu_bottom_exit);
        if (imageButton3 != null) {
            imageButton3.setOnClickListener(new ViewOnClickListenerC0182l());
        }
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: T */
    public void mo710T() {
        a0();
        if (this.f717k.m1892v()) {
            this.f717k.m1891u();
            return;
        }
        int height = this.f714h.findViewById(R.id.bottom_content).getHeight();
        zh.m3761K().m3764A().mo1508k(this.f717k.m1890s());
        this.f717k.mo1875E(0, height, 83, true);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: U */
    public void mo711U() {
        l0();
        Iterator<xd.C0710b> it = xd.m3515i().m3526l("tool_menu").iterator();
        while (it.hasNext()) {
            xd.C0710b next = it.next();
            if (next.f3502f) {
                ob m1879f = this.f716j.m1879f(next.f3498b, next.f3499c, next.f3500d, next.f3501e);
                if (next.f3500d == R.string.pop_menu_add_bookmark) {
                    o0(m1879f);
                }
            }
        }
        if (oe.m2550g().m2552b("com.x.addon.wechatshare")) {
            this.f716j.m1879f(this.f714h.getResources().getString(R.string.addon_wechat_share_host_title), this.f714h.getResources().getDrawable(R.drawable.ic_context_wechat), R.string.addon_wechat_share_host_title, Integer.MAX_VALUE);
        }
        ch.m419X().b0(this.f716j, "ep.menu.tool");
        int dimension = (int) this.f714h.getResources().getDimension(R.dimen.pop_menu_left_margin);
        int dimension2 = (int) this.f714h.getResources().getDimension(R.dimen.pop_menu_top_margin);
        int width = (m730x().getWindow().getDecorView().getWidth() - ((int) this.f714h.getResources().getDimension(R.dimen.ctx_menu_width))) - dimension;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f716j.mo1874C(width, dimension2, 51);
        } else {
            this.f716j.mo1875E(width, dimension2, 51, true);
        }
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: V */
    public void mo712V(String str, String str2, String str3, String str4) {
        je jeVar;
        BrowserActivity browserActivity;
        int i;
        je jeVar2 = this.f716j;
        if (jeVar2 == null) {
            l0();
        } else {
            jeVar2.mo1884k();
        }
        this.f716j.m1894y("url", str);
        this.f716j.m1894y("id", str2);
        this.f716j.m1894y("origin_host", str3);
        this.f716j.m1894y("source", "resource");
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_copy_url), R.string.pop_menu_copy_url);
        if (str4.equals("media")) {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_download), R.string.pop_menu_download);
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_play), R.string.pop_menu_play);
        }
        if (id.d0().p0(str3, str, 0) || id.d0().p0(str3, str, 1) || id.d0().p0(str3, str, 2)) {
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i = R.string.pop_menu_allow_res_url;
        } else {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_block_res_url), R.string.pop_menu_block_res_url);
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_block_res_host), R.string.pop_menu_block_res_host);
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i = R.string.pop_menu_block_res_host_global;
        }
        jeVar.m1877d(browserActivity.getString(i), i);
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: W */
    public void mo713W(String str) {
        je jeVar;
        BrowserActivity browserActivity;
        int i;
        je jeVar2 = this.f716j;
        if (jeVar2 == null) {
            l0();
        } else {
            jeVar2.mo1884k();
        }
        if (str.startsWith("abp:subscribe")) {
            str = str.replace("&title", "&amp;title");
        }
        this.f716j.m1894y("rule_source", str);
        id.C0387j i0 = id.d0().i0(str);
        if (i0 == null) {
            return;
        }
        if (i0.f1775g) {
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i = R.string.pop_menu_rf_off;
        } else {
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i = R.string.pop_menu_rf_on;
        }
        jeVar.m1877d(browserActivity.getString(i), i);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_delete), R.string.pop_menu_rf_delete);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_reload), R.string.pop_menu_rf_reload);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_view), R.string.pop_menu_rf_view);
        if (i0.f1777i != null && str.startsWith("http")) {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_share_source), R.string.pop_menu_rf_share_source);
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_rf_update), R.string.pop_menu_rf_update);
        }
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: X */
    public void mo714X(String str, int i) {
        je jeVar;
        BrowserActivity browserActivity;
        int i2;
        je jeVar2 = this.f716j;
        if (jeVar2 == null) {
            l0();
        } else {
            jeVar2.mo1884k();
        }
        this.f716j.m1894y("script_id", str);
        if (ch.m419X().u0(str) == 1) {
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i2 = R.string.pop_menu_script_off;
        } else {
            jeVar = this.f716j;
            browserActivity = this.f714h;
            i2 = R.string.pop_menu_script_on;
        }
        jeVar.m1877d(browserActivity.getString(i2), i2);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_edit), R.string.pop_menu_script_edit);
        this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_del), R.string.pop_menu_script_del);
        if (ch.m419X().u0(str) == 1) {
            if (!cj.m496z().m501E()) {
                nc.m2298A().m2310M();
            }
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_share), R.string.pop_menu_script_share);
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_share_to_friend), R.string.pop_menu_script_share_to_friend);
        }
        String m442S = ch.m419X().m442S(str);
        this.f716j.m1894y("script_source_url", m442S);
        if (!TextUtils.isEmpty(m442S)) {
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_review), R.string.pop_menu_script_review);
            this.f716j.m1877d(this.f714h.getString(R.string.pop_menu_script_update), R.string.pop_menu_script_update);
        }
        this.f716j.mo1874C(this.f714h.v0().f652C, this.f714h.v0().f653D, 51);
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: a */
    public void mo737a(ld ldVar, String str, boolean z) {
        if (z) {
            if (!this.f617e.m3331P(ldVar.mo810b()) || TextUtils.isEmpty(this.f619g)) {
                this.f617e.m3340Z(ldVar.mo809a());
            }
        }
        a0();
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    public void a0() {
        this.f717k.mo1884k();
        int m2080u = this.f714h.l0().m2080u();
        ((IndicatorImageButton) this.f714h.findViewById(R.id.toolbar_btn_muti_window)).setIndicatorText(m2080u + "");
        int m2078s = this.f714h.l0().m2078s();
        int i = 0;
        while (i < m2080u) {
            String m2082w = this.f714h.l0().m2082w(i);
            ld m2076q = this.f714h.l0().m2076q(i);
            if (m2076q == null) {
                break;
            }
            boolean z = i == m2078s;
            Drawable mo826y = m2076q.mo826y(1);
            if (mo826y == null) {
                mo826y = zh.m3761K().m3773J(R.drawable.ic_fav_default, 1);
            }
            this.f717k.m3600J(mo826y, m2076q.mo809a(), m2082w, z);
            i++;
        }
        this.f717k.m3604N();
        q0();
    }

    @Override // p000.pb
    /* renamed from: d */
    public void mo793d(String str) {
        if (this.f714h.l0().m2077r().m2099n().equals(str)) {
            return;
        }
        this.f714h.l0().m2062L(str);
        a0();
        c0();
        this.f614b.setVisibility(4);
        zd.m3742o().m3744j();
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    public void d0() {
    }

    @Override // p000.pb
    /* renamed from: e */
    public void mo794e(String str) {
        mo728v(str);
    }

    public final void e0() {
        ld m2075p = this.f714h.l0().m2075p();
        if (m2075p != null) {
            String mo809a = m2075p.mo809a();
            String mo810b = m2075p.mo810b();
            if (mo810b.indexOf("baidu.com") > 0) {
                mo810b.indexOf("from=");
            }
            new wf(this.f714h).m3417n(mo809a, mo810b);
        }
    }

    public final void f0() {
    }

    @Override // p000.pb
    /* renamed from: g */
    public void mo795g() {
        this.f714h.v0().b0(null);
        this.f714h.i1(rd.m2851M().m2873L(), true, 8);
        c0();
        this.f714h.r0().postDelayed(new RunnableC0176f(), 500L);
    }

    public final void g0() {
        ImageButton imageButton = (ImageButton) this.f714h.findViewById(R.id.toolbar_btn_forward);
        imageButton.setOnClickListener(this);
        imageButton.setOnLongClickListener(this);
        ImageButton imageButton2 = (ImageButton) this.f714h.findViewById(R.id.toolbar_btn_back);
        imageButton2.setOnClickListener(this);
        imageButton2.setLongClickable(true);
        imageButton2.setOnLongClickListener(this);
        ImageButton imageButton3 = (ImageButton) this.f714h.findViewById(R.id.toolbar_btn_home);
        imageButton3.setOnClickListener(this);
        imageButton3.setLongClickable(true);
        imageButton3.setOnLongClickListener(this);
        ImageButton imageButton4 = (ImageButton) this.f714h.findViewById(R.id.toolbar_btn_muti_window);
        imageButton4.setOnClickListener(this);
        imageButton4.setLongClickable(true);
        imageButton4.setOnLongClickListener(this);
        ImageButton imageButton5 = (ImageButton) this.f714h.findViewById(R.id.toolbar_btn_menu);
        imageButton5.setOnClickListener(this);
        imageButton5.setLongClickable(true);
        imageButton5.setOnLongClickListener(this);
        ImageView imageView = (ImageView) this.f714h.findViewById(R.id.search_ctrl_btn);
        if (imageView != null) {
            imageView.setLongClickable(true);
            imageView.setOnLongClickListener(this);
        }
    }

    public void h0() {
        this.f714h.v0().b0(new C0178h());
    }

    public final void i0(String str, String str2) {
        if (str.indexOf("xbext.com") >= 0) {
            str = he.m1471k().m1492t() + "&filter=forward&resource_id=" + str2;
        } else if (str.indexOf("greasyfork.org") >= 0) {
            str = str.substring(0, str.indexOf("/code")) + "/feedback";
        }
        this.f714h.i1(str, true, 0);
    }

    public final void j0() {
        ob m1879f;
        boolean z;
        qd qdVar = new qd((FrameLayout) this.f714h.findViewById(R.id.main_root), this, -1, -2);
        this.f715i = qdVar;
        View findViewById = qdVar.m1890s().findViewById(R.id.user_center);
        if (findViewById != null) {
            if (cj.m496z().m501E()) {
                ImageView imageView = (ImageView) findViewById.findViewById(R.id.avatar);
                Drawable m530x = cj.m496z().m530x();
                if (m530x != null) {
                    imageView.setImageDrawable(m530x);
                }
            }
            findViewById.setOnClickListener(new ViewOnClickListenerC0177g());
        }
        Iterator<xd.C0710b> it = xd.m3515i().m3526l("main_menu").iterator();
        while (it.hasNext()) {
            xd.C0710b next = it.next();
            if (next.f3502f) {
                int i = next.f3500d;
                if (i == R.string.menu_night_mode) {
                    m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                    z = rd.m2851M().f2841p;
                } else if (i == R.string.menu_no_pic) {
                    p0(this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e));
                } else if (i == R.string.menu_new_bookmark) {
                    o0(this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e));
                } else if (i == R.string.menu_pc_mode) {
                    m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                    z = rd.m2851M().f2843r;
                } else {
                    if (i == R.string.menu_ad_block) {
                        String str = next.f3498b;
                        if (rd.m2851M().f2836k) {
                            str = this.f714h.getString(R.string.menu_strong_ad_block);
                        }
                        ob m1879f2 = this.f715i.m1879f(str, next.f3499c, next.f3500d, next.f3501e);
                        m1879f2.mo2488b(rd.m2851M().f2834i);
                        m1879f2.mo2490d(true);
                    } else if (i == R.string.menu_super_visable) {
                        m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                        z = rd.m2851M().f2820U;
                    } else if (i == R.string.menu_full_screen) {
                        this.f715i.m1879f(next.f3498b, next.f3499c, next.f3500d, next.f3501e).mo2488b(rd.m2851M().m2866E() == 8193);
                    } else if (i == R.string.menu_private_mode) {
                        m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                        z = rd.m2851M().f2844s;
                    } else if (i == R.string.menu_instant_tran) {
                        m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                        z = rd.m2851M().f2838m;
                    } else if (i == R.string.web_str_setting_disable_js) {
                        m1879f = this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                        z = !rd.m2851M().g0;
                    } else {
                        this.f715i.m1879f(next.f3498b, next.f3499c, i, next.f3501e);
                    }
                }
                m1879f.mo2488b(z);
            }
        }
        ch.m419X().b0(this.f715i, "ep.menu.main");
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: k */
    public void mo738k(ld ldVar, int i, String str, String str2) {
    }

    public final void k0() {
        this.f717k = new yd((FrameLayout) this.f714h.findViewById(R.id.main_root), this);
    }

    @Override // p000.pb
    /* renamed from: l */
    public void mo796l() {
        m726t();
    }

    public final void l0() {
        this.f716j = new je((FrameLayout) this.f714h.findViewById(R.id.main_root), this, (int) this.f714h.getResources().getDimension(R.dimen.ctx_menu_width), -2);
    }

    @Override // p000.pb
    /* renamed from: m */
    public void mo797m() {
        m724r();
    }

    public final void m0() {
        zh.m3761K().c0(new fi(this.f714h));
        zh.m3761K().c0(new bi(this.f714h));
        zh.m3761K().c0(new ai(this.f714h));
        zh.m3761K().c0(new ii(this.f714h));
        zh.m3761K().c0(new ci(this.f714h));
        zh.m3761K().c0(new di(this.f714h));
        zh.m3761K().c0(new ei(this.f714h));
        zh.m3761K().c0(new ji(this.f714h));
        zh.m3761K().c0(new yh(this.f714h));
        zh.m3761K().c0(new gi(this.f714h));
        String m2879T = rd.m2851M().m2879T("browser_theme", zh.m3761K().m3768E());
        int i = this.f714h.getResources().getConfiguration().uiMode & 48;
        if (rd.m2851M().k0()) {
            zh.m3761K().d0(m2879T);
            hi m3774L = zh.m3761K().m3774L("good_for_eye");
            if (m3774L == null || !(m3774L instanceof gi)) {
                return;
            }
            ((gi) m3774L).m1358P(rd.m2851M().D0);
            zh.m3761K().m3791e("good_for_eye");
            return;
        }
        if (!rd.m2851M().f2842q) {
            if (rd.m2851M().f2841p) {
                zh.m3761K().d0(m2879T);
                zh.m3761K().m3791e("night");
                return;
            } else {
                zh.m3761K().d0(m2879T);
                zh.m3761K().m3791e(m2879T);
                return;
            }
        }
        if (i != 32) {
            zh.m3761K().m3791e(m2879T);
            rd.m2851M().f2841p = false;
        } else {
            zh.m3761K().m3791e(m2879T);
            zh.m3761K().m3791e("night");
            rd.m2851M().f2841p = true;
            this.f714h.V0();
        }
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: n */
    public void mo739n(ld ldVar, Bitmap bitmap, boolean z) {
        if (bitmap == null || bitmap.getHeight() <= 0) {
            return;
        }
        Drawable bitmapDrawable = new BitmapDrawable(this.f714h.getResources(), bitmap);
        String mo810b = ldVar.mo810b();
        if (mo810b != null && (mo810b.indexOf("so.com") >= 0 || mo810b.indexOf("sogou.com") >= 0 || mo810b.indexOf("search.yahoo.com") >= 0 || mo810b.indexOf("m.sm.cn") >= 0 || mo810b.indexOf("so.toutiao.com") >= 0)) {
            bitmapDrawable = this.f714h.getResources().getDrawable(R.drawable.ic_search);
        }
        ldVar.mo822t(bitmapDrawable);
        if (!z && !rd.m2851M().f2844s && ldVar.mo817l() != 8) {
            this.f617e.m3338X(bitmapDrawable);
        }
        a0();
        this.f714h.r0().postDelayed(new RunnableC0179i(this, ldVar, bitmap), 200L);
    }

    public final void n0() {
        Intent intent;
        Intent intent2;
        String m2879T = rd.m2851M().m2879T("default_downloader", "com.x.browser.downloader");
        char c = 0;
        try {
            if (m2879T.equals("com.dv.adm.pay")) {
                Intent intent3 = new Intent("android.intent.action.MAIN");
                intent3.setClassName("com.dv.adm.pay", "com.dv.adm.pay.Main");
                try {
                    this.f714h.startActivity(intent3);
                    return;
                } catch (Exception unused) {
                    c = 1;
                }
            } else {
                if (!m2879T.equals("com.dv.adm")) {
                    if (m2879T.equals("idm.internet.download.manager.plus")) {
                        intent2 = new Intent("android.intent.action.MAIN");
                        intent2.setClassName("idm.internet.download.manager.plus", "idm.internet.download.manager.MainActivity");
                    } else if (m2879T.equals("idm.internet.download.manager")) {
                        Intent intent4 = new Intent("android.intent.action.MAIN");
                        intent4.setClassName("idm.internet.download.manager", "idm.internet.download.manager.MainActivity");
                        this.f714h.startActivity(intent4);
                        return;
                    } else {
                        if (!m2879T.equals("com.android.providers.downloads")) {
                            this.f714h.b1("x:dl");
                            return;
                        }
                        intent2 = new Intent("android.intent.action.VIEW_DOWNLOADS");
                    }
                    this.f714h.startActivity(intent2);
                    return;
                }
                try {
                    Intent intent5 = new Intent("android.intent.action.MAIN");
                    intent5.setClassName("com.dv.adm", "com.dv.adm.Main");
                    this.f714h.startActivity(intent5);
                    return;
                } catch (Exception unused2) {
                    c = 2;
                }
            }
        } catch (Exception unused3) {
        }
        if (c != 1) {
            if (c == 2) {
                intent = new Intent("android.intent.action.MAIN");
                intent.setClassName("com.dv.adm", "com.dv.get.Main");
            }
            this.f714h.b1("x:dl");
        }
        intent = new Intent("android.intent.action.MAIN");
        intent.setClassName("com.dv.adm.pay", "com.dv.get.Main");
        this.f714h.startActivity(intent);
        this.f714h.b1("x:dl");
    }

    public final void o0(ob obVar) {
        if (this.f714h.N0(this.f714h.o0())) {
            obVar.mo2488b(true);
            obVar.mo2491e(this.f714h.getString(R.string.menu_bookmarked));
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        String str;
        rd m2851M;
        String str2;
        switch (view.getId()) {
            case R.id.search_ctrl_btn /* 2131165403 */:
                str = "copy_url";
                return mo729w(str);
            case R.id.toolbar_btn_back /* 2131165455 */:
                if (!mo729w(rd.m2851M().m2872K("long_press_back_btn"))) {
                    mo702L();
                }
                return true;
            case R.id.toolbar_btn_forward /* 2131165457 */:
                m2851M = rd.m2851M();
                str2 = "long_press_forward_btn";
                str = m2851M.m2872K(str2);
                return mo729w(str);
            case R.id.toolbar_btn_home /* 2131165458 */:
                m2851M = rd.m2851M();
                str2 = "long_press_home";
                str = m2851M.m2872K(str2);
                return mo729w(str);
            case R.id.toolbar_btn_menu /* 2131165460 */:
                m2851M = rd.m2851M();
                str2 = "long_press_menu";
                str = m2851M.m2872K(str2);
                return mo729w(str);
            case R.id.toolbar_btn_muti_window /* 2131165461 */:
                m2851M = rd.m2851M();
                str2 = "long_press_multi_tab";
                str = m2851M.m2872K(str2);
                return mo729w(str);
            default:
                return true;
        }
    }

    public final void p0(ob obVar) {
        boolean z = true;
        obVar.mo2490d(true);
        int m2878S = rd.m2851M().m2878S("save_traffic_strategy", 0);
        String string = this.f714h.getString(R.string.menu_no_pic);
        if (m2878S != 0) {
            if (m2878S == 1) {
                obVar.mo2491e(string);
            } else if (m2878S == 2) {
                obVar.mo2491e(this.f714h.getString(R.string.menu_smart_no_pic));
            }
            obVar.mo2488b(z);
        }
        obVar.mo2491e(string);
        z = false;
        obVar.mo2488b(z);
    }

    public final void q0() {
        ld m2075p = this.f714h.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((WebViewBrowserController) m2075p).X0();
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: v */
    public void mo728v(String str) {
        try {
            this.f717k.m3603M(this.f714h.l0().m2077r().m2099n());
            this.f717k.m3602L(str);
            this.f714h.l0().m2057G(str);
            if (this.f714h.l0().m2080u() == 0) {
                this.f717k.m1891u();
                this.f714h.f1(rd.m2851M().m2873L());
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.f714h.m680z();
            this.f714h.M1();
            throw th;
        }
        this.f714h.m680z();
        this.f714h.M1();
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: w */
    public boolean mo729w(String str) {
        if (this.f714h.n0() != 0) {
            return false;
        }
        ld m2075p = this.f714h.l0().m2075p();
        if (str.equals("go_to_top")) {
            if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
                ((WebViewBrowserController) m2075p).z0().pageUp(true);
                return true;
            }
        } else if (str.equals("go_to_bottom")) {
            if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
                ((WebViewBrowserController) m2075p).z0().pageDown(true);
                return true;
            }
        } else {
            if (str.equals("refresh")) {
                m2075p.mo813g();
                return true;
            }
            if (str.equals("search")) {
                h0();
                return true;
            }
            if (str.equals("new_tab")) {
                mo797m();
                return true;
            }
            if (str.equals("remove_tabs")) {
                m726t();
                return true;
            }
            if (str.equals("close_tab")) {
                this.f714h.k0().mo723o();
                return true;
            }
            if (str.equals("revert_tab")) {
                this.f714h.r1();
                return true;
            }
            if (str.equals("next_tab")) {
                this.f714h.l0().m2053C();
                return true;
            }
            if (str.equals("previous_tab")) {
                this.f714h.l0().m2054D();
                return true;
            }
            if (str.equals("add_to_bm")) {
                e0();
            } else {
                if (str.equals("copy_url")) {
                    oc.m2530g(this.f714h, m2075p.mo810b());
                    Toast.makeText(this.f714h, R.string.toast_copy_to_clip_board, 0).show();
                    return true;
                }
                if (str.equals("toggle_fullscreen")) {
                    this.f714h.I1();
                    return true;
                }
                if (str.equals("open_bookmark")) {
                    String m2879T = rd.m2851M().m2879T("bm_order", "default");
                    this.f714h.b1("x:bm?sort=" + m2879T);
                    return true;
                }
                if (str.equals("open_history")) {
                    this.f714h.b1("x:history");
                    return true;
                }
                if (str.equals("switch_search_engine")) {
                    new kf(this.f714h).show();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: y */
    public kd mo731y() {
        return this.f716j;
    }
}

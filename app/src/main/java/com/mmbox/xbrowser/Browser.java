package com.mmbox.xbrowser;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import p000.ae;
import p000.aj;
import p000.bj;
import p000.cj;
import p000.dc;
import p000.dj;
import p000.ee;
import p000.hb;
import p000.he;
import p000.ib;
import p000.kc;
import p000.lg;
import p000.mg;
import p000.mi;
import p000.oc;
import p000.oi;
import p000.pc;
import p000.pi;
import p000.qg;
import p000.rd;
import p000.rg;
import p000.sg;
import p000.si;
import p000.ti;
import p000.ug;
import p000.ui;
import p000.wg;
import p000.wi;
import p000.xg;
import p000.xi;
import p000.yg;
import p000.zi;

/* loaded from: classes.dex */
public class Browser extends Application {

    /* renamed from: a */
    public static Browser f530a;

    /* renamed from: a */
    public static Context m621a() {
        return f530a;
    }

    /* renamed from: b */
    public final void m622b() {
    }

    /* renamed from: c */
    public final void m623c() {
        hb.m1460g().m1468i(new ib(this));
    }

    /* renamed from: d */
    public final void m624d() {
        dc.m953e().m958f(this);
        wg wgVar = new wg();
        wgVar.m3180l("browser.qa");
        dc.m953e().m964l(wgVar);
        yg ygVar = new yg();
        ygVar.m3180l("browser.sug.topsite");
        dc.m953e().m964l(ygVar);
        sg sgVar = new sg();
        sgVar.m3180l("browser.conf");
        dc.m953e().m964l(sgVar);
        rg rgVar = new rg();
        rgVar.m3180l("browser.cmd");
        dc.m953e().m964l(rgVar);
        lg lgVar = new lg();
        lgVar.m3180l("browser.ad_rule");
        dc.m953e().m964l(lgVar);
        qg qgVar = new qg();
        qgVar.m3180l("browser.blacklist");
        dc.m953e().m964l(qgVar);
        dc.m953e().m964l(new xg());
        dc.m953e().m964l(new ug());
        dc.m953e().m964l(new mg());
        m626f();
    }

    /* renamed from: e */
    public final void m625e() {
    }

    /* renamed from: f */
    public final void m626f() {
        BrowserReceiver browserReceiver = new BrowserReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
        registerReceiver(browserReceiver, intentFilter);
    }

    /* renamed from: g */
    public final void m627g() {
        zi.m3821k().m3832t(new bj("syncable_user_info"));
        zi.m3821k().m3832t(new wi("syncable_quick_access"));
        zi.m3821k().m3832t(new oi("syncable_bookmark"));
        zi.m3821k().m3832t(new mi("syncable_ad_rule"));
        zi.m3821k().m3832t(new ti("syncable_host"));
        zi.m3821k().m3832t(new si("syncable_history"));
        zi.m3821k().m3832t(new xi("syncable_setting"));
        zi.m3821k().m3832t(new ui("syncable_menu"));
        zi.m3821k().m3832t(new aj("syncable_tool_menu"));
        zi.m3821k().m3832t(new pi("syncable_context_menu"));
        zi.m3821k().m3832t(new dj("syncable_user_script"));
    }

    /* renamed from: h */
    public final void m628h() {
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        oc.m2511I("Browser APP Create");
        pc.m2617a().m2618b(this);
        rd.m2851M().l0(this);
        m625e();
        he.m1471k().m1473B(this);
        m624d();
        kc.m1902c().m1903d(this, he.m1471k().m1484l());
        m622b();
        m627g();
        cj.m496z().m502F(this);
        Log.i("find-bug", "Browser onCreate >>>>>>>>>>>>>>>>>>>>>>>>>");
        ee.m1062d().m1071j();
        m628h();
        if (!rd.m2851M().f2816Q && rd.m2851M().f2818S) {
            m623c();
            hb.m1460g().m1467h(true);
        }
        ae.m66m().m78o(this);
        f530a = this;
        oc.m2509G();
    }
}

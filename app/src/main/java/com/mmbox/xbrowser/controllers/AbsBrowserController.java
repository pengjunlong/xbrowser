package com.mmbox.xbrowser.controllers;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.BrowserControllerListener;
import com.xbrowser.play.R;
import p000.ee;
import p000.fd;
import p000.ld;
import p000.rd;
import p000.sc;
import p000.zc;
import p000.zh;

/* loaded from: classes.dex */
public abstract class AbsBrowserController implements ld {

    /* renamed from: a */
    public BrowserActivity f738a;

    /* renamed from: b */
    public BrowserControllerListener f739b;

    /* renamed from: c */
    public Drawable f740c = null;

    /* renamed from: d */
    public String f741d = "";

    /* renamed from: e */
    public String f742e = "";

    /* renamed from: f */
    public String f743f = null;

    /* renamed from: g */
    public String f744g = null;

    /* renamed from: h */
    public int f745h = 0;

    /* renamed from: i */
    public int f746i = 0;

    public AbsBrowserController(BrowserActivity browserActivity, BrowserControllerListener browserControllerListener) {
        this.f738a = null;
        this.f739b = null;
        this.f738a = browserActivity;
        this.f739b = browserControllerListener;
    }

    @Override // p000.mb
    /* renamed from: B */
    public void mo799B() {
    }

    @Override // p000.ld
    /* renamed from: C */
    public void mo800C(int i) {
        this.f745h = i;
    }

    @Override // p000.mb
    /* renamed from: E */
    public void mo801E(String str) {
        this.f743f = str;
    }

    @Override // p000.ld
    /* renamed from: F */
    public void mo802F(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f741d = str;
        if (str.startsWith("x:")) {
            str = ee.m1062d().m1063a(str, 2);
        }
        mo805I(str);
    }

    @Override // p000.mb
    /* renamed from: G */
    public boolean mo803G() {
        return false;
    }

    /* renamed from: H */
    public void m804H() {
        fd.m1172a();
        zc.m3725i();
    }

    /* renamed from: I */
    public abstract void mo805I(String str);

    /* renamed from: J */
    public BrowserActivity m806J() {
        return this.f738a;
    }

    /* renamed from: K */
    public BrowserControllerListener m807K() {
        return this.f739b;
    }

    /* renamed from: L */
    public String mo808L() {
        return this.f741d;
    }

    @Override // p000.mb
    /* renamed from: a */
    public String mo809a() {
        return "";
    }

    @Override // p000.ld, p000.mb
    /* renamed from: b */
    public String mo810b() {
        return !TextUtils.isEmpty(mo808L()) ? ee.m1062d().m1063a(mo808L(), 2) : "";
    }

    @Override // p000.ld
    /* renamed from: c */
    public boolean mo811c(MotionEvent motionEvent) {
        return false;
    }

    @Override // p000.mb
    /* renamed from: f */
    public boolean mo812f() {
        return false;
    }

    @Override // p000.ld
    /* renamed from: g */
    public void mo813g() {
    }

    @Override // p000.ld
    /* renamed from: h */
    public boolean mo814h() {
        return this.f738a.l0().m2052B(this);
    }

    @Override // p000.mb
    /* renamed from: j */
    public void mo815j() {
    }

    @Override // p000.mb
    /* renamed from: k */
    public String mo816k() {
        return this.f738a.getApplicationInfo().packageName;
    }

    @Override // p000.ld
    /* renamed from: l */
    public int mo817l() {
        return this.f745h;
    }

    @Override // p000.mb
    /* renamed from: n */
    public void mo818n() {
        m804H();
    }

    @Override // p000.ld
    /* renamed from: o */
    public boolean mo819o(String str) {
        return false;
    }

    @Override // p000.ld
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // p000.ld
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.mb
    /* renamed from: r */
    public boolean mo820r() {
        return false;
    }

    @Override // p000.ld
    /* renamed from: s */
    public void mo821s() {
    }

    @Override // p000.ld
    /* renamed from: t */
    public void mo822t(Drawable drawable) {
        this.f740c = drawable;
    }

    @Override // p000.mb
    /* renamed from: u */
    public void mo823u() {
    }

    @Override // p000.mb
    /* renamed from: w */
    public void mo824w() {
    }

    @Override // p000.mb
    /* renamed from: x */
    public boolean mo825x() {
        return false;
    }

    @Override // p000.ld
    /* renamed from: y */
    public Drawable mo826y(int i) {
        zh m3761K;
        int i2;
        String m3003t;
        if (rd.m2851M().f2844s || this.f745h == 8) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_incognito;
        } else if (mo808L().indexOf("history.html") >= 0 || mo808L().equals("x:history")) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_history;
        } else if (mo808L().indexOf("bookmark.html") >= 0 || mo808L().equals("x:bookmark")) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_bookmark;
        } else if (mo808L().indexOf("download.html") >= 0 || mo808L().equals("x:dl")) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_download;
        } else if (mo808L().indexOf("setting.html") >= 0 || mo808L().equals("x:settings")) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_setting;
        } else if (mo808L().indexOf("offlines") >= 0) {
            m3761K = zh.m3761K();
            i2 = R.drawable.ic_fav_offline_reading;
        } else {
            boolean equals = mo808L().equals("x:home");
            i2 = R.drawable.ic_fav_default;
            if (!equals && this.f740c != null) {
                if (this.f744g != null && (m3003t = sc.m3003t(mo810b())) != null && !m3003t.equals(this.f744g)) {
                    this.f740c = zh.m3761K().m3773J(R.drawable.ic_fav_default, i);
                }
                return this.f740c;
            }
            m3761K = zh.m3761K();
        }
        return m3761K.m3773J(i2, i);
    }
}

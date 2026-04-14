package com.mmbox.xbrowser;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.xbrowser.play.R;
import java.net.URLDecoder;
import p000.bh;
import p000.ch;
import p000.dd;
import p000.kd;
import p000.ld;
import p000.mb;
import p000.ne;
import p000.nf;
import p000.oc;
import p000.oe;
import p000.pd;
import p000.qc;
import p000.qf;
import p000.rd;
import p000.sc;
import p000.td;
import p000.vh;
import p000.wd;
import p000.zc;
import p000.zd;
import p000.zh;

/* loaded from: classes.dex */
public abstract class BrowserActivityDelegate implements BrowserControllerListener, View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f613a;

    /* renamed from: c */
    public boolean f615c;

    /* renamed from: b */
    public ProgressBar f614b = null;

    /* renamed from: d */
    public boolean f616d = false;

    /* renamed from: e */
    public vh f617e = null;

    /* renamed from: f */
    public bh f618f = null;

    /* renamed from: g */
    public String f619g = null;

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$a */
    public class DialogC0141a extends qf {

        /* renamed from: l */
        public final /* synthetic */ String f620l;

        /* renamed from: m */
        public final /* synthetic */ String f621m;

        /* renamed from: n */
        public final /* synthetic */ String f622n;

        /* renamed from: o */
        public final /* synthetic */ String f623o;

        /* renamed from: p */
        public final /* synthetic */ String f624p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0141a(BrowserActivity browserActivity, boolean z, String str, String str2, String str3, String str4, String str5) {
            super(browserActivity, z);
            this.f620l = str;
            this.f621m = str2;
            this.f622n = str3;
            this.f623o = str4;
            this.f624p = str5;
        }

        @Override // p000.qf
        /* renamed from: d */
        public void mo733d() {
        }

        @Override // p000.qf
        /* renamed from: e */
        public void mo734e() {
            ((ClipboardManager) BrowserActivityDelegate.this.f613a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("download_link", this.f624p));
            Toast.makeText(BrowserActivityDelegate.this.f613a, R.string.toast_copy_link_to_clipboard, 0).show();
        }

        @Override // p000.qf
        /* renamed from: f */
        public void mo735f() {
            String obj = ((EditText) findViewById(R.id.file_name)).getText().toString();
            String str = this.f620l + "/" + obj;
            if (this.f621m.equals("base64")) {
                qc.m2797x(Base64.decode(this.f622n, 0), this.f620l + "/" + obj);
            } else {
                qc.m2797x(this.f622n.getBytes(), this.f620l + "/" + obj);
            }
            pd.m2624s().m2640f(str, str, this.f620l, this.f623o);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$b */
    public class C0142b implements pd.InterfaceC0532m {

        /* renamed from: a */
        public final /* synthetic */ String f626a;

        /* renamed from: b */
        public final /* synthetic */ String f627b;

        /* renamed from: c */
        public final /* synthetic */ String f628c;

        /* renamed from: d */
        public final /* synthetic */ String f629d;

        /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f631a;

            /* renamed from: b */
            public final /* synthetic */ String f632b;

            /* renamed from: c */
            public final /* synthetic */ long f633c;

            public a(String str, String str2, long j) {
                this.f631a = str;
                this.f632b = str2;
                this.f633c = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0142b c0142b = C0142b.this;
                BrowserActivityDelegate.this.m715Y(this.f631a, c0142b.f627b, c0142b.f628c, this.f632b, c0142b.f629d, this.f633c);
            }
        }

        public C0142b(String str, String str2, String str3, String str4) {
            this.f626a = str;
            this.f627b = str2;
            this.f628c = str3;
            this.f629d = str4;
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            if (str3 == null) {
                str3 = this.f626a;
            }
            BrowserActivityDelegate.this.f613a.runOnUiThread(new a(str, sc.m3000q(str, str3, str2), j));
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$c */
    public class RunnableC0143c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f635a;

        /* renamed from: b */
        public final /* synthetic */ ld f636b;

        public RunnableC0143c(String str, ld ldVar) {
            this.f635a = str;
            this.f636b = ldVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (td.m3094s().m3096B(Uri.parse(this.f635a).getHost())) {
                BrowserActivityDelegate.this.f613a.P0(this.f636b.mo809a(), this.f635a);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$d */
    public class RunnableC0144d implements Runnable {
        public RunnableC0144d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int progress = BrowserActivityDelegate.this.f614b.getProgress();
            if (BrowserActivityDelegate.this.f614b.getVisibility() == 4) {
                BrowserActivityDelegate.this.f614b.setVisibility(0);
            }
            BrowserActivityDelegate browserActivityDelegate = BrowserActivityDelegate.this;
            if (!browserActivityDelegate.f615c || progress >= 90) {
                return;
            }
            browserActivityDelegate.f614b.setProgress(progress + 1);
            BrowserActivityDelegate.this.f613a.r0().postDelayed(this, 10L);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$e */
    public class ViewOnClickListenerC0145e implements View.OnClickListener {
        public ViewOnClickListenerC0145e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            zc.m3726o(BrowserActivityDelegate.this.f613a.v0());
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$f */
    public class ViewOnClickListenerC0146f implements View.OnClickListener {
        public ViewOnClickListenerC0146f(BrowserActivityDelegate browserActivityDelegate) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            zd.m3742o().m3752s();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$g */
    public class C0147g implements MessageBoxBase.InterfaceC0102b {

        /* renamed from: a */
        public final /* synthetic */ String f640a;

        public C0147g(String str) {
            this.f640a = str;
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: a */
        public void mo473a() {
            BrowserActivityDelegate.this.f613a.g0(this.f640a);
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: b */
        public void mo474b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        public void onDismiss() {
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$h */
    public class RunnableC0148h implements Runnable {
        public RunnableC0148h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivityDelegate.this.a0();
            BrowserActivityDelegate.this.f613a.v0().b0(null);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$i */
    public class DialogC0149i extends nf {
        public DialogC0149i(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            CheckBox checkBox = (CheckBox) findViewById(R.id.another_condition);
            if (checkBox != null && checkBox.isChecked()) {
                rd.m2851M().w0("confirm-when-close-tabs", false);
            }
            BrowserActivityDelegate.this.m727u();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivityDelegate$j */
    public class DialogC0150j extends qf {

        /* renamed from: l */
        public final /* synthetic */ String f644l;

        /* renamed from: m */
        public final /* synthetic */ String f645m;

        /* renamed from: n */
        public final /* synthetic */ String f646n;

        /* renamed from: o */
        public final /* synthetic */ String f647o;

        /* renamed from: p */
        public final /* synthetic */ long f648p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0150j(BrowserActivity browserActivity, String str, String str2, String str3, String str4, long j) {
            super(browserActivity);
            this.f644l = str;
            this.f645m = str2;
            this.f646n = str3;
            this.f647o = str4;
            this.f648p = j;
        }

        @Override // p000.qf
        /* renamed from: d */
        public void mo733d() {
        }

        @Override // p000.qf
        /* renamed from: e */
        public void mo734e() {
            ((ClipboardManager) BrowserActivityDelegate.this.f613a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("download_link", this.f644l));
            Toast.makeText(BrowserActivityDelegate.this.f613a, R.string.toast_copy_link_to_clipboard, 0).show();
        }

        @Override // p000.qf
        /* renamed from: f */
        public void mo735f() {
            pd.m2624s().m2635K(this.f644l, this.f645m, this.f646n, ((EditText) findViewById(R.id.file_name)).getText().toString(), this.f647o, this.f648p);
        }
    }

    public BrowserActivityDelegate(BrowserActivity browserActivity) {
        this.f613a = null;
        this.f613a = browserActivity;
    }

    /* renamed from: B */
    public void m693B() {
        this.f618f.m324a();
    }

    /* renamed from: C */
    public void mo694C(mb mbVar) {
    }

    /* renamed from: E */
    public abstract void mo695E(Bundle bundle);

    /* renamed from: F */
    public void m696F(String str) {
        this.f614b.setVisibility(0);
        this.f617e.m3325I(1);
        m716Z();
        if (this.f617e.m3331P(str)) {
            b0(str);
            if (TextUtils.isEmpty(this.f619g)) {
                if (str.indexOf("baidu.com") > 0) {
                    this.f617e.m3340Z("百度一下");
                }
            }
            Drawable drawable = this.f613a.getResources().getDrawable(R.drawable.ic_fav_default);
            drawable.clearColorFilter();
            this.f617e.m3338X(drawable);
        }
        this.f617e.m3340Z(str);
        Drawable drawable2 = this.f613a.getResources().getDrawable(R.drawable.ic_fav_default);
        drawable2.clearColorFilter();
        this.f617e.m3338X(drawable2);
    }

    /* renamed from: G */
    public void m697G(String str) {
        this.f614b.setVisibility(0);
        this.f617e.m3325I(1);
        m716Z();
    }

    /* renamed from: H */
    public void m698H(int i) {
        this.f613a.setContentView(i);
        this.f614b = (ProgressBar) this.f613a.findViewById(R.id.progress_bar);
    }

    /* renamed from: I */
    public void mo699I() {
    }

    /* renamed from: J */
    public final void m700J(String str, String str2) {
        dd.m965b().m972h(BrowserActivity.M0().v0(), BrowserActivity.M0().getResources().getString(R.string.message_prepare_launch_app), BrowserActivity.M0().getResources().getString(R.string.btn_text_allow), new C0147g(str2));
    }

    /* renamed from: K */
    public void mo701K(String str) {
    }

    /* renamed from: L */
    public boolean mo702L() {
        return false;
    }

    /* renamed from: M */
    public void mo703M(String str) {
    }

    /* renamed from: N */
    public void mo704N(String str) {
    }

    /* renamed from: O */
    public void m705O() {
        this.f618f.m325b();
    }

    /* renamed from: P */
    public void mo706P() {
    }

    /* renamed from: Q */
    public void mo707Q(FrameLayout frameLayout, int i, int i2) {
    }

    /* renamed from: R */
    public void mo708R() {
    }

    /* renamed from: S */
    public void mo709S() {
    }

    /* renamed from: T */
    public void mo710T() {
    }

    /* renamed from: U */
    public void mo711U() {
    }

    /* renamed from: V */
    public void mo712V(String str, String str2, String str3, String str4) {
    }

    /* renamed from: W */
    public void mo713W(String str) {
    }

    /* renamed from: X */
    public void mo714X(String str, int i) {
    }

    /* renamed from: Y */
    public void m715Y(String str, String str2, String str3, String str4, String str5, long j) {
        BrowserActivity browserActivity;
        int i;
        String m2879T = rd.m2851M().m2879T("bind_default_downloader", "");
        String str6 = (m2879T.equals("com.x.browser.downloader") || m2879T.equals("com.android.providers.downloads") || oe.m2550g().m2561l(m2879T)) ? m2879T : "";
        if (str.indexOf("open=true") > 0 || !TextUtils.isEmpty(str6)) {
            pd.m2624s().m2635K(str, str2, str3, str4, str5, j);
            return;
        }
        DialogC0150j dialogC0150j = new DialogC0150j(this.f613a, str, str2, str3, str5, j);
        String string = this.f613a.getString(R.string.dlg_download_title);
        if (oc.m2508F(this.f613a)) {
            browserActivity = this.f613a;
            i = R.string.dlg_download_text;
        } else {
            browserActivity = this.f613a;
            i = R.string.dlg_download_text_no_wifi;
        }
        dialogC0150j.m2807g(string, browserActivity.getString(i), str4, oc.m2535l(j));
    }

    /* renamed from: Z */
    public final void m716Z() {
        this.f615c = true;
        this.f614b.setVisibility(0);
        this.f613a.r0().postDelayed(new RunnableC0144d(), 200L);
    }

    public abstract void a0();

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo717b(ld ldVar, String str, Bitmap bitmap) {
        vh vhVar;
        String str2;
        ImageView imageView;
        this.f616d = false;
        if (!ldVar.mo814h()) {
            return;
        }
        this.f614b.setVisibility(0);
        this.f617e.m3325I(1);
        if (str.indexOf("/map/amazon") <= 0) {
            String mo809a = ldVar.mo809a();
            if (this.f617e.m3331P(str)) {
                b0(str);
                if (!TextUtils.isEmpty(this.f619g)) {
                    vhVar = this.f617e;
                    str2 = this.f619g;
                } else if (str.indexOf("baidu.com") > 0) {
                    vhVar = this.f617e;
                    str2 = "百度一下";
                }
            } else {
                if (TextUtils.isEmpty(mo809a)) {
                    this.f617e.m3340Z(str);
                }
                this.f617e.m3340Z(mo809a);
            }
            if (str.startsWith("http") && str.indexOf("article_list_for_xb_readmode") < 0) {
                c0();
            }
            imageView = (ImageView) this.f613a.findViewById(R.id.float_button);
            if (imageView == null) {
                imageView.getDrawable().setLevel(1);
                return;
            }
            return;
        }
        vhVar = this.f617e;
        str2 = "http://www.amazon.com";
        vhVar.m3340Z(str2);
        if (str.startsWith("http")) {
            c0();
        }
        imageView = (ImageView) this.f613a.findViewById(R.id.float_button);
        if (imageView == null) {
        }
    }

    public void b0(String str) {
        try {
            String m2988e = sc.m2988e(str);
            this.f619g = !TextUtils.isEmpty(m2988e) ? URLDecoder.decode(m2988e, "utf-8") : null;
        } catch (Exception unused) {
        }
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: c */
    public void mo718c(ld ldVar) {
        this.f613a.l0().m2072m(ldVar, true);
    }

    public void c0() {
        ld m2075p;
        Drawable drawable;
        if (this.f617e.m3328L() == 1) {
            ImageButton imageButton = (ImageButton) this.f613a.findViewById(R.id.toolbar_btn_forward);
            if (imageButton == null) {
                return;
            }
            imageButton.setImageResource(R.drawable.ic_stop_or_close);
            imageButton.setEnabled(true);
            imageButton.setOnClickListener(this);
            drawable = imageButton.getDrawable();
            drawable.clearColorFilter();
            if (!zh.m3761K().m3766C().equals("4") || zh.m3761K().m3785W()) {
                return;
            }
        } else {
            ImageButton imageButton2 = (ImageButton) this.f613a.findViewById(R.id.toolbar_btn_back);
            if (imageButton2 != null) {
                if (this.f613a.m676v() || rd.m2851M().f2807H) {
                    imageButton2.setEnabled(true);
                } else {
                    imageButton2.setEnabled(false);
                }
            }
            ImageButton imageButton3 = (ImageButton) this.f613a.findViewById(R.id.toolbar_btn_forward);
            if (imageButton3 == null || (m2075p = this.f613a.l0().m2075p()) == null) {
                return;
            }
            String mo810b = m2075p.mo810b();
            if (!this.f613a.m677w() && this.f613a.i0().f746i == 2 && wd.m3379k().m3384g().f2126d != null) {
                imageButton3.setEnabled(true);
                imageButton3.setImageResource(R.drawable.ic_toolbar_play);
                Drawable drawable2 = imageButton3.getDrawable();
                drawable2.clearColorFilter();
                if (zh.m3761K().m3766C().equals("4") && !zh.m3761K().m3785W()) {
                    zh.m3761K().m3764A().mo1510s(drawable2);
                }
                imageButton3.setOnClickListener(new ViewOnClickListenerC0145e());
                return;
            }
            if (this.f613a.m677w() || mo810b == null || !zd.m3742o().m3749p(mo810b)) {
                imageButton3.setImageResource(R.drawable.ic_arrow_right);
                if (this.f613a.m677w() || rd.m2851M().f2807H) {
                    imageButton3.setEnabled(true);
                } else {
                    imageButton3.setEnabled(false);
                }
                imageButton3.setOnClickListener(this);
                return;
            }
            imageButton3.setEnabled(true);
            imageButton3.setImageResource(R.drawable.ic_readmode);
            imageButton3.setOnClickListener(new ViewOnClickListenerC0146f(this));
            drawable = imageButton3.getDrawable();
            drawable.clearColorFilter();
            if (!zh.m3761K().m3766C().equals("4") || zh.m3761K().m3785W()) {
                return;
            }
        }
        zh.m3761K().m3764A().mo1510s(drawable);
    }

    public void d0() {
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: f */
    public void mo719f(ld ldVar, int i, boolean z) {
        if (!this.f616d) {
            if (z) {
                return;
            }
            if (i < 50) {
                m716Z();
            } else {
                this.f615c = false;
                if (i > this.f614b.getProgress()) {
                    this.f614b.setProgress(i);
                }
            }
            if ((this.f614b.getProgress() != 100 || !this.f616d) && i != 100) {
                return;
            }
        }
        this.f614b.setVisibility(4);
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: h */
    public void mo720h(ld ldVar, String str, boolean z) {
        if (ldVar.mo814h()) {
            String mo809a = ldVar.mo809a();
            if (!this.f617e.m3331P(str)) {
                if (TextUtils.isEmpty(mo809a)) {
                    this.f617e.m3340Z(str);
                } else {
                    this.f617e.m3340Z(mo809a);
                }
                this.f617e.m3339Y(str);
            } else if (!TextUtils.isEmpty(this.f619g)) {
                this.f617e.m3340Z(this.f619g);
                this.f617e.m3339Y(this.f619g);
            } else if (str.indexOf("baidu.com") > 0) {
                this.f617e.m3340Z("百度一下");
            } else if (!TextUtils.isEmpty(mo809a)) {
                this.f617e.m3340Z(mo809a);
            }
        }
        if (str.equals("x:history") || rd.m2851M().f2844s || ldVar.mo817l() == 8 || str.indexOf("article_list_for_xb_readmode") >= 0 || str.startsWith("x:")) {
            return;
        }
        this.f613a.r0().postDelayed(new RunnableC0143c(str, ldVar), 500L);
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: i */
    public boolean mo721i(ld ldVar, String str) {
        this.f616d = false;
        if (str.indexOf("greasyfork.org") > 0 && str.endsWith(".js")) {
            ch.m419X().l0(str);
            return true;
        }
        if (!str.startsWith("http") && !str.startsWith("x:") && !str.startsWith("file:///")) {
            Log.i("third-app", "url: " + str);
            if (rd.m2851M().j0) {
                m725s(str);
            }
            return true;
        }
        if (ldVar instanceof WebViewBrowserController) {
            if (!rd.m2851M().e0 && !rd.m2851M().f2847v && !rd.m2851M().f2848w) {
                return str.indexOf("mo.baidu.com") > 0;
            }
            WebView z0 = ((WebViewBrowserController) ldVar).z0();
            if (z0 != null) {
                WebView.HitTestResult hitTestResult = z0.getHitTestResult();
                if (hitTestResult == null || hitTestResult.getType() <= 0) {
                    return false;
                }
                if (rd.m2851M().f2847v) {
                    BrowserActivity browserActivity = this.f613a;
                    browserActivity.i1(str, false, browserActivity.n0());
                } else if (rd.m2851M().f2848w) {
                    if (ldVar.mo817l() == 0) {
                        BrowserActivity browserActivity2 = this.f613a;
                        browserActivity2.i1(str, true, browserActivity2.n0());
                    } else {
                        this.f613a.i1(str, true, ldVar.mo817l());
                    }
                } else if (ldVar.mo817l() == 0) {
                    BrowserActivity browserActivity3 = this.f613a;
                    browserActivity3.g1(str, null, browserActivity3.n0(), true);
                } else {
                    this.f613a.g1(str, null, ldVar.mo817l(), true);
                }
                return true;
            }
        }
        return true;
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: j */
    public void mo722j(ld ldVar, String str) {
        this.f617e.m3325I(2);
        this.f614b.setProgress(0);
        this.f616d = true;
        this.f614b.setVisibility(4);
        this.f615c = false;
        this.f613a.t0().m1687k();
        if (!TextUtils.isEmpty(ldVar.mo809a()) && ldVar.mo814h()) {
            this.f617e.m3338X(ldVar.mo826y(0));
        }
        if (str.indexOf("article_list_for_xb_readmode") < 0 || this.f613a.i0().f746i != 0) {
            c0();
        }
        ImageView imageView = (ImageView) this.f613a.findViewById(R.id.float_button);
        if (imageView != null) {
            imageView.getDrawable().setLevel(0);
        }
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: o */
    public void mo723o() {
        mo728v(this.f613a.l0().m2077r().m2099n());
        td.m3094s().m3100F();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BrowserActivity browserActivity;
        int i;
        switch (view.getId()) {
            case R.id.toolbar_btn_back /* 2131165455 */:
                if (!this.f613a.m676v()) {
                    browserActivity = this.f613a;
                    i = R.string.toast_reached_first_page;
                    break;
                } else {
                    this.f613a.y0();
                    return;
                }
            case R.id.toolbar_btn_cancel /* 2131165456 */:
            case R.id.toolbar_btn_mark /* 2131165459 */:
            default:
                return;
            case R.id.toolbar_btn_forward /* 2131165457 */:
                if (this.f617e.m3328L() != 1) {
                    if (!this.f613a.m677w()) {
                        browserActivity = this.f613a;
                        i = R.string.toast_reached_last_page;
                        break;
                    } else {
                        this.f613a.z0();
                        return;
                    }
                } else {
                    this.f613a.D1();
                    return;
                }
            case R.id.toolbar_btn_home /* 2131165458 */:
                String mo810b = this.f613a.l0().m2075p().mo810b();
                if (mo810b == null || !mo810b.equals(rd.m2851M().m2873L())) {
                    this.f613a.f1(rd.m2851M().m2873L());
                    return;
                }
                return;
            case R.id.toolbar_btn_menu /* 2131165460 */:
                mo709S();
                return;
            case R.id.toolbar_btn_muti_window /* 2131165461 */:
                mo710T();
                return;
        }
        Toast.makeText(browserActivity, i, 0).show();
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            String mo810b = this.f613a.l0().m2075p().mo810b();
            if (str.startsWith("data:")) {
                String[] m2985b = sc.m2985b(str);
                String str5 = m2985b[0];
                new DialogC0141a(this.f613a, false, rd.m2851M().m2871J(), m2985b[1], m2985b[2], str5, str).m2807g(this.f613a.getString(R.string.dlg_download_title), this.f613a.getString(R.string.dlg_download_text), sc.m3000q(str, "", str5), oc.m2535l(j));
                return;
            }
            if (str.startsWith("blob:")) {
                this.f613a.m666Z(this.f613a.j0(str, str4));
                return;
            }
            if (!TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                m715Y(str, mo810b, str2, sc.m3000q(str, URLDecoder.decode(str3, "utf-8"), str4), str4, j);
                return;
            }
            String str6 = "filename=" + this.f613a.l0().m2075p().mo809a();
            Toast.makeText(this.f613a, R.string.toast_getting_download_info, 0).show();
            pd.m2624s().m2642h(str, mo810b, new C0142b(str6, mo810b, str2, str4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: r */
    public void m724r() {
        this.f613a.i1(rd.m2851M().m2873L(), true, 0);
        c0();
        this.f613a.r0().postDelayed(new RunnableC0148h(), 500L);
    }

    /* renamed from: s */
    public final void m725s(String str) {
        ld m2075p = this.f613a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        String mo810b = m2075p.mo810b();
        WebView z0 = ((WebViewBrowserController) m2075p).z0();
        StringBuilder sb = new StringBuilder();
        sb.append("refererUrl: ");
        sb.append(mo810b);
        sb.append(" mLastTouchCanResonse:");
        ne neVar = (ne) z0;
        sb.append(neVar.f2350f);
        Log.i("third-app", sb.toString());
        String host = Uri.parse(mo810b).getHost();
        if (!neVar.f2366v) {
            if (str.indexOf("baiduboxlite://v1/browser/open") >= 0 || str.indexOf("baiduboxapp://v1/browser/open") >= 0 || str.indexOf("baiduboxlite://utils") >= 0 || str.indexOf("baiduboxapp://utils") >= 0) {
                return;
            }
            if (str.startsWith("mqqopensdkapi://") || str.startsWith("magnet:")) {
                this.f613a.g0(str);
                return;
            } else {
                if (td.m3094s().m3124r(3, host) == null) {
                    m700J(host, str);
                    return;
                }
                return;
            }
        }
        if (str.indexOf("mimarket://details?id=com.baidu.searchbox") < 0 && str.indexOf("sinanews://") < 0 && str.indexOf("baiduboxlite://v1/browser/open") < 0 && str.indexOf("baiduboxapp://v1/browser/open") < 0 && str.indexOf("baiduboxlite://utils") < 0 && str.indexOf("baiduboxapp://utils") < 0) {
            if (str.indexOf("wtloginmqq://") >= 0) {
                str = str.replaceAll("googlechrome", "mmbox");
            }
            td.C0622a m3124r = td.m3094s().m3124r(3, host);
            if (m3124r == null) {
                m700J(host, str);
                return;
            }
            if (!m3124r.f3071a.equals("true")) {
                m3124r.f3071a.equals("false");
            } else if (str.indexOf("baiduboxapp://utils") >= 0 || str.indexOf("baiduboxlite://utils") >= 0) {
                m700J(host, str);
            } else {
                this.f613a.g0(str);
            }
        }
    }

    /* renamed from: t */
    public void m726t() {
        if (rd.m2851M().m2880U("confirm-when-close-tabs", true)) {
            new DialogC0149i(this.f613a).m2365e(this.f613a.getString(R.string.dlg_remove_tabs), this.f613a.getString(R.string.dlg_remove_tabs_confrim), this.f613a.getString(R.string.check_box_do_not_show));
        } else {
            m727u();
        }
    }

    /* renamed from: u */
    public final void m727u() {
        this.f613a.l0().m2055E();
        this.f613a.f1(rd.m2851M().m2873L());
        a0();
    }

    /* renamed from: v */
    public void mo728v(String str) {
    }

    /* renamed from: w */
    public boolean mo729w(String str) {
        return false;
    }

    /* renamed from: x */
    public Activity m730x() {
        return this.f613a;
    }

    /* renamed from: y */
    public kd mo731y() {
        return null;
    }

    /* renamed from: z */
    public vh m732z() {
        return this.f617e;
    }
}

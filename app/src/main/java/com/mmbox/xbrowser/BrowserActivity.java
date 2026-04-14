package com.mmbox.xbrowser;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebIconDatabase;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.mmbox.xbrowser.controllers.AbsBrowserController;
import com.mmbox.xbrowser.controllers.HomeBrowserController;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p000.C0042b;
import p000.ad;
import p000.af;
import p000.be;
import p000.bf;
import p000.cd;
import p000.ch;
import p000.cj;
import p000.dd;
import p000.e1;
import p000.ee;
import p000.fc;
import p000.fg;
import p000.ge;
import p000.gi;
import p000.hb;
import p000.hc;
import p000.he;
import p000.hi;
import p000.ic;
import p000.id;
import p000.ie;
import p000.jf;
import p000.lb;
import p000.ld;
import p000.mb;
import p000.mc;
import p000.md;
import p000.mf;
import p000.nc;
import p000.nd;
import p000.ne;
import p000.nf;
import p000.o0;
import p000.oc;
import p000.od;
import p000.oe;
import p000.pd;
import p000.qc;
import p000.qi;
import p000.rd;
import p000.rf;
import p000.sc;
import p000.sd;
import p000.sf;
import p000.th;
import p000.uc;
import p000.ud;
import p000.uh;
import p000.vd;
import p000.vh;
import p000.wc;
import p000.wd;
import p000.xd;
import p000.yf;
import p000.zd;
import p000.zh;
import p000.zi;

/* loaded from: classes.dex */
public class BrowserActivity extends Activity implements lb.InterfaceC0439a, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, View.OnSystemUiVisibilityChangeListener {

    /* renamed from: C */
    public static BrowserActivity f531C;

    /* renamed from: g */
    public boolean f540g;

    /* renamed from: k */
    public int f544k;

    /* renamed from: m */
    public e1 f546m;

    /* renamed from: n */
    public be f547n;

    /* renamed from: x */
    public int f557x;

    /* renamed from: y */
    public String f558y;

    /* renamed from: a */
    public int f534a = 0;

    /* renamed from: b */
    public int f535b = 3000;

    /* renamed from: c */
    public boolean f536c = false;

    /* renamed from: d */
    public boolean f537d = false;

    /* renamed from: e */
    public boolean f538e = false;

    /* renamed from: f */
    public int f539f = 0;

    /* renamed from: h */
    public boolean f541h = false;

    /* renamed from: i */
    public int f542i = 0;

    /* renamed from: j */
    public int f543j = 0;

    /* renamed from: l */
    public String f545l = null;

    /* renamed from: o */
    public BrowserActivityDelegate f548o = null;

    /* renamed from: p */
    public md f549p = null;

    /* renamed from: q */
    public nd f550q = null;

    /* renamed from: r */
    public BrowserFrameLayout f551r = null;

    /* renamed from: s */
    public View f552s = null;

    /* renamed from: t */
    public Handler f553t = new Handler();

    /* renamed from: u */
    public ArrayList<String> f554u = new ArrayList<>(3);

    /* renamed from: v */
    public ie f555v = null;

    /* renamed from: w */
    public boolean f556w = false;

    /* renamed from: z */
    public int f559z = -1;

    /* renamed from: A */
    public Object f532A = null;

    /* renamed from: B */
    public Runnable f533B = new RunnableC0124k();

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$a */
    public class C0114a implements MessageQueue.IdleHandler {
        public C0114a(BrowserActivity browserActivity) {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            qi.m2813d().m2817e(0);
            return false;
        }
    }

    public class a0 implements View.OnClickListener {
        public a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.d0();
            BrowserActivity.this.m666Z("native_call_batch_cut_bm()");
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$b */
    public class C0115b implements MessageBoxBase.InterfaceC0102b {
        public C0115b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: a */
        public void mo473a() {
            BrowserActivity.this.f549p.m2074o();
            BrowserActivity.this.f549p.m2058H(rd.m2851M().m2881V());
            BrowserActivity.this.M1();
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: b */
        public void mo474b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        public void onDismiss() {
        }
    }

    public class b0 implements View.OnClickListener {
        public b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.m679y();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$c */
    public class C0116c implements be.InterfaceC0051a {
        public C0116c() {
        }

        @Override // p000.be.InterfaceC0051a
        /* renamed from: a */
        public void mo320a(String str) {
            if (str.equals("LDR")) {
                BrowserActivity.this.k0().mo723o();
            } else if (str.equals("RDL")) {
                BrowserActivity.this.r1();
            } else if (str.equals("URD")) {
                BrowserActivity.this.k0().m724r();
            }
        }
    }

    public class c0 implements Runnable {
        public c0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity browserActivity = BrowserActivity.this;
            browserActivity.f539f = 0;
            browserActivity.v0().m755A(rd.m2851M().m2866E());
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$d */
    public class C0117d implements BrowserFrameLayout.InterfaceC0170t {
        public C0117d() {
        }

        @Override // com.mmbox.xbrowser.BrowserFrameLayout.InterfaceC0170t
        /* renamed from: a */
        public boolean mo681a(MotionEvent motionEvent) {
            float y = motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                if (rd.m2851M().f2820U) {
                    zh.m3761K().m3779Q();
                }
                if (y > BrowserActivity.this.f552s.getHeight() && BrowserActivity.this.k0().m732z().m3330N()) {
                    BrowserActivity.this.f552s.requestFocus();
                    return true;
                }
            }
            BrowserActivity.this.f546m.m1019a(motionEvent);
            if (!rd.m2851M().o0) {
                return false;
            }
            BrowserActivity.this.f547n.m319c(motionEvent);
            return false;
        }
    }

    public class d0 implements Runnable {
        public d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BrowserActivity.this.H0()) {
                return;
            }
            View findViewById = BrowserActivity.this.findViewById(R.id.bottom_content);
            if (BrowserActivity.this.f557x <= BrowserActivity.this.f552s.getHeight() || BrowserActivity.this.f557x >= BrowserActivity.this.v0().getHeight() - findViewById.getHeight()) {
                return;
            }
            if (BrowserActivity.this.v0().getLayoutType() != 8195) {
                BrowserActivity.this.m659S(1);
            } else {
                BrowserActivity.this.m675u();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$e */
    public class C0118e implements BrowserFrameLayout.InterfaceC0168r {

        /* renamed from: com.mmbox.xbrowser.BrowserActivity$e$a */
        public class a implements BrowserFrameLayout.InterfaceC0169s {
            public a() {
            }

            @Override // com.mmbox.xbrowser.BrowserFrameLayout.InterfaceC0169s
            /* renamed from: a */
            public void mo683a() {
                BrowserActivity.this.f548o.m732z().mo840d().requestFocus();
            }
        }

        public C0118e() {
        }

        @Override // com.mmbox.xbrowser.BrowserFrameLayout.InterfaceC0168r
        /* renamed from: a */
        public void mo682a(int i) {
            if (i == 1) {
                if (BrowserActivity.this.f551r.getLayoutType() != 8193) {
                    BrowserActivity.this.f548o.m732z().mo840d().requestFocus();
                    return;
                } else {
                    BrowserActivity.this.f551r.b0(new a());
                    return;
                }
            }
            if (i == 0) {
                BrowserActivity.this.l1();
            } else if (i == 2) {
                BrowserActivity.this.D1();
            }
        }
    }

    public class e0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f569a;

        public e0(String str) {
            this.f569a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(BrowserActivity.this, this.f569a, 0).show();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$f */
    public class ViewOnClickListenerC0119f implements View.OnClickListener {
        public ViewOnClickListenerC0119f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.k0().mo723o();
        }
    }

    public class f0 implements Runnable {
        public f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.m645E(rd.m2851M().m2878S("save_traffic_strategy", 0));
            pd.m2624s().m2643i();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$g */
    public class ViewOnClickListenerC0120g implements View.OnClickListener {
        public ViewOnClickListenerC0120g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.k0().mo706P();
        }
    }

    public class g0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f574a;

        public g0(String str) {
            this.f574a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f574a.equals(BrowserActivity.this.o0())) {
                BrowserActivity.this.y1(this.f574a);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$h */
    public class RunnableC0121h implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f576a;

        public RunnableC0121h(int i) {
            this.f576a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            WindowManager.LayoutParams attributes = BrowserActivity.this.getWindow().getAttributes();
            if (this.f576a >= 0) {
                f = Float.valueOf(rd.m2851M().f2841p ? this.f576a * 0.5f : this.f576a).floatValue() * 0.003921569f;
            } else {
                f = -1.0f;
            }
            attributes.screenBrightness = f;
            BrowserActivity.this.getWindow().setAttributes(attributes);
        }
    }

    public class h0 implements Runnable {
        public h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.f548o.c0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$i */
    public class C0122i implements MessageQueue.IdleHandler {
        public C0122i() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            qi.m2813d().m2817e(1);
            nc.m2298A().m2315R(BrowserActivity.this.m649I(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}));
            return false;
        }
    }

    public class i0 extends rf {
        public i0(BrowserActivity browserActivity, String str, String str2) {
            super(browserActivity, str, str2);
        }

        @Override // p000.rf
        /* renamed from: c */
        public String mo684c() {
            return "已了解";
        }

        @Override // p000.rf
        /* renamed from: d */
        public void mo685d() {
            rd.m2851M().w0("first-sniff-media", false);
            BrowserActivity.this.m666Z("native_call_sniff_media_res(true)");
        }

        @Override // p000.rf
        /* renamed from: e */
        public void mo686e(URLSpan uRLSpan) {
            dismiss();
            BrowserActivity.this.i1(uRLSpan.getURL(), true, 0);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$j */
    public class RunnableC0123j implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f581a;

        public RunnableC0123j(String str) {
            this.f581a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.R0(this.f581a);
        }
    }

    public class j0 implements MessageBoxBase.InterfaceC0102b {
        public j0() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: a */
        public void mo473a() {
            BrowserActivity.this.f1("x:addon");
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: b */
        public void mo474b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        public void onDismiss() {
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$k */
    public class RunnableC0124k implements Runnable {
        public RunnableC0124k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.m666Z("nav_call_text_auto_fit(" + BrowserActivity.this.f559z + ")");
        }
    }

    public class k0 extends rf {
        public k0(BrowserActivity browserActivity) {
            super(browserActivity);
        }

        @Override // p000.rf
        /* renamed from: d */
        public void mo685d() {
            rd.m2851M().w0("accept-eula", true);
            BrowserActivity.this.m648H();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$l */
    public class RunnableC0125l implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f586a;

        public RunnableC0125l(String str) {
            this.f586a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.K0(this.f586a);
        }
    }

    public class l0 implements hc.InterfaceC0363b {

        /* renamed from: a */
        public final /* synthetic */ String f588a;

        /* renamed from: com.mmbox.xbrowser.BrowserActivity$l0$a */
        public class RunnableC0126a implements Runnable {
            public RunnableC0126a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = he.m1471k().m1478e() + "/" + l0.this.f588a + "?time=" + System.currentTimeMillis();
                BrowserActivity.this.m666Z("native_call_update_avatar('" + str + "')");
            }
        }

        public l0(String str) {
            this.f588a = str;
        }

        @Override // p000.hc.InterfaceC0363b
        /* renamed from: a */
        public void mo687a(int i) {
            if (i == 0) {
                BrowserActivity.this.runOnUiThread(new RunnableC0126a());
            }
        }

        @Override // p000.hc.InterfaceC0363b
        /* renamed from: b */
        public void mo688b() {
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$m */
    public class DialogC0127m extends sf {
        public DialogC0127m(BrowserActivity browserActivity) {
            super(browserActivity);
        }

        @Override // p000.sf
        /* renamed from: b */
        public void mo689b() {
        }

        @Override // p000.sf
        /* renamed from: c */
        public void mo690c() {
            BrowserActivity.this.finish();
        }
    }

    public class m0 implements Runnable {
        public m0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.C0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$n */
    public class RunnableC0128n implements Runnable {
        public RunnableC0128n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.f536c = false;
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$o */
    public class RunnableC0129o implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f594a;

        public RunnableC0129o(String str) {
            this.f594a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.this.m666Z("native_call_delete_node_by_id(\"" + this.f594a + "\")");
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$p */
    public class DialogC0130p extends nf {

        /* renamed from: e */
        public final /* synthetic */ SQLiteDatabase f596e;

        /* renamed from: f */
        public final /* synthetic */ String f597f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0130p(Context context, SQLiteDatabase sQLiteDatabase, String str) {
            super(context);
            this.f596e = sQLiteDatabase;
            this.f597f = str;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            uh.s0().p0(this.f596e, this.f597f);
            String m2537n = oc.m2537n(this.f597f);
            BrowserActivity.this.m666Z("native_call_delete_node_by_id(\"" + m2537n + "\")");
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$q */
    public class RunnableC0131q implements Runnable {
        public RunnableC0131q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ld m2075p = BrowserActivity.this.f549p.m2075p();
            if (m2075p != null) {
                m2075p.mo813g();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$r */
    public class RunnableC0132r implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f600a;

        /* renamed from: com.mmbox.xbrowser.BrowserActivity$r$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + BrowserActivity.this.getPackageName()));
                BrowserActivity.this.startActivity(intent);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
                rd.m2851M().w0("confirm_not_allow_sd", true);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0132r(String str) {
            this.f600a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m968d(BrowserActivity.M0().v0(), null, String.format(BrowserActivity.M0().getResources().getString(R.string.message_request_sd), this.f600a), BrowserActivity.M0().getResources().getString(R.string.btn_text_set), BrowserActivity.M0().getResources().getString(R.string.btn_text_deny), new a(), true);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$s */
    public class RunnableC0133s implements Runnable {

        /* renamed from: com.mmbox.xbrowser.BrowserActivity$s$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
                rd.m2851M().f2842q = false;
                rd.m2851M().f2841p = false;
                BrowserActivity.this.m661U(false, true);
                rd.m2851M().w0("follow-sys-dark-mode", false);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
                rd.m2851M().w0("notify_flow_system_dark_mode", false);
            }
        }

        public RunnableC0133s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (rd.m2851M().m2880U("notify_flow_system_dark_mode", true)) {
                dd.m965b().m968d(BrowserActivity.M0().v0(), null, BrowserActivity.this.getResources().getString(R.string.message_follow_dark_mode), BrowserActivity.this.getResources().getString(R.string.btn_text_apply), BrowserActivity.this.getResources().getString(R.string.btn_text_cancel), new a(), true);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$t */
    public class ViewOnClickListenerC0134t implements View.OnClickListener {
        public ViewOnClickListenerC0134t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.a0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$u */
    public class ViewOnClickListenerC0135u implements View.OnClickListener {
        public ViewOnClickListenerC0135u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.m666Z("commit_marked_element()");
            BrowserActivity.this.c0();
            BrowserActivity.this.Q0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$v */
    public class RunnableC0136v implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WebView f607a;

        public RunnableC0136v(BrowserActivity browserActivity, WebView webView) {
            this.f607a = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            rd.m2851M().U0(this.f607a);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$w */
    public class ViewOnClickListenerC0137w implements View.OnClickListener {
        public ViewOnClickListenerC0137w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.m666Z("cancel_marked_element()");
            BrowserActivity.this.c0();
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$x */
    public class ViewOnClickListenerC0138x implements View.OnClickListener {
        public ViewOnClickListenerC0138x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.m666Z("adjustment_area()");
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$y */
    public class ViewOnClickListenerC0139y implements View.OnClickListener {
        public ViewOnClickListenerC0139y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.this.m666Z("native_call_select_all_bm()");
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserActivity$z */
    public class ViewOnClickListenerC0140z implements View.OnClickListener {

        /* renamed from: com.mmbox.xbrowser.BrowserActivity$z$a */
        public class a extends nf {
            public a(Context context) {
                super(context);
            }

            @Override // p000.nf
            /* renamed from: b */
            public void mo532b() {
            }

            @Override // p000.nf
            /* renamed from: c */
            public void mo533c() {
                BrowserActivity.this.m666Z("native_call_batch_delete_bm()");
                BrowserActivity.this.d0();
            }
        }

        public ViewOnClickListenerC0140z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new a(BrowserActivity.this).m2364d(BrowserActivity.this.getString(R.string.batch_del_title), BrowserActivity.this.getString(R.string.del_select_item_confrim));
        }
    }

    public static BrowserActivity M0() {
        return f531C;
    }

    /* renamed from: A */
    public void m641A(int i) {
        ld m2075p = this.f549p.m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((WebViewBrowserController) m2075p).r0(i);
    }

    public void A0(int i, boolean z) {
        zh m3761K = zh.m3761K();
        if (i == 0) {
            m3761K.o0();
        } else {
            hi m3774L = m3761K.m3774L("good_for_eye");
            if (m3774L != null && (m3774L instanceof gi)) {
                ((gi) m3774L).m1358P(i);
                zh.m3761K().m3791e("good_for_eye");
            }
        }
        rd.m2851M().D0 = i;
        rd.m2851M().x0("good_for_eye_color", i);
        K1();
    }

    public final void A1() {
        dd.m965b().m972h(M0().v0(), M0().getResources().getString(R.string.message_revert_tabls), M0().getResources().getString(R.string.btn_text_restore), new C0115b());
    }

    /* renamed from: B */
    public void m642B(int i) {
        runOnUiThread(new RunnableC0121h(i));
    }

    public final void B0(Intent intent) {
        Toast makeText;
        String x0 = x0(intent);
        String action = intent.getAction();
        String type = intent.getType();
        int intExtra = intent.getIntExtra("browser_mode", 0);
        if (TextUtils.isEmpty(action)) {
            if (this.f549p.m2080u() == 0) {
                i1(rd.m2851M().m2873L(), true, intExtra);
                return;
            }
            return;
        }
        if (action.equals("android.intent.action.MAIN") || action.equals("android.intent.action.VIEW")) {
            if (!TextUtils.isEmpty(x0)) {
                i1(x0, true, intExtra);
                if (x0.equals("http://www.xbext.com/?source=set-default-browser") && !oc.m2506D(this)) {
                    Toast.makeText(this, "Set default browser failed", 0).show();
                    l1();
                }
            }
        } else if (action.equals("android.intent.action.WEB_SEARCH") || action.equals("android.intent.action.SEARCH")) {
            m656P(intent.getStringExtra("query"), true);
        } else {
            if (!action.equals("android.intent.action.SEND")) {
                makeText = Toast.makeText(this, "not found url data in action:[" + action + "]", 0);
            } else if (!TextUtils.isEmpty(type) && type.startsWith("text/")) {
                String m2993j = sc.m2993j(intent.getStringExtra("android.intent.extra.TEXT"));
                if (m2993j != null) {
                    i1(m2993j, true, intExtra);
                } else {
                    makeText = Toast.makeText(this, "Text not contain valid url:", 1);
                }
            }
            makeText.show();
        }
        if (this.f549p.m2080u() == 0) {
            i1(rd.m2851M().m2873L(), true, intExtra);
        }
    }

    public void B1(String str) {
        runOnUiThread(new e0(str));
    }

    /* renamed from: C */
    public void m643C() {
        new bf(this).show();
    }

    public final void C0() {
    }

    public final void C1() {
    }

    /* renamed from: D */
    public void m644D(int i) {
        rd.m2851M().L0(i);
        v0().setLayoutType(i);
    }

    public void D0(boolean z) {
        this.f556w = z;
    }

    public void D1() {
        ld m2075p = this.f549p.m2075p();
        if (m2075p != null) {
            m2075p.mo821s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (p000.oc.m2508F(r4) != false) goto L4;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m645E(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                }
                rd.m2851M().x0("save_traffic_strategy", i);
                G1();
            }
            rd.m2851M().w0("load_images", false);
            rd.m2851M().x0("save_traffic_strategy", i);
            G1();
        }
        rd.m2851M().w0("load_images", true);
        rd.m2851M().x0("save_traffic_strategy", i);
        G1();
    }

    public void E0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("text/*");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 68);
    }

    public void E1(boolean z) {
        if (z) {
            sd.m3007a().m3015i(19, false);
        }
        rd.m2851M().W0(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m646F() {
        String m2862A;
        View findViewById;
        int i;
        String m2884Z = rd.m2851M().m2884Z();
        if (!m2884Z.equals("auto")) {
            if (m2884Z.equals("portrait")) {
                setRequestedOrientation(1);
            } else {
                i = m2884Z.equals("landscape") ? 0 : -1;
            }
            m2862A = rd.m2851M().m2862A();
            if (m2862A.equals("game") || m2862A.equals("app")) {
                this.f551r.setLayoutType(8193);
                this.f551r.m769O(true);
            } else if (m2862A.equals("browser")) {
                this.f551r.setLayoutType(rd.m2851M().m2866E());
            }
            if (zh.m3761K().m3787Y() && (findViewById = this.f551r.findViewById(R.id.top_content)) != null && v0().getLayoutType() != 8193) {
                findViewById.setVisibility(8);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                if (rd.m2851M().f2820U) {
                    zh.m3761K().m3779Q();
                    return;
                } else {
                    zh.m3761K().m3792f();
                    return;
                }
            }
            return;
        }
        setRequestedOrientation(i);
        m2862A = rd.m2851M().m2862A();
        if (m2862A.equals("game")) {
            if (m2862A.equals("browser")) {
            }
            if (zh.m3761K().m3787Y()) {
                findViewById.setVisibility(8);
            }
            if (Build.VERSION.SDK_INT >= 19) {
            }
        }
        this.f551r.setLayoutType(8193);
        this.f551r.m769O(true);
        if (zh.m3761K().m3787Y()) {
        }
        if (Build.VERSION.SDK_INT >= 19) {
        }
    }

    public void F0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("text/*");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 65);
    }

    public void F1() {
        int i;
        if (rd.m2851M().f2841p) {
            if (rd.m2851M().z0 && rd.m2851M().B0 >= 0) {
                i = rd.m2851M().B0;
                m642B(i);
                return;
            }
            m642B(-1);
        }
        if (rd.m2851M().z0 && rd.m2851M().A0 >= 0) {
            i = rd.m2851M().A0;
            m642B(i);
            return;
        }
        m642B(-1);
    }

    /* renamed from: G */
    public final void m647G() {
        if (nc.m2298A().m2314Q() && rd.m2851M().f2850y) {
            new k0(this).show();
        }
        rd.m2851M().f2850y = false;
    }

    public void G0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("text/*");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 82);
    }

    public void G1() {
        if (l0() != null) {
            int m2080u = l0().m2080u();
            for (int i = 0; i < m2080u; i++) {
                ArrayList<ld> m2079t = l0().m2079t(i);
                for (int i2 = 0; i2 < m2079t.size(); i2++) {
                    ld ldVar = m2079t.get(i2);
                    if (ldVar != null && (ldVar instanceof WebViewBrowserController)) {
                        runOnUiThread(new RunnableC0136v(this, ((WebViewBrowserController) ldVar).z0()));
                    }
                }
            }
        }
    }

    /* renamed from: H */
    public final void m648H() {
        if (m649I(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
            return;
        }
        C0042b.m253c(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 256);
    }

    public boolean H0() {
        String mo810b = l0().m2075p().mo810b();
        return mo810b != null && mo810b.indexOf("article_list_for_xb_readmode") > 0;
    }

    public void H1() {
        this.f553t.removeCallbacks(this.f533B);
        if (this.f559z > 0) {
            this.f553t.postDelayed(this.f533B, 200L);
        }
    }

    /* renamed from: I */
    public final boolean m649I(String[] strArr) {
        for (String str : strArr) {
            if (o0.m2459a(this, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public final void I0() {
        this.f551r = (BrowserFrameLayout) findViewById(R.id.main_root);
        this.f546m = new e1(this, this);
        this.f547n = new be(this, new C0116c());
        this.f552s = this.f551r.findViewById(R.id.top_content);
        this.f551r.setTouchHooker(new C0117d());
        this.f551r.setEventListener(new C0118e());
        ie ieVar = new ie(this);
        this.f555v = ieVar;
        ieVar.m1690n(this.f551r);
        this.f551r.setOverscrollRefreshHandler(this.f555v);
        View findViewById = this.f551r.findViewById(R.id.btn_exit_fullscreen);
        View findViewById2 = this.f551r.findViewById(R.id.btn_fullscreen_menu);
        findViewById.setOnClickListener(new ViewOnClickListenerC0119f());
        findViewById2.setOnClickListener(new ViewOnClickListenerC0120g());
    }

    public void I1() {
        runOnUiThread(new d0());
    }

    /* renamed from: J */
    public void m650J() {
        new jf(this).show();
    }

    public final void J0() {
    }

    public void J1(String str) {
        if (rd.m2851M().f2834i && rd.m2851M().f2840o) {
            if (this.f532A != null) {
                r0().removeCallbacksAndMessages(this.f532A);
            }
            g0 g0Var = new g0(str);
            this.f532A = g0Var;
            r0().postDelayed(g0Var, 300L);
        }
    }

    /* renamed from: K */
    public void m651K() {
        ld m2075p = l0().m2075p();
        if (m2075p instanceof WebViewBrowserController) {
            ((WebViewBrowserController) m2075p).z0().clearCache(false);
        }
    }

    public void K0(String str) {
        ld m2075p = this.f549p.m2075p();
        if (m2075p instanceof WebViewBrowserController) {
            WebView z0 = ((WebViewBrowserController) m2075p).z0();
            if (str.indexOf("//") >= 0 && str.indexOf("\n") > 0) {
                str = uc.m3181b(str);
            }
            if (!str.startsWith("javascript:")) {
                str = "javascript:(function() {" + str + "})()";
            }
            z0.loadUrl(str);
        }
    }

    public void K1() {
        if (l0() != null) {
            int m2080u = l0().m2080u();
            for (int i = 0; i < m2080u; i++) {
                Iterator<ld> it = l0().m2079t(i).iterator();
                while (it.hasNext()) {
                    it.next().mo842m();
                }
            }
        }
    }

    /* renamed from: L */
    public void m652L() {
        new mf(this).show();
    }

    public void L0(String str, String str2, int i) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setData(Uri.parse(str));
        intent.putExtra("browser_mode", i);
        intent.setClassName(this, BrowserActivity.class.getName());
        String m1063a = ee.m1062d().m1063a(str, 0);
        Bitmap m3312d = m1063a != null ? vd.m3309c().m3312d(m1063a) : null;
        if (m3312d == null) {
            m3312d = HomeBrowserController.m829Q(str2, str);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ((ShortcutManager) getSystemService(ShortcutManager.class)).requestPinShortcut(new ShortcutInfo.Builder(this, wc.m3376e(str)).setShortLabel(str2).setLongLabel(str2).setIcon(Icon.createWithBitmap(m3312d)).setIntent(intent).build(), PendingIntent.getBroadcast(this, 0, new Intent(this, (Class<?>) BrowserReceiver.class), 134217728).getIntentSender());
        } else {
            Intent intent2 = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
            intent2.putExtra("android.intent.extra.shortcut.ICON", m3312d);
            intent2.putExtra("android.intent.extra.shortcut.NAME", str2);
            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
            sendBroadcast(intent2);
        }
        Toast.makeText(this, R.string.toast_send_shortcut_to_launcher, 0).show();
    }

    public void L1(String str, String str2, String str3, String str4) {
        Cursor cursor;
        String str5;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        Cursor query = writableDatabase.query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return;
        }
        try {
            if (query.moveToFirst()) {
                long j = query.getLong(query.getColumnIndexOrThrow("_id"));
                int i = query.getInt(query.getColumnIndexOrThrow("type"));
                String string = query.getString(query.getColumnIndexOrThrow("parent"));
                ContentValues contentValues = new ContentValues();
                contentValues.put("url", str2);
                contentValues.put("title", str3);
                contentValues.put("parent", str4);
                cursor = query;
                try {
                    contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
                    writableDatabase.update("bookmark", contentValues, "_id=" + j, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("parent", str2);
                    writableDatabase.update("bookmark", contentValues2, "parent= ?", new String[]{str});
                    if (!string.equals(str4)) {
                        str5 = "native_call_delete_node_by_id(\"" + oc.m2537n(str) + "\")";
                    } else {
                        str5 = "native_call_update_bm_mode(\"" + str3 + "\",\"" + str2 + "\",\"" + str + "\"," + i + ")";
                    }
                    m666Z(str5);
                } catch (Throwable th) {
                    th = th;
                    cursor.close();
                    zi.m3821k().m3825m("syncable_bookmark").m2133p();
                    throw th;
                }
            } else {
                cursor = query;
            }
            cursor.close();
            zi.m3821k().m3825m("syncable_bookmark").m2133p();
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
        }
    }

    /* renamed from: M */
    public boolean m653M() {
        ld m2075p = l0().m2075p();
        if (m2075p != null) {
            return rd.m2851M().f2844s || m2075p.mo817l() == 8;
        }
        return false;
    }

    public void M1() {
        this.f548o.a0();
        this.f548o.c0();
    }

    /* renamed from: N */
    public void m654N(String str) {
        String str2;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        Cursor query = writableDatabase.query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    if (query.getInt(query.getColumnIndexOrThrow("type")) != 1) {
                        writableDatabase.delete("bookmark", "url= ?", new String[]{str});
                        str2 = "native_call_delete_node_by_id(\"" + oc.m2537n(str) + "\")";
                    } else if (this.f539f == 3) {
                        uh.s0().p0(writableDatabase, str);
                        str2 = "native_call_delete_node_by_id(\"" + oc.m2537n(str) + "\")";
                    } else {
                        new DialogC0130p(this, writableDatabase, str).m2364d(getString(R.string.dlg_remove_dir_title), getString(R.string.dlg_remove_dir_confirm));
                    }
                    m666Z(str2);
                }
            } finally {
                query.close();
                zi.m3821k().m3825m("syncable_bookmark").m2133p();
            }
        }
    }

    public boolean N0(String str) {
        Cursor query = uh.s0().getReadableDatabase().query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return true;
                }
            } finally {
                query.close();
            }
        }
        return false;
    }

    /* renamed from: O */
    public void m655O(String str) {
        m656P(str, rd.m2851M().f2846u);
    }

    public void O0(int i) {
        ld m2075p = l0().m2075p();
        String mo810b = m2075p.mo810b();
        if (this.f539f == 1) {
            c0();
            return;
        }
        if (!mo810b.startsWith("http") || !(m2075p instanceof WebViewBrowserController)) {
            Toast.makeText(this, R.string.toast_current_page_not_support_ad_mark, 0).show();
            return;
        }
        ch.m419X().c0(((WebViewBrowserController) m2075p).z0());
        m660T();
        if (i == 0) {
            sd.m3007a().m3015i(17, false);
        } else {
            m666Z("update_element_state()");
        }
    }

    /* renamed from: P */
    public void m656P(String str, boolean z) {
        String replace;
        hb m1460g;
        String str2;
        ge.m1328e().m1332d(str);
        String a02 = rd.m2851M().a0();
        String m2325j = nc.m2298A().m2325j();
        if (m2325j == null) {
            m2325j = "";
        }
        try {
            a02 = a02.replace("%keywords%", URLEncoder.encode(str, "utf-8"));
            replace = a02.replace("%country_code%", m2325j);
        } catch (Exception e) {
            e.printStackTrace();
            replace = a02.replace("%keywords%", str).replace("%country_code%", m2325j);
        }
        if (replace.indexOf("baidu.com") > 0) {
            m1460g = hb.m1460g();
            str2 = "baidu_search_times";
        } else if (replace.indexOf("google") > 0) {
            m1460g = hb.m1460g();
            str2 = "google_search_times";
        } else if (replace.indexOf("bing") > 0) {
            m1460g = hb.m1460g();
            str2 = "bing_search_times";
        } else if (replace.indexOf("yahoo") > 0) {
            m1460g = hb.m1460g();
            str2 = "yh_search_times";
        } else if (replace.indexOf("so.com") > 0 || replace.indexOf("haoso.com") > 0) {
            m1460g = hb.m1460g();
            str2 = "qihu_search_times";
        } else if (replace.indexOf("sogou.com") > 0) {
            m1460g = hb.m1460g();
            str2 = "sogou_search_times";
        } else if (replace.indexOf("sm.cn") > 0) {
            m1460g = hb.m1460g();
            str2 = "sm_search_times";
        } else {
            m1460g = hb.m1460g();
            str2 = "default_search_times";
        }
        m1460g.mo1465e(str2);
        if (z) {
            i1(replace, true, 0);
        } else {
            f1(replace);
        }
        hb.m1460g().mo1465e("do_search_times");
        qi.m2813d().m2817e(4);
        if (rd.m2851M().f2844s) {
            return;
        }
        r0().post(new RunnableC0123j(str));
    }

    public void P0(String str, String str2) {
        String host;
        try {
            if (str2.startsWith("file:///")) {
                return;
            }
            String str3 = "";
            if (!str2.startsWith("x:") && (host = Uri.parse(str2).getHost()) != null) {
                str3 = sc.m2996m(host);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", str);
            contentValues.put("url", str2);
            contentValues.put("host", str3);
            contentValues.put("visits", (Integer) 1);
            contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
            getContentResolver().insert(BrowserProvider.f884c, contentValues);
        } catch (Exception unused) {
        }
    }

    /* renamed from: Q */
    public void m657Q() {
        if (rd.m2851M().m2880U("first-sniff-media", true) && nc.m2298A().m2310M()) {
            new i0(this, "免责声明", "页面中的资源版权归属内容提供方，仅供用户自己学习、研究，未经授权请勿传播含有版权内容,否则将承担法律责任。如果您是版权所有人发现此服务涉及到您的权利请务必联系作者本人，联系方式及详情请点击<a href='https://www.xbext.com/docs/end-user-license-agreement.html#5-%E6%97%A0%E6%8B%85%E4%BF%9D%E5%A3%B0%E6%98%8E'>《无担保声明》</a>进行查看").show();
        } else {
            m666Z("native_call_sniff_media_res(true)");
        }
    }

    public void Q0() {
        ld m2075p = l0().m2075p();
        if (m2075p != null) {
            hb.m1460g().mo1463c("mark_ad_times", "mark_ad_host", sc.m3003t(m2075p.mo810b()));
        }
    }

    /* renamed from: R */
    public void m658R() {
        this.f539f = 2;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mark_toolbar_container);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout linearLayout2 = (LinearLayout) zh.m3761K().m3793g();
        ((Button) linearLayout2.findViewById(R.id.toolbar_btn_ok)).setOnClickListener(new ViewOnClickListenerC0134t());
        linearLayout.addView(linearLayout2, layoutParams);
        v0().m791z();
        Toast.makeText(this, R.string.toast_adjust_order, 1).show();
    }

    public final void R0(String str) {
        long j;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        Cursor query = writableDatabase.query("search_his", th.f3094i, "key_words= ?", new String[]{str.trim()}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    j = query.getLong(query.getColumnIndexOrThrow("_id"));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("search_times", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("search_times")) + 1));
                    contentValues.put("last_search", Long.valueOf(System.currentTimeMillis()));
                    writableDatabase.update("search_his", contentValues, "_id=" + j, null);
                } else {
                    j = -1;
                }
            } finally {
                query.close();
            }
        } else {
            j = -1;
        }
        if (j == -1) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("key_words", str);
            contentValues2.put("last_search", Long.valueOf(System.currentTimeMillis()));
            contentValues2.put("search_times", (Integer) 1);
            writableDatabase.insert("search_his", null, contentValues2);
        }
    }

    /* renamed from: S */
    public void m659S(int i) {
        if (i == 2 || i == 4 || i == 128 || i == 256 || i == 16) {
            zh.m3761K().m3780R(true);
        }
        if (i != 16 && i != 64) {
            if (i == 4) {
                v0().setLayoutType(16390);
                if (getRequestedOrientation() == 0) {
                    return;
                }
            } else if (i == 256) {
                v0().setLayoutType(16391);
                if (getRequestedOrientation() == 0) {
                    return;
                }
            } else if (i == 2) {
                v0().setLayoutType(16390);
                if (getRequestedOrientation() == 1) {
                    return;
                }
            } else if (i == 128) {
                v0().setLayoutType(16390);
                return;
            } else {
                if (i != 1) {
                    return;
                }
                v0().setLayoutType(8195);
                if (getRequestedOrientation() == 1) {
                    return;
                }
            }
            setRequestedOrientation(0);
            return;
        }
        v0().setLayoutType(16391);
        if (getRequestedOrientation() == 1) {
            return;
        }
        setRequestedOrientation(1);
    }

    public final void S0(boolean z) {
        rd.m2851M().f2851z = z;
        rd.m2851M().w0("normal_exit", z);
    }

    /* renamed from: T */
    public void m660T() {
        this.f539f = 1;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mark_toolbar_container);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout linearLayout2 = (LinearLayout) zh.m3761K().m3802p();
        ((Button) linearLayout2.findViewById(R.id.toolbar_btn_mark)).setOnClickListener(new ViewOnClickListenerC0135u());
        ((Button) linearLayout2.findViewById(R.id.toolbar_btn_cancel)).setOnClickListener(new ViewOnClickListenerC0137w());
        ((Button) linearLayout2.findViewById(R.id.btn_adj_area)).setOnClickListener(new ViewOnClickListenerC0138x());
        linearLayout.addView(linearLayout2, layoutParams);
        v0().m791z();
    }

    public void T0(int i, String str, String str2) {
        StringBuilder sb;
        String sb2;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        Cursor query = writableDatabase.query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    long j = query.getLong(query.getColumnIndexOrThrow("_id"));
                    if (query.getString(query.getColumnIndexOrThrow("parent")).equals(str2)) {
                        sb2 = "native_call_set_cut_sate(\"" + oc.m2537n(str) + "\",false)";
                    } else {
                        int i2 = query.getInt(query.getColumnIndexOrThrow("type"));
                        String string = query.getString(query.getColumnIndexOrThrow("title"));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("parent", str2);
                        writableDatabase.update("bookmark", contentValues, "_id=" + j, null);
                        String m2537n = oc.m2537n(str);
                        if (i == 0) {
                            sb = new StringBuilder();
                            sb.append("native_call_add_bm_node(\"");
                            sb.append(m2537n);
                            sb.append("\",\"");
                            sb.append(string);
                            sb.append("\",\"");
                            sb.append(str);
                            sb.append("\",");
                            sb.append(i2);
                            sb.append(")");
                        } else {
                            sb = new StringBuilder();
                            sb.append("native_call_delete_node_by_id(\"");
                            sb.append(m2537n);
                            sb.append("\")");
                        }
                        sb2 = sb.toString();
                    }
                    m666Z(sb2);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: U */
    public void m661U(boolean z, boolean z2) {
        if (z2) {
            rd.m2851M().w0("enter-night-mode", z);
        }
        if (z) {
            getWindow().setBackgroundDrawableResource(R.drawable.black);
            zh.m3761K().m3791e("night");
            rd.m2851M().f2841p = true;
            rd.m2851M().x0("last_good_for_eye_color", rd.m2851M().D0);
            rd.m2851M().m2891n();
            if (rd.m2851M().z0) {
                m642B(rd.m2851M().B0);
            } else {
                m642B(-1);
            }
            if (z2) {
                m674t();
            }
        } else {
            getWindow().setBackgroundDrawableResource(R.drawable.white);
            rd.m2851M().f2841p = false;
            int m2878S = rd.m2851M().m2878S("last_good_for_eye_color", rd.m2851M().D0);
            if (m2878S != 0) {
                A0(m2878S, true);
            } else {
                zh.m3761K().o0();
            }
            m642B(-1);
        }
        G1();
        K1();
        zh.m3761K().m3792f();
    }

    public void U0(NetworkInfo.State state) {
        if (state != NetworkInfo.State.CONNECTED) {
            if (state == NetworkInfo.State.DISCONNECTED) {
                pd.m2624s().m2659z();
                return;
            }
            return;
        }
        r0().postDelayed(new f0(), 200L);
        int m2080u = l0().m2080u();
        for (int i = 0; i < m2080u; i++) {
            ArrayList<ld> m2079t = l0().m2079t(i);
            for (int i2 = 0; i2 < m2079t.size(); i2++) {
                ld ldVar = m2079t.get(i2);
                if (ldVar != null && (ldVar instanceof WebViewBrowserController)) {
                    ((WebViewBrowserController) ldVar).z0().setNetworkAvailable(true);
                }
            }
        }
    }

    /* renamed from: V */
    public void m662V(boolean z) {
        m663W(z, true);
    }

    public void V0() {
        r0().postDelayed(new RunnableC0133s(), 200L);
    }

    /* renamed from: W */
    public void m663W(boolean z, boolean z2) {
        vh m732z;
        Drawable mo826y;
        if (z2) {
            rd.m2851M().f2844s = z;
            rd.m2851M().w0("enter-private-mode", z);
            int m2080u = l0().m2080u();
            for (int i = 0; i < m2080u; i++) {
                ArrayList<ld> m2079t = l0().m2079t(i);
                for (int i2 = 0; i2 < m2079t.size(); i2++) {
                    ld ldVar = m2079t.get(i2);
                    if (ldVar != null && (ldVar instanceof WebViewBrowserController)) {
                        WebView z0 = ((WebViewBrowserController) ldVar).z0();
                        rd m2851M = rd.m2851M();
                        WebSettings settings = z0.getSettings();
                        if (z) {
                            m2851M.m2900w(settings);
                        } else {
                            m2851M.C0(settings);
                        }
                    }
                }
            }
        } else {
            ld m2075p = l0().m2075p();
            if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
                WebView z02 = ((WebViewBrowserController) m2075p).z0();
                rd m2851M2 = rd.m2851M();
                WebSettings settings2 = z02.getSettings();
                if (z) {
                    m2851M2.m2900w(settings2);
                } else {
                    m2851M2.C0(settings2);
                }
            }
        }
        if (!z) {
            ld m2075p2 = l0().m2075p();
            if (m2075p2 == null) {
                return;
            }
            m732z = k0().m732z();
            mo826y = m2075p2.mo826y(0);
        } else if (!z2) {
            k0().m732z().m3338X(getResources().getDrawable(R.drawable.ic_fav_incognito));
            return;
        } else {
            m732z = k0().m732z();
            mo826y = getResources().getDrawable(R.drawable.ic_fav_incognito);
        }
        m732z.m3337W(mo826y);
    }

    public void W0() {
        dd.m965b().m973i(M0().v0(), M0().getResources().getString(R.string.message_need_qr_scan_addon), M0().getResources().getString(R.string.btn_text_install), new j0(), false);
    }

    /* renamed from: X */
    public void m664X() {
        zh.m3761K().m3779Q();
        rd.m2851M().f2820U = true;
        rd.m2851M().w0("enter_fullscreen_mode", true);
    }

    public void X0(boolean z) {
        ld m2075p = this.f549p.m2075p();
        if (m2075p instanceof WebViewBrowserController) {
            ((WebViewBrowserController) m2075p).H0(z);
            Log.i("jslog", ">>>>>> select state changed " + z);
        }
    }

    /* renamed from: Y */
    public void m665Y() {
        sd.m3007a().m3015i(21, false);
        this.f539f = 3;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mark_toolbar_container);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout linearLayout2 = (LinearLayout) View.inflate(this, R.layout.toolbar_layout_bm_multi_sel, null);
        ((Button) linearLayout2.findViewById(R.id.select_all_bm)).setOnClickListener(new ViewOnClickListenerC0139y());
        ((Button) linearLayout2.findViewById(R.id.delete_bookmarks)).setOnClickListener(new ViewOnClickListenerC0140z());
        ((Button) linearLayout2.findViewById(R.id.cut_bookmarks)).setOnClickListener(new a0());
        ((Button) linearLayout2.findViewById(R.id.toolbar_btn_cancel)).setOnClickListener(new b0());
        linearLayout.addView(linearLayout2, layoutParams);
        v0().m791z();
    }

    public void Y0() {
        runOnUiThread(new h0());
    }

    /* renamed from: Z */
    public void m666Z(String str) {
        runOnUiThread(new RunnableC0125l(str));
    }

    public void Z0() {
        ld m2075p = this.f549p.m2075p();
        if (m2075p instanceof WebViewBrowserController) {
            ((WebViewBrowserController) m2075p).O0();
        }
    }

    @Override // p000.lb.InterfaceC0439a
    /* renamed from: a */
    public void mo667a(mb mbVar) {
        if (mbVar instanceof ld) {
            this.f554u.add(((ld) mbVar).mo810b());
        }
    }

    public void a0() {
        this.f539f = 0;
        v0().m755A(rd.m2851M().m2866E());
    }

    public void a1() {
        m666Z("function showDevTool(){if(typeof eruda != 'undefined') {try{eruda.init();eruda.add(erudaDom);eruda.show(\"elements\");eruda.show();if(CURRENT_ELEMENT){var element=eruda.get(\"elements\");element.set(CURRENT_ELEMENT)}}catch(e){mbrowser.showToast(\"Unable to open the developer module.\")}}else{mbrowser.showToast(\"Unable to open the developer module.\")}}!(function(){if(typeof eruda!=\"undefined\"){showDevTool()}else{var script=document.createElement(\"script\");script.src=\"/" + od.f2481b + "/lib.eruda.main\";document.body.appendChild(script);var scriptDom=document.createElement(\"script\");scriptDom.src=\"/" + od.f2481b + "/lib.eruda.dom\";document.body.appendChild(scriptDom);script.onload=function(){showDevTool()}}})();");
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Locale locale = Locale.getDefault();
        if (Build.VERSION.SDK_INT >= 25) {
            String str = rd.m2851M().d0;
            if (!TextUtils.isEmpty(str) && !locale.toLanguageTag().equals(str)) {
                int indexOf = str.indexOf("-");
                Locale locale2 = indexOf < 0 ? new Locale(str) : new Locale(str.substring(0, indexOf), str.substring(indexOf + 1));
                Configuration configuration = context.getResources().getConfiguration();
                configuration.setLocale(locale2);
                super.attachBaseContext(context.createConfigurationContext(configuration));
                return;
            }
        }
        super.attachBaseContext(context);
    }

    @Override // p000.lb.InterfaceC0439a
    /* renamed from: b */
    public void mo668b() {
        this.f548o.m732z().m3329M();
    }

    public void b0() {
        S0(true);
        if (rd.m2851M().f2808I) {
            new DialogC0127m(this).show();
        } else {
            finish();
        }
    }

    public void b1(String str) {
        if (l0().m2075p() instanceof HomeBrowserController) {
            f1(str);
        } else {
            i1(str, true, 0);
        }
    }

    @Override // p000.lb.InterfaceC0439a
    /* renamed from: c */
    public void mo669c(mb mbVar) {
        this.f548o.mo694C(mbVar);
        this.f556w = false;
    }

    public void c0() {
        this.f539f = 0;
        v0().m755A(rd.m2851M().m2866E());
        id.d0().m1663r(true);
    }

    public void c1() {
        f1("market://details?id=" + getPackageName());
        hb.m1460g().mo1465e("go_to_review_btn_click");
    }

    @Override // p000.lb.InterfaceC0439a
    /* renamed from: d */
    public void mo670d() {
        this.f548o.m732z().m3329M();
    }

    public void d0() {
        r0().postDelayed(new c0(), 200L);
    }

    public final void d1(String str) {
        if (str == null) {
            Toast.makeText(this, "Can't recognize the Qr-code", 0).show();
            return;
        }
        if (vh.m3323O(str)) {
            m655O(str);
        } else {
            f1(str);
        }
        Toast.makeText(this, R.string.copied_to_clipboard, 1).show();
        oc.m2530g(this, str);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.isLongPress() && m676v()) {
            k0().mo702L();
            return true;
        }
        if (!rd.m2851M().f2806G) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyCode == 24) {
            if (!rd.m2851M().f2806G) {
                return super.dispatchKeyEvent(keyEvent);
            }
            super.dispatchKeyEvent(keyEvent);
            return true;
        }
        if (keyCode == 25 && rd.m2851M().f2806G) {
            super.dispatchKeyEvent(keyEvent);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f541h) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e0() {
        zd.m3742o().m3746l();
        k0().mo723o();
    }

    public void e1() {
        String mo810b = l0().m2075p().mo810b();
        if (!mo810b.startsWith("http")) {
            Toast.makeText(this, R.string.toast_not_support_this_operation, 0).show();
            return;
        }
        String host = Uri.parse(mo810b).getHost();
        i1("x:site?host=" + host + "&top_domain=" + sc.m2996m(host), true, 0);
    }

    public void f0() {
        rd.m2851M().f2820U = false;
        zh.m3761K().i0();
        rd.m2851M().w0("enter_fullscreen_mode", false);
    }

    public void f1(String str) {
        g1(str, null, l0().m2075p() != null ? l0().m2075p().mo817l() : 0, rd.m2851M().e0);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (rd.m2851M().t0) {
            if (rd.m2851M().m2880U("clean_web_cookies_checked", false)) {
                rd.m2851M().m2894q();
            }
            if (rd.m2851M().m2880U("clean_history_checked", false)) {
                uh.s0().m3223X();
            }
            if (rd.m2851M().m2880U("clean_search_his_checked", false)) {
                uh.s0().m3225Z();
            }
            if (rd.m2851M().m2880U("clean_form_data_checked", false)) {
                rd.m2851M().m2890m();
            }
            rd.m2851M().m2892o(true);
        }
        Log.i("save-state", "destory xbrowser .....");
    }

    public void g0(String str) {
        Intent intent;
        try {
            Uri parse = Uri.parse(str);
            String host = parse.getHost();
            if (str.startsWith("app://")) {
                intent = new Intent("android.intent.action.MAIN");
                intent.setComponent(new ComponentName(host, parse.getLastPathSegment()));
            } else if (str.startsWith("market://")) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                String m2516N = oc.m2516N(this, nc.m2298A().m2323h());
                if (m2516N != null) {
                    intent.setPackage(m2516N);
                }
            } else {
                if (str.startsWith("intent://")) {
                    try {
                        Intent parseUri = Intent.parseUri(str, 1);
                        parseUri.addCategory("android.intent.category.BROWSABLE");
                        parseUri.setComponent(null);
                        startActivity(parseUri);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
            }
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void g1(String str, ld ldVar, int i, boolean z) {
        ld m2342a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (ldVar == null) {
            ldVar = this.f549p.m2075p();
        }
        if (ldVar == null || z) {
            m2342a = this.f550q.m2342a(str);
            if (m2342a == null) {
                Log.i("browser", "forward url to other app:" + str);
                return;
            }
            m2342a.mo800C(i);
            this.f549p.m2065f(m2342a);
            if (ldVar != null) {
                m2342a.mo801E(ldVar.mo810b());
            }
        } else {
            if (ldVar.mo819o(str)) {
                ldVar.mo802F(str);
                return;
            }
            int m2083x = this.f549p.m2083x(ldVar);
            m2342a = this.f550q.m2342a(str);
            if (m2342a == null) {
                Log.i("browser", "forward url to other app:" + str);
                g0(str);
                return;
            }
            m2342a.mo800C(i);
            this.f549p.m2066g(m2342a, m2083x);
        }
        m2342a.mo802F(str);
    }

    public String h0(String str) {
        int i;
        if (str.equals("go_to_top")) {
            i = R.string.web_str_action_goto_top;
        } else if (str.equals("go_to_bottom")) {
            i = R.string.web_str_action_goto_bottom;
        } else if (str.equals("search")) {
            i = R.string.web_str_action_do_search;
        } else if (str.equals("refresh")) {
            i = R.string.web_str_action_do_refresh;
        } else if (str.equals("new_tab")) {
            i = R.string.web_str_action_new_tab;
        } else if (str.equals("remove_tabs")) {
            i = R.string.web_str_action_remove_tabs;
        } else if (str.equals("close_tab")) {
            i = R.string.web_str_action_close_current_tab;
        } else if (str.equals("revert_tab")) {
            i = R.string.web_str_action_revert_closed_tab;
        } else if (str.equals("next_tab")) {
            i = R.string.web_str_action_next_tab;
        } else if (str.equals("previous_tab")) {
            i = R.string.web_str_action_previous_tab;
        } else if (str.equals("add_to_bm")) {
            i = R.string.web_str_action_add_to_bm;
        } else if (str.equals("copy_url")) {
            i = R.string.web_str_action_copy_url;
        } else if (str.equals("toggle_fullscreen")) {
            i = R.string.web_str_action_toggle_fullscreen;
        } else if (str.equals("open_bookmark")) {
            i = R.string.web_str_action_open_bm;
        } else if (str.equals("open_history")) {
            i = R.string.web_str_action_open_his;
        } else {
            if (!str.equals("switch_search_engine")) {
                return str.equals("not_set") ? getString(R.string.web_str_action_do_nothing) : getString(R.string.web_str_action_do_nothing);
            }
            i = R.string.web_str_action_switch_search;
        }
        return getString(i);
    }

    public void h1(String str, boolean z) {
        g1(str, null, l0().m2075p() != null ? l0().m2075p().mo817l() : 0, z);
    }

    public AbsBrowserController i0() {
        return (AbsBrowserController) l0().m2075p();
    }

    public void i1(String str, boolean z, int i) {
        if (this.f549p.m2080u() > 1024) {
            Toast.makeText(this, "open too many tabs", 0).show();
            return;
        }
        ld m2075p = this.f549p.m2075p();
        ld m2342a = this.f550q.m2342a(str);
        if (m2342a == null) {
            g0(str);
            return;
        }
        m2342a.mo800C(i);
        if (m2075p != null) {
            m2342a.mo801E(m2075p.mo810b());
        }
        m2342a.mo802F(str);
        this.f549p.m2072m(m2342a, z);
        if (z) {
            return;
        }
        this.f548o.a0();
        Toast.makeText(this, R.string.toast_open_in_bg, 0).show();
    }

    public String j0(String str, String str2) {
        if (!str.startsWith("blob")) {
            return "javascript: console.log('It is not a Blob URL');";
        }
        return "javascript: var xhr = new XMLHttpRequest();xhr.open('GET', '" + str + "', true);xhr.setRequestHeader('Content-type','" + str2 + "');xhr.responseType = 'blob';xhr.onload = function(e) {    if (this.status == 200) {        var blobPdf = this.response;        var reader = new FileReader();        reader.readAsDataURL(blobPdf);        reader.onloadend = function() {            base64data = reader.result;            mbrowser.getBase64FromBlobData(base64data);        }    }};xhr.send();";
    }

    public final String j1(Intent intent) {
        Uri data = intent.getData();
        return "file".equalsIgnoreCase(data.getScheme()) ? data.getPath() : Build.VERSION.SDK_INT >= 19 ? oc.m2542s(this, data) : oc.m2544u(this, data);
    }

    public BrowserActivityDelegate k0() {
        return this.f548o;
    }

    public void k1() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("application/*");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 66);
    }

    public md l0() {
        return this.f549p;
    }

    public void l1() {
        runOnUiThread(new RunnableC0131q());
    }

    public int m0() {
        return this.f543j;
    }

    public void m1(boolean z) {
        String str;
        String str2;
        ld m2075p = l0().m2075p();
        if (m2075p != null) {
            String mo810b = m2075p.mo810b();
            if (mo810b.indexOf("baidu.com") <= 0 && mo810b.indexOf("sogou.com") <= 0 && mo810b.indexOf("douban.com") <= 0) {
                m2075p.mo813g();
                return;
            }
            if (z) {
                str = "(m|3g|mobile|wap)\\.";
                str2 = "www.";
            } else {
                str = "(www)\\.";
                str2 = "m.";
            }
            f1(mo810b.replaceFirst(str, str2));
        }
    }

    public int n0() {
        return this.f542i;
    }

    public void n1(String str, String str2) {
        getContentResolver().delete(BrowserProvider.f884c, "url = ?", new String[]{str});
        runOnUiThread(new RunnableC0129o(str2));
    }

    public String o0() {
        ld m2075p = l0().m2075p();
        if (m2075p != null) {
            return m2075p.mo810b();
        }
        return null;
    }

    public void o1(String str) {
        runOnUiThread(new RunnableC0132r(str));
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        ld m2075p;
        boolean m2880U = rd.m2851M().m2880U("auto-cut-home-bg-img", false);
        try {
            if (i != 32) {
                if (i == 48) {
                    if (i2 != -1) {
                        return;
                    }
                    String j1 = j1(intent);
                    String str = nc.m2298A().m2338w() + "/1092658100";
                    qc.m2776c(new File(j1), new File(str));
                    oc.m2514L(this, j1, str, getWindow().getDecorView().getWidth(), getWindow().getDecorView().getHeight());
                    if (!qc.m2785l(str)) {
                        Toast.makeText(this, "set home page failed", 0).show();
                        return;
                    }
                    zh.m3761K().f0(str);
                    m2075p = l0().m2075p();
                    if (!(m2075p instanceof HomeBrowserController)) {
                        return;
                    }
                } else if (i == 73) {
                    if (i2 != -1) {
                        return;
                    }
                    String str2 = nc.m2298A().m2338w() + "/1092658100";
                    if (!qc.m2785l(str2)) {
                        return;
                    }
                    zh.m3761K().f0(str2);
                    m2075p = l0().m2075p();
                    if (!(m2075p instanceof HomeBrowserController)) {
                        return;
                    }
                } else {
                    if (i == 81) {
                        String p0 = p0();
                        if (i2 != -1 || TextUtils.isEmpty(p0)) {
                            return;
                        }
                        m666Z("native_call_update_item('" + oc.m2537n(p0) + "')");
                        return;
                    }
                    if (i == 64) {
                        if (i2 == -1) {
                            String p02 = p0();
                            if (TextUtils.isEmpty(p02)) {
                                return;
                            }
                            String j12 = j1(intent);
                            String m1063a = ee.m1062d().m1063a(p02, 9);
                            qc.m2776c(new File(j12), new File(m1063a));
                            if (m2880U) {
                                oc.m2514L(this, j12, m1063a, 220, 220);
                                return;
                            } else {
                                p1(m1063a, 220, 220, 81);
                                return;
                            }
                        }
                        return;
                    }
                    if (i == 67) {
                        if (i2 == -1) {
                            String j13 = j1(intent);
                            String m1063a2 = ee.m1062d().m1063a(cj.m496z().m498B().m339K(), 1);
                            qc.m2776c(new File(j13), new File(m1063a2));
                            if (m2880U) {
                                oc.m2514L(this, j13, m1063a2, 256, 256);
                                return;
                            } else {
                                p1(m1063a2, 256, 256, 80);
                                return;
                            }
                        }
                        return;
                    }
                    if (i == 80) {
                        if (i2 == -1) {
                            String m1063a3 = ee.m1062d().m1063a(cj.m496z().m498B().m339K(), 1);
                            String str3 = he.m1471k().m1496x() + "?target=avatars";
                            String str4 = wc.m3376e(cj.m496z().m498B().m339K()) + ".png";
                            hc.m1469a().m1470b(m1063a3, str4, "image/png", str3, new l0(str4));
                            return;
                        }
                        return;
                    }
                    if (i == 65) {
                        if (i2 == -1) {
                            Toast.makeText(this, R.string.toast_import_bookmark, 0).show();
                            if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
                                qi.m2813d().m2820h(System.currentTimeMillis(), 22, "file://" + j1(intent), null);
                            } else {
                                qi.m2813d().m2820h(System.currentTimeMillis(), 22, intent.getDataString(), null);
                            }
                            zi.m3821k().m3825m("syncable_bookmark").m2133p();
                            return;
                        }
                        return;
                    }
                    if (i == 68) {
                        if (i2 == -1) {
                            id.d0().s0(j1(intent));
                            return;
                        }
                        return;
                    }
                    if (i == 82) {
                        if (i2 == -1) {
                            ch.m419X().m448Z(j1(intent));
                            return;
                        }
                        return;
                    }
                    if (i == 66) {
                        if (i2 == -1) {
                            String j14 = j1(intent);
                            if (TextUtils.isEmpty(j14)) {
                                return;
                            }
                            cj.m496z().m507K(j14);
                            return;
                        }
                        return;
                    }
                    if (i == 69) {
                        return;
                    }
                    if (i == 70) {
                        if (i2 != -1 || intent == null) {
                            return;
                        }
                        stringExtra = intent.getStringExtra("result");
                        oc.m2530g(this, stringExtra);
                    } else {
                        if (i != 71) {
                            if (i == 72) {
                                if (i2 == -1) {
                                    Uri data = intent.getData();
                                    String type = intent.getType();
                                    Intent intent2 = new Intent("android.intent.action.VIEW");
                                    intent2.addFlags(1);
                                    intent2.setDataAndType(data, type);
                                    startActivity(intent2);
                                    return;
                                }
                                return;
                            }
                            if (i != -1 && i2 == -1) {
                                ld m2075p2 = l0().m2075p();
                                if (m2075p2 instanceof WebViewBrowserController) {
                                    WebViewBrowserController webViewBrowserController = (WebViewBrowserController) m2075p2;
                                    if (Build.VERSION.SDK_INT >= 21) {
                                        webViewBrowserController.M0(intent, i2, i);
                                        return;
                                    } else {
                                        webViewBrowserController.L0(intent, i2, i);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (i2 != -1 || intent == null) {
                            return;
                        } else {
                            stringExtra = intent.getStringExtra("SCAN_RESULT");
                        }
                    }
                }
                ((HomeBrowserController) m2075p).mo842m();
                return;
            }
            if (i2 != 0 || intent == null) {
                return;
            } else {
                stringExtra = intent.getStringExtra("result");
            }
            d1(stringExtra);
        } catch (Exception unused) {
            Toast.makeText(this, "unknown error", 0).show();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = configuration.uiMode & 48;
        if (i != 16) {
            if (i == 32 && !rd.m2851M().f2841p && (rd.m2851M().m2880U("notify_flow_system_dark_mode", true) || (rd.m2851M().f2842q && !rd.m2851M().f2841p))) {
                m661U(true, false);
                V0();
            }
        } else if (rd.m2851M().f2842q && rd.m2851M().f2841p && !rd.m2851M().m2880U("enter-night-mode", false)) {
            m661U(false, false);
        }
        rd.m2851M().m2884Z().equals("auto");
        zh.m3761K().m3792f();
        l0().m2075p().onConfigurationChanged(configuration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0160, code lost:
    
        A1();
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012d  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        BrowserActivityDelegate padBrowserActivtyDelegate;
        super.onCreate(bundle);
        oc.m2511I("Browser Activity create");
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(this);
        f531C = this;
        this.f544k = (int) getResources().getDimension(R.dimen.swipe_slop);
        if (rd.m2851M().r0) {
            getWindow().addFlags(128);
        }
        J0();
        xd.m3515i().m3529o(this);
        ic.m1611d().m1615e(this);
        zh.m3761K().m3782T(this);
        sd.m3007a().m3009c(this);
        id.d0().u0(this);
        ch.m419X().a0();
        ge.m1328e().m1337j();
        pd.m2624s().m2654u(this);
        oe.m2550g().m2557h(this);
        ud.m3191e().m3196f(this);
        wd.m3379k().m3389m(this);
        ad.m59b().m61c(this);
        cd.m405g().m410i(this);
        fc.m1166b().m1170e(this);
        WebIconDatabase.getInstance().open(getDir("icons", 0).getPath());
        int i = this.f534a;
        if (i != 0) {
            if (i == 1) {
                padBrowserActivtyDelegate = new PadBrowserActivtyDelegate(this);
            }
            this.f548o.mo695E(bundle);
            I0();
            if (rd.m2851M().m2880U("show_splash", false)) {
                C1();
                r0().postDelayed(new m0(), 1500L);
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.main_content);
            m646F();
            md mdVar = new md(this, frameLayout);
            this.f549p = mdVar;
            mdVar.m2064N(this);
            oc.m2509G();
            if (rd.m2851M().F0 != 0) {
                if ((rd.m2851M().f2844s && !rd.m2851M().f2851z) || !rd.m2851M().f2844s) {
                    this.f549p.m2058H(rd.m2851M().m2881V());
                }
            } else if (rd.m2851M().F0 == 1 && !rd.m2851M().f2844s) {
                if ((r6 = rd.m2851M().m2878S("num_tabs", 0)) == 1) {
                }
            }
            w1();
            B0(getIntent());
            M1();
            Looper.myQueue().addIdleHandler(new C0114a(this));
            rd.m2851M().w0("is_first_startup", false);
            F1();
            m647G();
            S0(false);
            mc.m2237i(this);
        }
        padBrowserActivtyDelegate = new PhoneBrowserActivtyDelegate(this);
        this.f548o = padBrowserActivtyDelegate;
        this.f548o.mo695E(bundle);
        I0();
        if (rd.m2851M().m2880U("show_splash", false)) {
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.main_content);
        m646F();
        md mdVar2 = new md(this, frameLayout2);
        this.f549p = mdVar2;
        mdVar2.m2064N(this);
        oc.m2509G();
        if (rd.m2851M().F0 != 0) {
        }
        w1();
        B0(getIntent());
        M1();
        Looper.myQueue().addIdleHandler(new C0114a(this));
        rd.m2851M().w0("is_first_startup", false);
        F1();
        m647G();
        S0(false);
        mc.m2237i(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (rd.m2851M().f2851z) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        int i = this.f542i;
        if (i == 4 || i == 4 || i == 1) {
            return false;
        }
        this.f557x = (int) motionEvent.getY();
        return k0().mo729w(rd.m2851M().m2872K("double_click_blank"));
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int abs;
        if (!rd.m2851M().p0 || dd.m965b().m967c() || !v0().m763I((int) motionEvent.getX(), (int) motionEvent.getY()) || (abs = (int) Math.abs(motionEvent2.getX() - motionEvent.getX())) <= ((int) Math.abs(motionEvent2.getY() - motionEvent.getY())) || abs <= this.f544k) {
            return false;
        }
        if (motionEvent.getX() < motionEvent2.getX()) {
            l0().m2054D();
            return true;
        }
        if (motionEvent.getX() <= motionEvent2.getX()) {
            return true;
        }
        l0().m2053C();
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ld m2075p = this.f549p.m2075p();
        if (m2075p == null) {
            return super.onKeyDown(i, keyEvent);
        }
        if (m2075p.onKeyDown(i, keyEvent)) {
            return true;
        }
        if (i != 4) {
            if (i == 84) {
                return true;
            }
            if (i == 82) {
                this.f548o.mo709S();
                return true;
            }
            if ((i != 25 && i != 24) || !rd.m2851M().f2806G) {
                return false;
            }
            if (keyEvent.getRepeatCount() == 0) {
                keyEvent.startTracking();
            }
            return true;
        }
        if (this.f551r.m789x()) {
            return true;
        }
        r0().postDelayed(new RunnableC0128n(), this.f535b);
        if (!m2075p.mo840d().onKeyDown(i, keyEvent)) {
            if (m2075p.mo825x()) {
                m2075p.mo803G();
                return true;
            }
            if (m676v()) {
                y0();
                return true;
            }
            if (l0().m2080u() > 1) {
                boolean m2880U = rd.m2851M().m2880U("close-tab-in-order", false);
                lb<T>.C0440b m2077r = this.f549p.m2077r();
                if (m2880U || TextUtils.isEmpty(m2077r.f2102b) || this.f549p.m2081v(m2077r.f2102b) < 0) {
                    this.f548o.mo723o();
                } else {
                    this.f549p.m2062L(m2077r.f2102b);
                    l0().m2057G(m2077r.m2099n());
                    k0().a0();
                }
                return true;
            }
            if (!this.f536c && !rd.m2851M().f2808I) {
                this.f536c = true;
                if (this.f542i == 0) {
                    Toast.makeText(this, R.string.toast_repeat_to_exit, 0).show();
                } else {
                    if (!rd.m2851M().f2819T) {
                        return super.onKeyDown(i, keyEvent);
                    }
                    this.f549p.m2077r().m2093h();
                    f1(rd.m2851M().m2873L());
                }
                return false;
            }
            b0();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        this.f537d = true;
        if (rd.m2851M().f2806G) {
            ld m2075p = this.f549p.m2075p();
            WebViewBrowserController webViewBrowserController = null;
            if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
                webViewBrowserController = (WebViewBrowserController) m2075p;
            }
            if (webViewBrowserController != null) {
                if (i == 25) {
                    webViewBrowserController.z0().pageDown(true);
                    return true;
                }
                if (i == 24) {
                    webViewBrowserController.z0().pageUp(true);
                    return true;
                }
            }
        }
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.f537d && rd.m2851M().f2806G) {
            ld m2075p = this.f549p.m2075p();
            WebViewBrowserController webViewBrowserController = null;
            if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
                webViewBrowserController = (WebViewBrowserController) m2075p;
            }
            if (webViewBrowserController != null) {
                if (i == 25) {
                    ((ne) webViewBrowserController.z0()).m2355k();
                    return true;
                }
                if (i == 24) {
                    ((ne) webViewBrowserController.z0()).m2356l();
                    return true;
                }
            }
        }
        this.f537d = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ld m2075p = l0().m2075p();
        if ((m2075p instanceof WebViewBrowserController) && m2075p.mo817l() == 0) {
            WebView z0 = ((WebViewBrowserController) m2075p).z0();
            if ((z0 instanceof ne) && ((ne) z0).f2349e) {
                this.f551r.showContextMenuForChild(z0);
            }
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        B0(intent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        hb.m1460g().mo1461a();
        ld m2075p = this.f549p.m2075p();
        if (m2075p != null) {
            m2075p.mo815j();
        }
        s1();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 256) {
            if (o0.m2459a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                nc.m2298A().m2315R(true);
                l1();
                return;
            }
            if (nc.m2298A().m2316a()) {
                nc.m2298A().m2315R(false);
                l1();
            }
            if (rd.m2851M().m2880U("confirm_not_allow_sd", false)) {
                return;
            }
            o1(getResources().getString(R.string.perm_some_feature));
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (rd.m2851M().f2820U) {
            zh.m3761K().m3779Q();
        } else if (this.f542i == 0) {
            zh.m3761K().m3792f();
        }
        hb.m1460g().mo1462b();
        this.f538e = true;
        ld m2075p = this.f549p.m2075p();
        if (m2075p != null) {
            m2075p.mo818n();
        }
        Looper.myQueue().addIdleHandler(new C0122i());
        if (!rd.m2851M().f2850y) {
            k0().m732z().m3333S();
        }
        WebViewBrowserController.f778J = 0;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i) {
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ld m2075p = this.f549p.m2075p();
        if (m2075p != null && m2075p.mo811c(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public String p0() {
        return this.f545l;
    }

    public void p1(String str, int i, int i2, int i3) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        File file = new File(str);
        Uri fromFile = Uri.fromFile(file);
        if (Build.VERSION.SDK_INT >= 24) {
            fromFile = FileProvider.m187e(this, getPackageName() + ".fileProvider", file);
        }
        intent.setDataAndType(fromFile, "image/*");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(3);
        }
        intent.putExtra("crop", "true");
        intent.putExtra("scale", false);
        intent.putExtra("aspectX", i);
        intent.putExtra("aspectY", i2);
        intent.putExtra("outputX", i);
        intent.putExtra("outputY", i2);
        intent.putExtra("return-data", false);
        intent.putExtra("output", fromFile);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        try {
            startActivityForResult(intent, i3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public void m671q(String str, String str2, String str3, boolean z) {
        m672r(str, str2, str3, z, false);
    }

    public String q0(String str) {
        int i;
        if (str.equals("long_press_back_btn")) {
            i = R.string.web_str_gs_long_press_back;
        } else if (str.equals("long_press_forward_btn")) {
            i = R.string.web_str_gs_long_press_forward;
        } else if (str.equals("long_press_home")) {
            i = R.string.web_str_gs_long_press_home;
        } else if (str.equals("long_press_multi_tab")) {
            i = R.string.web_str_gs_long_press_tabs;
        } else {
            if (!str.equals("long_press_menu")) {
                return "";
            }
            i = R.string.web_str_gs_long_press_menu;
        }
        return getString(i);
    }

    public void q1() {
        while (this.f554u.size() > 0) {
            r1();
        }
    }

    /* renamed from: r */
    public void m672r(String str, String str2, String str3, boolean z, boolean z2) {
        Toast makeText;
        String str4;
        if (TextUtils.isEmpty(str) && !z2) {
            str4 = "title not allow empty";
        } else {
            if (!TextUtils.isEmpty(str2) || z2) {
                if (!str2.toLowerCase().startsWith("http") && !str2.startsWith("x:") && !str2.startsWith("file://") && !z && !str2.startsWith("javascript:")) {
                    str2 = "http://" + str2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", str);
                contentValues.put("url", str2);
                contentValues.put("status", (Integer) 1);
                contentValues.put("parent", str3);
                contentValues.put("type", Integer.valueOf(z ? 1 : 0));
                contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("item_order", Integer.valueOf(uh.s0().t0(uh.s0().getReadableDatabase(), "bookmark", "item_order")));
                getContentResolver().insert(BrowserProvider.f885d, contentValues);
                if (!z2) {
                    makeText = Toast.makeText(this, z ? R.string.toast_add_bm_dir : R.string.toast_add_to_bm, 0);
                    makeText.show();
                }
                zi.m3821k().m3825m("syncable_bookmark").m2133p();
            }
            str4 = "url not allow empty";
        }
        makeText = Toast.makeText(this, str4, 0);
        makeText.show();
        zi.m3821k().m3825m("syncable_bookmark").m2133p();
    }

    public Handler r0() {
        return this.f553t;
    }

    public void r1() {
        if (this.f554u.size() > 0) {
            ArrayList<String> arrayList = this.f554u;
            i1(arrayList.remove(arrayList.size() - 1), true, 0);
            k0().a0();
        }
    }

    /* renamed from: s */
    public void m673s(String str, String str2, int i) {
        Toast makeText;
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = "title not allow empty";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.toLowerCase().startsWith("http") && !str2.startsWith("x:") && !str2.startsWith("file://")) {
                    str2 = "http://" + str2.trim();
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", str);
                contentValues.put("url", str2);
                contentValues.put("create_at", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("item_type", Integer.valueOf(i));
                contentValues.put("status", (Integer) 0);
                getContentResolver().insert(BrowserProvider.f888g, contentValues);
                makeText = Toast.makeText(this, R.string.toast_add_new_quick_access, 0);
                makeText.show();
                zi.m3821k().m3825m("syncable_quick_access").m2133p();
                rd.m2851M().x0("home_load_times", 0);
            }
            str3 = "url not allow empty";
        }
        makeText = Toast.makeText(this, str3, 0);
        makeText.show();
        zi.m3821k().m3825m("syncable_quick_access").m2133p();
        rd.m2851M().x0("home_load_times", 0);
    }

    public ViewGroup s0() {
        return (ViewGroup) this.f551r.findViewById(R.id.main_content);
    }

    public void s1() {
        Log.i("save-state", " >>>>>call on save Instance");
        this.f549p.m2059I(rd.m2851M().m2881V());
        rd.m2851M().w0("is_first_startup", false);
        qi.m2813d().m2817e(2);
        xd.m3515i().m3537w();
        BrowserFrameLayout browserFrameLayout = this.f551r;
        if (browserFrameLayout != null) {
            browserFrameLayout.m775U();
        }
        rd.m2851M().a0 = false;
        Log.i("save-state", " >>>>> on save Instance finished >>>>>>  ");
    }

    /* renamed from: t */
    public void m674t() {
        new af(this).show();
    }

    public ie t0() {
        return this.f555v;
    }

    public void t1(int i) {
        this.f543j = i;
        if (i == 0) {
            ad.m59b().m60a();
        }
    }

    /* renamed from: u */
    public void m675u() {
        int i;
        zh.m3761K().i0();
        v0().setLayoutType(rd.m2851M().m2866E());
        if (rd.m2851M().m2884Z().equals("auto")) {
            i = -1;
        } else if (!rd.m2851M().m2884Z().equals("portrait")) {
            return;
        } else {
            i = 1;
        }
        setRequestedOrientation(i);
    }

    public ArrayList<String> u0() {
        return this.f554u;
    }

    public void u1(String str) {
        this.f545l = str;
    }

    /* renamed from: v */
    public boolean m676v() {
        return this.f549p.m2069j();
    }

    public BrowserFrameLayout v0() {
        return this.f551r;
    }

    public void v1() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 48);
    }

    /* renamed from: w */
    public boolean m677w() {
        return this.f549p.m2070k();
    }

    public float w0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    public final void w1() {
        nd ndVar = new nd();
        this.f550q = ndVar;
        ndVar.m2344c(WebViewBrowserController.class.getName(), "^(https?|view-source|content):.*");
        this.f550q.m2344c(HomeBrowserController.class.getName(), "x:home");
        this.f550q.m2344c(WebViewBrowserController.class.getName(), "^file:///.*");
        this.f550q.m2344c(WebViewBrowserController.class.getName(), "^x:.*");
        this.f550q.m2344c(WebViewBrowserController.class.getName(), "http");
    }

    /* renamed from: x */
    public boolean m678x() {
        return (this.f556w || (findViewById(R.id.message_box_view) != null) || this.f543j == 1) ? false : true;
    }

    public final String x0(Intent intent) {
        Uri data = intent.getData();
        return data != null ? data.toString() : intent.getStringExtra("url");
    }

    public void x1() {
        String mo809a = l0().m2075p().mo809a();
        String mo810b = l0().m2075p().mo810b();
        if (mo810b == null || mo810b.startsWith("x:")) {
            new fg(this).show();
        } else {
            oc.m2520R(this, mo809a, mo810b, "", getResources().getString(R.string.choose_app));
        }
    }

    /* renamed from: y */
    public void m679y() {
        d0();
        m666Z("native_call_clean_checked_items()");
    }

    public void y0() {
        ld m2075p = this.f549p.m2075p();
        if (m2075p != null) {
            m2075p.mo821s();
        }
        this.f549p.m2085z();
        M1();
    }

    public final void y1(String str) {
        TextView textView = (TextView) findViewById(R.id.blocking_indicator);
        if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
            int m1662Z = id.d0().m1662Z(str);
            if (m1662Z > 0) {
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(m1662Z + "");
                    return;
                }
                return;
            }
            if (textView == null) {
                return;
            }
        } else if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* renamed from: z */
    public void m680z() {
        ld m2075p = l0().m2075p();
        if (m2075p != null) {
            m2075p.mo803G();
        }
    }

    public void z0() {
        this.f549p.m2051A();
        M1();
    }

    public void z1() {
        new yf(this).m3606c(l0().m2075p().mo809a(), l0().m2075p().mo810b());
    }
}

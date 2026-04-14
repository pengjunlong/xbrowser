package p000;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.CheckBox;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.bg;
import p000.id;
import p000.ke;
import p000.pd;
import p000.td;
import p000.xb;

/* loaded from: classes.dex */
public class dh {

    /* renamed from: a */
    public BrowserActivity f986a;

    /* renamed from: dh$a */
    public class RunnableC0239a implements Runnable {
        public RunnableC0239a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo708R();
        }
    }

    public class a0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f988a;

        /* renamed from: b */
        public final /* synthetic */ boolean f989b;

        public a0(String str, boolean z) {
            this.f988a = str;
            this.f989b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.h1(this.f988a, this.f989b);
        }
    }

    public class a1 implements xb.InterfaceC0708d {

        /* renamed from: dh$a1$a */
        public class RunnableC0240a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f992a;

            /* renamed from: b */
            public final /* synthetic */ String f993b;

            public RunnableC0240a(String str, String str2) {
                this.f992a = str;
                this.f993b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                    Uri m2532i = oc.m2532i(dh.this.f986a, qc.m2784k(this.f992a), this.f993b, dh.this.f986a.getString(R.string.app_name));
                    if (m2532i != null) {
                        oc.m2528e(dh.this.f986a, this.f992a, m2532i);
                    }
                }
                oc.m2513K(dh.this.f986a, this.f992a);
                Toast.makeText(dh.this.f986a, "已经保存至了相册", 0).show();
            }
        }

        /* renamed from: dh$a1$b */
        public class RunnableC0241b implements Runnable {
            public RunnableC0241b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(dh.this.f986a, "download failed", 0).show();
            }
        }

        public a1() {
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: a */
        public void mo93a() {
            dh.this.f986a.runOnUiThread(new RunnableC0241b());
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: b */
        public void mo94b(String str, String str2) {
            dh.this.f986a.runOnUiThread(new RunnableC0240a(str, str2));
        }
    }

    public class a2 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f996a;

        public a2(String str) {
            this.f996a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo713W(this.f996a);
        }
    }

    /* renamed from: dh$b */
    public class RunnableC0242b implements Runnable {
        public RunnableC0242b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo699I();
        }
    }

    public class b0 implements Runnable {
        public b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setDataAndType(uri, "*/*");
                dh.this.f986a.startActivityForResult(intent, 72);
            } catch (Exception unused) {
            }
        }
    }

    public class b1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1000a;

        /* renamed from: b */
        public final /* synthetic */ String f1001b;

        /* renamed from: dh$b1$a */
        public class RunnableC0243a implements Runnable {
            public RunnableC0243a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dh.this.f986a.X0(false);
            }
        }

        public b1(String str, String str2) {
            this.f1000a = str;
            this.f1001b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.m978e(this.f1000a, this.f1001b);
            if (TextUtils.isEmpty(this.f1000a)) {
                dh.this.f986a.r0().postDelayed(new RunnableC0243a(), 500L);
            } else {
                dh.this.f986a.X0(true);
            }
        }
    }

    /* renamed from: dh$c */
    public class RunnableC0244c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1004a;

        public RunnableC0244c(String str) {
            this.f1004a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo704N(this.f1004a);
        }
    }

    public class c0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f1006a;

        /* renamed from: b */
        public final /* synthetic */ String f1007b;

        public c0(int i, String str) {
            this.f1006a = i;
            this.f1007b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1006a >= 0) {
                dh.this.f986a.i1(this.f1007b, true, this.f1006a);
            } else {
                dh.this.f986a.i1(this.f1007b, false, 0);
            }
        }
    }

    public class c1 extends nf {
        public c1(Context context) {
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
            pd.m2624s().m2631G(checkBox != null && checkBox.isChecked());
            dh.this.f986a.m666Z("native_call_clearDownloads()");
        }
    }

    /* renamed from: dh$d */
    public class RunnableC0245d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1010a;

        public RunnableC0245d(String str) {
            this.f1010a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo701K(this.f1010a);
        }
    }

    public class d0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1012a;

        public d0(String str) {
            this.f1012a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1(this.f1012a);
        }
    }

    public class d1 implements ke.InterfaceC0425c {

        /* renamed from: a */
        public final /* synthetic */ ne f1014a;

        /* renamed from: dh$d1$a */
        public class RunnableC0246a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f1016a;

            public RunnableC0246a(String str) {
                this.f1016a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                fd.m1174e(dh.this.f986a.v0(), this.f1016a, 0, d1.this.f1014a.getLastMotionY());
            }
        }

        public d1(ne neVar) {
            this.f1014a = neVar;
        }

        @Override // p000.ke.InterfaceC0425c
        /* renamed from: a */
        public void mo58a(String str) {
            dh.this.f986a.runOnUiThread(new RunnableC0246a(str));
        }
    }

    /* renamed from: dh$e */
    public class RunnableC0247e implements Runnable {
        public RunnableC0247e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.m664X();
        }
    }

    public class e0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1019a;

        /* renamed from: b */
        public final /* synthetic */ int f1020b;

        /* renamed from: c */
        public final /* synthetic */ boolean f1021c;

        public e0(String str, int i, boolean z) {
            this.f1019a = str;
            this.f1020b = i;
            this.f1021c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.g1(this.f1019a, null, this.f1020b, this.f1021c);
        }
    }

    public class e1 implements Runnable {
        public e1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ld m2075p = dh.this.f986a.l0().m2075p();
            if (m2075p instanceof WebViewBrowserController) {
                ((WebViewBrowserController) m2075p).N0();
            }
        }
    }

    /* renamed from: dh$f */
    public class RunnableC0248f implements Runnable {
        public RunnableC0248f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f0();
        }
    }

    public class f0 extends nf {
        public f0(dh dhVar, Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            String str = nc.m2298A().m2335t() + "/" + nc.m2298A().m2305H("alias", "xbrowser") + "_last.xb";
            if (qc.m2785l(str)) {
                cj.m496z().m507K(str);
            } else {
                cj.m496z().m510N(true);
            }
        }
    }

    public class f1 implements Runnable {
        public f1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.e0();
        }
    }

    /* renamed from: dh$g */
    public class RunnableC0249g implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f1026a;

        public RunnableC0249g(dh dhVar, boolean z) {
            this.f1026a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 19) {
                WebView.setWebContentsDebuggingEnabled(this.f1026a);
            }
        }
    }

    public class g0 implements Comparator<hh> {
        public g0(dh dhVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(hh hhVar, hh hhVar2) {
            if (hhVar2 == null || hhVar == null) {
                return 0;
            }
            int i = hhVar2.f1623f;
            int i2 = hhVar.f1623f;
            if (i > i2) {
                if ((i & 2) == 2) {
                    return 1;
                }
                if ((i2 & 2) == 2) {
                    return -1;
                }
            } else if (i < i2 && ((i != 0 || i2 != 1) && hhVar.f1623f != 4)) {
                return (hhVar2.f1623f & 2) == 2 ? 1 : -1;
            }
            int i3 = hhVar2.f1622e;
            int i4 = hhVar.f1622e;
            if (i3 > i4) {
                return 1;
            }
            return i3 == i4 ? 0 : -1;
        }
    }

    public class g1 implements Runnable {
        public g1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo723o();
        }
    }

    /* renamed from: dh$h */
    public class RunnableC0250h implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f1028a;

        public RunnableC0250h(boolean z) {
            this.f1028a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1028a) {
                dh.this.f986a.getWindow().addFlags(128);
            } else {
                dh.this.f986a.getWindow().clearFlags(128);
            }
        }
    }

    public class h0 implements Runnable {

        /* renamed from: dh$h0$a */
        public class DialogC0251a extends vf {
            public DialogC0251a(BrowserActivity browserActivity) {
                super(browserActivity);
            }

            @Override // p000.vf
            /* renamed from: b */
            public void mo983b(int i) {
                Toast.makeText(dh.this.f986a, String.format(dh.this.f986a.getString(R.string.toast_import_bm_ok), Integer.valueOf(uh.s0().q0("bookmark", i != 0 && i == 1))), 0).show();
                dh.this.f986a.l1();
            }
        }

        public h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new DialogC0251a(dh.this.f986a).show();
        }
    }

    public class h1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f1032a;

        public h1(boolean z) {
            this.f1032a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            String m1063a = ee.m1062d().m1063a(dh.this.f986a.l0().m2075p().mo810b(), 1004);
            try {
                i = Integer.parseInt(td.m3094s().m3124r(7, m1063a).f3071a);
            } catch (Exception unused) {
                i = 100;
            }
            int i2 = this.f1032a ? i - 10 : i + 10;
            if (i2 < 50) {
                i2 = 50;
            }
            if (i2 > 200) {
                i2 = 200;
            }
            td.m3094s().m3107a(7, m1063a, i2 + "");
            ld m2075p = dh.this.f986a.l0().m2075p();
            if (m2075p instanceof WebViewBrowserController) {
                ((WebViewBrowserController) m2075p).z0().getSettings().setTextZoom(i2);
            }
        }
    }

    /* renamed from: dh$i */
    public class RunnableC0252i implements Runnable {
        public RunnableC0252i(dh dhVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            cj.m496z().m511O();
        }
    }

    public class i0 implements Runnable {
        public i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1(cj.m496z().m529w());
        }
    }

    public class i1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f1035a;

        public i1(int i) {
            this.f1035a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            zh.m3761K().b0(this.f1035a);
            if (Build.VERSION.SDK_INT >= 21) {
                dh.this.f986a.getWindow().setNavigationBarColor(this.f1035a);
            }
        }
    }

    /* renamed from: dh$j */
    public class RunnableC0253j implements Runnable {
        public RunnableC0253j(dh dhVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            cj.m496z().m526t(true);
        }
    }

    public class j0 implements Runnable {
        public j0(dh dhVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            zh.m3761K().f0(null);
            zh.m3761K().o0();
        }
    }

    public class j1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f1037a;

        /* renamed from: b */
        public final /* synthetic */ int f1038b;

        public j1(int i, int i2) {
            this.f1037a = i;
            this.f1038b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ld m2075p = dh.this.f986a.l0().m2075p();
            if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
                return;
            }
            ((ne) ((WebViewBrowserController) m2075p).z0()).m2361q(this.f1037a, this.f1038b);
        }
    }

    /* renamed from: dh$k */
    public class C0254k implements Comparator<hh> {
        public C0254k(dh dhVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(hh hhVar, hh hhVar2) {
            long j = hhVar2.f1620c;
            long j2 = hhVar.f1620c;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }
    }

    public class k0 implements Runnable {
        public k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new of(dh.this.f986a).m2565b(rd.m2851M().m2873L());
            zi.m3821k().m3825m("syncable_setting").m2133p();
        }
    }

    public class k1 implements Runnable {
        public k1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1("x:sc");
        }
    }

    /* renamed from: dh$l */
    public class RunnableC0255l implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1042a;

        public RunnableC0255l(String str) {
            this.f1042a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            new gf(dh.this.f986a, this.f1042a).show();
        }
    }

    public class l0 implements Runnable {
        public l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1(cj.m496z().m497A());
        }
    }

    public class l1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1045a;

        /* renamed from: b */
        public final /* synthetic */ int f1046b;

        public l1(String str, int i) {
            this.f1045a = str;
            this.f1046b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo714X(this.f1045a, this.f1046b);
        }
    }

    /* renamed from: dh$m */
    public class RunnableC0256m implements Runnable {
        public RunnableC0256m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, R.string.toast_reset_site_conf, 0).show();
        }
    }

    public class m0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1049a;

        /* renamed from: dh$m0$a */
        public class RunnableC0257a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ View f1051a;

            public RunnableC0257a(View view) {
                this.f1051a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                dh.this.f986a.v0().removeView(this.f1051a);
            }
        }

        public m0(String str) {
            this.f1049a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            zh.m3761K().m3791e(this.f1049a);
            dh.this.m981h("browser_theme", this.f1049a);
            zh.m3761K().m3792f();
            View view = new View(dh.this.f986a);
            dh.this.f986a.v0().addView(view);
            dh.this.f986a.r0().postDelayed(new RunnableC0257a(view), 10L);
            dh.this.f986a.l1();
            dh.this.f986a.K1();
            zi.m3821k().m3825m("syncable_setting").m2133p();
        }
    }

    public class m1 implements Runnable {
        public m1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, R.string.toast_user_rule_source_exist, 0).show();
        }
    }

    /* renamed from: dh$n */
    public class RunnableC0258n implements Runnable {
        public RunnableC0258n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new kf(dh.this.f986a).show();
        }
    }

    public class n0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1055a;

        public n0(dh dhVar, String str) {
            this.f1055a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            oe.m2550g().m2559j(this.f1055a);
        }
    }

    public class n1 extends nf {
        public n1(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            id.d0().m1647K();
            dh.this.f986a.m666Z("native_call_clear_adb_logs()");
        }
    }

    /* renamed from: dh$o */
    public class RunnableC0259o implements Runnable {
        public RunnableC0259o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new cf(dh.this.f986a).show();
        }
    }

    public class o0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1058a;

        public o0(String str) {
            this.f1058a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.openUrl(this.f1058a, 0, false);
        }
    }

    public class o1 implements Runnable {
        public o1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, R.string.toast_add_rule_import_task, 1).show();
        }
    }

    /* renamed from: dh$p */
    public class RunnableC0260p implements Runnable {
        public RunnableC0260p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new zf(dh.this.f986a).show();
        }
    }

    public class p0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1062a;

        public p0(String str) {
            this.f1062a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.openUrl(this.f1062a, 0, false);
        }
    }

    public class p1 implements Runnable {
        public p1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, R.string.toast_add_rule_import_task, 1).show();
        }
    }

    /* renamed from: dh$q */
    public class DialogC0261q extends eg {

        /* renamed from: a */
        public final /* synthetic */ boolean f1065a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0261q(BrowserActivity browserActivity, boolean z) {
            super(browserActivity);
            this.f1065a = z;
        }

        @Override // p000.eg
        /* renamed from: b */
        public void mo985b() {
            oc.m2518P(dh.this.f986a, this.f1065a);
        }
    }

    public class q0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1067a;

        public q0(String str) {
            this.f1067a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.i1("file://" + this.f1067a, true, 0);
        }
    }

    public class q1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1069a;

        public q1(dh dhVar, String str) {
            this.f1069a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ad.m59b().m63e(null, this.f1069a);
        }
    }

    /* renamed from: dh$r */
    public class RunnableC0262r implements Runnable {
        public RunnableC0262r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, R.string.toast_created_new_ad_rule, 0).show();
            dh.this.f986a.m651K();
        }
    }

    public class r0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1071a;

        public r0(String str) {
            this.f1071a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                qc.m2797x(this.f1071a.getBytes("utf-8"), nc.m2298A().m2336u() + "/" + (sc.m2995l(dh.this.f986a.l0().m2075p().mo809a(), dh.this.f986a.l0().m2075p().mo810b()) + ".html"));
                Toast.makeText(dh.this.f986a, R.string.toast_web_page_saved, 0).show();
            } catch (Exception unused) {
                Toast.makeText(dh.this.f986a, "Save as html file fail", 0).show();
            }
        }
    }

    public class r1 implements Runnable {
        public r1(dh dhVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            ad.m59b().m60a();
        }
    }

    /* renamed from: dh$s */
    public class RunnableC0263s implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1073a;

        /* renamed from: b */
        public final /* synthetic */ String f1074b;

        /* renamed from: c */
        public final /* synthetic */ String f1075c;

        /* renamed from: d */
        public final /* synthetic */ String f1076d;

        public RunnableC0263s(String str, String str2, String str3, String str4) {
            this.f1073a = str;
            this.f1074b = str2;
            this.f1075c = str3;
            this.f1076d = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo712V(this.f1073a, this.f1074b, this.f1075c, this.f1076d);
        }
    }

    public class s0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1078a;

        public s0(String str) {
            this.f1078a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                qc.m2797x(this.f1078a.getBytes("utf-8"), nc.m2298A().m2336u() + "/" + (sc.m2995l(dh.this.f986a.l0().m2075p().mo809a(), dh.this.f986a.l0().m2075p().mo810b()) + ".txt"));
                Toast.makeText(dh.this.f986a, R.string.toast_web_page_saved, 0).show();
            } catch (Exception unused) {
                Toast.makeText(dh.this.f986a, "Save as text file fail", 0).show();
            }
        }
    }

    public class s1 implements Runnable {
        public s1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ld m2075p = dh.this.f986a.l0().m2075p();
            if (m2075p instanceof WebViewBrowserController) {
                ((ne) ((WebViewBrowserController) m2075p).z0()).m2360p();
                dh.this.f986a.m666Z("native_call_fullscreen()");
            }
        }
    }

    /* renamed from: dh$t */
    public class RunnableC0264t implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1081a;

        public RunnableC0264t(String str) {
            this.f1081a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().mo703M(this.f1081a);
        }
    }

    public class t0 implements Runnable {
        public t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ld m2075p = dh.this.f986a.l0().m2075p();
            if (m2075p instanceof WebViewBrowserController) {
                WebViewBrowserController webViewBrowserController = (WebViewBrowserController) m2075p;
                if (rd.m2851M().f2810K) {
                    ((ne) webViewBrowserController.z0()).m2360p();
                    dh.this.f986a.m666Z("play_with_fullscreen()");
                }
            }
        }
    }

    public class t1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f1084a;

        public t1(int i) {
            this.f1084a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.t1(this.f1084a);
        }
    }

    /* renamed from: dh$u */
    public class RunnableC0265u implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f1086a;

        /* renamed from: b */
        public final /* synthetic */ boolean f1087b;

        public RunnableC0265u(boolean z, boolean z2) {
            this.f1086a = z;
            this.f1087b = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1086a) {
                dh.this.f986a.m661U(this.f1087b, false);
            } else if (rd.m2851M().f2841p) {
                dh.this.f986a.m661U(false, false);
            }
            xd.m3515i().m3534t();
        }
    }

    public class u0 implements Runnable {
        public u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().c0();
        }
    }

    public class u1 implements Runnable {
        public u1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.q1();
        }
    }

    /* renamed from: dh$v */
    public class C0266v implements Comparator<hh> {
        public C0266v(dh dhVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(hh hhVar, hh hhVar2) {
            return nc.m2298A().m2310M() ? Collator.getInstance(Locale.CHINESE).compare(hhVar.f1618a, hhVar2.f1618a) : hhVar.f1618a.compareTo(hhVar2.f1618a);
        }
    }

    public class v0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f1091a;

        public v0(dh dhVar, boolean z) {
            this.f1091a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            wd.m3379k().m3385h(this.f1091a);
        }
    }

    public class v1 extends nf {
        public v1(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            rd.m2851M().F0();
            Toast.makeText(dh.this.f986a, R.string.toast_reset_to_default, 0).show();
        }
    }

    /* renamed from: dh$w */
    public class RunnableC0267w implements Runnable {
        public RunnableC0267w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.m657Q();
        }
    }

    public class w0 extends nf {

        /* renamed from: dh$w0$a */
        public class RunnableC0268a implements Runnable {
            public RunnableC0268a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dh.this.f986a.c0();
            }
        }

        public w0(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            dh.this.f986a.m666Z("commit_marked_targets()");
            dh.this.f986a.runOnUiThread(new RunnableC0268a());
        }
    }

    public class w1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1096a;

        public w1(String str) {
            this.f1096a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.k0().onDownloadStart(this.f1096a, null, null, null, 0L);
        }
    }

    /* renamed from: dh$x */
    public class C0269x implements bg.InterfaceC0057e {
        public C0269x() {
        }

        @Override // p000.bg.InterfaceC0057e
        /* renamed from: a */
        public void mo323a(String str) {
            rd.m2851M().O0(str);
            dh.this.f986a.m666Z("native_call_update_download_dir()");
            zi.m3821k().m3825m("syncable_setting").m2133p();
        }
    }

    public class x0 extends nf {

        /* renamed from: dh$x0$a */
        public class RunnableC0270a implements Runnable {
            public RunnableC0270a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dh.this.f986a.c0();
            }
        }

        public x0(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            dh.this.f986a.runOnUiThread(new RunnableC0270a());
        }
    }

    public class x1 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1101a;

        /* renamed from: b */
        public final /* synthetic */ String f1102b;

        public x1(dh dhVar, String str, String str2) {
            this.f1101a = str;
            this.f1102b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ch.m419X().m452d(this.f1101a, this.f1102b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: dh$y */
    public class RunnableC0271y implements Runnable {
        public RunnableC0271y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1("x:block-rule");
        }
    }

    public class y0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f1104a;

        public y0(int i) {
            this.f1104a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(dh.this.f986a, String.format(dh.this.f986a.getString(R.string.toast_total_marked_ad_saved), this.f1104a + ""), 0).show();
            dh.this.f986a.m666Z("commit_marked_targets()");
            dh.this.f986a.c0();
        }
    }

    public class y1 extends nf {
        public y1(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            uh.s0().m3223X();
            dh.this.f986a.m666Z("native_call_clearHistories()");
        }
    }

    /* renamed from: dh$z */
    public class RunnableC0272z implements Runnable {
        public RunnableC0272z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.f1("x:autoproxy");
        }
    }

    public class z0 implements Runnable {
        public z0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dh.this.f986a.Z0();
        }
    }

    public class z1 extends nf {

        /* renamed from: e */
        public final /* synthetic */ int f1109e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z1(dh dhVar, Context context, int i) {
            super(context);
            this.f1109e = i;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            td.m3094s().m3103I(this.f1109e);
        }
    }

    public dh(BrowserActivity browserActivity) {
        this.f986a = null;
        this.f986a = browserActivity;
    }

    @JavascriptInterface
    public void GM_deleteValue(String str, String str2) {
        ch.m419X().m449a(str + "_" + str2);
        ee.m1062d().m1076o(str, ee.m1062d().m1063a(str, 1009).replaceAll(str2, ""), 1008);
    }

    @JavascriptInterface
    public void GM_download(String str, String str2, boolean z, String str3) {
        pd.m2624s().m2646l(str, str2, z, str3);
    }

    @JavascriptInterface
    public String GM_getResourceText(String str, String str2) {
        return ch.m419X().m450b(str, str2.trim());
    }

    @JavascriptInterface
    public String GM_getResourceURL(String str, String str2) {
        return ch.m419X().m451c(str, str2);
    }

    @JavascriptInterface
    public String GM_getResourceValue(String str, String str2) {
        return ch.m419X().m439P(str, str2);
    }

    @JavascriptInterface
    public String GM_getValue(String str, String str2) {
        return ee.m1062d().m1063a(str + "_" + str2, 1008);
    }

    @JavascriptInterface
    public String GM_listValueKeys(String str) {
        return ee.m1062d().m1063a(str, 1009);
    }

    @JavascriptInterface
    public void GM_notification(String str, String str2) {
        this.f986a.runOnUiThread(new x1(this, str, str2));
    }

    @JavascriptInterface
    public void GM_registerMenuCommand(String str) {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((WebViewBrowserController) m2075p).R0(str);
    }

    @JavascriptInterface
    public void GM_setValue(String str, String str2, String str3) {
        ee.m1062d().m1076o(str + "_" + str2, str3, 1008);
        JSONArray jSONArray = new JSONArray();
        try {
            String m1067f = ee.m1062d().m1067f(str);
            if (m1067f != null) {
                jSONArray = new JSONArray(m1067f);
            }
            boolean z = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                if (((String) jSONArray.get(i)).equals(str2)) {
                    z = true;
                }
            }
            if (!z) {
                jSONArray.put(str2);
            }
        } catch (JSONException unused) {
        }
        ee.m1062d().m1076o(str, jSONArray.toString(), 1009);
    }

    @JavascriptInterface
    public void GM_unregisterMenuCommand(String str) {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((WebViewBrowserController) m2075p).Y0(str);
    }

    @JavascriptInterface
    public void GM_xmlhttpRequest(String str, String str2, String str3) {
        try {
            ch.m419X().m453e(str, str2, str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void activeAdBlock(boolean z) {
        id.d0().m1663r(z);
    }

    @JavascriptInterface
    public boolean adBlockActived() {
        return rd.m2851M().f2834i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r3.startsWith("@@") != false) goto L8;
     */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addAdBlockRule(String str, String str2, String str3, int i) {
        if (TextUtils.isEmpty(str)) {
            showToast("not allow empty");
            return;
        }
        String i12 = id.d0().i1(str);
        if (i12.indexOf("@#") < 0) {
            if (i12.indexOf("##") >= 0) {
                i = 20;
            } else if (i12.startsWith("--")) {
                i = 30;
            } else if (i12.startsWith("==")) {
                i = 22;
            }
            id.d0().m1665t(i12, str2, str3, i);
            zi.m3821k().m3825m("syncable_ad_rule").m2133p();
            this.f986a.runOnUiThread(new RunnableC0262r());
        }
        i = 23;
        id.d0().m1665t(i12, str2, str3, i);
        zi.m3821k().m3825m("syncable_ad_rule").m2133p();
        this.f986a.runOnUiThread(new RunnableC0262r());
    }

    @JavascriptInterface
    public void addBookmark(String str, String str2, String str3, boolean z) {
        if (m977d()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", str);
            contentValues.put("url", str2);
            contentValues.put("parent", str3);
            contentValues.put("type", Integer.valueOf(z ? 1 : 0));
            contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
            uh.s0().m3211L(contentValues);
        }
    }

    @JavascriptInterface
    public void addBookmarkItemFlag(String str, int i) {
        uh.s0().m3210K(str, i);
    }

    @JavascriptInterface
    public void addCustomSearches(String str) {
        m981h("custom_search_urls", str);
        rd.m2851M().A0("custom_search_url", "");
    }

    @JavascriptInterface
    public void addCustomUAString(String str) {
        m981h("custom_ua", str);
        rd.m2851M().m0();
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    @JavascriptInterface
    public void addDomain(int i, String str, String str2) {
        td.m3094s().m3107a(i, str, str2);
    }

    @JavascriptInterface
    public void addImageRes(String str, String str2) {
        wd.m3379k().m3380c(str, str2);
    }

    @JavascriptInterface
    public void addNewScript(String str) {
        ch.m419X().w0(str, "local");
        this.f986a.runOnUiThread(new k1());
    }

    @JavascriptInterface
    public void addQuickAccess(String str, String str2, int i) {
        this.f986a.m673s(str, str2, i);
    }

    @JavascriptInterface
    public void addTagToResource(String str, String str2) {
        id.d0().m1640D(str, str2);
    }

    @JavascriptInterface
    public boolean addonIsActive(String str) {
        return oe.m2550g().m2560k(str);
    }

    @JavascriptInterface
    public void adjustBrightness() {
        this.f986a.m674t();
    }

    @JavascriptInterface
    public void adjustFontSize() {
        this.f986a.m643C();
    }

    @JavascriptInterface
    public void adjustHomeIconAlpah() {
        new ze(this.f986a).show();
    }

    @JavascriptInterface
    public void allowAccessLocation(boolean z) {
        m979f("enable_geolocation", z);
    }

    @JavascriptInterface
    public void allowAutoFillOnDomain(String str, boolean z) {
        td.m3094s().m3108b(str, z);
    }

    @JavascriptInterface
    public boolean allowBackgroundPlay(String str) {
        return td.m3094s().m3109c(str);
    }

    @JavascriptInterface
    public void allowCallApp(String str, boolean z) {
        td.m3094s().m3110d(str, z);
    }

    @JavascriptInterface
    public void allowCookiesOnDomain(String str, boolean z) {
        td.m3094s().m3111e(str, z);
    }

    @JavascriptInterface
    public void allowJsOnDomin(String str, boolean z) {
        td.m3094s().m3112f(str, z);
    }

    @JavascriptInterface
    public void allowRequstLocation(String str, boolean z) {
        td.m3094s().m3113g(str, z);
    }

    @JavascriptInterface
    public void allowUserScriptOnDomain(String str, boolean z) {
        td.m3094s().m3114h(str, z);
    }

    @JavascriptInterface
    public void applyTheme(String str) {
        if (rd.m2851M().f2841p) {
            return;
        }
        this.f986a.runOnUiThread(new m0(str));
    }

    @JavascriptInterface
    public void autoCleanWebCache(boolean z) {
        rd.m2851M().f0 = z;
        m979f("auto-clean-web-cache", z);
    }

    @JavascriptInterface
    public void autoOpenUncloseTab(boolean z) {
        m979f("open-unclose-tab", z);
        rd.m2851M().s0 = z;
    }

    @JavascriptInterface
    public void autoSavePasswd(boolean z) {
        rd.m2851M().f2817R = z;
        m979f("save-user-password", z);
    }

    @JavascriptInterface
    public boolean autoSavePasswd() {
        return rd.m2851M().f2817R;
    }

    @JavascriptInterface
    public void autoSniffMedia(boolean z) {
        rd.m2851M().f2811L = z;
        m979f("auto-sniff-media", z);
        this.f986a.runOnUiThread(new RunnableC0267w());
    }

    @JavascriptInterface
    public void autoWrapLineWhenScaled(boolean z) {
        rd.m2851M().f2814O = z;
        m979f("auto-wrap-when-scaled", z);
    }

    @JavascriptInterface
    public void backupUserData() {
        if (p000.o0.m2459a(this.f986a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            cj.m496z().m518l(true);
        } else {
            this.f986a.o1(this.f986a.getString(R.string.perm_this_feature));
        }
    }

    @JavascriptInterface
    public void bindUser(int i, String str, String str2, String str3) {
        cj.m496z().m519m(i, str, str2, str3);
    }

    @JavascriptInterface
    public void bindUser2(String str, String str2) {
        cj.m496z().m520n(str, str2);
    }

    @JavascriptInterface
    public void blockPopWindow(boolean z) {
        rd.m2851M().f2837l = z;
        m979f("block-pop-window", z);
    }

    @JavascriptInterface
    public boolean bookmarkNewOrder(String str, int i, int i2, String str2) {
        boolean m3220U = uh.s0().m3220U(str, i, i2, str2);
        zi.m3821k().m3825m("syncable_bookmark").m2133p();
        return m3220U;
    }

    @JavascriptInterface
    public boolean canWritePublicDir() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return true;
        }
        return i >= 29 && Environment.isExternalStorageLegacy();
    }

    @JavascriptInterface
    public void castCurrentMedia() {
        showToast("call case meida");
    }

    @JavascriptInterface
    public void changeBackForwardGesutre() {
        new df(this.f986a).show();
    }

    @JavascriptInterface
    public void changeBrowserLayout() {
        new Cif(this.f986a).show();
    }

    @JavascriptInterface
    public void changeGestureAction(String str) {
        new ef(this.f986a, str).show();
    }

    @JavascriptInterface
    public void changeLanguage() {
        new ff(this.f986a).show();
    }

    @JavascriptInterface
    public void changeStatusBarStyle() {
        new kg(this.f986a).show();
    }

    @JavascriptInterface
    public void changeToolbarStyle() {
        new dg(this.f986a).show();
    }

    @JavascriptInterface
    public void checkUpdate() {
        this.f986a.runOnUiThread(new RunnableC0253j(this));
    }

    @JavascriptInterface
    public void chooseExpoint(String str) {
        this.f986a.runOnUiThread(new RunnableC0255l(str));
    }

    @JavascriptInterface
    public void chooseScreenRotation() {
        this.f986a.m650J();
    }

    @JavascriptInterface
    public void chooseSearchEngine() {
        this.f986a.runOnUiThread(new RunnableC0258n());
    }

    @JavascriptInterface
    public void chooseSecondLanguage() {
        new hf(this.f986a).show();
    }

    @JavascriptInterface
    public void chooseUA() {
        new lf(this.f986a).show();
    }

    @JavascriptInterface
    public void cleanBookmarkItemFlag(String str, int i) {
        uh.s0().m3221V(str, i);
    }

    @JavascriptInterface
    public void cleanData() {
        this.f986a.m652L();
    }

    @JavascriptInterface
    public void cleanHomeBg() {
        this.f986a.runOnUiThread(new j0(this));
    }

    @JavascriptInterface
    public void cleanWebCacheOnExit(boolean z) {
        if (z) {
            new mf(this.f986a, false).show();
        }
        m979f("clean-web-cache-on-exit", z);
        rd.m2851M().t0 = z;
    }

    @JavascriptInterface
    public void closeCurrentPage() {
    }

    @JavascriptInterface
    public void closeTabInOrder(boolean z) {
        m979f("close-tab-in-order", z);
    }

    @JavascriptInterface
    public void commitBookmarkImport() {
        this.f986a.runOnUiThread(new h0());
    }

    @JavascriptInterface
    public void confirmWhenCloseTabs(boolean z) {
        m979f("confirm-when-close-tabs", z);
    }

    @JavascriptInterface
    public void copyToClipboard(String str) {
        oc.m2530g(this.f986a, str);
        Toast.makeText(this.f986a, R.string.toast_copy_to_clip_board, 0).show();
    }

    @JavascriptInterface
    public void costExchangeCode(int i, int i2) {
        qi m2813d;
        int i3;
        StringBuilder sb;
        if (i2 == 0) {
            m2813d = qi.m2813d();
            i3 = 15;
            sb = new StringBuilder();
        } else {
            if (i2 != 1) {
                return;
            }
            m2813d = qi.m2813d();
            i3 = 16;
            sb = new StringBuilder();
        }
        sb.append(i);
        sb.append("");
        m2813d.m2818f(i3, sb.toString());
    }

    @JavascriptInterface
    public void cutBookmark(String str) {
        WebViewBrowserController.f781M.add(str);
    }

    /* renamed from: d */
    public final boolean m977d() {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
            String y02 = ((WebViewBrowserController) m2075p).y0();
            if (TextUtils.isEmpty(y02) || y02.startsWith("x:") || y02.startsWith("file:///") || y02.indexOf("xbext.com") >= 0 || y02.indexOf("iwebshuttle.com") >= 0) {
                return true;
            }
        }
        showToast("Illegal calls");
        return false;
    }

    @JavascriptInterface
    public String dataToItemId(String str) {
        return oc.m2537n(str);
    }

    @JavascriptInterface
    public void deepSniffMedia(boolean z) {
        rd.m2851M().f2812M = z;
        m979f("deep-sniff-media", z);
    }

    @JavascriptInterface
    public void deleteBookmark(String str) {
        if (m977d()) {
            this.f986a.m654N(str);
        }
    }

    @JavascriptInterface
    public void deleteFile(String str) {
        ud.m3191e().m3194c(str);
    }

    @JavascriptInterface
    public void disableADBOnDomain(String str, boolean z) {
        if (z) {
            td.m3094s().m3107a(1, str, null);
            id.d0().m1641E(str);
        } else {
            td.m3094s().m3101G(1, str);
            id.d0().c1(str);
        }
    }

    @JavascriptInterface
    public void disableAddon(String str) {
        oe.m2550g().m2553c(str);
    }

    @JavascriptInterface
    public void disableCallApp(boolean z) {
        rd.m2851M().m2896s(!z);
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    @JavascriptInterface
    public void disableClipboard(String str, boolean z) {
        td.m3094s().m3121o(str, z);
    }

    @JavascriptInterface
    public void disableCookies(boolean z) {
        if (z) {
            rd.m2851M().m2895r();
        } else {
            rd.m2851M().m2886i();
        }
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    @JavascriptInterface
    public void disableJavaScript(boolean z) {
        rd.m2851M().m2898u(!z);
        if (!z) {
            this.f986a.G1();
        }
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p != null && (m2075p instanceof WebViewBrowserController)) {
            ((WebViewBrowserController) m2075p).z0().getSettings().setJavaScriptEnabled(true);
        }
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    @JavascriptInterface
    public void disablePullToRefreshGesture(boolean z) {
        BrowserActivity browserActivity;
        int i;
        m979f("disable-pull-to-refresh-gesture", z);
        rd.m2851M().q0 = z;
        if (z) {
            browserActivity = this.f986a;
            i = R.string.toast_disable_pull_to_refresh_gesture;
        } else {
            browserActivity = this.f986a;
            i = R.string.toast_enable_pull_to_refresh_gesture;
        }
        Toast.makeText(browserActivity, i, 0).show();
    }

    @JavascriptInterface
    public void disableReadMode(boolean z) {
        rd.m2851M().f2815P = z;
        m979f("disable-read-mode", z);
    }

    @JavascriptInterface
    public void disableRule(String str, boolean z) {
        id.d0().m1651O(str, z);
    }

    @JavascriptInterface
    public void disableSearchBarHotWord(boolean z) {
        rd.m2851M().f2800A = z;
        m979f("disable-search-bar-hotword", z);
    }

    @JavascriptInterface
    public void disableSearchSuggestion(boolean z) {
        rd.m2851M().v0 = z;
        m979f("disable-search-suggestion", z);
    }

    @JavascriptInterface
    public void disableThirdCookies(boolean z) {
        rd.m2851M().h0 = z;
        m979f("disable-third-cookies", z);
        this.f986a.G1();
    }

    @JavascriptInterface
    public void dismissFloatMessageBox() {
        this.f986a.runOnUiThread(new r1(this));
    }

    @JavascriptInterface
    public void doNotShowBrowserBookmarks(boolean z) {
        rd.m2851M().f2804E = z;
        m979f("do-not-show-browser-bookmarks", z);
    }

    @JavascriptInterface
    public void doNotShowBrowserHistory(boolean z) {
        rd.m2851M().f2803D = z;
        m979f("do-not-show-browser-his", z);
    }

    @JavascriptInterface
    public void doNotShowClipboardContent(boolean z) {
        rd.m2851M().f2802C = z;
        m979f("do-not-show-clipboard-content", z);
    }

    @JavascriptInterface
    public void doNotShowSearchHistory(boolean z) {
        rd.m2851M().f2801B = z;
        m979f("do-not-show-search-his", z);
    }

    @JavascriptInterface
    public void doNotUploadUXData(boolean z) {
        rd.m2851M().f2816Q = z;
        m979f("dont-upload-user-exp-data", z);
    }

    @JavascriptInterface
    public void doTest() {
        qi.m2813d().m2817e(18);
    }

    @JavascriptInterface
    public void donateTryApp(String str) {
        this.f986a.runOnUiThread(new p0(str));
    }

    @JavascriptInterface
    public void downloadImage(String str) {
    }

    @JavascriptInterface
    public void downloadPayQrcode(int i) {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath();
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            absolutePath = nc.m2298A().m2319d();
        }
        xb.m3499l().m3500e(absolutePath, i == 1 ? "https://www.xbext.com/img/qrcode_airpay_for_phone.jpg" : "https://www.xbext.com/img/qrcode_wx_for_phone.png", new a1());
    }

    @JavascriptInterface
    public void dumpDom(String str) {
        String str2 = nc.m2298A().m2319d() + "/dom_dump.txt";
        try {
            qc.m2797x(str.getBytes("utf-8"), str2);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.f986a.runOnUiThread(new q0(str2));
    }

    /* renamed from: e */
    public final void m978e(String str, String str2) {
        if (TextUtils.isEmpty(str) || !rd.m2851M().f2838m) {
            if (rd.m2851M().m2866E() != 4096) {
                this.f986a.v0().m769O(false);
            }
            fd.m1172a();
        } else {
            ld m2075p = this.f986a.l0().m2075p();
            if (m2075p instanceof WebViewBrowserController) {
                ke.m1913h().m1920k(str, new d1((ne) ((WebViewBrowserController) m2075p).z0()), 0);
            }
        }
    }

    @JavascriptInterface
    public void elementCanSwipe(boolean z) {
        this.f986a.D0(z);
        if (z) {
            Log.i("bf_indicator", " current elemet can swipe");
        }
    }

    @JavascriptInterface
    public void enableAddon(String str) {
        oe.m2550g().m2554d(str);
    }

    @JavascriptInterface
    public void enableDNT(boolean z) {
        rd.m2851M().k0 = z;
        m979f("enable-dnt", z);
    }

    @JavascriptInterface
    public void enableDomainSmartAdb(String str, boolean z) {
        td.m3094s().m3122p(str, z);
        if (z) {
            rd.m2851M().f2834i = true;
            m979f("active-ad-block", true);
        }
        id.d0().N0();
    }

    @JavascriptInterface
    public void enableRemoteDebug(boolean z) {
        rd.m2851M().m0 = z;
        m979f("enable-remote-debug", z);
        this.f986a.runOnUiThread(new RunnableC0249g(this, z));
    }

    @JavascriptInterface
    public void enableSmartAdb(boolean z) {
        id.d0().m1654R(z);
    }

    @JavascriptInterface
    public void enableViewInDesktop(String str, boolean z) {
        td.m3094s().m3123q(str, z);
    }

    @JavascriptInterface
    public void enterDevToolSelectMode() {
        this.f986a.f539f = 4;
    }

    @JavascriptInterface
    public void enterFullScreenMode(boolean z) {
        Handler r02;
        Runnable runnableC0248f;
        if (z) {
            r02 = this.f986a.r0();
            runnableC0248f = new RunnableC0247e();
        } else {
            r02 = this.f986a.r0();
            runnableC0248f = new RunnableC0248f();
        }
        r02.postDelayed(runnableC0248f, 1000L);
    }

    @JavascriptInterface
    public void exitDevToolSelectMode() {
        this.f986a.f539f = 0;
    }

    @JavascriptInterface
    public void exitMediaPlayer() {
        this.f986a.runOnUiThread(new g1());
    }

    @JavascriptInterface
    public void exitReadMode(String str, String str2, String str3, String str4) {
        this.f986a.runOnUiThread(new f1());
    }

    @JavascriptInterface
    public void exportBookmarkToHtml() {
        if (p000.o0.m2459a(this.f986a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            cj.m496z().m527u();
        } else {
            this.f986a.o1(this.f986a.getString(R.string.perm_this_feature));
        }
    }

    /* renamed from: f */
    public final void m979f(String str, boolean z) {
        if (m977d()) {
            rd.m2851M().w0(str, z);
            zi.m3821k().m3825m("syncable_setting").m2133p();
        }
    }

    @JavascriptInterface
    public String fetchCacheDataWithJson() {
        return zd.m3742o().m3747m();
    }

    @JavascriptInterface
    public void fetchScript(String str) {
        ch.m419X().m429F(str);
    }

    @JavascriptInterface
    public void forceOpenInBg(boolean z) {
        rd.m2851M().f2847v = z;
        m979f("force-open-in-bg", z);
    }

    @JavascriptInterface
    public void forceOpenInNewTab(boolean z) {
        rd.m2851M().f2848w = z;
        m979f("force-open-in-new-tab", z);
    }

    @JavascriptInterface
    public void foreUserScalable(boolean z) {
        rd.m2851M().f2813N = z;
        m979f("force-user-scalable", z);
    }

    @JavascriptInterface
    public void foundAudioTag(String str) {
    }

    @JavascriptInterface
    public void foundVideoTag(String str) {
    }

    /* renamed from: g */
    public final void m980g(String str, int i) {
        rd.m2851M().x0(str, i);
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0089 A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:10:0x0057, B:12:0x0089, B:14:0x008f, B:16:0x00de, B:19:0x00e8, B:22:0x00f9, B:25:0x0107, B:31:0x011a), top: B:9:0x0057 }] */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getAdbLogs(String str, int i, int i2) {
        String str2;
        String[] strArr;
        Cursor query;
        String str3;
        String[] strArr2;
        String str4;
        JSONArray jSONArray = new JSONArray();
        String str5 = null;
        if (TextUtils.isEmpty(str) || str.equals("all")) {
            str2 = null;
            strArr = null;
        } else {
            if (str.indexOf(".") > 0) {
                strArr2 = new String[]{str};
                str4 = "host = ?";
            } else {
                try {
                    String str6 = new String(Base64.decode(str, 2), "utf8");
                    try {
                        str3 = URLDecoder.decode(str6, "utf-8");
                    } catch (UnsupportedEncodingException e) {
                        e = e;
                        str5 = str6;
                        e.printStackTrace();
                        str3 = str5;
                        strArr2 = new String[]{str3};
                        str4 = "origin_url = ?";
                        str2 = str4;
                        strArr = strArr2;
                        query = uh.s0().getReadableDatabase().query("ad_block_log", th.f3100o, str2, strArr, null, null, "last_hit DESC LIMIT " + i + "  OFFSET " + i2);
                        if (query != null) {
                        }
                        return jSONArray.toString();
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                }
                strArr2 = new String[]{str3};
                str4 = "origin_url = ?";
            }
            str2 = str4;
            strArr = strArr2;
        }
        try {
            query = uh.s0().getReadableDatabase().query("ad_block_log", th.f3100o, str2, strArr, null, null, "last_hit DESC LIMIT " + i + "  OFFSET " + i2);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("host"));
                        int i3 = query.getInt(query.getColumnIndex("rule_type"));
                        String string2 = query.getString(query.getColumnIndex("block_url"));
                        int i4 = query.getInt(query.getColumnIndex("hit_times"));
                        String string3 = query.getString(query.getColumnIndex("rule_hash"));
                        String m2536m = oc.m2536m(query.getLong(query.getColumnIndex("last_hit")));
                        String string4 = query.getString(query.getColumnIndex("rule_data"));
                        if (string4.indexOf("}") > 0 && string4.indexOf("--") < 0) {
                            string4 = "📎(mark)";
                        }
                        jSONObject.put("origin_host", string);
                        jSONObject.put("rule", string4);
                        jSONObject.put("rule_hash", string3);
                        if (string2 == null) {
                            string2 = "";
                        }
                        jSONObject.put("block_url", string2);
                        jSONObject.put("hit_times", i4);
                        jSONObject.put("disabled", i3 == -2);
                        jSONObject.put("last_hit", m2536m);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getAddonListWithJson(int i) {
        return oe.m2550g().m2556f(i);
    }

    @JavascriptInterface
    public void getBase64FromBlobData(String str) {
        this.f986a.runOnUiThread(new w1(str));
    }

    @JavascriptInterface
    public String getBfGestureName() {
        return rd.m2851M().n0 == 0 ? this.f986a.getString(R.string.bf_gesture_none) : rd.m2851M().n0 == 1 ? this.f986a.getString(R.string.bf_gesture_normal) : rd.m2851M().n0 == 2 ? this.f986a.getString(R.string.bf_gesture_edge) : rd.m2851M().n0 == 3 ? this.f986a.getString(R.string.bf_gesture_bottom) : this.f986a.getString(R.string.bf_gesture_normal);
    }

    @JavascriptInterface
    public int getBookmarkStatus(String str) {
        return uh.s0().r0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0137 A[LOOP:0: B:18:0x0095->B:36:0x0137, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0134 A[EDGE_INSN: B:37:0x0134->B:38:0x0134 BREAK  A[LOOP:0: B:18:0x0095->B:36:0x0137], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4 A[Catch: Exception -> 0x0160, TryCatch #0 {Exception -> 0x0160, blocks: (B:40:0x015c, B:47:0x019a, B:48:0x019e, B:50:0x01a4, B:52:0x01c0, B:53:0x01d3, B:54:0x01da, B:66:0x01d7), top: B:39:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0239  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getBookmarks(String str, String str2, String str3) {
        JSONArray jSONArray;
        String str4;
        String[] strArr;
        String str5;
        JSONArray jSONArray2;
        String str6;
        String str7;
        String str8;
        Iterator it;
        String str9;
        Comparator c0266v;
        hh hhVar;
        int i;
        String string;
        String string2;
        Long valueOf;
        String str10 = "";
        if (!m977d()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray3 = new JSONArray();
        boolean z = false;
        try {
            if (TextUtils.isEmpty(str)) {
                try {
                    str4 = "parent = ?";
                    strArr = new String[]{str2};
                } catch (Exception e) {
                    e = e;
                    jSONArray = jSONArray3;
                    e.printStackTrace();
                    if (z) {
                    }
                    return jSONArray.toString();
                }
            } else {
                str4 = "title LIKE  ? OR url LIKE ?";
                strArr = new String[]{"%" + str + "%", "%" + str + "%"};
            }
            Cursor query = uh.s0().getReadableDatabase().query("bookmark", th.f3087b, str4, strArr, null, null, "item_order ASC");
            String str11 = "status";
            String str12 = "item_order";
            String str13 = "url";
            if (query != null) {
                if (query.moveToFirst()) {
                    String u02 = uh.s0().u0();
                    boolean z2 = false;
                    while (true) {
                        try {
                            hhVar = new hh();
                            i = query.getInt(query.getColumnIndex("_id"));
                            string = query.getString(query.getColumnIndex("title"));
                            string2 = query.getString(query.getColumnIndex(str13));
                            valueOf = Long.valueOf(query.getLong(query.getColumnIndex("last_visit")));
                            jSONArray2 = jSONArray3;
                        } catch (Exception e2) {
                            e = e2;
                            jSONArray = jSONArray3;
                            z = z2;
                            e.printStackTrace();
                            if (z) {
                            }
                            return jSONArray.toString();
                        }
                        try {
                            int i2 = query.getInt(query.getColumnIndex("type"));
                            str5 = str10;
                            int i3 = query.getInt(query.getColumnIndex(str12));
                            str7 = str12;
                            int i4 = query.getInt(query.getColumnIndex(str11));
                            str6 = str11;
                            String string3 = query.getString(query.getColumnIndex("parent"));
                            if (hasUnlocked() || i2 != 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(string3)) {
                                str8 = str13;
                            } else {
                                str8 = str13;
                                if (!string3.equals("/") && u02.indexOf(string3) >= 0) {
                                    if (query.moveToNext()) {
                                        break;
                                    }
                                    jSONArray3 = jSONArray2;
                                    str10 = str5;
                                    str12 = str7;
                                    str11 = str6;
                                    str13 = str8;
                                }
                            }
                            if (i3 == 0) {
                                i3 = i;
                                z2 = true;
                            }
                            hhVar.f1618a = string;
                            hhVar.f1619b = string2;
                            hhVar.f1622e = i2;
                            hhVar.f1621d = i3;
                            hhVar.f1620c = valueOf.longValue();
                            hhVar.f1623f = i4;
                            arrayList.add(hhVar);
                            if (query.moveToNext()) {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            z = z2;
                            jSONArray = jSONArray2;
                            e.printStackTrace();
                            if (z) {
                            }
                            return jSONArray.toString();
                        }
                    }
                    z = z2;
                } else {
                    str5 = "";
                    jSONArray2 = jSONArray3;
                    str6 = "status";
                    str7 = "item_order";
                    str8 = "url";
                    z = false;
                }
                try {
                    query.close();
                } catch (Exception e4) {
                    e = e4;
                    jSONArray = jSONArray2;
                    e.printStackTrace();
                    if (z) {
                    }
                    return jSONArray.toString();
                }
            } else {
                str5 = "";
                jSONArray2 = jSONArray3;
                str6 = "status";
                str7 = "item_order";
                str8 = "url";
                z = false;
            }
        } catch (Exception e5) {
            e = e5;
            jSONArray = jSONArray3;
            z = false;
        }
        if (str3.equals("date")) {
            c0266v = new C0254k(this);
        } else {
            if (!str3.equals("name")) {
                str3.equals("type");
                Collections.sort(arrayList, new g0(this));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    hh hhVar2 = (hh) it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", oc.m2537n(hhVar2.f1619b));
                    if ((hhVar2.f1623f & 2) == 2) {
                        str9 = "📌 " + hhVar2.f1618a;
                    } else {
                        str9 = hhVar2.f1618a;
                    }
                    jSONObject.put("title", str9);
                    String str14 = str8;
                    jSONObject.put(str14, hhVar2.f1619b);
                    jSONObject.put("icon_uri", vd.m3309c().m3310a(hhVar2.f1619b));
                    jSONObject.put("type", hhVar2.f1622e);
                    String str15 = str7;
                    jSONObject.put(str15, hhVar2.f1621d);
                    StringBuilder sb = new StringBuilder();
                    sb.append(hhVar2.f1620c);
                    String str16 = str5;
                    sb.append(str16);
                    jSONObject.put("timestamp", sb.toString());
                    String str17 = str6;
                    jSONObject.put(str17, hhVar2.f1623f);
                    jSONArray = jSONArray2;
                    try {
                        jSONArray.put(jSONObject);
                        jSONArray2 = jSONArray;
                        str6 = str17;
                        str8 = str14;
                        str7 = str15;
                        str5 = str16;
                    } catch (Exception e6) {
                        e = e6;
                        e.printStackTrace();
                        if (z) {
                        }
                        return jSONArray.toString();
                    }
                }
                jSONArray = jSONArray2;
                if (z) {
                    uh.s0().H0();
                }
                return jSONArray.toString();
            }
            c0266v = new C0266v(this);
        }
        Collections.sort(arrayList, c0266v);
        Collections.sort(arrayList, new g0(this));
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        jSONArray = jSONArray2;
        if (z) {
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public boolean getBooleanPreference(String str) {
        if (!m977d()) {
            return false;
        }
        if (str.equals("support_proxy")) {
            return rd.m2851M().m2879T("support_proxy", "false").equals("true");
        }
        if (!str.equals("enable_javascript") && !str.equals("enable_call_app") && !str.equals("accept_cookies") && !str.equals("support-cookies-in-priv") && !str.equals("save-user-password") && !str.equals("open-unclose-tab") && !str.equals("support-switch-tab-gesture") && !str.equals("show-ad-block-toast") && !str.equals("follow-sys-dark-mode") && !str.equals("enable_geolocation") && !str.equals("use-public-download-dir")) {
            return str.equals("show_security_warnings") ? rd.m2851M().T0() : str.equals("dont-upload-user-exp-data") ? rd.m2851M().m2880U(str, false) : str.equals("auto-sniff-media") ? rd.m2851M().m2880U(str, rd.m2851M().f2811L) : str.equals("auto-clean-web-cache") ? rd.m2851M().m2880U(str, rd.m2851M().f0) : str.equals("confirm-when-close-tabs") ? rd.m2851M().m2880U(str, true) : rd.m2851M().m2880U(str, false);
        }
        return rd.m2851M().m2880U(str, true);
    }

    @JavascriptInterface
    public String getBrowserInfoObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package_name", this.f986a.getPackageName());
            jSONObject.put("channel", nc.m2298A().m2323h());
            jSONObject.put("lang", nc.m2298A().m2301D());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public int getBrowserState() {
        return this.f986a.m0();
    }

    @JavascriptInterface
    public String getBrowsreInfo() {
        return "\n            <li class=\"table-view-cell\">app key: " + nc.m2298A().m2320e() + "</li>\n            <li class=\"table-view-cell\">sig:" + nc.m2298A().m2304G() + "</li>\n            <li class=\"table-view-cell\">version name: " + nc.m2298A().m2309L() + "</li>\n            <li class=\"table-view-cell\">version code: " + nc.m2298A().m2308K() + "</li>\n            <li class=\"table-view-cell\">channel code: " + nc.m2298A().m2323h() + "</li>\n            <li class=\"table-view-cell\">android id: " + nc.m2298A().m2318c() + "</li>\n            <li class=\"table-view-cell\">device id: " + nc.m2298A().m2328m() + "</li>\n            <li class=\"table-view-cell\">mobile model: " + nc.m2298A().m2327l() + "</li>\n            <li class=\"table-view-cell\">language code: " + nc.m2298A().m2301D() + "</li>\n            <li class=\"table-view-cell\">country code: " + nc.m2298A().m2324i() + "</li>\n            <li class=\"table-view-cell\">mobile imei: " + nc.m2298A().m2341z() + "</li>\n            <li class=\"table-view-cell\">screen size: " + getScreenSize() + "</li>\n            <li class=\"table-view-cell\">screen density: " + getScreenDensity() + "</li>\n            <li class=\"table-view-cell\">os build tag: " + nc.f2323p + "</li>\n            <li class=\"table-view-cell\">os name: " + nc.f2323p.toLowerCase().substring(0, 7) + "</li>\n            <li class=\"table-view-cell\">phone model: " + Build.MODEL + "</li>\n            <li class=\"table-view-cell\">phone os: " + Build.VERSION.RELEASE + " api level:" + Build.VERSION.SDK + "</li>\n            <li class=\"table-view-cell\">package name: " + this.f986a.getPackageName() + "</li>\n            <li class=\"table-view-cell\">system app: " + nc.m2298A().m2313P() + "</li>\n            <li class=\"table-view-cell\">cache dir: " + nc.m2298A().m2331p() + "</li>\n            <li class=\"table-view-cell\">download dir: " + rd.m2851M().m2871J() + "</li>\n            <li class=\"table-view-cell\">backupUserData dir: " + nc.m2298A().m2330o() + "</li>\n            <li class=\"table-view-cell\">use memory: " + oc.m2535l(oc.m2523U()) + "</li>\n            <li class=\"table-view-cell\">url rules: " + id.d0().a0() + "</li>\n            <li class=\"table-view-cell\">element rules: " + id.d0().j0() + "</li>\n            <li class=\"table-view-cell\">regular rules: " + id.d0().e0() + "</li>\n            <li class=\"table-view-cell\">exception rules: " + id.d0().k0() + "</li>\n            <li class=\"table-view-cell\">user mark rules: " + id.d0().n0() + "</li>\n            <li class=\"table-view-cell\">is default browser: " + isDefaultBrowser() + "</li>\n";
    }

    @JavascriptInterface
    public String getChannelCode() {
        return nc.m2298A().m2323h();
    }

    @JavascriptInterface
    public String getConfigValue(String str, String str2) {
        return (str.equals("file_order") || str.equals("bm_order")) ? rd.m2851M().m2879T(str, str2) : str2;
    }

    @JavascriptInterface
    public int getCountAdbLogs() {
        return uh.s0().x0(uh.s0().getReadableDatabase(), "ad_block_log");
    }

    @JavascriptInterface
    public int getCountCustomAdRules() {
        return uh.s0().x0(uh.s0().getReadableDatabase(), "ad_block_rule");
    }

    @JavascriptInterface
    public int getCountHistories() {
        return uh.s0().x0(uh.s0().getReadableDatabase(), "history");
    }

    @JavascriptInterface
    public String getCurrentDownloaderName() {
        String m2879T = rd.m2851M().m2879T("default_downloader", "com.x.browser.downloader");
        if (m2879T.equals("com.x.browser.downloader")) {
            return this.f986a.getString(R.string.title_default_downloader);
        }
        if (m2879T.equals("com.android.providers.downloads")) {
            return this.f986a.getString(R.string.title_system_downloader);
        }
        fh m2555e = oe.m2550g().m2555e(m2879T);
        return m2555e != null ? m2555e.f1321a : this.f986a.getString(R.string.title_default_downloader);
    }

    @JavascriptInterface
    public String getCustomAdRules(String str, int i, int i2) {
        String str2;
        String[] strArr;
        JSONArray jSONArray = new JSONArray();
        if (str.indexOf(".") > 0) {
            str2 = "host = ?";
            strArr = new String[]{str};
        } else {
            str2 = null;
            strArr = null;
        }
        try {
            Cursor query = uh.s0().getReadableDatabase().query("ad_block_rule", th.f3092g, str2, strArr, null, null, "_id DESC LIMIT " + i + "  OFFSET " + i2);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("host"));
                        int i3 = query.getInt(query.getColumnIndex("rule_type"));
                        String string2 = query.getString(query.getColumnIndex("rule_hash"));
                        String string3 = i3 == 2 ? "📎(mark)" : query.getString(query.getColumnIndex("rule_data"));
                        if (TextUtils.isEmpty(string)) {
                            string = "*";
                        }
                        jSONObject.put("origin_host", string);
                        jSONObject.put("rule", string3);
                        jSONObject.put("rule_hash", string2);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getCustomSearches() {
        JSONArray jSONArray;
        String m2879T = rd.m2851M().m2879T("custom_search_url", "https://www.google.com/search?q=test&");
        String m2879T2 = rd.m2851M().m2879T("custom_search_urls", "[]");
        JSONArray jSONArray2 = new JSONArray();
        try {
            jSONArray = new JSONArray(m2879T2);
        } catch (Exception unused) {
        }
        try {
            if (!TextUtils.isEmpty(m2879T)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("title", this.f986a.getString(R.string.search_name_custom));
                jSONObject.put("url", m2879T);
                jSONObject.put("id", oc.m2537n(m2879T));
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused2) {
            jSONArray2 = jSONArray;
            jSONArray = jSONArray2;
            return jSONArray.toString();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getCustomUAStrings() {
        String m2879T = rd.m2851M().m2879T("custom_ua", "");
        JSONArray jSONArray = new JSONArray();
        try {
            if (m2879T.indexOf("[") >= 0 && m2879T.indexOf("{") >= 0) {
                jSONArray = new JSONArray(m2879T);
            } else if (!m2879T.equals("") && !m2879T.equals("[]")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("title", "Custom UA");
                jSONObject.put("ua_string", m2879T);
                jSONObject.put("id", oc.m2537n(m2879T));
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getDeviceId() {
        return nc.m2298A().m2328m();
    }

    @JavascriptInterface
    public String getDomAdRuleData() {
        return id.d0().m1660X();
    }

    @JavascriptInterface
    public String getDownloadDir() {
        return rd.m2851M().f2845t ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() : rd.m2851M().m2871J();
    }

    @JavascriptInterface
    public String getDownloadInfo(String str) {
        pd.C0531l m2650p = pd.m2624s().m2650p(str);
        JSONObject jSONObject = new JSONObject();
        if (m2650p != null) {
            long j = m2650p.f2610h + m2650p.f2611i;
            String m2535l = oc.m2535l(j);
            String m2535l2 = oc.m2535l(m2650p.f2612j);
            String format = String.format("%s/%s", m2535l, m2535l2);
            String m2535l3 = oc.m2535l(m2650p.m2660a());
            try {
                jSONObject.put("downloaded", j);
                jSONObject.put("total", m2650p.f2612j);
                jSONObject.put("status", m2650p.f2613k);
                jSONObject.put("text_progress", format);
                jSONObject.put("text_total", m2535l2);
                jSONObject.put("text_speed", m2535l3);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getElementRules(String str) {
        String m2996m = sc.m2996m(str);
        JSONArray jSONArray = new JSONArray();
        ArrayList<String> m1661Y = id.d0().m1661Y(m2996m);
        ArrayList<String> m1661Y2 = id.d0().m1661Y(str);
        ArrayList<String> m1661Y3 = id.d0().m1661Y("*");
        if (m1661Y != null) {
            for (int i = 0; i < m1661Y.size(); i++) {
                String str2 = m1661Y.get(i);
                if (id.d0().y0(str2 + "@" + m2996m) && id.d0().y0(str2 + "@" + str)) {
                    jSONArray.put(m1661Y.get(i));
                }
            }
        }
        if (m1661Y2 != null) {
            for (int i2 = 0; i2 < m1661Y2.size(); i2++) {
                String str3 = m1661Y2.get(i2);
                if (id.d0().y0(str3 + "@" + str) && id.d0().y0(str3 + "@" + m2996m)) {
                    jSONArray.put(str3);
                }
            }
        }
        if (m1661Y3 != null) {
            for (int i3 = 0; i3 < m1661Y3.size(); i3++) {
                String str4 = m1661Y3.get(i3);
                if (id.d0().y0(str4) && id.d0().y0(str4 + "@" + m2996m) && id.d0().y0(str4 + "@" + str)) {
                    jSONArray.put(str4);
                }
            }
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getExchangeCodeOptions() {
        String str = he.m1471k().m1482i() + "/exchange?user_id=" + cj.m496z().m498B().m339K() + "&channel_code=" + nc.m2298A().m2323h();
        return "";
    }

    @JavascriptInterface
    public String getFileList(String str, String str2) {
        if (p000.o0.m2459a(this.f986a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return ud.m3191e().m3195d(str, str2);
        }
        this.f986a.o1(this.f986a.getResources().getString(R.string.perm_this_feature));
        return "";
    }

    @JavascriptInterface
    public String getGestureActionDesc(String str) {
        return this.f986a.h0(rd.m2851M().m2872K(str));
    }

    @JavascriptInterface
    public String getGoogleTranUrl() {
        nc.m2298A().m2310M();
        return "//translate.google.com/translate_a/element.js?cb=googleTranslateElementInit";
    }

    @JavascriptInterface
    public String getH5storeItems(String str) {
        String str2;
        String[] strArr;
        String str3;
        JSONArray jSONArray = new JSONArray();
        String[] strArr2 = {str};
        if (str.equals("latest")) {
            str2 = "created_at DESC";
            str3 = null;
            strArr = null;
        } else {
            str2 = "score DESC";
            strArr = strArr2;
            str3 = "cate_id = ?";
        }
        try {
            Cursor query = uh.s0().getReadableDatabase().query("h5store", th.f3095j, str3, strArr, null, null, str2, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("title"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        String string3 = query.getString(query.getColumnIndex("intro"));
                        int i = query.getInt(query.getColumnIndex("ctr_flag"));
                        jSONObject.put("title", string);
                        jSONObject.put("url", string2);
                        jSONObject.put("intro", string3);
                        jSONObject.put("ctr_flag", i);
                        jSONObject.put("icon_url", ee.m1062d().m1063a(string2, 7));
                        if (uh.s0().z0(uh.s0().getWritableDatabase(), string2)) {
                            jSONObject.put("added", true);
                        } else {
                            jSONObject.put("added", false);
                        }
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                } else {
                    try {
                        Toast.makeText(this.f986a, "no data please reload page", 0).show();
                        dc.m953e().m959g("browser.h5store");
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        return jSONArray.toString();
                    }
                }
                query.close();
            }
        } catch (Exception e2) {
            e = e2;
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getHistories(String str, int i, int i2) {
        String str2;
        String[] strArr;
        if (!m977d()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = null;
                strArr = null;
            } else {
                strArr = new String[]{"%" + str + "%", "%" + str + "%"};
                str2 = "title LIKE ? OR url LIKE ?";
            }
            Cursor query = uh.s0().getReadableDatabase().query("history", th.f3086a, str2, strArr, null, null, "last_visit DESC LIMIT " + i + "  OFFSET " + i2);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("title"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        long j = query.getLong(query.getColumnIndex("last_visit"));
                        try {
                            String m2543t = oc.m2543t(this.f986a, j);
                            String m3310a = vd.m3309c().m3310a(string2);
                            jSONObject.put("id", oc.m2537n(string2));
                            jSONObject.put("title", string);
                            jSONObject.put("url", string2);
                            jSONObject.put("visit", j);
                            jSONObject.put("last_visit", m2543t);
                            jSONObject.put("icon_uri", "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAA8FBMVEUAAAB4SSB3QhR7TSd6US2JSQ59RRN7Rhl4PQpzPQ2GSQ+GSBFuOg5/SBh8SRx/PgdtOgl3PQuFRxBmOQvtzpGPRgLw1p/03a3iwYJ1OQKAPwXatXUdTA3SrGvMo2KNUhWbYSXn1p+7ik/z4rzCllmnczexf0MhVRFrOgbiyoyfCgSSFAQoYRa9vYjay5dkfEOURR/JxpOIlFtZi0FRazM8YSU3WR+PLRGhwYvhrYSXomXQg2S+X0a2UTs7eiTl37agrXBKfi+vNSatGhPE2rbPl3DIdFh1jlSdUirpwJSytYAubRueKhjg7NaGonO1bUtNntHaAAAAFHRSTlMAPncsHOudY9u618WShVHw6sqvypFNNF0AAAVnSURBVFjD5ZdpW9pAFIVNwiIiUJVgZmLIQhKRRYsLCsV9X9r+/3/Te+8MmfAARdQvfXqMmDC5L+eemcSw8o9Ly3wJJlNa1b6CUy6yb18AMnJZ/gUgo5Q1OQPQZzFrJnAAZHwqYx0wxGGrxicw+WKWOATKfHyqCEOcJmMF2WnpA1NljjmIWheBcX1JTh7DUX6aTV3kvmRUxmZWcYRy5JDrH7Gj/DBuiryWMqSRHRJhGOd0QIaWtiMNEUYdV7SlJ4vEEaIEB8XycnbmK5vLvGcpg52F2jTesZTN96ioLWprvh0vCoIg9lxJAk/lXGkeT5/LiepWFWXZgUBtZvDkNe2vflwvhk+PvATjBoiRsj1KvJhFd8VZuWtZWWXLTw/HqLCalhWJNy0Hxksz5kvkHNlTJUGKojzFtLNmTJrJayu6S8NWqqJWjRFNe0p7VcfF9OHMwDT1NCeXhVW2Rn6sqpVgakRy7RrJVyjim3Ww7Jmb6ZArkAz58WxFIQEpBEZyJGTZLnZMxKyRDsetYxw0pkDSR227lpYgebLlupktp2crFENuyhBtoG3YiCXfEOMB2sfc3VRIOuZmufQZe5OGiEEcf3+f/EiFIm0sK6moOcyk7FpxlBu0c3Z0fXAoUTVqyeQE8nguARV4KEH1FMfvDh8Pu4AB1YYXRxed3QMk+WTLxiBwfidB9WmQf3V9cdE5uSJQ7/ro7qjT2RnKqOTp9iQos8Ed9DgGiYy710dnR53dfg/8bF9dnP2Eg50DX06ciNTBv9MgDiAVzxBqr6F2iI6uXs/uTuDgWA6q023OdNUaQ4Anw5YpH77e3b1C7SFwGi+dx1+wv3PsJ2sJQSGEzlhezRrDqzuCeYgJRKzDztmvXag9aGw3Gt1OB/d3TvZFSOpzo2bqoWmdISDmtFbleq4Nd0/6WHtwCaAecPCgDyCUWEjcDR3eLGTUgmx6OAIgb9wa5AuFWHt82Wg0/BPYG4N8QQo4566LDwSJtG/chm4RZCWgF6SMQZcHtC9mzceVRHGDmluGAmW2GHTrAMhVoF5f1gIIQiJLJ1115WJzANrChFRITdeq2a4C0bRRZ/1ug9R7PD5+7In8fB8wtIR4pUwA1VszsmJIL6gqkH/Y3909fiHMNsj3t/HSo9aqpIglDwLKUtMDo64lp19cq/vdHhQTiEQc0PPvHwSqc27mJ0HGFj7+8AiHKUwiTQnfhEkbtM4JZLtc3oyUtC0GyQUEIhLdg6ZAorVR67c/DkmClIwigOiahQQESHIatJEEPrg9daokj/Fxa0o5aNghUHAzqCmSEgXkD0a3rYjubXuWyyrlmSCbQD8gghkp1VCDh5t2G5etaG3W45sOrdli/K19PkCO/KENSc/3o7dW+zQAPySH87XMFKhckSAI4bR1O7q3wEBi5nlw/3D+1gJM1E3+3waMb854cFzlPJTn3H9vt1u3N+ejhx+gh9H5zc1tq91un36PbWJgQHixMZW1UoHTOiJTVvB02gaYVJsgXuDIcAACqvPZj9w6rexEdhh7T0/fUU9eFIQJJJHH+frMZ3ToLSDb8gX9k+hIQpQgoTlflnOcgaW9PcBYSFFbut6Wr6FLt/15lmILXcyXPRZwONxkZ6tkwsRNlY5/EzmwxZzxDW3us3oBhkMqtGfLEQo9xhkENFfaBoPupsuV6rCFkckYK8znUEyMcS90ZLmqTwSLAmxztujriAbLElBBXQFSkCDycJixjfzi7zTrFcbQVhQH4RgQhkEceS7HAUxZBzuLVS7g+VTjSkF1om8FhVlkKp9bZVMi9mpB15b7hp1f36hMICqrGzk9b6wsr4xRzuv6Oqqk58uakVn5T/UHcaonOO1JaeYAAAAASUVORK5CYII=");
                            jSONObject.put("icon_uri", m3310a);
                            jSONArray.put(jSONObject);
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            return jSONArray.toString();
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e2) {
            e = e2;
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getHosts(int i) {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = this.f986a.getContentResolver().query(BrowserProvider.f891j, th.f3093h, "host_type = ?", new String[]{i + ""}, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("host", query.getString(query.getColumnIndex("host")));
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getImageResWithJson() {
        return wd.m3379k().m3387j();
    }

    @JavascriptInterface
    public String getInjectCss() {
        if (!rd.m2851M().k0()) {
            return rd.m2851M().f2841p ? getNightCSS() : "";
        }
        int i = rd.m2851M().D0;
        if (i == -15066598 || i == -13882324) {
            return getNightCSS();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("data:text/css,._test{}html,body,table,tr,td,th,tbody,form,article,dt,ul,ol,li,dl,dd,section,footer,nav,strong,aside,header,label,address,bdo,big,blockquote,caption,em,center,cite,dialog,dir,fieldset,figcaption,figure,main,pre,small,h1,h2,h3,h4,h5,h6{background:");
        stringBuffer.append(oc.m2526c(i));
        stringBuffer.append("!important;background-image:none!important;background-color:");
        stringBuffer.append(oc.m2526c(i));
        stringBuffer.append("!important;color:#272727!important;}");
        stringBuffer.append("a{color:#4B4B4B!important;}");
        stringBuffer.append("div{background-color:transparent!important;}");
        stringBuffer.append("div[jsmodel=\"AHO0ue\"]{background-color:" + oc.m2526c(i) + "!important;}");
        return stringBuffer.toString();
    }

    @JavascriptInterface
    public int getIntPreference(String str) {
        return rd.m2851M().m2878S(str, 0);
    }

    @JavascriptInterface
    public String getJsModuleListenerMethods() {
        return ch.m419X().m434K();
    }

    @JavascriptInterface
    public String getLastSelectUAId() {
        return lf.f2114e;
    }

    @JavascriptInterface
    public String getLogs() {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = uh.s0().getReadableDatabase().query("event_log", th.f3098m, null, null, null, null, "create_at DESC", null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("event_message"));
                        String m2539p = oc.m2539p(query.getLong(query.getColumnIndex("create_at")));
                        jSONObject.put("event_message", string);
                        jSONObject.put("create_at", m2539p);
                        jSONArray.put(jSONObject);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getMenuConfig(String str) {
        return xd.m3515i().m3522g(str);
    }

    @JavascriptInterface
    public String getNightCSS() {
        return "data:text/css,.toggle.active{background-color: transparent;border: 2px solid #579ef1;box-shadow: inset 0 0 0 13px #579ef1!important;}html,body,iframe,table,tr,td,th,tbody,form,article,dt,ul,ol,li,dl,dd,section,footer,nav,strong,aside,header,label,address,bdo,big,blockquote,caption,center,cite,dialog,dir,fieldset,figcaption,figure,main,pre,small,h1,h2,h3,h4,h5,h6{background:#000000!important;background-image:none!important;background-color:#000000!important;color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}div{background-color:transparent!important;color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}div[class=\"game-icon-layer\"],div[id=\"slides\"],div[class=\"icon\"]{background:none!important}p{color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}html,body{scrollbar-base-color:#46567b!important;scrollbar-face-color:#56688f!important;scrollbar-shadow-color:#222!important;scrollbar-highlight-color:#56688f!important;scrollbar-dlight-color:#2e3952!important;scrollbar-darkshadow-color:#222!important;scrollbar-track-color:#46567b!important;scrollbar-arrow-color:#000!important;scrollbar-3dlight-color:#7a7967!important}input,select,button,textarea{box-shadow:0 0 0!important;color:#7f7f7f!important;background-color:#000000!important;border-color:#212A32!important;opacity:1}span,em{background-color:transparent!important;color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}input:focus,select:focus,option:focus, button:focus,textarea:focus{background-color:#000000!important;color:#7f7f7f!important;border-color:#7f7f7f!important;outline:2px solid #7f7f7f!important}input[type=text],input[type=password]{background-image:none!important}input[type=submit],button{border:1px solid #212A32!important}img[src],input[type=image],input[type=checkbox],input[type=file]{opacity:.3}a,a *{background-color:transparent!important;color:#5C84AC!important;text-decoration:none!important;border-color:#212A32!important;text-shadow:0 0 0!important}a:visited,a:visited *{color:#3C648C!important}a:active{color:none!important;border-color:none!important}a img{background:none!important}button.suggest-item-title{background-color:#000000!important;color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}div:empty,div[id=\"x-video-button\"],div[class=\"x-advert\"],div[class=\"player_controls svp_ctrl\"]{background-color:transparent!important}span,em{background-color:transparent!important;color:#7f7f7f!important;border-color:#212A32!important;box-shadow:0 0 0!important;text-shadow:0 0 0!important}html input[type=image]:hover{opacity:1}div[class=\"img-view\"],ul[id=\"imgview\"],a[class^=\"prev\"],a[class^=\"next\"]a[class^=\"topic_img\"],a[class^=\"arrow\"],a:active[class^=\"arrow\"],a:visited[class^=\"arrow\"],img[src^=\"data\"],img[loaded=\"1\"]{background:none!important}a[class^=\"arrow\"]{height:0}.anythingSlider .arrow{background:none!important}#toolbarBox,#move_tip{background:none!important}#logolink,#mask{background-color:#000000!important;border-bottom:none!important}div::after{background-color:transparent!important}*:before,*:after{background-color:transparent!important;border-color:#212A32!important;color:#7f7f7f!important}input::-webkit-input-placeholder{color:#7f7f7f!important}div[class=\"x-prompt\"],div[class=\"x-dashboard\"]{background:none!important}div[class=\"x-progress-play-mini\"]{background:#eb3c10!important}div[class=\"suggest-box\"]{background:#000!important}div[class=\"x-console\"],div[class=\"x-progress\"],div[class=\"x-progress-seek\"]{background:none!important}div[class=\"x-progress-track\"]{background-color:#555555!important}div[class=\"x-progress-load\"]{background-color:#909090!important}div[class=\"x-progress-play\"],div[class=\"x-seek-handle\"]{background-color:#eb3c10!important}div[class=\"chain-con te\"],div[class=\"chain-arrow\"],div[class=\"toolbar\"],div[class=\"toolbar-con\"],div[id=\"index-box\"],div[class=\"suggest-div\"],div[class=\"suggest-box\"],div[class=\"nova-suggest\"],div[class=\"suggest-container\"],div.suggest-container.suggest-history,div[class=\"s-sugs\"],div[class=\"gstl_0 sbdd_a\"],div[class=\"se-inner\"],div[id=\"blabla-pro\"],div[id=\"fixedTitle\"],div[class=\"searchboxtop\"],div[select=\"domain\"],div[class=\"dialog\"],div[id=\"doc-link-box\"],div[id=\"searchInputBoxHistory\"],div[class=\"nearby-geolocate\"],div[class=\"popImgInr\"],div[class=\"sebox\"],div[class=\"suggest-pop\"],div[class=\"dbtg\"],div[class=\"nav-home ng-scope fixed-top\"],div[class=\"ui-suggestion-content\"],div[class=\"sw-cat\"],div[class=\"bxzbb se-sug J_SeIpt_Sug\"],input[id=\"J_searchtext\"],textarea.se-input,button[id=\"se-bn\"],button[id=\"index-bn\"],a.btn,div[class=\"weather-panel-in\"],div[class=\"schWrap fat\"],div[class=\"headerNav clearfix\"],div[class=\"foot_comment\"],s[class=\"weather-blank\"],select.weather-panel-province,select.weather-panel-city,select.weather-panel-town,div[node-type=\"box\"],div[class=\"lymb-thumb\"],a[class=\"signup_a\"],div[node-type=\"tipBox\"],div[class=\"common_search_sug\"],div[id=\"mHeader\"],div[class=\"fastli\"],div[class=\"search-box\"],div[class=\"dk_bar_sy1\"],span[id=\"wy\"],div[class=\"ui-suggestion\"],div[class=\"hot-sug\"],div[class=\"ui-suggestion-result no-result\"],div[class=\"ui-suggestion-clear\"],.pic-list li p,a.h-tab,.pic-list-n li p,div[class=\"wszh\"],.wszh span:first-child,div[class=\"ad_list\"],div[class=\"ui-suggestion-button\"],selection.tips-bar,a.sort-new,div[class=\"shareTip active\"],a#_allcomlist2,div[class=\"weather-panel-area-wrap\"],div[class=\"page transition center\"],option,#nav-view .rec li.add span:last-child,div[class=\"g-navbar ng-scope ng-isolate-scope\"],div[class=\"common_search shadow\"],div[class=\"ui-suggestion-quickdel\"],div[class=\"input-text search-area\"],div[class=\"-col-auto\"],div[class=\"locbar row -bg-light -ft-tertiary\"],div[class=\"log\"],div[class=\"head_channels\"],.channels ul li,nav[class=\"nav-mod\"],h3.weather-panel-tit,span.gbgs4,.ml-map,table.suggestions,.ml-settings-top,div[jsaction=\"settings.drag;pointerleave:settings.drag;pointerup:settings.drag;pointermove:settings.drag;pointerdown:settings.drag;touchstart:settings.drag;touchleave:settings.drag;touchmove:settings.drag;touchend:settings.drag\"],div.title,div.livetit,footer#ft,button#neighbor_getpos.pio-btn,div[id=\"cardsmanger\"],em.title_news,td.gssb_e,nav,h3,div[class=\"summary2\"],div.info,div.g-header-input-container,form.g-header-v1 .g-header-search-form,ul[class=\"cate\"],div[id=\"bd\"],div[id=\"doc\"],div.titlebar,div.from,div.input-container,input#searchInputBox.q,div.rt-startend-container,input#lineStartInputBox.rt-text,input#lineEndInputBox.rt-text,div.chart-hd,div.chart-nav2,div.nav-quirk,div.nav-main,div[class=\"mod-caizhong clearfix\"],div#hd.zst-top,div.table-more,div.input-container,input#q.q,a.down,p.tit,h2#navtit,div.head,ul.pick-betting,div.pick-c,div.pop-box,div.dg-foot,div.btm-bar,.errType textarea,div.gotop,div[class$=\"dsk\"],div.p_tabnav_nav,div.p_tabnav,div.bst_wrap,p.footer_c,div.footer,.pick-b,.index-widget-searchbox .search-area .se-input-poi,button#se-btn.btn.-brand,div.input-wrapper,input[class=\"search-input top-search-bar\"],app-card{background:#000000!important}div.ml-did-you-mean-query-correction-container{background-color:rgba(163,157,157,1)!important}textarea#q.g-header-q{border:#7f7f7f!important}.card-wrap app-card{border-bottom:#000000!important}.-bg-normal,.g-header-v1 .g-header-search-button,header,div#tsfi.msfi,div#gbr,button.g-header-search-button,.sumext-wenda .fold-btn,.search-mod .search-btn,ui.chart-tag,ol.gbtc{background-color:#000000!important}section[class=\"switch-page-main\"],div[class=\"container shelf\"],header[class=\"hd switch-page-tab\"],div[class=\"page center current\"],div[class=\"page transition right100\"],div[class=\"container nsh\"],.pic-list li,.pick-red li span,.pick-blue li span,h1.title,ul.item,ul.pic-list,div[class=\"page-content rank-content\"],ol.rank-list,div[class=\"page-content cate-content\"],ul[class=\"classification-nav js-classify\"],.classification-nav li,.rank-list li,div[id=\"nsh-anim\"],section.anzaibody,div.info,nav.switch-page-tab-nav,li.pic,div.content,ul.item,div.container-bd,b.name,div[class=\"flyout popover_visible\"]{background-color:#000000!important}.shelf .item li,.recommended li{border-bottom:1px solid #000000!important}.tab-cont .pitch,.pick-red li .selected,.pick-red li.selected span{background-color:#E62217!important}.pick-blue li .selected{background-color:#2152b7!important}td.dg-bet-btn.dg-bet-btn-active{background:#0a9400!important}.k3bet-table td.on{background:#0e4417!important}.select-boll-list li.active .poker-num{background:#0c5322!important}.ml-searchbox input,.ml-searchbox,html input[type=button]:hover,input[type=checkbox]:hover,input[type=file]:hover,input[type=radio]:hover,input[type=reset]:hover,input[type=submit]:hover{background-color:#343434!important;color:#7f7f7f!important}b.name,b.icon{color:#7f7f7f!important}h1#logo{background-color:transparent!important}.weather-panel-tit{border-bottom:#000000!important}select{-webkit-appearance:none!important;box-sizing:border-box!important;align-items:center!important;border:1px solid!important;border-image-source:initial!important;border-image-slice:initial!important;border-image-width:initial!important;border-image-outset:initial!important;border-image-repeat:initial!important;white-space:pre!important;-webkit-rtl-ordering:logical!important;color:#0c5322!important;background-color:#0c5322!important}div.ml-searchbox-settings-button,td#gs_tti50.gsib_a,form[id=ml-searchboxform\"],div#J_Shade{background-color:#343434!important;color:#7f7f7f!important}span.js-nodetail.btn.read-btn{background-color:#40c802!important}.pic_slider div img{opacity:.3!important}";
    }

    @JavascriptInterface
    public String getProxyTotalReceived() {
        return oc.m2535l(cj.m496z().m498B().m332D());
    }

    @JavascriptInterface
    public String getProxyTotalSend() {
        return oc.m2535l(cj.m496z().m498B().m338J());
    }

    @JavascriptInterface
    public String getQAWithJson() {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = uh.s0().getReadableDatabase().query("quick_access", th.f3090e, "status>= ?", new String[]{"0"}, null, null, "item_order DESC");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        JSONObject jSONObject = new JSONObject();
                        String string = query.getString(query.getColumnIndex("title"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        jSONObject.put("id", oc.m2537n(string2));
                        jSONObject.put("title", string);
                        jSONObject.put("url", string2);
                        if (!string2.equals("x:add-qa")) {
                            jSONArray.put(jSONObject);
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getReadModeBgColor() {
        return rd.m2851M().m2879T("read_mode.bg", "rgb(255, 255, 255)");
    }

    @JavascriptInterface
    public int getReadModeZoom() {
        return rd.m2851M().m2878S("read_mode.zoom", 100);
    }

    @JavascriptInterface
    public String getResourceListWithJson(String str, String str2) {
        return id.d0().g0(str, str2);
    }

    @JavascriptInterface
    public String getRuleFiles() {
        id.d0().V0();
        return id.d0().m1652P();
    }

    public String getScreenDensity() {
        return this.f986a.w0() + "";
    }

    public String getScreenSize() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f986a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    public String getScreenSizeInPiex() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f986a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        return (f * f2) + "x" + (displayMetrics.heightPixels * f2);
    }

    @JavascriptInterface
    public int getSdkLevel() {
        return Build.VERSION.SDK_INT;
    }

    @JavascriptInterface
    public String getServiceUrl(String str) {
        return str.equals("destroy_account") ? he.m1471k().m1481h() : "";
    }

    @JavascriptInterface
    public String getSessionToken() {
        return cj.m496z().m498B().m337I();
    }

    @JavascriptInterface
    public String getSniffMediaResource() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("src", wd.m3379k().m3384g().f2126d);
            jSONObject.put("title", wd.m3379k().m3384g().f2128f);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getStringResource(String str) {
        return this.f986a.getResources().getString(((Integer) vc.m3308b(ce.class, str)).intValue());
    }

    @JavascriptInterface
    public int getTextSize() {
        return rd.m2851M().d0();
    }

    @JavascriptInterface
    public String getThemeListWithJson() {
        return zh.m3761K().m3775M();
    }

    @JavascriptInterface
    public String getTipMessage(int i) {
        BrowserActivity browserActivity;
        int i2 = R.string.tips_long_press_show_more_option;
        if (i == 100 || i == 101 || i == 103 || i == 102 || i == 104) {
            browserActivity = this.f986a;
        } else if (i == 105) {
            browserActivity = this.f986a;
            i2 = R.string.tips_menu_conf;
        } else {
            if (i != 110) {
                return "";
            }
            browserActivity = this.f986a;
            i2 = R.string.tips_rule_files;
        }
        return browserActivity.getString(i2);
    }

    @JavascriptInterface
    public String getToken() {
        return wc.m3376e(cj.m496z().m498B().m339K());
    }

    @JavascriptInterface
    public int getTotalBlockAds(int i) {
        return uh.s0().y0(i);
    }

    @JavascriptInterface
    public int getTotalRules() {
        return id.d0().l0();
    }

    @JavascriptInterface
    public String getTranLang() {
        return nc.m2298A().m2301D().equals("zh") ? nc.m2298A().m2340y() : nc.m2298A().m2301D();
    }

    @JavascriptInterface
    public String getUATitleByHost(String str) {
        return td.m3094s().m3125t(str);
    }

    @JavascriptInterface
    public String getUATitleByUaId(String str) {
        return rd.m2851M().f0(str).f2855b;
    }

    @JavascriptInterface
    public String getUnlockPasswd() {
        return !m977d() ? "{}" : rd.m2851M().m2879T("unlock-password", "{}");
    }

    @JavascriptInterface
    public String getUserId() {
        return cj.m496z().m498B().m339K();
    }

    @JavascriptInterface
    public String getUserInfo() {
        return cj.m496z().m498B().mo99d();
    }

    @JavascriptInterface
    public String getUserMarkRules(String str) {
        String o02 = id.d0().o0(sc.m2996m(str));
        JSONArray jSONArray = new JSONArray();
        try {
            if (!TextUtils.isEmpty(o02)) {
                for (String str2 : o02.split("#_mark_rule_div_#")) {
                    if (id.d0().y0(str2)) {
                        jSONArray.put(new JSONObject(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public String getUserNick() {
        return cj.m496z().m498B().m336H();
    }

    @JavascriptInterface
    public String getUserScriptByJson(String str) {
        return ch.m419X().m445V(str);
    }

    @JavascriptInterface
    public String getUserScriptListByJson() {
        return ch.m419X().m446W();
    }

    @JavascriptInterface
    public int getVersionCode() {
        return nc.m2298A().m2308K();
    }

    /* renamed from: h */
    public final void m981h(String str, String str2) {
        if (m977d()) {
            rd.m2851M().A0(str, str2);
            zi.m3821k().m3825m("syncable_setting").m2133p();
        }
    }

    @JavascriptInterface
    public boolean hasCache(String str) {
        return zd.m3742o().m3749p(str);
    }

    @JavascriptInterface
    public boolean hasCustomHomePage() {
        return !rd.m2851M().m2873L().equals("x:home");
    }

    @JavascriptInterface
    public boolean hasFreePrivilegeFlow() {
        return cj.m496z().m498B().m333E() > 0;
    }

    @JavascriptInterface
    public boolean hasHomeBg() {
        return zh.m3761K().m3776N();
    }

    @JavascriptInterface
    public boolean hasKnownTip(int i) {
        return sd.m3007a().m3008b(i);
    }

    @JavascriptInterface
    public boolean hasLogin() {
        return cj.m496z().m501E();
    }

    @JavascriptInterface
    public boolean hasUnlocked() {
        return rd.m2851M().a0;
    }

    @JavascriptInterface
    public void hideAdQaBtn(boolean z) {
        zh.m3761K().m3778P(z);
    }

    @JavascriptInterface
    public void iKnwonTip(int i) {
        sd.m3007a().m3010d(i);
    }

    @JavascriptInterface
    public boolean iconIsModify(String str) {
        return qc.m2785l(ee.m1062d().m1063a(str, 9));
    }

    @JavascriptInterface
    public void ignoreHttpsSecurityWarning(boolean z) {
        m979f("show_security_warnings", !z);
        rd.m2851M().w0("show_security_warnings.change", true);
    }

    @JavascriptInterface
    @Deprecated
    public void importAdRule() {
        this.f986a.E0();
    }

    @JavascriptInterface
    public void importAdRule(String str) {
        BrowserActivity browserActivity;
        Runnable p1Var;
        id.C0387j i02 = id.d0().i0(str);
        if (i02 == null) {
            id.d0().q0(str);
            browserActivity = this.f986a;
            p1Var = new p1();
        } else if (i02.f1776h != 3) {
            browserActivity = this.f986a;
            p1Var = new m1();
        } else {
            i02.f1776h = -1;
            id.d0().q0(str);
            browserActivity = this.f986a;
            p1Var = new o1();
        }
        browserActivity.runOnUiThread(p1Var);
    }

    @JavascriptInterface
    public void importAdRuleFromUrl(String str) {
        id.d0().q0(str.trim());
    }

    @JavascriptInterface
    public void importBookmarkFromHtml() {
        if (p000.o0.m2459a(this.f986a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            this.f986a.F0();
        } else {
            this.f986a.o1(this.f986a.getString(R.string.perm_this_feature));
        }
    }

    @JavascriptInterface
    public boolean inChina() {
        return nc.m2298A().m2310M();
    }

    @JavascriptInterface
    public boolean inGoodForEyeMode() {
        return rd.m2851M().k0();
    }

    @JavascriptInterface
    public boolean inNightMode() {
        return rd.m2851M().f2841p;
    }

    @JavascriptInterface
    public boolean inWhiteList(String str) {
        return id.d0().t0(str);
    }

    @JavascriptInterface
    public void installAddon(String str) {
        this.f986a.runOnUiThread(new n0(this, str));
    }

    @JavascriptInterface
    public boolean isAllowAutoFillOnDomain(String str) {
        return td.m3094s().m3126u(str);
    }

    @JavascriptInterface
    public boolean isAllowCallApp(String str) {
        return td.m3094s().m3127v(str);
    }

    @JavascriptInterface
    public boolean isAllowCookiesOnDomain(String str) {
        return td.m3094s().m3128w(str);
    }

    @JavascriptInterface
    public boolean isAllowJsOnDomain(String str) {
        return td.m3094s().m3129x(str);
    }

    @JavascriptInterface
    public boolean isAllowRequestLocation(String str) {
        return td.m3094s().m3130y(str);
    }

    @JavascriptInterface
    public boolean isAllowRule(String str) {
        return id.d0().y0(str);
    }

    @JavascriptInterface
    public boolean isAllowUserScriptOnDomain(String str) {
        return td.m3094s().m3131z(str);
    }

    @JavascriptInterface
    public boolean isDefaultBrowser() {
        return oc.m2506D(this.f986a);
    }

    @JavascriptInterface
    public boolean isDisableADBOnDomain(String str) {
        return td.m3094s().m3124r(1, str) != null;
    }

    @JavascriptInterface
    public boolean isDisabledClipboard(String str) {
        return td.m3094s().m3095A(str);
    }

    @JavascriptInterface
    public boolean isEnableDomainSmartAdb(String str) {
        boolean m3097C = td.m3094s().m3097C(str);
        id.d0().N0();
        return m3097C;
    }

    @JavascriptInterface
    public boolean isGooglePlayChannel() {
        return nc.m2298A().m2312O();
    }

    @JavascriptInterface
    public boolean isInAdjustmentOderMode() {
        return this.f986a.f539f == 2;
    }

    @JavascriptInterface
    public boolean isInDevToolSelectMode() {
        return this.f986a.f539f == 1;
    }

    @JavascriptInterface
    public boolean isInMarkAdMode() {
        return this.f986a.f539f == 1;
    }

    @JavascriptInterface
    public boolean isInMultiSelectMode() {
        return this.f986a.f539f == 3;
    }

    @JavascriptInterface
    public boolean isLogHisOnDomain(String str) {
        return td.m3094s().m3096B(str);
    }

    @JavascriptInterface
    public void keepScreenOn(boolean z) {
        m979f("keep-screen-on", z);
        rd.m2851M().r0 = z;
        this.f986a.runOnUiThread(new RunnableC0250h(z));
    }

    @JavascriptInterface
    public String loadAutoFillFormData(String str) {
        td.C0622a m3124r = td.m3094s().m3124r(6, str);
        if (m3124r == null) {
            return "{}";
        }
        try {
            return wc.m3373b(m3124r.f3071a);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "{}";
        }
    }

    @JavascriptInterface
    public String loadDownloads() {
        return !m977d() ? "" : pd.m2624s().m2656w();
    }

    @JavascriptInterface
    public void lockScroll(boolean z) {
        if (m977d()) {
            rd.m2851M().m2866E();
            int layoutType = this.f986a.v0().getLayoutType();
            if (layoutType == 8194 || layoutType == 32772) {
                this.f986a.v0().m769O(z);
            }
        }
    }

    @JavascriptInterface
    public void log(String str) {
        Log.i("jslog", str);
    }

    @JavascriptInterface
    public void logBlockOneAd(String str, String str2, String str3, int i) {
        id.d0().P0(str, null, str2, str3, i);
    }

    @JavascriptInterface
    public void logHisOnDomain(String str, boolean z) {
        td.m3094s().m3099E(str, z);
    }

    @JavascriptInterface
    public void makeAsDefaultBrowser(boolean z) {
        if (z) {
            new DialogC0261q(this.f986a, z).show();
        } else {
            oc.m2525b(this.f986a);
        }
    }

    @JavascriptInterface
    public void makeFollowSysDarkMode(boolean z) {
        rd.m2851M().f2842q = z;
        m979f("follow-sys-dark-mode", z);
        this.f986a.runOnUiThread(new RunnableC0265u(z, (this.f986a.getResources().getConfiguration().uiMode & 48) == 32));
    }

    @JavascriptInterface
    public void modifyAvatar() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        this.f986a.startActivityForResult(intent, 67);
    }

    @JavascriptInterface
    public void modifyQaIcon(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        this.f986a.u1(str);
        this.f986a.startActivityForResult(intent, 64);
    }

    @JavascriptInterface
    public boolean needInjectCss() {
        return rd.m2851M().f2841p || rd.m2851M().k0();
    }

    @JavascriptInterface
    public void newDir(String str) {
        ud.m3191e().m3198h(str);
    }

    @JavascriptInterface
    public void newExchangeCode() {
        this.f986a.runOnUiThread(new d0(he.m1471k().m1482i() + "/send_code?user_id=" + cj.m496z().m498B().m339K()));
    }

    @JavascriptInterface
    public void notifyBlockNumberAds(int i) {
        if (rd.m2851M().f2840o) {
            id.d0().b0();
            id.d0().f1756t += i;
        }
    }

    @JavascriptInterface
    public void notifyFoundUserScript(String str) {
        ch.m419X().l0(str);
    }

    @JavascriptInterface
    public void notifyHasVideoTag(String str) {
        wd.m3379k().m3394r(str);
        wd.m3379k().m3381d(str);
        if (rd.m2851M().f2811L) {
            this.f986a.runOnUiThread(new u0());
        }
    }

    @JavascriptInterface
    public void notifyLockAd(boolean z) {
    }

    @JavascriptInterface
    public void notifyParseContentFailed() {
        zd.m3742o().m3751r();
    }

    @JavascriptInterface
    public void notifyReadModeAvailable() {
    }

    @JavascriptInterface
    public void notifySniffMediaRes(boolean z) {
        this.f986a.runOnUiThread(new v0(this, z));
    }

    @JavascriptInterface
    public void notifyUnlocked() {
        rd.m2851M().a0 = true;
    }

    @JavascriptInterface
    public void notifyVideoLoad(String str, int i) {
        wd.m3379k().m3384g().f2124b = i;
        wd.m3379k().m3394r(str);
        wd.m3379k().m3381d(str);
    }

    @JavascriptInterface
    public void notifyVideoPaused() {
        this.f986a.l0().m2075p();
        wd.m3379k().m3384g().f2123a = true;
    }

    @JavascriptInterface
    public void notifyVideoPlayed(String str, int i, int i2, int i3, String str2) {
        Log.i("sniff-video", ">>>>>> Play video>>>>>>> volume:" + i3);
        wd.m3379k().m3384g().f2123a = false;
        wd.m3379k().m3384g().f2124b = i;
        wd.m3379k().m3384g().f2125c = i2;
        wd.m3379k().m3384g().f2129g = i3;
        wd.m3379k().m3394r(str);
        this.f986a.runOnUiThread(new t0());
    }

    @JavascriptInterface
    public void notifyVideoTimeUpdate(int i, int i2) {
        this.f986a.l0().m2075p();
        wd.m3379k().m3384g().f2125c = i;
        wd.m3379k().m3384g().f2124b = i2;
    }

    @JavascriptInterface
    public void onDOMContentLoaded() {
        this.f986a.r0().postDelayed(new e1(), 500L);
    }

    @JavascriptInterface
    public void onElementHitTest(String str) {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((ne) ((WebViewBrowserController) m2075p).z0()).setHitTestData(str);
    }

    @JavascriptInterface
    public void onOuterCSSApplied() {
        this.f986a.r0().removeCallbacks(null);
        this.f986a.r0().postDelayed(new z0(), 1500L);
    }

    @JavascriptInterface
    public void onPageLoaded() {
    }

    @JavascriptInterface
    public void onSelectTextChange(String str, String str2) {
        this.f986a.runOnUiThread(new b1(str, str2));
    }

    @JavascriptInterface
    public void onTouchEventElement() {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((ne) ((WebViewBrowserController) m2075p).z0()).f2350f = true;
        Log.i("third-app", ">>> i click button");
    }

    @JavascriptInterface
    public void openApp(String str, String str2) {
    }

    @JavascriptInterface
    public void openAutoProxySetting() {
        this.f986a.runOnUiThread(new RunnableC0272z());
    }

    @JavascriptInterface
    public void openDownload(String str) {
        pd.m2624s().m2626B(str);
    }

    @JavascriptInterface
    public void openDownloadDir() {
        if (rd.m2851M().f2845t && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            this.f986a.runOnUiThread(new b0());
            return;
        }
        openLocalPage("x:sd?path=" + rd.m2851M().m2882X() + "&sort=date");
    }

    @JavascriptInterface
    public void openFile(String str) {
        ud.m3191e().m3200j(str);
    }

    @JavascriptInterface
    public void openLocalPage(String str) {
        openLocalPage(str, true);
    }

    @JavascriptInterface
    public void openLocalPage(String str, boolean z) {
        this.f986a.runOnUiThread(new a0(str, z));
    }

    @JavascriptInterface
    public void openLoginOrProfile() {
        this.f986a.runOnUiThread(new i0());
    }

    @JavascriptInterface
    public void openMarket() {
        this.f986a.runOnUiThread(new RunnableC0252i(this));
    }

    @JavascriptInterface
    public void openMarkingRules() {
        this.f986a.runOnUiThread(new RunnableC0271y());
    }

    @JavascriptInterface
    public void openPayQrCode(int i) {
        BrowserActivity browserActivity;
        String str;
        if (i == 0) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
                intent.putExtra("LauncherUI.From.Scaner.Shortcut", true);
                intent.setFlags(335544320);
                intent.setAction("android.intent.action.VIEW");
                this.f986a.startActivity(intent);
                return;
            } catch (Exception unused) {
                browserActivity = this.f986a;
                str = "打开微信扫码失败，请手动打开";
            }
        } else {
            if (i != 1) {
                return;
            }
            try {
                this.f986a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("alipayqr://platformapi/startapp?saId=10000007")));
                return;
            } catch (Exception unused2) {
                browserActivity = this.f986a;
                str = "打开失败，请手动打开";
            }
        }
        Toast.makeText(browserActivity, str, 0).show();
    }

    @JavascriptInterface
    public void openUrl(String str, int i, boolean z) {
        this.f986a.runOnUiThread(new e0(str, i, z));
    }

    @JavascriptInterface
    public void openUrlOnNewTab(String str, int i) {
        this.f986a.runOnUiThread(new c0(i, str));
    }

    @JavascriptInterface
    public void pauseDownload(String str) {
        pd.m2624s().m2628D(str);
    }

    @JavascriptInterface
    public void playVideoWithFullscreen(boolean z) {
        rd.m2851M().f2810K = z;
        m979f("play-video-with-fullscreen", z);
    }

    @JavascriptInterface
    public void preload(String str) {
    }

    @JavascriptInterface
    public void prepareCommitMarkedAd(int i, int i2) {
        nf x0Var;
        BrowserActivity browserActivity;
        int i3;
        String string = this.f986a.getString(R.string.dlg_mark_title);
        if (i > 10) {
            x0Var = new w0(this.f986a);
            browserActivity = this.f986a;
            i3 = R.string.dlg_mark_too_many_hits;
        } else if (i != 0) {
            this.f986a.runOnUiThread(new y0(i2));
            return;
        } else {
            x0Var = new x0(this.f986a);
            browserActivity = this.f986a;
            i3 = R.string.dlg_mark_no_marked;
        }
        x0Var.m2364d(string, browserActivity.getString(i3));
    }

    @JavascriptInterface
    public void pull() {
        if (!cj.m496z().m501E()) {
            openLoginOrProfile();
        } else {
            cj.m496z().m517k("last");
            zi.m3821k().m3829q(true);
        }
    }

    @JavascriptInterface
    public void push() {
        if (cj.m496z().m501E()) {
            zi.m3821k().m3830r();
        } else {
            openLoginOrProfile();
        }
    }

    @JavascriptInterface
    public void pushToCache(String str, String str2, String str3) {
        zd.m3742o().m3754u(str, str2, str3);
    }

    @JavascriptInterface
    public void putBooleanPreference(String str, boolean z) {
        if (m977d()) {
            rd.m2851M().w0(str, z);
        }
    }

    @JavascriptInterface
    public void regPendingMethod(String str, String str2) {
        ch.m419X().r0(str, str2);
    }

    @JavascriptInterface
    public void reloadFrontPage() {
        this.f986a.l1();
    }

    @JavascriptInterface
    public void removeAdRule(String str) {
        id.d0().Z0(str);
    }

    @JavascriptInterface
    public void removeAddon(String str) {
        oe.m2550g().m2564o(str);
    }

    @JavascriptInterface
    public void removeAllBookmarks() {
        if (m977d()) {
            this.f986a.getContentResolver().delete(BrowserProvider.f885d, null, null);
        }
    }

    @JavascriptInterface
    public void removeAllDownloads() {
        if (m977d()) {
            new c1(this.f986a).m2365e(this.f986a.getString(R.string.dlg_clean_download), this.f986a.getString(R.string.dlg_clean_download_confirm), this.f986a.getString(R.string.dlg_clean_downoad_file));
        }
    }

    @JavascriptInterface
    public void removeAllEventLogs() {
        uh.s0().m3222W();
    }

    @JavascriptInterface
    public void removeAllHistories() {
        if (m977d()) {
            new y1(this.f986a).m2364d(this.f986a.getString(R.string.dlg_clean_history), this.f986a.getString(R.string.dlg_clean_history_confirm));
        }
    }

    @JavascriptInterface
    public void removeBlockLogs() {
        if (m977d()) {
            new n1(this.f986a).m2364d(this.f986a.getString(R.string.dlg_clean_adb_log), this.f986a.getString(R.string.dlg_clean_adb_log_confirm));
        }
    }

    @JavascriptInterface
    public void removeCustomSearch(String str) {
        if (m977d()) {
            String m2879T = rd.m2851M().m2879T("custom_search_urls", "");
            try {
                if (m2879T.indexOf("[") < 0 || m2879T.indexOf("{") < 0) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(m2879T);
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (!tc.m3093i(jSONObject, "id", "").equals(str)) {
                        jSONArray2.put(jSONObject);
                    }
                }
                addCustomSearches(jSONArray2.toString());
            } catch (Exception unused) {
            }
        }
    }

    @JavascriptInterface
    public void removeCustomUA(String str) {
        if (m977d()) {
            String m2879T = rd.m2851M().m2879T("custom_ua", "");
            try {
                if (m2879T.indexOf("[") < 0 || m2879T.indexOf("{") < 0) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(m2879T);
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (!tc.m3093i(jSONObject, "id", "").equals(str)) {
                        jSONArray2.put(jSONObject);
                    }
                }
                addCustomUAString(jSONArray2.toString());
            } catch (Exception unused) {
            }
        }
    }

    @JavascriptInterface
    public void removeDomain(int i, String str) {
        if (m977d()) {
            td.m3094s().m3101G(i, str);
        }
    }

    @JavascriptInterface
    public void removeHosts(int i) {
        if (m977d()) {
            new z1(this, this.f986a, i).m2364d(this.f986a.getString(R.string.dlg_clean_data), this.f986a.getString(R.string.dlg_clean_data_confirm));
        }
    }

    @JavascriptInterface
    public void renameFile(String str) {
        ud.m3191e().m3203m(str);
    }

    @JavascriptInterface
    public void requestVideoFullScreen() {
        this.f986a.runOnUiThread(new s1());
    }

    @JavascriptInterface
    public void resetSiteSettings(String str) {
        if (m977d()) {
            td.m3094s().m3102H(str);
            this.f986a.runOnUiThread(new RunnableC0256m());
        }
    }

    @JavascriptInterface
    public void resetToDefualtSettings() {
        new v1(this.f986a).m2364d(this.f986a.getString(R.string.dlg_reset_set_title), this.f986a.getString(R.string.dlg_reset_set_text));
    }

    @JavascriptInterface
    public void resetUnlockPasswd() {
        if (m977d()) {
            m981h("unlock-password", "{}");
            showToast("Unlock password has been reset");
        }
    }

    @JavascriptInterface
    public void restoreDefaultDownloader() {
        rd.m2851M().A0("bind_default_downloader", "");
        rd.m2851M().A0("default_downloader", "com.x.browser.downloader");
        showToast(this.f986a.getString(R.string.toast_reset_to_default_downloader));
    }

    @JavascriptInterface
    public void restroeUserData(boolean z) {
        if (p000.o0.m2459a(this.f986a, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.f986a.o1(this.f986a.getString(R.string.perm_this_feature));
        } else if (z) {
            new f0(this, this.f986a).m2364d(this.f986a.getString(R.string.web_str_one_key_recovery), this.f986a.getString(R.string.dlg_recovery_confirm));
        } else {
            this.f986a.k1();
        }
    }

    @JavascriptInterface
    public void resumeDownload(String str) {
        pd.m2624s().m2634J(str);
    }

    @JavascriptInterface
    public void revertAllTabs() {
        this.f986a.runOnUiThread(new u1());
    }

    @JavascriptInterface
    public void revertDefaultHomePage() {
        m981h("home_page", "x:home");
        this.f986a.m666Z("native_call_update_btn(1)");
    }

    @JavascriptInterface
    public void revertIcon(String str) {
        qc.m2782i(ee.m1062d().m1063a(str, 9));
        this.f986a.m666Z("native_call_update_item('" + oc.m2537n(str) + "')");
    }

    @JavascriptInterface
    public void saveMenuConfig(String str, String str2) {
        xd.m3515i().m3536v(str, str2);
    }

    @JavascriptInterface
    public void saveSource(String str) {
        this.f986a.runOnUiThread(new r0(str));
    }

    @JavascriptInterface
    public void saveText(String str) {
        this.f986a.runOnUiThread(new s0(str));
    }

    @JavascriptInterface
    public boolean scriptInstalled(String str) {
        return ch.m419X().u0(str) != -1;
    }

    @JavascriptInterface
    public void selectDomainUA(String str) {
        new lf(this.f986a, str).show();
    }

    @JavascriptInterface
    public void selectThemeStyle() {
        new cg(this.f986a).show();
    }

    @JavascriptInterface
    public void sendExchangeCode(String str, int i) {
        new fg(this.f986a).m1180d("送你" + i + "M访问Google的特权流量\n兑换码:" + str, "X浏览器下载:http://www.xbext.com/?from=exchange", 1);
    }

    @JavascriptInterface
    public void sendLongPress(int i, int i2) {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((ne) ((WebViewBrowserController) m2075p).z0()).m2359o(i, i2);
    }

    @JavascriptInterface
    public void sendTouchEvent(int i, int i2) {
        this.f986a.r0().postDelayed(new j1(i, i2), 200L);
    }

    @JavascriptInterface
    public void setAutoUpdateCycle() {
        this.f986a.runOnUiThread(new RunnableC0259o());
    }

    @JavascriptInterface
    public void setBackgroundPlay(String str, boolean z) {
        td.m3094s().m3104J(str, z);
    }

    @JavascriptInterface
    public void setBrowserState(int i) {
        this.f986a.runOnUiThread(new t1(i));
    }

    @JavascriptInterface
    public void setConfigValue(String str, String str2) {
        if (str.equals("file_order") || str.equals("bm_order")) {
            rd.m2851M().A0(str, str2);
        }
    }

    @JavascriptInterface
    public void setDownloadDir() {
        new bg(this.f986a, new C0269x(), Environment.getExternalStorageDirectory().getAbsolutePath());
    }

    @JavascriptInterface
    public void setHitElementMarkable() {
        ld m2075p = this.f986a.l0().m2075p();
        if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
            return;
        }
        ((ne) ((WebViewBrowserController) m2075p).z0()).f2353i = true;
    }

    @JavascriptInterface
    public void setHomeBg() {
        this.f986a.v1();
    }

    @JavascriptInterface
    public void setHomePage() {
        this.f986a.runOnUiThread(new k0());
    }

    @JavascriptInterface
    public void setProgressUrl(String str) {
        zd.m3742o().m3755v(str);
    }

    @JavascriptInterface
    public void setRecoveryTabsType() {
        this.f986a.runOnUiThread(new RunnableC0260p());
    }

    @JavascriptInterface
    public void setUnlockPasswd(String str) {
        if (m977d()) {
            m981h("unlock-password", str);
        }
    }

    @JavascriptInterface
    public void share(String str, String str2) {
        oc.m2520R(this.f986a, str, str2, "", this.f986a.getResources().getString(R.string.choose_app));
    }

    @JavascriptInterface
    public void sharePage() {
        String m2879T = rd.m2851M().m2879T("share_message", "");
        if (TextUtils.isEmpty(m2879T)) {
            m2879T = this.f986a.getString(R.string.recommand_title);
        }
        new fg(this.f986a).m1180d(m2879T, he.m1471k().m1493u(), 0);
    }

    @JavascriptInterface
    public void shareResource(String str, String str2) {
        oc.m2521S(BrowserActivity.M0(), str, str2, "", null, null, null);
    }

    @JavascriptInterface
    public void shareScript(String str, String str2) {
        ch.m419X().v0(str, this.f986a.getString(R.string.share_script_title) + "[" + str2 + "]");
    }

    @JavascriptInterface
    public void showAboutDialog() {
        new xe(this.f986a).show();
    }

    @JavascriptInterface
    public void showAdBlockToast(boolean z) {
        rd.m2851M().f2840o = z;
        m979f("show-ad-block-toast", z);
    }

    @JavascriptInterface
    public void showAddScriptMenu() {
        this.f986a.runOnUiThread(new RunnableC0242b());
    }

    @JavascriptInterface
    public boolean showAllowAccesLocationOption() {
        return nc.m2298A().m2323h().equals("mi");
    }

    @JavascriptInterface
    public void showAutoFillContextMenu(String str) {
        this.f986a.runOnUiThread(new RunnableC0245d(str));
    }

    @JavascriptInterface
    public void showBookMarkToolMenu(String str) {
        this.f986a.runOnUiThread(new RunnableC0264t(str));
    }

    @JavascriptInterface
    public void showConfirmDlgOnExit(boolean z) {
        rd.m2851M().f2808I = z;
        m979f("show-confirm-dlg-on-exit", z);
    }

    @JavascriptInterface
    public void showDownloadContextMenu(String str) {
        this.f986a.runOnUiThread(new RunnableC0244c(str));
    }

    @JavascriptInterface
    public void showFloatMessageBox(int i, String str) {
        this.f986a.runOnUiThread(new q1(this, str));
    }

    @JavascriptInterface
    public void showImportRuleFileMenu() {
        this.f986a.runOnUiThread(new RunnableC0239a());
    }

    @JavascriptInterface
    public void showResourceContextMenu(String str, String str2, String str3, String str4) {
        this.f986a.runOnUiThread(new RunnableC0263s(str, str2, str3, str4));
    }

    @JavascriptInterface
    public void showRuleFileContextMenu(String str) {
        this.f986a.runOnUiThread(new a2(str));
    }

    @JavascriptInterface
    public void showScriptContextMenu(String str, int i) {
        this.f986a.runOnUiThread(new l1(str, i));
    }

    @JavascriptInterface
    public void showSearchResOnNewTab(boolean z) {
        rd.m2851M().f2846u = z;
        m979f("open-search-in-new-tab", z);
    }

    @JavascriptInterface
    public void showToast(String str) {
        Toast.makeText(this.f986a, str, 0).show();
    }

    @JavascriptInterface
    public void startNewPreload(String str) {
        zd.m3742o().m3756w(str);
    }

    @JavascriptInterface
    public void supportCookiesInPriv(boolean z) {
        if (rd.m2851M().f2844s && z) {
            if (rd.m2851M().i0) {
                rd.m2851M().m2886i();
            }
        } else if (rd.m2851M().f2844s) {
            CookieManager.getInstance().setAcceptCookie(false);
        }
        rd.m2851M().f2849x = z;
        m979f("support-cookies-in-priv", z);
    }

    @JavascriptInterface
    public boolean supportHotWords() {
        return ge.m1328e().m1345r();
    }

    @JavascriptInterface
    public void supportInstanTran(boolean z) {
        rd.m2851M().W0(z);
    }

    @JavascriptInterface
    public void supportInstantDictionary(boolean z) {
        m979f("support-lookup-words", z);
        rd.m2851M().w0 = z;
    }

    @JavascriptInterface
    public void supportMultiWin(boolean z) {
        rd.m2851M().l0 = z;
        m979f("support-multi-win", z);
        this.f986a.G1();
    }

    @JavascriptInterface
    public void supportMultiWindow(boolean z) {
        rd.m2851M().l0 = z;
        m979f("support-multi-win", z);
        this.f986a.G1();
    }

    @JavascriptInterface
    public void supportQuickGesture(boolean z) {
        m979f("support-quick-gesture", z);
        rd.m2851M().o0 = z;
    }

    @JavascriptInterface
    public void supportSuperCache(boolean z) {
        rd.m2851M().e0 = z;
        m979f("support-super-cache", z);
        if (z) {
            return;
        }
        Toast.makeText(this.f986a, R.string.toast_disable_supper_cache, 1).show();
    }

    @JavascriptInterface
    public void supportSwitchTabGesture(boolean z) {
        m979f("support-switch-tab-gesture", z);
        rd.m2851M().p0 = z;
    }

    @JavascriptInterface
    public void supportTouchScreenPageDown(boolean z) {
        m979f("support-touch-page-down", z);
        rd.m2851M().f2805F = z;
    }

    @JavascriptInterface
    public void supportVolumeKeyPageDown(boolean z) {
        m979f("support-volume-page-down", z);
        rd.m2851M().f2806G = z;
    }

    @JavascriptInterface
    public void syncAutoFillFormData(String str, String str2) {
        Log.i("auto-fill", "receive host:" + str + " data:" + str2);
        try {
            td.C0622a m3124r = td.m3094s().m3124r(6, str);
            if (m3124r == null) {
                td.m3094s().m3107a(6, str, wc.m3375d(str2));
            } else {
                if (wc.m3376e(wc.m3373b(m3124r.f3071a)).equals(wc.m3376e(str2))) {
                    return;
                }
                String str3 = null;
                try {
                    str3 = wc.m3375d(str2);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                td.m3094s().m3107a(6, str, str3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @JavascriptInterface
    public void testLoadMore(String str, String str2, String str3, String str4) {
    }

    @JavascriptInterface
    public void totalBookmarkDeleted(int i) {
        if (i > 0) {
            Toast.makeText(this.f986a, String.format(this.f986a.getString(R.string.toast_total_bm_deleted), i + ""), 0).show();
        }
    }

    @JavascriptInterface
    public void tryApp(String str, String str2) {
        if (oc.m2507E(this.f986a, str)) {
            Toast.makeText(this.f986a, "App has already installed", 0).show();
            return;
        }
        m979f("wait_for_try_app", true);
        m981h("try_app_package", str);
        this.f986a.runOnUiThread(new o0(str2));
    }

    @JavascriptInterface
    public void unBindUser() {
        cj.m496z().m512P();
    }

    @JavascriptInterface
    public void uninstallScript(String str) {
        ch.m419X().s0(str);
        this.f986a.m666Z("nav_call_update_btn_state('" + str + "')");
        showToast(this.f986a.getString(R.string.toast_script_removed));
    }

    @JavascriptInterface
    public void unlockToViewHis(boolean z) {
        m979f("unlock-to-view-his", z);
    }

    @JavascriptInterface
    public void updateNextUrlForActivePage(String str) {
        zd.m3742o().m3757x(str);
    }

    @JavascriptInterface
    public void updatePackage() {
        this.f986a.runOnUiThread(new l0());
    }

    @JavascriptInterface
    public void updateReadModeBg(String str) {
        m981h("read_mode.bg", str);
        this.f986a.runOnUiThread(new i1(oc.m2505C(str)));
    }

    @JavascriptInterface
    public void updateReadModeZoom(int i) {
        m980g("read_mode.zoom", i);
    }

    @JavascriptInterface
    public void usePublicDownloadDir(boolean z) {
        rd.m2851M().f2845t = z;
        m979f("use-public-download-dir", z);
    }

    @JavascriptInterface
    public boolean viewInDesktopMode(String str) {
        return td.m3094s().m3106L(str);
    }

    @JavascriptInterface
    public void zoomCurrentPage(boolean z) {
        this.f986a.runOnUiThread(new h1(z));
    }

    @JavascriptInterface
    public void zoomIn() {
        int d02 = rd.m2851M().d0();
        if (d02 > 50) {
            rd.m2851M().R0(d02 - 25);
        } else {
            Toast.makeText(this.f986a, "can't adjuest more small", 0).show();
        }
        this.f986a.G1();
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    @JavascriptInterface
    public void zoomOut() {
        int d02 = rd.m2851M().d0();
        if (d02 < 200) {
            rd.m2851M().R0(d02 + 25);
        } else {
            Toast.makeText(this.f986a, "can't adjuest more big", 0).show();
        }
        this.f986a.G1();
    }
}

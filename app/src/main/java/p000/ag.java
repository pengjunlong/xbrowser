package p000;

import android.os.Build;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.xbrowser.play.R;
import java.io.File;
import p000.xb;

/* loaded from: classes.dex */
public class ag extends ye {

    /* renamed from: a */
    public BrowserActivity f66a;

    /* renamed from: ag$a */
    public class C0015a implements xb.InterfaceC0708d {

        /* renamed from: ag$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(ag.this.f66a, R.string.toast_web_page_saved, 1).show();
            }
        }

        /* renamed from: ag$a$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(ag.this.f66a, "save as file failed", 0).show();
            }
        }

        public C0015a() {
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: a */
        public void mo93a() {
            ag.this.f66a.runOnUiThread(new b());
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: b */
        public void mo94b(String str, String str2) {
            ag.this.f66a.runOnUiThread(new a());
        }
    }

    /* renamed from: ag$b */
    public class ViewOnClickListenerC0016b implements View.OnClickListener {
        public ViewOnClickListenerC0016b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ag.this.m91d(0);
            Toast.makeText(ag.this.f66a, R.string.toast_web_page_saved, 1).show();
            ag.this.dismiss();
        }
    }

    /* renamed from: ag$c */
    public class ViewOnClickListenerC0017c implements View.OnClickListener {
        public ViewOnClickListenerC0017c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ag.this.m91d(1);
            ag.this.dismiss();
        }
    }

    /* renamed from: ag$d */
    public class ViewOnClickListenerC0018d implements View.OnClickListener {
        public ViewOnClickListenerC0018d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ag.this.m91d(2);
            ag.this.dismiss();
        }
    }

    /* renamed from: ag$e */
    public class ViewOnClickListenerC0019e implements View.OnClickListener {
        public ViewOnClickListenerC0019e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ag.this.m91d(3);
            ag.this.dismiss();
        }
    }

    /* renamed from: ag$f */
    public class ViewOnClickListenerC0020f implements View.OnClickListener {
        public ViewOnClickListenerC0020f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ag.this.m91d(4);
            ag.this.dismiss();
        }
    }

    public ag(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f66a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_save_page);
        ((Button) findViewById(R.id.save_as_mht)).setOnClickListener(new ViewOnClickListenerC0016b());
        ((Button) findViewById(R.id.save_as_pdf)).setOnClickListener(new ViewOnClickListenerC0017c());
        ((Button) findViewById(R.id.save_as_img)).setOnClickListener(new ViewOnClickListenerC0018d());
        ((Button) findViewById(R.id.save_as_html)).setOnClickListener(new ViewOnClickListenerC0019e());
        ((Button) findViewById(R.id.save_as_text)).setOnClickListener(new ViewOnClickListenerC0020f());
    }

    /* renamed from: c */
    public final void m90c(WebView webView, String str) {
        if (Build.VERSION.SDK_INT < 21) {
            m92e(webView.getUrl(), str, "pdf");
            return;
        }
        String str2 = this.f66a.getString(R.string.app_name) + " Document";
        new C0000a(new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setResolution(new PrintAttributes.Resolution("pdf", "pdf", 600, 600)).setMinMargins(PrintAttributes.Margins.NO_MARGINS).build()).m2c(webView.createPrintDocumentAdapter(str2), new File(nc.m2298A().m2336u()), str);
        Toast.makeText(this.f66a, R.string.toast_web_page_saved, 1).show();
    }

    /* renamed from: d */
    public void m91d(int i) {
        BrowserActivity browserActivity;
        String str;
        if (i == 0) {
            ld m2075p = this.f66a.l0().m2075p();
            if (m2075p == null || !(m2075p instanceof WebViewBrowserController)) {
                return;
            }
            ni.m2366i(((WebViewBrowserController) m2075p).z0());
            return;
        }
        if (i == 3) {
            browserActivity = this.f66a;
            str = "save_source()";
        } else {
            if (i != 4) {
                if (i == 1 || i == 2) {
                    ld m2075p2 = this.f66a.l0().m2075p();
                    if (m2075p2 instanceof WebViewBrowserController) {
                        WebView z0 = ((WebViewBrowserController) m2075p2).z0();
                        String title = z0.getTitle();
                        String url = z0.getUrl();
                        if (i == 1) {
                            m90c(z0, sc.m3005v(title, url.hashCode() + "", ".pdf"));
                            return;
                        }
                        m92e(url, sc.m3005v(title, url.hashCode() + "", ".jpg"), "jpg");
                        return;
                    }
                    return;
                }
                return;
            }
            browserActivity = this.f66a;
            str = "save_text()";
        }
        browserActivity.m666Z(str);
    }

    /* renamed from: e */
    public final void m92e(String str, String str2, String str3) {
        String str4 = he.m1471k().m1489q() + "?url=" + str + "&type=" + str3;
        String m2336u = nc.m2298A().m2336u();
        Toast.makeText(this.f66a, R.string.toast_convert_file_pls_wait, 1).show();
        xb.m3499l().m3501f(m2336u, str4, str2, new C0015a());
    }
}

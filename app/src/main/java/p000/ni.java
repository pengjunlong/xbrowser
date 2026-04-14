package p000;

import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.mmbox.xbrowser.Browser;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import p000.xb;

/* loaded from: classes.dex */
public class ni extends ki {

    /* renamed from: e */
    public WebView f2394e = null;

    /* renamed from: f */
    public String f2395f = null;

    /* renamed from: g */
    public ArrayList<String> f2396g = new ArrayList<>(3);

    /* renamed from: h */
    public boolean f2397h = false;

    /* renamed from: ni$a */
    public class RunnableC0486a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f2398a;

        /* renamed from: b */
        public final /* synthetic */ Object f2399b;

        /* renamed from: c */
        public final /* synthetic */ String f2400c;

        /* renamed from: ni$a$a */
        public class a extends WebViewClient {

            /* renamed from: ni$a$a$a, reason: collision with other inner class name */
            public class RunnableC0792a implements Runnable {

                /* renamed from: a */
                public final /* synthetic */ boolean f2403a;

                public RunnableC0792a(boolean z) {
                    this.f2403a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ni niVar = ni.this;
                    if (niVar.f2395f == null && this.f2403a && !niVar.f2397h) {
                        Toast.makeText(niVar.f2394e.getContext(), R.string.toast_not_found_media, 0).show();
                    }
                }
            }

            public a() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                long j;
                RunnableC0486a runnableC0486a = RunnableC0486a.this;
                int i = runnableC0486a.f2398a;
                if (i == 19) {
                    ni.m2366i(webView);
                } else if (i == 21) {
                    boolean booleanValue = ((Boolean) runnableC0486a.f2399b).booleanValue();
                    ni niVar = ni.this;
                    if (niVar.f2395f == null && niVar.f2396g.size() > 0) {
                        ni.this.m2368g();
                    }
                    BrowserActivity.M0().r0().postDelayed(new RunnableC0792a(booleanValue), 15000L);
                } else {
                    if (i == 22) {
                        j = 150000;
                        ch.m419X().m468x(ni.this.f2394e, "inject_utils");
                        ni niVar2 = ni.this;
                        niVar2.f2397h = false;
                        niVar2.m2367f(j);
                    }
                    if (i == 52) {
                        ch.m419X().m468x(ni.this.f2394e, "exec_preload");
                        BrowserActivity.M0().m666Z("native_call_load_finished()");
                        Log.i("jslog", "=======  preload  end ==============");
                    }
                }
                j = 20000;
                ni niVar22 = ni.this;
                niVar22.f2397h = false;
                niVar22.m2367f(j);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                RunnableC0486a runnableC0486a = RunnableC0486a.this;
                ni.this.f2397h = true;
                if (runnableC0486a.f2398a == 52) {
                    Log.i("jslog", "=======  preload  started ==============");
                }
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (RunnableC0486a.this.f2398a != 21) {
                    return null;
                }
                Log.d("sniff-video", ">>>> try media url:" + str);
                if (!wd.m3379k().m3391o(str)) {
                    return null;
                }
                ni.this.f2395f = str;
                wd.m3379k().m3398v(str);
                return null;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                ni.this.f2394e.loadUrl(str);
                return true;
            }
        }

        /* renamed from: ni$a$b */
        public class b extends WebChromeClient {

            /* renamed from: ni$a$b$a */
            public class a implements xb.InterfaceC0708d {

                /* renamed from: a */
                public final /* synthetic */ String f2405a;

                public a(b bVar, String str) {
                    this.f2405a = str;
                }

                @Override // p000.xb.InterfaceC0708d
                /* renamed from: a */
                public void mo93a() {
                }

                @Override // p000.xb.InterfaceC0708d
                /* renamed from: b */
                public void mo94b(String str, String str2) {
                    qc.m2788o(str, ee.m1062d().m1063a(ee.m1062d().m1063a(this.f2405a, 0), 1));
                }
            }

            public b(RunnableC0486a runnableC0486a) {
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                String str = "Console: " + consoleMessage.message() + " " + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber();
                int i = C0488c.f2407a[consoleMessage.messageLevel().ordinal()];
                if (i == 1) {
                    Log.v("js-console", str);
                } else if (i == 2) {
                    Log.i("js-console", str);
                } else if (i == 3) {
                    Log.w("js-console", str);
                } else if (i == 4) {
                    Log.e("js-console", str);
                } else if (i == 5) {
                    Log.d("js-console", str);
                }
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
                String url = webView.getUrl();
                if (str.startsWith("http")) {
                    xb.m3499l().m3500e(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath(), str, new a(this, url));
                }
            }
        }

        public RunnableC0486a(int i, Object obj, String str) {
            this.f2398a = i;
            this.f2399b = obj;
            this.f2400c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            WebView webView;
            dh dhVar;
            ni.this.f2394e = new WebView(BrowserActivity.M0());
            WebSettings settings = ni.this.f2394e.getSettings();
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            rd.m2851M().U0(ni.this.f2394e);
            ni.this.f2394e.setWebViewClient(new a());
            ni.this.f2394e.setWebChromeClient(new b(this));
            int i = this.f2398a;
            if (i == 19) {
                if (!oc.m2508F(Browser.m621a())) {
                    return;
                }
            } else if (i != 20) {
                if (i == 21) {
                    ni.this.m2369h(this.f2400c);
                    ni.this.m2368g();
                    return;
                }
                if (i == 22) {
                    str = this.f2400c;
                    webView = ni.this.f2394e;
                    dhVar = new dh(BrowserActivity.M0());
                } else {
                    if (i != 52) {
                        return;
                    }
                    str = this.f2400c;
                    webView = ni.this.f2394e;
                    dhVar = new dh(BrowserActivity.M0());
                }
                webView.addJavascriptInterface(dhVar, "mbrowser");
                ni.this.f2394e.loadUrl(str);
            }
            str = this.f2400c;
            ni.this.f2394e.loadUrl(str);
        }
    }

    /* renamed from: ni$b */
    public class RunnableC0487b implements Runnable {
        public RunnableC0487b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("jslog", ">>>>>> background webview destroied >>>>>>>>>>>>");
            ni.this.f2394e.destroy();
            ni niVar = ni.this;
            niVar.f2395f = null;
            niVar.m1928b();
        }
    }

    /* renamed from: ni$c */
    public static /* synthetic */ class C0488c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2407a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f2407a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2407a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2407a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2407a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2407a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: i */
    public static void m2366i(WebView webView) {
        String url = webView.getUrl();
        String title = webView.getTitle();
        if (url == null || title == null) {
            return;
        }
        if (title.length() > 80) {
            title = title.substring(0, 80);
        }
        String str = nc.m2298A().m2336u() + "/" + (sc.m2995l(title, url) + ".mht");
        oc.m2531h(nc.m2298A().m2336u());
        webView.saveWebArchive(str);
    }

    @Override // p000.ki
    /* renamed from: a */
    public boolean mo1927a(int i, String str, Object obj) {
        if (BrowserActivity.M0() == null) {
            return true;
        }
        BrowserActivity.M0().runOnUiThread(new RunnableC0486a(i, obj, str));
        return true;
    }

    /* renamed from: f */
    public void m2367f(long j) {
        BrowserActivity.M0().r0().postDelayed(new RunnableC0487b(), j);
    }

    /* renamed from: g */
    public void m2368g() {
        if (this.f2396g.size() > 0) {
            double random = Math.random();
            double size = this.f2396g.size();
            Double.isNaN(size);
            this.f2394e.loadUrl(this.f2396g.remove((int) (random * size)));
        }
    }

    /* renamed from: h */
    public void m2369h(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f2396g.add(jSONArray.getString(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}

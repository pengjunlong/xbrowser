package com.mmbox.xbrowser.controllers;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Parcel;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.BrowserActivityDelegate;
import com.mmbox.xbrowser.BrowserControllerListener;
import com.xbrowser.play.R;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C0042b;
import p000.ad;
import p000.ae;
import p000.cd;
import p000.ch;
import p000.dd;
import p000.ee;
import p000.fc;
import p000.hb;
import p000.id;
import p000.kb;
import p000.kd;
import p000.nc;
import p000.ne;
import p000.nf;
import p000.o0;
import p000.ob;
import p000.oc;
import p000.od;
import p000.oe;
import p000.pd;
import p000.qc;
import p000.qi;
import p000.rd;
import p000.sc;
import p000.sd;
import p000.tc;
import p000.td;
import p000.u0;
import p000.ud;
import p000.uh;
import p000.vh;
import p000.wd;
import p000.wf;
import p000.xb;
import p000.xd;
import p000.zd;
import p000.zh;

/* loaded from: classes.dex */
public class WebViewBrowserController extends AbsBrowserController implements kd.InterfaceC0422b, View.OnClickListener {

    /* renamed from: H */
    public static final FrameLayout.LayoutParams f776H = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: I */
    public static final FrameLayout.LayoutParams f777I = new FrameLayout.LayoutParams(-2, -2);

    /* renamed from: J */
    public static int f778J = 0;

    /* renamed from: K */
    public static boolean f779K = false;

    /* renamed from: L */
    public static final ByteArrayInputStream f780L = new ByteArrayInputStream("".getBytes());

    /* renamed from: M */
    public static ArrayList<String> f781M = new ArrayList<>(3);

    /* renamed from: A */
    public boolean f782A;

    /* renamed from: B */
    public ValueCallback<Uri> f783B;

    /* renamed from: C */
    public ValueCallback<Uri[]> f784C;

    /* renamed from: D */
    public boolean f785D;

    /* renamed from: E */
    public u0<Integer, String> f786E;

    /* renamed from: F */
    public WebChromeClient f787F;

    /* renamed from: G */
    public WebViewClient f788G;

    /* renamed from: j */
    public int f789j;

    /* renamed from: k */
    public int f790k;

    /* renamed from: l */
    public WebView f791l;

    /* renamed from: m */
    public WebView f792m;

    /* renamed from: n */
    public boolean f793n;

    /* renamed from: o */
    public boolean f794o;

    /* renamed from: p */
    public WebView.HitTestResult f795p;

    /* renamed from: q */
    public int f796q;

    /* renamed from: r */
    public String f797r;

    /* renamed from: s */
    public boolean f798s;

    /* renamed from: t */
    public String f799t;

    /* renamed from: u */
    public String f800u;

    /* renamed from: v */
    public View f801v;

    /* renamed from: w */
    public FrameLayout f802w;

    /* renamed from: x */
    public C0214t f803x;

    /* renamed from: y */
    public ViewGroup f804y;

    /* renamed from: z */
    public WebChromeClient.CustomViewCallback f805z;

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$a */
    public class C0195a extends WebChromeClient {

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$a$a */
        public class a implements MessageQueue.IdleHandler {

            /* renamed from: a */
            public final /* synthetic */ String f807a;

            /* renamed from: b */
            public final /* synthetic */ WebView f808b;

            public a(C0195a c0195a, String str, WebView webView) {
                this.f807a = str;
                this.f808b = webView;
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                qi.m2813d().m2819g(50, this.f807a, this.f808b.getUrl());
                return false;
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$a$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebViewBrowserController.this.C0();
                WebViewBrowserController.this.f738a.k0().mo723o();
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$a$c */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BrowserActivityDelegate k0 = WebViewBrowserController.this.f738a.k0();
                C0214t c0214t = WebViewBrowserController.this.f803x;
                k0.mo707Q(c0214t, c0214t.f873e, c0214t.f874f);
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$a$d */
        public class d implements MessageBoxBase.InterfaceC0102b {

            /* renamed from: a */
            public final /* synthetic */ GeolocationPermissions.Callback f811a;

            /* renamed from: b */
            public final /* synthetic */ String f812b;

            public d(GeolocationPermissions.Callback callback, String str) {
                this.f811a = callback;
                this.f812b = str;
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                if (o0.m2459a(WebViewBrowserController.this.f738a, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                    C0042b.m253c(WebViewBrowserController.this.f738a, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 258);
                }
                this.f811a.invoke(this.f812b, true, false);
                td.m3094s().m3113g(WebViewBrowserController.this.f800u, true);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
                this.f811a.invoke(this.f812b, false, false);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public C0195a() {
        }

        /* renamed from: a */
        public final Intent m860a() {
            return new Intent("android.media.action.VIDEO_CAPTURE");
        }

        /* renamed from: b */
        public final Intent m861b() {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + File.separator + "browser-photos");
            file.mkdirs();
            intent.putExtra("output", Uri.fromFile(new File(file.getAbsolutePath() + File.separator + System.currentTimeMillis() + ".jpg")));
            return intent;
        }

        /* renamed from: c */
        public final Intent m862c(Intent... intentArr) {
            Intent intent = new Intent("android.intent.action.CHOOSER");
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
            intent.putExtra("android.intent.extra.TITLE", WebViewBrowserController.this.f738a.getString(R.string.choose_upload));
            return intent;
        }

        /* renamed from: d */
        public final Intent m863d(String str) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(str);
            return intent;
        }

        /* renamed from: e */
        public final Intent m864e() {
            return new Intent("android.provider.MediaStore.RECORD_SOUND");
        }

        /* renamed from: f */
        public final void m865f() {
            View inflate = View.inflate(WebViewBrowserController.this.f738a, R.layout.fullscreen_float_control_box, null);
            inflate.setVisibility(0);
            WebViewBrowserController.f777I.gravity = 53;
            int dimension = (int) WebViewBrowserController.this.f738a.getResources().getDimension(R.dimen.float_control_top_margin);
            int dimension2 = (int) WebViewBrowserController.this.f738a.getResources().getDimension(R.dimen.float_control_right_margin);
            FrameLayout.LayoutParams layoutParams = WebViewBrowserController.f777I;
            layoutParams.topMargin = dimension;
            layoutParams.rightMargin = dimension2;
            WebViewBrowserController.this.f803x.addView(inflate, layoutParams);
            View findViewById = inflate.findViewById(R.id.btn_exit_fullscreen);
            View findViewById2 = inflate.findViewById(R.id.btn_fullscreen_menu);
            findViewById.setOnClickListener(new b());
            findViewById2.setOnClickListener(new c());
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView webView) {
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            if (webView == webViewBrowserController.f792m) {
                webViewBrowserController.v0();
            } else {
                webViewBrowserController.f739b.mo723o();
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String str = "Console: " + consoleMessage.message() + " " + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber();
            int i = C0205k.f832a[consoleMessage.messageLevel().ordinal()];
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
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            Log.i("new-window", ">>>>>>>>>> create new window >>>>>>>>>>");
            if (!WebViewBrowserController.this.mo814h()) {
                return false;
            }
            if (z) {
                WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
                if (webViewBrowserController.f792m != null) {
                    Toast.makeText(webViewBrowserController.f738a, "You create too many sub windows !", 0).show();
                    return false;
                }
            }
            WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
            if (z && z2) {
                WebViewBrowserController.this.t0();
                webViewTransport.setWebView(WebViewBrowserController.this.f792m);
                message.sendToTarget();
                return true;
            }
            if (!z2) {
                return false;
            }
            WebViewBrowserController.this.f800u = "";
            WebViewBrowserController webViewBrowserController2 = WebViewBrowserController.this;
            WebViewBrowserController webViewBrowserController3 = new WebViewBrowserController(webViewBrowserController2.f738a, webViewBrowserController2.f739b);
            webViewBrowserController3.f800u = WebViewBrowserController.this.f800u;
            webViewBrowserController3.f741d = WebViewBrowserController.this.f741d;
            webViewTransport.setWebView(webViewBrowserController3.z0());
            message.sendToTarget();
            WebViewBrowserController.this.f739b.mo718c(webViewBrowserController3);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
            Log.i(WebViewBrowserController.class.getName(), " ##### call not implements methond :onExceededDatabaseQuota");
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            Log.i(WebViewBrowserController.class.getName(), " ##### call not implements methond :onGeolocationPermissionsHidePrompt");
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (rd.m2851M().m2897t()) {
                if (!TextUtils.isEmpty(WebViewBrowserController.this.f800u) && !td.m3094s().m3130y(WebViewBrowserController.this.f800u)) {
                    return;
                }
                String string = WebViewBrowserController.this.f738a.getString(R.string.message_allow_access_location);
                String string2 = BrowserActivity.M0().getResources().getString(R.string.btn_text_allow);
                td.C0622a m3124r = td.m3094s().m3124r(13, WebViewBrowserController.this.f800u);
                if (m3124r == null) {
                    dd.m965b().m972h(BrowserActivity.M0().v0(), string, string2, new d(callback, str));
                    return;
                } else if (m3124r.f3071a.equals("true")) {
                    callback.invoke(str, true, false);
                    return;
                }
            }
            callback.invoke(str, false, false);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Log.i(WebViewBrowserController.class.getName(), " ##### call not implements methond :onHideCustomView");
            WebViewBrowserController.this.C0();
            int i = WebViewBrowserController.this.f745h;
            if (i == 0 || i == 256) {
                zh.m3761K().i0();
            }
            cd.m405g().m411j();
            WebViewBrowserController.this.f738a.F1();
            int i2 = WebViewBrowserController.this.f745h;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (WebViewBrowserController.this.f789j == 4 || WebViewBrowserController.this.f789j == 3) {
                return;
            }
            WebViewBrowserController.this.m807K().mo719f(WebViewBrowserController.this, i, !r0.mo814h());
        }

        public void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
            Log.i(WebViewBrowserController.class.getName(), " ##### call not implements methond :onReachedMaxAppCacheSize");
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            WebViewBrowserController.this.m807K().mo739n(WebViewBrowserController.this, bitmap, !r0.mo814h());
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            BrowserControllerListener m807K = WebViewBrowserController.this.m807K();
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            m807K.mo737a(webViewBrowserController, str, webViewBrowserController.mo814h());
            Log.i("js-console", ">>>>>>> start on receive title");
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
            Log.i(WebViewBrowserController.class.getName(), " i touch icon in:" + str);
            Looper.myQueue().addIdleHandler(new a(this, str, webView));
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
            Log.i(WebViewBrowserController.class.getName(), " ##### call not implements methond :onShowCustomView2");
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            if (WebViewBrowserController.this.mo814h()) {
                if (WebViewBrowserController.this.f801v != null) {
                    customViewCallback.onCustomViewHidden();
                    return;
                }
                WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
                webViewBrowserController.f796q = webViewBrowserController.f738a.getRequestedOrientation();
                WebViewBrowserController.this.f797r = rd.m2851M().m2884Z();
                String url = WebViewBrowserController.this.f791l.getUrl();
                if (((TextUtils.isEmpty(url) || url.indexOf("instagram.com") <= 0) && WebViewBrowserController.this.f745h == 0) || WebViewBrowserController.this.f745h == 256) {
                    WebViewBrowserController.this.f738a.setRequestedOrientation(6);
                    zh.m3761K().m3779Q();
                }
                FrameLayout frameLayout = (FrameLayout) WebViewBrowserController.this.f738a.getWindow().getDecorView();
                WebViewBrowserController webViewBrowserController2 = WebViewBrowserController.this;
                WebViewBrowserController webViewBrowserController3 = WebViewBrowserController.this;
                webViewBrowserController2.f803x = webViewBrowserController3.new C0214t(webViewBrowserController3.f738a);
                WebViewBrowserController.this.f803x.setId(13399);
                WebViewBrowserController.this.f803x.addView(view, WebViewBrowserController.f776H);
                int i = WebViewBrowserController.this.f745h;
                if (i != 0 && i != 256) {
                    m865f();
                }
                frameLayout.addView(WebViewBrowserController.this.f803x, WebViewBrowserController.f776H);
                WebViewBrowserController.this.f801v = view;
                WebViewBrowserController.this.V0(true);
                WebViewBrowserController.this.f805z = customViewCallback;
                WebViewBrowserController.this.f738a.f540g = true;
            }
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(21)
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            Intent createIntent = fileChooserParams.createIntent();
            for (String str : fileChooserParams.getAcceptTypes()) {
                String str2 = "image/*";
                if (str.indexOf("image/*") < 0 && str.indexOf(".jpeg") < 0 && str.indexOf(".bmp") < 0 && str.indexOf(".png") < 0 && str.indexOf(".gif") < 0 && str.indexOf(".jpg") < 0 && str.indexOf(".webp") < 0) {
                    str2 = "video/*";
                    if (str.indexOf("video/*") < 0 && str.indexOf(".mp4") < 0 && str.indexOf(".mov") < 0 && str.indexOf(".avi") < 0 && str.indexOf(".3gp") < 0 && str.indexOf(".asf") < 0 && str.indexOf(".flv") < 0) {
                        str2 = "audio/*";
                        if (str.indexOf("audio/*") < 0 && str.indexOf(".mp3") < 0 && str.indexOf(".m4a") < 0 && str.indexOf(".wav") < 0 && str.indexOf(".wma") < 0 && str.indexOf(".ac3") < 0 && str.indexOf(".ogg") < 0) {
                            createIntent = m863d("*/*");
                        }
                    }
                }
                createIntent = m863d(str2);
            }
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            webViewBrowserController.f784C = valueCallback;
            try {
                webViewBrowserController.f738a.startActivityForResult(createIntent, 16);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            openFileChooser(valueCallback, str, "");
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            if (webViewBrowserController.f783B != null) {
                return;
            }
            webViewBrowserController.f783B = valueCallback;
            String[] split = str.split(";");
            String str3 = split[0];
            String str4 = str2.length() > 0 ? str2 : "filesystem";
            if (str2.equals("filesystem")) {
                for (String str5 : split) {
                    String[] split2 = str5.split("=");
                    if (split2.length == 2 && "capture".equals(split2[0])) {
                        str4 = split2[1];
                    }
                }
            }
            if (str3.equals("image/*")) {
                if (str4.equals("camera")) {
                    WebViewBrowserController.this.f738a.startActivityForResult(m861b(), 16);
                    return;
                }
                Intent m862c = m862c(m861b());
                m862c.putExtra("android.intent.extra.INTENT", m863d("image/*"));
                WebViewBrowserController.this.f738a.startActivityForResult(m862c, 16);
                return;
            }
            if (str3.equals("video/*")) {
                if (str4.equals("camcorder")) {
                    WebViewBrowserController.this.f738a.startActivityForResult(m860a(), 16);
                    return;
                }
                Intent m862c2 = m862c(m860a());
                m862c2.putExtra("android.intent.extra.INTENT", m863d("video/*"));
                WebViewBrowserController.this.f738a.startActivityForResult(m862c2, 16);
                return;
            }
            if (str3.equals("audio/*")) {
                if (str4.equals("microphone")) {
                    WebViewBrowserController.this.f738a.startActivityForResult(m864e(), 16);
                    return;
                }
                Intent m862c3 = m862c(m864e());
                m862c3.putExtra("android.intent.extra.INTENT", m863d("audio/*"));
                WebViewBrowserController.this.f738a.startActivityForResult(m862c3, 16);
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            if (str.equals("")) {
                str = "*/*";
            }
            intent.setType(str);
            BrowserActivity browserActivity = WebViewBrowserController.this.f738a;
            browserActivity.startActivityForResult(Intent.createChooser(intent, browserActivity.getString(R.string.choose_upload)), 16);
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$b */
    public class ViewOnClickListenerC0196b implements View.OnClickListener {
        public ViewOnClickListenerC0196b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewBrowserController.this.f787F.onCloseWindow(WebViewBrowserController.this.f792m);
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$c */
    public class RunnableC0197c implements Runnable {
        public RunnableC0197c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            webViewBrowserController.Z0(webViewBrowserController.f791l.getUrl());
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$d */
    public class HandlerC0198d extends Handler {

        /* renamed from: a */
        public final /* synthetic */ boolean f816a;

        /* renamed from: b */
        public final /* synthetic */ int f817b;

        public HandlerC0198d(boolean z, int i) {
            this.f816a = z;
            this.f817b = i;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str = (String) message.getData().get("url");
            if (TextUtils.isEmpty(str)) {
                Toast.makeText(WebViewBrowserController.this.f738a, "can't obtain url", 0).show();
            } else {
                WebViewBrowserController.this.f738a.i1(str, this.f816a, this.f817b);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$e */
    public class C0199e implements xb.InterfaceC0708d {

        /* renamed from: a */
        public final /* synthetic */ String f819a;

        /* renamed from: b */
        public final /* synthetic */ int f820b;

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$e$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f822a;

            /* renamed from: b */
            public final /* synthetic */ String f823b;

            public a(String str, String str2) {
                this.f822a = str;
                this.f823b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
                    C0199e c0199e = C0199e.this;
                    WebViewBrowserController.this.B0(c0199e.f820b, this.f822a, this.f823b, null);
                    oc.m2513K(WebViewBrowserController.this.f738a, this.f822a);
                    return;
                }
                String m2784k = qc.m2784k(this.f822a);
                String str = this.f823b;
                if (!TextUtils.isEmpty(WebViewBrowserController.this.f800u)) {
                    m2784k = WebViewBrowserController.this.f800u + "_" + m2784k;
                }
                if ((TextUtils.isEmpty(this.f823b) || this.f823b.equals("application/octet-stream")) && m2784k.endsWith(".bin")) {
                    str = (C0199e.this.f819a.indexOf("jpg") <= 0 && C0199e.this.f819a.indexOf("png") > 0) ? "image/png" : "image/jpeg";
                }
                BrowserActivity browserActivity = WebViewBrowserController.this.f738a;
                Uri m2532i = oc.m2532i(browserActivity, m2784k, str, browserActivity.getString(R.string.app_name));
                if (m2532i != null) {
                    oc.m2528e(WebViewBrowserController.this.f738a, this.f822a, m2532i);
                }
                C0199e c0199e2 = C0199e.this;
                WebViewBrowserController.this.B0(c0199e2.f820b, this.f822a, this.f823b, m2532i);
                oc.m2512J(WebViewBrowserController.this.f738a, m2532i);
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$e$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(WebViewBrowserController.this.f738a, R.string.toast_download_image_fail, 0).show();
            }
        }

        public C0199e(String str, int i) {
            this.f819a = str;
            this.f820b = i;
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: a */
        public void mo93a() {
            WebViewBrowserController.this.f738a.runOnUiThread(new b());
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: b */
        public void mo94b(String str, String str2) {
            WebViewBrowserController.this.f738a.runOnUiThread(new a(str, str2));
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$f */
    public class HandlerC0200f extends Handler {
        public HandlerC0200f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            qi.m2813d().m2818f(19, (String) message.getData().get("url"));
            Toast.makeText(WebViewBrowserController.this.f738a, R.string.toast_add_to_rl, 0).show();
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$g */
    public class HandlerC0201g extends Handler {

        /* renamed from: a */
        public final /* synthetic */ int f827a;

        public HandlerC0201g(int i) {
            this.f827a = i;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = message.getData().getString("url");
            if (!TextUtils.isEmpty(string) && string.toLowerCase().startsWith("http")) {
                WebViewBrowserController.this.w0(string, this.f827a);
                return;
            }
            if (TextUtils.isEmpty(string) || !string.toLowerCase().startsWith("data:image/")) {
                Toast.makeText(WebViewBrowserController.this.f738a, "not download from this url", 0).show();
                return;
            }
            String[] m3002s = sc.m3002s(string);
            if (m3002s.length > 0) {
                String str = m3002s[0];
                String str2 = m3002s[1];
                String str3 = m3002s[2];
                if (str2 == null || !str2.equals("base64")) {
                    return;
                }
                String m3000q = sc.m3000q(string, null, str);
                String str4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + m3000q;
                if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
                    qc.m2775b(str4);
                    qc.m2797x(Base64.decode(str3, 0), str4);
                    WebViewBrowserController.this.B0(this.f827a, str4, str, null);
                    return;
                }
                String str5 = nc.m2298A().m2319d() + "/" + m3000q;
                new File(str5);
                qc.m2797x(Base64.decode(str3, 0), str5);
                Uri m2532i = oc.m2532i(WebViewBrowserController.this.f738a, System.currentTimeMillis() + "_" + m3000q, str, WebViewBrowserController.this.f738a.getString(R.string.app_name));
                if (m2532i != null) {
                    oc.m2528e(WebViewBrowserController.this.f738a, str5, m2532i);
                }
                WebViewBrowserController.this.B0(this.f827a, str5, str, m2532i);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$h */
    public class HandlerC0202h extends Handler {
        public HandlerC0202h() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            oc.m2530g(WebViewBrowserController.this.f738a, message.getData().getString("url"));
            Toast.makeText(WebViewBrowserController.this.f738a, R.string.toast_copy_to_clip_board, 0).show();
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$i */
    public class HandlerC0203i extends Handler {
        public HandlerC0203i() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            oc.m2530g(WebViewBrowserController.this.f738a, message.getData().getString("url"));
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$j */
    public class HandlerC0204j extends Handler {
        public HandlerC0204j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            oc.m2530g(WebViewBrowserController.this.f738a, message.getData().getString("title"));
            Toast.makeText(WebViewBrowserController.this.f738a, R.string.toast_copy_to_clip_board, 0).show();
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$k */
    public static /* synthetic */ class C0205k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f832a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f832a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f832a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f832a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f832a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f832a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l */
    public class C0206l extends WebViewClient {

        /* renamed from: a */
        public HttpAuthHandler f833a;

        /* renamed from: b */
        public AlertDialog f834b;

        /* renamed from: c */
        public CharSequence f835c;

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ EditText f837a;

            /* renamed from: b */
            public final /* synthetic */ EditText f838b;

            /* renamed from: c */
            public final /* synthetic */ String f839c;

            /* renamed from: d */
            public final /* synthetic */ String f840d;

            /* renamed from: e */
            public final /* synthetic */ HttpAuthHandler f841e;

            public a(EditText editText, EditText editText2, String str, String str2, HttpAuthHandler httpAuthHandler) {
                this.f837a = editText;
                this.f838b = editText2;
                this.f839c = str;
                this.f840d = str2;
                this.f841e = httpAuthHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = this.f837a.getText().toString();
                String obj2 = this.f838b.getText().toString();
                WebView webView = WebViewBrowserController.this.f791l;
                if (webView != null) {
                    webView.setHttpAuthUsernamePassword(this.f839c, this.f840d, obj, obj2);
                }
                this.f841e.proceed(obj, obj2);
                C0206l.this.f834b = null;
                C0206l.this.f833a = null;
                C0206l.this.f835c = null;
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ WebView f843a;

            public b(C0206l c0206l, WebView webView) {
                this.f843a = webView;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((ne) this.f843a).f2366v = false;
                Log.i("third-app", " do start load page........." + ((ne) this.f843a).f2366v);
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$c */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (rd.m2851M().f2811L && WebViewBrowserController.this.mo814h() && !WebViewBrowserController.this.mo812f() && wd.m3379k().m3384g().f2126d == null && !wd.m3379k().m3388l(WebViewBrowserController.this.f800u)) {
                    WebViewBrowserController.this.f738a.m666Z("native_call_sniff_media_res(false)");
                } else if (rd.m2851M().f2811L && WebViewBrowserController.this.mo814h() && wd.m3379k().m3384g().f2126d != null) {
                    WebViewBrowserController.this.f738a.i0().f746i = 2;
                    WebViewBrowserController.this.f738a.k0().c0();
                }
                WebViewBrowserController.this.f738a.m666Z("check_user_script()");
                if (rd.m2851M().f2817R) {
                    WebViewBrowserController.this.f738a.m666Z("execute_auto_fill()");
                }
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$d */
        public class d extends nf {

            /* renamed from: e */
            public final /* synthetic */ Message f845e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C0206l c0206l, Context context, Message message) {
                super(context);
                this.f845e = message;
            }

            @Override // p000.nf
            /* renamed from: b */
            public void mo532b() {
            }

            @Override // p000.nf
            /* renamed from: c */
            public void mo533c() {
                this.f845e.sendToTarget();
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$e */
        public class e implements DialogInterface.OnCancelListener {

            /* renamed from: a */
            public final /* synthetic */ SslErrorHandler f846a;

            public e(C0206l c0206l, SslErrorHandler sslErrorHandler) {
                this.f846a = sslErrorHandler;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                this.f846a.cancel();
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$f */
        public class f implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ SslErrorHandler f847a;

            public f(C0206l c0206l, SslErrorHandler sslErrorHandler) {
                this.f847a = sslErrorHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                this.f847a.cancel();
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$g */
        public class g implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ WebView f848a;

            /* renamed from: b */
            public final /* synthetic */ SslErrorHandler f849b;

            /* renamed from: c */
            public final /* synthetic */ SslError f850c;

            public g(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                this.f848a = webView;
                this.f849b = sslErrorHandler;
                this.f850c = sslError;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C0206l.this.m873h(this.f848a, this.f849b, this.f850c);
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$h */
        public class h implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ SslErrorHandler f852a;

            public h(SslErrorHandler sslErrorHandler) {
                this.f852a = sslErrorHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                this.f852a.proceed();
                WebViewBrowserController.this.f798s = true;
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$i */
        public class i implements DialogInterface.OnCancelListener {
            public i(C0206l c0206l) {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$j */
        public class j implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ WebView f854a;

            /* renamed from: b */
            public final /* synthetic */ SslErrorHandler f855b;

            /* renamed from: c */
            public final /* synthetic */ SslError f856c;

            public j(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                this.f854a = webView;
                this.f855b = sslErrorHandler;
                this.f856c = sslError;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                WebViewBrowserController.this.f788G.onReceivedSslError(this.f854a, this.f855b, this.f856c);
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$k */
        public class k implements DialogInterface.OnCancelListener {

            /* renamed from: a */
            public final /* synthetic */ HttpAuthHandler f858a;

            public k(HttpAuthHandler httpAuthHandler) {
                this.f858a = httpAuthHandler;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                this.f858a.cancel();
                C0206l.this.f834b = null;
                C0206l.this.f833a = null;
                C0206l.this.f835c = null;
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$l$l */
        public class l implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ HttpAuthHandler f860a;

            public l(HttpAuthHandler httpAuthHandler) {
                this.f860a = httpAuthHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                this.f860a.cancel();
                C0206l.this.f834b = null;
                C0206l.this.f833a = null;
                C0206l.this.f835c = null;
            }
        }

        public C0206l() {
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            ch.m419X().d0(webView);
            if (WebViewBrowserController.this.f745h == 0) {
                ch.m419X().g0(str, 2);
            }
            WebViewBrowserController.this.m807K().mo720h(WebViewBrowserController.this, ee.m1062d().m1063a(str, 2), z);
            WebViewBrowserController.this.p0(str);
        }

        /* renamed from: e */
        public final View m870e(SslCertificate sslCertificate) {
            if (sslCertificate == null) {
                return null;
            }
            View inflate = LayoutInflater.from(WebViewBrowserController.this.f738a).inflate(R.layout.ssl_certificate, (ViewGroup) null);
            SslCertificate.DName issuedTo = sslCertificate.getIssuedTo();
            if (issuedTo != null) {
                ((TextView) inflate.findViewById(R.id.to_common)).setText(issuedTo.getCName());
                ((TextView) inflate.findViewById(R.id.to_org)).setText(issuedTo.getOName());
                ((TextView) inflate.findViewById(R.id.to_org_unit)).setText(issuedTo.getUName());
            }
            SslCertificate.DName issuedBy = sslCertificate.getIssuedBy();
            if (issuedBy != null) {
                ((TextView) inflate.findViewById(R.id.by_common)).setText(issuedBy.getCName());
                ((TextView) inflate.findViewById(R.id.by_org)).setText(issuedBy.getOName());
                ((TextView) inflate.findViewById(R.id.by_org_unit)).setText(issuedBy.getUName());
            }
            ((TextView) inflate.findViewById(R.id.issued_on)).setText(m871f(sslCertificate.getValidNotBefore()));
            ((TextView) inflate.findViewById(R.id.expires_on)).setText(m871f(sslCertificate.getValidNotAfter()));
            return inflate;
        }

        /* renamed from: f */
        public final String m871f(String str) {
            Date date;
            String str2 = null;
            if (str != null) {
                try {
                    date = DateFormat.getInstance().parse(str);
                } catch (ParseException unused) {
                    date = null;
                }
                if (date != null) {
                    str2 = android.text.format.DateFormat.getDateFormat(WebViewBrowserController.this.f738a).format(date);
                }
            }
            return str2 != null ? str2 : str != null ? str : "";
        }

        /* renamed from: g */
        public final void m872g(HttpAuthHandler httpAuthHandler, String str, String str2, String str3, String str4, String str5, int i2) {
            String str6;
            BrowserActivity browserActivity = WebViewBrowserController.this.f738a;
            View inflate = View.inflate(browserActivity, R.layout.http_authentication, null);
            EditText editText = (EditText) inflate.findViewById(R.id.username_edit);
            EditText editText2 = (EditText) inflate.findViewById(R.id.password_edit);
            if (str4 != null) {
                editText.setText(str4);
            }
            if (str5 != null) {
                editText2.setText(str5);
            }
            if (str3 == null) {
                str6 = str + " : \"" + str2 + "\"";
            } else {
                str6 = str3;
            }
            AlertDialog create = new AlertDialog.Builder(browserActivity).setTitle(str6).setIcon(android.R.drawable.ic_dialog_alert).setView(inflate).setPositiveButton(R.string.btn_text_ok, new a(editText, editText2, str, str2, httpAuthHandler)).setNegativeButton(R.string.btn_text_cancel, new l(httpAuthHandler)).setOnCancelListener(new k(httpAuthHandler)).create();
            create.getWindow().setSoftInputMode(4);
            create.show();
            if (i2 != 0) {
                create.findViewById(i2).requestFocus();
            } else {
                editText.requestFocus();
            }
        }

        /* renamed from: h */
        public final void m873h(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            View m870e = m870e(sslError.getCertificate());
            if (m870e == null) {
                return;
            }
            LayoutInflater from = LayoutInflater.from(WebViewBrowserController.this.f738a);
            LinearLayout linearLayout = (LinearLayout) m870e.findViewById(R.id.placeholder);
            if (sslError.hasError(3)) {
                ((TextView) ((LinearLayout) from.inflate(R.layout.ssl_warning, linearLayout)).findViewById(R.id.warning)).setText(R.string.ssl_untrusted);
            }
            if (sslError.hasError(2)) {
                ((TextView) ((LinearLayout) from.inflate(R.layout.ssl_warning, linearLayout)).findViewById(R.id.warning)).setText(R.string.ssl_mismatch);
            }
            if (sslError.hasError(1)) {
                ((TextView) ((LinearLayout) from.inflate(R.layout.ssl_warning, linearLayout)).findViewById(R.id.warning)).setText(R.string.ssl_expired);
            }
            if (sslError.hasError(0)) {
                ((TextView) ((LinearLayout) from.inflate(R.layout.ssl_warning, linearLayout)).findViewById(R.id.warning)).setText(R.string.ssl_not_yet_valid);
            }
            new AlertDialog.Builder(WebViewBrowserController.this.f738a).setTitle(R.string.ssl_certificate).setView(m870e).setPositiveButton(R.string.btn_text_ok, new j(webView, sslErrorHandler, sslError)).setOnCancelListener(new i(this)).show();
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            new d(this, WebViewBrowserController.this.f738a, message2).m2364d(WebViewBrowserController.this.f738a.getString(R.string.dlg_resubmit_form), WebViewBrowserController.this.f738a.getString(R.string.dlg_resubmit_form_confirm));
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Log.i("js-console", "onPageFinished........");
            if (WebViewBrowserController.this.f745h == 0) {
                ch.m419X().g0(str, 0);
            }
            WebViewBrowserController.this.m807K().mo722j(WebViewBrowserController.this, ee.m1062d().m1063a(str, 2));
            WebViewBrowserController.this.f789j = 3;
            if (WebViewBrowserController.this.mo814h()) {
                WebViewBrowserController.this.W0(str);
            }
            if (rd.m2851M().f2841p) {
                WebViewBrowserController.this.f791l.setVisibility(0);
            }
            if (str.startsWith("http")) {
                sd.m3007a().m3014h(18);
                sd.m3007a().m3014h(20);
                WebViewBrowserController.this.f744g = sc.m3003t(str);
            }
            id.d0().h1();
            if (rd.m2851M().f2834i) {
                WebViewBrowserController.this.f738a.m666Z("execute_rules()");
            }
            WebViewBrowserController.this.X0();
            if (str.startsWith("http")) {
                WebViewBrowserController.this.f738a.r0().postDelayed(new c(), 1500L);
            }
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            webViewBrowserController.f738a.J1(webViewBrowserController.f741d);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebViewBrowserController.this.f738a.r0().postDelayed(new b(this, webView), 1500L);
            WebViewBrowserController.this.S0();
            String str2 = WebViewBrowserController.this.f741d;
            if (str2 == null || !str2.startsWith("http")) {
                String str3 = WebViewBrowserController.this.f741d;
                if (str3 != null && str3.startsWith("view-source:")) {
                    WebViewBrowserController.this.f738a.k0().c0();
                }
            } else {
                WebViewBrowserController.this.m807K().mo717b(WebViewBrowserController.this, ee.m1062d().m1063a(str, 2), bitmap);
            }
            WebViewBrowserController.this.f741d = str;
            if (str.startsWith("http") && WebViewBrowserController.this.mo817l() != 32) {
                WebViewBrowserController.this.Z0(str);
                Log.i("ad-block", "get main domain onPageStarted");
                id.d0().g1();
                if (!zd.m3742o().m3745k() && WebViewBrowserController.this.mo814h()) {
                    zd.m3742o().m3744j();
                }
            }
            if (rd.m2851M().f2834i && WebViewBrowserController.this.mo814h()) {
                id.d0().m1648L();
            }
            if (WebViewBrowserController.this.f745h == 0) {
                ch.m419X().g0(webView.getUrl(), 2);
                WebViewBrowserController.this.p0(str);
                if (WebViewBrowserController.this.mo814h()) {
                    wd.m3379k().m3400x();
                }
            }
            if (!rd.m2851M().f2841p || Build.VERSION.SDK_INT >= 29) {
                return;
            }
            WebViewBrowserController.this.f791l.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            WebViewBrowserController.this.m807K().mo738k(WebViewBrowserController.this, i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            String str3;
            String[] httpAuthUsernamePassword;
            String str4 = null;
            if (!httpAuthHandler.useHttpAuthUsernamePassword() || webView == null || (httpAuthUsernamePassword = webView.getHttpAuthUsernamePassword(str, str2)) == null || httpAuthUsernamePassword.length != 2) {
                str3 = null;
            } else {
                str4 = httpAuthUsernamePassword[0];
                str3 = httpAuthUsernamePassword[1];
            }
            if (str4 != null && str3 != null) {
                httpAuthHandler.proceed(str4, str3);
            } else if (WebViewBrowserController.this.mo814h()) {
                m872g(httpAuthHandler, str, str2, null, null, null, 0);
            } else {
                httpAuthHandler.cancel();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (!WebViewBrowserController.this.mo814h()) {
                sslErrorHandler.cancel();
                return;
            }
            if (!rd.m2851M().T0() || WebViewBrowserController.this.f798s) {
                sslErrorHandler.proceed();
                return;
            }
            LayoutInflater from = LayoutInflater.from(WebViewBrowserController.this.f738a);
            View inflate = from.inflate(R.layout.ssl_warnings, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.placeholder);
            if (sslError.hasError(3)) {
                LinearLayout linearLayout2 = (LinearLayout) from.inflate(R.layout.ssl_warning, (ViewGroup) null);
                ((TextView) linearLayout2.findViewById(R.id.warning)).setText(R.string.ssl_untrusted);
                linearLayout.addView(linearLayout2);
            }
            if (sslError.hasError(2)) {
                LinearLayout linearLayout3 = (LinearLayout) from.inflate(R.layout.ssl_warning, (ViewGroup) null);
                ((TextView) linearLayout3.findViewById(R.id.warning)).setText(R.string.ssl_mismatch);
                linearLayout.addView(linearLayout3);
            }
            if (sslError.hasError(1)) {
                LinearLayout linearLayout4 = (LinearLayout) from.inflate(R.layout.ssl_warning, (ViewGroup) null);
                ((TextView) linearLayout4.findViewById(R.id.warning)).setText(R.string.ssl_expired);
                linearLayout.addView(linearLayout4);
            }
            if (sslError.hasError(0)) {
                LinearLayout linearLayout5 = (LinearLayout) from.inflate(R.layout.ssl_warning, (ViewGroup) null);
                ((TextView) linearLayout5.findViewById(R.id.warning)).setText(R.string.ssl_not_yet_valid);
                linearLayout.addView(linearLayout5);
            }
            new AlertDialog.Builder(WebViewBrowserController.this.f738a).setTitle(R.string.security_warning).setIcon(android.R.drawable.ic_dialog_alert).setView(inflate).setPositiveButton(R.string.ssl_continue, new h(sslErrorHandler)).setNeutralButton(R.string.view_certificate, new g(webView, sslErrorHandler, sslError)).setNegativeButton(R.string.btn_text_cancel, new f(this, sslErrorHandler)).setOnCancelListener(new e(this, sslErrorHandler)).show();
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f2, float f3) {
            if (rd.m2851M().f2814O) {
                WebViewBrowserController.this.f738a.f559z = (int) (webView.getWidth() / f3);
                WebViewBrowserController.this.f738a.H1();
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            try {
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (id.d0().z0(str)) {
                return new WebResourceResponse("text/plain", "utf-8", WebViewBrowserController.f780L);
            }
            int indexOf = str.indexOf(od.f2480a);
            boolean z = true;
            if (indexOf >= 0) {
                return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m444U(str.substring(indexOf + od.f2480a.length() + 1)).getBytes("utf-8")));
            }
            int indexOf2 = str.indexOf(od.f2481b);
            if (indexOf2 >= 0) {
                return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m440Q(str.substring(indexOf2 + od.f2481b.length() + 1)).getBytes("utf-8")));
            }
            int indexOf3 = str.indexOf(od.f2480a);
            if (indexOf3 >= 0) {
                return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m444U(str.substring(indexOf3 + od.f2480a.length() + 1)).getBytes("utf-8")));
            }
            if (nc.m2298A().m2310M()) {
                if (str.indexOf("www.google.com/images/cleardot.gif") > 0) {
                    return new WebResourceResponse("image/gif", "UTF8", WebViewBrowserController.this.f738a.getAssets().open("t.gif"));
                }
                if (str.indexOf("translate.googleapis.com/translate_static/css/translateelement.css") > 0) {
                    return new WebResourceResponse("text/css", "UTF8", new ByteArrayInputStream(ch.m419X().m440Q("res.gt.css").getBytes("utf-8")));
                }
                if (str.indexOf("translate.google.com/translate_a/element.js?cb=googleTranslateElementInit") > 0) {
                    return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m440Q("lib.gt.el.cn").getBytes("utf-8")));
                }
                if (str.indexOf("translate.googleapis.com/_/translate_http/_/js/") > 0) {
                    return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m440Q("lib.gt.el.main").getBytes("utf-8")));
                }
                if (str.indexOf("translate-pa.googleapis.com") > 0 && str.indexOf("display_language=") > 0) {
                    return new WebResourceResponse("text/javascript", "UTF8", new ByteArrayInputStream(ch.m419X().m440Q("lib.gt.lan.cn").getBytes("utf-8")));
                }
                if ((str.indexOf("translate.google.com") > 0 && str.indexOf("tl=zh-CN") > 0) || str.indexOf("translate.googleapis.com/element/log") > 0) {
                    return null;
                }
            }
            if (!wd.m3379k().m3388l(WebViewBrowserController.this.f800u)) {
                wd.m3379k().m3381d(str);
                if ((WebViewBrowserController.this.f789j != 3 || !rd.m2851M().f2812M) && WebViewBrowserController.this.f789j != 5) {
                    z = false;
                }
                wd.m3379k().m3382e(str, z);
            }
            if (WebViewBrowserController.this.f789j == 3 && !wd.m3379k().m3388l(WebViewBrowserController.this.f800u)) {
                wd.m3379k().m3399w();
            }
            if (rd.m2851M().f2839n && WebViewBrowserController.this.mo814h()) {
                id.d0().m1637A(str);
            }
            if (!rd.m2851M().f2835j && rd.m2851M().f2834i && !TextUtils.isEmpty(WebViewBrowserController.this.f800u) && !id.d0().t0(WebViewBrowserController.this.f800u) && id.d0().x0(WebViewBrowserController.this.f741d, WebViewBrowserController.this.f800u, str, WebViewBrowserController.this.f789j, rd.m2851M().f2836k)) {
                return new WebResourceResponse("text/plain", "utf-8", WebViewBrowserController.f780L);
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Log.i("third-app", " do shouldOverurl>>>>>>>> touch link" + ((ne) webView).f2366v);
            WebViewBrowserController.this.s0();
            WebViewBrowserController webViewBrowserController = WebViewBrowserController.this;
            if (webViewBrowserController.f738a.f539f != 0) {
                return true;
            }
            webViewBrowserController.f782A = false;
            if (str.startsWith("http")) {
                if (rd.m2851M().f2837l && rd.m2851M().f2834i && !TextUtils.isEmpty(WebViewBrowserController.this.f741d) && !TextUtils.isEmpty(WebViewBrowserController.this.f800u) && !id.d0().t0(WebViewBrowserController.this.f800u)) {
                    id d0 = id.d0();
                    WebViewBrowserController webViewBrowserController2 = WebViewBrowserController.this;
                    if (d0.x0(webViewBrowserController2.f741d, webViewBrowserController2.f800u, str, WebViewBrowserController.this.f789j, false)) {
                        Toast.makeText(WebViewBrowserController.this.f738a, R.string.toast_total_block_ad_jump, 0).show();
                        return true;
                    }
                }
                WebViewBrowserController.this.Z0(str);
            }
            WebViewBrowserController.this.a1(str);
            if (rd.m2851M().e0 || rd.m2851M().f2848w) {
                if (WebViewBrowserController.this.m807K().mo721i(WebViewBrowserController.this, str)) {
                    return true;
                }
                if (str.startsWith("x:")) {
                    WebViewBrowserController.this.f791l.loadUrl(ee.m1062d().m1063a(str, 2));
                    return true;
                }
                if (WebViewBrowserController.this.mo814h()) {
                    WebViewBrowserController.this.f738a.k0().m697G(str);
                }
                if (!WebViewBrowserController.this.E0(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                WebViewBrowserController webViewBrowserController3 = WebViewBrowserController.this;
                webViewBrowserController3.f791l.loadUrl(webViewBrowserController3.K0(str));
                return true;
            }
            if (WebViewBrowserController.this.m807K().mo721i(WebViewBrowserController.this, str)) {
                return true;
            }
            if (str.startsWith("x:")) {
                WebViewBrowserController.this.f791l.loadUrl(ee.m1062d().m1063a(str, 2));
                return true;
            }
            if (WebViewBrowserController.this.mo814h()) {
                WebViewBrowserController.this.f738a.k0().m697G(str);
            }
            if (!WebViewBrowserController.this.E0(str)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            WebViewBrowserController webViewBrowserController4 = WebViewBrowserController.this;
            webViewBrowserController4.f791l.loadUrl(webViewBrowserController4.K0(str));
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$m */
    public class ViewOnLongClickListenerC0207m implements View.OnLongClickListener {
        public ViewOnLongClickListenerC0207m() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Log.i("web-touch", "start post long press ====================");
            int i = WebViewBrowserController.this.f745h;
            return (i == 32 || i == 0 || i == 8 || i == 64) ? false : true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$n */
    public class C0208n implements DownloadListener {
        public C0208n() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            WebViewBrowserController.this.m807K().onDownloadStart(str, str2, str3, str4, j);
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$o */
    public class RunnableC0209o implements Runnable {
        public RunnableC0209o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String url;
            if (zd.m3742o().m3745k() || (url = WebViewBrowserController.this.f791l.getUrl()) == null || zd.m3742o().m3749p(url) || url.indexOf("xbext.com") >= 0 || url.indexOf("taobao.com") >= 0) {
                return;
            }
            Log.i("jslog", "=========  do try test support preload ============" + url);
            ch.m419X().m468x(WebViewBrowserController.this.f791l, "exec_preload");
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$p */
    public class RunnableC0210p implements Runnable {
        public RunnableC0210p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewBrowserController.this.f791l.setDrawingCacheEnabled(false);
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$q */
    public class RunnableC0211q implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f866a;

        public RunnableC0211q(WebViewBrowserController webViewBrowserController, String str) {
            this.f866a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String decode;
            hb m1460g;
            String str;
            try {
                String host = Uri.parse(this.f866a).getHost();
                if (!TextUtils.isEmpty(host)) {
                    hb.m1460g().mo1464d("host_user_open", host);
                }
                if (this.f866a.indexOf("baidu.com") > 0 && this.f866a.indexOf("from=") > 0) {
                    String m2986c = sc.m2986c(this.f866a, sc.f2952d);
                    if (m2986c != null) {
                        hb.m1460g().mo1464d("search_baidu_feecode", m2986c);
                    }
                    String m2988e = sc.m2988e(this.f866a);
                    if (m2988e != null) {
                        m2988e = URLDecoder.decode(m2988e);
                        hb.m1460g().mo1464d("search_baidu_word", m2988e);
                    }
                    if (WebViewBrowserController.f778J >= rd.m2851M().c0) {
                        hb.m1460g().mo1464d("baidu_too_many_search_code", m2986c);
                        hb.m1460g().mo1464d("baidu_too_many_search_word", m2988e);
                        boolean unused = WebViewBrowserController.f779K = true;
                    }
                } else {
                    if (this.f866a.indexOf("sogou.com") <= 0) {
                        if (this.f866a.indexOf("sm.cn") > 0) {
                            String m2986c2 = sc.m2986c(this.f866a, sc.f2952d);
                            if (m2986c2 != null) {
                                hb.m1460g().mo1464d("search_sm_feecode", m2986c2);
                            }
                            String m2988e2 = sc.m2988e(this.f866a);
                            if (m2988e2 == null) {
                                return;
                            }
                            decode = URLDecoder.decode(m2988e2);
                            m1460g = hb.m1460g();
                            str = "search_sm_word";
                        } else {
                            if (this.f866a.indexOf("so.toutiao.com") <= 0) {
                                return;
                            }
                            String m2986c3 = sc.m2986c(this.f866a, sc.f2954f);
                            if (m2986c3 != null) {
                                hb.m1460g().mo1464d("search_toutiao_feecode", m2986c3);
                            }
                            String m2988e3 = sc.m2988e(this.f866a);
                            if (m2988e3 == null) {
                                return;
                            }
                            decode = URLDecoder.decode(m2988e3);
                            m1460g = hb.m1460g();
                            str = "search_toutiao_word";
                        }
                        m1460g.mo1464d(str, decode);
                        return;
                    }
                    String m2986c4 = sc.m2986c(this.f866a, sc.f2953e);
                    if (m2986c4 != null) {
                        hb.m1460g().mo1464d("search_sogou_feecode", m2986c4);
                    }
                    String m2988e4 = sc.m2988e(this.f866a);
                    if (m2988e4 != null) {
                        m2988e4 = URLDecoder.decode(m2988e4);
                        hb.m1460g().mo1464d("search_sogou_word", m2988e4);
                    }
                    if (WebViewBrowserController.f778J >= 100) {
                        hb.m1460g().mo1464d("sogou_too_many_search_code", m2986c4);
                        hb.m1460g().mo1464d("sogou_too_many_search_word", m2988e4);
                        boolean unused2 = WebViewBrowserController.f779K = true;
                    }
                }
                WebViewBrowserController.f778J++;
            } catch (Exception unused3) {
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$r */
    public class RunnableC0212r implements Runnable {
        public RunnableC0212r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!zh.m3761K().m3764A().mo1509n() || WebViewBrowserController.this.f790k == -2) {
                zh.m3761K().a0();
            } else {
                zh.m3761K().b0(WebViewBrowserController.this.f790k);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                int i = WebViewBrowserController.this.f745h;
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$s */
    public class C0213s implements DownloadListener {
        public C0213s() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            WebViewBrowserController.this.m807K().onDownloadStart(str, str2, str3, str4, j);
            if (WebViewBrowserController.this.f792m.copyBackForwardList().getSize() == 0) {
                WebViewBrowserController.this.v0();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.WebViewBrowserController$t */
    public class C0214t extends FrameLayout {

        /* renamed from: a */
        public Drawable f869a;

        /* renamed from: b */
        public Drawable f870b;

        /* renamed from: c */
        public Drawable f871c;

        /* renamed from: d */
        public Drawable f872d;

        /* renamed from: e */
        public int f873e;

        /* renamed from: f */
        public int f874f;

        /* renamed from: g */
        public int f875g;

        /* renamed from: h */
        public int f876h;

        /* renamed from: i */
        public int f877i;

        /* renamed from: j */
        public int f878j;

        /* renamed from: k */
        public int f879k;

        /* renamed from: l */
        public int f880l;

        /* renamed from: m */
        public int f881m;

        public C0214t(Context context) {
            super(context);
            float f;
            this.f869a = null;
            this.f870b = null;
            this.f871c = null;
            this.f872d = null;
            this.f878j = 0;
            this.f879k = -1;
            setBackgroundColor(context.getResources().getColor(android.R.color.black));
            this.f869a = context.getResources().getDrawable(R.drawable.ic_volume);
            this.f870b = context.getResources().getDrawable(R.drawable.ic_brighness);
            this.f871c = context.getResources().getDrawable(R.drawable.ic_fast_ff);
            this.f872d = context.getResources().getDrawable(R.drawable.ic_fast_back);
            this.f875g = ViewConfiguration.get(context).getScaledTouchSlop();
            this.f876h = (int) getResources().getDimension(R.dimen.fcb_gravity_y);
            try {
                f = Settings.System.getInt(WebViewBrowserController.this.f738a.getContentResolver(), "screen_brightness");
            } catch (Settings.SettingNotFoundException unused) {
                f = 110.0f;
            }
            int i = (int) ((f / 255.0f) * 100.0f);
            this.f881m = i;
            this.f880l = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int m874a(MotionEvent motionEvent, int i, int i2) {
            boolean z;
            int i3;
            int i4 = this.f873e;
            if (i4 > this.f875g * 2) {
                int measuredWidth = getMeasuredWidth();
                int i5 = this.f875g;
                if (i4 < measuredWidth - (i5 * 2) && (i3 = this.f874f) > i5 * 2 && i3 < getMeasuredHeight() - (this.f875g * 2)) {
                    z = true;
                    if (Math.abs(i) <= Math.abs(i2)) {
                        return (motionEvent.getY() >= ((float) (getHeight() - this.f876h)) || wd.m3379k().m3384g().f2124b == 0 || !z) ? -1 : 1;
                    }
                    if (motionEvent.getX() <= getWidth() / 2 || Math.abs(i) >= this.f875g || Math.abs(i2) <= this.f875g || !z) {
                        return (motionEvent.getX() >= ((float) (getWidth() / 2)) || Math.abs(i) >= this.f875g || Math.abs(i2) <= this.f875g || !z) ? -1 : 3;
                    }
                    return 2;
                }
            }
            z = false;
            if (Math.abs(i) <= Math.abs(i2)) {
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            ad m59b;
            Drawable drawable;
            StringBuilder sb;
            int i;
            String m2534k;
            String m2534k2;
            ad m59b2;
            Drawable drawable2;
            StringBuilder sb2;
            kd mo731y;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f873e = (int) motionEvent.getX();
                this.f874f = (int) motionEvent.getY();
            }
            if (wd.m3379k().m3384g().f2126d == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (WebViewBrowserController.this.mo817l() == 0 || WebViewBrowserController.this.mo817l() == 256) {
                if (action == 0) {
                    this.f877i = fc.m1166b().m1167a();
                    this.f878j = -1;
                    if (this.f873e < getWidth() - (this.f875g * 2)) {
                        zh.m3761K().m3779Q();
                    }
                    if (wd.m3379k().m3384g().f2124b > 0 && WebViewBrowserController.this.f745h != 256) {
                        cd.m405g().m412k(this);
                    }
                } else if (action == 2) {
                    int y = (int) motionEvent.getY();
                    int x = (int) motionEvent.getX();
                    int i2 = y - this.f874f;
                    int i3 = x - this.f873e;
                    if (this.f879k == -1) {
                        this.f879k = m874a(motionEvent, i3, i2);
                    }
                    float abs = Math.abs(i3);
                    float abs2 = Math.abs(i2);
                    int i4 = this.f879k;
                    if (i4 != 1) {
                        if (i4 == 3) {
                            if (Math.abs(i2) > Math.abs(i3)) {
                                if (i2 > 0) {
                                    int measuredHeight = this.f881m - ((int) ((abs2 * 100.0f) / getMeasuredHeight()));
                                    this.f880l = measuredHeight;
                                    if (measuredHeight < 0) {
                                        this.f880l = 0;
                                    }
                                    m59b = ad.m59b();
                                    drawable = this.f870b;
                                    sb = new StringBuilder();
                                } else if (i2 < 0) {
                                    int measuredHeight2 = this.f881m + ((int) ((abs2 * 100.0f) / getMeasuredHeight()));
                                    this.f880l = measuredHeight2;
                                    if (measuredHeight2 > 100) {
                                        this.f880l = 100;
                                    }
                                    m59b = ad.m59b();
                                    drawable = this.f870b;
                                    sb = new StringBuilder();
                                }
                                sb.append(this.f880l);
                                sb.append("%");
                                m59b.m63e(drawable, sb.toString());
                                BrowserActivity.M0().m642B((int) ((this.f880l / 100.0f) * 255.0f));
                            }
                        } else if (i4 == 2) {
                            if (i2 > 0) {
                                int measuredHeight3 = this.f877i - ((int) ((abs2 * 100.0f) / getMeasuredHeight()));
                                int i5 = measuredHeight3 >= 0 ? measuredHeight3 : 0;
                                ad.m59b().m63e(this.f869a, i5 + "%");
                                fc.m1166b().m1171f(i5);
                            } else if (i2 < 0) {
                                int measuredHeight4 = this.f877i + ((int) ((abs2 * 100.0f) / getMeasuredHeight()));
                                int i6 = measuredHeight4 <= 100 ? measuredHeight4 : 100;
                                ad.m59b().m63e(this.f869a, i6 + "%");
                                fc.m1166b().m1171f(i6);
                            }
                        }
                    } else if (Math.abs(i3) >= this.f875g) {
                        int i7 = wd.m3379k().m3384g().f2124b;
                        int i8 = wd.m3379k().m3384g().f2125c;
                        if (i3 > 0) {
                            float measuredWidth = ((abs / getMeasuredWidth()) * 360.0f) + i8;
                            float f = i7;
                            if (measuredWidth > f) {
                                measuredWidth = f;
                            }
                            i = (int) measuredWidth;
                            m2534k = oc.m2534k(i * 1000);
                            m2534k2 = oc.m2534k(i7 * 1000);
                            m59b2 = ad.m59b();
                            drawable2 = this.f871c;
                            sb2 = new StringBuilder();
                        } else if (i3 < 0) {
                            float abs3 = i8 - ((Math.abs(abs) / getMeasuredWidth()) * 360.0f);
                            if (abs3 < 0.0f) {
                                abs3 = 0.0f;
                            }
                            i = (int) abs3;
                            m2534k = oc.m2534k(i * 1000);
                            m2534k2 = oc.m2534k(i7 * 1000);
                            m59b2 = ad.m59b();
                            drawable2 = this.f872d;
                            sb2 = new StringBuilder();
                        }
                        sb2.append(m2534k);
                        sb2.append("/");
                        sb2.append(m2534k2);
                        m59b2.m63e(drawable2, sb2.toString());
                        this.f878j = i;
                    }
                } else if (action == 3 || action == 1) {
                    ad.m59b().m60a();
                    this.f881m = this.f880l;
                    if (this.f878j >= 0) {
                        Log.i("video-seek", "seek " + this.f878j);
                        WebViewBrowserController.this.f791l.loadUrl("javascript:native_call_change_video_seek(" + this.f878j + ")");
                    }
                    this.f879k = -1;
                }
            } else if (action == 0 && (mo731y = WebViewBrowserController.this.f738a.k0().mo731y()) != null && mo731y.m1892v() && !mo731y.m1888q().contains(this.f873e, this.f874f)) {
                mo731y.m1891u();
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    public WebViewBrowserController(BrowserActivity browserActivity, BrowserControllerListener browserControllerListener) {
        super(browserActivity, browserControllerListener);
        this.f789j = 0;
        this.f790k = -2;
        this.f791l = null;
        this.f792m = null;
        this.f793n = false;
        this.f794o = false;
        this.f798s = false;
        this.f799t = null;
        this.f800u = null;
        this.f804y = null;
        this.f782A = false;
        this.f785D = false;
        this.f786E = null;
        this.f787F = new C0195a();
        this.f788G = new C0206l();
        D0();
    }

    @Override // p000.kd.InterfaceC0422b
    /* renamed from: A */
    public boolean mo830A(kd kdVar, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Resources resources;
        Resources resources2;
        int i;
        int i2 = this.f745h;
        if (i2 != 0 && i2 != 32 && i2 != 8 && i2 != 64) {
            return true;
        }
        if (this.f738a.f539f != 0 || this.f791l.getUrl() == null || this.f791l.getUrl().indexOf("a.maorx.cn") > 0) {
            return false;
        }
        if (this.f791l.getUrl().startsWith("file:///android_asset/bookmark.html")) {
            boolean equals = P0(kdVar).equals("li");
            int i3 = R.string.pop_menu_paste_bm;
            if (!equals) {
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_new_bm), R.string.pop_menu_new_bm);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_new_bm_dir), R.string.pop_menu_new_bm_dir);
                if (f781M.size() > 0) {
                    resources = this.f738a.getResources();
                    kdVar.m1877d(resources.getString(i3), i3);
                }
                if (this.f791l.getUrl().indexOf("sort=") >= 0) {
                }
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_adjustment_order), R.string.pop_menu_adjustment_order);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_mult_sel_bm), R.string.pop_menu_mult_sel_bm);
                return true;
            }
            kdVar.m1894y("source", "bookmark");
            String m1887o = kdVar.m1887o("type");
            String m1887o2 = kdVar.m1887o("status");
            if (m1887o != null && m1887o.equals("0")) {
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_open_in_bg), R.string.pop_menu_open_in_bg);
            }
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_add_to_qa), R.string.pop_menu_add_to_qa);
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_copy_url), R.string.pop_menu_copy_url);
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_cut_bm), R.string.pop_menu_cut_bm);
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_delete_bm), R.string.pop_menu_delete_bm);
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_edit_bm), R.string.pop_menu_edit_bm);
            if (f781M.size() > 0) {
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_paste_bm), R.string.pop_menu_paste_bm);
            }
            int parseInt = Integer.parseInt(m1887o2);
            if ((parseInt & 2) == 2) {
                resources2 = this.f738a.getResources();
                i = R.string.pop_menu_cancel_top;
            } else {
                resources2 = this.f738a.getResources();
                i = R.string.pop_menu_set_top;
            }
            kdVar.m1877d(resources2.getString(i), i);
            if (m1887o.equals("1")) {
                if ((parseInt & 4) == 4) {
                    resources = this.f738a.getResources();
                    i3 = R.string.pop_menu_cancel_private_dir;
                } else {
                    resources = this.f738a.getResources();
                    i3 = R.string.pop_menu_as_private_dir;
                }
                kdVar.m1877d(resources.getString(i3), i3);
            }
            if (this.f791l.getUrl().indexOf("sort=") >= 0 || this.f791l.getUrl().indexOf("sort=default") > 0) {
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_adjustment_order), R.string.pop_menu_adjustment_order);
            }
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_mult_sel_bm), R.string.pop_menu_mult_sel_bm);
            return true;
        }
        if (this.f791l.getUrl().startsWith("file:///android_asset/download.html")) {
            if (!P0(kdVar).equals("li")) {
                return false;
            }
            kdVar.m1894y("source", "download");
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_dl_remove), R.string.pop_menu_dl_remove);
            kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_dl_copy_url), R.string.pop_menu_dl_copy_url);
            return true;
        }
        if (this.f791l.getUrl().startsWith("file:///android_asset/history.html")) {
            if (P0(kdVar).equals("li")) {
                kdVar.m1894y("source", "history");
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_open_in_bg), R.string.pop_menu_open_in_bg);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_copy_url), R.string.pop_menu_copy_url);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_add_to_qa), R.string.pop_menu_add_to_qa);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_add_bookmark), R.string.pop_menu_add_bookmark);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_delete_bm), R.string.pop_menu_delete_bm);
                return true;
            }
        } else {
            if (this.f791l.getUrl().startsWith("file:///android_asset/files.html")) {
                if (!P0(kdVar).equals("li")) {
                    kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_new_file_dir), R.string.pop_menu_new_file_dir);
                    if (ud.m3191e().m3197g()) {
                        kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_paste_file), R.string.pop_menu_paste_file);
                    }
                    return true;
                }
                kdVar.m1894y("source", "file");
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_delete_file), R.string.pop_menu_delete_file);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_rename_file), R.string.pop_menu_rename_file);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_copy_file), R.string.pop_menu_copy_file);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_cut_file), R.string.pop_menu_cut_file);
                if (ud.m3191e().m3197g()) {
                    kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_paste_file), R.string.pop_menu_paste_file);
                }
                kdVar.m1877d(this.f738a.getResources().getString(R.string.pop_menu_share_file), R.string.pop_menu_share_file);
                return true;
            }
            if (this.f791l.getUrl().indexOf("view_pic_list.html") <= 0) {
                WebView.HitTestResult hitTestResult = this.f791l.getHitTestResult();
                this.f795p = hitTestResult;
                boolean z = this.f785D;
                this.f785D = false;
                if (z) {
                    return false;
                }
                int type = hitTestResult != null ? hitTestResult.getType() : 0;
                if (type == 7) {
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_new), R.string.context_menu_open_new);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_with_fullscreen), R.string.context_menu_open_with_fullscreen);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_by_incognito), R.string.context_menu_open_by_incognito);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_in_bg), R.string.context_menu_open_in_bg);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_copy_link), R.string.context_menu_copy_link);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_copy_text), R.string.context_menu_copy_text);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_select_text), R.string.context_menu_select_text);
                    if (P0(kdVar).equals("img")) {
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_save_image), R.string.context_menu_save_image);
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_image_mode), R.string.context_menu_image_mode);
                    }
                    if (q0()) {
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_mark_ad), R.string.context_menu_mark_ad);
                    }
                } else if (type == 8) {
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_new), R.string.context_menu_open_new);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_with_fullscreen), R.string.context_menu_open_with_fullscreen);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_by_incognito), R.string.context_menu_open_by_incognito);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_in_bg), R.string.context_menu_open_in_bg);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_copy_link), R.string.context_menu_copy_link);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_copy_image_link), R.string.context_menu_copy_image_link);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_select_text), R.string.context_menu_select_text);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_save_image), R.string.context_menu_save_image);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_image_mode), R.string.context_menu_image_mode);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_share_image), R.string.context_menu_share_image);
                    if (q0()) {
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_mark_ad), R.string.context_menu_mark_ad);
                    }
                } else if (type == 5) {
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_in_bg), R.string.context_menu_open_in_bg);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_open_with_fullscreen), R.string.context_menu_open_with_fullscreen);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_copy_image_link), R.string.context_menu_copy_image_link);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_save_image), R.string.context_menu_save_image);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_image_mode), R.string.context_menu_image_mode);
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_share_image), R.string.context_menu_share_image);
                    if (q0()) {
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_mark_ad), R.string.context_menu_mark_ad);
                    }
                    xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_recognize_qrcode), R.string.context_menu_recognize_qrcode);
                } else {
                    if (type == 9) {
                        return false;
                    }
                    if (type == 0) {
                        if (P0(kdVar).equals("img")) {
                            xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_save_image), R.string.context_menu_save_image);
                            xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_image_mode), R.string.context_menu_image_mode);
                            xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_recognize_qrcode), R.string.context_menu_recognize_qrcode);
                            o0(kdVar);
                            return true;
                        }
                        if (!q0()) {
                            return false;
                        }
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_select_text), R.string.context_menu_select_text);
                        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.context_menu_mark_ad), R.string.context_menu_mark_ad);
                        o0(kdVar);
                        return true;
                    }
                }
                o0(kdVar);
                return true;
            }
            WebView.HitTestResult hitTestResult2 = this.f791l.getHitTestResult();
            this.f795p = hitTestResult2;
            if (hitTestResult2 != null && hitTestResult2.getType() == 5) {
                kdVar.m1877d(this.f738a.getResources().getString(R.string.context_menu_save_image), R.string.context_menu_save_image);
                kdVar.m1877d(this.f738a.getResources().getString(R.string.context_menu_share_image), R.string.context_menu_share_image);
            }
        }
        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.page_info_view), R.string.page_info_view);
        return true;
    }

    public final void A0(String str, int i) {
        if (o0.m2459a(this.f738a, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.f738a.o1(this.f738a.getResources().getString(R.string.perm_this_feature));
            return;
        }
        Toast.makeText(this.f738a, R.string.toast_prepare_image, 0).show();
        if (this.f795p.getType() != 8 && this.f795p.getType() != 5) {
            w0(str, i);
            return;
        }
        Message message = new Message();
        message.setTarget(new HandlerC0201g(i));
        this.f791l.requestImageRef(message);
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: B */
    public void mo799B() {
        s0();
        this.f738a.k0().m693B();
        this.f800u = null;
        this.f791l.goBack();
        m804H();
        this.f738a.r0().postDelayed(new RunnableC0197c(), 100L);
    }

    public final void B0(int i, String str, String str2, Uri uri) {
        if (i == R.string.context_menu_share_image) {
            String string = this.f738a.getResources().getString(R.string.choose_app);
            String string2 = this.f738a.getResources().getString(R.string.share_sign);
            String string3 = this.f738a.getString(R.string.origin_url);
            if (uri != null) {
                oc.m2519Q(this.f738a, uri, str2);
                return;
            }
            oc.m2521S(this.f738a, mo809a(), string3 + mo808L(), string2, string, str, str2);
            return;
        }
        if (i == R.string.context_menu_save_image) {
            Toast.makeText(this.f738a, R.string.toast_image_had_saved_to_pictures, 1).show();
            return;
        }
        if (i == R.string.context_menu_recognize_qrcode) {
            if (!oe.m2550g().m2552b("com.x.addon.qrscan") && !oe.m2550g().m2552b("com.x.addon.qrscan.play")) {
                this.f738a.W0();
                return;
            }
            Intent intent = new Intent("com.x.addon.qrscan.FROM_FILE");
            intent.addCategory("x.category.addon");
            if (Build.VERSION.SDK_INT >= 24) {
                str = uri.toString();
            }
            intent.putExtra("image", str);
            try {
                this.f738a.startActivityForResult(intent, 70);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void C0() {
        Log.i("flash", "hide custom view");
        if (mo814h() && this.f801v != null) {
            V0(false);
            FrameLayout frameLayout = (FrameLayout) this.f738a.getWindow().getDecorView();
            if (frameLayout != null) {
                try {
                    frameLayout.removeView(this.f803x);
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
            }
            this.f803x.removeAllViews();
            this.f803x = null;
            this.f801v = null;
            try {
                this.f805z.onCustomViewHidden();
            } catch (NullPointerException e2) {
                e2.printStackTrace();
            }
            this.f738a.setRequestedOrientation(this.f796q);
            rd.m2851M().Q0(this.f797r);
            this.f738a.f540g = false;
        }
    }

    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
        String m2537n;
        BrowserActivity browserActivity;
        StringBuilder sb;
        String str;
        Toast makeText;
        BrowserActivity m806J;
        int i;
        Message message;
        Handler handlerC0204j;
        kd contextMenu = this.f738a.v0().getContextMenu();
        String m1887o = contextMenu.m1887o("src");
        String m1887o2 = contextMenu.m1887o("url");
        String m1887o3 = contextMenu.m1887o("title");
        String m1887o4 = contextMenu.m1887o("id");
        String m1887o5 = contextMenu.m1887o("source");
        String m1887o6 = contextMenu.m1887o("type");
        String m2998o = sc.m2998o("path", mo810b());
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + m2998o;
        if (m2998o == null) {
            m2998o = "/";
        }
        int mo2502p = obVar.mo2502p();
        if (mo2502p == R.string.context_menu_open_new) {
            J0(true, 0);
        } else if (mo2502p == R.string.context_menu_open_with_fullscreen) {
            J0(true, 2);
        } else if (mo2502p == R.string.context_menu_open_by_incognito) {
            J0(true, 8);
        } else if (mo2502p == R.string.context_menu_open_in_bg) {
            J0(false, 0);
        } else {
            if (mo2502p == R.string.context_menu_copy_link) {
                message = new Message();
                handlerC0204j = new HandlerC0202h();
            } else if (mo2502p == R.string.context_menu_copy_image_link) {
                if (this.f795p.getType() == 8 || this.f795p.getType() == 5) {
                    Message message2 = new Message();
                    message2.setTarget(new HandlerC0203i());
                    this.f791l.requestImageRef(message2);
                } else {
                    oc.m2530g(this.f738a, m1887o);
                }
            } else if (mo2502p == R.string.context_menu_copy_text) {
                message = new Message();
                handlerC0204j = new HandlerC0204j();
            } else if (mo2502p == R.string.context_menu_offline_reading) {
                I0();
            } else if (mo2502p == R.string.context_menu_share_image || mo2502p == R.string.context_menu_recognize_qrcode || mo2502p == R.string.context_menu_save_image) {
                A0(m1887o, mo2502p);
            } else if (mo2502p == R.string.context_menu_image_mode) {
                wd.m3379k().m3397u();
            } else {
                if (mo2502p == R.string.context_menu_mark_ad) {
                    if (TextUtils.isEmpty(this.f800u) || !id.d0().t0(this.f800u)) {
                        this.f738a.O0(0);
                    } else {
                        m806J = this.f738a;
                        i = R.string.toast_current_page_not_support_ad_mark;
                        makeText = Toast.makeText(m806J, i, 0);
                    }
                } else if (mo2502p == R.string.context_menu_select_text) {
                    U0();
                } else if (mo2502p == R.string.pop_menu_open_in_bg) {
                    this.f738a.i1(m1887o2, false, this.f745h);
                    m806J = m806J();
                    i = R.string.toast_open_in_bg;
                    makeText = Toast.makeText(m806J, i, 0);
                } else {
                    if (mo2502p == R.string.pop_menu_copy_url) {
                        oc.m2530g(this.f738a, m1887o2);
                    } else if (mo2502p == R.string.page_info_view) {
                        this.f738a.z1();
                    } else if (mo2502p == R.string.inspect_element) {
                        this.f738a.a1();
                    } else if (mo2502p == R.string.pop_menu_dl_remove) {
                        pd.m2624s().m2632H(m1887o4);
                    } else if (mo2502p == R.string.pop_menu_dl_copy_url) {
                        pd.C0531l m2650p = pd.m2624s().m2650p(m1887o4);
                        if (m2650p != null) {
                            oc.m2530g(this.f738a, m2650p.f2605c);
                        }
                    } else if (mo2502p == R.string.pop_menu_add_to_qa) {
                        if (m1887o6 != null && m1887o6.equals("0")) {
                            this.f738a.m673s(m1887o3, m1887o2, 0);
                        } else if (m1887o6 != null && m1887o6.equals("1")) {
                            this.f738a.m673s(m1887o3, "x:bookmark?path=" + m1887o2, 0);
                        }
                    } else if (mo2502p == R.string.pop_menu_add_bookmark) {
                        new wf(this.f738a).m3417n(m1887o3, m1887o2);
                    } else if (mo2502p == R.string.pop_menu_delete_bm) {
                        if (m1887o5.equals("history")) {
                            this.f738a.n1(m1887o2, m1887o4);
                        } else {
                            this.f738a.m654N(m1887o2);
                        }
                    } else if (mo2502p == R.string.pop_menu_cut_bm) {
                        this.f738a.m666Z("native_call_set_cut_sate(\"" + m1887o4 + "\",true)");
                        f781M.add(m1887o2);
                    } else if (mo2502p == R.string.pop_menu_paste_bm) {
                        if (f781M.size() > 0) {
                            for (int i2 = 0; i2 < f781M.size(); i2++) {
                                if (!f781M.get(i2).equals(m1887o2)) {
                                    if (m1887o6 == null || !m1887o6.equals("1")) {
                                        this.f738a.T0(0, f781M.get(i2), m2998o);
                                    } else {
                                        this.f738a.T0(1, f781M.get(i2), m1887o2);
                                    }
                                }
                            }
                            Toast.makeText(this.f738a, String.format(this.f738a.getString(R.string.toast_total_bm_moved), f781M.size() + ""), 0).show();
                            f781M.clear();
                        }
                    } else if (mo2502p == R.string.pop_menu_edit_bm) {
                        new wf(this.f738a).m3416m(m1887o2);
                    } else {
                        if (mo2502p == R.string.pop_menu_set_top) {
                            uh.s0().m3210K(m1887o2, 2);
                        } else if (mo2502p == R.string.pop_menu_cancel_top) {
                            uh.s0().m3221V(m1887o2, 2);
                        } else {
                            if (mo2502p == R.string.pop_menu_as_private_dir) {
                                m2537n = oc.m2537n(m1887o2);
                                browserActivity = this.f738a;
                                sb = new StringBuilder();
                                str = "nav_call_add_item_flag('";
                            } else if (mo2502p == R.string.pop_menu_cancel_private_dir) {
                                m2537n = oc.m2537n(m1887o2);
                                browserActivity = this.f738a;
                                sb = new StringBuilder();
                                str = "nav_call_clean_item_flag('";
                            } else if (mo2502p == R.string.pop_menu_new_bm) {
                                wf wfVar = new wf(this.f738a);
                                wfVar.m3414k(m2998o);
                                wfVar.m3415l(0);
                            } else if (mo2502p == R.string.pop_menu_new_bm_dir) {
                                wf wfVar2 = new wf(this.f738a);
                                wfVar2.m3414k(m2998o);
                                wfVar2.m3415l(1);
                            } else if (mo2502p == R.string.pop_menu_mult_sel_bm) {
                                this.f738a.m665Y();
                            } else if (mo2502p == R.string.pop_menu_adjustment_order) {
                                this.f738a.m658R();
                            } else if (mo2502p == R.string.pop_menu_delete_file) {
                                ud.m3191e().m3194c(m1887o2);
                            } else if (mo2502p == R.string.pop_menu_new_file_dir) {
                                ud.m3191e().m3198h(m2998o);
                            } else if (mo2502p == R.string.pop_menu_rename_file) {
                                ud.m3191e().m3203m(m1887o2);
                            } else if (mo2502p == R.string.pop_menu_copy_file) {
                                ud.m3191e().m3192a(m1887o2);
                            } else if (mo2502p == R.string.pop_menu_cut_file) {
                                ud.m3191e().m3193b(m1887o2);
                            } else if (mo2502p == R.string.pop_menu_paste_file) {
                                if (m1887o6 == null || !m1887o6.equals("1")) {
                                    ud.m3191e().m3202l(str2, 0);
                                } else {
                                    ud.m3191e().m3202l(m1887o2, 1);
                                }
                            } else if (mo2502p == R.string.pop_menu_share_file) {
                                oc.m2517O(this.f738a, m1887o2);
                            } else {
                                String str3 = (String) obVar.mo2497k();
                                if (str3.equals("user-script-callback")) {
                                    ch.m419X().m469y(mo2502p);
                                } else {
                                    ch.m419X().m428E(str3);
                                }
                            }
                            sb.append(str);
                            sb.append(m2537n);
                            sb.append("',");
                            sb.append(4);
                            sb.append(")");
                            browserActivity.m666Z(sb.toString());
                        }
                        mo813g();
                    }
                    makeText = Toast.makeText(this.f738a, R.string.toast_copy_to_clip_board, 0);
                }
                makeText.show();
            }
            message.setTarget(handlerC0204j);
            this.f791l.requestFocusNodeHref(message);
        }
        CharSequence mo2487a = obVar.mo2487a();
        if (TextUtils.isEmpty(mo2487a)) {
            return;
        }
        hb.m1460g().mo1463c("menu_item_click", "menu_item_title", mo2487a.toString());
    }

    @TargetApi(23)
    public final void D0() {
        WebView m3812z = zh.m3761K().m3812z();
        this.f791l = m3812z;
        m3812z.setWebViewClient(this.f788G);
        this.f791l.setWebChromeClient(this.f787F);
        this.f791l.setTag(this);
        this.f791l.setLongClickable(true);
        this.f791l.setOnLongClickListener(new ViewOnLongClickListenerC0207m());
        this.f791l.setDownloadListener(new C0208n());
    }

    public final boolean E0(String str) {
        return f779K && (str.indexOf("baidu.com") > 0 || str.indexOf("sogou.com") > 0);
    }

    public final void F0(String str) {
        this.f738a.r0().post(new RunnableC0211q(this, str));
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: G */
    public boolean mo803G() {
        WebView webView = this.f791l;
        if (webView == null) {
            return true;
        }
        ((ne) webView).f2354j = false;
        return false;
    }

    public final void G0() {
        this.f791l.setDrawingCacheEnabled(true);
        Bitmap drawingCache = this.f791l.getDrawingCache();
        if (drawingCache != null) {
            int pixel = drawingCache.getPixel(10, 10);
            this.f790k = pixel;
            if (mo814h()) {
                zh.m3761K().b0(pixel);
            }
        }
        this.f738a.r0().postDelayed(new RunnableC0210p(), 5000L);
    }

    public void H0(boolean z) {
        WebView webView = this.f791l;
        if (webView instanceof ne) {
            ((ne) webView).m2353i(z);
            this.f785D = z;
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController
    /* renamed from: I */
    public void mo805I(String str) {
        s0();
        if (mo814h()) {
            this.f738a.k0().m696F(str);
        }
        this.f738a.f558y = str;
        Z0(str);
        td.m3094s().m3120n(this.f791l, str, true);
        this.f789j = 0;
        this.f738a.f539f = 0;
        this.f741d = str;
        if (str.indexOf("baidu.com") > 0) {
            if (rd.m2851M().n0(str)) {
                str = str.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2824Y);
            }
            str = rd.m2851M().H0(str, "baidu_old_qa_feecode", "baidu_new_qa_feecode");
        }
        if (str.indexOf("sogou.com") > 0) {
            if (rd.m2851M().o0(str)) {
                str = str.replaceAll("sogou-mobb-[a-z0-9]{1,20}", rd.m2851M().b0);
            }
            str = rd.m2851M().H0(str, "sogou_old_qa_feecode", "sogou_new_qa_feecode");
        }
        HashMap hashMap = new HashMap(2);
        hashMap.put("X-Requested-With", "XBrowser");
        String str2 = this.f743f;
        if (str2 != null) {
            hashMap.put("Referer", str2);
        }
        if (rd.m2851M().k0) {
            hashMap.put("DNT", "1");
        }
        if (E0(str)) {
            str = K0(str);
        }
        a1(str);
        F0(str);
        this.f791l.loadUrl(str, hashMap);
        this.f793n = true;
        this.f798s = false;
    }

    public final void I0() {
        this.f791l.requestFocusNodeHref(new HandlerC0200f().obtainMessage());
    }

    public final void J0(boolean z, int i) {
        WebView.HitTestResult hitTestResult = this.f795p;
        if (hitTestResult != null) {
            if (hitTestResult.getType() == 8) {
                this.f791l.requestFocusNodeHref(new HandlerC0198d(z, i).obtainMessage());
            } else {
                this.f738a.i1(this.f795p.getExtra(), z, i);
            }
        }
    }

    public final String K0(String str) {
        String replaceAll = str.replaceAll("from=[a-z0-9_]{1,20}", "");
        hb.m1460g().mo1465e("block_fake_search");
        return replaceAll;
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController
    /* renamed from: L */
    public String mo808L() {
        String originalUrl = this.f791l.getOriginalUrl();
        return originalUrl == null ? this.f741d : originalUrl;
    }

    public void L0(Intent intent, int i, int i2) {
        if (i2 == 16) {
            Uri data = (intent == null || i != -1) ? null : intent.getData();
            ValueCallback<Uri> valueCallback = this.f783B;
            if (valueCallback != null && data != null) {
                valueCallback.onReceiveValue(data);
            }
            this.f783B = null;
        }
    }

    public void M0(Intent intent, int i, int i2) {
        Uri[] uriArr;
        if (i2 != 16 || intent == null || this.f784C == null) {
            ValueCallback<Uri[]> valueCallback = this.f784C;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[0]);
                return;
            }
            return;
        }
        String dataString = intent.getDataString();
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            uriArr = new Uri[clipData.getItemCount()];
            for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                uriArr[i3] = clipData.getItemAt(i3).getUri();
            }
        } else {
            uriArr = null;
        }
        if (dataString != null) {
            uriArr = new Uri[]{Uri.parse(dataString)};
        }
        this.f784C.onReceiveValue(uriArr);
        this.f784C = null;
    }

    public void N0() {
        String url = this.f791l.getUrl();
        if (url != null) {
            m807K().mo719f(this, 100, mo814h());
            m807K().mo722j(this, url);
            if (mo814h()) {
                W0(url);
            }
        }
        if (this.f745h == 0) {
            ch.m419X().g0(url, 1);
        }
        X0();
        p0(url);
    }

    public void O0() {
        WebView webView = this.f791l;
        if (webView != null) {
            webView.setVisibility(0);
        }
    }

    public final String P0(kd kdVar) {
        String str = "img";
        ne neVar = (ne) this.f791l;
        if (neVar.getHitTestData() == null) {
            return "unknown";
        }
        try {
            JSONObject jSONObject = new JSONObject(neVar.getHitTestData());
            String string = jSONObject.getString("tagType");
            if (string == null) {
                return "unknown";
            }
            if (string.toLowerCase().equals("img")) {
                String string2 = jSONObject.getString("src");
                if (string2 != null) {
                    kdVar.m1894y("src", string2);
                } else {
                    str = "unknown";
                }
                return str;
            }
            if (!string.toLowerCase().equals("li")) {
                return "unknown";
            }
            String string3 = jSONObject.getString("li_id");
            String string4 = jSONObject.getString("data_title");
            String string5 = jSONObject.getString("data_url");
            String string6 = jSONObject.getString("data_type");
            int m3088d = tc.m3088d(jSONObject, "data_status", 0);
            if ((TextUtils.isEmpty(string5) || string5.equals("null")) && TextUtils.isEmpty(string3)) {
                return "unknown";
            }
            kdVar.m1894y("id", string3);
            kdVar.m1894y("url", string5);
            kdVar.m1894y("title", string4);
            kdVar.m1894y("type", string6);
            kdVar.m1894y("status", m3088d + "");
            return string;
        } catch (JSONException e) {
            e.printStackTrace();
            return "unknown";
        }
    }

    public void Q0(kb kbVar) {
        if (this.f786E == null) {
            this.f786E = new u0<>();
        }
        for (Integer num : this.f786E.keySet()) {
            kbVar.mo1880g(this.f786E.get(num), null, num.intValue(), Integer.MAX_VALUE, "user-script-callback");
        }
    }

    public void R0(String str) {
        if (this.f786E == null) {
            this.f786E = new u0<>();
        }
        this.f786E.put(Integer.valueOf(str.hashCode()), str);
    }

    public final void S0() {
        this.f800u = "";
        this.f782A = false;
        this.f789j = 1;
        m804H();
        this.f798s = false;
        this.f746i = 0;
        ch.m419X().q0();
        this.f738a.f539f = 0;
    }

    public final void T0() {
        if (this.f794o || TextUtils.isEmpty(this.f799t)) {
            return;
        }
        try {
            try {
                File file = new File(this.f738a.getFilesDir(), "webstack-" + this.f799t);
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    Parcel obtain = Parcel.obtain();
                    int length = (int) file.length();
                    byte[] bArr = new byte[length];
                    fileInputStream.read(bArr);
                    obtain.unmarshall(bArr, 0, length);
                    obtain.setDataPosition(0);
                    Bundle bundle = new Bundle();
                    bundle.readFromParcel(obtain);
                    obtain.recycle();
                    this.f791l.restoreState(bundle);
                    fileInputStream.close();
                } else if (!this.f793n && !TextUtils.isEmpty(this.f741d)) {
                    Log.i("web-state", ">>>>> restore from url >>>>>>>>>");
                    if (this.f741d.startsWith("file:///")) {
                        this.f791l.loadUrl(this.f741d);
                    } else {
                        mo802F(this.f741d);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f794o = true;
        }
    }

    public final void U0() {
        this.f785D = true;
        ((ne) this.f791l).m2358n();
    }

    public final void V0(boolean z) {
        int i;
        FrameLayout frameLayout;
        View view;
        Window window = this.f738a.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
        } catch (Exception e) {
            e.printStackTrace();
            Log.i("flash", "error occured : " + e.getMessage());
        }
        if (z) {
            attributes.flags |= 1024;
            i = 1;
            if (this.f801v != null) {
                view = this.f801v;
                view.setSystemUiVisibility(i);
                window.setAttributes(attributes);
                Log.i("flash", "window attributes setted");
            }
            frameLayout = this.f802w;
            frameLayout.setSystemUiVisibility(i);
            window.setAttributes(attributes);
            Log.i("flash", "window attributes setted");
        }
        attributes.flags &= -1025;
        i = 0;
        if (this.f801v != null) {
            view = this.f801v;
            view.setSystemUiVisibility(i);
            window.setAttributes(attributes);
            Log.i("flash", "window attributes setted");
        }
        frameLayout = this.f802w;
        frameLayout.setSystemUiVisibility(i);
        window.setAttributes(attributes);
        Log.i("flash", "window attributes setted");
    }

    public final void W0(String str) {
        if (this.f782A || !zh.m3761K().m3764A().mo1509n()) {
            return;
        }
        if (str.indexOf("android_asset") > 0 || str.indexOf("app_users/") > 0 || str.startsWith("file:///")) {
            zh.m3761K().b0(-526345);
        } else {
            G0();
            if (Build.VERSION.SDK_INT >= 21) {
                int i = this.f745h;
            }
        }
        this.f782A = true;
    }

    public void X0() {
        if (mo812f() || rd.m2851M().f2815P) {
            return;
        }
        this.f738a.r0().postDelayed(new RunnableC0209o(), 2000L);
    }

    public void Y0(String str) {
        u0<Integer, String> u0Var = this.f786E;
        if (u0Var != null) {
            u0Var.remove(Integer.valueOf(str.hashCode()));
        }
    }

    public void Z0(String str) {
        Uri parse;
        if (TextUtils.isEmpty(str) || !str.startsWith("http") || (parse = Uri.parse(str)) == null) {
            return;
        }
        this.f800u = parse.getHost();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0157  */
    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo809a() {
        String title;
        Resources resources;
        int i;
        String mo810b = mo810b();
        if (TextUtils.isEmpty(mo810b)) {
            mo810b = "";
        }
        if (mo810b.equals("x:history")) {
            resources = this.f738a.getResources();
            i = R.string.web_str_title_history;
        } else {
            if (!mo810b.startsWith("x:bookmark")) {
                if (mo810b.startsWith("x:bm")) {
                    String m2998o = sc.m2998o("path", mo810b());
                    if (m2998o != null && !m2998o.equals("/")) {
                        title = m2998o.substring(m2998o.lastIndexOf(47) + 1);
                    }
                } else {
                    if (!mo810b.equals("x:settings")) {
                        if (mo810b.equals("x:history")) {
                            resources = this.f738a.getResources();
                            i = R.string.web_str_title_download;
                        } else if (mo810b.equals("x:add-qa")) {
                            resources = this.f738a.getResources();
                            i = R.string.web_str_title_add_quick_access;
                        } else if (!mo810b.equals("x:settings")) {
                            if (mo810b.startsWith("x:sd")) {
                                String m2998o2 = sc.m2998o("path", mo810b());
                                if (!TextUtils.isEmpty(m2998o2) && !m2998o2.equals("/")) {
                                    return m2998o2.replace("//", "/sdcard/");
                                }
                                resources = this.f738a.getResources();
                                i = R.string.web_str_title_sd;
                            } else if (mo810b.equals("x:as")) {
                                resources = this.f738a.getResources();
                                i = R.string.web_str_title_adv_setting;
                            } else if (mo810b.equals("x:adb")) {
                                resources = this.f738a.getResources();
                                i = R.string.web_str_setting_adb;
                            } else if (mo810b.equals("x:dl")) {
                                resources = this.f738a.getResources();
                                i = R.string.web_str_title_dl;
                            } else if (mo810b().startsWith("x:site")) {
                                resources = this.f738a.getResources();
                                i = R.string.pop_menu_site_conf;
                            } else if (mo810b.startsWith("x:block-rule")) {
                                resources = this.f738a.getResources();
                                i = R.string.web_str_custom_rule;
                            } else {
                                title = this.f791l.getTitle();
                            }
                        }
                    }
                    title = this.f738a.getResources().getString(R.string.web_str_title_setting);
                }
                if (TextUtils.isEmpty(title)) {
                    title = !TextUtils.isEmpty(this.f742e) ? this.f742e : this.f741d;
                }
                return title == null ? "" : title.replaceAll("[<>]", "");
            }
            title = this.f738a.getResources().getString(R.string.web_str_title_bookmark);
            if (TextUtils.isEmpty(title)) {
            }
            if (title == null) {
            }
        }
        title = resources.getString(i);
        if (TextUtils.isEmpty(title)) {
        }
        if (title == null) {
        }
    }

    public final void a1(String str) {
        int i = this.f745h;
        if (i == 0 || i == 8) {
            String m2998o = sc.m2998o("_xbpm_", str);
            if (!TextUtils.isEmpty(m2998o)) {
                if (m2998o.equals("app")) {
                    this.f745h = 1;
                } else if (m2998o.equals("game_l")) {
                    this.f745h = 4;
                } else if (m2998o.equals("game_p")) {
                    this.f745h = 2;
                } else if (m2998o.equals("game_auto")) {
                    this.f745h = 128;
                } else if (m2998o.equals("video_l")) {
                    this.f745h = 256;
                }
            }
        }
        int i2 = this.f745h;
        if (i2 == 16 || i2 == 4 || i2 == 256 || i2 == 2 || i2 == 64 || i2 == 1 || i2 == 128) {
            this.f738a.m659S(this.f745h);
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld, p000.mb
    /* renamed from: b */
    public String mo810b() {
        String str;
        if (this.f791l != null) {
            str = super.mo810b();
            if (str == null || str.equals(mo808L())) {
                str = this.f791l.getUrl();
            }
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || str.indexOf("baidu.com") <= 0 || str.indexOf("from=") <= 0) {
            return str == null ? this.f741d : str;
        }
        return str.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2825Z);
    }

    @Override // p000.nb
    /* renamed from: d */
    public View mo840d() {
        WebView webView;
        String str;
        int parseColor;
        if (rd.m2851M().f2841p || this.f745h == 256) {
            webView = this.f791l;
            str = "#000000";
        } else {
            if (rd.m2851M().k0()) {
                webView = this.f791l;
                parseColor = rd.m2851M().D0;
                webView.setBackgroundColor(parseColor);
                return this.f791l;
            }
            webView = this.f791l;
            str = "#ffffff";
        }
        parseColor = Color.parseColor(str);
        webView.setBackgroundColor(parseColor);
        return this.f791l;
    }

    @Override // p000.mb
    /* renamed from: e */
    public boolean mo841e(String str, SharedPreferences sharedPreferences) {
        Log.i("web-state", "restore tab id:" + str);
        this.f799t = str;
        String string = sharedPreferences.getString(str + ".last_url", "");
        this.f741d = string;
        if (string.indexOf("xbext.com") > 0 && this.f741d.indexOf("open=true") > 0) {
            return false;
        }
        this.f742e = sharedPreferences.getString(str + ".last_title", "");
        TextUtils.isEmpty(this.f741d);
        return true;
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: f */
    public boolean mo812f() {
        return this.f791l.canGoForward();
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    /* renamed from: g */
    public void mo813g() {
        if (this.f791l.getUrl() == null) {
            this.f791l.loadUrl(this.f741d);
        } else {
            td m3094s = td.m3094s();
            WebView webView = this.f791l;
            m3094s.m3119m(webView, webView.getUrl());
            WebView webView2 = this.f791l;
            ((ne) webView2).f2366v = false;
            webView2.reload();
        }
        zd.m3742o().m3744j();
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: j */
    public void mo815j() {
        super.mo815j();
        if (TextUtils.isEmpty(this.f800u) || !td.m3094s().m3109c(this.f800u)) {
            this.f791l.onPause();
            this.f791l.pauseTimers();
        }
        if (this.f801v != null) {
            C0();
        }
        int i = this.f745h;
    }

    @Override // p000.ld
    /* renamed from: m */
    public void mo842m() {
        WebView webView;
        String str = "javascript:disableOuterCSS();";
        if (zh.m3761K().m3764A().mo97p().equals("night") || zh.m3761K().m3764A().mo97p().equals("good_for_eye")) {
            this.f791l.loadUrl("javascript:disableOuterCSS();");
            webView = this.f791l;
            str = "javascript:applyOuterCSS();";
        } else {
            webView = this.f791l;
        }
        webView.loadUrl(str);
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: n */
    public void mo818n() {
        this.f791l.setNetworkAvailable(true);
        T0();
        this.f791l.resumeTimers();
        this.f791l.onResume();
        m807K().mo737a(this, mo809a(), false);
        vh m732z = this.f738a.k0().m732z();
        if (!this.f738a.f538e) {
            String mo809a = mo809a();
            String mo810b = mo810b();
            if (!TextUtils.isEmpty(mo809a) && !TextUtils.isEmpty(mo810b)) {
                m732z.m3340Z(mo809a);
                m732z.m3339Y(mo810b);
            }
        }
        m732z.m3338X(mo826y(0));
        this.f738a.f538e = false;
        if (!TextUtils.isEmpty(this.f800u)) {
            ch.m419X().m427D(this.f800u);
        }
        this.f738a.r0().postDelayed(new RunnableC0212r(), 200L);
        int i = this.f745h;
        if (i == 16 || i == 64 || i == 4 || i == 256 || i == 2 || i == 1) {
            this.f738a.m659S(this.f745h);
        } else {
            this.f738a.m675u();
        }
        ValueCallback<Uri[]> valueCallback = this.f784C;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(new Uri[0]);
            this.f784C = null;
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    /* renamed from: o */
    public boolean mo819o(String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase();
            if (str.equals("x:home")) {
                return false;
            }
            if (str.startsWith("x:") || lowerCase.startsWith("http") || lowerCase.startsWith("file") || lowerCase.startsWith("javascript:")) {
                return true;
            }
        }
        return false;
    }

    public final void o0(kd kdVar) {
        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.page_info_view), R.string.page_info_view);
        xd.m3515i().m3518c(kdVar, this.f738a.getResources().getString(R.string.inspect_element), R.string.inspect_element);
        ch.m419X().b0(kdVar, "ep.menu.context");
        if (kdVar.mo1889r() == 0) {
            Log.v("showContext", "no menu for this item ......");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.f801v != null) {
            if (this.f745h == 256) {
                this.f738a.m666Z("native_call_exit_fullscreen()");
                return true;
            }
            C0();
            return true;
        }
        BrowserActivity browserActivity = this.f738a;
        if (browserActivity.f539f == 3 && i == 4) {
            browserActivity.m679y();
            return true;
        }
        BrowserActivity browserActivity2 = this.f738a;
        if (browserActivity2.f539f == 2 && i == 4) {
            browserActivity2.a0();
            return true;
        }
        BrowserActivity browserActivity3 = this.f738a;
        if (browserActivity3.f539f == 1 && i == 4) {
            browserActivity3.c0();
            return true;
        }
        if (this.f738a.H0() && i == 4) {
            this.f738a.e0();
            return true;
        }
        if (!dd.m965b().m967c()) {
            return super.onKeyDown(i, keyEvent);
        }
        dd.m965b().m966a();
        return true;
    }

    @Override // p000.mb
    /* renamed from: p */
    public void mo843p(String str, SharedPreferences.Editor editor) {
        String title;
        StringBuilder sb;
        String mo810b = mo810b();
        if (TextUtils.isEmpty(mo810b)) {
            return;
        }
        String string = rd.m2851M().m2881V().getString(str + ".last_url", "");
        try {
            File file = new File(this.f738a.getFilesDir(), "webstack-" + str);
            if (!file.exists() || (mo810b.startsWith("http") && !mo810b.equals(string))) {
                Log.i("web-state", "do  keep current tab webstack-" + str);
                Bundle bundle = new Bundle();
                WebBackForwardList saveState = this.f791l.saveState(bundle);
                if (saveState != null && saveState.getSize() > 0) {
                    Parcel obtain = Parcel.obtain();
                    obtain.setDataPosition(0);
                    bundle.writeToParcel(obtain, 0);
                    byte[] marshall = obtain.marshall();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(marshall);
                    fileOutputStream.close();
                    obtain.recycle();
                }
            }
            editor.putString(str + ".last_url", mo810b);
            title = this.f791l.getTitle();
            if (TextUtils.isEmpty(title)) {
                title = this.f742e;
            }
            sb = new StringBuilder();
        } catch (Exception unused) {
            editor.putString(str + ".last_url", mo810b);
            title = this.f791l.getTitle();
            if (TextUtils.isEmpty(title)) {
                title = this.f742e;
            }
            sb = new StringBuilder();
        } catch (Throwable th) {
            editor.putString(str + ".last_url", mo810b);
            String title2 = this.f791l.getTitle();
            if (TextUtils.isEmpty(title2)) {
                title2 = this.f742e;
            }
            editor.putString(str + ".last_title", title2);
            throw th;
        }
        sb.append(str);
        sb.append(".last_title");
        editor.putString(sb.toString(), title);
    }

    public void p0(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            if (rd.m2851M().f2843r) {
                if (str.indexOf("file:///android_asset") < 0 && !this.f738a.H0()) {
                    this.f738a.m666Z("applyToDesktopMode(true)");
                }
            } else {
                if (!TextUtils.isEmpty(this.f800u) && td.m3094s().m3106L(this.f800u)) {
                    Log.i("domain-set", ">>>>applyDestopMode");
                    z = true;
                    this.f738a.m666Z("applyToDesktopMode(true)");
                    if (rd.m2851M().f2813N || rd.m2851M().f2843r || z) {
                        return;
                    }
                    this.f738a.m666Z("document.querySelector('meta[name=viewport]').setAttribute('content','width=device-width,initial-scale=1.0,maximum-scale=3.0,user-scalable=1');");
                    return;
                }
                if (!TextUtils.isEmpty(this.f800u) && td.m3094s().m3095A(this.f800u)) {
                    this.f738a.m666Z("document.execCommand = () => {};navigator.navigator.clipboard.write = () => {};navigator.clipboard.writeText = () => {};");
                }
            }
        }
        z = false;
        if (rd.m2851M().f2813N) {
        }
    }

    public final boolean q0() {
        WebView webView = this.f791l;
        return (webView instanceof ne ? ((ne) webView).f2353i : false) && this.f791l.getUrl() != null && this.f791l.getUrl().indexOf("file://") < 0;
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: r */
    public boolean mo820r() {
        return this.f791l.canGoBack();
    }

    public void r0(int i) {
        this.f789j = i;
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    /* renamed from: s */
    public void mo821s() {
        this.f791l.stopLoading();
    }

    public final void s0() {
        if (ae.m66m().m77n()) {
            ae.m66m().m76l();
        }
    }

    public final void t0() {
        ViewGroup viewGroup = (ViewGroup) this.f738a.getLayoutInflater().inflate(R.layout.browser_subwindow, (ViewGroup) null);
        this.f804y = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.inner_container);
        WebView m3812z = zh.m3761K().m3812z();
        this.f792m = m3812z;
        m3812z.setWebViewClient(this.f788G);
        this.f792m.setWebChromeClient(this.f787F);
        this.f792m.setTag(this);
        this.f792m.setLongClickable(true);
        this.f792m.setDownloadListener(new C0213s());
        viewGroup2.addView(this.f792m, new ViewGroup.LayoutParams(-1, -1));
        ((ImageView) this.f804y.findViewById(R.id.subwindow_close)).setOnClickListener(new ViewOnClickListenerC0196b());
        this.f738a.s0().addView(this.f804y, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: u */
    public void mo823u() {
        Log.i("webview_controller", "call webview controller destroy .......");
        super.mo823u();
        rd.m2851M().V0(this.f791l.getSettings());
        v0();
        this.f791l.destroy();
        this.f741d = null;
        u0();
    }

    public final void u0() {
        if (TextUtils.isEmpty(this.f799t)) {
            return;
        }
        Log.i("web-state", "delete tab id:" + this.f799t);
        new File(this.f738a.getFilesDir(), "webstack-" + this.f799t).delete();
    }

    public void v0() {
        if (this.f792m != null) {
            if (this.f804y != null) {
                this.f738a.s0().removeView(this.f804y);
                this.f804y = null;
            }
            this.f792m.destroy();
            this.f792m = null;
        }
        WebView webView = this.f791l;
        if (webView != null) {
            webView.requestFocus();
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: w */
    public void mo824w() {
        s0();
        this.f791l.goForward();
        m804H();
        this.f800u = null;
    }

    public final void w0(String str, int i) {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath();
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            absolutePath = nc.m2298A().m2319d();
        }
        xb.m3499l().m3502g(absolutePath, this.f791l.getUrl(), this.f791l.getSettings().getUserAgentString(), str, null, new C0199e(str, i));
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: x */
    public boolean mo825x() {
        WebView webView = this.f791l;
        if (webView != null) {
            return ((ne) webView).f2354j;
        }
        return false;
    }

    public void x0(int i) {
        u0<Integer, String> u0Var = this.f786E;
        if (u0Var != null) {
            String str = u0Var.get(Integer.valueOf(i));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f738a.m666Z("nav_call_exec_menu_cmd('" + str + "')");
        }
    }

    public String y0() {
        return this.f800u;
    }

    public WebView z0() {
        return this.f791l;
    }
}

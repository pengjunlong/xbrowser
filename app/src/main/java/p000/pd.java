package p000;

import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.C0739z;
import p000.nk;

/* loaded from: classes.dex */
public class pd {

    /* renamed from: g */
    public static Pattern f2568g = Pattern.compile("([^/\\\\]+)_([0-9]{1,3})(\\.\\w{1,5})?$");

    /* renamed from: h */
    public static pd f2569h = null;

    /* renamed from: a */
    public BrowserActivity f2570a = null;

    /* renamed from: b */
    public HashMap<String, C0531l> f2571b = new HashMap<>(3);

    /* renamed from: c */
    public ArrayList<C0533n> f2572c = new ArrayList<>(3);

    /* renamed from: d */
    public lk f2573d = null;

    /* renamed from: e */
    public NotificationManager f2574e = null;

    /* renamed from: f */
    public NotificationChannel f2575f = null;

    /* renamed from: pd$a */
    public class RunnableC0520a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f2576a;

        public RunnableC0520a(String str) {
            this.f2576a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            pd.this.f2570a.f1(this.f2576a);
        }
    }

    /* renamed from: pd$b */
    public class RunnableC0521b implements Runnable {
        public RunnableC0521b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(pd.this.f2570a, "open file error", 0).show();
        }
    }

    /* renamed from: pd$c */
    public class DialogC0522c extends nf {

        /* renamed from: e */
        public final /* synthetic */ C0531l f2579e;

        /* renamed from: f */
        public final /* synthetic */ C0533n f2580f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0522c(pd pdVar, Context context, C0531l c0531l, C0533n c0533n) {
            super(context);
            this.f2579e = c0531l;
            this.f2580f = c0533n;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
            this.f2579e.f2613k = 5;
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            C0533n c0533n = this.f2580f;
            C0531l c0531l = this.f2579e;
            c0533n.m2668e(c0531l.f2605c, c0531l.f2606d, c0531l.f2607e, c0531l.f2610h, c0531l.f2612j, c0531l.f2604b);
        }
    }

    /* renamed from: pd$d */
    public class RunnableC0523d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C0534o f2581a;

        /* renamed from: b */
        public final /* synthetic */ C0531l f2582b;

        /* renamed from: c */
        public final /* synthetic */ int f2583c;

        public RunnableC0523d(C0534o c0534o, C0531l c0531l, int i) {
            this.f2581a = c0534o;
            this.f2582b = c0531l;
            this.f2583c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2581a.m2673c(pd.this.m2644j(this.f2582b));
            pd.this.f2574e.notify(this.f2583c, this.f2581a.m2671a());
        }
    }

    /* renamed from: pd$e */
    public class C0524e implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0532m f2585a;

        /* renamed from: b */
        public final /* synthetic */ String f2586b;

        /* renamed from: c */
        public final /* synthetic */ tj f2587c;

        public C0524e(pd pdVar, InterfaceC0532m interfaceC0532m, String str, tj tjVar) {
            this.f2585a = interfaceC0532m;
            this.f2586b = str;
            this.f2587c = tjVar;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            if (pkVar.m2705n() == 200) {
                String m2707p = pkVar.m2707p("Content-Type");
                long mo1000N = pkVar.m2702k().mo1000N();
                String m2707p2 = pkVar.m2707p("Content-Disposition");
                byte[] bArr = new byte[32];
                pkVar.m2702k().m2824K().read(bArr);
                try {
                    String str = new String(bArr, "utf-8");
                    if (str.indexOf("#EXT") >= 0) {
                        m2707p = "application/x-mpegurl";
                    } else if (str.indexOf("mp4") >= 0) {
                        m2707p = "video/mp4";
                    }
                } catch (Exception unused) {
                }
                String str2 = m2707p;
                InterfaceC0532m interfaceC0532m = this.f2585a;
                if (interfaceC0532m != null) {
                    interfaceC0532m.mo736a(this.f2586b, str2, m2707p2, mo1000N);
                }
                this.f2587c.m3136d();
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: pd$f */
    public class C0525f implements MessageQueue.IdleHandler {
        public C0525f() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            pd.this.m2657x();
            pd.this.m2643i();
            return false;
        }
    }

    /* renamed from: pd$g */
    public class C0526g implements InterfaceC0532m {

        /* renamed from: a */
        public final /* synthetic */ String f2589a;

        /* renamed from: b */
        public final /* synthetic */ boolean f2590b;

        /* renamed from: c */
        public final /* synthetic */ String f2591c;

        /* renamed from: pd$g$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f2593a;

            /* renamed from: b */
            public final /* synthetic */ String f2594b;

            /* renamed from: c */
            public final /* synthetic */ String f2595c;

            /* renamed from: d */
            public final /* synthetic */ long f2596d;

            /* renamed from: pd$g$a$a, reason: collision with other inner class name */
            public class DialogC0793a extends qf {
                public DialogC0793a(BrowserActivity browserActivity) {
                    super(browserActivity);
                }

                @Override // p000.qf
                /* renamed from: d */
                public void mo733d() {
                }

                @Override // p000.qf
                /* renamed from: e */
                public void mo734e() {
                    ((ClipboardManager) pd.this.f2570a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("download_link", a.this.f2593a));
                    Toast.makeText(pd.this.f2570a, R.string.toast_copy_link_to_clipboard, 0).show();
                }

                @Override // p000.qf
                /* renamed from: f */
                public void mo735f() {
                    String obj = ((EditText) findViewById(R.id.file_name)).getText().toString();
                    a aVar = a.this;
                    C0526g c0526g = C0526g.this;
                    pd.this.m2636L(aVar.f2593a, null, null, obj, aVar.f2595c, aVar.f2596d, c0526g.f2591c);
                }
            }

            public a(String str, String str2, String str3, long j) {
                this.f2593a = str;
                this.f2594b = str2;
                this.f2595c = str3;
                this.f2596d = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserActivity browserActivity;
                int i;
                String m2879T = rd.m2851M().m2879T("bind_default_downloader", "");
                if (!TextUtils.isEmpty((m2879T.equals("com.x.browser.downloader") || m2879T.equals("com.android.providers.downloads") || oe.m2550g().m2561l(m2879T)) ? m2879T : "")) {
                    pd.m2624s().m2635K(this.f2593a, null, null, this.f2594b, this.f2595c, this.f2596d);
                    return;
                }
                C0526g c0526g = C0526g.this;
                if (!c0526g.f2590b) {
                    pd.this.m2636L(this.f2593a, null, null, this.f2594b, this.f2595c, this.f2596d, c0526g.f2591c);
                    return;
                }
                DialogC0793a dialogC0793a = new DialogC0793a(pd.this.f2570a);
                String string = pd.this.f2570a.getString(R.string.dlg_download_title);
                if (oc.m2508F(pd.this.f2570a)) {
                    browserActivity = pd.this.f2570a;
                    i = R.string.dlg_download_text;
                } else {
                    browserActivity = pd.this.f2570a;
                    i = R.string.dlg_download_text_no_wifi;
                }
                dialogC0793a.m2807g(string, browserActivity.getString(i), this.f2594b, oc.m2535l(this.f2596d));
            }
        }

        public C0526g(String str, boolean z, String str2) {
            this.f2589a = str;
            this.f2590b = z;
            this.f2591c = str2;
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            if (!TextUtils.isEmpty(this.f2589a)) {
                str3 = "filename=\"" + this.f2589a + "\"";
            }
            pd.this.f2570a.runOnUiThread(new a(str, sc.m3000q(str, str3, str2), str2, j));
        }
    }

    /* renamed from: pd$h */
    public class RunnableC0527h implements Runnable {
        public RunnableC0527h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(pd.this.f2570a, "Not invalid url", 0).show();
        }
    }

    /* renamed from: pd$i */
    public class RunnableC0528i implements Runnable {
        public RunnableC0528i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(pd.this.f2570a, R.string.toast_download_stared, 0).show();
        }
    }

    /* renamed from: pd$j */
    public class RunnableC0529j implements Runnable {
        public RunnableC0529j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(pd.this.f2570a, R.string.toast_download_stared, 0).show();
        }
    }

    /* renamed from: pd$k */
    public class DialogC0530k extends nf {

        /* renamed from: e */
        public final /* synthetic */ String f2602e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0530k(pd pdVar, Context context, String str) {
            super(context);
            this.f2602e = str;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            CheckBox checkBox = (CheckBox) findViewById(R.id.another_condition);
            pd.m2624s().m2633I(this.f2602e, checkBox != null && checkBox.isChecked());
        }
    }

    /* renamed from: pd$l */
    public class C0531l {

        /* renamed from: a */
        public long f2603a;

        /* renamed from: h */
        public long f2610h;

        /* renamed from: i */
        public long f2611i;

        /* renamed from: n */
        public long f2616n;

        /* renamed from: o */
        public long f2617o;

        /* renamed from: p */
        public long f2618p;

        /* renamed from: q */
        public long f2619q;

        /* renamed from: b */
        public String f2604b = null;

        /* renamed from: c */
        public String f2605c = null;

        /* renamed from: d */
        public String f2606d = null;

        /* renamed from: e */
        public String f2607e = null;

        /* renamed from: f */
        public String f2608f = null;

        /* renamed from: g */
        public Uri f2609g = null;

        /* renamed from: j */
        public long f2612j = 0;

        /* renamed from: k */
        public int f2613k = 0;

        /* renamed from: l */
        public int f2614l = 0;

        /* renamed from: m */
        public C0534o f2615m = null;

        public C0531l() {
        }

        /* renamed from: a */
        public long m2660a() {
            if (this.f2616n == 0) {
                this.f2616n = System.currentTimeMillis();
                this.f2617o = this.f2611i;
            }
            if (System.currentTimeMillis() - this.f2616n >= 1000) {
                long j = this.f2611i;
                long j2 = j - this.f2617o;
                this.f2618p = j2;
                if (j2 < 0) {
                    this.f2618p = j;
                }
                this.f2616n = System.currentTimeMillis();
                this.f2617o = this.f2611i;
            }
            return this.f2618p;
        }

        /* renamed from: b */
        public boolean m2661b() {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f2619q < 300) {
                return false;
            }
            this.f2619q = currentTimeMillis;
            return true;
        }

        /* renamed from: c */
        public C0534o m2662c() {
            if (this.f2615m == null) {
                this.f2615m = new C0534o(pd.this, this.f2603a + "");
            }
            return this.f2615m;
        }

        /* renamed from: d */
        public void m2663d() {
            this.f2609g = oc.m2533j(pd.this.f2570a, qc.m2784k(this.f2604b), this.f2608f, "");
        }
    }

    /* renamed from: pd$m */
    public interface InterfaceC0532m {
        /* renamed from: a */
        void mo736a(String str, String str2, String str3, long j);
    }

    /* renamed from: pd$n */
    public class C0533n {

        /* renamed from: a */
        public C0531l f2621a = null;

        /* renamed from: b */
        public tj f2622b = null;

        /* renamed from: pd$n$a */
        public class a implements uj {

            /* renamed from: a */
            public final /* synthetic */ File f2624a;

            /* renamed from: b */
            public final /* synthetic */ long f2625b;

            /* renamed from: pd$n$a$a, reason: collision with other inner class name */
            public class RunnableC0794a implements Runnable {
                public RunnableC0794a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C0533n.this.f2621a.m2660a() == 0) {
                        C0533n c0533n = C0533n.this;
                        C0531l c0531l = c0533n.f2621a;
                        c0531l.f2613k = 4;
                        pd.this.m2638N(c0531l);
                        C0533n c0533n2 = C0533n.this;
                        pd.this.m2639O(c0533n2.f2621a);
                    }
                    C0533n.this.f2621a = null;
                }
            }

            public a(File file, long j) {
                this.f2624a = file;
                this.f2625b = j;
            }

            @Override // p000.uj
            /* renamed from: a */
            public void mo475a(nk nkVar, IOException iOException) {
                iOException.printStackTrace();
                C0533n c0533n = C0533n.this;
                C0531l c0531l = c0533n.f2621a;
                if (c0531l != null) {
                    c0531l.f2613k = 4;
                    c0533n.f2621a = null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:33:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0063 A[Catch: IOException -> 0x0066, TRY_LEAVE, TryCatch #2 {IOException -> 0x0066, blocks: (B:50:0x005e, B:45:0x0063), top: B:49:0x005e }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // p000.uj
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void mo476b(pk pkVar) {
                Exception e;
                int i;
                C0531l c0531l;
                FileOutputStream fileOutputStream;
                InputStream m2824K = pkVar.m2702k().m2824K();
                boolean z = true;
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(this.f2624a, true);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        i = 0;
                        while (true) {
                            try {
                                int read = m2824K.read(bArr);
                                if (read == -1 || Thread.currentThread().isInterrupted()) {
                                    break;
                                }
                                i += read;
                                fileOutputStream.write(bArr, 0, read);
                                m2670d(i, pkVar.m2702k().mo1000N());
                            } catch (Exception e3) {
                                e = e3;
                                fileOutputStream2 = fileOutputStream;
                                e.printStackTrace();
                                if (m2824K != null) {
                                }
                                if (fileOutputStream2 != null) {
                                }
                                pkVar.m2702k().close();
                                c0531l = C0533n.this.f2621a;
                                if (c0531l != null) {
                                }
                            }
                        }
                        if (m2824K != null) {
                            try {
                                m2824K.close();
                            } catch (IOException unused) {
                            }
                        }
                        fileOutputStream.close();
                        pkVar.m2702k().close();
                        z = false;
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream2 = fileOutputStream;
                        i = 0;
                        e.printStackTrace();
                        if (m2824K != null) {
                            try {
                                m2824K.close();
                            } catch (IOException unused2) {
                                pkVar.m2702k().close();
                                c0531l = C0533n.this.f2621a;
                                if (c0531l != null) {
                                }
                            }
                        }
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        pkVar.m2702k().close();
                        c0531l = C0533n.this.f2621a;
                        if (c0531l != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    c0531l = C0533n.this.f2621a;
                    if (c0531l != null || c0531l.f2613k == 2 || z) {
                        return;
                    }
                    if (c0531l.f2612j == -1 || this.f2625b == 0) {
                        C0531l c0531l2 = C0533n.this.f2621a;
                        c0531l2.f2612j = c0531l2.f2610h + i;
                    }
                    m2669c();
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (m2824K != null) {
                        try {
                            m2824K.close();
                        } catch (IOException unused3) {
                            pkVar.m2702k().close();
                            throw th;
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    pkVar.m2702k().close();
                    throw th;
                }
            }

            /* renamed from: c */
            public void m2669c() {
                C0533n c0533n = C0533n.this;
                C0531l c0531l = c0533n.f2621a;
                if (c0531l.f2610h + c0531l.f2611i != c0531l.f2612j) {
                    pd.this.f2570a.r0().postDelayed(new RunnableC0794a(), 2000L);
                    return;
                }
                c0531l.f2613k = 3;
                qc.m2788o(pd.this.m2648n(C0533n.this.f2621a.f2603a + "", C0533n.this.f2621a.f2604b), C0533n.this.f2621a.f2604b);
                C0533n c0533n2 = C0533n.this;
                pd.this.m2625A(c0533n2.f2621a);
                pd.this.m2643i();
                C0533n c0533n3 = C0533n.this;
                pd.this.m2638N(c0533n3.f2621a);
                C0533n c0533n4 = C0533n.this;
                pd.this.m2639O(c0533n4.f2621a);
                if (rd.m2851M().f2845t && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                    C0533n c0533n5 = C0533n.this;
                    if (c0533n5.f2621a.f2609g != null) {
                        BrowserActivity browserActivity = pd.this.f2570a;
                        C0531l c0531l2 = C0533n.this.f2621a;
                        oc.m2528e(browserActivity, c0531l2.f2604b, c0531l2.f2609g);
                        qc.m2782i(C0533n.this.f2621a.f2604b);
                    }
                }
                C0533n.this.f2621a = null;
            }

            /* renamed from: d */
            public void m2670d(long j, long j2) {
                C0533n c0533n = C0533n.this;
                C0531l c0531l = c0533n.f2621a;
                if (c0531l.f2612j == -1 && c0531l.f2610h == 0) {
                    c0531l.f2612j = j2;
                    pd.this.m2638N(c0531l);
                }
                C0531l c0531l2 = C0533n.this.f2621a;
                c0531l2.f2613k = 1;
                c0531l2.f2611i = j;
                if (c0531l2.m2661b()) {
                    C0533n c0533n2 = C0533n.this;
                    pd.this.m2639O(c0533n2.f2621a);
                }
            }
        }

        public C0533n() {
        }

        /* renamed from: b */
        public void m2665b(C0531l c0531l) {
            this.f2621a = c0531l;
            c0531l.f2613k = 0;
        }

        /* renamed from: c */
        public boolean m2666c(long j) {
            C0531l c0531l = this.f2621a;
            return c0531l != null && c0531l.f2603a == j;
        }

        /* renamed from: d */
        public void m2667d() {
            tj tjVar = this.f2622b;
            if (tjVar != null) {
                tjVar.m3136d();
            }
        }

        /* renamed from: e */
        public final void m2668e(String str, String str2, String str3, long j, long j2, String str4) {
            if (str.indexOf("//[") > 0 && str.indexOf(":") > 0 && str.indexOf("]") > 0) {
                Toast.makeText(pd.this.f2570a, "IPV6 not support now", 0).show();
                return;
            }
            C0531l c0531l = this.f2621a;
            if (c0531l == null) {
                throw new IllegalStateException("Downloader not bind any download task");
            }
            c0531l.f2613k = 7;
            pd.this.m2639O(c0531l);
            String m2648n = pd.this.m2648n(this.f2621a.f2603a + "", str4);
            File file = new File(m2648n);
            if (!file.isDirectory() && !file.getParentFile().isDirectory() && !file.getParentFile().mkdirs()) {
                Log.i("download", "create file dir failed");
            }
            if (file.isDirectory() && !file.mkdirs()) {
                Log.i("download", "create file dir failed");
            }
            long length = file.length();
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(str);
            if (TextUtils.isEmpty(str2) && (str2 = rd.m2851M().m2868G()) == null) {
                str2 = rd.H0;
            }
            c0490b.m2396f("User-Agent", str2);
            String cookie = CookieManager.getInstance().getCookie(str);
            if (cookie != null) {
                c0490b.m2396f("Cookie", cookie);
            }
            C0531l c0531l2 = this.f2621a;
            c0531l2.f2610h = length;
            c0531l2.f2611i = 0L;
            if (j2 != -1 && j2 != 0 && length >= j2) {
                qc.m2788o(m2648n, c0531l2.f2604b);
                this.f2621a.f2613k = 3;
                this.f2621a = null;
                return;
            }
            if (length > 0) {
                c0490b.m2396f("Range", "bytes=" + length + "-");
            }
            tj m2170z = pd.this.f2573d.m2170z(c0490b.m2397g());
            this.f2622b = m2170z;
            m2170z.m3137e(new a(file, j2));
        }
    }

    /* renamed from: pd$o */
    public class C0534o {

        /* renamed from: a */
        public C0739z.d f2628a;

        /* renamed from: b */
        public Notification.Builder f2629b;

        public C0534o(pd pdVar, String str) {
            this.f2628a = null;
            this.f2629b = null;
            if (Build.VERSION.SDK_INT < 26) {
                C0739z.d dVar = new C0739z.d(pdVar.f2570a);
                this.f2628a = dVar;
                dVar.m3647j(R.drawable.ic_main_menu_downloads);
                this.f2628a.m3645h(true);
                return;
            }
            if (pdVar.f2575f == null) {
                NotificationChannel notificationChannel = new NotificationChannel("Download", "Download", 3);
                pdVar.f2575f = notificationChannel;
                notificationChannel.enableLights(true);
                pdVar.f2575f.setLightColor(-16711936);
                pdVar.f2575f.setShowBadge(true);
                pdVar.f2574e.createNotificationChannel(pdVar.f2575f);
            }
            this.f2629b = new Notification.Builder(pdVar.f2570a, str).setSmallIcon(R.drawable.ic_main_menu_downloads).setAutoCancel(true).setChannelId("Download").setOnlyAlertOnce(true);
        }

        /* renamed from: a */
        public Notification m2671a() {
            Notification.Builder builder;
            return (Build.VERSION.SDK_INT < 26 || (builder = this.f2629b) == null) ? this.f2628a.m3639a() : builder.build();
        }

        /* renamed from: b */
        public void m2672b(boolean z) {
            C0739z.d dVar = this.f2628a;
            if (dVar != null) {
                dVar.m3641d(z);
                return;
            }
            Notification.Builder builder = this.f2629b;
            if (builder != null) {
                builder.setAutoCancel(z);
            }
        }

        /* renamed from: c */
        public void m2673c(PendingIntent pendingIntent) {
            C0739z.d dVar = this.f2628a;
            if (dVar != null) {
                dVar.m3642e(pendingIntent);
                return;
            }
            Notification.Builder builder = this.f2629b;
            if (builder != null) {
                builder.setContentIntent(pendingIntent);
            }
        }

        /* renamed from: d */
        public void m2674d(CharSequence charSequence) {
            C0739z.d dVar = this.f2628a;
            if (dVar != null) {
                dVar.m3643f(charSequence);
                return;
            }
            Notification.Builder builder = this.f2629b;
            if (builder != null) {
                builder.setContentText(charSequence);
            }
        }

        /* renamed from: e */
        public void m2675e(int i, int i2, boolean z) {
            C0739z.d dVar = this.f2628a;
            if (dVar != null) {
                dVar.m3646i(i, i2, z);
                return;
            }
            Notification.Builder builder = this.f2629b;
            if (builder != null) {
                builder.setProgress(i, i2, z);
            }
        }
    }

    /* renamed from: s */
    public static pd m2624s() {
        if (f2569h == null) {
            f2569h = new pd();
        }
        return f2569h;
    }

    /* renamed from: A */
    public void m2625A(C0531l c0531l) {
        Uri.parse(c0531l.f2605c);
        if (!TextUtils.isEmpty(c0531l.f2605c) || c0531l.f2605c.indexOf("open=true") <= 0) {
            return;
        }
        m2624s().m2627C(c0531l);
    }

    /* renamed from: B */
    public void m2626B(String str) {
        try {
            C0531l m2650p = m2650p(str);
            if (m2650p.f2613k == 3) {
                m2627C(m2650p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: C */
    public void m2627C(C0531l c0531l) {
        try {
            if (c0531l.f2609g != null) {
                String str = c0531l.f2608f;
                if (!str.equals("message/rfc822") && !str.equals("text/html") && !str.equals("text/plain") && !str.startsWith("image/")) {
                    ud.m3191e().m3199i(c0531l.f2609g, c0531l.f2608f);
                }
                this.f2570a.runOnUiThread(new RunnableC0520a(c0531l.f2609g.toString()));
            } else {
                ud.m3191e().m3201k(c0531l.f2604b, c0531l.f2608f);
            }
        } catch (Exception unused) {
            this.f2570a.runOnUiThread(new RunnableC0521b());
        }
    }

    /* renamed from: D */
    public int m2628D(String str) {
        C0531l m2650p = m2650p(str);
        C0533n m2653t = m2653t(str);
        if (m2653t != null) {
            m2653t.m2667d();
            m2653t.f2621a = null;
        }
        if (m2650p != null) {
            m2650p.f2613k = 2;
            m2643i();
        }
        m2638N(m2650p);
        m2639O(m2650p);
        return 0;
    }

    /* renamed from: E */
    public void m2629E(String str) {
        C0531l m2650p = m2650p(str);
        if (m2650p != null) {
            if (m2650p.f2613k == 3) {
                qc.m2782i(m2650p.f2604b);
                try {
                    if (m2650p.f2609g != null) {
                        m2650p.m2663d();
                    }
                } catch (Exception unused) {
                }
            } else {
                qc.m2782i(m2648n(str, m2650p.f2604b));
            }
            m2650p.f2610h = 0L;
            m2634J(str);
        }
    }

    /* renamed from: F */
    public final long m2630F(String str, long j) {
        return new File(m2648n(j + "", str)).length();
    }

    /* renamed from: G */
    public void m2631G(boolean z) {
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        try {
            try {
                Iterator<Map.Entry<String, C0531l>> it = this.f2571b.entrySet().iterator();
                while (it.hasNext()) {
                    C0531l value = it.next().getValue();
                    if (z) {
                        if (value.f2609g != null) {
                            this.f2570a.getContentResolver().delete(value.f2609g, null, null);
                        } else {
                            qc.m2782i(value.f2604b);
                        }
                    }
                    this.f2574e.cancel((int) value.f2603a);
                }
                this.f2571b.clear();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            writableDatabase.delete("download", null, null);
        }
    }

    /* renamed from: H */
    public void m2632H(String str) {
        new DialogC0530k(this, this.f2570a, str).m2365e(this.f2570a.getString(R.string.dlg_remove_dl_task), this.f2570a.getString(R.string.dlg_remove_dl_task_confirm), this.f2570a.getString(R.string.dlg_remove_download_file));
    }

    /* renamed from: I */
    public void m2633I(String str, boolean z) {
        try {
            C0531l m2650p = m2650p(str);
            if (m2650p != null) {
                if (z) {
                    if (m2650p.f2609g != null) {
                        this.f2570a.getContentResolver().delete(m2650p.f2609g, null, null);
                    } else {
                        qc.m2782i(m2650p.f2604b);
                    }
                }
                m2645k(str);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: J */
    public int m2634J(String str) {
        int i;
        C0531l m2650p = m2650p(str);
        if (m2650p != null) {
            C0533n m2652r = m2652r(m2650p);
            if (m2652r != null) {
                C0531l c0531l = m2652r.f2621a;
                if (c0531l != null && ((i = c0531l.f2613k) == 7 || i == 1)) {
                    return 0;
                }
                m2652r.m2665b(m2650p);
                if (m2650p.f2604b.indexOf("/") < 0) {
                    String str2 = m2649o() + "/" + m2650p.f2604b;
                    if (qc.m2785l(str2)) {
                        str2 = m2647m(str2);
                    }
                    m2650p.f2604b = str2;
                }
                if (oc.m2508F(this.f2570a)) {
                    m2652r.m2668e(m2650p.f2605c, m2650p.f2606d, m2650p.f2607e, m2650p.f2610h, m2650p.f2612j, m2650p.f2604b);
                } else {
                    new DialogC0522c(this, this.f2570a, m2650p, m2652r).m2364d(this.f2570a.getString(R.string.dlg_download_title), this.f2570a.getString(R.string.dlg_download_text_no_wifi));
                }
            } else {
                m2650p.f2613k = 6;
            }
            m2638N(m2650p);
        }
        return 0;
    }

    /* renamed from: K */
    public void m2635K(String str, String str2, String str3, String str4, String str5, long j) {
        m2636L(str, str2, str3, str4, str5, j, "");
    }

    /* renamed from: L */
    public void m2636L(String str, String str2, String str3, String str4, String str5, long j, String str6) {
        Intent intent;
        String m2332q = nc.m2298A().m2332q();
        String str7 = m2332q + "/" + str4;
        if (!str.startsWith("http")) {
            this.f2570a.runOnUiThread(new RunnableC0527h());
            return;
        }
        String cookie = CookieManager.getInstance().getCookie(str);
        String m2879T = rd.m2851M().m2879T("default_downloader", "com.x.browser.downloader");
        if (m2879T.equals("com.dv.adm.pay")) {
            intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.APP_BROWSER");
            intent.setData(Uri.parse(str));
            intent.setClassName("com.dv.adm.pay", "com.dv.adm.pay.AEditor");
            intent.putExtra("User-Agent", str3);
            intent.putExtra("Cookie", cookie);
            intent.putExtra("Referer", str2);
        } else if (m2879T.equals("com.dv.adm")) {
            intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.APP_BROWSER");
            intent.setData(Uri.parse(str));
            intent.putExtra("User-Agent", str3);
            intent.putExtra("Cookie", cookie);
            intent.putExtra("Referer", str2);
            intent.setClassName("com.dv.adm", "com.dv.adm.AEditor");
        } else {
            String str8 = "idm.internet.download.manager.plus";
            if (m2879T.equals("idm.internet.download.manager.plus")) {
                intent = new Intent("android.intent.action.VIEW");
            } else {
                str8 = "idm.internet.download.manager";
                if (!m2879T.equals("idm.internet.download.manager")) {
                    if (m2879T.equals("com.android.providers.downloads")) {
                        this.f2570a.runOnUiThread(new RunnableC0528i());
                        DownloadManager downloadManager = (DownloadManager) this.f2570a.getSystemService("download");
                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                        if (str4 != null) {
                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str4);
                            request.setTitle(str4);
                        }
                        request.setNotificationVisibility(1);
                        request.setVisibleInDownloadsUi(true);
                        downloadManager.enqueue(request);
                        return;
                    }
                    if (m2879T.equals("com.x.browser.downloader")) {
                        if (o0.m2459a(this.f2570a, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            this.f2570a.o1(this.f2570a.getResources().getString(R.string.perm_dl_feature));
                            return;
                        }
                        this.f2570a.runOnUiThread(new RunnableC0529j());
                        long currentTimeMillis = System.currentTimeMillis();
                        if (qc.m2785l(str7)) {
                            str7 = m2647m(str7);
                        }
                        String str9 = str7;
                        C0533n m2651q = m2651q();
                        Long valueOf = Long.valueOf(currentTimeMillis);
                        if (m2651q == null) {
                            m2658y(valueOf, str4, str, str2, m2332q, str5, str3, j, 6, str6);
                            return;
                        } else {
                            m2651q.m2665b(m2658y(valueOf, str9, str, str2, m2332q, str5, str3, j, 0, str6));
                            m2651q.m2668e(str, str3, str2, 0L, j, str9);
                            return;
                        }
                    }
                    return;
                }
                intent = new Intent("android.intent.action.VIEW");
            }
            intent.addCategory("android.intent.category.APP_BROWSER");
            intent.setData(Uri.parse(str));
            intent.putExtra("User-Agent", str3);
            intent.putExtra("Cookie", cookie);
            intent.putExtra("Referer", str2);
            intent.setClassName(str8, "idm.internet.download.manager.Downloader");
        }
        this.f2570a.startActivity(intent);
    }

    /* renamed from: M */
    public final boolean m2637M(String str) {
        Iterator<Map.Entry<String, C0531l>> it = this.f2571b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().f2604b.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public final void m2638N(C0531l c0531l) {
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        String[] strArr = {c0531l.f2603a + ""};
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(c0531l.f2613k));
        contentValues.put("total_size", Long.valueOf(c0531l.f2612j));
        contentValues.put("try_times", Integer.valueOf(c0531l.f2614l));
        writableDatabase.update("download", contentValues, "download_id= ?", strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d5 A[ADDED_TO_REGION, LOOP:0: B:13:0x00d5->B:14:0x00d7, LOOP_START, PHI: r5
      0x00d5: PHI (r5v1 int) = (r5v0 int), (r5v2 int) binds: [B:12:0x00d3, B:14:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2639O(C0531l c0531l) {
        BrowserActivity browserActivity;
        int i;
        String str;
        StringBuilder sb;
        int i2 = (int) c0531l.f2603a;
        if (this.f2574e == null) {
            return;
        }
        C0534o m2662c = c0531l.m2662c();
        int i3 = c0531l.f2613k;
        if (i3 == 0 || i3 == 7) {
            browserActivity = this.f2570a;
            i = R.string.web_str_dl_status_connecting;
        } else if (i3 == 5) {
            browserActivity = this.f2570a;
            i = R.string.web_str_dl_status_wait_wifi;
        } else {
            if (i3 != 4) {
                if (i3 == 1) {
                    int i4 = (int) (((c0531l.f2610h + c0531l.f2611i) * 100.0f) / c0531l.f2612j);
                    String m2535l = oc.m2535l(c0531l.m2660a());
                    if (i4 < 0) {
                        m2662c.m2675e(100, 100, true);
                        sb = new StringBuilder();
                    } else if (i4 < 100) {
                        m2662c.m2675e(100, i4, false);
                        sb = new StringBuilder();
                    } else {
                        m2662c.m2675e(0, 0, false);
                        m2662c.m2674d(this.f2570a.getString(R.string.web_str_dl_status_finish));
                        c0531l.f2613k = 3;
                    }
                    sb.append(m2535l);
                    sb.append("/s");
                    str = sb.toString();
                    m2662c.m2674d(str);
                } else if (i3 == 2) {
                    browserActivity = this.f2570a;
                    i = R.string.web_str_dl_status_pause;
                } else if (i3 == 3) {
                    m2662c.m2672b(true);
                    m2662c.m2674d(this.f2570a.getString(R.string.web_str_dl_status_finish) + " - " + qc.m2784k(c0531l.f2604b));
                    m2662c.m2675e(0, 0, false);
                }
                m2662c.m2673c(m2644j(c0531l));
                m2662c.m2671a();
                this.f2574e.notify(i2, m2662c.m2671a());
                if (c0531l.f2613k != 3) {
                    for (int i5 = 0; i5 < 5; i5++) {
                        this.f2570a.r0().postDelayed(new RunnableC0523d(m2662c, c0531l, i2), 200L);
                    }
                    return;
                }
                return;
            }
            m2662c.m2672b(true);
            browserActivity = this.f2570a;
            i = R.string.web_str_dl_status_fail;
        }
        str = browserActivity.getString(i);
        m2662c.m2674d(str);
        m2662c.m2673c(m2644j(c0531l));
        m2662c.m2671a();
        this.f2574e.notify(i2, m2662c.m2671a());
        if (c0531l.f2613k != 3) {
        }
    }

    /* renamed from: f */
    public void m2640f(String str, String str2, String str3, String str4) {
        String str5;
        Uri uri;
        long currentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str3)) {
            str5 = (!rd.m2851M().f2845t || Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) ? m2649o() : this.f2570a.getExternalFilesDir("downloads").getAbsolutePath();
        } else {
            str5 = str3;
        }
        C0531l m2658y = m2658y(Long.valueOf(currentTimeMillis), str2, str, null, str5, str4, null, qc.m2789p(str2), 3, "");
        if (!rd.m2851M().f2845t || Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy() || (uri = m2658y.f2609g) == null) {
            return;
        }
        oc.m2528e(this.f2570a, m2658y.f2604b, uri);
        qc.m2782i(m2658y.f2604b);
    }

    /* renamed from: g */
    public boolean m2641g() {
        int applicationEnabledSetting = this.f2570a.getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        return (applicationEnabledSetting == 2 || applicationEnabledSetting == 3 || applicationEnabledSetting == 3 || applicationEnabledSetting == 4) ? false : true;
    }

    /* renamed from: h */
    public void m2642h(String str, String str2, InterfaceC0532m interfaceC0532m) {
        if ((str.indexOf("//[") == 8 || str.indexOf("//[") == 9) && str.indexOf(":") > 0 && str.indexOf("]") > 0) {
            return;
        }
        Log.i("check-down", "url:" + str);
        if (!sc.m2999p(str)) {
            Log.i("check-down", "invalid url:" + str);
            return;
        }
        if (str.indexOf(".") < 0) {
            return;
        }
        try {
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(str);
            c0490b.m2396f("User-Agent", rd.H0);
            String cookie = CookieManager.getInstance().getCookie(str);
            if (cookie != null) {
                c0490b.m2396f("Cookie", cookie);
            }
            tj m2170z = this.f2573d.m2170z(c0490b.m2397g());
            m2170z.m3137e(new C0524e(this, interfaceC0532m, str, m2170z));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m2643i() {
        if (oc.m2508F(this.f2570a)) {
            Iterator<Map.Entry<String, C0531l>> it = this.f2571b.entrySet().iterator();
            while (it.hasNext()) {
                C0531l value = it.next().getValue();
                int i = value.f2613k;
                if (i != 3 && i != 2 && value.f2614l < 3) {
                    m2634J(value.f2603a + "");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return android.app.PendingIntent.getActivity(r7.f2570a, (int) r8.f2603a, r0, 67108864);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 31) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 31) goto L14;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PendingIntent m2644j(C0531l c0531l) {
        Intent intent;
        if (c0531l.f2613k == 3) {
            if (Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
                intent = qc.m2779f(this.f2570a, c0531l.f2604b);
            } else {
                intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                intent.setDataAndType(c0531l.f2609g, c0531l.f2608f);
            }
            return PendingIntent.getActivity(this.f2570a, (int) c0531l.f2603a, intent, 134217728);
        }
        BrowserActivity browserActivity = this.f2570a;
        intent = new Intent(browserActivity, browserActivity.getClass());
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.APP_BROWSER");
        intent.setData(Uri.parse("x:dl"));
    }

    /* renamed from: k */
    public final void m2645k(String str) {
        uh.s0().getWritableDatabase().delete("download", "download_id= ?", new String[]{str + ""});
        C0531l c0531l = this.f2571b.get(str);
        if (c0531l.f2613k != 3) {
            qc.m2782i(m2648n(str, c0531l.f2604b));
            m2628D(str);
        }
        this.f2571b.remove(c0531l.f2603a + "");
        this.f2574e.cancel((int) c0531l.f2603a);
        BrowserActivity.M0().m666Z("native_call_delete_node_by_id('" + str + "')");
    }

    /* renamed from: l */
    public void m2646l(String str, String str2, boolean z, String str3) {
        m2624s().m2642h(str, null, new C0526g(str2, z, str3));
    }

    /* renamed from: m */
    public String m2647m(String str) {
        Matcher matcher = f2568g.matcher(str);
        if (!matcher.find()) {
            String m2792s = qc.m2792s(str, "1");
            return (qc.m2785l(m2792s) || m2637M(m2792s)) ? m2647m(m2792s) : m2792s;
        }
        String group = matcher.group(1);
        int parseInt = Integer.parseInt(matcher.group(2)) + 1;
        String group2 = matcher.group(3);
        if (group2 == null) {
            group2 = "";
        }
        String str2 = qc.m2783j(str) + "/" + group + "_" + parseInt + group2;
        return (qc.m2785l(str2) || m2637M(str2)) ? m2647m(str2) : str2;
    }

    /* renamed from: n */
    public final String m2648n(String str, String str2) {
        return qc.m2787n(str2) + "_" + str + ".part";
    }

    /* renamed from: o */
    public String m2649o() {
        return rd.m2851M().m2871J();
    }

    /* renamed from: p */
    public C0531l m2650p(String str) {
        return this.f2571b.get(str);
    }

    /* renamed from: q */
    public synchronized C0533n m2651q() {
        return m2652r(null);
    }

    /* renamed from: r */
    public synchronized C0533n m2652r(C0531l c0531l) {
        C0533n c0533n;
        c0533n = null;
        int i = 0;
        if (c0531l != null) {
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= this.f2572c.size()) {
                        break;
                    }
                    C0533n c0533n2 = this.f2572c.get(i2);
                    if (c0533n2.f2621a == c0531l) {
                        c0533n = c0533n2;
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c0533n == null) {
            while (true) {
                if (i >= this.f2572c.size()) {
                    break;
                }
                C0533n c0533n3 = this.f2572c.get(i);
                if (c0533n3.f2621a == null) {
                    c0533n = c0533n3;
                    break;
                }
                i++;
            }
        }
        if (c0533n == null && this.f2572c.size() < 7) {
            c0533n = new C0533n();
            this.f2572c.add(c0533n);
        }
        return c0533n;
    }

    /* renamed from: t */
    public final C0533n m2653t(String str) {
        Long valueOf = Long.valueOf(Long.parseLong(str));
        for (int i = 0; i < this.f2572c.size(); i++) {
            C0533n c0533n = this.f2572c.get(i);
            if (c0533n.m2666c(valueOf.longValue())) {
                return c0533n;
            }
        }
        return null;
    }

    /* renamed from: u */
    public void m2654u(BrowserActivity browserActivity) {
        this.f2570a = browserActivity;
        lk lkVar = new lk();
        this.f2573d = lkVar;
        lkVar.m2144A(Arrays.asList(mk.HTTP_1_1));
        this.f2574e = (NotificationManager) this.f2570a.getSystemService("notification");
        m2655v();
    }

    /* renamed from: v */
    public final void m2655v() {
        Looper.myQueue().addIdleHandler(new C0525f());
    }

    /* renamed from: w */
    public String m2656w() {
        JSONArray jSONArray = new JSONArray();
        try {
            Cursor query = this.f2570a.getContentResolver().query(BrowserProvider.f886e, th.f3088c, null, null, "create_at DESC");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        long j = query.getLong(query.getColumnIndex("download_id"));
                        String string = query.getString(query.getColumnIndex("file_name"));
                        query.getString(query.getColumnIndex("url"));
                        query.getString(query.getColumnIndex("ua"));
                        query.getString(query.getColumnIndex("referer"));
                        query.getLong(query.getColumnIndex("total_size"));
                        query.getString(query.getColumnIndex("mime_type"));
                        query.getInt(query.getColumnIndex("try_times"));
                        int i = query.getInt(query.getColumnIndex("status"));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("download_id", j);
                        jSONObject.put("fileName", qc.m2784k(string));
                        jSONObject.put("file_type", qc.m2786m(string));
                        jSONObject.put("status", i);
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

    /* renamed from: x */
    public void m2657x() {
        try {
            Cursor query = this.f2570a.getContentResolver().query(BrowserProvider.f886e, th.f3088c, null, null, "download_id DESC");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        C0531l c0531l = new C0531l();
                        long j = query.getLong(query.getColumnIndex("download_id"));
                        String string = query.getString(query.getColumnIndex("file_name"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        String string3 = query.getString(query.getColumnIndex("path"));
                        String string4 = query.getString(query.getColumnIndex("ua"));
                        String string5 = query.getString(query.getColumnIndex("referer"));
                        Long valueOf = Long.valueOf(query.getLong(query.getColumnIndex("total_size")));
                        String string6 = query.getString(query.getColumnIndex("mime_type"));
                        int i = query.getInt(query.getColumnIndex("try_times"));
                        int i2 = query.getInt(query.getColumnIndex("status"));
                        c0531l.f2603a = j;
                        c0531l.f2604b = string;
                        c0531l.f2605c = string2;
                        c0531l.f2606d = string4;
                        c0531l.f2607e = string5;
                        c0531l.f2612j = valueOf.longValue();
                        c0531l.f2608f = string6;
                        c0531l.f2614l = i;
                        c0531l.f2613k = i2;
                        if (rd.m2851M().f2845t && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                            c0531l.f2609g = Uri.parse(string3);
                        }
                        if (i2 != 3) {
                            c0531l.f2610h = m2630F(string, j);
                        }
                        this.f2571b.put(c0531l.f2603a + "", c0531l);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0027, code lost:
    
        if (r9.equals("application/octet-stream") != false) goto L6;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0531l m2658y(Long l, String str, String str2, String str3, String str4, String str5, String str6, long j, int i, String str7) {
        String m2994k;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        C0531l c0531l = new C0531l();
        if (!TextUtils.isEmpty(str5)) {
            m2994k = str5;
        }
        m2994k = sc.m2994k(str);
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("download_id", l);
            contentValues.put("url", str2);
            contentValues.put("referer", str3);
            contentValues.put("path", str4);
            contentValues.put("file_name", str);
            contentValues.put("path", str4);
            contentValues.put("mime_type", m2994k);
            contentValues.put("ua", str6);
            contentValues.put("total_size", Long.valueOf(j));
            contentValues.put("create_at", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("status", Integer.valueOf(i));
            c0531l.f2603a = l.longValue();
            c0531l.f2604b = str;
            c0531l.f2612j = j;
            c0531l.f2613k = i;
            c0531l.f2605c = str2;
            c0531l.f2607e = str3;
            c0531l.f2608f = m2994k;
            if (rd.m2851M().f2845t && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                String m2784k = qc.m2784k(str);
                String m2994k2 = sc.m2994k(str);
                if (!m2994k2.equals("application/octet-stream")) {
                    m2994k = m2994k2;
                }
                Uri m2533j = oc.m2533j(this.f2570a, m2784k, m2994k, str7);
                c0531l.f2609g = m2533j;
                if (m2533j != null) {
                    contentValues.put("path", m2533j.toString());
                }
            }
            writableDatabase.insert("download", null, contentValues);
            this.f2571b.put(l + "", c0531l);
            BrowserActivity.M0().m666Z("loadDownloads()");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c0531l;
    }

    /* renamed from: z */
    public void m2659z() {
        Iterator<Map.Entry<String, C0531l>> it = this.f2571b.entrySet().iterator();
        while (it.hasNext()) {
            C0531l value = it.next().getValue();
            int i = value.f2613k;
            if (i == 1 || i == 7) {
                value.f2613k = 5;
                m2639O(value);
            }
        }
    }
}

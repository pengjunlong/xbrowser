package p000;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Log;
import android.widget.EditText;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.pd;

/* loaded from: classes.dex */
public class wd {

    /* renamed from: g */
    public static wd f3319g;

    /* renamed from: a */
    public BrowserActivity f3320a = null;

    /* renamed from: b */
    public lh f3321b = null;

    /* renamed from: c */
    public JSONArray f3322c = null;

    /* renamed from: d */
    public ArrayList<String> f3323d = new ArrayList<>(3);

    /* renamed from: e */
    public ArrayList<String> f3324e = null;

    /* renamed from: f */
    public Runnable f3325f = new RunnableC0659a();

    /* renamed from: wd$a */
    public class RunnableC0659a implements Runnable {

        /* renamed from: wd$a$a */
        public class a implements MessageQueue.IdleHandler {

            /* renamed from: wd$a$a$a, reason: collision with other inner class name */
            public class RunnableC0796a implements Runnable {
                public RunnableC0796a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!rd.m2851M().f2811L || TextUtils.isEmpty(wd.this.f3321b.f2126d)) {
                        return;
                    }
                    Log.i("sniff-video", ">>>>>>>>>>>>>>>>> update sniff status >>>>>>>>>>>>>>>>>>>" + wd.this.f3321b.f2126d);
                    wd.this.f3320a.i0().f746i = 2;
                    wd.this.f3320a.k0().c0();
                }
            }

            public a() {
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (wd.this.f3320a.m677w()) {
                    return false;
                }
                Log.i("sniff-video", ">>>>>>>>>>>>>>>>>  start check media resource >>>>>>>>>>>>>>>>>>>2");
                wd.this.f3320a.m666Z("sniff_video()");
                wd.this.f3320a.r0().postDelayed(new RunnableC0796a(), 1000L);
                return false;
            }
        }

        public RunnableC0659a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.myQueue().addIdleHandler(new a());
        }
    }

    /* renamed from: wd$b */
    public class C0660b implements pd.InterfaceC0532m {
        public C0660b() {
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            if (wd.this.m3390n(str2)) {
                Log.i("sniff-video", ">>>>> on found media:" + str2 + " size:" + oc.m2535l(j));
                if (TextUtils.isEmpty(str2) || str2.indexOf("video/mp2t") < 0) {
                    if (str2.indexOf("mpegurl") < 0 && (str2.indexOf("mp4") < 0 || j <= 3145728)) {
                        return;
                    }
                    wd.this.m3395s(str, true);
                }
            }
        }
    }

    /* renamed from: wd$c */
    public class RunnableC0661c implements Runnable {
        public RunnableC0661c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wd wdVar = wd.this;
            wdVar.f3321b.f2128f = wdVar.f3320a.l0().m2075p().mo809a();
            if (rd.m2851M().f2811L) {
                wd.this.f3320a.k0().c0();
            }
        }
    }

    /* renamed from: wd$d */
    public class C0662d implements pd.InterfaceC0532m {

        /* renamed from: a */
        public final /* synthetic */ boolean f3331a;

        /* renamed from: wd$d$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                wd.this.f3320a.i0().f746i = 2;
                wd.this.f3320a.k0().c0();
                zc.m3726o(wd.this.f3320a.v0());
            }
        }

        /* renamed from: wd$d$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(wd.this.f3320a, R.string.toast_media_resource_not_found, 0).show();
                BrowserActivity.M0().m641A(5);
            }
        }

        public C0662d(boolean z) {
            this.f3331a = z;
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            BrowserActivity browserActivity;
            Runnable bVar;
            if (!wd.this.m3390n(str2)) {
                wd.this.m3401y(this.f3331a);
                return;
            }
            Log.i("sniff-video", ">>>>> on found media:" + str2 + " size:" + oc.m2535l(j));
            if (str2.indexOf("mpegurl") >= 0 || (str2.indexOf("mp4") >= 0 && j > 3145728)) {
                wd.this.m3395s(str, true);
            }
            wd wdVar = wd.this;
            lh lhVar = wdVar.f3321b;
            if (lhVar != null && lhVar.f2126d != null && this.f3331a) {
                browserActivity = wdVar.f3320a;
                bVar = new a();
            } else {
                if (!this.f3331a) {
                    return;
                }
                browserActivity = wd.this.f3320a;
                bVar = new b();
            }
            browserActivity.runOnUiThread(bVar);
        }
    }

    /* renamed from: wd$e */
    public class RunnableC0663e implements Runnable {
        public RunnableC0663e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(wd.this.f3320a, R.string.toast_media_resource_not_found, 0).show();
            BrowserActivity.M0().m641A(5);
        }
    }

    /* renamed from: wd$f */
    public class RunnableC0664f implements Runnable {
        public RunnableC0664f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zc.m3726o(wd.this.f3320a.v0());
        }
    }

    /* renamed from: wd$g */
    public class DialogC0665g extends nf {
        public DialogC0665g(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            wd.this.f3320a.i1("x:addon", true, 0);
        }
    }

    /* renamed from: wd$h */
    public class C0666h implements pd.InterfaceC0532m {

        /* renamed from: a */
        public final /* synthetic */ String f3338a;

        /* renamed from: wd$h$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f3340a;

            /* renamed from: b */
            public final /* synthetic */ String f3341b;

            /* renamed from: c */
            public final /* synthetic */ String f3342c;

            /* renamed from: d */
            public final /* synthetic */ long f3343d;

            /* renamed from: wd$h$a$a, reason: collision with other inner class name */
            public class DialogC0797a extends qf {
                public DialogC0797a(BrowserActivity browserActivity) {
                    super(browserActivity);
                }

                @Override // p000.qf
                /* renamed from: d */
                public void mo733d() {
                }

                @Override // p000.qf
                /* renamed from: e */
                public void mo734e() {
                    ((ClipboardManager) wd.this.f3320a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("download_link", a.this.f3340a));
                    Toast.makeText(wd.this.f3320a, R.string.toast_copy_link_to_clipboard, 0).show();
                }

                @Override // p000.qf
                /* renamed from: f */
                public void mo735f() {
                    String obj = ((EditText) findViewById(R.id.file_name)).getText().toString();
                    pd m2624s = pd.m2624s();
                    a aVar = a.this;
                    m2624s.m2635K(aVar.f3340a, null, null, obj, aVar.f3342c, aVar.f3343d);
                }
            }

            public a(String str, String str2, String str3, long j) {
                this.f3340a = str;
                this.f3341b = str2;
                this.f3342c = str3;
                this.f3343d = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserActivity browserActivity;
                int i;
                String m2879T = rd.m2851M().m2879T("bind_default_downloader", "");
                if (!TextUtils.isEmpty((m2879T.equals("com.x.browser.downloader") || m2879T.equals("com.android.providers.downloads") || oe.m2550g().m2561l(m2879T)) ? m2879T : "")) {
                    pd.m2624s().m2635K(this.f3340a, null, null, this.f3341b, this.f3342c, this.f3343d);
                    return;
                }
                DialogC0797a dialogC0797a = new DialogC0797a(wd.this.f3320a);
                String string = wd.this.f3320a.getString(R.string.dlg_download_title);
                if (oc.m2508F(wd.this.f3320a)) {
                    browserActivity = wd.this.f3320a;
                    i = R.string.dlg_download_text;
                } else {
                    browserActivity = wd.this.f3320a;
                    i = R.string.dlg_download_text_no_wifi;
                }
                dialogC0797a.m2807g(string, browserActivity.getString(i), this.f3341b, oc.m2535l(this.f3343d));
            }
        }

        public C0666h(String str) {
            this.f3338a = str;
        }

        @Override // p000.pd.InterfaceC0532m
        /* renamed from: a */
        public void mo736a(String str, String str2, String str3, long j) {
            if (!TextUtils.isEmpty(str2) && !str2.equals("application/octet-stream")) {
                wd.this.f3321b.f2127e = str2;
            }
            if (str3 == null && !TextUtils.isEmpty(wd.this.f3321b.f2127e)) {
                str3 = "filename=" + this.f3338a + sc.m3001r(wd.this.f3321b.f2127e);
            }
            wd.this.f3320a.runOnUiThread(new a(str, sc.m3000q(str, str3, wd.this.f3321b.f2127e), str2, j));
        }
    }

    /* renamed from: k */
    public static wd m3379k() {
        if (f3319g == null) {
            f3319g = new wd();
        }
        return f3319g;
    }

    /* renamed from: c */
    public void m3380c(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", str);
            jSONObject.put("src", str2);
            this.f3322c.put(jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public void m3381d(String str) {
        if (!str.startsWith("http") || m3393q(str)) {
            return;
        }
        if (!this.f3324e.contains(str)) {
            this.f3324e.add(str);
        }
        id.d0().m1637A(str);
    }

    /* renamed from: e */
    public void m3382e(String str, boolean z) {
        if (str.indexOf("mp4") > 0 || str.indexOf("m3u8") > 0 || str.indexOf("webm") > 0 || z) {
            pd.m2624s().m2642h(str, null, new C0660b());
        }
    }

    /* renamed from: f */
    public final void m3383f() {
        try {
            this.f3324e.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public lh m3384g() {
        return this.f3321b;
    }

    /* renamed from: h */
    public void m3385h(boolean z) {
        if (z) {
            Toast.makeText(this.f3320a, R.string.toast_do_sniff_media, 1).show();
        }
        ArrayList<String> f0 = id.d0().f0();
        Log.i("sniff-video", ">>>>> call  doSniffMediaResource()");
        if (TextUtils.isEmpty(this.f3321b.f2126d)) {
            int size = f0.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                String str = f0.get(size);
                if (m3379k().m3391o(str)) {
                    m3394r(str);
                    break;
                }
                size--;
            }
        }
        if (TextUtils.isEmpty(this.f3321b.f2126d) && this.f3324e.size() > 0) {
            m3401y(z);
        } else if (TextUtils.isEmpty(this.f3321b.f2126d) && z) {
            Toast.makeText(this.f3320a, R.string.toast_media_resource_not_found, 0).show();
            BrowserActivity.M0().m641A(5);
        }
        if (TextUtils.isEmpty(this.f3321b.f2126d)) {
            return;
        }
        this.f3320a.i0().f746i = 2;
        this.f3320a.k0().c0();
        if (z) {
            zc.m3726o(this.f3320a.v0());
        }
    }

    /* renamed from: i */
    public void m3386i() {
        String mo809a = this.f3320a.l0().m2075p().mo809a();
        String o0 = this.f3320a.o0();
        if (this.f3321b.f2126d.indexOf(".m3u8") <= 0) {
            lh lhVar = this.f3321b;
            lhVar.f2127e = sc.m2994k(lhVar.f2126d);
            String m2798y = qc.m2798y(this.f3320a.l0().m2075p().mo809a());
            if (this.f3321b.f2126d.startsWith("blob:")) {
                return;
            }
            Toast.makeText(this.f3320a, R.string.toast_getting_download_info, 0).show();
            pd.m2624s().m2642h(m3384g().f2126d, o0, new C0666h(m2798y));
            return;
        }
        if (oe.m2550g().m2561l("idm.internet.download.manager.plus")) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.APP_BROWSER");
            intent.setData(Uri.parse(this.f3321b.f2126d));
            intent.putExtra("title", mo809a);
            intent.setClassName("idm.internet.download.manager.plus", "idm.internet.download.manager.Downloader");
            this.f3320a.startActivity(intent);
            rd.m2851M().A0("default_downloader", "idm.internet.download.manager.plus");
            return;
        }
        if (!oe.m2550g().m2561l("idm.internet.download.manager")) {
            new DialogC0665g(this.f3320a).m2364d(this.f3320a.getString(R.string.dlg_title_installation_addon), this.f3320a.getString(R.string.dlg_text_m3u8_addon_required));
            return;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.addCategory("android.intent.category.APP_BROWSER");
        intent2.setData(Uri.parse(this.f3321b.f2126d));
        intent2.putExtra("title", mo809a);
        intent2.setClassName("idm.internet.download.manager", "idm.internet.download.manager.Downloader");
        this.f3320a.startActivity(intent2);
        rd.m2851M().A0("default_downloader", "idm.internet.download.manager");
    }

    /* renamed from: j */
    public String m3387j() {
        JSONArray jSONArray = this.f3322c;
        return jSONArray != null ? jSONArray.toString() : "[]";
    }

    /* renamed from: l */
    public boolean m3388l(String str) {
        if (str == null) {
            return false;
        }
        if (str.indexOf("youku.com") >= 0 || str.indexOf("iqiyi.com") >= 0 || str.indexOf("ximalaya.com") >= 0 || str.indexOf("v.qq.com") >= 0 || str.indexOf("bilibili.com") >= 0 || str.indexOf("pptv.com") >= 0 || str.indexOf("bilibili.com") >= 0 || str.indexOf(".le.com") >= 0 || str.indexOf("mgtv.com") >= 0) {
            return true;
        }
        for (int i = 0; i < this.f3323d.size(); i++) {
            if (str.indexOf(this.f3323d.get(i)) >= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m3389m(BrowserActivity browserActivity) {
        this.f3320a = browserActivity;
        new lk();
        this.f3324e = new ArrayList<>();
        this.f3321b = new lh();
        m3392p();
    }

    /* renamed from: n */
    public final boolean m3390n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.indexOf("video") >= 0 || str.indexOf("audio") >= 0 || str.indexOf("mpegurl") >= 0 || str.toLowerCase().indexOf("mpegurl") >= 0;
    }

    /* renamed from: o */
    public boolean m3391o(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("http") || str.indexOf("hm.baidu.com") >= 0 || str.indexOf("cnzz.com") > 0 || m3402z(str, ".html")) {
            return false;
        }
        return str.indexOf("_res_tag_=video") > 0 || str.indexOf("_res_tag_=audio") > 0 || str.indexOf("_res_tag_=audio") > 0 || str.indexOf("_res_tag_=media") > 0 || m3402z(str, ".mp4") || m3402z(str, ".aac") || m3402z(str, ".mp3") || m3402z(str, ".m4a") || m3402z(str, ".flv") || m3402z(str, ".webm") || m3402z(str, ".m3u8") || m3402z(str, ".3gp") || m3402z(str, ".rmvb") || m3402z(str, ".mov") || str.indexOf("play.g3proxy.lecloud.com/vod") >= 0 || str.indexOf("hd.baidupcs.8686c.com") >= 0 || str.indexOf("m3u8.seohaochen.com/youku.php") >= 0 || str.indexOf("youku.com/playlist/m3u8") > 0 || str.indexOf("baiyug.php?xml=") > 0 || str.indexOf("hz189cloud.oos-hz.ctyunapi.cn") > 0 || str.indexOf("uname=") > 0 || str.indexOf("xa189cloud.oos-snxa.ctyunapi.cn") > 0 || str.indexOf("data.vod.itc.cn") > 0;
    }

    /* renamed from: p */
    public final void m3392p() {
        try {
            String m1063a = ee.m1062d().m1063a("ad_sniffing_white_list", 1002);
            if (m1063a != null) {
                JSONArray jSONArray = new JSONArray(m1063a);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f3323d.add(jSONArray.getString(i));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public final boolean m3393q(String str) {
        return str.indexOf("html") > 0 || str.indexOf("html") > 0 || str.indexOf("htm") > 0 || str.indexOf("gif") > 0 || str.indexOf("png") > 0 || str.indexOf("jpg") > 0 || str.indexOf("JPEG") > 0 || str.indexOf(".js") > 0 || str.indexOf(".svg") > 0 || str.indexOf(".ico") > 0 || str.indexOf(".webp") > 0 || str.indexOf(".css") > 0 || str.indexOf(".ts") > 0 || str.indexOf(".jpg") > 0 || str.indexOf(".json") > 0 || str.indexOf("jsonp") > 0 || str.indexOf(".ts") > 0 || str.indexOf(".m4s") > 0 || str.indexOf("img") > 0 || str.indexOf("click") > 0 || str.indexOf("code") > 0 || str.indexOf("log") > 0 || str.indexOf("sdk") > 0 || str.indexOf("font") > 0 || str.indexOf("icon") > 0 || str.indexOf("cnzz") > 0;
    }

    /* renamed from: r */
    public void m3394r(String str) {
        m3395s(str, false);
    }

    /* renamed from: s */
    public void m3395s(String str, boolean z) {
        String str2;
        if (str.startsWith("http")) {
            if (!z && m3402z(str, ".html")) {
                this.f3324e.add(str);
                return;
            }
            if (str.indexOf("_res_tag_") > 0) {
                str = str.replaceAll("[\\?&]_res_tag_=[a-z]{0,5}", "");
            }
            Log.i("sniff-video", "notify found new media>>>>> " + str);
            if ((!TextUtils.isEmpty(str) && str.indexOf("m3u8") > 0) || (str2 = this.f3321b.f2126d) == null || z || str2.indexOf("m3u8") < 0) {
                this.f3321b.f2126d = str;
            }
            if (rd.m2851M().f2811L && this.f3320a.i0() != null) {
                this.f3320a.i0().f746i = 2;
            }
            this.f3320a.runOnUiThread(new RunnableC0661c());
        }
    }

    /* renamed from: t */
    public void m3396t(String str) {
        if (!str.startsWith("http")) {
            Toast.makeText(this.f3320a, "invalid video url", 0).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(str), "video/*");
        BrowserActivity.M0().startActivity(intent);
    }

    /* renamed from: u */
    public void m3397u() {
        this.f3322c = new JSONArray();
        this.f3320a.m666Z("native_call_fetch_image_res()");
        this.f3320a.i1(he.m1471k().m1498z(), true, 0);
    }

    /* renamed from: v */
    public void m3398v(String str) {
        this.f3320a.runOnUiThread(new RunnableC0664f());
    }

    /* renamed from: w */
    public void m3399w() {
        this.f3320a.r0().removeCallbacks(this.f3325f);
        this.f3320a.r0().postDelayed(this.f3325f, 1000L);
    }

    /* renamed from: x */
    public void m3400x() {
        this.f3321b.m2119a();
        m3383f();
    }

    /* renamed from: y */
    public final synchronized void m3401y(boolean z) {
        try {
            Log.i("sniff-video", ">>>>> SuspectedMediaUrls size:" + this.f3324e.size());
            if (this.f3324e.size() > 0) {
                String remove = this.f3324e.remove(this.f3324e.size() - 1);
                if (m3391o(remove)) {
                    m3394r(remove);
                    return;
                }
                pd.m2624s().m2642h(remove, null, new C0662d(z));
            } else if (z) {
                BrowserActivity.M0().runOnUiThread(new RunnableC0663e());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: z */
    public final boolean m3402z(String str, String str2) {
        String lastPathSegment;
        return (TextUtils.isEmpty(str) || (lastPathSegment = Uri.parse(str).getLastPathSegment()) == null || lastPathSegment.indexOf(str2) <= 0) ? false : true;
    }
}

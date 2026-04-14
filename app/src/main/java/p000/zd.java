package p000;

import android.util.Log;
import com.mmbox.xbrowser.BrowserActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zd {

    /* renamed from: f */
    public static zd f3805f;

    /* renamed from: a */
    public ArrayList<C0769f> f3806a;

    /* renamed from: b */
    public String f3807b = null;

    /* renamed from: c */
    public String f3808c = null;

    /* renamed from: d */
    public String f3809d = null;

    /* renamed from: e */
    public int f3810e = 0;

    /* renamed from: zd$a */
    public class RunnableC0764a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3811a;

        /* renamed from: b */
        public final /* synthetic */ String f3812b;

        /* renamed from: c */
        public final /* synthetic */ String f3813c;

        public RunnableC0764a(String str, String str2, String str3) {
            this.f3811a = str;
            this.f3812b = str2;
            this.f3813c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String mo810b = BrowserActivity.M0().l0().m2075p().mo810b();
            if (!zd.this.m3750q(mo810b)) {
                zd.this.f3807b = mo810b;
            }
            zd zdVar = zd.this;
            if (!zdVar.m3749p(zdVar.f3807b)) {
                Log.i("jslog", "push new url>>>" + zd.this.f3807b + "next_url:" + this.f3811a);
                String m3004u = sc.m3004u(this.f3812b);
                zd zdVar2 = zd.this;
                zdVar2.m3743i(zdVar2.f3807b, m3004u, this.f3813c, this.f3811a);
            }
            if (zd.this.m3745k()) {
                BrowserActivity.M0().m666Z("native_call_notify_got_data()");
            } else {
                BrowserActivity.M0().Y0();
            }
        }
    }

    /* renamed from: zd$b */
    public class RunnableC0765b implements Runnable {
        public RunnableC0765b(zd zdVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BrowserActivity.M0().H0()) {
                BrowserActivity.M0().m666Z("native_call_parse_content_error()");
            }
        }
    }

    /* renamed from: zd$c */
    public class RunnableC0766c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3815a;

        public RunnableC0766c(String str) {
            this.f3815a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            zd zdVar = zd.this;
            C0769f m3748n = zdVar.m3748n(zdVar.f3807b);
            if (m3748n != null) {
                m3748n.f3822c = this.f3815a;
            }
        }
    }

    /* renamed from: zd$d */
    public class RunnableC0767d implements Runnable {
        public RunnableC0767d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrowserActivity.M0().f1(zd.this.f3808c);
            zd.this.f3806a.clear();
        }
    }

    /* renamed from: zd$e */
    public class RunnableC0768e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3818a;

        public RunnableC0768e(String str) {
            this.f3818a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("jslog", "========>>> do preload =============");
            Log.i("jslog", this.f3818a);
            C0769f m3748n = zd.this.m3748n(this.f3818a);
            if (m3748n == null) {
                m3748n = zd.this.m3743i(this.f3818a, null, null, null);
            }
            if (m3748n.f3823d != null || zd.this.f3810e >= 3) {
                return;
            }
            zd.this.f3807b = this.f3818a;
            qi.m2813d().m2820h(0L, 52, this.f3818a, null);
            zd.m3741h(zd.this);
        }
    }

    /* renamed from: zd$f */
    public class C0769f {

        /* renamed from: a */
        public String f3820a;

        /* renamed from: b */
        public String f3821b;

        /* renamed from: c */
        public String f3822c;

        /* renamed from: d */
        public String f3823d;

        public C0769f(zd zdVar) {
        }
    }

    public zd() {
        this.f3806a = null;
        this.f3806a = new ArrayList<>(3);
    }

    /* renamed from: h */
    public static /* synthetic */ int m3741h(zd zdVar) {
        int i = zdVar.f3810e;
        zdVar.f3810e = i + 1;
        return i;
    }

    /* renamed from: o */
    public static zd m3742o() {
        if (f3805f == null) {
            f3805f = new zd();
        }
        return f3805f;
    }

    /* renamed from: i */
    public C0769f m3743i(String str, String str2, String str3, String str4) {
        C0769f m3748n = m3748n(str);
        if (m3748n == null) {
            m3748n = new C0769f(this);
            this.f3806a.add(m3748n);
        }
        m3748n.f3820a = str;
        m3748n.f3822c = str4;
        m3748n.f3821b = str2;
        m3748n.f3823d = str3;
        return m3748n;
    }

    /* renamed from: j */
    public void m3744j() {
        this.f3806a.clear();
    }

    /* renamed from: k */
    public boolean m3745k() {
        return m3750q(BrowserActivity.M0().l0().m2075p().mo810b());
    }

    /* renamed from: l */
    public void m3746l() {
        String str;
        String str2 = this.f3809d;
        if (str2 == null || (str = this.f3808c) == null) {
            return;
        }
        if (str2.equals(str)) {
            this.f3806a.clear();
        } else {
            BrowserActivity.M0().r0().postDelayed(new RunnableC0767d(), 200L);
        }
    }

    /* renamed from: m */
    public String m3747m() {
        String str;
        String str2 = null;
        if (this.f3806a.size() > 0) {
            C0769f remove = this.f3806a.remove(0);
            if (remove.f3823d != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", oc.m2537n(remove.f3820a));
                    jSONObject.put("url", remove.f3820a);
                    jSONObject.put("title", remove.f3821b);
                    jSONObject.put("data", remove.f3823d);
                    jSONObject.put("next_url", remove.f3822c);
                    str2 = jSONObject.toString();
                } catch (JSONException unused) {
                }
                String str3 = remove.f3822c;
                if (str3 != null && str3.startsWith("http")) {
                    str = remove.f3822c;
                }
            } else {
                str = remove.f3820a;
            }
            m3753t(str);
        }
        return str2;
    }

    /* renamed from: n */
    public final C0769f m3748n(String str) {
        for (int i = 0; i < this.f3806a.size(); i++) {
            C0769f c0769f = this.f3806a.get(i);
            if (c0769f.f3820a.equals(str)) {
                return c0769f;
            }
        }
        return null;
    }

    /* renamed from: p */
    public boolean m3749p(String str) {
        C0769f m3748n = m3748n(str);
        return (m3748n == null || m3748n.f3823d == null) ? false : true;
    }

    /* renamed from: q */
    public final boolean m3750q(String str) {
        if (str != null) {
            return str.indexOf("article_list_for_xb_readmode") > 0 || str.indexOf("app_users/") > 0;
        }
        return false;
    }

    /* renamed from: r */
    public void m3751r() {
        Log.i("jslog", ">>>>>>>> parse content failed >>>>>>>>>>>>>>>");
        BrowserActivity.M0().runOnUiThread(new RunnableC0765b(this));
    }

    /* renamed from: s */
    public void m3752s() {
        String mo810b = BrowserActivity.M0().l0().m2075p().mo810b();
        this.f3809d = mo810b;
        this.f3808c = mo810b;
        BrowserActivity.M0().i1(he.m1471k().m1490r(), true, 64);
    }

    /* renamed from: t */
    public void m3753t(String str) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0768e(str));
    }

    /* renamed from: u */
    public void m3754u(String str, String str2, String str3) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0764a(str3, str, str2));
    }

    /* renamed from: v */
    public void m3755v(String str) {
        this.f3808c = str;
    }

    /* renamed from: w */
    public void m3756w(String str) {
        this.f3810e = 0;
        m3753t(str);
    }

    /* renamed from: x */
    public void m3757x(String str) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0766c(str));
    }
}

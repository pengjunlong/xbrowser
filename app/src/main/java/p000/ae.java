package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Log;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import java.lang.reflect.Field;
import java.net.BindException;
import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000.jj;

/* loaded from: classes.dex */
public class ae implements jj.InterfaceC0406a {

    /* renamed from: g */
    public static ae f48g;

    /* renamed from: a */
    public Context f49a = null;

    /* renamed from: b */
    public lj f50b = null;

    /* renamed from: c */
    public bj f51c = null;

    /* renamed from: d */
    public mj f52d;

    /* renamed from: e */
    public int f53e;

    /* renamed from: f */
    public int f54f;

    /* renamed from: ae$a */
    public class RunnableC0011a implements Runnable {
        public RunnableC0011a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(ae.this.f49a, "tunnel init error", 0).show();
        }
    }

    /* renamed from: ae$b */
    public class RunnableC0012b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f56a;

        /* renamed from: ae$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ae.this.m76l();
                ae.this.f52d.f2279f = -1;
            }
        }

        public RunnableC0012b(String str) {
            this.f56a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ae.this.f53e == 2) {
                if (this.f56a.indexOf("ENETUNREACH") > 0) {
                    ae aeVar = ae.this;
                    aeVar.f52d.f2279f = -1;
                    aeVar.m76l();
                } else if (this.f56a.indexOf("ECONNREFUSED") > 0) {
                    BrowserActivity.M0().r0().postDelayed(new a(), 200L);
                }
            }
            if (this.f56a.indexOf("ENETUNREACH") > 0) {
                ae.this.m84u();
            }
        }
    }

    public ae() {
        new ArrayList();
        this.f52d = null;
        this.f53e = 0;
        this.f54f = 3;
    }

    /* renamed from: m */
    public static ae m66m() {
        if (f48g == null) {
            f48g = new ae();
        }
        return f48g;
    }

    @Override // p000.gj.InterfaceC0342a
    /* renamed from: a */
    public void mo67a() {
    }

    @Override // p000.ej.InterfaceC0295a
    /* renamed from: b */
    public void mo68b(byte[] bArr, int i) {
        long j = i;
        this.f51c.m356z(j);
        this.f51c.m330B(j);
    }

    @Override // p000.ej.InterfaceC0295a
    /* renamed from: c */
    public void mo69c() {
    }

    @Override // p000.gj.InterfaceC0342a
    /* renamed from: d */
    public void mo70d(byte[] bArr, int i) {
        this.f51c.m329A(i);
    }

    @Override // p000.ej.InterfaceC0295a
    /* renamed from: e */
    public void mo71e() {
    }

    @Override // p000.jj.InterfaceC0406a
    /* renamed from: f */
    public void mo72f(Exception exc) {
        System.out.println("xproxy receive eror:" + exc.toString() + " proxy:" + this.f52d.f2276c + ":" + this.f52d.m2259a());
        lj ljVar = this.f50b;
        if (ljVar != null && ljVar.mo2143b() == -1 && BrowserActivity.M0() != null) {
            BrowserActivity.M0().runOnUiThread(new RunnableC0011a());
        }
        if (exc instanceof BindException) {
            if (this.f54f > 0) {
                this.f52d.f2275b++;
                m75k();
                this.f54f--;
            }
        } else if (exc instanceof ConnectException) {
            BrowserActivity.M0().runOnUiThread(new RunnableC0012b(((ConnectException) exc).getMessage()));
        }
        exc.printStackTrace();
        if (this.f53e == 2) {
            this.f52d.f2279f = -1;
        }
    }

    @Override // p000.gj.InterfaceC0342a
    /* renamed from: g */
    public void mo73g() {
    }

    /* renamed from: j */
    public void m74j(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            m75k();
            if (!z) {
                m81r(null, 0);
            } else {
                m81r("127.0.0.1", this.f52d.f2275b);
                Log.i("xproxy", "use proxy in this request .....");
            }
        }
    }

    /* renamed from: k */
    public void m75k() {
        lj ljVar = this.f50b;
        if (ljVar == null || ljVar.mo2143b() == -1) {
            this.f50b = nj.m2370b().m2372c(this.f52d);
            hj.m1511c().m1515e(nc.m2298A().m2304G());
            hj.m1511c().m1516f(nc.m2298A().m2308K());
            lj ljVar2 = this.f50b;
            if (ljVar2 instanceof oj) {
                ((oj) ljVar2).m2578g(this);
            }
            this.f50b.start();
        }
    }

    /* renamed from: l */
    public void m76l() {
        m74j(false);
        this.f53e = 0;
    }

    /* renamed from: n */
    public boolean m77n() {
        return this.f53e == 2;
    }

    /* renamed from: o */
    public void m78o(Context context) {
        this.f49a = context;
        rd.m2851M().m2879T("xproxy_node_select_strategy", "best").equals("rand");
        this.f51c = cj.m496z().m498B();
        String m2879T = rd.m2851M().m2879T("xproxy_current_config", null);
        if (m2879T != null) {
            this.f52d = m79p(m2879T);
        }
        if (this.f52d == null) {
            mj m80q = m80q("default-proxy", "t.xbext.com", 9999);
            this.f52d = m80q;
            m80q.f2277d = "us";
        }
    }

    /* renamed from: p */
    public final mj m79p(String str) {
        mj mjVar = new mj();
        try {
            JSONObject jSONObject = new JSONObject(str);
            mjVar.f2274a = jSONObject.getString("config_id");
            mjVar.f2276c = jSONObject.getString("proxy_host");
            mjVar.f2281h = jSONObject.getInt("base_port");
            mjVar.f2280g = jSONObject.getInt("server_type");
            mjVar.f2277d = tc.m3093i(jSONObject, "country", "");
            mjVar.f2275b = tc.m3088d(jSONObject, "local_port", 8989);
            return mjVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: q */
    public final mj m80q(String str, String str2, int i) {
        mj mjVar = new mj();
        mjVar.f2274a = str;
        mjVar.f2275b = 8989;
        mjVar.f2276c = str2;
        mjVar.f2281h = i;
        mjVar.f2280g = 1;
        return mjVar;
    }

    /* renamed from: r */
    public final void m81r(String str, int i) {
        if (str != null) {
            System.setProperty("socksProxyHost", str);
            System.setProperty("socksProxyPort", i + "");
        } else {
            System.setProperty("socksProxyHost", "");
            System.setProperty("socksProxyPort", "");
        }
        Log.i("xproxy", ">>>>>> change webivew proxy to " + str + ":" + i);
        try {
            Field declaredField = Class.forName("android.app.Application").getDeclaredField("mLoadedApk");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this.f49a);
            Field declaredField2 = Class.forName("android.app.LoadedApk").getDeclaredField("mReceivers");
            declaredField2.setAccessible(true);
            Iterator it = ((ArrayMap) declaredField2.get(obj)).values().iterator();
            while (it.hasNext()) {
                for (Object obj2 : ((ArrayMap) it.next()).keySet()) {
                    Class<?> cls = obj2.getClass();
                    if (cls.getName().contains("ProxyChangeListener")) {
                        cls.getDeclaredMethod("onReceive", Context.class, Intent.class).invoke(obj2, this.f49a, new Intent("android.intent.action.PROXY_CHANGE"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: s */
    public synchronized void m82s(mj mjVar) {
        m85v(mjVar);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("proxy_host", this.f52d.f2276c);
            jSONObject.put("proxy_port", this.f52d.m2259a());
            jSONObject.put("base_port", mjVar.f2281h);
            jSONObject.put("config_id", this.f52d.f2274a);
            jSONObject.put("country", this.f52d.f2277d);
            jSONObject.put("server_type", this.f52d.f2280g);
            jSONObject.put("local_port", this.f52d.f2275b);
            rd.m2851M().A0("xproxy_current_config", jSONObject.toString());
            if (this.f50b != null) {
                Log.i("xproxy", "Switch proxy to " + mjVar.f2276c + ":" + mjVar.m2259a());
                this.f50b.mo2142a(this.f52d.f2276c, this.f52d.m2259a());
                this.f53e = 2;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m83t() {
        m75k();
        if (this.f52d == null) {
            this.f52d = m80q("google-trans-proxy", "t.xbext.com", 9999);
        }
        nj.m2370b().m2374e(this.f52d);
        m86w(this.f52d);
        this.f53e = 2;
    }

    /* renamed from: u */
    public final void m84u() {
    }

    /* renamed from: v */
    public final void m85v(mj mjVar) {
        this.f52d = mjVar;
    }

    /* renamed from: w */
    public void m86w(mj mjVar) {
        m82s(mjVar);
        m74j(true);
    }
}

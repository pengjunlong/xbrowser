package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.CookieManager;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import p000.nk;

/* loaded from: classes.dex */
public class xb implements vb {

    /* renamed from: c */
    public static xb f3467c;

    /* renamed from: a */
    public lk f3468a = null;

    /* renamed from: b */
    public Handler f3469b = null;

    /* renamed from: xb$a */
    public class C0705a implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0708d f3470a;

        /* renamed from: b */
        public final /* synthetic */ String f3471b;

        /* renamed from: c */
        public final /* synthetic */ int f3472c;

        public C0705a(InterfaceC0708d interfaceC0708d, String str, int i) {
            this.f3470a = interfaceC0708d;
            this.f3471b = str;
            this.f3472c = i;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            InterfaceC0708d interfaceC0708d = this.f3470a;
            if (interfaceC0708d != null) {
                interfaceC0708d.mo93a();
            }
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            if (pkVar.m2705n() == 200) {
                xb.this.m3509o(ee.m1062d().m1063a(this.f3471b, this.f3472c), pkVar, this.f3470a);
            } else {
                InterfaceC0708d interfaceC0708d = this.f3470a;
                if (interfaceC0708d != null) {
                    interfaceC0708d.mo93a();
                }
            }
        }
    }

    /* renamed from: xb$b */
    public class C0706b implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0708d f3474a;

        /* renamed from: b */
        public final /* synthetic */ String f3475b;

        /* renamed from: c */
        public final /* synthetic */ String f3476c;

        /* renamed from: d */
        public final /* synthetic */ String f3477d;

        public C0706b(InterfaceC0708d interfaceC0708d, String str, String str2, String str3) {
            this.f3474a = interfaceC0708d;
            this.f3475b = str;
            this.f3476c = str2;
            this.f3477d = str3;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
            InterfaceC0708d interfaceC0708d = this.f3474a;
            if (interfaceC0708d != null) {
                interfaceC0708d.mo93a();
            }
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            if (pkVar.m2705n() != 200) {
                InterfaceC0708d interfaceC0708d = this.f3474a;
                if (interfaceC0708d != null) {
                    interfaceC0708d.mo93a();
                    return;
                }
                return;
            }
            String m3000q = sc.m3000q(this.f3475b, null, pkVar.m2707p("Content-Type"));
            if (!TextUtils.isEmpty(this.f3476c)) {
                m3000q = this.f3476c;
            }
            String str = this.f3477d + "/" + m3000q;
            if (qc.m2785l(str)) {
                str = qc.m2790q(str);
            }
            xb.this.m3509o(str, pkVar, this.f3474a);
        }
    }

    /* renamed from: xb$c */
    public class C0707c implements uj {

        /* renamed from: a */
        public final /* synthetic */ cc f3479a;

        /* renamed from: b */
        public final /* synthetic */ bc f3480b;

        /* renamed from: c */
        public final /* synthetic */ String f3481c;

        /* renamed from: d */
        public final /* synthetic */ String f3482d;

        /* renamed from: xb$c$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Drawable f3484a;

            public a(Drawable drawable) {
                this.f3484a = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!C0707c.this.f3480b.mo314g(this.f3484a, 3)) {
                    C0707c c0707c = C0707c.this;
                    cc ccVar = c0707c.f3479a;
                    if (ccVar != null) {
                        ccVar.mo400b(c0707c.f3480b);
                        return;
                    }
                    return;
                }
                Log.d("datasource", ">>>> the data source from http:[" + C0707c.this.f3480b.mo309b() + "] + is ok ");
                C0707c c0707c2 = C0707c.this;
                cc ccVar2 = c0707c2.f3479a;
                if (ccVar2 != null) {
                    ccVar2.mo399a(c0707c2.f3480b);
                }
            }
        }

        /* renamed from: xb$c$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f3486a;

            public b(String str) {
                this.f3486a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!C0707c.this.f3480b.mo314g(this.f3486a, 1)) {
                    C0707c c0707c = C0707c.this;
                    cc ccVar = c0707c.f3479a;
                    if (ccVar != null) {
                        ccVar.mo400b(c0707c.f3480b);
                        return;
                    }
                    return;
                }
                Log.d("datasource", ">>>> the data source from http:[" + C0707c.this.f3480b.mo309b() + "] + is ok ");
                C0707c c0707c2 = C0707c.this;
                cc ccVar2 = c0707c2.f3479a;
                if (ccVar2 != null) {
                    ccVar2.mo399a(c0707c2.f3480b);
                }
            }
        }

        public C0707c(cc ccVar, bc bcVar, String str, String str2) {
            this.f3479a = ccVar;
            this.f3480b = bcVar;
            this.f3481c = str;
            this.f3482d = str2;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
            cc ccVar = this.f3479a;
            if (ccVar != null) {
                ccVar.mo400b(this.f3480b);
            }
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            cc ccVar;
            bc<?> bcVar;
            Handler handler;
            Runnable bVar;
            try {
                try {
                    String m3507m = xb.this.m3507m(this.f3481c, pkVar.m2707p("Content-Type"));
                    String m1063a = ee.m1062d().m1063a(this.f3482d, 1);
                    if (m3507m != null) {
                        if (m3507m.indexOf("image/") >= 0) {
                            qc.m2797x(pkVar.m2702k().m2825L(), m1063a);
                            Drawable m1619i = ic.m1611d().m1619i(m1063a, rd.m2851M().f2823X);
                            handler = xb.this.f3469b;
                            bVar = new a(m1619i);
                        } else if (m3507m.indexOf("/json") >= 0) {
                            String m2827Q = pkVar.m2702k().m2827Q();
                            qc.m2797x(m2827Q.getBytes(), m1063a);
                            handler = xb.this.f3469b;
                            bVar = new b(m2827Q);
                        } else if (m3507m.indexOf("text/") >= 0) {
                            String m2827Q2 = pkVar.m2702k().m2827Q();
                            if (pkVar.m2705n() == 200) {
                                qc.m2797x(m2827Q2.getBytes(), m1063a);
                                if (this.f3480b.mo314g(m2827Q2, 5)) {
                                    if (this.f3479a != null) {
                                        this.f3479a.mo399a(this.f3480b);
                                    }
                                } else if (this.f3479a != null) {
                                    ccVar = this.f3479a;
                                    bcVar = this.f3480b;
                                }
                            } else if (this.f3479a != null) {
                                ccVar = this.f3479a;
                                bcVar = this.f3480b;
                            }
                            ccVar.mo400b(bcVar);
                        }
                        handler.post(bVar);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (this.f3479a != null) {
                        this.f3479a.mo400b(this.f3480b);
                    }
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: xb$d */
    public interface InterfaceC0708d {
        /* renamed from: a */
        void mo93a();

        /* renamed from: b */
        void mo94b(String str, String str2);
    }

    /* renamed from: l */
    public static xb m3499l() {
        if (f3467c == null) {
            f3467c = new xb();
        }
        return f3467c;
    }

    @Override // p000.vb
    /* renamed from: a */
    public void mo57a(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        bc<?> m962j = dc.m953e().m962j(str);
        if (m962j == null) {
            return;
        }
        if (m962j.mo313f() != null && ccVar != null && z) {
            ccVar.mo399a(m962j);
            return;
        }
        String m1063a = ee.m1062d().m1063a(str, 1);
        if (!z || !qc.m2785l(m1063a) || hashMap != null) {
            String m3506k = hashMap == null ? str : m3506k(str, hashMap);
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(m3506k);
            this.f3468a.m2170z(c0490b.m2397g()).m3137e(new C0707c(ccVar, m962j, m3506k, str));
            return;
        }
        if (!m962j.mo314g(m962j.mo312e() == 3 ? ic.m1611d().m1619i(m1063a, rd.m2851M().f2823X) : qc.m2794u(m1063a), m962j.mo312e())) {
            if (ccVar != null) {
                ccVar.mo400b(m962j);
            }
            qc.m2782i(m1063a);
        } else if (ccVar != null) {
            ccVar.mo399a(m962j);
        }
        Log.d("datasource", ">>>> do load resource from cache :" + str);
    }

    /* renamed from: e */
    public void m3500e(String str, String str2, InterfaceC0708d interfaceC0708d) {
        m3502g(str, null, null, str2, null, interfaceC0708d);
    }

    /* renamed from: f */
    public void m3501f(String str, String str2, String str3, InterfaceC0708d interfaceC0708d) {
        m3502g(str, null, null, str2, str3, interfaceC0708d);
    }

    /* renamed from: g */
    public void m3502g(String str, String str2, String str3, String str4, String str5, InterfaceC0708d interfaceC0708d) {
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        if (str4.startsWith("http")) {
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(str4);
            if (str3 == null) {
                rd.m2851M();
                str3 = rd.H0;
            }
            c0490b.m2396f("User-Agent", str3);
            if (str2 != null) {
                if (str2.indexOf("pixivic.com") <= 0) {
                    str2.indexOf("pixiv.net");
                }
                c0490b.m2396f("Referer", str2);
                String cookie = CookieManager.getInstance().getCookie(str2);
                if (cookie != null) {
                    c0490b.m2396f("Cookie", cookie);
                }
            }
            this.f3468a.m2170z(c0490b.m2397g()).m3137e(new C0706b(interfaceC0708d, str4, str5, str));
            return;
        }
        if (str4.startsWith("data:image/")) {
            String[] m3002s = sc.m3002s(str4);
            if (m3002s.length <= 0) {
                if (interfaceC0708d != null) {
                    interfaceC0708d.mo93a();
                    return;
                }
                return;
            }
            String str6 = m3002s[0];
            String str7 = m3002s[1];
            String str8 = m3002s[2];
            if (str7 == null || !str7.equals("base64")) {
                return;
            }
            String str9 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + sc.m3000q(str4, null, str6);
            qc.m2775b(str9);
            qc.m2797x(Base64.decode(str8, 0), str9);
            if (interfaceC0708d != null) {
                interfaceC0708d.mo94b(str9, str6);
            }
        }
    }

    /* renamed from: h */
    public void m3503h(String str) {
        m3504i(str, null);
    }

    /* renamed from: i */
    public void m3504i(String str, InterfaceC0708d interfaceC0708d) {
        m3505j(str, interfaceC0708d, 9);
    }

    /* renamed from: j */
    public void m3505j(String str, InterfaceC0708d interfaceC0708d, int i) {
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str);
        String m2868G = rd.m2851M().m2868G();
        if (TextUtils.isEmpty(m2868G)) {
            m2868G = rd.H0;
        }
        c0490b.m2396f("User-Agent", m2868G);
        this.f3468a.m2170z(c0490b.m2397g()).m3137e(new C0705a(interfaceC0708d, str, i));
    }

    /* renamed from: k */
    public final String m3506k(String str, HashMap<String, Object> hashMap) {
        try {
            for (String str2 : hashMap.keySet()) {
                str = str.replaceAll("%" + str2 + "%", URLEncoder.encode((String) hashMap.get(str2), "UTF-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    /* renamed from: m */
    public final String m3507m(String str, String str2) {
        return (!str.equals("http://top.baidu.com/mobile_v2/buzz/hotspot") && str.indexOf("http://suggestion.baidu.com/su") < 0) ? str2 : "application/json";
    }

    /* renamed from: n */
    public xb m3508n(Context context) {
        nc.m2298A().m2319d();
        lk lkVar = new lk();
        this.f3468a = lkVar;
        lkVar.m2144A(Arrays.asList(mk.HTTP_1_1));
        this.f3469b = new Handler();
        return this;
    }

    /* renamed from: o */
    public final void m3509o(String str, pk pkVar, InterfaceC0708d interfaceC0708d) {
        qc.m2775b(str);
        String m2707p = pkVar.m2707p("Content-Type");
        InputStream m2824K = pkVar.m2702k().m2824K();
        FileOutputStream fileOutputStream = new FileOutputStream(str, true);
        try {
            try {
                try {
                    byte[] bArr = new byte[8192];
                    boolean z = false;
                    while (true) {
                        int read = m2824K.read(bArr);
                        if (read == -1 || Thread.currentThread().isInterrupted()) {
                            break;
                        }
                        if (TextUtils.isEmpty(m2707p) && !z) {
                            byte[] bArr2 = new byte[4];
                            System.arraycopy(bArr, 0, bArr2, 0, 4);
                            m2707p = qc.m2791r(bArr2);
                            z = true;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    if (interfaceC0708d != null) {
                        interfaceC0708d.mo94b(str, m2707p);
                    }
                    if (m2824K != null) {
                        m2824K.close();
                    }
                } catch (Throwable th) {
                    if (m2824K != null) {
                        try {
                            m2824K.close();
                        } catch (IOException unused) {
                            pkVar.m2702k().close();
                            throw th;
                        }
                    }
                    fileOutputStream.close();
                    pkVar.m2702k().close();
                    throw th;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (interfaceC0708d != null) {
                    interfaceC0708d.mo93a();
                }
                if (m2824K != null) {
                    m2824K.close();
                }
            }
            fileOutputStream.close();
        } catch (IOException unused2) {
        }
        pkVar.m2702k().close();
    }
}

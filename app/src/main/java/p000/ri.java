package p000;

import com.mmbox.xbrowser.BrowserActivity;
import java.io.IOException;
import p000.nk;

/* loaded from: classes.dex */
public class ri extends ki {

    /* renamed from: ri$a */
    public class C0568a implements uj {

        /* renamed from: ri$a$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f2864a;

            public a(C0568a c0568a, String str) {
                this.f2864a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                zh.m3761K().g0(this.f2864a, false);
                zh.m3761K().o0();
            }
        }

        public C0568a(ri riVar) {
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            if (pkVar.m2707p("Content-Type").startsWith("image/")) {
                String m3769F = zh.m3761K().m3769F();
                qc.m2797x(pkVar.m2702k().m2825L(), m3769F);
                BrowserActivity.M0().runOnUiThread(new a(this, m3769F));
            }
        }
    }

    /* renamed from: ri$b */
    public class C0569b implements uj {

        /* renamed from: a */
        public final /* synthetic */ String f2865a;

        public C0569b(ri riVar, String str) {
            this.f2865a = str;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            try {
                String m2707p = pkVar.m2707p("Content-Type");
                if (m2707p != null && m2707p.startsWith("image/")) {
                    qc.m2797x(pkVar.m2702k().m2825L(), this.f2865a);
                }
                pkVar.m2702k().close();
            } catch (Exception unused) {
            }
        }
    }

    @Override // p000.ki
    /* renamed from: a */
    public boolean mo1927a(int i, String str, Object obj) {
        if (i == 50) {
            String str2 = (String) obj;
            if (uh.s0().B0(sc.m3003t(str2))) {
                String m1063a = ee.m1062d().m1063a(ee.m1062d().m1063a(str2, 0), 1);
                if (!qc.m2785l(m1063a)) {
                    m2911g(str, m1063a);
                }
            }
        } else if (i == 51) {
            m2910f(he.m1471k().m1488p() + "/" + str);
        }
        return true;
    }

    /* renamed from: f */
    public final void m2910f(String str) {
        lk lkVar = new lk();
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str);
        lkVar.m2170z(c0490b.m2397g()).m3137e(new C0568a(this));
    }

    /* renamed from: g */
    public final void m2911g(String str, String str2) {
        lk lkVar = new lk();
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str);
        lkVar.m2170z(c0490b.m2397g()).m3137e(new C0569b(this, str2));
    }
}

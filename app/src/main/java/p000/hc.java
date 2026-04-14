package p000;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import p000.nk;

/* loaded from: classes.dex */
public class hc {

    /* renamed from: a */
    public static hc f1593a;

    /* renamed from: hc$a */
    public class C0362a implements uj {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0363b f1594a;

        public C0362a(hc hcVar, InterfaceC0363b interfaceC0363b) {
            this.f1594a = interfaceC0363b;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            InterfaceC0363b interfaceC0363b = this.f1594a;
            if (interfaceC0363b != null) {
                interfaceC0363b.mo687a(-1);
            }
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            InterfaceC0363b interfaceC0363b = this.f1594a;
            if (interfaceC0363b != null) {
                interfaceC0363b.mo687a(0);
            }
        }
    }

    /* renamed from: hc$b */
    public interface InterfaceC0363b {
        /* renamed from: a */
        void mo687a(int i);

        /* renamed from: b */
        void mo688b();
    }

    /* renamed from: a */
    public static hc m1469a() {
        if (f1593a == null) {
            f1593a = new hc();
        }
        return f1593a;
    }

    /* renamed from: b */
    public void m1470b(String str, String str2, String str3, String str4, InterfaceC0363b interfaceC0363b) {
        lk lkVar = new lk();
        if (interfaceC0363b != null) {
            interfaceC0363b.mo688b();
        }
        File file = new File(str);
        kk kkVar = new kk();
        kkVar.m1941h(kk.f2042f);
        qc.m2784k(str);
        if (TextUtils.isEmpty(str3)) {
            str3 = sc.m2994k(str);
        }
        jk m1824c = jk.m1824c(str3);
        if (str2 == null) {
            str2 = qc.m2784k(str);
        }
        kkVar.m1938d("file_name", str2, ok.m2579c(m1824c, file));
        ok m1940g = kkVar.m1940g();
        nk.C0490b c0490b = new nk.C0490b();
        c0490b.m2403m(str4);
        c0490b.m2400j(m1940g);
        lkVar.m2170z(c0490b.m2397g()).m3137e(new C0362a(this, interfaceC0363b));
    }
}

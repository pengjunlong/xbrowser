package p000;

import android.graphics.drawable.Drawable;
import com.mmbox.xbrowser.BrowserActivity;
import p000.xb;

/* loaded from: classes.dex */
public class ec {

    /* renamed from: a */
    public static ec f1186a;

    /* renamed from: ec$a */
    public class C0286a implements xb.InterfaceC0708d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0287b f1187a;

        /* renamed from: ec$a$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f1188a;

            public a(String str) {
                this.f1188a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0286a.this.f1187a.mo471a(ic.m1611d().m1619i(this.f1188a, rd.m2851M().f2823X));
            }
        }

        public C0286a(ec ecVar, InterfaceC0287b interfaceC0287b) {
            this.f1187a = interfaceC0287b;
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: a */
        public void mo93a() {
            this.f1187a.mo472b();
        }

        @Override // p000.xb.InterfaceC0708d
        /* renamed from: b */
        public void mo94b(String str, String str2) {
            BrowserActivity.M0().runOnUiThread(new a(str));
        }
    }

    /* renamed from: ec$b */
    public interface InterfaceC0287b {
        /* renamed from: a */
        void mo471a(Drawable drawable);

        /* renamed from: b */
        void mo472b();
    }

    /* renamed from: a */
    public static ec m1059a() {
        if (f1186a == null) {
            f1186a = new ec();
        }
        return f1186a;
    }

    /* renamed from: b */
    public void m1060b(String str, InterfaceC0287b interfaceC0287b) {
        xb.m3499l().m3504i(str, new C0286a(this, interfaceC0287b));
    }
}

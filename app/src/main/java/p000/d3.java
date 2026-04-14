package p000;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.instantapps.InstantApps;
import p000.e3;

/* loaded from: classes.dex */
public final class d3 extends ta<c3> {

    /* renamed from: j */
    public f3 f917j;

    /* renamed from: k */
    public boolean f918k;

    /* renamed from: l */
    public String f919l;

    /* renamed from: m */
    public String f920m;

    /* renamed from: n */
    public va<e3> f921n;

    /* renamed from: d3$a */
    public class C0227a implements va<e3> {

        /* renamed from: d3$a$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ e3 f923c;

            public a(e3 e3Var) {
                this.f923c = e3Var;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                if (d3.this.f919l == null && this.f923c.f1146a.equals(e3.EnumC0282a.CREATED)) {
                    d3.this.f919l = this.f923c.f1148c.get().getClass().getName();
                    d3.this.m925E();
                    d3.this.f917j.m3071v(d3.this.f921n);
                }
            }
        }

        public C0227a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(e3 e3Var) {
            d3.this.mo395l(new a(e3Var));
        }
    }

    /* renamed from: d3$b */
    public class C0228b extends x5 {
        public C0228b() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            Context m2766a = q3.m2766a();
            if (m2766a == null) {
                v4.m3280c(6, "InstantAppProvider", "Context is null");
                return;
            }
            try {
                Class.forName("com.google.android.instantapps.InstantApps");
                d3.this.f918k = InstantApps.isInstantApp(m2766a);
                v4.m3280c(3, "InstantAppProvider", "isInstantApp: " + String.valueOf(d3.this.f918k));
            } catch (ClassNotFoundException unused) {
                v4.m3280c(3, "InstantAppProvider", "isInstantApps dependency is not added");
            }
            d3.this.m925E();
        }
    }

    public d3(f3 f3Var) {
        super("InstantAppProvider");
        C0227a c0227a = new C0227a();
        this.f921n = c0227a;
        this.f917j = f3Var;
        f3Var.mo37s(c0227a);
    }

    /* renamed from: D */
    public final String m924D() {
        if (this.f918k) {
            return !TextUtils.isEmpty(this.f920m) ? this.f920m : this.f919l;
        }
        return null;
    }

    /* renamed from: E */
    public final void m925E() {
        if (this.f918k && m924D() == null) {
            v4.m3280c(3, "InstantAppProvider", "Fetching instant app name");
        } else {
            boolean z = this.f918k;
            m3070t(new c3(z, z ? m924D() : null));
        }
    }

    @Override // p000.ta
    /* renamed from: u */
    public final void mo926u() {
        mo395l(new C0228b());
    }
}

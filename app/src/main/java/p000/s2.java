package p000;

import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailability;
import p000.s3.C0588c;

/* loaded from: classes.dex */
public final class s2 extends ta<t2> {

    /* renamed from: j */
    public String f2894j;

    /* renamed from: k */
    public boolean f2895k;

    /* renamed from: l */
    public boolean f2896l;

    /* renamed from: m */
    public c3 f2897m;

    /* renamed from: n */
    public va<c3> f2898n;

    /* renamed from: o */
    public d3 f2899o;

    /* renamed from: p */
    public xa f2900p;

    /* renamed from: q */
    public va<ya> f2901q;

    /* renamed from: s2$a */
    public class C0582a implements va<c3> {

        /* renamed from: s2$a$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ c3 f2903c;

            public a(c3 c3Var) {
                this.f2903c = c3Var;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                v4.m3280c(3, "FlurryProvider", "isInstantApp: " + this.f2903c.f268a);
                s2.this.f2897m = this.f2903c;
                s2.m2968y(s2.this);
                s2.this.f2899o.m3071v(s2.this.f2898n);
            }
        }

        public C0582a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(c3 c3Var) {
            s2.this.mo395l(new a(c3Var));
        }
    }

    /* renamed from: s2$b */
    public class C0583b implements va<ya> {
        public C0583b() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo927a(ya yaVar) {
            s2.m2968y(s2.this);
        }
    }

    /* renamed from: s2$c */
    public class C0584c extends x5 {
        public C0584c() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            s2.m2965C(s2.this);
            s2.m2968y(s2.this);
        }
    }

    /* renamed from: s2$d */
    public enum EnumC0585d {
        UNAVAILABLE(-2),
        UNKNOWN(-1),
        SUCCESS(0),
        SERVICE_MISSING(1),
        SERVICE_UPDATING(2),
        SERVICE_VERSION_UPDATE_REQUIRED(3),
        SERVICE_DISABLED(4),
        SERVICE_INVALID(5);


        /* renamed from: a */
        public int f2916a;

        EnumC0585d(int i) {
            this.f2916a = i;
        }
    }

    public s2(d3 d3Var, xa xaVar) {
        super("FlurryProvider");
        this.f2895k = false;
        this.f2896l = false;
        this.f2898n = new C0582a();
        this.f2901q = new C0583b();
        this.f2899o = d3Var;
        d3Var.mo37s(this.f2898n);
        this.f2900p = xaVar;
        xaVar.mo37s(this.f2901q);
    }

    /* renamed from: B */
    public static EnumC0585d m2964B() {
        try {
            int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(q3.m2766a());
            return isGooglePlayServicesAvailable != 0 ? isGooglePlayServicesAvailable != 1 ? isGooglePlayServicesAvailable != 2 ? isGooglePlayServicesAvailable != 3 ? isGooglePlayServicesAvailable != 9 ? isGooglePlayServicesAvailable != 18 ? EnumC0585d.UNAVAILABLE : EnumC0585d.SERVICE_UPDATING : EnumC0585d.SERVICE_INVALID : EnumC0585d.SERVICE_DISABLED : EnumC0585d.SERVICE_VERSION_UPDATE_REQUIRED : EnumC0585d.SERVICE_MISSING : EnumC0585d.SUCCESS;
        } catch (Exception | NoClassDefFoundError unused) {
            v4.m3280c(3, "FlurryProvider", "Error retrieving Google Play Services Availability. This probably means google play services is unavailable.");
            return EnumC0585d.UNAVAILABLE;
        }
    }

    /* renamed from: C */
    public static /* synthetic */ void m2965C(s2 s2Var) {
        if (TextUtils.isEmpty(s2Var.f2894j)) {
            v4.m3280c(6, "FlurryProvider", "Streaming API Key is invalid");
            return;
        }
        int m1450e = h6.m1450e("prev_streaming_api_key", 0);
        int hashCode = h6.m1452g("api_key", "").hashCode();
        int hashCode2 = s2Var.f2894j.hashCode();
        if (m1450e == hashCode2 || hashCode == hashCode2) {
            return;
        }
        v4.m3280c(3, "FlurryProvider", "Streaming API key is refreshed");
        h6.m1447b("prev_streaming_api_key", hashCode2);
        s3 s3Var = ua.m3178a().f3158k;
        v4.m3280c(3, "ReportingProvider", "Reset initial timestamp.");
        s3Var.mo395l(s3Var.new C0588c());
    }

    /* renamed from: y */
    public static /* synthetic */ void m2968y(s2 s2Var) {
        if (TextUtils.isEmpty(s2Var.f2894j) || s2Var.f2897m == null) {
            return;
        }
        s2Var.m3070t(new t2(b4.m289a().m291b(), s2Var.f2895k, m2964B(), s2Var.f2897m));
    }
}

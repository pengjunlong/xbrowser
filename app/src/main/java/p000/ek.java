package p000;

/* loaded from: classes.dex */
public final class ek {

    /* renamed from: b */
    public static final jk f1211b = jk.m1824c("application/x-www-form-urlencoded");

    /* renamed from: a */
    public final um f1212a = new um();

    /* renamed from: a */
    public ek m1088a(String str, String str2) {
        if (this.f1212a.m3247Y() > 0) {
            this.f1212a.f0(38);
        }
        hk.m1524g(this.f1212a, str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, true, true);
        this.f1212a.f0(61);
        hk.m1524g(this.f1212a, str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, true, true);
        return this;
    }

    /* renamed from: b */
    public ok m1089b() {
        return ok.m2581e(f1211b, this.f1212a.m3248Z());
    }
}

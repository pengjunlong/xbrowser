package p000;

/* loaded from: classes.dex */
public final class wj {

    /* renamed from: a */
    public final String f3399a;

    /* renamed from: b */
    public final String f3400b;

    public wj(String str, String str2) {
        this.f3399a = str;
        this.f3400b = str2;
    }

    /* renamed from: a */
    public String m3463a() {
        return this.f3400b;
    }

    /* renamed from: b */
    public String m3464b() {
        return this.f3399a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof wj) {
            wj wjVar = (wj) obj;
            if (al.m129h(this.f3399a, wjVar.f3399a) && al.m129h(this.f3400b, wjVar.f3400b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f3400b;
        int hashCode = (899 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3399a;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f3399a + " realm=\"" + this.f3400b + "\"";
    }
}

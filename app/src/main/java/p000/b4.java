package p000;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class b4 {

    /* renamed from: c */
    public static b4 f192c;

    /* renamed from: a */
    public String f193a;

    /* renamed from: b */
    public String f194b;

    /* renamed from: a */
    public static b4 m289a() {
        if (f192c == null) {
            f192c = new b4();
        }
        return f192c;
    }

    /* renamed from: d */
    public static boolean m290d() {
        return u4.m3170a() == 0;
    }

    /* renamed from: b */
    public final String m291b() {
        if (TextUtils.isEmpty(this.f193a)) {
            m292c();
        }
        v4.m3280c(3, "APIKeyProvider", "Getting streaming apikey: " + this.f193a);
        return this.f193a;
    }

    /* renamed from: c */
    public final void m292c() {
        if (TextUtils.isEmpty(this.f193a)) {
            this.f193a = this.f194b;
            if (!m290d()) {
                this.f193a += "0";
            }
            v4.m3280c(3, "APIKeyProvider", "Generating a streaming apikey: " + this.f193a);
        }
    }
}

package p000;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class cb {

    /* renamed from: c */
    public static SimpleDateFormat f304c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);

    /* renamed from: a */
    public String f305a;

    /* renamed from: b */
    public long f306b;

    public cb(String str, long j) {
        this.f305a = str;
        this.f306b = j;
    }

    public final String toString() {
        return f304c.format(Long.valueOf(this.f306b)) + ": " + this.f305a + "\n";
    }
}

package p000;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class m4 {

    /* renamed from: a */
    public final File f2211a;

    /* renamed from: b */
    public boolean f2212b;

    /* renamed from: c */
    public String f2213c;

    public m4() {
        this(q3.m2766a());
    }

    public m4(Context context) {
        this.f2211a = context.getFileStreamPath(".flurryinstallreceiver.");
        v4.m3280c(3, "InstallLogger", "Referrer file name if it exists:  " + this.f2211a);
    }

    /* renamed from: a */
    public final synchronized Map<String, List<String>> m2224a() {
        if (!this.f2212b) {
            this.f2212b = true;
            v4.m3280c(4, "InstallLogger", "Loading referrer info from file: " + this.f2211a.getAbsolutePath());
            String m3062g = t5.m3062g(this.f2211a);
            v4.m3282e("InstallLogger", "Referrer file contents: ".concat(String.valueOf(m3062g)));
            m2226c(m3062g);
        }
        return n4.m2286a(this.f2213c);
    }

    /* renamed from: b */
    public final synchronized void m2225b(String str) {
        this.f2212b = true;
        m2226c(str);
        t5.m3057b(this.f2211a, this.f2213c);
    }

    /* renamed from: c */
    public final void m2226c(String str) {
        if (str == null) {
            return;
        }
        this.f2213c = str;
    }
}

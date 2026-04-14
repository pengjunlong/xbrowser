package p000;

import android.os.SystemClock;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract class ha implements ka {

    /* renamed from: c */
    public ja f1588c;

    /* renamed from: a */
    public long f1586a = System.currentTimeMillis();

    /* renamed from: b */
    public long f1587b = SystemClock.elapsedRealtime();

    /* renamed from: d */
    public boolean f1589d = true;

    public ha(ja jaVar) {
        this.f1588c = jaVar;
    }

    @Override // p000.ka
    /* renamed from: b */
    public final ja mo1454b() {
        return this.f1588c;
    }

    @Override // p000.ka
    /* renamed from: c */
    public final String mo1455c() {
        try {
            return this.f1588c.mo54a().toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // p000.ka
    /* renamed from: d */
    public final long mo1456d() {
        return this.f1587b;
    }

    @Override // p000.ka
    /* renamed from: e */
    public final long mo1457e() {
        return this.f1586a;
    }

    @Override // p000.ka
    /* renamed from: f */
    public final boolean mo1458f() {
        return this.f1589d;
    }

    @Override // p000.ka
    /* renamed from: g */
    public final byte mo1459g() {
        return (byte) ((!this.f1589d ? 1 : 0) | 128);
    }
}

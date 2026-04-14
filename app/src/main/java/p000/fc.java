package p000;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes.dex */
public class fc {

    /* renamed from: c */
    public static fc f1298c;

    /* renamed from: a */
    public AudioManager f1299a;

    /* renamed from: b */
    public int f1300b = 3;

    /* renamed from: b */
    public static fc m1166b() {
        if (f1298c == null) {
            f1298c = new fc();
        }
        return f1298c;
    }

    /* renamed from: a */
    public int m1167a() {
        return (m1168c() * 100) / m1169d();
    }

    /* renamed from: c */
    public int m1168c() {
        return this.f1299a.getStreamVolume(this.f1300b);
    }

    /* renamed from: d */
    public int m1169d() {
        return this.f1299a.getStreamMaxVolume(this.f1300b);
    }

    /* renamed from: e */
    public void m1170e(Context context) {
        this.f1299a = (AudioManager) context.getSystemService("audio");
    }

    /* renamed from: f */
    public int m1171f(int i) {
        double m1169d = i * m1169d();
        Double.isNaN(m1169d);
        int ceil = (int) Math.ceil(m1169d * 0.01d);
        if (ceil <= 0) {
            ceil = 0;
        }
        if (ceil >= 100) {
            ceil = 100;
        }
        this.f1299a.setStreamVolume(this.f1300b, ceil, 0);
        return m1167a();
    }
}

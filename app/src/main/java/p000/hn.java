package p000;

/* loaded from: classes.dex */
public final class hn {

    /* renamed from: a */
    public static gn f1667a;

    /* renamed from: b */
    public static long f1668b;

    /* renamed from: a */
    public static void m1578a(gn gnVar) {
        if (gnVar.f1571f != null || gnVar.f1572g != null) {
            throw new IllegalArgumentException();
        }
        if (gnVar.f1569d) {
            return;
        }
        synchronized (hn.class) {
            if (f1668b + 2048 > 65536) {
                return;
            }
            f1668b += 2048;
            gnVar.f1571f = f1667a;
            gnVar.f1568c = 0;
            gnVar.f1567b = 0;
            f1667a = gnVar;
        }
    }

    /* renamed from: b */
    public static gn m1579b() {
        synchronized (hn.class) {
            if (f1667a == null) {
                return new gn();
            }
            gn gnVar = f1667a;
            f1667a = gnVar.f1571f;
            gnVar.f1571f = null;
            f1668b -= 2048;
            return gnVar;
        }
    }
}

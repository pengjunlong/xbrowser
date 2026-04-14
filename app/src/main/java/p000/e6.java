package p000;

/* loaded from: classes.dex */
public final class e6 {

    /* renamed from: d */
    public static e6 f1171d;

    /* renamed from: a */
    public l6 f1172a = new l6();

    /* renamed from: b */
    public pa f1173b;

    /* renamed from: c */
    public la f1174c;

    public e6() {
        int m3170a = u4.m3170a();
        this.f1174c = (m3170a == 0 || m3170a == 2) ? u4.m3172c() ? new d6() : new b6() : null;
        this.f1173b = new pa(this.f1174c);
    }

    /* renamed from: a */
    public static synchronized e6 m1041a() {
        e6 e6Var;
        synchronized (e6.class) {
            if (f1171d == null) {
                f1171d = new e6();
            }
            e6Var = f1171d;
        }
        return e6Var;
    }

    /* renamed from: b */
    public final void m1042b(ka kaVar) {
        if (kaVar != null) {
            this.f1172a.m2042a(kaVar);
        } else {
            v4.m3280c(5, "StreamingManager", "sendFrameToStreaming failed -- message is null");
        }
    }
}

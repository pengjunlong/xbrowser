package p000;

/* loaded from: classes.dex */
public final class c4 {

    /* renamed from: a */
    public static c4 f270a;

    /* renamed from: a */
    public static synchronized c4 m388a() {
        c4 c4Var;
        synchronized (c4.class) {
            if (f270a == null) {
                f270a = new c4();
            }
            c4Var = f270a;
        }
        return c4Var;
    }
}

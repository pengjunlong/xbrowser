package p000;

/* loaded from: classes.dex */
public final class l9 extends ha {
    public l9(ja jaVar) {
        super(jaVar);
    }

    /* renamed from: h */
    public static l9 m2045h() {
        long m1451f = h6.m1451f("frame.counter", 0L) + 1;
        h6.m1448c("frame.counter", m1451f);
        return new l9(new m9(m1451f));
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.FRAME_COUNTER;
    }
}

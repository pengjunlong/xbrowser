package p000;

/* loaded from: classes.dex */
public final class dm extends qk {

    /* renamed from: a */
    public final gk f1111a;

    /* renamed from: b */
    public final wm f1112b;

    public dm(gk gkVar, wm wmVar) {
        this.f1111a = gkVar;
        this.f1112b = wmVar;
    }

    @Override // p000.qk
    /* renamed from: N */
    public long mo1000N() {
        return cm.m544c(this.f1111a);
    }

    @Override // p000.qk
    /* renamed from: O */
    public jk mo1001O() {
        String m1364a = this.f1111a.m1364a("Content-Type");
        if (m1364a != null) {
            return jk.m1824c(m1364a);
        }
        return null;
    }

    @Override // p000.qk
    /* renamed from: P */
    public wm mo1002P() {
        return this.f1112b;
    }
}

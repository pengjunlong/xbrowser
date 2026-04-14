package p000;

/* loaded from: classes.dex */
public final class n3 extends ta<m3> {

    /* renamed from: j */
    public String f2295j;

    /* renamed from: k */
    public boolean f2296k;

    /* renamed from: l */
    public xa f2297l;

    /* renamed from: m */
    public va<ya> f2298m;

    /* renamed from: n3$a */
    public class C0475a implements va<ya> {
        public C0475a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(ya yaVar) {
            n3 n3Var = n3.this;
            n3Var.m3070t(new m3(n3Var.f2295j, n3.this.f2296k));
        }
    }

    /* renamed from: n3$b */
    public class C0476b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f2300c;

        /* renamed from: d */
        public final /* synthetic */ m3 f2301d;

        public C0476b(n3 n3Var, va vaVar, m3 m3Var) {
            this.f2300c = vaVar;
            this.f2301d = m3Var;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            this.f2300c.mo927a(this.f2301d);
        }
    }

    public n3(xa xaVar) {
        super("NotificationProvider");
        this.f2296k = false;
        C0475a c0475a = new C0475a();
        this.f2298m = c0475a;
        this.f2297l = xaVar;
        xaVar.mo37s(c0475a);
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<m3> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0476b(this, vaVar, new m3(this.f2295j, this.f2296k)));
    }
}

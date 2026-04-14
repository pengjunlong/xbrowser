package p000;

/* loaded from: classes.dex */
public final class z3 extends ta<y3> {

    /* renamed from: j */
    public c3 f3756j;

    /* renamed from: k */
    public s3 f3757k;

    /* renamed from: l */
    public d3 f3758l;

    /* renamed from: m */
    public va<r3> f3759m;

    /* renamed from: n */
    public va<c3> f3760n;

    /* renamed from: z3$a */
    public class C0749a implements va<r3> {

        /* renamed from: z3$a$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ r3 f3762c;

            public a(r3 r3Var) {
                this.f3762c = r3Var;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                z3.this.m3070t(this.f3762c.f2777e.equals(t3.SESSION_START) ? new y3(true, z3.this.f3756j) : new y3(false, z3.this.f3756j));
            }
        }

        public C0749a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(r3 r3Var) {
            z3.this.mo395l(new a(r3Var));
        }
    }

    /* renamed from: z3$b */
    public class C0750b implements va<c3> {

        /* renamed from: z3$b$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ c3 f3765c;

            public a(c3 c3Var) {
                this.f3765c = c3Var;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                v4.m3280c(3, "SessionPropertyProvider", "Receive instant app data");
                z3.this.f3756j = this.f3765c;
            }
        }

        public C0750b() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(c3 c3Var) {
            z3.this.mo395l(new a(c3Var));
        }
    }

    public z3(s3 s3Var, d3 d3Var) {
        super("SessionPropertyProvider");
        this.f3759m = new C0749a();
        this.f3760n = new C0750b();
        this.f3757k = s3Var;
        s3Var.mo37s(this.f3759m);
        this.f3758l = d3Var;
        d3Var.mo37s(this.f3760n);
    }
}

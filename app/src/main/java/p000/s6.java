package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.p6;

/* loaded from: classes.dex */
public final class s6 extends u6 {

    /* renamed from: m */
    public List<b7> f2937m;

    /* renamed from: n */
    public a7 f2938n;

    /* renamed from: s6$a */
    public class C0593a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f2939c;

        public C0593a(ka kaVar) {
            this.f2939c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            s6.m2980w(s6.this, this.f2939c);
            s6.this.m3176u(this.f2939c);
        }
    }

    /* renamed from: s6$b */
    public class C0594b implements a7 {
        public C0594b() {
        }

        @Override // p000.a7
        /* renamed from: a */
        public final void mo51a(Runnable runnable) {
            s6.this.mo395l(runnable);
        }

        @Override // p000.a7
        /* renamed from: b */
        public final void mo52b(ka kaVar) {
            s6.this.mo2611e(kaVar);
        }

        @Override // p000.a7
        /* renamed from: c */
        public final void mo53c(ka kaVar) {
            s6.this.m3176u(kaVar);
        }
    }

    /* renamed from: s6$c */
    public class C0595c extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f2942c;

        public C0595c(ka kaVar) {
            this.f2942c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            s6.m2980w(s6.this, this.f2942c);
        }
    }

    public s6(p6 p6Var) {
        super("PolicyModule", p6Var);
        this.f2938n = new C0594b();
        ArrayList arrayList = new ArrayList();
        this.f2937m = arrayList;
        arrayList.add(new d7(this.f2938n));
    }

    /* renamed from: w */
    public static /* synthetic */ void m2980w(s6 s6Var, ka kaVar) {
        Iterator<b7> it = s6Var.f2937m.iterator();
        while (it.hasNext()) {
            it.next().mo305b(kaVar);
        }
    }

    @Override // p000.u6
    /* renamed from: b */
    public final void mo2227b(ka kaVar) {
        mo395l(new C0593a(kaVar));
    }

    @Override // p000.u6, p000.p6
    /* renamed from: c */
    public final p6.EnumC0517a mo2483c(ka kaVar) {
        mo395l(new C0595c(kaVar));
        return super.mo2483c(kaVar);
    }
}

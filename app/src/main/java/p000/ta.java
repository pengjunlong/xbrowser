package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000.a6;

/* loaded from: classes.dex */
public class ta<T> extends c6 {

    /* renamed from: i */
    public Set<va<T>> f3031i;

    /* renamed from: ta$a */
    public class C0613a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f3032c;

        public C0613a(va vaVar) {
            this.f3032c = vaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ta.this.f3031i.add(this.f3032c);
        }
    }

    /* renamed from: ta$b */
    public class C0614b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f3034c;

        public C0614b(va vaVar) {
            this.f3034c = vaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ta.this.f3031i.remove(this.f3034c);
        }
    }

    /* renamed from: ta$c */
    public class C0615c extends x5 {

        /* renamed from: c */
        public final /* synthetic */ Object f3036c;

        /* renamed from: ta$c$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ va f3038c;

            public a(va vaVar) {
                this.f3038c = vaVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                this.f3038c.mo927a(C0615c.this.f3036c);
            }
        }

        public C0615c(Object obj) {
            this.f3036c = obj;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            Iterator<va<T>> it = ta.this.f3031i.iterator();
            while (it.hasNext()) {
                ta.this.mo395l(new a(it.next()));
            }
        }
    }

    public ta(String str) {
        super(str, a6.m48a(a6.EnumC0007b.PROVIDER));
        this.f3031i = null;
        this.f3031i = new HashSet();
    }

    /* renamed from: s */
    public void mo37s(va<T> vaVar) {
        if (vaVar == null) {
            return;
        }
        mo395l(new C0613a(vaVar));
    }

    /* renamed from: t */
    public final void m3070t(T t) {
        mo395l(new C0615c(t));
    }

    /* renamed from: u */
    public void mo926u() {
    }

    /* renamed from: v */
    public final void m3071v(va<T> vaVar) {
        mo395l(new C0614b(vaVar));
    }
}

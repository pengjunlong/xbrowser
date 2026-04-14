package p000;

import java.util.LinkedList;
import java.util.Queue;
import p000.a6;
import p000.p6;

/* loaded from: classes.dex */
public abstract class u6 extends c6 implements p6 {

    /* renamed from: i */
    public p6 f3131i;

    /* renamed from: j */
    public volatile EnumC0633c f3132j;

    /* renamed from: k */
    public Queue<ka> f3133k;

    /* renamed from: l */
    public q6 f3134l;

    /* renamed from: u6$a */
    public static /* synthetic */ class C0631a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3135a;

        static {
            int[] iArr = new int[EnumC0633c.values().length];
            f3135a = iArr;
            try {
                iArr[EnumC0633c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3135a[EnumC0633c.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3135a[EnumC0633c.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3135a[EnumC0633c.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3135a[EnumC0633c.RESUMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: u6$b */
    public class C0632b implements q6 {

        /* renamed from: u6$b$a */
        public class a extends x5 {

            /* renamed from: u6$b$a$a, reason: collision with other inner class name */
            public class C0795a extends x5 {
                public C0795a() {
                }

                @Override // p000.x5
                /* renamed from: a */
                public final void mo38a() {
                    q6 q6Var = u6.this.f3134l;
                    if (q6Var != null) {
                        q6Var.mo2771a();
                    }
                }
            }

            public a() {
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                u6.this.m3175t();
                u6.this.f3132j = EnumC0633c.RESUMED;
                u6.this.mo395l(new C0795a());
            }
        }

        public C0632b() {
        }

        public /* synthetic */ C0632b(u6 u6Var, byte b) {
            this();
        }

        @Override // p000.q6
        /* renamed from: a */
        public final void mo2771a() {
            u6.this.mo395l(new a());
        }
    }

    /* renamed from: u6$c */
    public enum EnumC0633c {
        NONE,
        INITIALIZED,
        PAUSED,
        RESUMED,
        DESTROYED
    }

    public u6(String str, p6 p6Var) {
        super(str, a6.m48a(a6.EnumC0007b.CORE));
        this.f3132j = EnumC0633c.NONE;
        this.f3131i = p6Var;
        this.f3133k = new LinkedList();
        this.f3132j = EnumC0633c.INITIALIZED;
    }

    /* renamed from: a */
    public void mo2482a() {
    }

    /* renamed from: b */
    public abstract void mo2227b(ka kaVar);

    /* renamed from: c */
    public p6.EnumC0517a mo2483c(ka kaVar) {
        p6.EnumC0517a enumC0517a = p6.EnumC0517a.ERROR;
        p6 p6Var = this.f3131i;
        return p6Var != null ? p6Var.mo2483c(kaVar) : enumC0517a;
    }

    @Override // p000.p6
    /* renamed from: e */
    public final p6.EnumC0517a mo2611e(ka kaVar) {
        p6.EnumC0517a enumC0517a = p6.EnumC0517a.ERROR;
        int i = C0631a.f3135a[this.f3132j.ordinal()];
        if (i != 3 && i != 4) {
            if (i != 5) {
                return enumC0517a;
            }
            p6.EnumC0517a enumC0517a2 = p6.EnumC0517a.QUEUED;
            mo2227b(kaVar);
            return enumC0517a2;
        }
        p6.EnumC0517a enumC0517a3 = p6.EnumC0517a.DEFERRED;
        this.f3133k.add(kaVar);
        v4.m3280c(4, "StreamingCoreModule", "Adding frame to deferred queue:" + kaVar.mo1455c());
        return enumC0517a3;
    }

    @Override // p000.p6
    /* renamed from: f */
    public final void mo2612f(q6 q6Var) {
        this.f3132j = EnumC0633c.PAUSED;
        this.f3134l = q6Var;
        mo2482a();
        p6 p6Var = this.f3131i;
        if (p6Var != null) {
            p6Var.mo2612f(new C0632b(this, (byte) 0));
            return;
        }
        if (q6Var != null) {
            q6Var.mo2771a();
        }
        this.f3132j = EnumC0633c.RESUMED;
    }

    /* renamed from: t */
    public final void m3175t() {
        while (this.f3133k.peek() != null) {
            ka poll = this.f3133k.poll();
            v4.m3280c(4, "StreamingCoreModule", "Processing deferred message status for module: " + poll.mo1455c());
            mo2227b(poll);
        }
    }

    /* renamed from: u */
    public final void m3176u(ka kaVar) {
        p6 p6Var = this.f3131i;
        if (p6Var != null) {
            v4.m3280c(4, "StreamingCoreModule", "Enqueue message status for module: " + this.f3131i + " is: " + p6Var.mo2611e(kaVar));
        }
    }
}

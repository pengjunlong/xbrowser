package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class s3 extends ta<r3> {

    /* renamed from: j */
    public AtomicLong f2917j;

    /* renamed from: k */
    public AtomicLong f2918k;

    /* renamed from: l */
    public AtomicBoolean f2919l;

    /* renamed from: m */
    public long f2920m;

    /* renamed from: n */
    public long f2921n;

    /* renamed from: o */
    public List<l2> f2922o;

    /* renamed from: p */
    public xa f2923p;

    /* renamed from: q */
    public va<ya> f2924q;

    /* renamed from: s3$a */
    public class C0586a implements va<ya> {
        public C0586a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(ya yaVar) {
            int i = C0592g.f2935a[yaVar.f3655b.ordinal()];
            if (i == 1) {
                s3.this.m2975z(u3.FOREGROUND, false);
            } else {
                if (i != 2) {
                    return;
                }
                s3.this.m2972A(u3.FOREGROUND, false);
            }
        }
    }

    /* renamed from: s3$b */
    public class C0587b extends x5 {
        public C0587b() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            s3.this.f2921n = h6.m1451f("initial_run_time", Long.MIN_VALUE);
        }
    }

    /* renamed from: s3$c */
    public class C0588c extends x5 {
        public C0588c() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            s3.this.f2921n = Long.MIN_VALUE;
        }
    }

    /* renamed from: s3$d */
    public class C0589d extends x5 {

        /* renamed from: c */
        public final /* synthetic */ List f2928c;

        public C0589d(s3 s3Var, List list) {
            this.f2928c = list;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            for (l2 l2Var : this.f2928c) {
                if (l2Var != null) {
                    l2Var.m2031a();
                }
            }
        }
    }

    /* renamed from: s3$e */
    public class C0590e extends x5 {

        /* renamed from: c */
        public final /* synthetic */ u3 f2929c;

        /* renamed from: d */
        public final /* synthetic */ boolean f2930d;

        public C0590e(u3 u3Var, boolean z) {
            this.f2929c = u3Var;
            this.f2930d = z;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            v4.m3280c(3, "ReportingProvider", "Start session: " + this.f2929c.name() + ", isManualSession: " + this.f2930d);
            s3.m2971y(s3.this, this.f2929c, t3.SESSION_START, this.f2930d);
        }
    }

    /* renamed from: s3$f */
    public class C0591f extends x5 {

        /* renamed from: c */
        public final /* synthetic */ u3 f2932c;

        /* renamed from: d */
        public final /* synthetic */ boolean f2933d;

        public C0591f(u3 u3Var, boolean z) {
            this.f2932c = u3Var;
            this.f2933d = z;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            v4.m3280c(3, "ReportingProvider", "End session: " + this.f2932c.name() + ", isManualSession: " + this.f2933d);
            s3.m2971y(s3.this, this.f2932c, t3.SESSION_END, this.f2933d);
        }
    }

    /* renamed from: s3$g */
    public static /* synthetic */ class C0592g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2935a;

        static {
            int[] iArr = new int[wa.values().length];
            f2935a = iArr;
            try {
                iArr[wa.FOREGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2935a[wa.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public s3(xa xaVar) {
        super("ReportingProvider");
        this.f2917j = new AtomicLong(0L);
        this.f2918k = new AtomicLong(0L);
        this.f2919l = new AtomicBoolean(true);
        this.f2924q = new C0586a();
        this.f2922o = new ArrayList();
        this.f2923p = xaVar;
        xaVar.mo37s(this.f2924q);
        mo395l(new C0587b());
    }

    /* renamed from: y */
    public static /* synthetic */ void m2971y(s3 s3Var, u3 u3Var, t3 t3Var, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (s3Var.f2921n == Long.MIN_VALUE) {
            s3Var.f2921n = currentTimeMillis;
            h6.m1448c("initial_run_time", currentTimeMillis);
            v4.m3280c(3, "ReportingProvider", "Refresh initial timestamp");
        }
        s3Var.m3070t(new r3(u3Var, currentTimeMillis, s3Var.f2921n, u3Var.equals(u3.FOREGROUND) ? s3Var.f2920m : 60000L, t3Var, z));
    }

    /* renamed from: A */
    public final void m2972A(u3 u3Var, boolean z) {
        mo395l(new C0591f(u3Var, z));
    }

    /* renamed from: B */
    public final String m2973B() {
        return String.valueOf(this.f2917j.get());
    }

    /* renamed from: x */
    public final void m2974x(l2 l2Var) {
        if (l2Var == null) {
            v4.m3280c(2, "ReportingProvider", "Cannot register with null listener");
        } else {
            this.f2922o.add(l2Var);
        }
    }

    /* renamed from: z */
    public final void m2975z(u3 u3Var, boolean z) {
        mo395l(new C0590e(u3Var, z));
    }
}

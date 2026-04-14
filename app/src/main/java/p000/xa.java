package p000;

import android.os.Bundle;
import java.util.HashMap;
import p000.e3;

/* loaded from: classes.dex */
public final class xa extends ta<ya> {

    /* renamed from: j */
    public f3 f3460j;

    /* renamed from: k */
    public ya f3461k;

    /* renamed from: l */
    public va<e3> f3462l;

    /* renamed from: xa$a */
    public class C0702a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f3463c;

        /* renamed from: d */
        public final /* synthetic */ ya f3464d;

        public C0702a(xa xaVar, va vaVar, ya yaVar) {
            this.f3463c = vaVar;
            this.f3464d = yaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            this.f3463c.mo927a(this.f3464d);
        }
    }

    /* renamed from: xa$b */
    public class C0703b implements va<e3> {
        public C0703b() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(e3 e3Var) {
            Bundle bundle;
            e3 e3Var2 = e3Var;
            int i = C0704c.f3466a[e3Var2.f1146a.ordinal()];
            if (i == 1) {
                xa.m3494w(xa.this, true);
                return;
            }
            if (i == 2) {
                xa.m3494w(xa.this, false);
            } else if (i == 3 && (bundle = e3Var2.f1147b) != null && bundle.containsKey("trim_memory_level") && bundle.getInt("trim_memory_level") == 20) {
                xa.m3494w(xa.this, false);
            }
        }
    }

    /* renamed from: xa$c */
    public static /* synthetic */ class C0704c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3466a;

        static {
            int[] iArr = new int[e3.EnumC0282a.values().length];
            f3466a = iArr;
            try {
                iArr[e3.EnumC0282a.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3466a[e3.EnumC0282a.APP_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3466a[e3.EnumC0282a.TRIM_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public xa(f3 f3Var) {
        super("AppStateChangeProvider");
        this.f3461k = null;
        this.f3462l = new C0703b();
        this.f3460j = f3Var;
        wa waVar = wa.UNKNOWN;
        this.f3461k = new ya(waVar, waVar);
        this.f3460j.mo37s(this.f3462l);
    }

    /* renamed from: w */
    public static /* synthetic */ void m3494w(xa xaVar, boolean z) {
        wa waVar = z ? wa.FOREGROUND : wa.BACKGROUND;
        wa waVar2 = xaVar.f3461k.f3655b;
        if (waVar2 != waVar) {
            xaVar.f3461k = new ya(waVar2, waVar);
            v4.m3280c(2, "AppStateChangeProvider", "AppStateChangeRule: prev " + xaVar.f3461k.f3654a + " stateData.currentState:" + xaVar.f3461k.f3655b);
            HashMap hashMap = new HashMap();
            hashMap.put("previous_state", xaVar.f3461k.f3654a.name());
            hashMap.put("current_state", xaVar.f3461k.f3655b.name());
            ua.m3178a().f3163p.m3490y("AppStateChangeProvider: app state change", hashMap);
            ya yaVar = xaVar.f3461k;
            xaVar.m3070t(new ya(yaVar.f3654a, yaVar.f3655b));
        }
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<ya> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0702a(this, vaVar, this.f3461k));
    }

    /* renamed from: x */
    public final wa m3495x() {
        ya yaVar = this.f3461k;
        return yaVar == null ? wa.UNKNOWN : yaVar.f3655b;
    }
}

package p000;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class t6 extends u6 {

    /* renamed from: o */
    public static ia[] f3023o = {ia.SESSION_INFO, ia.APP_INFO, ia.REPORTED_ID, ia.DEVICE_PROPERTIES, ia.NOTIFICATION, ia.REFERRER, ia.LAUNCH_OPTIONS, ia.CONSENT, ia.APP_STATE, ia.NETWORK, ia.LOCALE, ia.TIMEZONE, ia.APP_ORIENTATION, ia.DYNAMIC_SESSION_INFO, ia.LOCATION, ia.USER_ID, ia.BIRTHDATE, ia.GENDER};

    /* renamed from: p */
    public static ia[] f3024p = {ia.ORIGIN_ATTRIBUTE};

    /* renamed from: m */
    public EnumMap<ia, ka> f3025m;

    /* renamed from: n */
    public EnumMap<ia, List<ka>> f3026n;

    /* renamed from: t6$a */
    public class C0611a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f3027c;

        public C0611a(ka kaVar) {
            this.f3027c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            t6.this.m3176u(this.f3027c);
            t6.m3064w(t6.this, this.f3027c);
            if (ia.FLUSH_FRAME.equals(this.f3027c.mo55a())) {
                Iterator it = t6.this.f3025m.entrySet().iterator();
                while (it.hasNext()) {
                    ka kaVar = (ka) ((Map.Entry) it.next()).getValue();
                    if (kaVar != null) {
                        t6.this.m3176u(kaVar);
                    }
                }
                Iterator it2 = t6.this.f3026n.entrySet().iterator();
                while (it2.hasNext()) {
                    List list = (List) ((Map.Entry) it2.next()).getValue();
                    if (list != null && list.size() != 0) {
                        for (int i = 0; i < list.size(); i++) {
                            t6.this.m3176u((ka) list.get(i));
                        }
                    }
                }
            }
        }
    }

    public t6(p6 p6Var) {
        super("StickyModule", p6Var);
        this.f3025m = new EnumMap<>(ia.class);
        this.f3026n = new EnumMap<>(ia.class);
        for (ia iaVar : f3023o) {
            this.f3025m.put((EnumMap<ia, ka>) iaVar, (ia) null);
        }
        for (ia iaVar2 : f3024p) {
            this.f3026n.put((EnumMap<ia, List<ka>>) iaVar2, (ia) null);
        }
    }

    /* renamed from: w */
    public static /* synthetic */ void m3064w(t6 t6Var, ka kaVar) {
        ia mo55a = kaVar.mo55a();
        List<ka> arrayList = new ArrayList<>();
        if (t6Var.f3025m.containsKey(mo55a)) {
            t6Var.f3025m.put((EnumMap<ia, ka>) mo55a, (ia) kaVar);
        }
        if (t6Var.f3026n.containsKey(mo55a)) {
            if (t6Var.f3026n.get(mo55a) != null) {
                arrayList = t6Var.f3026n.get(mo55a);
            }
            arrayList.add(kaVar);
            t6Var.f3026n.put((EnumMap<ia, List<ka>>) mo55a, (ia) arrayList);
        }
    }

    @Override // p000.u6
    /* renamed from: b */
    public final void mo2227b(ka kaVar) {
        mo395l(new C0611a(kaVar));
    }
}

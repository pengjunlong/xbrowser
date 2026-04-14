package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.b7;
import p000.x6;

/* loaded from: classes.dex */
public final class n6 extends u6 {

    /* renamed from: m */
    public List<x6> f2302m;

    /* renamed from: n */
    public final Map<String, List<ka>> f2303n;

    /* renamed from: n6$a */
    public class C0477a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f2304c;

        public C0477a(ka kaVar) {
            this.f2304c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            n6.m2288w(n6.this, n6.m2287v(n6.this, this.f2304c));
            n6.m2289x(n6.this, this.f2304c);
        }
    }

    public n6(p6 p6Var) {
        super("DropModule", p6Var);
        this.f2303n = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.f2302m = arrayList;
        arrayList.add(new w6());
        this.f2302m.add(new v6());
        this.f2302m.add(new y6());
        this.f2302m.add(new z6());
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c0, code lost:
    
        if (r2.isEmpty() == false) goto L27;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ List m2287v(n6 n6Var, ka kaVar) {
        ArrayList arrayList;
        if (kaVar.mo55a().equals(ia.ANALYTICS_EVENT) && ((m7) kaVar.mo1454b()).f2221e) {
            arrayList = new ArrayList();
            String str = ((m7) kaVar.mo1454b()).f2217a;
            List<ka> list = n6Var.f2303n.get(str);
            if (((m7) kaVar.mo1454b()).f2222f) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(kaVar);
                n6Var.f2303n.put(str, list);
            } else {
                if (list == null || list.isEmpty()) {
                    return arrayList;
                }
                m7 m7Var = (m7) list.remove(0).mo1454b();
                m7 m7Var2 = (m7) kaVar.mo1454b();
                m7Var2.f2218b = m7Var.f2218b;
                m7Var2.f2223g = m7Var2.f2225i - m7Var.f2225i;
                Map<String, String> map = m7Var.f2219c;
                Map<String, String> map2 = m7Var2.f2219c;
                if (map != null && map2 != null) {
                    Map<String, String> map3 = m7Var.f2220d;
                    Map<String, String> map4 = m7Var2.f2220d;
                    if (map3.get(v5.m3300h("fl.parameter.limit.exceeded")) != null) {
                        map4.putAll(map3);
                        map2.clear();
                    } else {
                        if (map.size() + map2.size() > 10) {
                            map4.put(v5.m3300h("fl.parameter.limit.exceeded.on.endevent"), v5.m3300h(String.valueOf(map2.size())));
                            map2.clear();
                        }
                        map2.putAll(map);
                    }
                }
            }
        } else {
            if (m2290z(kaVar)) {
                return n6Var.m2291y(kaVar);
            }
            arrayList = new ArrayList();
        }
        arrayList.add(kaVar);
        return arrayList;
    }

    /* renamed from: w */
    public static /* synthetic */ void m2288w(n6 n6Var, List list) {
        boolean z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ka kaVar = (ka) it.next();
            Iterator<x6> it2 = n6Var.f2302m.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                x6.C0698a mo3305b = it2.next().mo3305b(kaVar);
                if (!mo3305b.f3441a.equals(x6.EnumC0699b.DO_NOT_DROP)) {
                    z = true;
                    break;
                } else {
                    ka kaVar2 = mo3305b.f3442b;
                    if (kaVar2 != null) {
                        n6Var.m3176u(kaVar2);
                    }
                }
            }
            if (z) {
                v4.m3280c(4, "DropModule", "Dropping Frame: " + kaVar.mo55a() + ": " + kaVar.mo1455c());
            } else {
                v4.m3280c(4, "DropModule", "Adding Frame:" + kaVar.mo1455c());
                n6Var.m3176u(kaVar);
            }
        }
    }

    /* renamed from: x */
    public static /* synthetic */ void m2289x(n6 n6Var, ka kaVar) {
        if (m2290z(kaVar)) {
            v4.m3280c(4, "DropModule", "Resetting drop rules");
            Iterator<x6> it = n6Var.f2302m.iterator();
            while (it.hasNext()) {
                it.next().mo3304a();
            }
            v4.m3280c(4, "DropModule", "Reset start timed event record");
            n6Var.f2303n.clear();
        }
    }

    /* renamed from: z */
    public static boolean m2290z(ka kaVar) {
        return kaVar.mo55a().equals(ia.FLUSH_FRAME) && ((k9) kaVar.mo1454b()).f1967b.equals(b7.EnumC0050a.REASON_SESSION_FINALIZE.f214a);
    }

    @Override // p000.u6
    /* renamed from: b */
    public final void mo2227b(ka kaVar) {
        mo395l(new C0477a(kaVar));
    }

    /* renamed from: y */
    public final List<ka> m2291y(ka kaVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<ka>>> it = this.f2303n.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<ka> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                m7 m7Var = (m7) it2.next().mo1454b();
                String str = m7Var.f2217a;
                int i = m7Var.f2218b;
                long currentTimeMillis = System.currentTimeMillis();
                arrayList.add(l7.m2044i(str, i, m7Var.f2219c, m7Var.f2220d, currentTimeMillis, currentTimeMillis - m7Var.f2225i));
            }
        }
        arrayList.add(kaVar);
        return arrayList;
    }
}

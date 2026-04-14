package p000;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class nj {

    /* renamed from: c */
    public static nj f2408c;

    /* renamed from: a */
    public ArrayList<mj> f2409a = new ArrayList<>();

    /* renamed from: b */
    public HashMap<String, lj> f2410b = new HashMap<>();

    /* renamed from: b */
    public static nj m2370b() {
        if (f2408c == null) {
            f2408c = new nj();
        }
        return f2408c;
    }

    /* renamed from: a */
    public lj m2371a(mj mjVar) {
        int i = mjVar.f2280g;
        if (i == 2) {
            return null;
        }
        return i == 1 ? new oj(mjVar.f2275b, mjVar.f2276c, mjVar.m2259a()) : new oj(mjVar.f2275b, mjVar.f2276c, mjVar.m2259a());
    }

    /* renamed from: c */
    public lj m2372c(mj mjVar) {
        lj m2373d = m2373d(mjVar.f2275b);
        if (m2373d != null) {
            return m2373d;
        }
        lj m2371a = m2371a(mjVar);
        this.f2410b.put("localhost_" + mjVar.f2275b, m2371a);
        return m2371a;
    }

    /* renamed from: d */
    public final lj m2373d(int i) {
        return this.f2410b.get("localhost_" + i);
    }

    /* renamed from: e */
    public void m2374e(mj mjVar) {
        for (int i = 0; i < this.f2409a.size(); i++) {
            mj mjVar2 = this.f2409a.get(i);
            if (mjVar2.m2259a() == mjVar.m2259a() && mjVar2.f2276c.equals(mjVar.f2276c)) {
                return;
            }
        }
        this.f2409a.add(mjVar);
    }
}

package p000;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;
import p000.x6;

/* loaded from: classes.dex */
public final class w6 implements x6 {

    /* renamed from: g */
    public final Set<String> f3295g = new HashSet();

    /* renamed from: h */
    public final Set<Integer> f3296h = new HashSet();

    /* renamed from: i */
    public final Set<Integer> f3297i = new HashSet();

    /* renamed from: c */
    public static boolean m3370c(m7 m7Var) {
        return m7Var.f2221e && !m7Var.f2222f;
    }

    @Override // p000.x6
    /* renamed from: a */
    public final void mo3304a() {
        this.f3295g.clear();
        this.f3296h.clear();
        this.f3297i.clear();
    }

    @Override // p000.x6
    /* renamed from: b */
    public final x6.C0698a mo3305b(ka kaVar) {
        if (kaVar.mo55a().equals(ia.FLUSH_FRAME)) {
            return new x6.C0698a(x6.EnumC0699b.DO_NOT_DROP, new n7(new o7(this.f3296h.size() + this.f3297i.size(), this.f3297i.isEmpty())));
        }
        if (!kaVar.mo55a().equals(ia.ANALYTICS_EVENT)) {
            return x6.f3435a;
        }
        m7 m7Var = (m7) kaVar.mo1454b();
        String str = m7Var.f2217a;
        int i = m7Var.f2218b;
        if (TextUtils.isEmpty(str)) {
            return x6.f3437c;
        }
        if (m3370c(m7Var) && !this.f3296h.contains(Integer.valueOf(i))) {
            this.f3297i.add(Integer.valueOf(i));
            return x6.f3439e;
        }
        if (this.f3296h.size() >= 1000 && !m3370c(m7Var)) {
            this.f3297i.add(Integer.valueOf(i));
            return x6.f3438d;
        }
        if (!this.f3295g.contains(str) && this.f3295g.size() >= 500) {
            this.f3297i.add(Integer.valueOf(i));
            return x6.f3436b;
        }
        this.f3295g.add(str);
        this.f3296h.add(Integer.valueOf(i));
        return x6.f3435a;
    }
}

package p000;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class j2 {

    /* renamed from: a */
    public boolean f1874a;

    /* renamed from: b */
    public Map<String, String> f1875b;

    /* renamed from: a */
    public Map<String, String> m1786a() {
        return this.f1875b;
    }

    /* renamed from: b */
    public boolean m1787b() {
        return this.f1874a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j2.class == obj.getClass()) {
            j2 j2Var = (j2) obj;
            if (this.f1874a == j2Var.m1787b()) {
                Map<String, String> map = this.f1875b;
                Map<String, String> m1786a = j2Var.m1786a();
                if (map == null ? m1786a == null : map.equals(m1786a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.f1874a ? 1 : 0) * 31;
        Map<String, String> map = this.f1875b;
        return i + (map != null ? map.hashCode() : 0);
    }
}

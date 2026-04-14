package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class a3 {

    /* renamed from: a */
    public Map<b3, String> f13a;

    /* renamed from: b */
    public boolean f14b;

    public a3() {
        this.f13a = new HashMap();
    }

    public a3(Map<b3, String> map, boolean z) {
        this.f13a = map;
        this.f14b = z;
    }

    /* renamed from: a */
    public final Map<b3, String> m33a() {
        return this.f13a;
    }

    /* renamed from: b */
    public final void m34b(b3 b3Var, String str) {
        this.f13a.put(b3Var, str);
    }

    /* renamed from: c */
    public final a3 m35c() {
        return new a3(Collections.unmodifiableMap(this.f13a), this.f14b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13a);
        sb.append(this.f14b);
        return sb.toString();
    }
}

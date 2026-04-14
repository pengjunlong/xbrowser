package p000;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class q4<K, V> {

    /* renamed from: a */
    public final Map<K, List<V>> f2702a = new HashMap();

    /* renamed from: b */
    public int f2703b;

    /* renamed from: a */
    public final Collection<Map.Entry<K, V>> m2768a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.f2702a.entrySet()) {
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), it.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final List<V> m2769b(K k, boolean z) {
        List<V> list = this.f2702a.get(k);
        if (!z || list != null) {
            return list;
        }
        ArrayList arrayList = this.f2703b > 0 ? new ArrayList(this.f2703b) : new ArrayList();
        this.f2702a.put(k, arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public final void m2770c(K k, V v) {
        if (k == null) {
            return;
        }
        m2769b(k, true).add(v);
    }
}

package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class u0<K, V> extends z0<K, V> implements Map<K, V> {

    /* renamed from: h */
    public y0<K, V> f3117h;

    /* renamed from: u0$a */
    public class C0630a extends y0<K, V> {
        public C0630a() {
        }

        @Override // p000.y0
        /* renamed from: a */
        public void mo3155a() {
            u0.this.clear();
        }

        @Override // p000.y0
        /* renamed from: b */
        public Object mo3156b(int i, int i2) {
            return u0.this.f3751b[(i << 1) + i2];
        }

        @Override // p000.y0
        /* renamed from: c */
        public Map<K, V> mo3157c() {
            return u0.this;
        }

        @Override // p000.y0
        /* renamed from: d */
        public int mo3158d() {
            return u0.this.f3752c;
        }

        @Override // p000.y0
        /* renamed from: e */
        public int mo3159e(Object obj) {
            return u0.this.m3654e(obj);
        }

        @Override // p000.y0
        /* renamed from: f */
        public int mo3160f(Object obj) {
            return u0.this.m3656g(obj);
        }

        @Override // p000.y0
        /* renamed from: g */
        public void mo3161g(K k, V v) {
            u0.this.put(k, v);
        }

        @Override // p000.y0
        /* renamed from: h */
        public void mo3162h(int i) {
            u0.this.m3658i(i);
        }

        @Override // p000.y0
        /* renamed from: i */
        public V mo3163i(int i, V v) {
            return u0.this.m3659j(i, v);
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m3153l().m3574l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m3153l().m3575m();
    }

    /* renamed from: l */
    public final y0<K, V> m3153l() {
        if (this.f3117h == null) {
            this.f3117h = new C0630a();
        }
        return this.f3117h;
    }

    /* renamed from: m */
    public boolean m3154m(Collection<?> collection) {
        return y0.m3573p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m3652b(this.f3752c + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m3153l().m3576n();
    }
}

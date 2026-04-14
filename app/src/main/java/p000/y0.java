package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class y0<K, V> {

    /* renamed from: a */
    public y0<K, V>.C0719b f3623a;

    /* renamed from: b */
    public y0<K, V>.C0720c f3624b;

    /* renamed from: c */
    public y0<K, V>.C0722e f3625c;

    /* renamed from: y0$a */
    public final class C0718a<T> implements Iterator<T> {

        /* renamed from: a */
        public final int f3626a;

        /* renamed from: b */
        public int f3627b;

        /* renamed from: c */
        public int f3628c;

        /* renamed from: d */
        public boolean f3629d = false;

        public C0718a(int i) {
            this.f3626a = i;
            this.f3627b = y0.this.mo3158d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3628c < this.f3627b;
        }

        @Override // java.util.Iterator
        public T next() {
            T t = (T) y0.this.mo3156b(this.f3628c, this.f3626a);
            this.f3628c++;
            this.f3629d = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3629d) {
                throw new IllegalStateException();
            }
            int i = this.f3628c - 1;
            this.f3628c = i;
            this.f3627b--;
            this.f3629d = false;
            y0.this.mo3162h(i);
        }
    }

    /* renamed from: y0$b */
    public final class C0719b implements Set<Map.Entry<K, V>> {
        public C0719b() {
        }

        /* renamed from: a */
        public boolean m3579a(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            m3579a((Map.Entry) obj);
            throw null;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int mo3158d = y0.this.mo3158d();
            for (Map.Entry<K, V> entry : collection) {
                y0.this.mo3161g(entry.getKey(), entry.getValue());
            }
            return mo3158d != y0.this.mo3158d();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            y0.this.mo3155a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int mo3159e = y0.this.mo3159e(entry.getKey());
            if (mo3159e < 0) {
                return false;
            }
            return v0.m3269b(y0.this.mo3156b(mo3159e, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return y0.m3571k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo3158d = y0.this.mo3158d() - 1; mo3158d >= 0; mo3158d--) {
                Object mo3156b = y0.this.mo3156b(mo3158d, 0);
                Object mo3156b2 = y0.this.mo3156b(mo3158d, 1);
                i += (mo3156b == null ? 0 : mo3156b.hashCode()) ^ (mo3156b2 == null ? 0 : mo3156b2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return y0.this.mo3158d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0721d();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return y0.this.mo3158d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: y0$c */
    public final class C0720c implements Set<K> {
        public C0720c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            y0.this.mo3155a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return y0.this.mo3159e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return y0.m3570j(y0.this.mo3157c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return y0.m3571k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo3158d = y0.this.mo3158d() - 1; mo3158d >= 0; mo3158d--) {
                Object mo3156b = y0.this.mo3156b(mo3158d, 0);
                i += mo3156b == null ? 0 : mo3156b.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return y0.this.mo3158d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0718a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int mo3159e = y0.this.mo3159e(obj);
            if (mo3159e < 0) {
                return false;
            }
            y0.this.mo3162h(mo3159e);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return y0.m3572o(y0.this.mo3157c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return y0.m3573p(y0.this.mo3157c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return y0.this.mo3158d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return y0.this.m3577q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) y0.this.m3578r(tArr, 0);
        }
    }

    /* renamed from: y0$d */
    public final class C0721d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        public int f3633a;

        /* renamed from: c */
        public boolean f3635c = false;

        /* renamed from: b */
        public int f3634b = -1;

        public C0721d() {
            this.f3633a = y0.this.mo3158d() - 1;
        }

        /* renamed from: a */
        public Map.Entry<K, V> m3580a() {
            this.f3634b++;
            this.f3635c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f3635c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return v0.m3269b(entry.getKey(), y0.this.mo3156b(this.f3634b, 0)) && v0.m3269b(entry.getValue(), y0.this.mo3156b(this.f3634b, 1));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f3635c) {
                return (K) y0.this.mo3156b(this.f3634b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f3635c) {
                return (V) y0.this.mo3156b(this.f3634b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3634b < this.f3633a;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f3635c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object mo3156b = y0.this.mo3156b(this.f3634b, 0);
            Object mo3156b2 = y0.this.mo3156b(this.f3634b, 1);
            return (mo3156b == null ? 0 : mo3156b.hashCode()) ^ (mo3156b2 != null ? mo3156b2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            m3580a();
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3635c) {
                throw new IllegalStateException();
            }
            y0.this.mo3162h(this.f3634b);
            this.f3634b--;
            this.f3633a--;
            this.f3635c = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f3635c) {
                return (V) y0.this.mo3163i(this.f3634b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: y0$e */
    public final class C0722e implements Collection<V> {
        public C0722e() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            y0.this.mo3155a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return y0.this.mo3160f(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return y0.this.mo3158d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0718a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int mo3160f = y0.this.mo3160f(obj);
            if (mo3160f < 0) {
                return false;
            }
            y0.this.mo3162h(mo3160f);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int mo3158d = y0.this.mo3158d();
            int i = 0;
            boolean z = false;
            while (i < mo3158d) {
                if (collection.contains(y0.this.mo3156b(i, 1))) {
                    y0.this.mo3162h(i);
                    i--;
                    mo3158d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int mo3158d = y0.this.mo3158d();
            int i = 0;
            boolean z = false;
            while (i < mo3158d) {
                if (!collection.contains(y0.this.mo3156b(i, 1))) {
                    y0.this.mo3162h(i);
                    i--;
                    mo3158d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return y0.this.mo3158d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return y0.this.m3577q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) y0.this.m3578r(tArr, 1);
        }
    }

    /* renamed from: j */
    public static <K, V> boolean m3570j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static <T> boolean m3571k(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: o */
    public static <K, V> boolean m3572o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: p */
    public static <K, V> boolean m3573p(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: a */
    public abstract void mo3155a();

    /* renamed from: b */
    public abstract Object mo3156b(int i, int i2);

    /* renamed from: c */
    public abstract Map<K, V> mo3157c();

    /* renamed from: d */
    public abstract int mo3158d();

    /* renamed from: e */
    public abstract int mo3159e(Object obj);

    /* renamed from: f */
    public abstract int mo3160f(Object obj);

    /* renamed from: g */
    public abstract void mo3161g(K k, V v);

    /* renamed from: h */
    public abstract void mo3162h(int i);

    /* renamed from: i */
    public abstract V mo3163i(int i, V v);

    /* renamed from: l */
    public Set<Map.Entry<K, V>> m3574l() {
        if (this.f3623a == null) {
            this.f3623a = new C0719b();
        }
        return this.f3623a;
    }

    /* renamed from: m */
    public Set<K> m3575m() {
        if (this.f3624b == null) {
            this.f3624b = new C0720c();
        }
        return this.f3624b;
    }

    /* renamed from: n */
    public Collection<V> m3576n() {
        if (this.f3625c == null) {
            this.f3625c = new C0722e();
        }
        return this.f3625c;
    }

    /* renamed from: q */
    public Object[] m3577q(int i) {
        int mo3158d = mo3158d();
        Object[] objArr = new Object[mo3158d];
        for (int i2 = 0; i2 < mo3158d; i2++) {
            objArr[i2] = mo3156b(i2, i);
        }
        return objArr;
    }

    /* renamed from: r */
    public <T> T[] m3578r(T[] tArr, int i) {
        int mo3158d = mo3158d();
        if (tArr.length < mo3158d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), mo3158d));
        }
        for (int i2 = 0; i2 < mo3158d; i2++) {
            tArr[i2] = mo3156b(i2, i);
        }
        if (tArr.length > mo3158d) {
            tArr[mo3158d] = null;
        }
        return tArr;
    }
}

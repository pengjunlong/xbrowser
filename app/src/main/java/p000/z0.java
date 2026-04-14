package p000;

import java.util.Map;

/* loaded from: classes.dex */
public class z0<K, V> {

    /* renamed from: d */
    public static Object[] f3746d;

    /* renamed from: e */
    public static int f3747e;

    /* renamed from: f */
    public static Object[] f3748f;

    /* renamed from: g */
    public static int f3749g;

    /* renamed from: a */
    public int[] f3750a = v0.f3237a;

    /* renamed from: b */
    public Object[] f3751b = v0.f3238b;

    /* renamed from: c */
    public int f3752c = 0;

    /* renamed from: c */
    public static void m3650c(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (u0.class) {
                if (f3749g < 10) {
                    objArr[0] = f3748f;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f3748f = objArr;
                    f3749g++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (u0.class) {
                if (f3747e < 10) {
                    objArr[0] = f3746d;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f3746d = objArr;
                    f3747e++;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m3651a(int i) {
        if (i == 8) {
            synchronized (u0.class) {
                if (f3748f != null) {
                    Object[] objArr = f3748f;
                    this.f3751b = objArr;
                    f3748f = (Object[]) objArr[0];
                    this.f3750a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3749g--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (u0.class) {
                if (f3746d != null) {
                    Object[] objArr2 = f3746d;
                    this.f3751b = objArr2;
                    f3746d = (Object[]) objArr2[0];
                    this.f3750a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3747e--;
                    return;
                }
            }
        }
        this.f3750a = new int[i];
        this.f3751b = new Object[i << 1];
    }

    /* renamed from: b */
    public void m3652b(int i) {
        int[] iArr = this.f3750a;
        if (iArr.length < i) {
            Object[] objArr = this.f3751b;
            m3651a(i);
            int i2 = this.f3752c;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f3750a, 0, i2);
                System.arraycopy(objArr, 0, this.f3751b, 0, this.f3752c << 1);
            }
            m3650c(iArr, objArr, this.f3752c);
        }
    }

    public void clear() {
        int i = this.f3752c;
        if (i != 0) {
            m3650c(this.f3750a, this.f3751b, i);
            this.f3750a = v0.f3237a;
            this.f3751b = v0.f3238b;
            this.f3752c = 0;
        }
    }

    public boolean containsKey(Object obj) {
        return m3654e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m3656g(obj) >= 0;
    }

    /* renamed from: d */
    public int m3653d(Object obj, int i) {
        int i2 = this.f3752c;
        if (i2 == 0) {
            return -1;
        }
        int m3268a = v0.m3268a(this.f3750a, i2, i);
        if (m3268a < 0 || obj.equals(this.f3751b[m3268a << 1])) {
            return m3268a;
        }
        int i3 = m3268a + 1;
        while (i3 < i2 && this.f3750a[i3] == i) {
            if (obj.equals(this.f3751b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m3268a - 1; i4 >= 0 && this.f3750a[i4] == i; i4--) {
            if (obj.equals(this.f3751b[i4 << 1])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    /* renamed from: e */
    public int m3654e(Object obj) {
        return obj == null ? m3655f() : m3653d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i = 0; i < this.f3752c; i++) {
                try {
                    K m3657h = m3657h(i);
                    V m3660k = m3660k(i);
                    Object obj2 = map.get(m3657h);
                    if (m3660k == null) {
                        if (obj2 != null || !map.containsKey(m3657h)) {
                            return false;
                        }
                    } else if (!m3660k.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public int m3655f() {
        int i = this.f3752c;
        if (i == 0) {
            return -1;
        }
        int m3268a = v0.m3268a(this.f3750a, i, 0);
        if (m3268a < 0 || this.f3751b[m3268a << 1] == null) {
            return m3268a;
        }
        int i2 = m3268a + 1;
        while (i2 < i && this.f3750a[i2] == 0) {
            if (this.f3751b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m3268a - 1; i3 >= 0 && this.f3750a[i3] == 0; i3--) {
            if (this.f3751b[i3 << 1] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    /* renamed from: g */
    public int m3656g(Object obj) {
        int i = this.f3752c * 2;
        Object[] objArr = this.f3751b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public V get(Object obj) {
        int m3654e = m3654e(obj);
        if (m3654e >= 0) {
            return (V) this.f3751b[(m3654e << 1) + 1];
        }
        return null;
    }

    /* renamed from: h */
    public K m3657h(int i) {
        return (K) this.f3751b[i << 1];
    }

    public int hashCode() {
        int[] iArr = this.f3750a;
        Object[] objArr = this.f3751b;
        int i = this.f3752c;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    /* renamed from: i */
    public V m3658i(int i) {
        Object[] objArr = this.f3751b;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f3752c;
        if (i3 <= 1) {
            m3650c(this.f3750a, objArr, i3);
            this.f3750a = v0.f3237a;
            this.f3751b = v0.f3238b;
            this.f3752c = 0;
        } else {
            int[] iArr = this.f3750a;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                int i4 = this.f3752c - 1;
                this.f3752c = i4;
                if (i < i4) {
                    int[] iArr2 = this.f3750a;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.f3751b;
                    System.arraycopy(objArr2, i5 << 1, objArr2, i2, (this.f3752c - i) << 1);
                }
                Object[] objArr3 = this.f3751b;
                int i6 = this.f3752c;
                objArr3[i6 << 1] = null;
                objArr3[(i6 << 1) + 1] = null;
            } else {
                int i7 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArr3 = this.f3750a;
                Object[] objArr4 = this.f3751b;
                m3651a(i7);
                this.f3752c--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f3750a, 0, i);
                    System.arraycopy(objArr4, 0, this.f3751b, 0, i2);
                }
                int i8 = this.f3752c;
                if (i < i8) {
                    int i9 = i + 1;
                    System.arraycopy(iArr3, i9, this.f3750a, i, i8 - i);
                    System.arraycopy(objArr4, i9 << 1, this.f3751b, i2, (this.f3752c - i) << 1);
                }
            }
        }
        return v;
    }

    public boolean isEmpty() {
        return this.f3752c <= 0;
    }

    /* renamed from: j */
    public V m3659j(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f3751b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: k */
    public V m3660k(int i) {
        return (V) this.f3751b[(i << 1) + 1];
    }

    public V put(K k, V v) {
        int i;
        int m3653d;
        if (k == null) {
            m3653d = m3655f();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            m3653d = m3653d(k, hashCode);
        }
        if (m3653d >= 0) {
            int i2 = (m3653d << 1) + 1;
            Object[] objArr = this.f3751b;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        int i3 = m3653d ^ (-1);
        int i4 = this.f3752c;
        if (i4 >= this.f3750a.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f3750a;
            Object[] objArr2 = this.f3751b;
            m3651a(i5);
            int[] iArr2 = this.f3750a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f3751b, 0, objArr2.length);
            }
            m3650c(iArr, objArr2, this.f3752c);
        }
        int i6 = this.f3752c;
        if (i3 < i6) {
            int[] iArr3 = this.f3750a;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr3 = this.f3751b;
            System.arraycopy(objArr3, i3 << 1, objArr3, i7 << 1, (this.f3752c - i3) << 1);
        }
        this.f3750a[i3] = i;
        Object[] objArr4 = this.f3751b;
        int i8 = i3 << 1;
        objArr4[i8] = k;
        objArr4[i8 + 1] = v;
        this.f3752c++;
        return null;
    }

    public V remove(Object obj) {
        int m3654e = m3654e(obj);
        if (m3654e >= 0) {
            return m3658i(m3654e);
        }
        return null;
    }

    public int size() {
        return this.f3752c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3752c * 28);
        sb.append('{');
        for (int i = 0; i < this.f3752c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K m3657h = m3657h(i);
            if (m3657h != this) {
                sb.append(m3657h);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V m3660k = m3660k(i);
            if (m3660k != this) {
                sb.append(m3660k);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

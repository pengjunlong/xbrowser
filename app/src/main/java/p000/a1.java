package p000;

/* loaded from: classes.dex */
public class a1<E> implements Cloneable {

    /* renamed from: e */
    public static final Object f8e = new Object();

    /* renamed from: a */
    public boolean f9a;

    /* renamed from: b */
    public int[] f10b;

    /* renamed from: c */
    public Object[] f11c;

    /* renamed from: d */
    public int f12d;

    public a1() {
        this(10);
    }

    public a1(int i) {
        this.f9a = false;
        if (i == 0) {
            this.f10b = v0.f3237a;
            this.f11c = v0.f3238b;
        } else {
            int m3271d = v0.m3271d(i);
            this.f10b = new int[m3271d];
            this.f11c = new Object[m3271d];
        }
        this.f12d = 0;
    }

    /* renamed from: a */
    public void m7a() {
        int i = this.f12d;
        Object[] objArr = this.f11c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f12d = 0;
        this.f9a = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1<E> clone() {
        a1<E> a1Var = null;
        try {
            a1<E> a1Var2 = (a1) super.clone();
            try {
                a1Var2.f10b = (int[]) this.f10b.clone();
                a1Var2.f11c = (Object[]) this.f11c.clone();
                return a1Var2;
            } catch (CloneNotSupportedException unused) {
                a1Var = a1Var2;
                return a1Var;
            }
        } catch (CloneNotSupportedException unused2) {
        }
    }

    /* renamed from: c */
    public final void m9c() {
        int i = this.f12d;
        int[] iArr = this.f10b;
        Object[] objArr = this.f11c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f8e) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f9a = false;
        this.f12d = i2;
    }

    /* renamed from: d */
    public int m10d(int i) {
        if (this.f9a) {
            m9c();
        }
        return this.f10b[i];
    }

    /* renamed from: e */
    public int m11e() {
        if (this.f9a) {
            m9c();
        }
        return this.f12d;
    }

    /* renamed from: f */
    public E m12f(int i) {
        if (this.f9a) {
            m9c();
        }
        return (E) this.f11c[i];
    }

    public String toString() {
        if (m11e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12d * 28);
        sb.append('{');
        for (int i = 0; i < this.f12d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m10d(i));
            sb.append('=');
            E m12f = m12f(i);
            if (m12f != this) {
                sb.append(m12f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

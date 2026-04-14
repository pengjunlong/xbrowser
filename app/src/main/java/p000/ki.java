package p000;

/* loaded from: classes.dex */
public abstract class ki {

    /* renamed from: a */
    public long f2028a = 0;

    /* renamed from: b */
    public int f2029b = 0;

    /* renamed from: c */
    public String f2030c = null;

    /* renamed from: d */
    public boolean f2031d = false;

    /* renamed from: a */
    public abstract boolean mo1927a(int i, String str, Object obj);

    /* renamed from: b */
    public void m1928b() {
        this.f2031d = true;
        qi.m2813d().m2815b(m1929c());
    }

    /* renamed from: c */
    public long m1929c() {
        return this.f2028a;
    }

    /* renamed from: d */
    public synchronized boolean m1930d(int i, String str, Object obj) {
        this.f2029b = i;
        this.f2030c = str;
        this.f2031d = false;
        if (mo1927a(i, str, obj)) {
            this.f2031d = true;
        }
        return this.f2031d;
    }

    /* renamed from: e */
    public void m1931e(long j) {
        this.f2028a = j;
    }
}

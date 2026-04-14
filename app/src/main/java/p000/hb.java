package p000;

/* loaded from: classes.dex */
public class hb implements jb {

    /* renamed from: c */
    public static hb f1590c;

    /* renamed from: a */
    public jb f1591a = null;

    /* renamed from: b */
    public boolean f1592b = false;

    /* renamed from: g */
    public static hb m1460g() {
        if (f1590c == null) {
            f1590c = new hb();
        }
        return f1590c;
    }

    @Override // p000.jb
    /* renamed from: a */
    public void mo1461a() {
        try {
            m1466f();
            if (this.f1592b) {
                this.f1591a.mo1461a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p000.jb
    /* renamed from: b */
    public void mo1462b() {
        try {
            m1466f();
            if (this.f1592b) {
                this.f1591a.mo1462b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p000.jb
    /* renamed from: c */
    public void mo1463c(String str, String str2, String str3) {
        try {
            m1466f();
            if (this.f1592b) {
                this.f1591a.mo1463c(str, str2, str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p000.jb
    /* renamed from: d */
    public void mo1464d(String str, String str2) {
        try {
            m1466f();
            if (this.f1592b) {
                this.f1591a.mo1464d(str, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p000.jb
    /* renamed from: e */
    public void mo1465e(String str) {
        try {
            m1466f();
            if (this.f1592b) {
                this.f1591a.mo1465e(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public final void m1466f() {
        this.f1592b = rd.m2851M().m2880U("accept-eula", false);
        if (this.f1591a == null) {
            this.f1592b = false;
        }
    }

    /* renamed from: h */
    public void m1467h(boolean z) {
        this.f1592b = z;
    }

    /* renamed from: i */
    public void m1468i(jb jbVar) {
        this.f1591a = jbVar;
    }
}

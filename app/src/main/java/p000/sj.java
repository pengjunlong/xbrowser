package p000;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class sj {

    /* renamed from: a */
    public final boolean f2974a;

    /* renamed from: b */
    public final boolean f2975b;

    /* renamed from: c */
    public final int f2976c;

    /* renamed from: d */
    public final int f2977d;

    /* renamed from: e */
    public final boolean f2978e;

    /* renamed from: f */
    public final boolean f2979f;

    /* renamed from: g */
    public final boolean f2980g;

    /* renamed from: h */
    public final int f2981h;

    /* renamed from: i */
    public final int f2982i;

    /* renamed from: j */
    public final boolean f2983j;

    /* renamed from: k */
    public final boolean f2984k;

    /* renamed from: l */
    public String f2985l;

    /* renamed from: sj$b */
    public static final class C0603b {

        /* renamed from: a */
        public boolean f2986a;

        /* renamed from: b */
        public boolean f2987b;

        /* renamed from: c */
        public int f2988c = -1;

        /* renamed from: d */
        public int f2989d = -1;

        /* renamed from: e */
        public int f2990e = -1;

        /* renamed from: f */
        public boolean f2991f;

        /* renamed from: g */
        public boolean f2992g;

        /* renamed from: a */
        public sj m3032a() {
            return new sj(this);
        }

        /* renamed from: b */
        public C0603b m3033b(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f2989d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: c */
        public C0603b m3034c() {
            this.f2986a = true;
            return this;
        }

        /* renamed from: d */
        public C0603b m3035d() {
            this.f2991f = true;
            return this;
        }
    }

    static {
        C0603b c0603b = new C0603b();
        c0603b.m3034c();
        c0603b.m3032a();
        C0603b c0603b2 = new C0603b();
        c0603b2.m3035d();
        c0603b2.m3033b(Integer.MAX_VALUE, TimeUnit.SECONDS);
        c0603b2.m3032a();
    }

    public sj(C0603b c0603b) {
        this.f2974a = c0603b.f2986a;
        this.f2975b = c0603b.f2987b;
        this.f2976c = c0603b.f2988c;
        this.f2977d = -1;
        this.f2978e = false;
        this.f2979f = false;
        this.f2980g = false;
        this.f2981h = c0603b.f2989d;
        this.f2982i = c0603b.f2990e;
        this.f2983j = c0603b.f2991f;
        this.f2984k = c0603b.f2992g;
    }

    public sj(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, String str) {
        this.f2974a = z;
        this.f2975b = z2;
        this.f2976c = i;
        this.f2977d = i2;
        this.f2978e = z3;
        this.f2979f = z4;
        this.f2980g = z5;
        this.f2981h = i3;
        this.f2982i = i4;
        this.f2983j = z6;
        this.f2984k = z7;
        this.f2985l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sj m3021k(gk gkVar) {
        int i;
        int i2;
        String str;
        gk gkVar2 = gkVar;
        int m1368g = gkVar.m1368g();
        int i3 = 0;
        boolean z = true;
        String str2 = null;
        boolean z2 = false;
        boolean z3 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i6 = -1;
        int i7 = -1;
        boolean z7 = false;
        boolean z8 = false;
        while (i3 < m1368g) {
            String m1366d = gkVar2.m1366d(i3);
            String m1369h = gkVar2.m1369h(i3);
            if (m1366d.equalsIgnoreCase("Cache-Control")) {
                if (str2 == null) {
                    str2 = m1369h;
                    for (i = 0; i < m1369h.length(); i = i2) {
                        int m3354b = vl.m3354b(m1369h, i, "=,;");
                        String trim = m1369h.substring(i, m3354b).trim();
                        if (m3354b == m1369h.length() || m1369h.charAt(m3354b) == ',' || m1369h.charAt(m3354b) == ';') {
                            i2 = m3354b + 1;
                            str = null;
                        } else {
                            int m3355c = vl.m3355c(m1369h, m3354b + 1);
                            if (m3355c >= m1369h.length() || m1369h.charAt(m3355c) != '\"') {
                                i2 = vl.m3354b(m1369h, m3355c, ",;");
                                str = m1369h.substring(m3355c, i2).trim();
                            } else {
                                int i8 = m3355c + 1;
                                int m3354b2 = vl.m3354b(m1369h, i8, "\"");
                                str = m1369h.substring(i8, m3354b2);
                                i2 = m3354b2 + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(trim)) {
                            z2 = true;
                        } else if ("no-store".equalsIgnoreCase(trim)) {
                            z3 = true;
                        } else if ("max-age".equalsIgnoreCase(trim)) {
                            i4 = vl.m3353a(str, -1);
                        } else if ("s-maxage".equalsIgnoreCase(trim)) {
                            i5 = vl.m3353a(str, -1);
                        } else if ("private".equalsIgnoreCase(trim)) {
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(trim)) {
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(trim)) {
                            i6 = vl.m3353a(str, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(trim)) {
                            i7 = vl.m3353a(str, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(trim)) {
                            z8 = true;
                        }
                    }
                    i3++;
                    gkVar2 = gkVar;
                }
            } else if (!m1366d.equalsIgnoreCase("Pragma")) {
                i3++;
                gkVar2 = gkVar;
            }
            z = false;
            while (i < m1369h.length()) {
            }
            i3++;
            gkVar2 = gkVar;
        }
        return new sj(z2, z3, i4, i5, z4, z5, z6, i6, i7, z7, z8, !z ? null : str2);
    }

    /* renamed from: a */
    public final String m3022a() {
        StringBuilder sb = new StringBuilder();
        if (this.f2974a) {
            sb.append("no-cache, ");
        }
        if (this.f2975b) {
            sb.append("no-store, ");
        }
        if (this.f2976c != -1) {
            sb.append("max-age=");
            sb.append(this.f2976c);
            sb.append(", ");
        }
        if (this.f2977d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f2977d);
            sb.append(", ");
        }
        if (this.f2978e) {
            sb.append("private, ");
        }
        if (this.f2979f) {
            sb.append("public, ");
        }
        if (this.f2980g) {
            sb.append("must-revalidate, ");
        }
        if (this.f2981h != -1) {
            sb.append("max-stale=");
            sb.append(this.f2981h);
            sb.append(", ");
        }
        if (this.f2982i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f2982i);
            sb.append(", ");
        }
        if (this.f2983j) {
            sb.append("only-if-cached, ");
        }
        if (this.f2984k) {
            sb.append("no-transform, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* renamed from: b */
    public boolean m3023b() {
        return this.f2978e;
    }

    /* renamed from: c */
    public boolean m3024c() {
        return this.f2979f;
    }

    /* renamed from: d */
    public int m3025d() {
        return this.f2976c;
    }

    /* renamed from: e */
    public int m3026e() {
        return this.f2981h;
    }

    /* renamed from: f */
    public int m3027f() {
        return this.f2982i;
    }

    /* renamed from: g */
    public boolean m3028g() {
        return this.f2980g;
    }

    /* renamed from: h */
    public boolean m3029h() {
        return this.f2974a;
    }

    /* renamed from: i */
    public boolean m3030i() {
        return this.f2975b;
    }

    /* renamed from: j */
    public boolean m3031j() {
        return this.f2983j;
    }

    public String toString() {
        String str = this.f2985l;
        if (str != null) {
            return str;
        }
        String m3022a = m3022a();
        this.f2985l = m3022a;
        return m3022a;
    }
}

package p000;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import p000.nk;
import p000.pk;

/* loaded from: classes.dex */
public final class ul {

    /* renamed from: a */
    public final nk f3197a;

    /* renamed from: b */
    public final pk f3198b;

    /* renamed from: ul$b */
    public static class C0641b {

        /* renamed from: a */
        public final long f3199a;

        /* renamed from: b */
        public final nk f3200b;

        /* renamed from: c */
        public final pk f3201c;

        /* renamed from: d */
        public Date f3202d;

        /* renamed from: e */
        public String f3203e;

        /* renamed from: f */
        public Date f3204f;

        /* renamed from: g */
        public String f3205g;

        /* renamed from: h */
        public Date f3206h;

        /* renamed from: i */
        public long f3207i;

        /* renamed from: j */
        public long f3208j;

        /* renamed from: k */
        public String f3209k;

        /* renamed from: l */
        public int f3210l;

        public C0641b(long j, nk nkVar, pk pkVar) {
            this.f3210l = -1;
            this.f3199a = j;
            this.f3200b = nkVar;
            this.f3201c = pkVar;
            if (pkVar != null) {
                gk m2709r = pkVar.m2709r();
                int m1368g = m2709r.m1368g();
                for (int i = 0; i < m1368g; i++) {
                    String m1366d = m2709r.m1366d(i);
                    String m1369h = m2709r.m1369h(i);
                    if ("Date".equalsIgnoreCase(m1366d)) {
                        this.f3202d = yl.m3628b(m1369h);
                        this.f3203e = m1369h;
                    } else if ("Expires".equalsIgnoreCase(m1366d)) {
                        this.f3206h = yl.m3628b(m1369h);
                    } else if ("Last-Modified".equalsIgnoreCase(m1366d)) {
                        this.f3204f = yl.m3628b(m1369h);
                        this.f3205g = m1369h;
                    } else if ("ETag".equalsIgnoreCase(m1366d)) {
                        this.f3209k = m1369h;
                    } else if ("Age".equalsIgnoreCase(m1366d)) {
                        this.f3210l = vl.m3353a(m1369h, -1);
                    } else if (cm.f420c.equalsIgnoreCase(m1366d)) {
                        this.f3207i = Long.parseLong(m1369h);
                    } else if (cm.f421d.equalsIgnoreCase(m1366d)) {
                        this.f3208j = Long.parseLong(m1369h);
                    }
                }
            }
        }

        /* renamed from: e */
        public static boolean m3227e(nk nkVar) {
            return (nkVar.m2382h("If-Modified-Since") == null && nkVar.m2382h("If-None-Match") == null) ? false : true;
        }

        /* renamed from: a */
        public final long m3228a() {
            Date date = this.f3202d;
            long max = date != null ? Math.max(0L, this.f3208j - date.getTime()) : 0L;
            int i = this.f3210l;
            if (i != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.f3208j;
            return max + (j - this.f3207i) + (this.f3199a - j);
        }

        /* renamed from: b */
        public final long m3229b() {
            if (this.f3201c.m2703l().m3025d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m3025d());
            }
            if (this.f3206h != null) {
                Date date = this.f3202d;
                long time = this.f3206h.getTime() - (date != null ? date.getTime() : this.f3208j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f3204f == null || this.f3201c.m2712u().m2384j().m1535B() != null) {
                return 0L;
            }
            Date date2 = this.f3202d;
            long time2 = (date2 != null ? date2.getTime() : this.f3207i) - this.f3204f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public ul m3230c() {
            ul m3231d = m3231d();
            return (m3231d.f3197a == null || !this.f3200b.m2381g().m3031j()) ? m3231d : new ul(null, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final ul m3231d() {
            String str;
            pk pkVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            if (this.f3201c == null) {
                return new ul(this.f3200b, pkVar);
            }
            if (this.f3200b.m2385k() && this.f3201c.m2706o() == null) {
                return new ul(this.f3200b, objArr11 == true ? 1 : 0);
            }
            if (!ul.m3226a(this.f3201c, this.f3200b)) {
                return new ul(this.f3200b, objArr9 == true ? 1 : 0);
            }
            sj m2381g = this.f3200b.m2381g();
            if (m2381g.m3029h() || m3227e(this.f3200b)) {
                return new ul(this.f3200b, objArr2 == true ? 1 : 0);
            }
            long m3228a = m3228a();
            long m3229b = m3229b();
            if (m2381g.m3025d() != -1) {
                m3229b = Math.min(m3229b, TimeUnit.SECONDS.toMillis(m2381g.m3025d()));
            }
            long j = 0;
            long millis = m2381g.m3027f() != -1 ? TimeUnit.SECONDS.toMillis(m2381g.m3027f()) : 0L;
            sj m2703l = this.f3201c.m2703l();
            if (!m2703l.m3028g() && m2381g.m3026e() != -1) {
                j = TimeUnit.SECONDS.toMillis(m2381g.m3026e());
            }
            if (!m2703l.m3029h()) {
                long j2 = millis + m3228a;
                if (j2 < j + m3229b) {
                    pk.C0538b m2711t = this.f3201c.m2711t();
                    if (j2 >= m3229b) {
                        m2711t.m2723k("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (m3228a > 86400000 && m3232f()) {
                        m2711t.m2723k("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new ul(objArr7 == true ? 1 : 0, m2711t.m2725m());
                }
            }
            nk.C0490b m2387m = this.f3200b.m2387m();
            String str2 = this.f3209k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.f3204f == null) {
                    if (this.f3202d != null) {
                        str2 = this.f3203e;
                    }
                    nk m2397g = m2387m.m2397g();
                    return !m3227e(m2397g) ? new ul(m2397g, this.f3201c) : new ul(m2397g, objArr4 == true ? 1 : 0);
                }
                str2 = this.f3205g;
            }
            m2387m.m2398h(str, str2);
            nk m2397g2 = m2387m.m2397g();
            if (!m3227e(m2397g2)) {
            }
        }

        /* renamed from: f */
        public final boolean m3232f() {
            return this.f3201c.m2703l().m3025d() == -1 && this.f3206h == null;
        }
    }

    public ul(nk nkVar, pk pkVar) {
        this.f3197a = nkVar;
        this.f3198b = pkVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.m2703l().m3023b() == false) goto L33;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3226a(pk pkVar, nk nkVar) {
        int m2705n = pkVar.m2705n();
        if (m2705n != 200 && m2705n != 410 && m2705n != 414 && m2705n != 501 && m2705n != 203 && m2705n != 204) {
            if (m2705n != 307) {
                if (m2705n != 308 && m2705n != 404 && m2705n != 405) {
                    switch (m2705n) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (pkVar.m2707p("Expires") == null) {
                if (pkVar.m2703l().m3025d() == -1) {
                    if (!pkVar.m2703l().m3024c()) {
                    }
                }
            }
        }
        return (pkVar.m2703l().m3030i() || nkVar.m2381g().m3030i()) ? false : true;
    }
}

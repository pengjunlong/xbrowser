package p000;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p000.p2;

/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: k2$a */
    public static class C0411a {

        /* renamed from: j */
        public j2 f1940j;

        /* renamed from: a */
        public l2 f1931a = null;

        /* renamed from: b */
        public boolean f1932b = false;

        /* renamed from: c */
        public int f1933c = 5;

        /* renamed from: d */
        public long f1934d = 10000;

        /* renamed from: e */
        public boolean f1935e = true;

        /* renamed from: f */
        public boolean f1936f = true;

        /* renamed from: g */
        public boolean f1937g = false;

        /* renamed from: h */
        public int f1938h = o2.f2462a;

        /* renamed from: i */
        public List<n2> f1939i = new ArrayList();

        /* renamed from: k */
        public boolean f1941k = false;

        /* renamed from: l */
        public boolean f1942l = false;

        /* renamed from: a */
        public void m1868a(Context context, String str) {
            boolean z;
            if (k2.m1862b()) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("API key not specified");
                }
                q3.m2767b(context);
                b4.m289a().f194b = str;
                p2 m2607s = p2.m2607s();
                l2 l2Var = this.f1931a;
                boolean z2 = this.f1932b;
                int i = this.f1933c;
                long j = this.f1934d;
                boolean z3 = this.f1935e;
                boolean z4 = this.f1936f;
                boolean z5 = this.f1937g;
                int i2 = this.f1938h;
                List<n2> list = this.f1939i;
                j2 j2Var = this.f1940j;
                boolean z6 = this.f1941k;
                boolean z7 = this.f1942l;
                if (p2.f2524j.get()) {
                    v4.m3291n("FlurryAgentImpl", "Invalid call to Init. Flurry is already initialized");
                    return;
                }
                v4.m3291n("FlurryAgentImpl", "Initializing Flurry SDK");
                if (p2.f2524j.get()) {
                    v4.m3291n("FlurryAgentImpl", "Invalid call to register. Flurry is already initialized");
                } else {
                    m2607s.f2526i = list;
                }
                e6.m1041a();
                m2607s.mo395l(new p2.C0507c(m2607s, context, list));
                n8 m2292a = n8.m2292a();
                ua m3178a = ua.m3178a();
                if (m3178a != null) {
                    z = z6;
                    m3178a.f3148a.mo37s(m2292a.f2313g);
                    m3178a.f3149b.mo37s(m2292a.f2314h);
                    m3178a.f3150c.mo37s(m2292a.f2311e);
                    m3178a.f3151d.mo37s(m2292a.f2312f);
                    m3178a.f3152e.mo37s(m2292a.f2317k);
                    m3178a.f3153f.mo37s(m2292a.f2309c);
                    m3178a.f3154g.mo37s(m2292a.f2310d);
                    m3178a.f3155h.mo37s(m2292a.f2316j);
                    m3178a.f3156i.mo37s(m2292a.f2307a);
                    m3178a.f3157j.mo37s(m2292a.f2315i);
                    m3178a.f3158k.mo37s(m2292a.f2308b);
                    m3178a.f3159l.mo37s(m2292a.f2318l);
                    m3178a.f3161n.mo37s(m2292a.f2319m);
                    m3178a.f3162o.mo37s(m2292a.f2320n);
                    m3178a.f3163p.mo37s(m2292a.f2321o);
                    m3178a.f3164q.mo37s(m2292a.f2322p);
                } else {
                    z = z6;
                }
                b4.m289a().m292c();
                ua.m3178a().f3153f.f2772k = z3;
                if (j2Var != null) {
                    m2607s.mo395l(new p2.C0506b(m2607s, j2Var));
                }
                if (z2) {
                    v4.m3284g();
                } else {
                    v4.m3278a();
                }
                v4.m3279b(i);
                m2607s.mo395l(new p2.C0508d(m2607s, j, l2Var));
                m2607s.mo395l(new p2.C0512h(m2607s, z4, z5));
                m2607s.mo395l(new p2.C0510f(m2607s, i2, context));
                m2607s.mo395l(new p2.C0511g(m2607s, z));
                p2.f2524j.set(true);
                if (z7) {
                    v4.m3291n("FlurryAgentImpl", "Force start session");
                    m2607s.m2609t(context.getApplicationContext());
                }
            }
        }

        /* renamed from: b */
        public C0411a m1869b(boolean z) {
            this.f1932b = z;
            return this;
        }
    }

    /* renamed from: b */
    public static boolean m1862b() {
        if (v5.m3299g(16)) {
            return true;
        }
        v4.m3287j("FlurryAgent", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
        return false;
    }

    /* renamed from: c */
    public static void m1863c(String str, Map<String, String> map) {
        if (m1862b()) {
            p2 m2607s = p2.m2607s();
            if (!p2.f2524j.get()) {
                v4.m3291n("FlurryAgentImpl", "Invalid call to endTimedEvent. Flurry is not initialized");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            m2607s.mo395l(new p2.C0514j(m2607s, str, hashMap, currentTimeMillis, elapsedRealtime));
        }
    }

    /* renamed from: d */
    public static m2 m1864d(String str) {
        m2 m2Var = m2.kFlurryEventFailed;
        if (!m1862b()) {
            return m2Var;
        }
        return p2.m2607s().m2608r(str, Collections.emptyMap(), false, false, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    /* renamed from: e */
    public static m2 m1865e(String str, Map<String, String> map) {
        m2 m2Var = m2.kFlurryEventFailed;
        if (!m1862b()) {
            return m2Var;
        }
        if (str == null) {
            v4.m3287j("FlurryAgent", "String eventId passed to logEvent was null.");
            return m2Var;
        }
        if (map == null) {
            v4.m3289l("FlurryAgent", "String parameters passed to logEvent was null.");
        }
        return p2.m2607s().m2608r(str, map, false, false, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    /* renamed from: f */
    public static m2 m1866f(String str, Map<String, String> map, boolean z) {
        m2 m2Var = m2.kFlurryEventFailed;
        if (!m1862b()) {
            return m2Var;
        }
        if (str == null) {
            v4.m3287j("FlurryAgent", "String eventId passed to logEvent was null.");
            return m2Var;
        }
        if (map == null) {
            v4.m3289l("FlurryAgent", "String parameters passed to logEvent was null.");
        }
        return p2.m2607s().m2608r(str, map, z, true, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    /* renamed from: g */
    public static void m1867g(String str, String str2, Throwable th, Map<String, String> map) {
        if (m1862b()) {
            p2 m2607s = p2.m2607s();
            if (!p2.f2524j.get()) {
                v4.m3291n("FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            m2607s.mo395l(new p2.C0505a(m2607s, str, currentTimeMillis, str2, th, hashMap));
        }
    }
}

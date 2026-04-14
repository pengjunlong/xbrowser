package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.a6;
import p000.pa.C0518a;
import p000.s2.C0584c;

/* loaded from: classes.dex */
public final class p2 extends c6 {

    /* renamed from: j */
    public static AtomicBoolean f2524j = new AtomicBoolean(false);

    /* renamed from: k */
    public static p2 f2525k = null;

    /* renamed from: i */
    public List<n2> f2526i;

    /* renamed from: p2$a */
    public class C0505a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ String f2527c;

        /* renamed from: d */
        public final /* synthetic */ long f2528d;

        /* renamed from: e */
        public final /* synthetic */ String f2529e;

        /* renamed from: f */
        public final /* synthetic */ Throwable f2530f;

        /* renamed from: g */
        public final /* synthetic */ Map f2531g;

        public C0505a(p2 p2Var, String str, long j, String str2, Throwable th, Map map) {
            this.f2527c = str;
            this.f2528d = j;
            this.f2529e = str2;
            this.f2530f = th;
            this.f2531g = map;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ua.m3178a().f3153f.m2841w(this.f2527c, this.f2528d, this.f2529e, this.f2530f.getClass().getName(), this.f2530f, eb.m1050a(), this.f2531g);
        }
    }

    /* renamed from: p2$b */
    public class C0506b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ j2 f2532c;

        public C0506b(p2 p2Var, j2 j2Var) {
            this.f2532c = j2Var;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ua.m3178a().f3159l.m307w(this.f2532c);
        }
    }

    /* renamed from: p2$c */
    public class C0507c extends x5 {

        /* renamed from: c */
        public final /* synthetic */ Context f2533c;

        /* renamed from: d */
        public final /* synthetic */ List f2534d;

        public C0507c(p2 p2Var, Context context, List list) {
            this.f2533c = context;
            this.f2534d = list;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            StringBuilder sb;
            File file;
            e6 m1041a = e6.m1041a();
            m1041a.f1174c.mo299a();
            m1041a.f1172a.f2093a.m2843a();
            pa paVar = m1041a.f1173b;
            File[] listFiles = new File(i6.m1605c()).listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isFile()) {
                        sb = new StringBuilder("File ");
                        file = listFiles[i];
                    } else if (listFiles[i].isDirectory()) {
                        sb = new StringBuilder("Directory ");
                        file = listFiles[i];
                    }
                    sb.append(file.getName());
                    v4.m3280c(3, "StreamingFileUtil", sb.toString());
                }
            }
            System.out.println();
            v4.m3280c(2, "VNodeFileProcessor", "Number of files already pending: in startWatching " + listFiles.length);
            paVar.m2616i(Arrays.asList(listFiles));
            paVar.mo395l(paVar.new C0518a(paVar));
            z5.m3712a();
            y4.m3589a(this.f2533c);
            z5.m3714c(this.f2534d);
            z5.m3713b(this.f2533c);
        }
    }

    /* renamed from: p2$d */
    public class C0508d extends x5 {

        /* renamed from: c */
        public final /* synthetic */ long f2535c;

        /* renamed from: d */
        public final /* synthetic */ l2 f2536d;

        public C0508d(p2 p2Var, long j, l2 l2Var) {
            this.f2535c = j;
            this.f2536d = l2Var;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ua.m3178a().f3158k.f2920m = this.f2535c;
            ua.m3178a().f3158k.m2974x(this.f2536d);
        }
    }

    /* renamed from: p2$e */
    public class C0509e extends x5 {

        /* renamed from: c */
        public final /* synthetic */ String f2537c;

        /* renamed from: d */
        public final /* synthetic */ Map f2538d;

        /* renamed from: e */
        public final /* synthetic */ boolean f2539e;

        /* renamed from: f */
        public final /* synthetic */ boolean f2540f;

        /* renamed from: g */
        public final /* synthetic */ long f2541g;

        /* renamed from: h */
        public final /* synthetic */ long f2542h;

        public C0509e(p2 p2Var, String str, Map map, boolean z, boolean z2, long j, long j2) {
            this.f2537c = str;
            this.f2538d = map;
            this.f2539e = z;
            this.f2540f = z2;
            this.f2541g = j;
            this.f2542h = j2;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            l7.m2043h(this.f2537c, this.f2538d, this.f2539e, this.f2540f, this.f2541g, this.f2542h);
        }
    }

    /* renamed from: p2$f */
    public class C0510f extends x5 {

        /* renamed from: c */
        public final /* synthetic */ int f2543c;

        /* renamed from: d */
        public final /* synthetic */ Context f2544d;

        public C0510f(p2 p2Var, int i, Context context) {
            this.f2543c = i;
            this.f2544d = context;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            if (this.f2543c != o2.f2462a) {
                g5.m1262a().m1263b(this.f2544d, null);
            }
            int i = this.f2543c;
            int i2 = o2.f2463b;
            if ((i & i2) == i2) {
                f5 m1152a = f5.m1152a();
                m1152a.f1277f = true;
                if (m1152a.f1278g) {
                    m1152a.m1160f();
                }
            }
            int i3 = this.f2543c;
            int i4 = o2.f2464c;
            if ((i3 & i4) == i4) {
                i5.m1600a().f1681d = true;
            }
        }
    }

    /* renamed from: p2$g */
    public class C0511g extends x5 {

        /* renamed from: c */
        public final /* synthetic */ boolean f2545c;

        public C0511g(p2 p2Var, boolean z) {
            this.f2545c = z;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ua.m3178a().f3164q.m56w(this.f2545c);
        }
    }

    /* renamed from: p2$h */
    public class C0512h extends x5 {

        /* renamed from: c */
        public final /* synthetic */ boolean f2546c;

        /* renamed from: d */
        public final /* synthetic */ boolean f2547d;

        public C0512h(p2 p2Var, boolean z, boolean z2) {
            this.f2546c = z;
            this.f2547d = z2;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            int identifier;
            s2 s2Var = ua.m3178a().f3155h;
            String m291b = b4.m289a().m291b();
            boolean z = this.f2546c;
            boolean z2 = this.f2547d;
            s2Var.f2894j = m291b;
            s2Var.f2895k = z;
            s2Var.f2896l = z2;
            s2Var.mo395l(s2Var.new C0584c());
            String property = System.getProperty("os.arch");
            String str = "";
            if (TextUtils.isEmpty(property)) {
                property = "";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("device.model", Build.MODEL);
            hashMap.put("build.brand", Build.BRAND);
            hashMap.put("build.id", Build.ID);
            hashMap.put("version.release", Build.VERSION.RELEASE);
            hashMap.put("build.device", Build.DEVICE);
            hashMap.put("build.product", Build.PRODUCT);
            c4.m388a();
            Context m2766a = q3.m2766a();
            if (m2766a != null && (identifier = m2766a.getResources().getIdentifier("com.flurry.crash.map_id", "string", m2766a.getPackageName())) != 0) {
                str = m2766a.getResources().getString(identifier);
            }
            hashMap.put("proguard.build.uuid", str);
            hashMap.put("device.arch", property);
            e6.m1041a().m1042b(new f9(new g9(hashMap)));
            v8.m3306h();
            h9.m1453h();
            Map<String, List<String>> m2224a = new m4().m2224a();
            if (m2224a.size() > 0) {
                e6.m1041a().m1042b(new y9(new z9(m2224a)));
            }
            x8.m3493h(ua.m3178a().f3150c.f1268j);
        }
    }

    /* renamed from: p2$i */
    public class C0513i extends x5 {
        public C0513i(p2 p2Var) {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            h9.m1453h();
            ua.m3178a().f3158k.m2975z(u3.FOREGROUND, true);
        }
    }

    /* renamed from: p2$j */
    public class C0514j extends x5 {

        /* renamed from: c */
        public final /* synthetic */ String f2548c;

        /* renamed from: d */
        public final /* synthetic */ Map f2549d;

        /* renamed from: e */
        public final /* synthetic */ long f2550e;

        /* renamed from: f */
        public final /* synthetic */ long f2551f;

        public C0514j(p2 p2Var, String str, Map map, long j, long j2) {
            this.f2548c = str;
            this.f2549d = map;
            this.f2550e = j;
            this.f2551f = j2;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            l7.m2043h(this.f2548c, this.f2549d, true, false, this.f2550e, this.f2551f);
        }
    }

    public p2() {
        super("FlurryAgentImpl", a6.m48a(a6.EnumC0007b.PUBLIC_API));
        new ArrayList();
    }

    /* renamed from: s */
    public static p2 m2607s() {
        if (f2525k == null) {
            f2525k = new p2();
        }
        return f2525k;
    }

    /* renamed from: r */
    public final m2 m2608r(String str, Map<String, String> map, boolean z, boolean z2, long j, long j2) {
        if (!f2524j.get()) {
            v4.m3291n("FlurryAgentImpl", "Invalid call to logEvent. Flurry is not initialized");
            return null;
        }
        if (v5.m3294b(str).length() == 0) {
            return m2.kFlurryEventFailed;
        }
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        m2 m2Var = hashMap.size() > 10 ? m2.kFlurryEventParamsCountExceeded : m2.kFlurryEventRecorded;
        mo395l(new C0509e(this, str, hashMap, z, z2, j, j2));
        return m2Var;
    }

    /* renamed from: t */
    public final void m2609t(Context context) {
        if (context instanceof Activity) {
            v4.m3282e("FlurryAgentImpl", "Activity's session is controlled by Flurry SDK");
        } else if (f2524j.get()) {
            mo395l(new C0513i(this));
        } else {
            v4.m3291n("FlurryAgentImpl", "Invalid call to onStartSession. Flurry is not initialized");
        }
    }
}

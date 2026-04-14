package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p000.a5;
import p000.a6;
import p000.c5;
import p000.i4;

/* loaded from: classes.dex */
public abstract class g4 extends c6 {

    /* renamed from: i */
    public final String f1431i;

    /* renamed from: j */
    public String f1432j;

    /* renamed from: k */
    public f4 f1433k;

    /* renamed from: l */
    public Set<String> f1434l;

    /* renamed from: m */
    public i4 f1435m;

    /* renamed from: n */
    public l3 f1436n;

    /* renamed from: o */
    public va<k3> f1437o;

    /* renamed from: g4$a */
    public class C0321a implements va<k3> {
        public C0321a() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(k3 k3Var) {
            k3 k3Var2 = k3Var;
            v4.m3289l(g4.this.f1431i, "NetworkAvailabilityChanged : NetworkAvailable = " + k3Var2.f1943a);
            if (k3Var2.f1943a) {
                g4.this.m1258w();
            }
        }
    }

    /* renamed from: g4$b */
    public class C0322b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ byte[] f1439c;

        /* renamed from: d */
        public final /* synthetic */ String f1440d;

        /* renamed from: e */
        public final /* synthetic */ String f1441e;

        public C0322b(byte[] bArr, String str, String str2) {
            this.f1439c = bArr;
            this.f1440d = str;
            this.f1441e = str2;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            g4.this.m1259x(this.f1439c, this.f1440d, this.f1441e);
        }
    }

    /* renamed from: g4$c */
    public class C0323c extends x5 {
        public C0323c() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            g4.this.m1260y();
        }
    }

    /* renamed from: g4$d */
    public class C0324d implements a5.InterfaceC0005b<byte[], String> {

        /* renamed from: a */
        public final /* synthetic */ String f1444a;

        /* renamed from: b */
        public final /* synthetic */ String f1445b;

        /* renamed from: c */
        public final /* synthetic */ String f1446c;

        /* renamed from: g4$d$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ int f1448c;

            /* renamed from: d */
            public final /* synthetic */ String f1449d;

            public a(int i, String str) {
                this.f1448c = i;
                this.f1449d = str;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                g4.this.mo1255t(this.f1448c, g4.m1250r(this.f1449d), C0324d.this.f1444a);
            }
        }

        public C0324d(String str, String str2, String str3) {
            this.f1444a = str;
            this.f1445b = str2;
            this.f1446c = str3;
        }

        @Override // p000.a5.InterfaceC0005b
        /* renamed from: a */
        public final /* synthetic */ void mo47a(a5<byte[], String> a5Var, String str) {
            String str2 = str;
            int i = a5Var.f285r;
            if (i != 200) {
                g4.this.mo395l(new a(i, str2));
            }
            if (i != 200 && i != 400) {
                v4.m3292o(g4.this.f1431i, "Analytics report sent with error " + this.f1445b);
                g4 g4Var = g4.this;
                g4Var.mo395l(g4Var.new C0326f(this.f1444a));
                return;
            }
            v4.m3292o(g4.this.f1431i, "Analytics report sent to " + this.f1445b);
            v4.m3280c(3, g4.this.f1431i, "FlurryDataSender: report " + this.f1444a + " sent. HTTP response: " + i);
            g4 g4Var2 = g4.this;
            g4Var2.mo395l(g4Var2.new C0325e(i, this.f1444a, this.f1446c));
            g4.this.m1258w();
        }
    }

    /* renamed from: g4$e */
    public class C0325e extends x5 {

        /* renamed from: c */
        public final /* synthetic */ int f1451c;

        /* renamed from: d */
        public final /* synthetic */ String f1452d;

        /* renamed from: e */
        public final /* synthetic */ String f1453e;

        public C0325e(int i, String str, String str2) {
            this.f1451c = i;
            this.f1452d = str;
            this.f1453e = str2;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            f4 f4Var = g4.this.f1433k;
            if (f4Var != null) {
                if (this.f1451c == 200) {
                    f4Var.mo303a();
                } else {
                    f4Var.mo304d();
                }
            }
            if (!g4.this.f1435m.m1595e(this.f1452d, this.f1453e)) {
                v4.m3280c(6, g4.this.f1431i, "Internal error. Block wasn't deleted with id = " + this.f1452d);
            }
            if (g4.this.f1434l.remove(this.f1452d)) {
                return;
            }
            v4.m3280c(6, g4.this.f1431i, "Internal error. Block with id = " + this.f1452d + " was not in progress state");
        }
    }

    /* renamed from: g4$f */
    public class C0326f extends x5 {

        /* renamed from: c */
        public final /* synthetic */ String f1455c;

        public C0326f(String str) {
            this.f1455c = str;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            f4 f4Var = g4.this.f1433k;
            if (f4Var != null) {
                f4Var.mo304d();
            }
            if (g4.this.f1434l.remove(this.f1455c)) {
                return;
            }
            v4.m3280c(6, g4.this.f1431i, "Internal error. Block with id = " + this.f1455c + " was not in progress state");
        }
    }

    public g4(String str, String str2) {
        super(str2, a6.m48a(a6.EnumC0007b.REPORTS));
        this.f1434l = new HashSet();
        this.f1436n = ua.m3178a().f3149b;
        C0321a c0321a = new C0321a();
        this.f1437o = c0321a;
        this.f1431i = str2;
        this.f1432j = "AnalyticsData_";
        this.f1436n.mo37s(c0321a);
        this.f1435m = new i4(str);
    }

    /* renamed from: r */
    public static /* synthetic */ String m1250r(String str) {
        if (str != null && str.contains("<title>") && str.contains("</title>")) {
            return str.substring(str.indexOf("<title>") + 7, str.indexOf("</title>"));
        }
        StringBuilder sb = new StringBuilder("Can not parse http error message: ");
        if (str == null) {
            str = "NULL";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: A */
    public final boolean m1252A() {
        return m1253B() <= 5;
    }

    /* renamed from: B */
    public final int m1253B() {
        return this.f1434l.size();
    }

    /* renamed from: a */
    public final void m1254a() {
        i4 i4Var = this.f1435m;
        String str = i4Var.f1675a;
        i4Var.f1676b = new LinkedHashMap<>();
        ArrayList<String> arrayList = new ArrayList();
        File fileStreamPath = q3.m2766a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        v4.m3280c(5, "FlurryDataSenderIndex", "isOldIndexFilePresent: for " + str + fileStreamPath.exists());
        if (fileStreamPath.exists()) {
            List<String> m1591a = i4Var.m1591a(str);
            if (m1591a != null && m1591a.size() > 0) {
                arrayList.addAll(m1591a);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i4Var.m1596f((String) it.next());
                }
            }
            i4.m1588g(str);
        } else {
            List list = (List) new sa(q3.m2766a().getFileStreamPath(i4.m1589h(i4Var.f1675a)), str, 1, new i4.C0371a(i4Var)).m2981a();
            if (list == null) {
                v4.m3289l("FlurryDataSenderIndex", "New main file also not found. returning..");
                m1258w();
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((j4) it2.next()).f1884a);
                }
            }
        }
        for (String str2 : arrayList) {
            List<String> m1597i = i4Var.m1597i(str2);
            if (m1597i != null && !m1597i.isEmpty()) {
                i4Var.f1676b.put(str2, m1597i);
            }
        }
        m1258w();
    }

    /* renamed from: t */
    public abstract void mo1255t(int i, String str, String str2);

    /* renamed from: u */
    public final void m1256u(f4 f4Var) {
        this.f1433k = f4Var;
    }

    /* renamed from: v */
    public final void m1257v(byte[] bArr, String str, String str2) {
        if (bArr == null || bArr.length == 0) {
            v4.m3280c(6, this.f1431i, "Report that has to be sent is EMPTY or NULL");
        } else {
            mo395l(new C0322b(bArr, str, str2));
            m1258w();
        }
    }

    /* renamed from: w */
    public final void m1258w() {
        mo395l(new C0323c());
    }

    /* renamed from: x */
    public final void m1259x(byte[] bArr, String str, String str2) {
        String str3 = this.f1432j + str + "_" + str2;
        h4 h4Var = new h4(bArr);
        String str4 = h4Var.f1582a;
        h4.m1441b(str4).m2982b(h4Var);
        v4.m3280c(5, this.f1431i, "Saving Block File " + str4 + " at " + q3.m2766a().getFileStreamPath(h4.m1440a(str4)));
        this.f1435m.m1593c(h4Var, str3);
    }

    /* JADX WARN: Type inference failed for: r6v11, types: [RequestObjectType, byte[]] */
    /* renamed from: y */
    public final void m1260y() {
        String str;
        String str2;
        if (!o4.m2477a()) {
            v4.m3280c(5, this.f1431i, "Reports were not sent! No Internet connection!");
            return;
        }
        ArrayList<String> arrayList = new ArrayList(this.f1435m.f1676b.keySet());
        if (arrayList.isEmpty()) {
            v4.m3280c(4, this.f1431i, "No more reports to send.");
            return;
        }
        for (String str3 : arrayList) {
            if (!m1252A()) {
                return;
            }
            List<String> m1598j = this.f1435m.m1598j(str3);
            v4.m3280c(4, this.f1431i, "Number of not sent blocks = " + m1598j.size());
            for (String str4 : m1598j) {
                if (!this.f1434l.contains(str4)) {
                    if (m1252A()) {
                        h4 m2981a = h4.m1441b(str4).m2981a();
                        if (m2981a == null) {
                            str = this.f1431i;
                            str2 = "Internal ERROR! Cannot read!";
                        } else {
                            ?? r6 = m2981a.f1583b;
                            if (r6 == 0 || r6.length == 0) {
                                str = this.f1431i;
                                str2 = "Internal ERROR! Report is empty!";
                            } else {
                                v4.m3280c(5, this.f1431i, "Reading block info ".concat(String.valueOf(str4)));
                                this.f1434l.add(str4);
                                String mo1261z = mo1261z();
                                v4.m3280c(4, this.f1431i, "FlurryDataSender: start upload data with id = " + str4 + " to " + mo1261z);
                                a5 a5Var = new a5();
                                a5Var.f274g = mo1261z;
                                a5Var.f3649c = 100000;
                                a5Var.f275h = c5.EnumC0063c.kPost;
                                a5Var.m389b("Content-Type", "application/octet-stream");
                                a5Var.m389b("X-Flurry-Api-Key", b4.m289a().m291b());
                                a5Var.f18A = new j5();
                                a5Var.f19B = new o5();
                                a5Var.f21y = r6;
                                s2 s2Var = ua.m3178a().f3155h;
                                a5Var.f288u = s2Var != null && s2Var.f2896l;
                                a5Var.f20x = new C0324d(str4, mo1261z, str3);
                                p4.m2610f().m3053c(this, a5Var);
                            }
                        }
                        v4.m3280c(6, str, str2);
                        this.f1435m.m1595e(str4, str3);
                    }
                }
            }
        }
    }

    /* renamed from: z */
    public abstract String mo1261z();
}

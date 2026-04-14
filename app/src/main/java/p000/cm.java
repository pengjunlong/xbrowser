package p000;

import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p000.nk;

/* loaded from: classes.dex */
public final class cm {

    /* renamed from: a */
    public static final Comparator<String> f418a = new C0096a();

    /* renamed from: b */
    public static final String f419b = yk.m3616f().m3621g();

    /* renamed from: c */
    public static final String f420c = f419b + "-Sent-Millis";

    /* renamed from: d */
    public static final String f421d = f419b + "-Received-Millis";

    /* renamed from: cm$a */
    public static class C0096a implements Comparator<String> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
        }
    }

    static {
        String str = f419b + "-Selected-Protocol";
        String str2 = f419b + "-Response-Source";
    }

    /* renamed from: a */
    public static void m542a(nk.C0490b c0490b, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                if (!entry.getValue().isEmpty()) {
                    c0490b.m2396f(key, m543b(entry.getValue()));
                }
            }
        }
    }

    /* renamed from: b */
    public static String m543b(List<String> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(list.get(i));
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static long m544c(gk gkVar) {
        return m550i(gkVar.m1364a("Content-Length"));
    }

    /* renamed from: d */
    public static long m545d(nk nkVar) {
        return m544c(nkVar.m2383i());
    }

    /* renamed from: e */
    public static long m546e(pk pkVar) {
        return m544c(pkVar.m2709r());
    }

    /* renamed from: f */
    public static boolean m547f(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: g */
    public static List<wj> m548g(gk gkVar, String str) {
        ArrayList arrayList = new ArrayList();
        int m1368g = gkVar.m1368g();
        for (int i = 0; i < m1368g; i++) {
            if (str.equalsIgnoreCase(gkVar.m1366d(i))) {
                String m1369h = gkVar.m1369h(i);
                int i2 = 0;
                while (i2 < m1369h.length()) {
                    int m3354b = vl.m3354b(m1369h, i2, " ");
                    String trim = m1369h.substring(i2, m3354b).trim();
                    int m3355c = vl.m3355c(m1369h, m3354b);
                    if (!m1369h.regionMatches(true, m3355c, "realm=\"", 0, 7)) {
                        break;
                    }
                    int i3 = m3355c + 7;
                    int m3354b2 = vl.m3354b(m1369h, i3, "\"");
                    String substring = m1369h.substring(i3, m3354b2);
                    i2 = vl.m3355c(m1369h, vl.m3354b(m1369h, m3354b2 + 1, ",") + 1);
                    arrayList.add(new wj(trim, substring));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static nk m549h(qj qjVar, pk pkVar, Proxy proxy) {
        return pkVar.m2705n() == 407 ? qjVar.mo2823b(proxy, pkVar) : qjVar.mo2822a(proxy, pkVar);
    }

    /* renamed from: i */
    public static long m550i(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: j */
    public static Map<String, List<String>> m551j(gk gkVar, String str) {
        TreeMap treeMap = new TreeMap(f418a);
        int m1368g = gkVar.m1368g();
        for (int i = 0; i < m1368g; i++) {
            String m1366d = gkVar.m1366d(i);
            String m1369h = gkVar.m1369h(i);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(m1366d);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(m1369h);
            treeMap.put(m1366d, Collections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, Collections.unmodifiableList(Collections.singletonList(str)));
        }
        return Collections.unmodifiableMap(treeMap);
    }
}

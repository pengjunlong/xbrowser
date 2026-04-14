package p000;

/* loaded from: classes.dex */
public final class am {
    /* renamed from: a */
    public static boolean m140a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: b */
    public static boolean m141b(String str) {
        return m143d(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    /* renamed from: c */
    public static boolean m142c(String str) {
        return !str.equals("PROPFIND");
    }

    /* renamed from: d */
    public static boolean m143d(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}

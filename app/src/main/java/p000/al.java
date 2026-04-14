package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Array;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class al {

    /* renamed from: a */
    public static final byte[] f87a = new byte[0];

    /* renamed from: b */
    public static final String[] f88b = new String[0];

    /* renamed from: c */
    public static final Charset f89c = Charset.forName("UTF-8");

    /* renamed from: al$a */
    public static class ThreadFactoryC0023a implements ThreadFactory {

        /* renamed from: a */
        public final /* synthetic */ String f90a;

        /* renamed from: b */
        public final /* synthetic */ boolean f91b;

        public ThreadFactoryC0023a(String str, boolean z) {
            this.f90a = str;
            this.f91b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f90a);
            thread.setDaemon(this.f91b);
            return thread;
        }
    }

    /* renamed from: a */
    public static void m122a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: b */
    public static void m123b(Closeable closeable, Closeable closeable2) {
        try {
            closeable.close();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            closeable2.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new AssertionError(th);
        }
        throw ((Error) th);
    }

    /* renamed from: c */
    public static void m124c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static void m125d(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m136o(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public static String[] m126e(String[] strArr, String str) {
        int length = strArr.length + 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length - 1] = str;
        return strArr2;
    }

    /* renamed from: f */
    public static boolean m127f(String[] strArr, String str) {
        return Arrays.asList(strArr).contains(str);
    }

    /* renamed from: g */
    public static boolean m128g(kn knVar, int i, TimeUnit timeUnit) {
        try {
            return m138q(knVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m129h(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: i */
    public static String m130i(hk hkVar) {
        if (hkVar.m1534A() == hk.m1526i(hkVar.m1537E())) {
            return hkVar.m1546q();
        }
        return hkVar.m1546q() + ":" + hkVar.m1534A();
    }

    /* renamed from: j */
    public static <T> List<T> m131j(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: k */
    public static <T> List<T> m132k(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: l */
    public static <K, V> Map<K, V> m133l(Map<K, V> map) {
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    /* renamed from: m */
    public static <T> List<T> m134m(T[] tArr, T[] tArr2) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            int length = tArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    T t2 = tArr2[i];
                    if (t.equals(t2)) {
                        arrayList.add(t2);
                        break;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static <T> T[] m135n(Class<T> cls, T[] tArr, T[] tArr2) {
        List m134m = m134m(tArr, tArr2);
        return (T[]) m134m.toArray((Object[]) Array.newInstance((Class<?>) cls, m134m.size()));
    }

    /* renamed from: o */
    public static boolean m136o(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: p */
    public static xm m137p(xm xmVar) {
        try {
            return xm.m3567h(MessageDigest.getInstance("SHA-1").digest(xmVar.mo1725l()));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: q */
    public static boolean m138q(kn knVar, int i, TimeUnit timeUnit) {
        long nanoTime = System.nanoTime();
        long mo146c = knVar.mo370e().mo148e() ? knVar.mo370e().mo146c() - nanoTime : Long.MAX_VALUE;
        knVar.mo370e().mo147d(Math.min(mo146c, timeUnit.toNanos(i)) + nanoTime);
        try {
            um umVar = new um();
            while (knVar.mo371v(umVar, 2048L) != -1) {
                umVar.m3233K();
            }
            ln mo370e = knVar.mo370e();
            if (mo146c == Long.MAX_VALUE) {
                mo370e.mo144a();
            } else {
                mo370e.mo147d(nanoTime + mo146c);
            }
            return true;
        } catch (InterruptedIOException unused) {
            ln mo370e2 = knVar.mo370e();
            if (mo146c == Long.MAX_VALUE) {
                mo370e2.mo144a();
            } else {
                mo370e2.mo147d(nanoTime + mo146c);
            }
            return false;
        } catch (Throwable th) {
            ln mo370e3 = knVar.mo370e();
            if (mo146c == Long.MAX_VALUE) {
                mo370e3.mo144a();
            } else {
                mo370e3.mo147d(nanoTime + mo146c);
            }
            throw th;
        }
    }

    /* renamed from: r */
    public static ThreadFactory m139r(String str, boolean z) {
        return new ThreadFactoryC0023a(str, z);
    }
}

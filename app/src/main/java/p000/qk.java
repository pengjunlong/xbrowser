package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class qk implements Closeable {
    /* renamed from: K */
    public final InputStream m2824K() {
        return mo1002P().mo1228I();
    }

    /* renamed from: L */
    public final byte[] m2825L() {
        long mo1000N = mo1000N();
        if (mo1000N > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + mo1000N);
        }
        wm mo1002P = mo1002P();
        try {
            byte[] mo1234t = mo1002P.mo1234t();
            al.m124c(mo1002P);
            if (mo1000N == -1 || mo1000N == mo1234t.length) {
                return mo1234t;
            }
            throw new IOException("Content-Length and stream length disagree");
        } catch (Throwable th) {
            al.m124c(mo1002P);
            throw th;
        }
    }

    /* renamed from: M */
    public final Charset m2826M() {
        jk mo1001O = mo1001O();
        return mo1001O != null ? mo1001O.m1826b(al.f89c) : al.f89c;
    }

    /* renamed from: N */
    public abstract long mo1000N();

    /* renamed from: O */
    public abstract jk mo1001O();

    /* renamed from: P */
    public abstract wm mo1002P();

    /* renamed from: Q */
    public final String m2827Q() {
        return new String(m2825L(), m2826M().name());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mo1002P().close();
    }
}

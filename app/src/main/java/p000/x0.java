package p000;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
public class x0 extends Writer {

    /* renamed from: a */
    public final String f3425a;

    /* renamed from: b */
    public StringBuilder f3426b = new StringBuilder(128);

    public x0(String str) {
        this.f3425a = str;
    }

    /* renamed from: K */
    public final void m3484K() {
        if (this.f3426b.length() > 0) {
            Log.d(this.f3425a, this.f3426b.toString());
            StringBuilder sb = this.f3426b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m3484K();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m3484K();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m3484K();
            } else {
                this.f3426b.append(c);
            }
        }
    }
}

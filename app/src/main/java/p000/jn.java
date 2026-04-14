package p000;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface jn extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* renamed from: e */
    ln mo1013e();

    void flush();

    /* renamed from: h */
    void mo1014h(um umVar, long j);
}

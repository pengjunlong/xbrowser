package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class p5<T> implements n5<T> {

    /* renamed from: a */
    public final String f2553a;

    /* renamed from: b */
    public final int f2554b;

    /* renamed from: c */
    public final q5<T> f2555c;

    /* renamed from: p5$a */
    public class C0515a extends DataOutputStream {
        public C0515a(p5 p5Var, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: p5$b */
    public class C0516b extends DataInputStream {
        public C0516b(p5 p5Var, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public p5(String str, int i, q5<T> q5Var) {
        this.f2553a = str;
        this.f2554b = i;
        this.f2555c = q5Var;
    }

    @Override // p000.n5
    /* renamed from: a */
    public final void mo1443a(OutputStream outputStream, T t) {
        if (outputStream == null || this.f2555c == null) {
            return;
        }
        C0515a c0515a = new C0515a(this, outputStream);
        c0515a.writeUTF(this.f2553a);
        c0515a.writeInt(this.f2554b);
        this.f2555c.mo1442a(this.f2554b).mo1443a(c0515a, t);
        c0515a.flush();
    }

    @Override // p000.n5
    /* renamed from: b */
    public final T mo1444b(InputStream inputStream) {
        if (inputStream == null || this.f2555c == null) {
            return null;
        }
        C0516b c0516b = new C0516b(this, inputStream);
        String readUTF = c0516b.readUTF();
        if (this.f2553a.equals(readUTF)) {
            return this.f2555c.mo1442a(c0516b.readInt()).mo1444b(c0516b);
        }
        throw new IOException("Signature: " + readUTF + " is invalid");
    }
}

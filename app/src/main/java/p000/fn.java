package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class fn implements wm {

    /* renamed from: a */
    public final um f1406a;

    /* renamed from: b */
    public final kn f1407b;

    /* renamed from: c */
    public boolean f1408c;

    /* renamed from: fn$a */
    public class C0318a extends InputStream {
        public C0318a() {
        }

        @Override // java.io.InputStream
        public int available() {
            if (fn.this.f1408c) {
                throw new IOException("closed");
            }
            return (int) Math.min(fn.this.f1406a.f3213b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            fn.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            if (fn.this.f1408c) {
                throw new IOException("closed");
            }
            fn fnVar = fn.this;
            um umVar = fnVar.f1406a;
            if (umVar.f3213b == 0 && fnVar.f1407b.mo371v(umVar, 2048L) == -1) {
                return -1;
            }
            return fn.this.f1406a.readByte() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (fn.this.f1408c) {
                throw new IOException("closed");
            }
            mn.m2270b(bArr.length, i, i2);
            fn fnVar = fn.this;
            um umVar = fnVar.f1406a;
            if (umVar.f3213b == 0 && fnVar.f1407b.mo371v(umVar, 2048L) == -1) {
                return -1;
            }
            return fn.this.f1406a.m3240R(bArr, i, i2);
        }

        public String toString() {
            return fn.this + ".inputStream()";
        }
    }

    public fn(kn knVar) {
        this(knVar, new um());
    }

    public fn(kn knVar, um umVar) {
        if (knVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f1406a = umVar;
        this.f1407b = knVar;
    }

    @Override // p000.wm
    /* renamed from: A */
    public void mo1223A(long j) {
        if (this.f1408c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            um umVar = this.f1406a;
            if (umVar.f3213b == 0 && this.f1407b.mo371v(umVar, 2048L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, this.f1406a.m3247Y());
            this.f1406a.mo1223A(min);
            j -= min;
        }
    }

    @Override // p000.wm
    /* renamed from: B */
    public boolean mo1224B() {
        if (this.f1408c) {
            throw new IllegalStateException("closed");
        }
        return this.f1406a.mo1224B() && this.f1407b.mo371v(this.f1406a, 2048L) == -1;
    }

    @Override // p000.wm
    /* renamed from: F */
    public long mo1225F(byte b) {
        return m1229L(b, 0L);
    }

    @Override // p000.wm
    /* renamed from: G */
    public byte[] mo1226G(long j) {
        mo1235u(j);
        return this.f1406a.mo1226G(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        if (r1 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // p000.wm
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo1227H() {
        mo1235u(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m1230M(i2)) {
                break;
            }
            byte m3238P = this.f1406a.m3238P(i);
            if ((m3238P < 48 || m3238P > 57) && ((m3238P < 97 || m3238P > 102) && (m3238P < 65 || m3238P > 70))) {
                break;
            }
            i = i2;
        }
        return this.f1406a.mo1227H();
    }

    @Override // p000.wm
    /* renamed from: I */
    public InputStream mo1228I() {
        return new C0318a();
    }

    /* renamed from: L */
    public long m1229L(byte b, long j) {
        um umVar;
        if (this.f1408c) {
            throw new IllegalStateException("closed");
        }
        do {
            umVar = this.f1406a;
            if (j < umVar.f3213b) {
                while (true) {
                    long m3239Q = this.f1406a.m3239Q(b, j);
                    if (m3239Q != -1) {
                        return m3239Q;
                    }
                    um umVar2 = this.f1406a;
                    long j2 = umVar2.f3213b;
                    if (this.f1407b.mo371v(umVar2, 2048L) == -1) {
                        return -1L;
                    }
                    j = j2;
                }
            }
        } while (this.f1407b.mo371v(umVar, 2048L) != -1);
        return -1L;
    }

    /* renamed from: M */
    public boolean m1230M(long j) {
        um umVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f1408c) {
            throw new IllegalStateException("closed");
        }
        do {
            umVar = this.f1406a;
            if (umVar.f3213b >= j) {
                return true;
            }
        } while (this.f1407b.mo371v(umVar, 2048L) != -1);
        return false;
    }

    @Override // p000.wm
    /* renamed from: c */
    public um mo1231c() {
        return this.f1406a;
    }

    @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1408c) {
            return;
        }
        this.f1408c = true;
        this.f1407b.close();
        this.f1406a.m3233K();
    }

    @Override // p000.kn
    /* renamed from: e */
    public ln mo370e() {
        return this.f1407b.mo370e();
    }

    @Override // p000.wm
    /* renamed from: l */
    public short mo1232l() {
        mo1235u(2L);
        return this.f1406a.mo1232l();
    }

    @Override // p000.wm
    /* renamed from: o */
    public String mo1233o() {
        long mo1225F = mo1225F((byte) 10);
        if (mo1225F != -1) {
            return this.f1406a.m3246X(mo1225F);
        }
        um umVar = new um();
        um umVar2 = this.f1406a;
        umVar2.m3236N(umVar, 0L, Math.min(32L, umVar2.m3247Y()));
        throw new EOFException("\\n not found: size=" + this.f1406a.m3247Y() + " content=" + umVar.m3241S().mo1720f() + "...");
    }

    @Override // p000.wm
    public byte readByte() {
        mo1235u(1L);
        return this.f1406a.readByte();
    }

    @Override // p000.wm
    public int readInt() {
        mo1235u(4L);
        return this.f1406a.readInt();
    }

    @Override // p000.wm
    public short readShort() {
        mo1235u(2L);
        return this.f1406a.readShort();
    }

    @Override // p000.wm
    /* renamed from: t */
    public byte[] mo1234t() {
        this.f1406a.mo1105p(this.f1407b);
        return this.f1406a.mo1234t();
    }

    public String toString() {
        return "buffer(" + this.f1407b + ")";
    }

    @Override // p000.wm
    /* renamed from: u */
    public void mo1235u(long j) {
        if (!m1230M(j)) {
            throw new EOFException();
        }
    }

    @Override // p000.kn
    /* renamed from: v */
    public long mo371v(um umVar, long j) {
        if (umVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f1408c) {
            throw new IllegalStateException("closed");
        }
        um umVar2 = this.f1406a;
        if (umVar2.f3213b == 0 && this.f1407b.mo371v(umVar2, 2048L) == -1) {
            return -1L;
        }
        return this.f1406a.mo371v(umVar, Math.min(j, this.f1406a.f3213b));
    }

    @Override // p000.wm
    /* renamed from: w */
    public xm mo1236w(long j) {
        mo1235u(j);
        return this.f1406a.mo1236w(j);
    }

    @Override // p000.wm
    /* renamed from: y */
    public int mo1237y() {
        mo1235u(4L);
        return this.f1406a.mo1237y();
    }
}

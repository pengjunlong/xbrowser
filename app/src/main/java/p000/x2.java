package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class x2 {

    /* renamed from: a */
    public final boolean f3428a;

    /* renamed from: b */
    public final byte[] f3429b;

    /* renamed from: c */
    public final byte[] f3430c;

    /* renamed from: d */
    public final int f3431d;

    /* renamed from: x2$a */
    public static class C0697a implements n5<x2> {

        /* renamed from: x2$a$a */
        public class a extends DataOutputStream {
            public a(C0697a c0697a, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: x2$a$b */
        public class b extends DataInputStream {
            public b(C0697a c0697a, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        @Override // p000.n5
        /* renamed from: a */
        public final /* synthetic */ void mo1443a(OutputStream outputStream, x2 x2Var) {
            x2 x2Var2 = x2Var;
            if (outputStream == null || x2Var2 == null) {
                return;
            }
            a aVar = new a(this, outputStream);
            aVar.writeBoolean(x2Var2.f3428a);
            byte[] bArr = x2Var2.f3429b;
            if (bArr == null) {
                aVar.writeInt(0);
            } else {
                aVar.writeInt(bArr.length);
                aVar.write(x2Var2.f3429b);
            }
            byte[] bArr2 = x2Var2.f3430c;
            if (bArr2 == null) {
                aVar.writeInt(0);
            } else {
                aVar.writeInt(bArr2.length);
                aVar.write(x2Var2.f3430c);
            }
            aVar.writeInt(x2Var2.f3431d);
            aVar.flush();
        }

        @Override // p000.n5
        /* renamed from: b */
        public final /* synthetic */ x2 mo1444b(InputStream inputStream) {
            byte[] bArr;
            byte[] bArr2 = null;
            if (inputStream == null) {
                return null;
            }
            b bVar = new b(this, inputStream);
            boolean readBoolean = bVar.readBoolean();
            int readInt = bVar.readInt();
            if (readInt > 0) {
                bArr = new byte[readInt];
                bVar.read(bArr, 0, readInt);
            } else {
                bArr = null;
            }
            int readInt2 = bVar.readInt();
            if (readInt2 > 0) {
                bArr2 = new byte[readInt2];
                bVar.read(bArr2, 0, readInt2);
            }
            return new x2(bArr2, bArr, readBoolean, bVar.readInt());
        }
    }

    public x2(byte[] bArr, byte[] bArr2, boolean z, int i) {
        this.f3429b = bArr2;
        this.f3430c = bArr;
        this.f3428a = z;
        this.f3431d = i;
    }
}

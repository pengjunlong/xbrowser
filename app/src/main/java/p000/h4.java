package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* loaded from: classes.dex */
public final class h4 {

    /* renamed from: a */
    public String f1582a;

    /* renamed from: b */
    public byte[] f1583b;

    /* renamed from: h4$a */
    public static class C0360a implements q5<h4> {
        @Override // p000.q5
        /* renamed from: a */
        public final n5<h4> mo1442a(int i) {
            return new C0361b(i);
        }
    }

    /* renamed from: h4$b */
    public static class C0361b implements n5<h4> {

        /* renamed from: a */
        public int f1584a;

        /* renamed from: h4$b$a */
        public class a extends DataOutputStream {
            public a(C0361b c0361b, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: h4$b$b */
        public class b extends DataInputStream {
            public b(C0361b c0361b, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        public C0361b(int i) {
            this.f1584a = 1;
            this.f1584a = i;
        }

        @Override // p000.n5
        /* renamed from: a */
        public final /* synthetic */ void mo1443a(OutputStream outputStream, h4 h4Var) {
            h4 h4Var2 = h4Var;
            if (outputStream == null || h4Var2 == null) {
                return;
            }
            a aVar = new a(this, outputStream);
            int length = h4Var2.f1583b.length;
            if (this.f1584a == 1) {
                aVar.writeShort(length);
            } else {
                aVar.writeInt(length);
            }
            aVar.write(h4Var2.f1583b);
            aVar.writeShort(0);
            aVar.flush();
        }

        @Override // p000.n5
        /* renamed from: b */
        public final /* synthetic */ h4 mo1444b(InputStream inputStream) {
            if (inputStream == null) {
                return null;
            }
            b bVar = new b(this, inputStream);
            h4 h4Var = new h4((byte) 0);
            int readShort = this.f1584a == 1 ? bVar.readShort() : bVar.readInt();
            if (readShort == 0) {
                return null;
            }
            byte[] bArr = new byte[readShort];
            h4Var.f1583b = bArr;
            bVar.readFully(bArr);
            bVar.readUnsignedShort();
            return h4Var;
        }
    }

    public h4() {
        this.f1582a = null;
        this.f1583b = null;
    }

    public /* synthetic */ h4(byte b) {
        this();
    }

    public h4(byte[] bArr) {
        this.f1582a = null;
        this.f1583b = null;
        this.f1582a = UUID.randomUUID().toString();
        this.f1583b = bArr;
    }

    /* renamed from: a */
    public static String m1440a(String str) {
        return ".yflurrydatasenderblock.".concat(String.valueOf(str));
    }

    /* renamed from: b */
    public static sa<h4> m1441b(String str) {
        return new sa<>(q3.m2766a().getFileStreamPath(m1440a(str)), ".yflurrydatasenderblock.", 2, new C0360a());
    }
}

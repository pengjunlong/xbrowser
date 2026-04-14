package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class j4 {

    /* renamed from: a */
    public String f1884a;

    /* renamed from: j4$a */
    public static class C0399a implements n5<j4> {

        /* renamed from: j4$a$a */
        public class a extends DataOutputStream {
            public a(C0399a c0399a, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: j4$a$b */
        public class b extends DataInputStream {
            public b(C0399a c0399a, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        @Override // p000.n5
        /* renamed from: a */
        public final /* synthetic */ void mo1443a(OutputStream outputStream, j4 j4Var) {
            j4 j4Var2 = j4Var;
            if (outputStream == null || j4Var2 == null) {
                return;
            }
            a aVar = new a(this, outputStream);
            aVar.writeUTF(j4Var2.f1884a);
            aVar.flush();
        }

        @Override // p000.n5
        /* renamed from: b */
        public final /* synthetic */ j4 mo1444b(InputStream inputStream) {
            if (inputStream == null) {
                return null;
            }
            b bVar = new b(this, inputStream);
            j4 j4Var = new j4((byte) 0);
            j4Var.f1884a = bVar.readUTF();
            return j4Var;
        }
    }

    public j4() {
    }

    public /* synthetic */ j4(byte b) {
        this();
    }

    public j4(String str) {
        this.f1884a = str;
    }
}

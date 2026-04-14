package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class m5<T> implements n5<List<T>> {

    /* renamed from: a */
    public n5<T> f2214a;

    /* renamed from: m5$a */
    public class C0456a extends DataOutputStream {
        public C0456a(m5 m5Var, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: m5$b */
    public class C0457b extends DataInputStream {
        public C0457b(m5 m5Var, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public m5(n5<T> n5Var) {
        this.f2214a = n5Var;
    }

    @Override // p000.n5
    /* renamed from: a */
    public final /* synthetic */ void mo1443a(OutputStream outputStream, Object obj) {
        List list = (List) obj;
        if (outputStream != null) {
            C0456a c0456a = new C0456a(this, outputStream);
            int size = list != null ? list.size() : 0;
            c0456a.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f2214a.mo1443a(outputStream, list.get(i));
            }
            c0456a.flush();
        }
    }

    @Override // p000.n5
    /* renamed from: b */
    public final /* synthetic */ Object mo1444b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        int readInt = new C0457b(this, inputStream).readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            T mo1444b = this.f2214a.mo1444b(inputStream);
            if (mo1444b == null) {
                throw new IOException("Missing record.");
            }
            arrayList.add(mo1444b);
        }
        return arrayList;
    }
}

package p000;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* loaded from: classes.dex */
public class gj extends ij {

    /* renamed from: c */
    public InputStream f1536c;

    /* renamed from: d */
    public OutputStream f1537d;

    /* renamed from: e */
    public InterfaceC0342a f1538e;

    /* renamed from: f */
    public byte[] f1539f = new byte[8192];

    /* renamed from: gj$a */
    public interface InterfaceC0342a {
        /* renamed from: a */
        void mo67a();

        /* renamed from: d */
        void mo70d(byte[] bArr, int i);

        /* renamed from: g */
        void mo73g();
    }

    public gj(InputStream inputStream, OutputStream outputStream, InterfaceC0342a interfaceC0342a) {
        this.f1538e = null;
        this.f1536c = inputStream;
        this.f1537d = outputStream;
        this.f1538e = interfaceC0342a;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        PrintStream printStream;
        StringBuilder sb;
        System.out.println("===========  create output pipe to send data ===============");
        InterfaceC0342a interfaceC0342a = this.f1538e;
        if (interfaceC0342a != null) {
            interfaceC0342a.mo67a();
        }
        int i = 0;
        while (true) {
            try {
                try {
                    int read = this.f1536c.read(this.f1539f);
                    if (read == -1) {
                        break;
                    }
                    if (read > 0) {
                        if ((m1697c() & 16) == 16) {
                            ij.m1695a(this.f1539f, 0, read);
                        }
                        if ((m1697c() & 1) == 1) {
                            ij.m1696b(this.f1539f, 0, read);
                        }
                        this.f1537d.write(this.f1539f, 0, read);
                        if (this.f1538e != null) {
                            this.f1538e.mo70d(this.f1539f, read);
                        }
                        this.f1537d.flush();
                        i += read;
                    }
                } catch (Exception unused) {
                    if (this.f1538e != null) {
                        this.f1538e.mo73g();
                    }
                    if (this.f1801a == null) {
                        return;
                    }
                    printStream = System.out;
                    sb = new StringBuilder();
                }
            } catch (Throwable th) {
                if (this.f1801a != null) {
                    System.out.println(this.f1801a + "  data size: [" + i + "]");
                }
                throw th;
            }
        }
        if (this.f1801a != null) {
            printStream = System.out;
            sb = new StringBuilder();
            sb.append(this.f1801a);
            sb.append("  data size: [");
            sb.append(i);
            sb.append("]");
            printStream.println(sb.toString());
        }
    }
}

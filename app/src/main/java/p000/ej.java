package p000;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* loaded from: classes.dex */
public class ej extends ij {

    /* renamed from: c */
    public InputStream f1207c;

    /* renamed from: d */
    public OutputStream f1208d;

    /* renamed from: e */
    public InterfaceC0295a f1209e;

    /* renamed from: f */
    public byte[] f1210f = new byte[8192];

    /* renamed from: ej$a */
    public interface InterfaceC0295a {
        /* renamed from: b */
        void mo68b(byte[] bArr, int i);

        /* renamed from: c */
        void mo69c();

        /* renamed from: e */
        void mo71e();
    }

    public ej(InputStream inputStream, OutputStream outputStream, InterfaceC0295a interfaceC0295a) {
        this.f1209e = null;
        this.f1207c = inputStream;
        this.f1208d = outputStream;
        this.f1209e = interfaceC0295a;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        PrintStream printStream;
        StringBuilder sb;
        System.out.println("===========  create input pipe to receive data ===============");
        InterfaceC0295a interfaceC0295a = this.f1209e;
        if (interfaceC0295a != null) {
            interfaceC0295a.mo69c();
        }
        int i = 0;
        while (true) {
            try {
                try {
                    int read = this.f1207c.read(this.f1210f);
                    if (read == -1) {
                        break;
                    }
                    if (read > 0) {
                        if ((m1697c() & 1) == 1) {
                            ij.m1696b(this.f1210f, 0, read);
                        }
                        if ((m1697c() & 16) == 16) {
                            ij.m1695a(this.f1210f, 0, read);
                        }
                        this.f1208d.write(this.f1210f, 0, read);
                        if (this.f1209e != null) {
                            this.f1209e.mo68b(this.f1210f, read);
                        }
                        this.f1208d.flush();
                        i += read;
                    }
                } catch (Exception unused) {
                    if (this.f1209e != null) {
                        this.f1209e.mo71e();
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

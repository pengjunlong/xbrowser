package p000;

import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import p000.jj;

/* loaded from: classes.dex */
public class oj implements lj {

    /* renamed from: a */
    public int f2498a;

    /* renamed from: b */
    public String f2499b;

    /* renamed from: c */
    public int f2500c;

    /* renamed from: d */
    public boolean f2501d;

    /* renamed from: e */
    public int f2502e;

    /* renamed from: f */
    public jj.InterfaceC0406a f2503f;

    /* renamed from: oj$a */
    public class C0498a extends Thread {
        public C0498a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v18 */
        /* JADX WARN: Type inference failed for: r0v19 */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.io.PrintStream] */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.net.ServerSocket] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            StringBuilder sb;
            int i;
            ?? r0;
            Throwable th;
            ServerSocket serverSocket;
            IOException e;
            if (oj.this.f2499b != null) {
                PrintStream printStream = System.out;
                sb = new StringBuilder();
                sb.append("Starting Sockets5 Local Server On Port:");
                sb.append(oj.this.f2498a);
                sb.append(" Use proxy:");
                sb.append(oj.this.f2499b);
                sb.append(":");
                i = oj.this.f2500c;
                r0 = printStream;
            } else {
                PrintStream printStream2 = System.out;
                sb = new StringBuilder();
                sb.append("Starting Remote Server on Port:");
                i = oj.this.f2498a;
                r0 = printStream2;
            }
            sb.append(i);
            sb.append(" Key:");
            sb.append((int) hj.m1511c().m1514d());
            ?? sb2 = sb.toString();
            r0.println(sb2);
            try {
                try {
                    try {
                        serverSocket = new ServerSocket(oj.this.f2498a);
                        while (oj.this.f2501d) {
                            try {
                                Socket accept = serverSocket.accept();
                                accept.setSoTimeout(10000);
                                System.out.println(">>>>>>>>  accept new client on port:" + oj.this.f2498a);
                                (oj.this.f2499b != null ? new fj(accept, oj.this.f2499b, oj.this.f2500c, oj.this.f2503f) : new kj(accept, oj.this.f2503f)).start();
                            } catch (IOException e2) {
                                e = e2;
                                oj.this.f2502e = -1;
                                e.printStackTrace();
                                System.out.println("========= server listen port:" + oj.this.f2498a + " has error ========" + e.toString());
                                if (serverSocket != null) {
                                    serverSocket.close();
                                }
                                return;
                            }
                        }
                        serverSocket.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (sb2 != 0) {
                            try {
                                sb2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    serverSocket = null;
                    e = e4;
                } catch (Throwable th3) {
                    sb2 = 0;
                    th = th3;
                    if (sb2 != 0) {
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public oj(int i, String str, int i2) {
        this(i, str, i2, null);
    }

    public oj(int i, String str, int i2, jj.InterfaceC0406a interfaceC0406a) {
        this.f2498a = 8888;
        this.f2499b = null;
        this.f2501d = true;
        this.f2502e = 0;
        this.f2503f = null;
        this.f2498a = i;
        this.f2499b = str;
        this.f2500c = i2;
        this.f2503f = interfaceC0406a;
    }

    @Override // p000.lj
    /* renamed from: a */
    public void mo2142a(String str, int i) {
        this.f2499b = str;
        this.f2500c = i;
    }

    @Override // p000.lj
    /* renamed from: b */
    public int mo2143b() {
        return this.f2502e;
    }

    /* renamed from: g */
    public void m2578g(jj.InterfaceC0406a interfaceC0406a) {
        this.f2503f = interfaceC0406a;
    }

    @Override // p000.lj
    public void start() {
        new C0498a().start();
    }
}

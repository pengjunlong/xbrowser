package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.ConnectException;
import java.net.Socket;
import p000.jj;

/* loaded from: classes.dex */
public class fj extends jj {

    /* renamed from: a */
    public byte[] f1329a = new byte[4096];

    /* renamed from: b */
    public Socket f1330b;

    /* renamed from: c */
    public InputStream f1331c;

    /* renamed from: d */
    public OutputStream f1332d;

    /* renamed from: e */
    public Socket f1333e;

    /* renamed from: f */
    public InputStream f1334f;

    /* renamed from: g */
    public OutputStream f1335g;

    /* renamed from: h */
    public jj.InterfaceC0406a f1336h;

    /* renamed from: i */
    public String f1337i;

    /* renamed from: j */
    public int f1338j;

    public fj(Socket socket, String str, int i, jj.InterfaceC0406a interfaceC0406a) {
        this.f1336h = null;
        this.f1337i = null;
        this.f1338j = 0;
        this.f1330b = socket;
        this.f1337i = str;
        this.f1338j = i;
        this.f1336h = interfaceC0406a;
    }

    @Override // p000.jj
    /* renamed from: e */
    public void mo1182e() {
        try {
            try {
                try {
                    this.f1331c = this.f1330b.getInputStream();
                    this.f1332d = this.f1330b.getOutputStream();
                    Socket socket = new Socket(this.f1337i, this.f1338j);
                    this.f1333e = socket;
                    socket.setSoTimeout(10000);
                    this.f1334f = this.f1333e.getInputStream();
                    this.f1335g = this.f1333e.getOutputStream();
                    this.f1331c.read(this.f1329a);
                    if (this.f1329a[0] == 5) {
                        byte[] m1512a = hj.m1511c().m1512a((byte) 7);
                        jj.m1819b("first hand request", m1512a, true);
                        ij.m1696b(m1512a, 0, m1512a.length);
                        this.f1335g.write(m1512a, 0, m1512a.length);
                        this.f1335g.flush();
                        jj.m1819b("*first hand request", m1512a, true);
                        this.f1334f.read(this.f1329a);
                        ij.m1695a(this.f1329a, 0, this.f1329a.length);
                        jj.m1819b("first hand response", this.f1329a, false);
                        if (this.f1329a[0] == 8) {
                            byte[] m1512a2 = hj.m1511c().m1512a((byte) 5);
                            this.f1332d.write(m1512a2, 0, m1512a2.length);
                            this.f1332d.flush();
                            System.out.println("<- the first proxy hand shake is ok ");
                            int read = this.f1331c.read(this.f1329a);
                            System.out.println("> forward second hand shake to " + this.f1337i + " with origin info:" + m1823g(this.f1329a));
                            this.f1329a[0] = 9;
                            ij.m1696b(this.f1329a, 0, this.f1329a.length);
                            this.f1335g.write(this.f1329a, 0, read);
                            this.f1335g.flush();
                            jj.m1819b("second hand response", this.f1329a, true);
                            int read2 = this.f1334f.read(this.f1329a);
                            ij.m1695a(this.f1329a, 0, this.f1329a.length);
                            jj.m1819b("second hand response", m1512a, false);
                            if (this.f1329a[0] != 10) {
                                System.out.println("second hand shake failed ,create proxy connection [" + this.f1337i + ":" + this.f1338j + "] failed");
                                PrintStream printStream = System.out;
                                StringBuilder sb = new StringBuilder();
                                sb.append("->package dump: ");
                                sb.append(jj.m1818a(this.f1329a, 0, read2));
                                printStream.println(sb.toString());
                                m1183h(this.f1332d);
                                try {
                                    if (this.f1332d != null) {
                                        this.f1332d.close();
                                        this.f1332d = null;
                                    }
                                    if (this.f1335g != null) {
                                        this.f1335g.close();
                                        this.f1335g = null;
                                    }
                                    if (this.f1331c != null) {
                                        this.f1331c.close();
                                        this.f1331c = null;
                                    }
                                    if (this.f1334f != null) {
                                        this.f1334f.close();
                                        this.f1334f = null;
                                    }
                                    if (this.f1330b != null) {
                                        this.f1330b.close();
                                    }
                                    if (this.f1333e != null) {
                                        this.f1333e.close();
                                        return;
                                    }
                                    return;
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            if (this.f1329a[1] != 0) {
                                System.out.println("second hand shake failed ,create proxy connection [" + this.f1337i + ":" + this.f1338j + "] failed");
                                PrintStream printStream2 = System.out;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("->package dump: ");
                                sb2.append(jj.m1818a(this.f1329a, 0, read2));
                                printStream2.println(sb2.toString());
                                m1183h(this.f1332d);
                                try {
                                    if (this.f1332d != null) {
                                        this.f1332d.close();
                                        this.f1332d = null;
                                    }
                                    if (this.f1335g != null) {
                                        this.f1335g.close();
                                        this.f1335g = null;
                                    }
                                    if (this.f1331c != null) {
                                        this.f1331c.close();
                                        this.f1331c = null;
                                    }
                                    if (this.f1334f != null) {
                                        this.f1334f.close();
                                        this.f1334f = null;
                                    }
                                    if (this.f1330b != null) {
                                        this.f1330b.close();
                                    }
                                    if (this.f1333e != null) {
                                        this.f1333e.close();
                                        return;
                                    }
                                    return;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    return;
                                }
                            }
                            byte[] m1512a3 = hj.m1511c().m1512a((byte) 6);
                            this.f1332d.write(m1512a3, 0, m1512a3.length);
                            this.f1332d.flush();
                            System.out.println("second hand shake ok , prepare create proxy connection [" + this.f1337i + ":" + this.f1338j + "]");
                            m1184i();
                        } else {
                            m1183h(this.f1332d);
                        }
                    } else {
                        this.f1332d.write(this.f1329a);
                        this.f1332d.flush();
                        System.out.println("> Unknown Request Package" + jj.m1818a(this.f1329a, 0, 10));
                    }
                    if (this.f1332d != null) {
                        this.f1332d.close();
                        this.f1332d = null;
                    }
                    if (this.f1335g != null) {
                        this.f1335g.close();
                        this.f1335g = null;
                    }
                    if (this.f1331c != null) {
                        this.f1331c.close();
                        this.f1331c = null;
                    }
                    if (this.f1334f != null) {
                        this.f1334f.close();
                        this.f1334f = null;
                    }
                    if (this.f1330b != null) {
                        this.f1330b.close();
                    }
                    if (this.f1333e != null) {
                        this.f1333e.close();
                    }
                } catch (Exception e3) {
                    if (e3 instanceof ConnectException) {
                        jj.m1822f("Remte proxy server not available:" + this.f1337i + ":" + this.f1338j);
                        if (this.f1336h != null) {
                            this.f1336h.mo72f(e3);
                        }
                    }
                    if (this.f1332d != null) {
                        this.f1332d.close();
                        this.f1332d = null;
                    }
                    if (this.f1335g != null) {
                        this.f1335g.close();
                        this.f1335g = null;
                    }
                    if (this.f1331c != null) {
                        this.f1331c.close();
                        this.f1331c = null;
                    }
                    if (this.f1334f != null) {
                        this.f1334f.close();
                        this.f1334f = null;
                    }
                    if (this.f1330b != null) {
                        this.f1330b.close();
                    }
                    if (this.f1333e != null) {
                        this.f1333e.close();
                    }
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                if (this.f1332d != null) {
                    this.f1332d.close();
                    this.f1332d = null;
                }
                if (this.f1335g != null) {
                    this.f1335g.close();
                    this.f1335g = null;
                }
                if (this.f1331c != null) {
                    this.f1331c.close();
                    this.f1331c = null;
                }
                if (this.f1334f != null) {
                    this.f1334f.close();
                    this.f1334f = null;
                }
                if (this.f1330b != null) {
                    this.f1330b.close();
                }
                if (this.f1333e != null) {
                    this.f1333e.close();
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            throw th;
        }
    }

    /* renamed from: h */
    public final void m1183h(OutputStream outputStream) {
        outputStream.write(hj.m1511c().m1512a((byte) 3));
        outputStream.flush();
        System.out.println("<- socke5 hand shake failed");
    }

    /* renamed from: i */
    public final void m1184i() {
        gj gjVar = new gj(this.f1331c, this.f1335g, this.f1336h);
        gjVar.m1699e("client --->" + this.f1330b.getInetAddress() + ":" + this.f1330b.getPort() + " to " + this.f1333e.getInetAddress() + ":" + this.f1333e.getPort());
        ej ejVar = new ej(this.f1334f, this.f1332d, this.f1336h);
        ejVar.m1699e("server ----> " + this.f1333e.getInetAddress() + ":" + this.f1333e.getPort() + " to " + this.f1330b.getInetAddress() + ":" + this.f1333e.getLocalPort());
        gjVar.m1698d(1);
        ejVar.m1698d(16);
        gjVar.start();
        ejVar.start();
        gjVar.join();
        ejVar.join();
    }
}

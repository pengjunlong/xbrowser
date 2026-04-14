package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import p000.jj;

/* loaded from: classes.dex */
public class kj extends jj {

    /* renamed from: a */
    public final String[] f2032a = {"223834806b7807dc710ac1d30c488a59", "2aa42335ba9b7fb80bd9c9f67298b724", "cb37a03c2a2d7439cadfffae2de254e9"};

    /* renamed from: b */
    public byte[] f2033b = new byte[4096];

    /* renamed from: c */
    public Socket f2034c;

    /* renamed from: d */
    public InputStream f2035d;

    /* renamed from: e */
    public OutputStream f2036e;

    /* renamed from: f */
    public Socket f2037f;

    /* renamed from: g */
    public InputStream f2038g;

    /* renamed from: h */
    public OutputStream f2039h;

    /* renamed from: i */
    public jj.InterfaceC0406a f2040i;

    public kj(Socket socket, jj.InterfaceC0406a interfaceC0406a) {
        this.f2040i = null;
        this.f2034c = socket;
        this.f2040i = interfaceC0406a;
    }

    @Override // p000.jj
    /* renamed from: e */
    public void mo1182e() {
        OutputStream outputStream;
        jj.m1822f("======================= receive client connection  =====================");
        try {
            try {
                this.f2035d = this.f2034c.getInputStream();
                this.f2036e = this.f2034c.getOutputStream();
                int read = this.f2035d.read(this.f2033b);
                byte b = this.f2033b[0];
                if (read == 46 && b == 11) {
                    byte[] m1512a = hj.m1511c().m1512a((byte) 12);
                    ByteBuffer wrap = ByteBuffer.wrap(this.f2033b);
                    int i = wrap.getInt(9);
                    byte[] bArr = new byte[32];
                    wrap.position(13);
                    wrap.get(bArr, 0, 32);
                    String str = new String(bArr);
                    jj.m1822f("--> Receive ping request client version: [" + i + "] client signature:[" + str + "]");
                    if ((hj.m1511c().m1513b() & (-2147483647)) != -2147483647) {
                        m1512a[10] = hj.m1511c().m1514d();
                        this.f2036e.write(m1512a);
                        outputStream = this.f2036e;
                    } else if (m1932h(str)) {
                        m1512a[10] = hj.m1511c().m1514d();
                        this.f2036e.write(m1512a);
                        outputStream = this.f2036e;
                    } else {
                        jj.m1822f("Not invalid client signture [" + str + "]");
                        m1512a[9] = 3;
                        this.f2036e.write(m1512a);
                        outputStream = this.f2036e;
                    }
                    outputStream.flush();
                } else {
                    ij.m1695a(this.f2033b, 0, this.f2033b.length);
                    if (this.f2033b[0] == 7) {
                        byte[] m1512a2 = hj.m1511c().m1512a((byte) 8);
                        ij.m1696b(m1512a2, 0, m1512a2.length);
                        this.f2036e.write(m1512a2);
                        this.f2036e.flush();
                        this.f2035d.read(this.f2033b);
                        ij.m1695a(this.f2033b, 0, this.f2033b.length);
                        if (this.f2033b[0] == 9) {
                            byte[] m1512a3 = hj.m1511c().m1512a((byte) 10);
                            jj.C0407b m1823g = m1823g(this.f2033b);
                            if (m1823g.f1910a == null) {
                                m1512a3[1] = 2;
                                ij.m1696b(m1512a3, 0, m1512a3.length);
                                this.f2036e.write(m1512a3);
                                this.f2036e.flush();
                                try {
                                    if (this.f2036e != null) {
                                        this.f2036e.close();
                                        this.f2036e = null;
                                    }
                                    if (this.f2039h != null) {
                                        this.f2039h.close();
                                        this.f2039h = null;
                                    }
                                    if (this.f2035d != null) {
                                        this.f2035d.close();
                                        this.f2035d = null;
                                    }
                                    if (this.f2038g != null) {
                                        this.f2038g.close();
                                        this.f2038g = null;
                                    }
                                    if (this.f2034c != null) {
                                        this.f2034c.close();
                                    }
                                    if (this.f2037f != null) {
                                        this.f2037f.close();
                                        return;
                                    }
                                    return;
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            ij.m1696b(m1512a3, 0, m1512a3.length);
                            this.f2036e.write(m1512a3);
                            this.f2036e.flush();
                            System.out.println("second hand shake ok , prepare create proxy connection [" + m1823g.f1910a + ":" + m1823g.f1911b + "]");
                            Socket socket = new Socket(m1823g.f1910a, m1823g.f1911b);
                            this.f2037f = socket;
                            socket.setSoTimeout(10000);
                            this.f2038g = this.f2037f.getInputStream();
                            this.f2039h = this.f2037f.getOutputStream();
                            m1933i();
                        }
                    } else {
                        jj.m1822f("-> Receive unknown pdu data:" + jj.m1818a(this.f2033b, 0, 20));
                    }
                }
                if (this.f2036e != null) {
                    this.f2036e.close();
                    this.f2036e = null;
                }
                if (this.f2039h != null) {
                    this.f2039h.close();
                    this.f2039h = null;
                }
                if (this.f2035d != null) {
                    this.f2035d.close();
                    this.f2035d = null;
                }
                if (this.f2038g != null) {
                    this.f2038g.close();
                    this.f2038g = null;
                }
                if (this.f2034c != null) {
                    this.f2034c.close();
                }
                if (this.f2037f != null) {
                    this.f2037f.close();
                }
            } catch (Exception unused) {
                if (this.f2036e != null) {
                    this.f2036e.close();
                    this.f2036e = null;
                }
                if (this.f2039h != null) {
                    this.f2039h.close();
                    this.f2039h = null;
                }
                if (this.f2035d != null) {
                    this.f2035d.close();
                    this.f2035d = null;
                }
                if (this.f2038g != null) {
                    this.f2038g.close();
                    this.f2038g = null;
                }
                if (this.f2034c != null) {
                    this.f2034c.close();
                }
                if (this.f2037f != null) {
                    this.f2037f.close();
                }
            } catch (Throwable th) {
                try {
                    if (this.f2036e != null) {
                        this.f2036e.close();
                        this.f2036e = null;
                    }
                    if (this.f2039h != null) {
                        this.f2039h.close();
                        this.f2039h = null;
                    }
                    if (this.f2035d != null) {
                        this.f2035d.close();
                        this.f2035d = null;
                    }
                    if (this.f2038g != null) {
                        this.f2038g.close();
                        this.f2038g = null;
                    }
                    if (this.f2034c != null) {
                        this.f2034c.close();
                    }
                    if (this.f2037f != null) {
                        this.f2037f.close();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: h */
    public final boolean m1932h(String str) {
        int i = 0;
        while (true) {
            String[] strArr = this.f2032a;
            if (i >= strArr.length) {
                return false;
            }
            if (strArr[i].equals(str)) {
                return true;
            }
            i++;
        }
    }

    /* renamed from: i */
    public final void m1933i() {
        gj gjVar = new gj(this.f2035d, this.f2039h, this.f2040i);
        gjVar.m1699e("client --->" + this.f2034c.getInetAddress() + ":" + this.f2034c.getPort() + " to " + this.f2037f.getInetAddress() + ":" + this.f2037f.getPort());
        ej ejVar = new ej(this.f2038g, this.f2036e, this.f2040i);
        ejVar.m1699e("server ----> " + this.f2037f.getInetAddress() + ":" + this.f2037f.getPort() + " to " + this.f2034c.getInetAddress() + ":" + this.f2037f.getLocalPort());
        gjVar.m1698d(16);
        ejVar.m1698d(1);
        gjVar.start();
        ejVar.start();
        gjVar.join();
        ejVar.join();
    }
}

package p000;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class yk {

    /* renamed from: a */
    public static final yk f3681a = m3615e();

    /* renamed from: yk$a */
    public static class C0734a extends yk {

        /* renamed from: b */
        public final Class<?> f3682b;

        /* renamed from: c */
        public final xk<Socket> f3683c;

        /* renamed from: d */
        public final xk<Socket> f3684d;

        /* renamed from: e */
        public final xk<Socket> f3685e;

        /* renamed from: f */
        public final xk<Socket> f3686f;

        public C0734a(Class<?> cls, xk<Socket> xkVar, xk<Socket> xkVar2, Method method, Method method2, xk<Socket> xkVar3, xk<Socket> xkVar4) {
            this.f3682b = cls;
            this.f3683c = xkVar;
            this.f3684d = xkVar2;
            this.f3685e = xkVar3;
            this.f3686f = xkVar4;
        }

        @Override // p000.yk
        /* renamed from: c */
        public void mo3619c(SSLSocket sSLSocket, String str, List<mk> list) {
            if (str != null) {
                this.f3683c.m3557e(sSLSocket, Boolean.TRUE);
                this.f3684d.m3557e(sSLSocket, str);
            }
            xk<Socket> xkVar = this.f3686f;
            if (xkVar == null || !xkVar.m3559g(sSLSocket)) {
                return;
            }
            this.f3686f.m3558f(sSLSocket, yk.m3614b(list));
        }

        @Override // p000.yk
        /* renamed from: d */
        public void mo3620d(Socket socket, InetSocketAddress inetSocketAddress, int i) {
            try {
                socket.connect(inetSocketAddress, i);
            } catch (AssertionError e) {
                if (!al.m136o(e)) {
                    throw e;
                }
                throw new IOException(e);
            } catch (SecurityException e2) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e2);
                throw iOException;
            }
        }

        @Override // p000.yk
        /* renamed from: h */
        public String mo3622h(SSLSocket sSLSocket) {
            byte[] bArr;
            xk<Socket> xkVar = this.f3685e;
            if (xkVar == null || !xkVar.m3559g(sSLSocket) || (bArr = (byte[]) this.f3685e.m3558f(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, al.f89c);
        }

        @Override // p000.yk
        /* renamed from: j */
        public X509TrustManager mo3623j(SSLSocketFactory sSLSocketFactory) {
            Object m3617i = yk.m3617i(sSLSocketFactory, this.f3682b, "sslParameters");
            if (m3617i == null) {
                try {
                    m3617i = yk.m3617i(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
                } catch (ClassNotFoundException unused) {
                    return null;
                }
            }
            X509TrustManager x509TrustManager = (X509TrustManager) yk.m3617i(m3617i, X509TrustManager.class, "x509TrustManager");
            return x509TrustManager != null ? x509TrustManager : (X509TrustManager) yk.m3617i(m3617i, X509TrustManager.class, "trustManager");
        }

        @Override // p000.yk
        /* renamed from: k */
        public rm mo3624k(X509TrustManager x509TrustManager) {
            rm m2267b = mm.m2267b(x509TrustManager);
            return m2267b != null ? m2267b : super.mo3624k(x509TrustManager);
        }
    }

    /* renamed from: yk$b */
    public static class C0735b extends yk {

        /* renamed from: b */
        public final Class<?> f3687b;

        public C0735b(Class<?> cls) {
            this.f3687b = cls;
        }

        @Override // p000.yk
        /* renamed from: j */
        public X509TrustManager mo3623j(SSLSocketFactory sSLSocketFactory) {
            Object m3617i = yk.m3617i(sSLSocketFactory, this.f3687b, "context");
            if (m3617i == null) {
                return null;
            }
            return (X509TrustManager) yk.m3617i(m3617i, X509TrustManager.class, "trustManager");
        }
    }

    /* renamed from: yk$c */
    public static class C0736c extends C0735b {

        /* renamed from: c */
        public final Method f3688c;

        /* renamed from: d */
        public final Method f3689d;

        /* renamed from: e */
        public final Method f3690e;

        /* renamed from: f */
        public final Class<?> f3691f;

        /* renamed from: g */
        public final Class<?> f3692g;

        public C0736c(Class<?> cls, Method method, Method method2, Method method3, Class<?> cls2, Class<?> cls3) {
            super(cls);
            this.f3688c = method;
            this.f3689d = method2;
            this.f3690e = method3;
            this.f3691f = cls2;
            this.f3692g = cls3;
        }

        @Override // p000.yk
        /* renamed from: a */
        public void mo3618a(SSLSocket sSLSocket) {
            try {
                this.f3690e.invoke(null, sSLSocket);
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }

        @Override // p000.yk
        /* renamed from: c */
        public void mo3619c(SSLSocket sSLSocket, String str, List<mk> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                mk mkVar = list.get(i);
                if (mkVar != mk.HTTP_1_0) {
                    arrayList.add(mkVar.toString());
                }
            }
            try {
                this.f3688c.invoke(null, sSLSocket, Proxy.newProxyInstance(yk.class.getClassLoader(), new Class[]{this.f3691f, this.f3692g}, new C0737d(arrayList)));
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new AssertionError(e);
            }
        }

        @Override // p000.yk
        /* renamed from: h */
        public String mo3622h(SSLSocket sSLSocket) {
            try {
                C0737d c0737d = (C0737d) Proxy.getInvocationHandler(this.f3689d.invoke(null, sSLSocket));
                if (!c0737d.f3694b && c0737d.f3695c == null) {
                    uk.f3195a.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (c0737d.f3694b) {
                    return null;
                }
                return c0737d.f3695c;
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }
    }

    /* renamed from: yk$d */
    public static class C0737d implements InvocationHandler {

        /* renamed from: a */
        public final List<String> f3693a;

        /* renamed from: b */
        public boolean f3694b;

        /* renamed from: c */
        public String f3695c;

        public C0737d(List<String> list) {
            this.f3693a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = al.f88b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f3694b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f3693a;
            }
            if ((!name.equals("selectProtocol") && !name.equals("select")) || String.class != returnType || objArr.length != 1 || !(objArr[0] instanceof List)) {
                if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                }
                this.f3695c = (String) objArr[0];
                return null;
            }
            List list = (List) objArr[0];
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj2 = this.f3693a.get(0);
                    break;
                }
                if (this.f3693a.contains(list.get(i))) {
                    obj2 = list.get(i);
                    break;
                }
                i++;
            }
            String str = (String) obj2;
            this.f3695c = str;
            return str;
        }
    }

    /* renamed from: b */
    public static byte[] m3614b(List<mk> list) {
        um umVar = new um();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mk mkVar = list.get(i);
            if (mkVar != mk.HTTP_1_0) {
                umVar.f0(mkVar.toString().length());
                umVar.k0(mkVar.toString());
            }
        }
        return umVar.mo1234t();
    }

    /* renamed from: e */
    public static yk m3615e() {
        Class<?> cls;
        Method method;
        Method method2;
        xk xkVar;
        try {
            try {
                try {
                    cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                } catch (ClassNotFoundException unused) {
                    Class<?> cls2 = Class.forName("sun.security.ssl.SSLContextImpl");
                    try {
                        Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
                        return new C0736c(cls2, cls3.getMethod("put", SSLSocket.class, cls4), cls3.getMethod("get", SSLSocket.class), cls3.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        return new C0735b(cls2);
                    }
                }
            } catch (ClassNotFoundException unused3) {
                return new yk();
            }
        } catch (ClassNotFoundException unused4) {
            cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
        }
        Class<?> cls5 = cls;
        xk xkVar2 = null;
        xk xkVar3 = new xk(null, "setUseSessionTickets", Boolean.TYPE);
        xk xkVar4 = new xk(null, "setHostname", String.class);
        try {
            Class<?> cls6 = Class.forName("android.net.TrafficStats");
            method2 = cls6.getMethod("tagSocket", Socket.class);
            try {
                method = cls6.getMethod("untagSocket", Socket.class);
                try {
                    Class.forName("android.net.Network");
                    xkVar = new xk(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                    try {
                        xkVar2 = new xk(null, "setAlpnProtocols", byte[].class);
                    } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                    xkVar = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused7) {
                method = null;
                xkVar = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused8) {
            method = null;
            method2 = null;
            xkVar = null;
        }
        return new C0734a(cls5, xkVar3, xkVar4, method2, method, xkVar, xkVar2);
    }

    /* renamed from: f */
    public static yk m3616f() {
        return f3681a;
    }

    /* renamed from: i */
    public static <T> T m3617i(Object obj, Class<T> cls, String str) {
        Object m3617i;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null && cls.isInstance(obj2)) {
                    return cls.cast(obj2);
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (m3617i = m3617i(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) m3617i(m3617i, cls, str);
    }

    /* renamed from: a */
    public void mo3618a(SSLSocket sSLSocket) {
    }

    /* renamed from: c */
    public void mo3619c(SSLSocket sSLSocket, String str, List<mk> list) {
    }

    /* renamed from: d */
    public void mo3620d(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: g */
    public String m3621g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo3622h(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: j */
    public X509TrustManager mo3623j(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    /* renamed from: k */
    public rm mo3624k(X509TrustManager x509TrustManager) {
        return new qm(x509TrustManager.getAcceptedIssuers());
    }
}

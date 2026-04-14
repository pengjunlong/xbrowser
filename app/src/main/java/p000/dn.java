package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class dn {

    /* renamed from: a */
    public static final Logger f1113a = Logger.getLogger(dn.class.getName());

    /* renamed from: dn$a */
    public static class C0275a implements jn {

        /* renamed from: a */
        public final /* synthetic */ ln f1114a;

        /* renamed from: b */
        public final /* synthetic */ OutputStream f1115b;

        public C0275a(ln lnVar, OutputStream outputStream) {
            this.f1114a = lnVar;
            this.f1115b = outputStream;
        }

        @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f1115b.close();
        }

        @Override // p000.jn
        /* renamed from: e */
        public ln mo1013e() {
            return this.f1114a;
        }

        @Override // p000.jn, java.io.Flushable
        public void flush() {
            this.f1115b.flush();
        }

        @Override // p000.jn
        /* renamed from: h */
        public void mo1014h(um umVar, long j) {
            mn.m2270b(umVar.f3213b, 0L, j);
            while (j > 0) {
                this.f1114a.mo149f();
                gn gnVar = umVar.f3212a;
                int min = (int) Math.min(j, gnVar.f1568c - gnVar.f1567b);
                this.f1115b.write(gnVar.f1566a, gnVar.f1567b, min);
                int i = gnVar.f1567b + min;
                gnVar.f1567b = i;
                long j2 = min;
                j -= j2;
                umVar.f3213b -= j2;
                if (i == gnVar.f1568c) {
                    umVar.f3212a = gnVar.m1419b();
                    hn.m1578a(gnVar);
                }
            }
        }

        public String toString() {
            return "sink(" + this.f1115b + ")";
        }
    }

    /* renamed from: dn$b */
    public static class C0276b implements kn {

        /* renamed from: a */
        public final /* synthetic */ ln f1116a;

        /* renamed from: b */
        public final /* synthetic */ InputStream f1117b;

        public C0276b(ln lnVar, InputStream inputStream) {
            this.f1116a = lnVar;
            this.f1117b = inputStream;
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f1117b.close();
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return this.f1116a;
        }

        public String toString() {
            return "source(" + this.f1117b + ")";
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            this.f1116a.mo149f();
            gn b0 = umVar.b0(1);
            int read = this.f1117b.read(b0.f1566a, b0.f1568c, (int) Math.min(j, 2048 - b0.f1568c));
            if (read == -1) {
                return -1L;
            }
            b0.f1568c += read;
            long j2 = read;
            umVar.f3213b += j2;
            return j2;
        }
    }

    /* renamed from: dn$c */
    public static class C0277c extends sm {

        /* renamed from: i */
        public final /* synthetic */ Socket f1118i;

        public C0277c(Socket socket) {
            this.f1118i = socket;
        }

        @Override // p000.sm
        /* renamed from: p */
        public IOException mo1015p(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.sm
        /* renamed from: u */
        public void mo1016u() {
            Level level;
            StringBuilder sb;
            Logger logger;
            Exception exc;
            try {
                this.f1118i.close();
            } catch (AssertionError e) {
                if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) {
                    throw e;
                }
                Logger logger2 = dn.f1113a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e;
                logger = logger2;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f1118i);
                logger.log(level, sb.toString(), (Throwable) exc);
            } catch (Exception e2) {
                Logger logger3 = dn.f1113a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e2;
                logger = logger3;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f1118i);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
        }
    }

    /* renamed from: b */
    public static vm m1004b(jn jnVar) {
        if (jnVar != null) {
            return new en(jnVar);
        }
        throw new IllegalArgumentException("sink == null");
    }

    /* renamed from: c */
    public static wm m1005c(kn knVar) {
        if (knVar != null) {
            return new fn(knVar);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: d */
    public static jn m1006d(OutputStream outputStream, ln lnVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (lnVar != null) {
            return new C0275a(lnVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: e */
    public static jn m1007e(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        sm m1012j = m1012j(socket);
        return m1012j.m3047s(m1006d(socket.getOutputStream(), m1012j));
    }

    /* renamed from: f */
    public static kn m1008f(File file) {
        if (file != null) {
            return m1009g(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: g */
    public static kn m1009g(InputStream inputStream) {
        return m1010h(inputStream, new ln());
    }

    /* renamed from: h */
    public static kn m1010h(InputStream inputStream, ln lnVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (lnVar != null) {
            return new C0276b(lnVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: i */
    public static kn m1011i(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        sm m1012j = m1012j(socket);
        return m1012j.m3048t(m1010h(socket.getInputStream(), m1012j));
    }

    /* renamed from: j */
    public static sm m1012j(Socket socket) {
        return new C0277c(socket);
    }
}

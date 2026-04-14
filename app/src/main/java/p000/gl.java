package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class gl {

    /* renamed from: b */
    public long f1543b;

    /* renamed from: c */
    public final int f1544c;

    /* renamed from: d */
    public final fl f1545d;

    /* renamed from: e */
    public List<hl> f1546e;

    /* renamed from: f */
    public final C0347c f1547f;

    /* renamed from: g */
    public final C0346b f1548g;

    /* renamed from: a */
    public long f1542a = 0;

    /* renamed from: h */
    public final C0348d f1549h = new C0348d();

    /* renamed from: i */
    public final C0348d f1550i = new C0348d();

    /* renamed from: j */
    public cl f1551j = null;

    /* renamed from: gl$b */
    public final class C0346b implements jn {

        /* renamed from: a */
        public final um f1552a = new um();

        /* renamed from: b */
        public boolean f1553b;

        /* renamed from: c */
        public boolean f1554c;

        public C0346b() {
        }

        /* renamed from: N */
        public final void m1408N(boolean z) {
            long min;
            synchronized (gl.this) {
                gl.this.f1550i.m3042l();
                while (gl.this.f1543b <= 0 && !this.f1554c && !this.f1553b && gl.this.f1551j == null) {
                    try {
                        gl.this.m1404z();
                    } finally {
                    }
                }
                gl.this.f1550i.m1415v();
                gl.this.m1389k();
                min = Math.min(gl.this.f1543b, this.f1552a.m3247Y());
                gl.this.f1543b -= min;
            }
            gl.this.f1550i.m3042l();
            try {
                gl.this.f1545d.x0(gl.this.f1544c, z && min == this.f1552a.m3247Y(), this.f1552a, min);
            } finally {
            }
        }

        @Override // p000.jn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (gl.this) {
                if (this.f1553b) {
                    return;
                }
                if (!gl.this.f1548g.f1554c) {
                    if (this.f1552a.m3247Y() > 0) {
                        while (this.f1552a.m3247Y() > 0) {
                            m1408N(true);
                        }
                    } else {
                        gl.this.f1545d.x0(gl.this.f1544c, true, null, 0L);
                    }
                }
                synchronized (gl.this) {
                    this.f1553b = true;
                }
                gl.this.f1545d.flush();
                gl.this.m1388j();
            }
        }

        @Override // p000.jn
        /* renamed from: e */
        public ln mo1013e() {
            return gl.this.f1550i;
        }

        @Override // p000.jn, java.io.Flushable
        public void flush() {
            synchronized (gl.this) {
                gl.this.m1389k();
            }
            while (this.f1552a.m3247Y() > 0) {
                m1408N(false);
                gl.this.f1545d.flush();
            }
        }

        @Override // p000.jn
        /* renamed from: h */
        public void mo1014h(um umVar, long j) {
            this.f1552a.mo1014h(umVar, j);
            while (this.f1552a.m3247Y() >= 16384) {
                m1408N(false);
            }
        }
    }

    /* renamed from: gl$c */
    public final class C0347c implements kn {

        /* renamed from: a */
        public final um f1556a;

        /* renamed from: b */
        public final um f1557b;

        /* renamed from: c */
        public final long f1558c;

        /* renamed from: d */
        public boolean f1559d;

        /* renamed from: e */
        public boolean f1560e;

        public C0347c(long j) {
            this.f1556a = new um();
            this.f1557b = new um();
            this.f1558c = j;
        }

        /* renamed from: N */
        public final void m1412N() {
            if (this.f1559d) {
                throw new IOException("stream closed");
            }
            if (gl.this.f1551j == null) {
                return;
            }
            throw new IOException("stream was reset: " + gl.this.f1551j);
        }

        /* renamed from: O */
        public void m1413O(wm wmVar, long j) {
            boolean z;
            boolean z2;
            boolean z3;
            while (j > 0) {
                synchronized (gl.this) {
                    z = this.f1560e;
                    z2 = true;
                    z3 = this.f1557b.m3247Y() + j > this.f1558c;
                }
                if (z3) {
                    wmVar.mo1223A(j);
                    gl.this.m1392n(cl.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    wmVar.mo1223A(j);
                    return;
                }
                long mo371v = wmVar.mo371v(this.f1556a, j);
                if (mo371v == -1) {
                    throw new EOFException();
                }
                j -= mo371v;
                synchronized (gl.this) {
                    if (this.f1557b.m3247Y() != 0) {
                        z2 = false;
                    }
                    this.f1557b.mo1105p(this.f1556a);
                    if (z2) {
                        gl.this.notifyAll();
                    }
                }
            }
        }

        /* renamed from: P */
        public final void m1414P() {
            gl.this.f1549h.m3042l();
            while (this.f1557b.m3247Y() == 0 && !this.f1560e && !this.f1559d && gl.this.f1551j == null) {
                try {
                    gl.this.m1404z();
                } finally {
                    gl.this.f1549h.m1415v();
                }
            }
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (gl.this) {
                this.f1559d = true;
                this.f1557b.m3233K();
                gl.this.notifyAll();
            }
            gl.this.m1388j();
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return gl.this.f1549h;
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            synchronized (gl.this) {
                m1414P();
                m1412N();
                if (this.f1557b.m3247Y() == 0) {
                    return -1L;
                }
                long mo371v = this.f1557b.mo371v(umVar, Math.min(j, this.f1557b.m3247Y()));
                gl.this.f1542a += mo371v;
                if (gl.this.f1542a >= gl.this.f1545d.f1356n.m2742e(65536) / 2) {
                    gl.this.f1545d.C0(gl.this.f1544c, gl.this.f1542a);
                    gl.this.f1542a = 0L;
                }
                synchronized (gl.this.f1545d) {
                    gl.this.f1545d.f1354l += mo371v;
                    if (gl.this.f1545d.f1354l >= gl.this.f1545d.f1356n.m2742e(65536) / 2) {
                        gl.this.f1545d.C0(0, gl.this.f1545d.f1354l);
                        gl.this.f1545d.f1354l = 0L;
                    }
                }
                return mo371v;
            }
        }
    }

    /* renamed from: gl$d */
    public class C0348d extends sm {
        public C0348d() {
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

        @Override // p000.sm
        /* renamed from: u */
        public void mo1016u() {
            gl.this.m1392n(cl.CANCEL);
        }

        /* renamed from: v */
        public void m1415v() {
            if (m3045o()) {
                throw mo1015p(null);
            }
        }
    }

    public gl(int i, fl flVar, boolean z, boolean z2, List<hl> list) {
        if (flVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.f1544c = i;
        this.f1545d = flVar;
        this.f1543b = flVar.f1357o.m2742e(65536);
        this.f1547f = new C0347c(flVar.f1356n.m2742e(65536));
        this.f1548g = new C0346b();
        this.f1547f.f1560e = z2;
        this.f1548g.f1554c = z;
    }

    /* renamed from: A */
    public ln m1386A() {
        return this.f1550i;
    }

    /* renamed from: i */
    public void m1387i(long j) {
        this.f1543b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: j */
    public final void m1388j() {
        boolean z;
        boolean m1398t;
        synchronized (this) {
            z = !this.f1547f.f1560e && this.f1547f.f1559d && (this.f1548g.f1554c || this.f1548g.f1553b);
            m1398t = m1398t();
        }
        if (z) {
            m1390l(cl.CANCEL);
        } else {
            if (m1398t) {
                return;
            }
            this.f1545d.t0(this.f1544c);
        }
    }

    /* renamed from: k */
    public final void m1389k() {
        if (this.f1548g.f1553b) {
            throw new IOException("stream closed");
        }
        if (this.f1548g.f1554c) {
            throw new IOException("stream finished");
        }
        if (this.f1551j == null) {
            return;
        }
        throw new IOException("stream was reset: " + this.f1551j);
    }

    /* renamed from: l */
    public void m1390l(cl clVar) {
        if (m1391m(clVar)) {
            this.f1545d.A0(this.f1544c, clVar);
        }
    }

    /* renamed from: m */
    public final boolean m1391m(cl clVar) {
        synchronized (this) {
            if (this.f1551j != null) {
                return false;
            }
            if (this.f1547f.f1560e && this.f1548g.f1554c) {
                return false;
            }
            this.f1551j = clVar;
            notifyAll();
            this.f1545d.t0(this.f1544c);
            return true;
        }
    }

    /* renamed from: n */
    public void m1392n(cl clVar) {
        if (m1391m(clVar)) {
            this.f1545d.B0(this.f1544c, clVar);
        }
    }

    /* renamed from: o */
    public int m1393o() {
        return this.f1544c;
    }

    /* renamed from: p */
    public synchronized List<hl> m1394p() {
        this.f1549h.m3042l();
        while (this.f1546e == null && this.f1551j == null) {
            try {
                m1404z();
            } catch (Throwable th) {
                this.f1549h.m1415v();
                throw th;
            }
        }
        this.f1549h.m1415v();
        if (this.f1546e == null) {
            throw new IOException("stream was reset: " + this.f1551j);
        }
        return this.f1546e;
    }

    /* renamed from: q */
    public jn m1395q() {
        synchronized (this) {
            if (this.f1546e == null && !m1397s()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f1548g;
    }

    /* renamed from: r */
    public kn m1396r() {
        return this.f1547f;
    }

    /* renamed from: s */
    public boolean m1397s() {
        return this.f1545d.f1344b == ((this.f1544c & 1) == 1);
    }

    /* renamed from: t */
    public synchronized boolean m1398t() {
        if (this.f1551j != null) {
            return false;
        }
        if ((this.f1547f.f1560e || this.f1547f.f1559d) && (this.f1548g.f1554c || this.f1548g.f1553b)) {
            if (this.f1546e != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: u */
    public ln m1399u() {
        return this.f1549h;
    }

    /* renamed from: v */
    public void m1400v(wm wmVar, int i) {
        this.f1547f.m1413O(wmVar, i);
    }

    /* renamed from: w */
    public void m1401w() {
        boolean m1398t;
        synchronized (this) {
            this.f1547f.f1560e = true;
            m1398t = m1398t();
            notifyAll();
        }
        if (m1398t) {
            return;
        }
        this.f1545d.t0(this.f1544c);
    }

    /* renamed from: x */
    public void m1402x(List<hl> list, il ilVar) {
        cl clVar = null;
        boolean z = true;
        synchronized (this) {
            if (this.f1546e == null) {
                if (ilVar.m1702a()) {
                    clVar = cl.PROTOCOL_ERROR;
                } else {
                    this.f1546e = list;
                    z = m1398t();
                    notifyAll();
                }
            } else if (ilVar.m1703b()) {
                clVar = cl.STREAM_IN_USE;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f1546e);
                arrayList.addAll(list);
                this.f1546e = arrayList;
            }
        }
        if (clVar != null) {
            m1392n(clVar);
        } else {
            if (z) {
                return;
            }
            this.f1545d.t0(this.f1544c);
        }
    }

    /* renamed from: y */
    public synchronized void m1403y(cl clVar) {
        if (this.f1551j == null) {
            this.f1551j = clVar;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m1404z() {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }
}

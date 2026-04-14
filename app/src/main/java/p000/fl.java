package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import p000.dl;

/* loaded from: classes.dex */
public final class fl implements Closeable {

    /* renamed from: v */
    public static final ExecutorService f1342v = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), al.m139r("OkHttp FramedConnection", true));

    /* renamed from: a */
    public final mk f1343a;

    /* renamed from: b */
    public final boolean f1344b;

    /* renamed from: c */
    public final AbstractC0316i f1345c;

    /* renamed from: d */
    public final Map<Integer, gl> f1346d;

    /* renamed from: e */
    public final String f1347e;

    /* renamed from: f */
    public int f1348f;

    /* renamed from: g */
    public int f1349g;

    /* renamed from: h */
    public boolean f1350h;

    /* renamed from: i */
    public final ExecutorService f1351i;

    /* renamed from: j */
    public Map<Integer, nl> f1352j;

    /* renamed from: k */
    public final ol f1353k;

    /* renamed from: l */
    public long f1354l;

    /* renamed from: m */
    public long f1355m;

    /* renamed from: n */
    public pl f1356n;

    /* renamed from: o */
    public final pl f1357o;

    /* renamed from: p */
    public boolean f1358p;

    /* renamed from: q */
    public final rl f1359q;

    /* renamed from: r */
    public final Socket f1360r;

    /* renamed from: s */
    public final el f1361s;

    /* renamed from: t */
    public final C0317j f1362t;

    /* renamed from: u */
    public final Set<Integer> f1363u;

    /* renamed from: fl$a */
    public class C0308a extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1364b;

        /* renamed from: c */
        public final /* synthetic */ cl f1365c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0308a(String str, Object[] objArr, int i, cl clVar) {
            super(str, objArr);
            this.f1364b = i;
            this.f1365c = clVar;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            try {
                fl.this.A0(this.f1364b, this.f1365c);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: fl$b */
    public class C0309b extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1367b;

        /* renamed from: c */
        public final /* synthetic */ long f1368c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0309b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.f1367b = i;
            this.f1368c = j;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            try {
                fl.this.f1361s.mo1095f(this.f1367b, this.f1368c);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: fl$c */
    public class C0310c extends wk {

        /* renamed from: b */
        public final /* synthetic */ boolean f1370b;

        /* renamed from: c */
        public final /* synthetic */ int f1371c;

        /* renamed from: d */
        public final /* synthetic */ int f1372d;

        /* renamed from: e */
        public final /* synthetic */ nl f1373e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0310c(String str, Object[] objArr, boolean z, int i, int i2, nl nlVar) {
            super(str, objArr);
            this.f1370b = z;
            this.f1371c = i;
            this.f1372d = i2;
            this.f1373e = nlVar;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            try {
                fl.this.y0(this.f1370b, this.f1371c, this.f1372d, this.f1373e);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: fl$d */
    public class C0311d extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1375b;

        /* renamed from: c */
        public final /* synthetic */ List f1376c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0311d(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.f1375b = i;
            this.f1376c = list;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            if (fl.this.f1353k.mo2584a(this.f1375b, this.f1376c)) {
                try {
                    fl.this.f1361s.mo1094d(this.f1375b, cl.CANCEL);
                    synchronized (fl.this) {
                        fl.this.f1363u.remove(Integer.valueOf(this.f1375b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: fl$e */
    public class C0312e extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1378b;

        /* renamed from: c */
        public final /* synthetic */ List f1379c;

        /* renamed from: d */
        public final /* synthetic */ boolean f1380d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0312e(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.f1378b = i;
            this.f1379c = list;
            this.f1380d = z;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            boolean mo2585b = fl.this.f1353k.mo2585b(this.f1378b, this.f1379c, this.f1380d);
            if (mo2585b) {
                try {
                    fl.this.f1361s.mo1094d(this.f1378b, cl.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (mo2585b || this.f1380d) {
                synchronized (fl.this) {
                    fl.this.f1363u.remove(Integer.valueOf(this.f1378b));
                }
            }
        }
    }

    /* renamed from: fl$f */
    public class C0313f extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1382b;

        /* renamed from: c */
        public final /* synthetic */ um f1383c;

        /* renamed from: d */
        public final /* synthetic */ int f1384d;

        /* renamed from: e */
        public final /* synthetic */ boolean f1385e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0313f(String str, Object[] objArr, int i, um umVar, int i2, boolean z) {
            super(str, objArr);
            this.f1382b = i;
            this.f1383c = umVar;
            this.f1384d = i2;
            this.f1385e = z;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            try {
                boolean mo2587d = fl.this.f1353k.mo2587d(this.f1382b, this.f1383c, this.f1384d, this.f1385e);
                if (mo2587d) {
                    fl.this.f1361s.mo1094d(this.f1382b, cl.CANCEL);
                }
                if (mo2587d || this.f1385e) {
                    synchronized (fl.this) {
                        fl.this.f1363u.remove(Integer.valueOf(this.f1382b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: fl$g */
    public class C0314g extends wk {

        /* renamed from: b */
        public final /* synthetic */ int f1387b;

        /* renamed from: c */
        public final /* synthetic */ cl f1388c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0314g(String str, Object[] objArr, int i, cl clVar) {
            super(str, objArr);
            this.f1387b = i;
            this.f1388c = clVar;
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            fl.this.f1353k.mo2586c(this.f1387b, this.f1388c);
            synchronized (fl.this) {
                fl.this.f1363u.remove(Integer.valueOf(this.f1387b));
            }
        }
    }

    /* renamed from: fl$h */
    public static class C0315h {

        /* renamed from: a */
        public Socket f1390a;

        /* renamed from: b */
        public String f1391b;

        /* renamed from: c */
        public wm f1392c;

        /* renamed from: d */
        public vm f1393d;

        /* renamed from: e */
        public AbstractC0316i f1394e = AbstractC0316i.f1398a;

        /* renamed from: f */
        public mk f1395f = mk.SPDY_3;

        /* renamed from: g */
        public ol f1396g = ol.f2513a;

        /* renamed from: h */
        public boolean f1397h;

        public C0315h(boolean z) {
            this.f1397h = z;
        }

        /* renamed from: i */
        public fl m1213i() {
            return new fl(this, null);
        }

        /* renamed from: j */
        public C0315h m1214j(mk mkVar) {
            this.f1395f = mkVar;
            return this;
        }

        /* renamed from: k */
        public C0315h m1215k(Socket socket, String str, wm wmVar, vm vmVar) {
            this.f1390a = socket;
            this.f1391b = str;
            this.f1392c = wmVar;
            this.f1393d = vmVar;
            return this;
        }
    }

    /* renamed from: fl$i */
    public static abstract class AbstractC0316i {

        /* renamed from: a */
        public static final AbstractC0316i f1398a = new a();

        /* renamed from: fl$i$a */
        public static class a extends AbstractC0316i {
            @Override // p000.fl.AbstractC0316i
            /* renamed from: b */
            public void mo1217b(gl glVar) {
                glVar.m1390l(cl.REFUSED_STREAM);
            }
        }

        /* renamed from: a */
        public void m1216a(fl flVar) {
        }

        /* renamed from: b */
        public abstract void mo1217b(gl glVar);
    }

    /* renamed from: fl$j */
    public class C0317j extends wk implements dl.InterfaceC0274a {

        /* renamed from: b */
        public final dl f1399b;

        /* renamed from: fl$j$a */
        public class a extends wk {

            /* renamed from: b */
            public final /* synthetic */ gl f1401b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, gl glVar) {
                super(str, objArr);
                this.f1401b = glVar;
            }

            @Override // p000.wk
            /* renamed from: c */
            public void mo1204c() {
                try {
                    fl.this.f1345c.mo1217b(this.f1401b);
                } catch (IOException e) {
                    uk.f3195a.log(Level.INFO, "FramedConnection.Listener failure for " + fl.this.f1347e, (Throwable) e);
                    try {
                        this.f1401b.m1390l(cl.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* renamed from: fl$j$b */
        public class b extends wk {
            public b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // p000.wk
            /* renamed from: c */
            public void mo1204c() {
                fl.this.f1345c.m1216a(fl.this);
            }
        }

        /* renamed from: fl$j$c */
        public class c extends wk {

            /* renamed from: b */
            public final /* synthetic */ pl f1404b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, Object[] objArr, pl plVar) {
                super(str, objArr);
                this.f1404b = plVar;
            }

            @Override // p000.wk
            /* renamed from: c */
            public void mo1204c() {
                try {
                    fl.this.f1361s.mo1098j(this.f1404b);
                } catch (IOException unused) {
                }
            }
        }

        public C0317j(dl dlVar) {
            super("OkHttp %s", fl.this.f1347e);
            this.f1399b = dlVar;
        }

        public /* synthetic */ C0317j(fl flVar, dl dlVar, C0308a c0308a) {
            this(dlVar);
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: a */
        public void mo990a(int i, int i2, List<hl> list) {
            fl.this.p0(i2, list);
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: b */
        public void mo991b(boolean z, int i, int i2) {
            if (!z) {
                fl.this.z0(true, i, i2, null);
                return;
            }
            nl s0 = fl.this.s0(i);
            if (s0 != null) {
                s0.m2405b();
            }
        }

        @Override // p000.wk
        /* renamed from: c */
        public void mo1204c() {
            cl clVar;
            cl clVar2;
            fl flVar;
            cl clVar3 = cl.INTERNAL_ERROR;
            try {
                try {
                    try {
                        if (!fl.this.f1344b) {
                            this.f1399b.mo988J();
                        }
                        while (this.f1399b.mo989n(this)) {
                        }
                        clVar2 = cl.NO_ERROR;
                        try {
                            clVar3 = cl.CANCEL;
                            flVar = fl.this;
                        } catch (IOException unused) {
                            clVar2 = cl.PROTOCOL_ERROR;
                            clVar3 = cl.PROTOCOL_ERROR;
                            flVar = fl.this;
                            flVar.h0(clVar2, clVar3);
                            al.m124c(this.f1399b);
                        }
                    } catch (Throwable th) {
                        clVar = clVar2;
                        th = th;
                        try {
                            fl.this.h0(clVar, clVar3);
                        } catch (IOException unused2) {
                        }
                        al.m124c(this.f1399b);
                        throw th;
                    }
                } catch (IOException unused3) {
                } catch (Throwable th2) {
                    th = th2;
                    clVar = clVar3;
                    fl.this.h0(clVar, clVar3);
                    al.m124c(this.f1399b);
                    throw th;
                }
                flVar.h0(clVar2, clVar3);
            } catch (IOException unused4) {
            }
            al.m124c(this.f1399b);
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: d */
        public void mo992d(int i, cl clVar) {
            if (fl.this.r0(i)) {
                fl.this.q0(i, clVar);
                return;
            }
            gl t0 = fl.this.t0(i);
            if (t0 != null) {
                t0.m1403y(clVar);
            }
        }

        /* renamed from: e */
        public final void m1218e(pl plVar) {
            fl.f1342v.execute(new c("OkHttp %s ACK Settings", new Object[]{fl.this.f1347e}, plVar));
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: f */
        public void mo993f(int i, long j) {
            fl flVar = fl.this;
            if (i == 0) {
                synchronized (flVar) {
                    fl.this.f1355m += j;
                    fl.this.notifyAll();
                }
                return;
            }
            gl j0 = flVar.j0(i);
            if (j0 != null) {
                synchronized (j0) {
                    j0.m1387i(j);
                }
            }
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: g */
        public void mo994g(boolean z, int i, wm wmVar, int i2) {
            if (fl.this.r0(i)) {
                fl.this.n0(i, wmVar, i2, z);
                return;
            }
            gl j0 = fl.this.j0(i);
            if (j0 == null) {
                fl.this.B0(i, cl.INVALID_STREAM);
                wmVar.mo1223A(i2);
            } else {
                j0.m1400v(wmVar, i2);
                if (z) {
                    j0.m1401w();
                }
            }
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: h */
        public void mo995h(int i, cl clVar, xm xmVar) {
            gl[] glVarArr;
            xmVar.mo1723j();
            synchronized (fl.this) {
                glVarArr = (gl[]) fl.this.f1346d.values().toArray(new gl[fl.this.f1346d.size()]);
                fl.this.f1350h = true;
            }
            for (gl glVar : glVarArr) {
                if (glVar.m1393o() > i && glVar.m1397s()) {
                    glVar.m1403y(cl.REFUSED_STREAM);
                    fl.this.t0(glVar.m1393o());
                }
            }
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: i */
        public void mo996i(int i, int i2, int i3, boolean z) {
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: j */
        public void mo997j(boolean z, boolean z2, int i, int i2, List<hl> list, il ilVar) {
            if (fl.this.r0(i)) {
                fl.this.o0(i, list, z2);
                return;
            }
            synchronized (fl.this) {
                if (fl.this.f1350h) {
                    return;
                }
                gl j0 = fl.this.j0(i);
                if (j0 != null) {
                    if (ilVar.m1705d()) {
                        j0.m1392n(cl.PROTOCOL_ERROR);
                        fl.this.t0(i);
                        return;
                    } else {
                        j0.m1402x(list, ilVar);
                        if (z2) {
                            j0.m1401w();
                            return;
                        }
                        return;
                    }
                }
                if (ilVar.m1704c()) {
                    fl.this.B0(i, cl.INVALID_STREAM);
                    return;
                }
                if (i <= fl.this.f1348f) {
                    return;
                }
                if (i % 2 == fl.this.f1349g % 2) {
                    return;
                }
                gl glVar = new gl(i, fl.this, z, z2, list);
                fl.this.f1348f = i;
                fl.this.f1346d.put(Integer.valueOf(i), glVar);
                fl.f1342v.execute(new a("OkHttp %s stream %d", new Object[]{fl.this.f1347e, Integer.valueOf(i)}, glVar));
            }
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: k */
        public void mo998k() {
        }

        @Override // p000.dl.InterfaceC0274a
        /* renamed from: l */
        public void mo999l(boolean z, pl plVar) {
            gl[] glVarArr;
            long j;
            int i;
            synchronized (fl.this) {
                int m2742e = fl.this.f1357o.m2742e(65536);
                if (z) {
                    fl.this.f1357o.m2738a();
                }
                fl.this.f1357o.m2747j(plVar);
                if (fl.this.i0() == mk.HTTP_2) {
                    m1218e(plVar);
                }
                int m2742e2 = fl.this.f1357o.m2742e(65536);
                glVarArr = null;
                if (m2742e2 == -1 || m2742e2 == m2742e) {
                    j = 0;
                } else {
                    j = m2742e2 - m2742e;
                    if (!fl.this.f1358p) {
                        fl.this.g0(j);
                        fl.this.f1358p = true;
                    }
                    if (!fl.this.f1346d.isEmpty()) {
                        glVarArr = (gl[]) fl.this.f1346d.values().toArray(new gl[fl.this.f1346d.size()]);
                    }
                }
                fl.f1342v.execute(new b("OkHttp %s settings", fl.this.f1347e));
            }
            if (glVarArr == null || j == 0) {
                return;
            }
            for (gl glVar : glVarArr) {
                synchronized (glVar) {
                    glVar.m1387i(j);
                }
            }
        }
    }

    public fl(C0315h c0315h) {
        this.f1346d = new HashMap();
        System.nanoTime();
        this.f1354l = 0L;
        this.f1356n = new pl();
        this.f1357o = new pl();
        this.f1358p = false;
        this.f1363u = new LinkedHashSet();
        this.f1343a = c0315h.f1395f;
        this.f1353k = c0315h.f1396g;
        this.f1344b = c0315h.f1397h;
        this.f1345c = c0315h.f1394e;
        this.f1349g = c0315h.f1397h ? 1 : 2;
        if (c0315h.f1397h && this.f1343a == mk.HTTP_2) {
            this.f1349g += 2;
        }
        boolean unused = c0315h.f1397h;
        if (c0315h.f1397h) {
            this.f1356n.m2749l(7, 0, 16777216);
        }
        this.f1347e = c0315h.f1391b;
        mk mkVar = this.f1343a;
        C0308a c0308a = null;
        if (mkVar == mk.HTTP_2) {
            this.f1359q = new kl();
            this.f1351i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), al.m139r(String.format("OkHttp %s Push Observer", this.f1347e), true));
            this.f1357o.m2749l(7, 0, 65535);
            this.f1357o.m2749l(5, 0, 16384);
        } else {
            if (mkVar != mk.SPDY_3) {
                throw new AssertionError(this.f1343a);
            }
            this.f1359q = new ql();
            this.f1351i = null;
        }
        this.f1355m = this.f1357o.m2742e(65536);
        this.f1360r = c0315h.f1390a;
        this.f1361s = this.f1359q.mo1959b(c0315h.f1393d, this.f1344b);
        this.f1362t = new C0317j(this, this.f1359q.mo1958a(c0315h.f1392c, this.f1344b), c0308a);
        new Thread(this.f1362t).start();
    }

    public /* synthetic */ fl(C0315h c0315h, C0308a c0308a) {
        this(c0315h);
    }

    public void A0(int i, cl clVar) {
        this.f1361s.mo1094d(i, clVar);
    }

    public void B0(int i, cl clVar) {
        f1342v.submit(new C0308a("OkHttp %s stream %d", new Object[]{this.f1347e, Integer.valueOf(i)}, i, clVar));
    }

    public void C0(int i, long j) {
        f1342v.execute(new C0309b("OkHttp Window Update %s stream %d", new Object[]{this.f1347e, Integer.valueOf(i)}, i, j));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h0(cl.NO_ERROR, cl.CANCEL);
    }

    public void flush() {
        this.f1361s.flush();
    }

    public void g0(long j) {
        this.f1355m += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void h0(cl clVar, cl clVar2) {
        int i;
        gl[] glVarArr;
        nl[] nlVarArr = null;
        try {
            w0(clVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (this.f1346d.isEmpty()) {
                glVarArr = null;
            } else {
                glVarArr = (gl[]) this.f1346d.values().toArray(new gl[this.f1346d.size()]);
                this.f1346d.clear();
                v0(false);
            }
            if (this.f1352j != null) {
                nl[] nlVarArr2 = (nl[]) this.f1352j.values().toArray(new nl[this.f1352j.size()]);
                this.f1352j = null;
                nlVarArr = nlVarArr2;
            }
        }
        if (glVarArr != null) {
            for (gl glVar : glVarArr) {
                try {
                    glVar.m1390l(clVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        if (nlVarArr != null) {
            for (nl nlVar : nlVarArr) {
                nlVar.m2404a();
            }
        }
        try {
            this.f1361s.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.f1360r.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    public mk i0() {
        return this.f1343a;
    }

    public synchronized gl j0(int i) {
        return this.f1346d.get(Integer.valueOf(i));
    }

    public synchronized int k0() {
        return this.f1357o.m2743f(Integer.MAX_VALUE);
    }

    public final gl l0(int i, List<hl> list, boolean z, boolean z2) {
        int i2;
        gl glVar;
        boolean z3 = !z;
        boolean z4 = !z2;
        synchronized (this.f1361s) {
            synchronized (this) {
                if (this.f1350h) {
                    throw new IOException("shutdown");
                }
                i2 = this.f1349g;
                this.f1349g += 2;
                glVar = new gl(i2, this, z3, z4, list);
                if (glVar.m1398t()) {
                    this.f1346d.put(Integer.valueOf(i2), glVar);
                    v0(false);
                }
            }
            if (i == 0) {
                this.f1361s.mo1100s(z3, z4, i2, i, list);
            } else {
                if (this.f1344b) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
                this.f1361s.mo1092a(i, i2, list);
            }
        }
        if (!z) {
            this.f1361s.flush();
        }
        return glVar;
    }

    public gl m0(List<hl> list, boolean z, boolean z2) {
        return l0(0, list, z, z2);
    }

    public final void n0(int i, wm wmVar, int i2, boolean z) {
        um umVar = new um();
        long j = i2;
        wmVar.mo1235u(j);
        wmVar.mo371v(umVar, j);
        if (umVar.m3247Y() == j) {
            this.f1351i.execute(new C0313f("OkHttp %s Push Data[%s]", new Object[]{this.f1347e, Integer.valueOf(i)}, i, umVar, i2, z));
            return;
        }
        throw new IOException(umVar.m3247Y() + " != " + i2);
    }

    public final void o0(int i, List<hl> list, boolean z) {
        this.f1351i.execute(new C0312e("OkHttp %s Push Headers[%s]", new Object[]{this.f1347e, Integer.valueOf(i)}, i, list, z));
    }

    public final void p0(int i, List<hl> list) {
        synchronized (this) {
            if (this.f1363u.contains(Integer.valueOf(i))) {
                B0(i, cl.PROTOCOL_ERROR);
            } else {
                this.f1363u.add(Integer.valueOf(i));
                this.f1351i.execute(new C0311d("OkHttp %s Push Request[%s]", new Object[]{this.f1347e, Integer.valueOf(i)}, i, list));
            }
        }
    }

    public final void q0(int i, cl clVar) {
        this.f1351i.execute(new C0314g("OkHttp %s Push Reset[%s]", new Object[]{this.f1347e, Integer.valueOf(i)}, i, clVar));
    }

    public final boolean r0(int i) {
        return this.f1343a == mk.HTTP_2 && i != 0 && (i & 1) == 0;
    }

    public final synchronized nl s0(int i) {
        return this.f1352j != null ? this.f1352j.remove(Integer.valueOf(i)) : null;
    }

    public synchronized gl t0(int i) {
        gl remove;
        remove = this.f1346d.remove(Integer.valueOf(i));
        if (remove != null && this.f1346d.isEmpty()) {
            v0(true);
        }
        notifyAll();
        return remove;
    }

    public void u0() {
        this.f1361s.mo1091D();
        this.f1361s.mo1090C(this.f1356n);
        if (this.f1356n.m2742e(65536) != 65536) {
            this.f1361s.mo1095f(0, r0 - 65536);
        }
    }

    public final synchronized void v0(boolean z) {
        if (z) {
            System.nanoTime();
        }
    }

    public void w0(cl clVar) {
        synchronized (this.f1361s) {
            synchronized (this) {
                if (this.f1350h) {
                    return;
                }
                this.f1350h = true;
                this.f1361s.mo1096g(this.f1348f, clVar, al.f87a);
            }
        }
    }

    public void x0(int i, boolean z, um umVar, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f1361s.mo1097i(z, i, umVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f1355m <= 0) {
                    try {
                        if (!this.f1346d.containsKey(Integer.valueOf(i))) {
                            throw new IOException("stream closed");
                        }
                        wait();
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f1355m), this.f1361s.mo1099m());
                j2 = min;
                this.f1355m -= j2;
            }
            j -= j2;
            this.f1361s.mo1097i(z && j == 0, i, umVar, min);
        }
    }

    public final void y0(boolean z, int i, int i2, nl nlVar) {
        synchronized (this.f1361s) {
            if (nlVar != null) {
                nlVar.m2406c();
            }
            this.f1361s.mo1093b(z, i, i2);
        }
    }

    public final void z0(boolean z, int i, int i2, nl nlVar) {
        f1342v.execute(new C0310c("OkHttp %s ping %08x%08x", new Object[]{this.f1347e, Integer.valueOf(i), Integer.valueOf(i2)}, z, i, i2, nlVar));
    }
}

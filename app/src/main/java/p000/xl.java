package p000;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p000.gk;
import p000.pk;

/* loaded from: classes.dex */
public final class xl implements bm {

    /* renamed from: e */
    public static final xm f3601e = xm.m3566d("connection");

    /* renamed from: f */
    public static final xm f3602f = xm.m3566d("host");

    /* renamed from: g */
    public static final xm f3603g = xm.m3566d("keep-alive");

    /* renamed from: h */
    public static final xm f3604h = xm.m3566d("proxy-connection");

    /* renamed from: i */
    public static final xm f3605i = xm.m3566d("transfer-encoding");

    /* renamed from: j */
    public static final xm f3606j = xm.m3566d("te");

    /* renamed from: k */
    public static final xm f3607k = xm.m3566d("encoding");

    /* renamed from: l */
    public static final xm f3608l = xm.m3566d("upgrade");

    /* renamed from: m */
    public static final List<xm> f3609m = al.m132k(f3601e, f3602f, f3603g, f3604h, f3605i, hl.f1656e, hl.f1657f, hl.f1658g, hl.f1659h, hl.f1660i, hl.f1661j);

    /* renamed from: n */
    public static final List<xm> f3610n = al.m132k(f3601e, f3602f, f3603g, f3604h, f3605i);

    /* renamed from: o */
    public static final List<xm> f3611o = al.m132k(f3601e, f3602f, f3603g, f3604h, f3606j, f3605i, f3607k, f3608l, hl.f1656e, hl.f1657f, hl.f1658g, hl.f1659h, hl.f1660i, hl.f1661j);

    /* renamed from: p */
    public static final List<xm> f3612p = al.m132k(f3601e, f3602f, f3603g, f3604h, f3606j, f3605i, f3607k, f3608l);

    /* renamed from: a */
    public final km f3613a;

    /* renamed from: b */
    public final fl f3614b;

    /* renamed from: c */
    public zl f3615c;

    /* renamed from: d */
    public gl f3616d;

    /* renamed from: xl$a */
    public class C0716a extends zm {
        public C0716a(kn knVar) {
            super(knVar);
        }

        @Override // p000.zm, p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            xl.this.f3613a.m1995r(xl.this);
            super.close();
        }
    }

    public xl(km kmVar, fl flVar) {
        this.f3613a = kmVar;
        this.f3614b = flVar;
    }

    /* renamed from: i */
    public static List<hl> m3561i(nk nkVar) {
        gk m2383i = nkVar.m2383i();
        ArrayList arrayList = new ArrayList(m2383i.m1368g() + 4);
        arrayList.add(new hl(hl.f1656e, nkVar.m2386l()));
        arrayList.add(new hl(hl.f1657f, fm.m1221c(nkVar.m2384j())));
        arrayList.add(new hl(hl.f1659h, al.m130i(nkVar.m2384j())));
        arrayList.add(new hl(hl.f1658g, nkVar.m2384j().m1537E()));
        int m1368g = m2383i.m1368g();
        for (int i = 0; i < m1368g; i++) {
            xm m3566d = xm.m3566d(m2383i.m1366d(i).toLowerCase(Locale.US));
            if (!f3611o.contains(m3566d)) {
                arrayList.add(new hl(m3566d, m2383i.m1369h(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static String m3562j(String str, String str2) {
        return str + (char) 0 + str2;
    }

    /* renamed from: k */
    public static pk.C0538b m3563k(List<hl> list) {
        gk.C0344b c0344b = new gk.C0344b();
        int size = list.size();
        String str = null;
        for (int i = 0; i < size; i++) {
            xm xmVar = list.get(i).f1662a;
            String mo1726m = list.get(i).f1663b.mo1726m();
            if (xmVar.equals(hl.f1655d)) {
                str = mo1726m;
            } else if (!f3612p.contains(xmVar)) {
                c0344b.m1371b(xmVar.mo1726m(), mo1726m);
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        jm m1854a = jm.m1854a("HTTP/1.1 " + str);
        pk.C0538b c0538b = new pk.C0538b();
        c0538b.m2736x(mk.HTTP_2);
        c0538b.m2729q(m1854a.f1929b);
        c0538b.m2733u(m1854a.f1930c);
        c0538b.m2732t(c0344b.m1374e());
        return c0538b;
    }

    /* renamed from: l */
    public static pk.C0538b m3564l(List<hl> list) {
        gk.C0344b c0344b = new gk.C0344b();
        int size = list.size();
        String str = null;
        String str2 = "HTTP/1.1";
        for (int i = 0; i < size; i++) {
            xm xmVar = list.get(i).f1662a;
            String mo1726m = list.get(i).f1663b.mo1726m();
            int i2 = 0;
            while (i2 < mo1726m.length()) {
                int indexOf = mo1726m.indexOf(0, i2);
                if (indexOf == -1) {
                    indexOf = mo1726m.length();
                }
                String substring = mo1726m.substring(i2, indexOf);
                if (xmVar.equals(hl.f1655d)) {
                    str = substring;
                } else if (xmVar.equals(hl.f1661j)) {
                    str2 = substring;
                } else if (!f3610n.contains(xmVar)) {
                    c0344b.m1371b(xmVar.mo1726m(), substring);
                }
                i2 = indexOf + 1;
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        jm m1854a = jm.m1854a(str2 + " " + str);
        pk.C0538b c0538b = new pk.C0538b();
        c0538b.m2736x(mk.SPDY_3);
        c0538b.m2729q(m1854a.f1929b);
        c0538b.m2733u(m1854a.f1930c);
        c0538b.m2732t(c0344b.m1374e());
        return c0538b;
    }

    /* renamed from: m */
    public static List<hl> m3565m(nk nkVar) {
        gk m2383i = nkVar.m2383i();
        ArrayList arrayList = new ArrayList(m2383i.m1368g() + 5);
        arrayList.add(new hl(hl.f1656e, nkVar.m2386l()));
        arrayList.add(new hl(hl.f1657f, fm.m1221c(nkVar.m2384j())));
        arrayList.add(new hl(hl.f1661j, "HTTP/1.1"));
        arrayList.add(new hl(hl.f1660i, al.m130i(nkVar.m2384j())));
        arrayList.add(new hl(hl.f1658g, nkVar.m2384j().m1537E()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int m1368g = m2383i.m1368g();
        for (int i = 0; i < m1368g; i++) {
            xm m3566d = xm.m3566d(m2383i.m1366d(i).toLowerCase(Locale.US));
            if (!f3609m.contains(m3566d)) {
                String m1369h = m2383i.m1369h(i);
                if (linkedHashSet.add(m3566d)) {
                    arrayList.add(new hl(m3566d, m1369h));
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((hl) arrayList.get(i2)).f1662a.equals(m3566d)) {
                            arrayList.set(i2, new hl(m3566d, m3562j(((hl) arrayList.get(i2)).f1663b.mo1726m(), m1369h)));
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // p000.bm
    /* renamed from: a */
    public void mo359a() {
        this.f3616d.m1395q().close();
    }

    @Override // p000.bm
    /* renamed from: b */
    public jn mo360b(nk nkVar, long j) {
        return this.f3616d.m1395q();
    }

    @Override // p000.bm
    /* renamed from: c */
    public void mo361c(nk nkVar) {
        if (this.f3616d != null) {
            return;
        }
        this.f3615c.m3856C();
        gl m0 = this.f3614b.m0(this.f3614b.i0() == mk.HTTP_2 ? m3561i(nkVar) : m3565m(nkVar), this.f3615c.m3867q(nkVar), true);
        this.f3616d = m0;
        m0.m1399u().mo150g(this.f3615c.f3883a.m2162r(), TimeUnit.MILLISECONDS);
        this.f3616d.m1386A().mo150g(this.f3615c.f3883a.m2166v(), TimeUnit.MILLISECONDS);
    }

    @Override // p000.bm
    public void cancel() {
        gl glVar = this.f3616d;
        if (glVar != null) {
            glVar.m1392n(cl.CANCEL);
        }
    }

    @Override // p000.bm
    /* renamed from: d */
    public void mo362d(zl zlVar) {
        this.f3615c = zlVar;
    }

    @Override // p000.bm
    /* renamed from: e */
    public pk.C0538b mo363e() {
        return this.f3614b.i0() == mk.HTTP_2 ? m3563k(this.f3616d.m1394p()) : m3564l(this.f3616d.m1394p());
    }

    @Override // p000.bm
    /* renamed from: f */
    public qk mo364f(pk pkVar) {
        return new dm(pkVar.m2709r(), dn.m1005c(new C0716a(this.f3616d.m1396r())));
    }

    @Override // p000.bm
    /* renamed from: g */
    public void mo365g(gm gmVar) {
        gmVar.m1417L(this.f3616d.m1395q());
    }
}

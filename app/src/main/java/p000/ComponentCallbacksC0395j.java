package p000;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: j */
/* loaded from: classes.dex */
public class ComponentCallbacksC0395j implements ComponentCallbacks, View.OnCreateContextMenuListener {

    /* renamed from: Z */
    public static final z0<String, Class<?>> f1819Z = new z0<>();
    public static final Object a0 = new Object();

    /* renamed from: A */
    public boolean f1820A;

    /* renamed from: B */
    public boolean f1821B;

    /* renamed from: C */
    public boolean f1822C;

    /* renamed from: D */
    public boolean f1823D;

    /* renamed from: F */
    public boolean f1825F;

    /* renamed from: G */
    public int f1826G;

    /* renamed from: H */
    public ViewGroup f1827H;

    /* renamed from: I */
    public View f1828I;

    /* renamed from: J */
    public View f1829J;

    /* renamed from: K */
    public boolean f1830K;

    /* renamed from: M */
    public C0643v f1832M;

    /* renamed from: N */
    public boolean f1833N;

    /* renamed from: O */
    public boolean f1834O;

    /* renamed from: Q */
    public Object f1836Q;

    /* renamed from: R */
    public Object f1837R;

    /* renamed from: S */
    public Object f1838S;

    /* renamed from: T */
    public Object f1839T;

    /* renamed from: U */
    public Object f1840U;

    /* renamed from: V */
    public Boolean f1841V;

    /* renamed from: W */
    public Boolean f1842W;

    /* renamed from: X */
    public m0 f1843X;

    /* renamed from: Y */
    public m0 f1844Y;

    /* renamed from: b */
    public View f1846b;

    /* renamed from: c */
    public int f1847c;

    /* renamed from: d */
    public Bundle f1848d;

    /* renamed from: e */
    public SparseArray<Parcelable> f1849e;

    /* renamed from: g */
    public String f1851g;

    /* renamed from: h */
    public Bundle f1852h;

    /* renamed from: i */
    public ComponentCallbacksC0395j f1853i;

    /* renamed from: k */
    public int f1855k;

    /* renamed from: l */
    public boolean f1856l;

    /* renamed from: m */
    public boolean f1857m;

    /* renamed from: n */
    public boolean f1858n;

    /* renamed from: o */
    public boolean f1859o;

    /* renamed from: p */
    public boolean f1860p;

    /* renamed from: q */
    public boolean f1861q;

    /* renamed from: r */
    public int f1862r;

    /* renamed from: s */
    public C0491o f1863s;

    /* renamed from: t */
    public AbstractC0450m f1864t;

    /* renamed from: u */
    public C0491o f1865u;

    /* renamed from: v */
    public ComponentCallbacksC0395j f1866v;

    /* renamed from: w */
    public int f1867w;

    /* renamed from: x */
    public int f1868x;

    /* renamed from: y */
    public String f1869y;

    /* renamed from: z */
    public boolean f1870z;

    /* renamed from: a */
    public int f1845a = 0;

    /* renamed from: f */
    public int f1850f = -1;

    /* renamed from: j */
    public int f1854j = -1;

    /* renamed from: E */
    public boolean f1824E = true;

    /* renamed from: L */
    public boolean f1831L = true;

    /* renamed from: P */
    public Object f1835P = null;

    /* renamed from: j$a */
    public class a extends AbstractC0410k {
        public a() {
        }

        @Override // p000.AbstractC0410k
        /* renamed from: a */
        public View mo166a(int i) {
            View view = ComponentCallbacksC0395j.this.f1828I;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment does not have a view");
        }

        @Override // p000.AbstractC0410k
        /* renamed from: b */
        public boolean mo167b() {
            return ComponentCallbacksC0395j.this.f1828I != null;
        }
    }

    /* renamed from: j$b */
    public static class b extends RuntimeException {
        public b(String str, Exception exc) {
            super(str, exc);
        }
    }

    public ComponentCallbacksC0395j() {
        Object obj = a0;
        this.f1836Q = obj;
        this.f1837R = null;
        this.f1838S = obj;
        this.f1839T = null;
        this.f1840U = obj;
        this.f1843X = null;
        this.f1844Y = null;
    }

    /* renamed from: p */
    public static ComponentCallbacksC0395j m1731p(Context context, String str) {
        return m1732q(context, str, null);
    }

    /* renamed from: q */
    public static ComponentCallbacksC0395j m1732q(Context context, String str, Bundle bundle) {
        try {
            Class<?> cls = f1819Z.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                f1819Z.put(str, cls);
            }
            ComponentCallbacksC0395j componentCallbacksC0395j = (ComponentCallbacksC0395j) cls.newInstance();
            if (bundle != null) {
                bundle.setClassLoader(componentCallbacksC0395j.getClass().getClassLoader());
                componentCallbacksC0395j.f1852h = bundle;
            }
            return componentCallbacksC0395j;
        } catch (ClassNotFoundException e) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e2) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        }
    }

    /* renamed from: v */
    public static boolean m1733v(Context context, String str) {
        try {
            Class<?> cls = f1819Z.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                f1819Z.put(str, cls);
            }
            return ComponentCallbacksC0395j.class.isAssignableFrom(cls);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: A */
    public boolean m1734A(MenuItem menuItem) {
        return false;
    }

    /* renamed from: B */
    public void m1735B(Bundle bundle) {
        this.f1825F = true;
    }

    /* renamed from: C */
    public Animation m1736C(int i, boolean z, int i2) {
        return null;
    }

    /* renamed from: D */
    public void m1737D(Menu menu, MenuInflater menuInflater) {
    }

    /* renamed from: E */
    public View m1738E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    /* renamed from: F */
    public void m1739F() {
        this.f1825F = true;
        if (!this.f1834O) {
            this.f1834O = true;
            this.f1832M = this.f1864t.m2205k(this.f1851g, this.f1833N, false);
        }
        C0643v c0643v = this.f1832M;
        if (c0643v != null) {
            c0643v.m3250b();
        }
    }

    /* renamed from: G */
    public void m1740G() {
    }

    /* renamed from: H */
    public void m1741H() {
        this.f1825F = true;
    }

    /* renamed from: I */
    public void m1742I() {
        this.f1825F = true;
    }

    /* renamed from: J */
    public void m1743J(boolean z) {
    }

    @Deprecated
    /* renamed from: K */
    public void m1744K(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f1825F = true;
    }

    /* renamed from: L */
    public void m1745L(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f1825F = true;
        AbstractC0450m abstractC0450m = this.f1864t;
        Activity m2201g = abstractC0450m == null ? null : abstractC0450m.m2201g();
        if (m2201g != null) {
            this.f1825F = false;
            m1744K(m2201g, attributeSet, bundle);
        }
    }

    /* renamed from: M */
    public boolean m1746M(MenuItem menuItem) {
        return false;
    }

    /* renamed from: N */
    public void m1747N(Menu menu) {
    }

    /* renamed from: O */
    public void m1748O() {
        this.f1825F = true;
    }

    /* renamed from: P */
    public void m1749P(Menu menu) {
    }

    /* renamed from: Q */
    public void m1750Q(int i, String[] strArr, int[] iArr) {
    }

    /* renamed from: R */
    public void m1751R() {
        this.f1825F = true;
    }

    /* renamed from: S */
    public void m1752S(Bundle bundle) {
    }

    /* renamed from: T */
    public void m1753T() {
        this.f1825F = true;
        if (this.f1833N) {
            return;
        }
        this.f1833N = true;
        if (!this.f1834O) {
            this.f1834O = true;
            this.f1832M = this.f1864t.m2205k(this.f1851g, true, false);
        }
        C0643v c0643v = this.f1832M;
        if (c0643v != null) {
            c0643v.m3254f();
        }
    }

    /* renamed from: U */
    public void m1754U() {
        this.f1825F = true;
    }

    /* renamed from: V */
    public void m1755V(View view, Bundle bundle) {
    }

    /* renamed from: W */
    public void m1756W(Bundle bundle) {
        this.f1825F = true;
    }

    /* renamed from: X */
    public void m1757X(Bundle bundle) {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2426Q();
        }
        this.f1825F = false;
        m1779w(bundle);
        if (this.f1825F) {
            C0491o c0491o2 = this.f1865u;
            if (c0491o2 != null) {
                c0491o2.m2441i();
                return;
            }
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    /* renamed from: Y */
    public void m1758Y(Configuration configuration) {
        onConfigurationChanged(configuration);
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2442j(configuration);
        }
    }

    /* renamed from: Z */
    public boolean m1759Z(MenuItem menuItem) {
        if (this.f1870z) {
            return false;
        }
        if (m1734A(menuItem)) {
            return true;
        }
        C0491o c0491o = this.f1865u;
        return c0491o != null && c0491o.m2443k(menuItem);
    }

    /* renamed from: a */
    public void m1760a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f1867w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f1868x));
        printWriter.print(" mTag=");
        printWriter.println(this.f1869y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f1845a);
        printWriter.print(" mIndex=");
        printWriter.print(this.f1850f);
        printWriter.print(" mWho=");
        printWriter.print(this.f1851g);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f1862r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f1856l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f1857m);
        printWriter.print(" mResumed=");
        printWriter.print(this.f1858n);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f1859o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f1860p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f1870z);
        printWriter.print(" mDetached=");
        printWriter.print(this.f1820A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f1824E);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f1823D);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f1821B);
        printWriter.print(" mRetaining=");
        printWriter.print(this.f1822C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f1831L);
        if (this.f1863s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f1863s);
        }
        if (this.f1864t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f1864t);
        }
        if (this.f1866v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f1866v);
        }
        if (this.f1852h != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f1852h);
        }
        if (this.f1848d != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f1848d);
        }
        if (this.f1849e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f1849e);
        }
        if (this.f1853i != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(this.f1853i);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f1855k);
        }
        if (this.f1826G != 0) {
            printWriter.print(str);
            printWriter.print("mNextAnim=");
            printWriter.println(this.f1826G);
        }
        if (this.f1827H != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f1827H);
        }
        if (this.f1828I != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f1828I);
        }
        if (this.f1829J != null) {
            printWriter.print(str);
            printWriter.print("mInnerView=");
            printWriter.println(this.f1828I);
        }
        if (this.f1846b != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(this.f1846b);
            printWriter.print(str);
            printWriter.print("mStateAfterAnimating=");
            printWriter.println(this.f1847c);
        }
        if (this.f1832M != null) {
            printWriter.print(str);
            printWriter.println("Loader Manager:");
            this.f1832M.m3256h(str + "  ", fileDescriptor, printWriter, strArr);
        }
        if (this.f1865u != null) {
            printWriter.print(str);
            printWriter.println("Child " + this.f1865u + ":");
            this.f1865u.mo2275a(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    public void a0(Bundle bundle) {
        Parcelable parcelable;
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2426Q();
        }
        this.f1825F = false;
        m1735B(bundle);
        if (!this.f1825F) {
            throw new n0("Fragment " + this + " did not call through to super.onCreate()");
        }
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        if (this.f1865u == null) {
            m1775r();
        }
        this.f1865u.m2432W(parcelable, null);
        this.f1865u.m2444l();
    }

    /* renamed from: b */
    public final FragmentActivity m1761b() {
        AbstractC0450m abstractC0450m = this.f1864t;
        if (abstractC0450m == null) {
            return null;
        }
        return (FragmentActivity) abstractC0450m.m2201g();
    }

    public boolean b0(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.f1870z) {
            return false;
        }
        if (this.f1823D && this.f1824E) {
            m1737D(menu, menuInflater);
            z = true;
        }
        C0491o c0491o = this.f1865u;
        return c0491o != null ? z | c0491o.m2445m(menu, menuInflater) : z;
    }

    /* renamed from: c */
    public boolean m1762c() {
        Boolean bool = this.f1842W;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View c0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2426Q();
        }
        return m1738E(layoutInflater, viewGroup, bundle);
    }

    /* renamed from: d */
    public boolean m1763d() {
        Boolean bool = this.f1841V;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void d0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2446n();
        }
        this.f1825F = false;
        m1739F();
        if (this.f1825F) {
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    /* renamed from: e */
    public final AbstractC0474n m1764e() {
        if (this.f1865u == null) {
            m1775r();
            int i = this.f1845a;
            if (i >= 5) {
                this.f1865u.m2454v();
            } else if (i >= 4) {
                this.f1865u.m2455w();
            } else if (i >= 2) {
                this.f1865u.m2441i();
            } else if (i >= 1) {
                this.f1865u.m2444l();
            }
        }
        return this.f1865u;
    }

    public void e0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2447o();
        }
        this.f1825F = false;
        m1741H();
        if (this.f1825F) {
            C0643v c0643v = this.f1832M;
            if (c0643v != null) {
                c0643v.m3251c();
                return;
            }
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f */
    public Object m1765f() {
        return this.f1835P;
    }

    public void f0() {
        onLowMemory();
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2448p();
        }
    }

    /* renamed from: g */
    public Object m1766g() {
        return this.f1837R;
    }

    public boolean g0(MenuItem menuItem) {
        if (this.f1870z) {
            return false;
        }
        if (this.f1823D && this.f1824E && m1746M(menuItem)) {
            return true;
        }
        C0491o c0491o = this.f1865u;
        return c0491o != null && c0491o.m2449q(menuItem);
    }

    /* renamed from: h */
    public LayoutInflater m1767h(Bundle bundle) {
        LayoutInflater mo170o = this.f1864t.mo170o();
        m1764e();
        C0491o c0491o = this.f1865u;
        c0491o.m2417E();
        h1.m1423a(mo170o, c0491o);
        return mo170o;
    }

    public void h0(Menu menu) {
        if (this.f1870z) {
            return;
        }
        if (this.f1823D && this.f1824E) {
            m1747N(menu);
        }
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2450r(menu);
        }
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i */
    public Object m1768i() {
        Object obj = this.f1838S;
        return obj == a0 ? m1766g() : obj;
    }

    public void i0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2451s();
        }
        this.f1825F = false;
        m1748O();
        if (this.f1825F) {
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onPause()");
    }

    /* renamed from: j */
    public final Resources m1769j() {
        AbstractC0450m abstractC0450m = this.f1864t;
        if (abstractC0450m != null) {
            return abstractC0450m.m2202h().getResources();
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public boolean j0(Menu menu) {
        boolean z = false;
        if (this.f1870z) {
            return false;
        }
        if (this.f1823D && this.f1824E) {
            m1749P(menu);
            z = true;
        }
        C0491o c0491o = this.f1865u;
        return c0491o != null ? z | c0491o.m2452t(menu) : z;
    }

    /* renamed from: k */
    public Object m1770k() {
        Object obj = this.f1836Q;
        return obj == a0 ? m1765f() : obj;
    }

    public void k0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2453u();
        }
        if (this.f1833N) {
            this.f1833N = false;
            if (!this.f1834O) {
                this.f1834O = true;
                this.f1832M = this.f1864t.m2205k(this.f1851g, false, false);
            }
            C0643v c0643v = this.f1832M;
            if (c0643v != null) {
                if (this.f1822C) {
                    c0643v.m3253e();
                } else {
                    c0643v.m3255g();
                }
            }
        }
    }

    /* renamed from: l */
    public Object m1771l() {
        return this.f1839T;
    }

    public void l0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2426Q();
            this.f1865u.m2457y();
        }
        this.f1825F = false;
        m1751R();
        if (!this.f1825F) {
            throw new n0("Fragment " + this + " did not call through to super.onResume()");
        }
        C0491o c0491o2 = this.f1865u;
        if (c0491o2 != null) {
            c0491o2.m2454v();
            this.f1865u.m2457y();
        }
    }

    /* renamed from: m */
    public Object m1772m() {
        Object obj = this.f1840U;
        return obj == a0 ? m1771l() : obj;
    }

    public void m0(Bundle bundle) {
        Parcelable m2434Z;
        m1752S(bundle);
        C0491o c0491o = this.f1865u;
        if (c0491o == null || (m2434Z = c0491o.m2434Z()) == null) {
            return;
        }
        bundle.putParcelable("android:support:fragments", m2434Z);
    }

    /* renamed from: n */
    public View m1773n() {
        return this.f1828I;
    }

    public void n0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2426Q();
            this.f1865u.m2457y();
        }
        this.f1825F = false;
        m1753T();
        if (!this.f1825F) {
            throw new n0("Fragment " + this + " did not call through to super.onStart()");
        }
        C0491o c0491o2 = this.f1865u;
        if (c0491o2 != null) {
            c0491o2.m2455w();
        }
        C0643v c0643v = this.f1832M;
        if (c0643v != null) {
            c0643v.m3252d();
        }
    }

    /* renamed from: o */
    public void m1774o() {
        this.f1850f = -1;
        this.f1851g = null;
        this.f1856l = false;
        this.f1857m = false;
        this.f1858n = false;
        this.f1859o = false;
        this.f1860p = false;
        this.f1861q = false;
        this.f1862r = 0;
        this.f1863s = null;
        this.f1865u = null;
        this.f1864t = null;
        this.f1867w = 0;
        this.f1868x = 0;
        this.f1869y = null;
        this.f1870z = false;
        this.f1820A = false;
        this.f1822C = false;
        this.f1832M = null;
        this.f1833N = false;
        this.f1834O = false;
    }

    public void o0() {
        C0491o c0491o = this.f1865u;
        if (c0491o != null) {
            c0491o.m2456x();
        }
        this.f1825F = false;
        m1754U();
        if (this.f1825F) {
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onStop()");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f1825F = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m1761b().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f1825F = true;
    }

    public final void p0(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f1849e;
        if (sparseArray != null) {
            this.f1829J.restoreHierarchyState(sparseArray);
            this.f1849e = null;
        }
        this.f1825F = false;
        m1756W(bundle);
        if (this.f1825F) {
            return;
        }
        throw new n0("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    public final void q0(int i, ComponentCallbacksC0395j componentCallbacksC0395j) {
        StringBuilder sb;
        String str;
        this.f1850f = i;
        if (componentCallbacksC0395j != null) {
            sb = new StringBuilder();
            sb.append(componentCallbacksC0395j.f1851g);
            str = ":";
        } else {
            sb = new StringBuilder();
            str = "android:fragment:";
        }
        sb.append(str);
        sb.append(this.f1850f);
        this.f1851g = sb.toString();
    }

    /* renamed from: r */
    public void m1775r() {
        C0491o c0491o = new C0491o();
        this.f1865u = c0491o;
        c0491o.m2437e(this.f1864t, new a(), this);
    }

    /* renamed from: s */
    public final boolean m1776s() {
        return this.f1864t != null && this.f1856l;
    }

    /* renamed from: t */
    public final boolean m1777t() {
        return this.f1870z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        w0.m3357a(this, sb);
        if (this.f1850f >= 0) {
            sb.append(" #");
            sb.append(this.f1850f);
        }
        if (this.f1867w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1867w));
        }
        if (this.f1869y != null) {
            sb.append(" ");
            sb.append(this.f1869y);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean m1778u() {
        return this.f1862r > 0;
    }

    /* renamed from: w */
    public void m1779w(Bundle bundle) {
        this.f1825F = true;
    }

    /* renamed from: x */
    public void m1780x(int i, int i2, Intent intent) {
    }

    @Deprecated
    /* renamed from: y */
    public void m1781y(Activity activity) {
        this.f1825F = true;
    }

    /* renamed from: z */
    public void m1782z(Context context) {
        this.f1825F = true;
        AbstractC0450m abstractC0450m = this.f1864t;
        Activity m2201g = abstractC0450m == null ? null : abstractC0450m.m2201g();
        if (m2201g != null) {
            this.f1825F = false;
            m1781y(m2201g);
        }
    }
}

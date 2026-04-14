package p000;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC0474n;
import p000.RunnableC0296f;

/* renamed from: o */
/* loaded from: classes.dex */
public final class C0491o extends AbstractC0474n implements l1 {

    /* renamed from: A */
    public static final Interpolator f2428A;

    /* renamed from: x */
    public static boolean f2429x = false;

    /* renamed from: y */
    public static final boolean f2430y;

    /* renamed from: z */
    public static final Interpolator f2431z;

    /* renamed from: a */
    public ArrayList<Runnable> f2432a;

    /* renamed from: b */
    public Runnable[] f2433b;

    /* renamed from: c */
    public boolean f2434c;

    /* renamed from: d */
    public ArrayList<ComponentCallbacksC0395j> f2435d;

    /* renamed from: e */
    public ArrayList<ComponentCallbacksC0395j> f2436e;

    /* renamed from: f */
    public ArrayList<Integer> f2437f;

    /* renamed from: g */
    public ArrayList<RunnableC0296f> f2438g;

    /* renamed from: h */
    public ArrayList<ComponentCallbacksC0395j> f2439h;

    /* renamed from: i */
    public ArrayList<RunnableC0296f> f2440i;

    /* renamed from: j */
    public ArrayList<Integer> f2441j;

    /* renamed from: k */
    public ArrayList<AbstractC0474n.a> f2442k;

    /* renamed from: m */
    public AbstractC0450m f2444m;

    /* renamed from: n */
    public AbstractC0410k f2445n;

    /* renamed from: o */
    public ComponentCallbacksC0395j f2446o;

    /* renamed from: p */
    public boolean f2447p;

    /* renamed from: q */
    public boolean f2448q;

    /* renamed from: r */
    public boolean f2449r;

    /* renamed from: s */
    public String f2450s;

    /* renamed from: t */
    public boolean f2451t;

    /* renamed from: l */
    public int f2443l = 0;

    /* renamed from: u */
    public Bundle f2452u = null;

    /* renamed from: v */
    public SparseArray<Parcelable> f2453v = null;

    /* renamed from: w */
    public Runnable f2454w = new a();

    /* renamed from: o$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0491o.this.m2457y();
        }
    }

    /* renamed from: o$b */
    public class b extends c {

        /* renamed from: c */
        public final /* synthetic */ ComponentCallbacksC0395j f2456c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, Animation animation, ComponentCallbacksC0395j componentCallbacksC0395j) {
            super(view, animation);
            this.f2456c = componentCallbacksC0395j;
        }

        @Override // p000.C0491o.c, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            ComponentCallbacksC0395j componentCallbacksC0395j = this.f2456c;
            if (componentCallbacksC0395j.f1846b != null) {
                componentCallbacksC0395j.f1846b = null;
                C0491o.this.m2425P(componentCallbacksC0395j, componentCallbacksC0395j.f1847c, 0, 0, false);
            }
        }
    }

    /* renamed from: o$c */
    public static class c implements Animation.AnimationListener {

        /* renamed from: a */
        public boolean f2458a = false;

        /* renamed from: b */
        public View f2459b;

        public c(View view, Animation animation) {
            if (view == null || animation == null) {
                return;
            }
            this.f2459b = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.f2458a) {
                s1.m2948j(this.f2459b, 0, null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            boolean e0 = C0491o.e0(this.f2459b, animation);
            this.f2458a = e0;
            if (e0) {
                s1.m2948j(this.f2459b, 2, null);
            }
        }
    }

    /* renamed from: o$d */
    public static class d {

        /* renamed from: a */
        public static final int[] f2460a = {R.attr.name, R.attr.id, R.attr.tag};
    }

    static {
        f2430y = Build.VERSION.SDK_INT >= 11;
        f2431z = new DecelerateInterpolator(2.5f);
        f2428A = new DecelerateInterpolator(1.5f);
        new AccelerateInterpolator(2.5f);
        new AccelerateInterpolator(1.5f);
    }

    /* renamed from: I */
    public static Animation m2409I(Context context, float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f2428A);
        alphaAnimation.setDuration(220L);
        return alphaAnimation;
    }

    /* renamed from: K */
    public static Animation m2410K(Context context, float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f2431z);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f2428A);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    /* renamed from: L */
    public static boolean m2411L(Animation animation) {
        if (animation instanceof AlphaAnimation) {
            return true;
        }
        if (animation instanceof AnimationSet) {
            List<Animation> animations = ((AnimationSet) animation).getAnimations();
            for (int i = 0; i < animations.size(); i++) {
                if (animations.get(i) instanceof AlphaAnimation) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Y */
    public static int m2412Y(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i != 4099) {
            return i != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    public static boolean e0(View view, Animation animation) {
        return s1.m2941c(view) == 0 && s1.m2943e(view) && m2411L(animation);
    }

    public static int i0(int i, boolean z) {
        if (i == 4097) {
            return z ? 1 : 2;
        }
        if (i == 4099) {
            return z ? 5 : 6;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    /* renamed from: A */
    public ComponentCallbacksC0395j m2413A(int i) {
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2436e;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(size);
                if (componentCallbacksC0395j != null && componentCallbacksC0395j.f1867w == i) {
                    return componentCallbacksC0395j;
                }
            }
        }
        ArrayList<ComponentCallbacksC0395j> arrayList2 = this.f2435d;
        if (arrayList2 == null) {
            return null;
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2435d.get(size2);
            if (componentCallbacksC0395j2 != null && componentCallbacksC0395j2.f1867w == i) {
                return componentCallbacksC0395j2;
            }
        }
        return null;
    }

    /* renamed from: B */
    public ComponentCallbacksC0395j m2414B(String str) {
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2436e;
        if (arrayList != null && str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(size);
                if (componentCallbacksC0395j != null && str.equals(componentCallbacksC0395j.f1869y)) {
                    return componentCallbacksC0395j;
                }
            }
        }
        ArrayList<ComponentCallbacksC0395j> arrayList2 = this.f2435d;
        if (arrayList2 == null || str == null) {
            return null;
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2435d.get(size2);
            if (componentCallbacksC0395j2 != null && str.equals(componentCallbacksC0395j2.f1869y)) {
                return componentCallbacksC0395j2;
            }
        }
        return null;
    }

    /* renamed from: C */
    public void m2415C(int i) {
        synchronized (this) {
            this.f2440i.set(i, null);
            if (this.f2441j == null) {
                this.f2441j = new ArrayList<>();
            }
            if (f2429x) {
                Log.v("FragmentManager", "Freeing back stack index " + i);
            }
            this.f2441j.add(Integer.valueOf(i));
        }
    }

    /* renamed from: D */
    public ComponentCallbacksC0395j m2416D(Bundle bundle, String str) {
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            return null;
        }
        if (i >= this.f2435d.size()) {
            h0(new IllegalStateException("Fragment no longer exists for key " + str + ": index " + i));
            throw null;
        }
        ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
        if (componentCallbacksC0395j != null) {
            return componentCallbacksC0395j;
        }
        h0(new IllegalStateException("Fragment no longer exists for key " + str + ": index " + i));
        throw null;
    }

    /* renamed from: E */
    public l1 m2417E() {
        return this;
    }

    /* renamed from: F */
    public void m2418F(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2) {
        if (f2429x) {
            Log.v("FragmentManager", "hide: " + componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1870z) {
            return;
        }
        componentCallbacksC0395j.f1870z = true;
        if (componentCallbacksC0395j.f1828I != null) {
            Animation m2419G = m2419G(componentCallbacksC0395j, i, false, i2);
            if (m2419G != null) {
                d0(componentCallbacksC0395j.f1828I, m2419G);
                componentCallbacksC0395j.f1828I.startAnimation(m2419G);
            }
            componentCallbacksC0395j.f1828I.setVisibility(8);
        }
        if (componentCallbacksC0395j.f1856l && componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
            this.f2447p = true;
        }
        componentCallbacksC0395j.m1743J(true);
    }

    /* renamed from: G */
    public Animation m2419G(ComponentCallbacksC0395j componentCallbacksC0395j, int i, boolean z, int i2) {
        int i0;
        Animation loadAnimation;
        Animation m1736C = componentCallbacksC0395j.m1736C(i, z, componentCallbacksC0395j.f1826G);
        if (m1736C != null) {
            return m1736C;
        }
        if (componentCallbacksC0395j.f1826G != 0 && (loadAnimation = AnimationUtils.loadAnimation(this.f2444m.m2202h(), componentCallbacksC0395j.f1826G)) != null) {
            return loadAnimation;
        }
        if (i == 0 || (i0 = i0(i, z)) < 0) {
            return null;
        }
        switch (i0) {
            case 1:
                return m2410K(this.f2444m.m2202h(), 1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return m2410K(this.f2444m.m2202h(), 1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return m2410K(this.f2444m.m2202h(), 0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return m2410K(this.f2444m.m2202h(), 1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return m2409I(this.f2444m.m2202h(), 0.0f, 1.0f);
            case de.LinePageIndicator_unselectedColor /* 6 */:
                return m2409I(this.f2444m.m2202h(), 1.0f, 0.0f);
            default:
                if (i2 != 0 || !this.f2444m.mo172q()) {
                    return null;
                }
                this.f2444m.mo171p();
                return null;
        }
    }

    /* renamed from: H */
    public void m2420H(ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (componentCallbacksC0395j.f1850f >= 0) {
            return;
        }
        ArrayList<Integer> arrayList = this.f2437f;
        if (arrayList == null || arrayList.size() <= 0) {
            if (this.f2435d == null) {
                this.f2435d = new ArrayList<>();
            }
            componentCallbacksC0395j.q0(this.f2435d.size(), this.f2446o);
            this.f2435d.add(componentCallbacksC0395j);
        } else {
            componentCallbacksC0395j.q0(this.f2437f.remove(r0.size() - 1).intValue(), this.f2446o);
            this.f2435d.set(componentCallbacksC0395j.f1850f, componentCallbacksC0395j);
        }
        if (f2429x) {
            Log.v("FragmentManager", "Allocated fragment index " + componentCallbacksC0395j);
        }
    }

    /* renamed from: J */
    public void m2421J(ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (componentCallbacksC0395j.f1850f < 0) {
            return;
        }
        if (f2429x) {
            Log.v("FragmentManager", "Freeing fragment index " + componentCallbacksC0395j);
        }
        this.f2435d.set(componentCallbacksC0395j.f1850f, null);
        if (this.f2437f == null) {
            this.f2437f = new ArrayList<>();
        }
        this.f2437f.add(Integer.valueOf(componentCallbacksC0395j.f1850f));
        this.f2444m.m2206l(componentCallbacksC0395j.f1851g);
        componentCallbacksC0395j.m1774o();
    }

    /* renamed from: M */
    public void m2422M(int i, int i2, int i3, boolean z) {
        AbstractC0450m abstractC0450m;
        if (this.f2444m == null && i != 0) {
            throw new IllegalStateException("No host");
        }
        if (z || this.f2443l != i) {
            this.f2443l = i;
            if (this.f2435d != null) {
                boolean z2 = false;
                for (int i4 = 0; i4 < this.f2435d.size(); i4++) {
                    ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i4);
                    if (componentCallbacksC0395j != null) {
                        m2425P(componentCallbacksC0395j, i, i2, i3, false);
                        C0643v c0643v = componentCallbacksC0395j.f1832M;
                        if (c0643v != null) {
                            z2 |= c0643v.m3258j();
                        }
                    }
                }
                if (!z2) {
                    g0();
                }
                if (this.f2447p && (abstractC0450m = this.f2444m) != null && this.f2443l == 5) {
                    abstractC0450m.mo174s();
                    this.f2447p = false;
                }
            }
        }
    }

    /* renamed from: N */
    public void m2423N(int i, boolean z) {
        m2422M(i, 0, 0, z);
    }

    /* renamed from: O */
    public void m2424O(ComponentCallbacksC0395j componentCallbacksC0395j) {
        m2425P(componentCallbacksC0395j, this.f2443l, 0, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.os.Bundle, android.view.View, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.os.Bundle, android.util.SparseArray<android.os.Parcelable>] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2425P(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2, int i3, boolean z) {
        int i4;
        View view;
        String str;
        String str2;
        boolean z2;
        ?? r14;
        ViewGroup viewGroup;
        int i5;
        int i6 = 1;
        if (!componentCallbacksC0395j.f1856l || componentCallbacksC0395j.f1820A) {
            i4 = i;
            if (i4 > 1) {
                i4 = 1;
            }
        } else {
            i4 = i;
        }
        if (componentCallbacksC0395j.f1857m && i4 > (i5 = componentCallbacksC0395j.f1845a)) {
            i4 = i5;
        }
        int i7 = (!componentCallbacksC0395j.f1830K || componentCallbacksC0395j.f1845a >= 4 || i4 <= 3) ? i4 : 3;
        int i8 = componentCallbacksC0395j.f1845a;
        if (i8 < i7) {
            if (componentCallbacksC0395j.f1859o && !componentCallbacksC0395j.f1860p) {
                return;
            }
            if (componentCallbacksC0395j.f1846b != null) {
                componentCallbacksC0395j.f1846b = null;
                str = "FragmentManager";
                m2425P(componentCallbacksC0395j, componentCallbacksC0395j.f1847c, 0, 0, true);
            } else {
                str = "FragmentManager";
            }
            int i9 = componentCallbacksC0395j.f1845a;
            if (i9 == 0) {
                if (f2429x) {
                    str2 = str;
                    Log.v(str2, "moveto CREATED: " + componentCallbacksC0395j);
                } else {
                    str2 = str;
                }
                Bundle bundle = componentCallbacksC0395j.f1848d;
                if (bundle != null) {
                    bundle.setClassLoader(this.f2444m.m2202h().getClassLoader());
                    componentCallbacksC0395j.f1849e = componentCallbacksC0395j.f1848d.getSparseParcelableArray("android:view_state");
                    ComponentCallbacksC0395j m2416D = m2416D(componentCallbacksC0395j.f1848d, "android:target_state");
                    componentCallbacksC0395j.f1853i = m2416D;
                    if (m2416D != null) {
                        z2 = false;
                        componentCallbacksC0395j.f1855k = componentCallbacksC0395j.f1848d.getInt("android:target_req_state", 0);
                    } else {
                        z2 = false;
                    }
                    boolean z3 = componentCallbacksC0395j.f1848d.getBoolean("android:user_visible_hint", true);
                    componentCallbacksC0395j.f1831L = z3;
                    if (!z3) {
                        componentCallbacksC0395j.f1830K = true;
                        if (i7 > 3) {
                            i7 = 3;
                        }
                    }
                } else {
                    z2 = false;
                }
                AbstractC0450m abstractC0450m = this.f2444m;
                componentCallbacksC0395j.f1864t = abstractC0450m;
                ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2446o;
                componentCallbacksC0395j.f1866v = componentCallbacksC0395j2;
                componentCallbacksC0395j.f1863s = componentCallbacksC0395j2 != null ? componentCallbacksC0395j2.f1865u : abstractC0450m.m2203i();
                componentCallbacksC0395j.f1825F = z2;
                componentCallbacksC0395j.m1782z(this.f2444m.m2202h());
                if (!componentCallbacksC0395j.f1825F) {
                    throw new n0("Fragment " + componentCallbacksC0395j + " did not call through to super.onAttach()");
                }
                if (componentCallbacksC0395j.f1866v == null) {
                    this.f2444m.mo168m(componentCallbacksC0395j);
                }
                if (!componentCallbacksC0395j.f1822C) {
                    componentCallbacksC0395j.a0(componentCallbacksC0395j.f1848d);
                }
                componentCallbacksC0395j.f1822C = z2;
                if (componentCallbacksC0395j.f1859o) {
                    r14 = 0;
                    r14 = 0;
                    View c0 = componentCallbacksC0395j.c0(componentCallbacksC0395j.m1767h(componentCallbacksC0395j.f1848d), null, componentCallbacksC0395j.f1848d);
                    componentCallbacksC0395j.f1828I = c0;
                    if (c0 != null) {
                        componentCallbacksC0395j.f1829J = c0;
                        if (Build.VERSION.SDK_INT >= 11) {
                            s1.m2949k(c0, z2);
                        } else {
                            componentCallbacksC0395j.f1828I = C0654w.m3356a(c0);
                        }
                        if (componentCallbacksC0395j.f1870z) {
                            componentCallbacksC0395j.f1828I.setVisibility(8);
                        }
                        componentCallbacksC0395j.m1755V(componentCallbacksC0395j.f1828I, componentCallbacksC0395j.f1848d);
                    } else {
                        componentCallbacksC0395j.f1829J = null;
                    }
                    if (i7 > 1) {
                        if (f2429x) {
                            Log.v(str2, "moveto ACTIVITY_CREATED: " + componentCallbacksC0395j);
                        }
                        if (!componentCallbacksC0395j.f1859o) {
                            int i10 = componentCallbacksC0395j.f1868x;
                            if (i10 != 0) {
                                viewGroup = (ViewGroup) this.f2445n.mo166a(i10);
                                if (viewGroup == null && !componentCallbacksC0395j.f1861q) {
                                    h0(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(componentCallbacksC0395j.f1868x) + " (" + componentCallbacksC0395j.m1769j().getResourceName(componentCallbacksC0395j.f1868x) + ") for fragment " + componentCallbacksC0395j));
                                    throw r14;
                                }
                            } else {
                                viewGroup = r14;
                            }
                            componentCallbacksC0395j.f1827H = viewGroup;
                            View c02 = componentCallbacksC0395j.c0(componentCallbacksC0395j.m1767h(componentCallbacksC0395j.f1848d), viewGroup, componentCallbacksC0395j.f1848d);
                            componentCallbacksC0395j.f1828I = c02;
                            if (c02 != null) {
                                componentCallbacksC0395j.f1829J = c02;
                                if (Build.VERSION.SDK_INT >= 11) {
                                    s1.m2949k(c02, z2);
                                } else {
                                    componentCallbacksC0395j.f1828I = C0654w.m3356a(c02);
                                }
                                if (viewGroup != null) {
                                    Animation m2419G = m2419G(componentCallbacksC0395j, i2, true, i3);
                                    if (m2419G != null) {
                                        d0(componentCallbacksC0395j.f1828I, m2419G);
                                        componentCallbacksC0395j.f1828I.startAnimation(m2419G);
                                    }
                                    viewGroup.addView(componentCallbacksC0395j.f1828I);
                                }
                                if (componentCallbacksC0395j.f1870z) {
                                    componentCallbacksC0395j.f1828I.setVisibility(8);
                                }
                                componentCallbacksC0395j.m1755V(componentCallbacksC0395j.f1828I, componentCallbacksC0395j.f1848d);
                            } else {
                                componentCallbacksC0395j.f1829J = r14;
                            }
                        }
                        componentCallbacksC0395j.m1757X(componentCallbacksC0395j.f1848d);
                        if (componentCallbacksC0395j.f1828I != null) {
                            componentCallbacksC0395j.p0(componentCallbacksC0395j.f1848d);
                        }
                        componentCallbacksC0395j.f1848d = r14;
                    }
                    if (i7 > 3) {
                    }
                    if (i7 > 4) {
                    }
                }
            } else if (i9 == 1) {
                str2 = str;
                z2 = false;
            } else if (i9 == 2 || i9 == 3) {
                str2 = str;
                r14 = 0;
                if (i7 > 3) {
                    if (f2429x) {
                        Log.v(str2, "moveto STARTED: " + componentCallbacksC0395j);
                    }
                    componentCallbacksC0395j.n0();
                }
                if (i7 > 4) {
                    if (f2429x) {
                        Log.v(str2, "moveto RESUMED: " + componentCallbacksC0395j);
                    }
                    componentCallbacksC0395j.f1858n = true;
                    componentCallbacksC0395j.l0();
                    componentCallbacksC0395j.f1848d = r14;
                    componentCallbacksC0395j.f1849e = r14;
                }
            } else if (i9 == 4) {
                str2 = str;
                r14 = 0;
                if (i7 > 4) {
                }
            }
            r14 = 0;
            if (i7 > 1) {
            }
            if (i7 > 3) {
            }
            if (i7 > 4) {
            }
        } else if (i8 > i7) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5) {
                                if (i7 < 5) {
                                    if (f2429x) {
                                        Log.v("FragmentManager", "movefrom RESUMED: " + componentCallbacksC0395j);
                                    }
                                    componentCallbacksC0395j.i0();
                                    componentCallbacksC0395j.f1858n = false;
                                }
                            }
                        }
                        if (i7 < 4) {
                            if (f2429x) {
                                Log.v("FragmentManager", "movefrom STARTED: " + componentCallbacksC0395j);
                            }
                            componentCallbacksC0395j.o0();
                        }
                    }
                    if (i7 < 3) {
                        if (f2429x) {
                            Log.v("FragmentManager", "movefrom STOPPED: " + componentCallbacksC0395j);
                        }
                        componentCallbacksC0395j.k0();
                    }
                }
                if (i7 < 2) {
                    if (f2429x) {
                        Log.v("FragmentManager", "movefrom ACTIVITY_CREATED: " + componentCallbacksC0395j);
                    }
                    if (componentCallbacksC0395j.f1828I != null && this.f2444m.mo173r(componentCallbacksC0395j) && componentCallbacksC0395j.f1849e == null) {
                        b0(componentCallbacksC0395j);
                    }
                    componentCallbacksC0395j.e0();
                    if (componentCallbacksC0395j.f1828I != null && componentCallbacksC0395j.f1827H != null) {
                        Animation m2419G2 = (this.f2443l <= 0 || this.f2449r) ? null : m2419G(componentCallbacksC0395j, i2, false, i3);
                        if (m2419G2 != null) {
                            View view2 = componentCallbacksC0395j.f1828I;
                            componentCallbacksC0395j.f1846b = view2;
                            componentCallbacksC0395j.f1847c = i7;
                            m2419G2.setAnimationListener(new b(view2, m2419G2, componentCallbacksC0395j));
                            componentCallbacksC0395j.f1828I.startAnimation(m2419G2);
                        }
                        componentCallbacksC0395j.f1827H.removeView(componentCallbacksC0395j.f1828I);
                    }
                    componentCallbacksC0395j.f1827H = null;
                    componentCallbacksC0395j.f1828I = null;
                    componentCallbacksC0395j.f1829J = null;
                }
            }
            if (i7 < 1) {
                if (this.f2449r && (view = componentCallbacksC0395j.f1846b) != null) {
                    componentCallbacksC0395j.f1846b = null;
                    view.clearAnimation();
                }
                if (componentCallbacksC0395j.f1846b != null) {
                    componentCallbacksC0395j.f1847c = i7;
                    componentCallbacksC0395j.f1845a = i6;
                }
                if (f2429x) {
                    Log.v("FragmentManager", "movefrom CREATED: " + componentCallbacksC0395j);
                }
                if (!componentCallbacksC0395j.f1822C) {
                    componentCallbacksC0395j.d0();
                }
                componentCallbacksC0395j.f1825F = false;
                componentCallbacksC0395j.m1742I();
                if (!componentCallbacksC0395j.f1825F) {
                    throw new n0("Fragment " + componentCallbacksC0395j + " did not call through to super.onDetach()");
                }
                if (!z) {
                    if (componentCallbacksC0395j.f1822C) {
                        componentCallbacksC0395j.f1864t = null;
                        componentCallbacksC0395j.f1866v = null;
                        componentCallbacksC0395j.f1863s = null;
                        componentCallbacksC0395j.f1865u = null;
                    } else {
                        m2421J(componentCallbacksC0395j);
                    }
                }
            }
        }
        i6 = i7;
        componentCallbacksC0395j.f1845a = i6;
    }

    /* renamed from: Q */
    public void m2426Q() {
        this.f2448q = false;
    }

    /* renamed from: R */
    public void m2427R(ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (componentCallbacksC0395j.f1830K) {
            if (this.f2434c) {
                this.f2451t = true;
            } else {
                componentCallbacksC0395j.f1830K = false;
                m2425P(componentCallbacksC0395j, this.f2443l, 0, 0, false);
            }
        }
    }

    /* renamed from: S */
    public boolean m2428S(Handler handler, String str, int i, int i2) {
        int size;
        ArrayList<RunnableC0296f> arrayList = this.f2438g;
        if (arrayList == null) {
            return false;
        }
        RunnableC0296f.e eVar = null;
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size2 = arrayList.size() - 1;
            if (size2 < 0) {
                return false;
            }
            RunnableC0296f remove = this.f2438g.remove(size2);
            SparseArray<ComponentCallbacksC0395j> sparseArray = new SparseArray<>();
            SparseArray<ComponentCallbacksC0395j> sparseArray2 = new SparseArray<>();
            remove.m1129h(sparseArray, sparseArray2);
            remove.m1140w(true, null, sparseArray, sparseArray2);
        } else {
            if (str != null || i >= 0) {
                size = this.f2438g.size() - 1;
                while (size >= 0) {
                    RunnableC0296f runnableC0296f = this.f2438g.get(size);
                    if ((str != null && str.equals(runnableC0296f.m1137s())) || (i >= 0 && i == runnableC0296f.f1230n)) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        RunnableC0296f runnableC0296f2 = this.f2438g.get(size);
                        if (str == null || !str.equals(runnableC0296f2.m1137s())) {
                            if (i < 0 || i != runnableC0296f2.f1230n) {
                                break;
                            }
                        }
                    }
                }
            } else {
                size = -1;
            }
            if (size == this.f2438g.size() - 1) {
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int size3 = this.f2438g.size() - 1; size3 > size; size3--) {
                arrayList2.add(this.f2438g.remove(size3));
            }
            int size4 = arrayList2.size() - 1;
            SparseArray<ComponentCallbacksC0395j> sparseArray3 = new SparseArray<>();
            SparseArray<ComponentCallbacksC0395j> sparseArray4 = new SparseArray<>();
            for (int i3 = 0; i3 <= size4; i3++) {
                ((RunnableC0296f) arrayList2.get(i3)).m1129h(sparseArray3, sparseArray4);
            }
            int i4 = 0;
            while (i4 <= size4) {
                if (f2429x) {
                    Log.v("FragmentManager", "Popping back stack state: " + arrayList2.get(i4));
                }
                eVar = ((RunnableC0296f) arrayList2.get(i4)).m1140w(i4 == size4, eVar, sparseArray3, sparseArray4);
                i4++;
            }
        }
        m2431V();
        return true;
    }

    /* renamed from: T */
    public void m2429T(Bundle bundle, String str, ComponentCallbacksC0395j componentCallbacksC0395j) {
        int i = componentCallbacksC0395j.f1850f;
        if (i >= 0) {
            bundle.putInt(str, i);
            return;
        }
        h0(new IllegalStateException("Fragment " + componentCallbacksC0395j + " is not currently in the FragmentManager"));
        throw null;
    }

    /* renamed from: U */
    public void m2430U(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2) {
        if (f2429x) {
            Log.v("FragmentManager", "remove: " + componentCallbacksC0395j + " nesting=" + componentCallbacksC0395j.f1862r);
        }
        int i3 = !componentCallbacksC0395j.m1778u() ? 1 : 0;
        if (componentCallbacksC0395j.f1820A && i3 == 0) {
            return;
        }
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2436e;
        if (arrayList != null) {
            arrayList.remove(componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
            this.f2447p = true;
        }
        componentCallbacksC0395j.f1856l = false;
        componentCallbacksC0395j.f1857m = true;
        m2425P(componentCallbacksC0395j, i3 ^ 1, i, i2, false);
    }

    /* renamed from: V */
    public void m2431V() {
        if (this.f2442k != null) {
            for (int i = 0; i < this.f2442k.size(); i++) {
                this.f2442k.get(i).m2277a();
            }
        }
    }

    /* renamed from: W */
    public void m2432W(Parcelable parcelable, List<ComponentCallbacksC0395j> list) {
        if (parcelable == null) {
            return;
        }
        C0503p c0503p = (C0503p) parcelable;
        if (c0503p.f2521a == null) {
            return;
        }
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = list.get(i);
                if (f2429x) {
                    Log.v("FragmentManager", "restoreAllState: re-attaching retained " + componentCallbacksC0395j);
                }
                C0539q c0539q = c0503p.f2521a[componentCallbacksC0395j.f1850f];
                c0539q.f2690k = componentCallbacksC0395j;
                componentCallbacksC0395j.f1849e = null;
                componentCallbacksC0395j.f1862r = 0;
                componentCallbacksC0395j.f1860p = false;
                componentCallbacksC0395j.f1856l = false;
                componentCallbacksC0395j.f1853i = null;
                Bundle bundle = c0539q.f2689j;
                if (bundle != null) {
                    bundle.setClassLoader(this.f2444m.m2202h().getClassLoader());
                    componentCallbacksC0395j.f1849e = c0539q.f2689j.getSparseParcelableArray("android:view_state");
                    componentCallbacksC0395j.f1848d = c0539q.f2689j;
                }
            }
        }
        this.f2435d = new ArrayList<>(c0503p.f2521a.length);
        ArrayList<Integer> arrayList = this.f2437f;
        if (arrayList != null) {
            arrayList.clear();
        }
        int i2 = 0;
        while (true) {
            C0539q[] c0539qArr = c0503p.f2521a;
            if (i2 >= c0539qArr.length) {
                break;
            }
            C0539q c0539q2 = c0539qArr[i2];
            if (c0539q2 != null) {
                ComponentCallbacksC0395j m2758a = c0539q2.m2758a(this.f2444m, this.f2446o);
                if (f2429x) {
                    Log.v("FragmentManager", "restoreAllState: active #" + i2 + ": " + m2758a);
                }
                this.f2435d.add(m2758a);
                c0539q2.f2690k = null;
            } else {
                this.f2435d.add(null);
                if (this.f2437f == null) {
                    this.f2437f = new ArrayList<>();
                }
                if (f2429x) {
                    Log.v("FragmentManager", "restoreAllState: avail #" + i2);
                }
                this.f2437f.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                ComponentCallbacksC0395j componentCallbacksC0395j2 = list.get(i3);
                int i4 = componentCallbacksC0395j2.f1854j;
                if (i4 >= 0) {
                    if (i4 < this.f2435d.size()) {
                        componentCallbacksC0395j2.f1853i = this.f2435d.get(componentCallbacksC0395j2.f1854j);
                    } else {
                        Log.w("FragmentManager", "Re-attaching retained fragment " + componentCallbacksC0395j2 + " target no longer exists: " + componentCallbacksC0395j2.f1854j);
                        componentCallbacksC0395j2.f1853i = null;
                    }
                }
            }
        }
        if (c0503p.f2522b != null) {
            this.f2436e = new ArrayList<>(c0503p.f2522b.length);
            int i5 = 0;
            while (true) {
                int[] iArr = c0503p.f2522b;
                if (i5 >= iArr.length) {
                    break;
                }
                ComponentCallbacksC0395j componentCallbacksC0395j3 = this.f2435d.get(iArr[i5]);
                if (componentCallbacksC0395j3 == null) {
                    h0(new IllegalStateException("No instantiated fragment for index #" + c0503p.f2522b[i5]));
                    throw null;
                }
                componentCallbacksC0395j3.f1856l = true;
                if (f2429x) {
                    Log.v("FragmentManager", "restoreAllState: added #" + i5 + ": " + componentCallbacksC0395j3);
                }
                if (this.f2436e.contains(componentCallbacksC0395j3)) {
                    throw new IllegalStateException("Already added!");
                }
                this.f2436e.add(componentCallbacksC0395j3);
                i5++;
            }
        } else {
            this.f2436e = null;
        }
        if (c0503p.f2523c == null) {
            this.f2438g = null;
            return;
        }
        this.f2438g = new ArrayList<>(c0503p.f2523c.length);
        int i6 = 0;
        while (true) {
            C0319g[] c0319gArr = c0503p.f2523c;
            if (i6 >= c0319gArr.length) {
                return;
            }
            RunnableC0296f m1238a = c0319gArr[i6].m1238a(this);
            if (f2429x) {
                Log.v("FragmentManager", "restoreAllState: back stack #" + i6 + " (index " + m1238a.f1230n + "): " + m1238a);
                m1238a.m1134n("  ", new PrintWriter(new x0("FragmentManager")), false);
            }
            this.f2438g.add(m1238a);
            int i7 = m1238a.f1230n;
            if (i7 >= 0) {
                c0(i7, m1238a);
            }
            i6++;
        }
    }

    /* renamed from: X */
    public ArrayList<ComponentCallbacksC0395j> m2433X() {
        ArrayList<ComponentCallbacksC0395j> arrayList = null;
        if (this.f2435d != null) {
            for (int i = 0; i < this.f2435d.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
                if (componentCallbacksC0395j != null && componentCallbacksC0395j.f1821B) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(componentCallbacksC0395j);
                    componentCallbacksC0395j.f1822C = true;
                    ComponentCallbacksC0395j componentCallbacksC0395j2 = componentCallbacksC0395j.f1853i;
                    componentCallbacksC0395j.f1854j = componentCallbacksC0395j2 != null ? componentCallbacksC0395j2.f1850f : -1;
                    if (f2429x) {
                        Log.v("FragmentManager", "retainNonConfig: keeping retained " + componentCallbacksC0395j);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Z */
    public Parcelable m2434Z() {
        int[] iArr;
        int size;
        int size2;
        m2457y();
        if (f2430y) {
            this.f2448q = true;
        }
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2435d;
        C0319g[] c0319gArr = null;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        int size3 = this.f2435d.size();
        C0539q[] c0539qArr = new C0539q[size3];
        boolean z = false;
        for (int i = 0; i < size3; i++) {
            ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
            if (componentCallbacksC0395j != null) {
                if (componentCallbacksC0395j.f1850f < 0) {
                    h0(new IllegalStateException("Failure saving state: active " + componentCallbacksC0395j + " has cleared index: " + componentCallbacksC0395j.f1850f));
                    throw null;
                }
                C0539q c0539q = new C0539q(componentCallbacksC0395j);
                c0539qArr[i] = c0539q;
                if (componentCallbacksC0395j.f1845a <= 0 || c0539q.f2689j != null) {
                    c0539q.f2689j = componentCallbacksC0395j.f1848d;
                } else {
                    Bundle a0 = a0(componentCallbacksC0395j);
                    c0539q.f2689j = a0;
                    ComponentCallbacksC0395j componentCallbacksC0395j2 = componentCallbacksC0395j.f1853i;
                    if (componentCallbacksC0395j2 != null) {
                        if (componentCallbacksC0395j2.f1850f < 0) {
                            h0(new IllegalStateException("Failure saving state: " + componentCallbacksC0395j + " has target not in fragment manager: " + componentCallbacksC0395j.f1853i));
                            throw null;
                        }
                        if (a0 == null) {
                            c0539q.f2689j = new Bundle();
                        }
                        m2429T(c0539q.f2689j, "android:target_state", componentCallbacksC0395j.f1853i);
                        int i2 = componentCallbacksC0395j.f1855k;
                        if (i2 != 0) {
                            c0539q.f2689j.putInt("android:target_req_state", i2);
                        }
                    }
                }
                if (f2429x) {
                    Log.v("FragmentManager", "Saved state of " + componentCallbacksC0395j + ": " + c0539q.f2689j);
                }
                z = true;
            }
        }
        if (!z) {
            if (f2429x) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<ComponentCallbacksC0395j> arrayList2 = this.f2436e;
        if (arrayList2 == null || (size2 = arrayList2.size()) <= 0) {
            iArr = null;
        } else {
            iArr = new int[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                iArr[i3] = this.f2436e.get(i3).f1850f;
                if (iArr[i3] < 0) {
                    h0(new IllegalStateException("Failure saving state: active " + this.f2436e.get(i3) + " has cleared index: " + iArr[i3]));
                    throw null;
                }
                if (f2429x) {
                    Log.v("FragmentManager", "saveAllState: adding fragment #" + i3 + ": " + this.f2436e.get(i3));
                }
            }
        }
        ArrayList<RunnableC0296f> arrayList3 = this.f2438g;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            c0319gArr = new C0319g[size];
            for (int i4 = 0; i4 < size; i4++) {
                c0319gArr[i4] = new C0319g(this.f2438g.get(i4));
                if (f2429x) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i4 + ": " + this.f2438g.get(i4));
                }
            }
        }
        C0503p c0503p = new C0503p();
        c0503p.f2521a = c0539qArr;
        c0503p.f2522b = iArr;
        c0503p.f2523c = c0319gArr;
        return c0503p;
    }

    @Override // p000.AbstractC0474n
    /* renamed from: a */
    public void mo2275a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        int size6;
        String str2 = str + "    ";
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2435d;
        if (arrayList != null && (size6 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (int i = 0; i < size6; i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0395j);
                if (componentCallbacksC0395j != null) {
                    componentCallbacksC0395j.m1760a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        ArrayList<ComponentCallbacksC0395j> arrayList2 = this.f2436e;
        if (arrayList2 != null && (size5 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size5; i2++) {
                ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2436e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0395j2.toString());
            }
        }
        ArrayList<ComponentCallbacksC0395j> arrayList3 = this.f2439h;
        if (arrayList3 != null && (size4 = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                ComponentCallbacksC0395j componentCallbacksC0395j3 = this.f2439h.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0395j3.toString());
            }
        }
        ArrayList<RunnableC0296f> arrayList4 = this.f2438g;
        if (arrayList4 != null && (size3 = arrayList4.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                RunnableC0296f runnableC0296f = this.f2438g.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(runnableC0296f.toString());
                runnableC0296f.m1133m(str2, fileDescriptor, printWriter, strArr);
            }
        }
        synchronized (this) {
            if (this.f2440i != null && (size2 = this.f2440i.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    Object obj = (RunnableC0296f) this.f2440i.get(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
            if (this.f2441j != null && this.f2441j.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f2441j.toArray()));
            }
        }
        ArrayList<Runnable> arrayList5 = this.f2432a;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                Object obj2 = (Runnable) this.f2432a.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(obj2);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2444m);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2445n);
        if (this.f2446o != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2446o);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2443l);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f2448q);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f2449r);
        if (this.f2447p) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f2447p);
        }
        if (this.f2450s != null) {
            printWriter.print(str);
            printWriter.print("  mNoTransactionsBecause=");
            printWriter.println(this.f2450s);
        }
        ArrayList<Integer> arrayList6 = this.f2437f;
        if (arrayList6 == null || arrayList6.size() <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.print("  mAvailIndices: ");
        printWriter.println(Arrays.toString(this.f2437f.toArray()));
    }

    public Bundle a0(ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (this.f2452u == null) {
            this.f2452u = new Bundle();
        }
        componentCallbacksC0395j.m0(this.f2452u);
        Bundle bundle = null;
        if (!this.f2452u.isEmpty()) {
            Bundle bundle2 = this.f2452u;
            this.f2452u = null;
            bundle = bundle2;
        }
        if (componentCallbacksC0395j.f1828I != null) {
            b0(componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1849e != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", componentCallbacksC0395j.f1849e);
        }
        if (!componentCallbacksC0395j.f1831L) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", componentCallbacksC0395j.f1831L);
        }
        return bundle;
    }

    @Override // p000.AbstractC0474n
    /* renamed from: b */
    public boolean mo2276b() {
        m2439g();
        m2458z();
        return m2428S(this.f2444m.m2204j(), null, -1, 0);
    }

    public void b0(ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (componentCallbacksC0395j.f1829J == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = this.f2453v;
        if (sparseArray == null) {
            this.f2453v = new SparseArray<>();
        } else {
            sparseArray.clear();
        }
        componentCallbacksC0395j.f1829J.saveHierarchyState(this.f2453v);
        if (this.f2453v.size() > 0) {
            componentCallbacksC0395j.f1849e = this.f2453v;
            this.f2453v = null;
        }
    }

    /* renamed from: c */
    public void m2435c(RunnableC0296f runnableC0296f) {
        if (this.f2438g == null) {
            this.f2438g = new ArrayList<>();
        }
        this.f2438g.add(runnableC0296f);
        m2431V();
    }

    public void c0(int i, RunnableC0296f runnableC0296f) {
        synchronized (this) {
            if (this.f2440i == null) {
                this.f2440i = new ArrayList<>();
            }
            int size = this.f2440i.size();
            if (i < size) {
                if (f2429x) {
                    Log.v("FragmentManager", "Setting back stack index " + i + " to " + runnableC0296f);
                }
                this.f2440i.set(i, runnableC0296f);
            } else {
                while (size < i) {
                    this.f2440i.add(null);
                    if (this.f2441j == null) {
                        this.f2441j = new ArrayList<>();
                    }
                    if (f2429x) {
                        Log.v("FragmentManager", "Adding available back stack index " + size);
                    }
                    this.f2441j.add(Integer.valueOf(size));
                    size++;
                }
                if (f2429x) {
                    Log.v("FragmentManager", "Adding back stack index " + i + " with " + runnableC0296f);
                }
                this.f2440i.add(runnableC0296f);
            }
        }
    }

    /* renamed from: d */
    public void m2436d(ComponentCallbacksC0395j componentCallbacksC0395j, boolean z) {
        if (this.f2436e == null) {
            this.f2436e = new ArrayList<>();
        }
        if (f2429x) {
            Log.v("FragmentManager", "add: " + componentCallbacksC0395j);
        }
        m2420H(componentCallbacksC0395j);
        if (componentCallbacksC0395j.f1820A) {
            return;
        }
        if (this.f2436e.contains(componentCallbacksC0395j)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC0395j);
        }
        this.f2436e.add(componentCallbacksC0395j);
        componentCallbacksC0395j.f1856l = true;
        componentCallbacksC0395j.f1857m = false;
        if (componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
            this.f2447p = true;
        }
        if (z) {
            m2424O(componentCallbacksC0395j);
        }
    }

    public final void d0(View view, Animation animation) {
        if (view == null || animation == null || !e0(view, animation)) {
            return;
        }
        animation.setAnimationListener(new c(view, animation));
    }

    /* renamed from: e */
    public void m2437e(AbstractC0450m abstractC0450m, AbstractC0410k abstractC0410k, ComponentCallbacksC0395j componentCallbacksC0395j) {
        if (this.f2444m != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f2444m = abstractC0450m;
        this.f2445n = abstractC0410k;
        this.f2446o = componentCallbacksC0395j;
    }

    /* renamed from: f */
    public void m2438f(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2) {
        if (f2429x) {
            Log.v("FragmentManager", "attach: " + componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1820A) {
            componentCallbacksC0395j.f1820A = false;
            if (componentCallbacksC0395j.f1856l) {
                return;
            }
            if (this.f2436e == null) {
                this.f2436e = new ArrayList<>();
            }
            if (this.f2436e.contains(componentCallbacksC0395j)) {
                throw new IllegalStateException("Fragment already added: " + componentCallbacksC0395j);
            }
            if (f2429x) {
                Log.v("FragmentManager", "add from attach: " + componentCallbacksC0395j);
            }
            this.f2436e.add(componentCallbacksC0395j);
            componentCallbacksC0395j.f1856l = true;
            if (componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
                this.f2447p = true;
            }
            m2425P(componentCallbacksC0395j, this.f2443l, i, i2, false);
        }
    }

    public void f0(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2) {
        if (f2429x) {
            Log.v("FragmentManager", "show: " + componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1870z) {
            componentCallbacksC0395j.f1870z = false;
            if (componentCallbacksC0395j.f1828I != null) {
                Animation m2419G = m2419G(componentCallbacksC0395j, i, true, i2);
                if (m2419G != null) {
                    d0(componentCallbacksC0395j.f1828I, m2419G);
                    componentCallbacksC0395j.f1828I.startAnimation(m2419G);
                }
                componentCallbacksC0395j.f1828I.setVisibility(0);
            }
            if (componentCallbacksC0395j.f1856l && componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
                this.f2447p = true;
            }
            componentCallbacksC0395j.m1743J(false);
        }
    }

    /* renamed from: g */
    public final void m2439g() {
        if (this.f2448q) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f2450s == null) {
            return;
        }
        throw new IllegalStateException("Can not perform this action inside of " + this.f2450s);
    }

    public void g0() {
        if (this.f2435d == null) {
            return;
        }
        for (int i = 0; i < this.f2435d.size(); i++) {
            ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
            if (componentCallbacksC0395j != null) {
                m2427R(componentCallbacksC0395j);
            }
        }
    }

    /* renamed from: h */
    public void m2440h(ComponentCallbacksC0395j componentCallbacksC0395j, int i, int i2) {
        if (f2429x) {
            Log.v("FragmentManager", "detach: " + componentCallbacksC0395j);
        }
        if (componentCallbacksC0395j.f1820A) {
            return;
        }
        componentCallbacksC0395j.f1820A = true;
        if (componentCallbacksC0395j.f1856l) {
            if (this.f2436e != null) {
                if (f2429x) {
                    Log.v("FragmentManager", "remove from detach: " + componentCallbacksC0395j);
                }
                this.f2436e.remove(componentCallbacksC0395j);
            }
            if (componentCallbacksC0395j.f1823D && componentCallbacksC0395j.f1824E) {
                this.f2447p = true;
            }
            componentCallbacksC0395j.f1856l = false;
            m2425P(componentCallbacksC0395j, 1, i, i2, false);
        }
    }

    public final void h0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new x0("FragmentManager"));
        AbstractC0450m abstractC0450m = this.f2444m;
        try {
            if (abstractC0450m != null) {
                abstractC0450m.mo169n("  ", null, printWriter, new String[0]);
            } else {
                mo2275a("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception e) {
            Log.e("FragmentManager", "Failed dumping state", e);
            throw runtimeException;
        }
    }

    /* renamed from: i */
    public void m2441i() {
        this.f2448q = false;
        m2423N(2, false);
    }

    /* renamed from: j */
    public void m2442j(Configuration configuration) {
        if (this.f2436e != null) {
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null) {
                    componentCallbacksC0395j.m1758Y(configuration);
                }
            }
        }
    }

    /* renamed from: k */
    public boolean m2443k(MenuItem menuItem) {
        if (this.f2436e != null) {
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null && componentCallbacksC0395j.m1759Z(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: l */
    public void m2444l() {
        this.f2448q = false;
        m2423N(1, false);
    }

    /* renamed from: m */
    public boolean m2445m(Menu menu, MenuInflater menuInflater) {
        boolean z;
        ArrayList<ComponentCallbacksC0395j> arrayList = null;
        if (this.f2436e != null) {
            z = false;
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null && componentCallbacksC0395j.b0(menu, menuInflater)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(componentCallbacksC0395j);
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (this.f2439h != null) {
            for (int i2 = 0; i2 < this.f2439h.size(); i2++) {
                ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2439h.get(i2);
                if (arrayList == null || !arrayList.contains(componentCallbacksC0395j2)) {
                    componentCallbacksC0395j2.m1740G();
                }
            }
        }
        this.f2439h = arrayList;
        return z;
    }

    /* renamed from: n */
    public void m2446n() {
        this.f2449r = true;
        m2457y();
        m2423N(0, false);
        this.f2444m = null;
        this.f2445n = null;
        this.f2446o = null;
    }

    /* renamed from: o */
    public void m2447o() {
        m2423N(1, false);
    }

    @Override // p000.l1
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f2460a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        String str2 = attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (!ComponentCallbacksC0395j.m1733v(this.f2444m.m2202h(), str2)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + str2);
        }
        ComponentCallbacksC0395j m2413A = resourceId != -1 ? m2413A(resourceId) : null;
        if (m2413A == null && string != null) {
            m2413A = m2414B(string);
        }
        if (m2413A == null && id != -1) {
            m2413A = m2413A(id);
        }
        if (f2429x) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + str2 + " existing=" + m2413A);
        }
        if (m2413A == null) {
            m2413A = ComponentCallbacksC0395j.m1731p(context, str2);
            m2413A.f1859o = true;
            m2413A.f1867w = resourceId != 0 ? resourceId : id;
            m2413A.f1868x = id;
            m2413A.f1869y = string;
            m2413A.f1860p = true;
            m2413A.f1863s = this;
            m2413A.m1745L(this.f2444m.m2202h(), attributeSet, m2413A.f1848d);
            m2436d(m2413A, true);
        } else {
            if (m2413A.f1860p) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + str2);
            }
            m2413A.f1860p = true;
            if (!m2413A.f1822C) {
                m2413A.m1745L(this.f2444m.m2202h(), attributeSet, m2413A.f1848d);
            }
        }
        ComponentCallbacksC0395j componentCallbacksC0395j = m2413A;
        if (this.f2443l >= 1 || !componentCallbacksC0395j.f1859o) {
            m2424O(componentCallbacksC0395j);
        } else {
            m2425P(componentCallbacksC0395j, 1, 0, 0, false);
        }
        View view2 = componentCallbacksC0395j.f1828I;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (componentCallbacksC0395j.f1828I.getTag() == null) {
                componentCallbacksC0395j.f1828I.setTag(string);
            }
            return componentCallbacksC0395j.f1828I;
        }
        throw new IllegalStateException("Fragment " + str2 + " did not create a view.");
    }

    /* renamed from: p */
    public void m2448p() {
        if (this.f2436e != null) {
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null) {
                    componentCallbacksC0395j.f0();
                }
            }
        }
    }

    /* renamed from: q */
    public boolean m2449q(MenuItem menuItem) {
        if (this.f2436e != null) {
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null && componentCallbacksC0395j.g0(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: r */
    public void m2450r(Menu menu) {
        if (this.f2436e != null) {
            for (int i = 0; i < this.f2436e.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
                if (componentCallbacksC0395j != null) {
                    componentCallbacksC0395j.h0(menu);
                }
            }
        }
    }

    /* renamed from: s */
    public void m2451s() {
        m2423N(4, false);
    }

    /* renamed from: t */
    public boolean m2452t(Menu menu) {
        if (this.f2436e == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f2436e.size(); i++) {
            ComponentCallbacksC0395j componentCallbacksC0395j = this.f2436e.get(i);
            if (componentCallbacksC0395j != null && componentCallbacksC0395j.j0(menu)) {
                z = true;
            }
        }
        return z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.f2446o;
        if (obj == null) {
            obj = this.f2444m;
        }
        w0.m3357a(obj, sb);
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public void m2453u() {
        m2423N(2, false);
    }

    /* renamed from: v */
    public void m2454v() {
        this.f2448q = false;
        m2423N(5, false);
    }

    /* renamed from: w */
    public void m2455w() {
        this.f2448q = false;
        m2423N(4, false);
    }

    /* renamed from: x */
    public void m2456x() {
        this.f2448q = true;
        m2423N(3, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        r6.f2434c = true;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r3 >= r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        r6.f2433b[r3].run();
        r6.f2433b[r3] = null;
        r3 = r3 + 1;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2457y() {
        C0643v c0643v;
        if (this.f2434c) {
            throw new IllegalStateException("Recursive entry to executePendingTransactions");
        }
        if (Looper.myLooper() != this.f2444m.m2204j().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of process");
        }
        boolean z = false;
        while (true) {
            synchronized (this) {
                if (this.f2432a == null || this.f2432a.size() == 0) {
                    break;
                }
                int size = this.f2432a.size();
                if (this.f2433b == null || this.f2433b.length < size) {
                    this.f2433b = new Runnable[size];
                }
                this.f2432a.toArray(this.f2433b);
                this.f2432a.clear();
                this.f2444m.m2204j().removeCallbacks(this.f2454w);
            }
            this.f2434c = false;
            z = true;
        }
        if (this.f2451t) {
            boolean z2 = false;
            for (int i = 0; i < this.f2435d.size(); i++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f2435d.get(i);
                if (componentCallbacksC0395j != null && (c0643v = componentCallbacksC0395j.f1832M) != null) {
                    z2 |= c0643v.m3258j();
                }
            }
            if (!z2) {
                this.f2451t = false;
                g0();
            }
        }
        return z;
    }

    /* renamed from: z */
    public boolean m2458z() {
        return m2457y();
    }
}

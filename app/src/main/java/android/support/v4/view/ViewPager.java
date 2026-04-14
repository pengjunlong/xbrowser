package android.support.v4.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p000.b1;
import p000.d2;
import p000.f1;
import p000.h2;
import p000.m1;
import p000.o1;
import p000.q0;
import p000.q1;
import p000.r0;
import p000.s1;
import p000.x1;
import p000.z1;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] f0 = {R.attr.layout_gravity};
    public static final Comparator<C0034d> g0 = new C0031a();
    public static final Interpolator h0 = new InterpolatorC0032b();
    public static final C0041k i0 = new C0041k();

    /* renamed from: A */
    public int f113A;

    /* renamed from: B */
    public float f114B;

    /* renamed from: C */
    public float f115C;

    /* renamed from: D */
    public float f116D;

    /* renamed from: E */
    public float f117E;

    /* renamed from: F */
    public int f118F;

    /* renamed from: G */
    public VelocityTracker f119G;

    /* renamed from: H */
    public int f120H;

    /* renamed from: I */
    public int f121I;

    /* renamed from: J */
    public int f122J;

    /* renamed from: K */
    public int f123K;

    /* renamed from: L */
    public boolean f124L;

    /* renamed from: M */
    public long f125M;

    /* renamed from: N */
    public h2 f126N;

    /* renamed from: O */
    public h2 f127O;

    /* renamed from: P */
    public boolean f128P;

    /* renamed from: Q */
    public boolean f129Q;

    /* renamed from: R */
    public int f130R;

    /* renamed from: S */
    public List<InterfaceC0037g> f131S;

    /* renamed from: T */
    public InterfaceC0037g f132T;

    /* renamed from: U */
    public InterfaceC0037g f133U;

    /* renamed from: V */
    public InterfaceC0036f f134V;

    /* renamed from: W */
    public InterfaceC0038h f135W;

    /* renamed from: a */
    public int f136a;
    public Method a0;

    /* renamed from: b */
    public final ArrayList<C0034d> f137b;
    public int b0;

    /* renamed from: c */
    public final C0034d f138c;
    public ArrayList<View> c0;

    /* renamed from: d */
    public final Rect f139d;
    public final Runnable d0;

    /* renamed from: e */
    public o1 f140e;
    public int e0;

    /* renamed from: f */
    public int f141f;

    /* renamed from: g */
    public int f142g;

    /* renamed from: h */
    public Parcelable f143h;

    /* renamed from: i */
    public ClassLoader f144i;

    /* renamed from: j */
    public Scroller f145j;

    /* renamed from: k */
    public C0039i f146k;

    /* renamed from: l */
    public int f147l;

    /* renamed from: m */
    public Drawable f148m;

    /* renamed from: n */
    public int f149n;

    /* renamed from: o */
    public int f150o;

    /* renamed from: p */
    public float f151p;

    /* renamed from: q */
    public float f152q;

    /* renamed from: r */
    public int f153r;

    /* renamed from: s */
    public boolean f154s;

    /* renamed from: t */
    public boolean f155t;

    /* renamed from: u */
    public boolean f156u;

    /* renamed from: v */
    public int f157v;

    /* renamed from: w */
    public boolean f158w;

    /* renamed from: x */
    public boolean f159x;

    /* renamed from: y */
    public int f160y;

    /* renamed from: z */
    public int f161z;

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f162a;

        /* renamed from: b */
        public int f163b;

        /* renamed from: c */
        public float f164c;

        /* renamed from: d */
        public boolean f165d;

        /* renamed from: e */
        public int f166e;

        /* renamed from: f */
        public int f167f;

        public LayoutParams() {
            super(-1, -1);
            this.f164c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f164c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f0);
            this.f163b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$a */
    public static class C0031a implements Comparator<C0034d> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0034d c0034d, C0034d c0034d2) {
            return c0034d.f170b - c0034d2.f170b;
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$b */
    public static class InterpolatorC0032b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$c */
    public class RunnableC0033c implements Runnable {
        public RunnableC0033c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m206J();
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$d */
    public static class C0034d {

        /* renamed from: a */
        public Object f169a;

        /* renamed from: b */
        public int f170b;

        /* renamed from: c */
        public boolean f171c;

        /* renamed from: d */
        public float f172d;

        /* renamed from: e */
        public float f173e;
    }

    /* renamed from: android.support.v4.view.ViewPager$e */
    public class C0035e extends b1 {
        public C0035e() {
        }

        @Override // p000.b1
        /* renamed from: d */
        public void mo240d(View view, AccessibilityEvent accessibilityEvent) {
            super.mo240d(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            d2 m906a = d2.m906a();
            m906a.m909d(m243k());
            if (accessibilityEvent.getEventType() != 4096 || ViewPager.this.f140e == null) {
                return;
            }
            m906a.m908c(ViewPager.this.f140e.mo2463d());
            m906a.m907b(ViewPager.this.f141f);
            m906a.m910e(ViewPager.this.f141f);
        }

        @Override // p000.b1
        /* renamed from: e */
        public void mo241e(View view, z1 z1Var) {
            super.mo241e(view, z1Var);
            z1Var.m3682v(ViewPager.class.getName());
            z1Var.m3683w(m243k());
            if (ViewPager.this.canScrollHorizontally(1)) {
                z1Var.m3662a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                z1Var.m3662a(8192);
            }
        }

        @Override // p000.b1
        /* renamed from: h */
        public boolean mo242h(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.mo242h(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.f141f - 1;
            } else {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.f141f + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }

        /* renamed from: k */
        public final boolean m243k() {
            return ViewPager.this.f140e != null && ViewPager.this.f140e.mo2463d() > 1;
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$f */
    public interface InterfaceC0036f {
        /* renamed from: a */
        void m244a(o1 o1Var, o1 o1Var2);
    }

    /* renamed from: android.support.v4.view.ViewPager$g */
    public interface InterfaceC0037g {
        /* renamed from: b */
        void mo245b(int i);

        /* renamed from: c */
        void mo246c(int i, float f, int i2);

        /* renamed from: d */
        void mo247d(int i);
    }

    /* renamed from: android.support.v4.view.ViewPager$h */
    public interface InterfaceC0038h {
        /* renamed from: a */
        void m248a(View view, float f);
    }

    /* renamed from: android.support.v4.view.ViewPager$i */
    public class C0039i extends DataSetObserver {
        public C0039i() {
        }

        public /* synthetic */ C0039i(ViewPager viewPager, C0031a c0031a) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m223k();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m223k();
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$j */
    public static class C0040j extends View.BaseSavedState {
        public static final Parcelable.Creator<C0040j> CREATOR = q0.m2761a(new a());

        /* renamed from: a */
        public int f176a;

        /* renamed from: b */
        public Parcelable f177b;

        /* renamed from: c */
        public ClassLoader f178c;

        /* renamed from: android.support.v4.view.ViewPager$j$a */
        public static class a implements r0<C0040j> {
            @Override // p000.r0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0040j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0040j(parcel, classLoader);
            }

            @Override // p000.r0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0040j[] newArray(int i) {
                return new C0040j[i];
            }
        }

        public C0040j(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? C0040j.class.getClassLoader() : classLoader;
            this.f176a = parcel.readInt();
            this.f177b = parcel.readParcelable(classLoader);
            this.f178c = classLoader;
        }

        public C0040j(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f176a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f176a);
            parcel.writeParcelable(this.f177b, i);
        }
    }

    /* renamed from: android.support.v4.view.ViewPager$k */
    public static class C0041k implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f162a;
            return z != layoutParams2.f162a ? z ? 1 : -1 : layoutParams.f166e - layoutParams2.f166e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f137b = new ArrayList<>();
        this.f138c = new C0034d();
        this.f139d = new Rect();
        this.f142g = -1;
        this.f143h = null;
        this.f144i = null;
        this.f151p = -3.4028235E38f;
        this.f152q = Float.MAX_VALUE;
        this.f157v = 1;
        this.f118F = -1;
        this.f128P = true;
        this.d0 = new RunnableC0033c();
        this.e0 = 0;
        m197A();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        if (this.f135W != null) {
            m229q(i != 0);
        }
        m227o(i);
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f155t != z) {
            this.f155t = z;
        }
    }

    /* renamed from: A */
    public void m197A() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f145j = new Scroller(context, h0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f113A = x1.m3485a(viewConfiguration);
        this.f120H = (int) (400.0f * f);
        this.f121I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f126N = new h2(context);
        this.f127O = new h2(context);
        this.f122J = (int) (25.0f * f);
        this.f123K = (int) (2.0f * f);
        this.f160y = (int) (f * 16.0f);
        s1.m2946h(this, new C0035e());
        if (s1.m2940b(this) == 0) {
            s1.m2947i(this, 1);
        }
    }

    /* renamed from: B */
    public boolean m198B() {
        return this.f124L;
    }

    /* renamed from: C */
    public final boolean m199C(float f, float f2) {
        return (f < ((float) this.f161z) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f161z)) && f2 < 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m200D(int i, float f, int i2) {
        int max;
        int i3;
        int left;
        if (this.f130R > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f162a) {
                    int i5 = layoutParams.f163b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            i3 = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            i3 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i3;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = max;
                    i3 = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i3;
                }
            }
        }
        m225m(i, f, i2);
        if (this.f135W != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f162a) {
                    this.f135W.m248a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f129Q = true;
    }

    /* renamed from: E */
    public final void m201E(MotionEvent motionEvent) {
        int m2214b = m1.m2214b(motionEvent);
        if (m1.m2216d(motionEvent, m2214b) == this.f118F) {
            int i = m2214b == 0 ? 1 : 0;
            this.f114B = m1.m2217e(motionEvent, i);
            this.f118F = m1.m2216d(motionEvent, i);
            VelocityTracker velocityTracker = this.f119G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: F */
    public boolean m202F() {
        int i = this.f141f;
        if (i <= 0) {
            return false;
        }
        m212P(i - 1, true);
        return true;
    }

    /* renamed from: G */
    public boolean m203G() {
        o1 o1Var = this.f140e;
        if (o1Var == null || this.f141f >= o1Var.mo2463d() - 1) {
            return false;
        }
        m212P(this.f141f + 1, true);
        return true;
    }

    /* renamed from: H */
    public final boolean m204H(int i) {
        if (this.f137b.size() == 0) {
            this.f129Q = false;
            m200D(0, 0.0f, 0);
            if (this.f129Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C0034d m237y = m237y();
        int clientWidth = getClientWidth();
        int i2 = this.f147l;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = m237y.f170b;
        float f2 = ((i / f) - m237y.f173e) / (m237y.f172d + (i2 / f));
        this.f129Q = false;
        m200D(i4, f2, (int) (i3 * f2));
        if (this.f129Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: I */
    public final boolean m205I(float f) {
        boolean z;
        float f2 = this.f114B - f;
        this.f114B = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f151p * clientWidth;
        float f4 = this.f152q * clientWidth;
        C0034d c0034d = this.f137b.get(0);
        ArrayList<C0034d> arrayList = this.f137b;
        boolean z2 = true;
        C0034d c0034d2 = arrayList.get(arrayList.size() - 1);
        if (c0034d.f170b != 0) {
            f3 = c0034d.f173e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c0034d2.f170b != this.f140e.mo2463d() - 1) {
            f4 = c0034d2.f173e * clientWidth;
            z2 = false;
        }
        if (scrollX < f3) {
            r4 = z ? this.f126N.m1428d(Math.abs(f3 - scrollX) / clientWidth) : false;
            scrollX = f3;
        } else if (scrollX > f4) {
            r4 = z2 ? this.f127O.m1428d(Math.abs(scrollX - f4) / clientWidth) : false;
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f114B += scrollX - i;
        scrollTo(i, getScrollY());
        m204H(i);
        return r4;
    }

    /* renamed from: J */
    public void m206J() {
        m207K(this.f141f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x00d7, code lost:
    
        if (r11 >= 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00e5, code lost:
    
        if (r11 >= 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r10 == r11) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (r11 >= 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f0, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
    
        r10 = r17.f137b.get(r11);
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m207K(int i) {
        int i2;
        C0034d c0034d;
        String hexString;
        C0034d c0034d2;
        C0034d m236x;
        C0034d c0034d3;
        int i3 = this.f141f;
        if (i3 != i) {
            i2 = i3 < i ? 66 : 17;
            c0034d = m238z(this.f141f);
            this.f141f = i;
        } else {
            i2 = 2;
            c0034d = null;
        }
        if (this.f140e == null) {
            m216T();
            return;
        }
        if (this.f156u) {
            m216T();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f140e.m2475p(this);
        int i4 = this.f157v;
        int max = Math.max(0, this.f141f - i4);
        int mo2463d = this.f140e.mo2463d();
        int min = Math.min(mo2463d - 1, this.f141f + i4);
        if (mo2463d != this.f136a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f136a + ", found: " + mo2463d + " Pager id: " + hexString + " Pager class: " + ViewPager.class + " Problematic adapter: " + this.f140e.getClass());
        }
        int i5 = 0;
        while (true) {
            if (i5 >= this.f137b.size()) {
                break;
            }
            c0034d2 = this.f137b.get(i5);
            int i6 = c0034d2.f170b;
            int i7 = this.f141f;
            if (i6 < i7) {
                i5++;
            }
        }
        c0034d2 = null;
        if (c0034d2 == null && mo2463d > 0) {
            c0034d2 = m217e(this.f141f, i5);
        }
        if (c0034d2 != null) {
            int i8 = i5 - 1;
            C0034d c0034d4 = i8 >= 0 ? this.f137b.get(i8) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c0034d2.f172d) + (getPaddingLeft() / clientWidth);
            float f = 0.0f;
            for (int i9 = this.f141f - 1; i9 >= 0; i9--) {
                if (f >= paddingLeft && i9 < max) {
                    if (c0034d4 == null) {
                        break;
                    }
                    if (i9 == c0034d4.f170b && !c0034d4.f171c) {
                        this.f137b.remove(i8);
                        this.f140e.mo2460a(this, i9, c0034d4.f169a);
                        i8--;
                        i5--;
                    }
                } else if (c0034d4 == null || i9 != c0034d4.f170b) {
                    f += m217e(i9, i8 + 1).f172d;
                    i5++;
                } else {
                    f += c0034d4.f172d;
                    i8--;
                }
                c0034d4 = c0034d3;
            }
            float f2 = c0034d2.f172d;
            int i10 = i5 + 1;
            if (f2 < 2.0f) {
                C0034d c0034d5 = i10 < this.f137b.size() ? this.f137b.get(i10) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i11 = this.f141f;
                while (true) {
                    i11++;
                    if (i11 >= mo2463d) {
                        break;
                    }
                    if (f2 >= paddingRight && i11 > min) {
                        if (c0034d5 == null) {
                            break;
                        }
                        if (i11 == c0034d5.f170b && !c0034d5.f171c) {
                            this.f137b.remove(i10);
                            this.f140e.mo2460a(this, i11, c0034d5.f169a);
                            if (i10 < this.f137b.size()) {
                            }
                        }
                    } else if (c0034d5 == null || i11 != c0034d5.f170b) {
                        C0034d m217e = m217e(i11, i10);
                        i10++;
                        f2 += m217e.f172d;
                        c0034d5 = i10 < this.f137b.size() ? this.f137b.get(i10) : null;
                    } else {
                        f2 += c0034d5.f172d;
                        i10++;
                        if (i10 < this.f137b.size()) {
                        }
                    }
                }
            }
            m220h(c0034d2, i5, c0034d);
        }
        this.f140e.m2473n(this, this.f141f, c0034d2 != null ? c0034d2.f169a : null);
        this.f140e.m2462c(this);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.f167f = i12;
            if (!layoutParams.f162a && layoutParams.f164c == 0.0f && (m236x = m236x(childAt)) != null) {
                layoutParams.f164c = m236x.f172d;
                layoutParams.f166e = m236x.f170b;
            }
        }
        m216T();
        if (hasFocus()) {
            View findFocus = findFocus();
            C0034d m235w = findFocus != null ? m235w(findFocus) : null;
            if (m235w == null || m235w.f170b != this.f141f) {
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt2 = getChildAt(i13);
                    C0034d m236x2 = m236x(childAt2);
                    if (m236x2 != null && m236x2.f170b == this.f141f && childAt2.requestFocus(i2)) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: L */
    public final void m208L(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f137b.isEmpty()) {
            C0034d m238z = m238z(this.f141f);
            int min = (int) ((m238z != null ? Math.min(m238z.f173e, this.f152q) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m222j(false);
                scrollTo(min, getScrollY());
                return;
            }
            return;
        }
        int scrollX = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        scrollTo(scrollX, getScrollY());
        if (this.f145j.isFinished()) {
            return;
        }
        this.f145j.startScroll(scrollX, 0, (int) (m238z(this.f141f).f173e * i), 0, this.f145j.getDuration() - this.f145j.timePassed());
    }

    /* renamed from: M */
    public final void m209M() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f162a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: N */
    public final void m210N(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: O */
    public final void m211O(int i, boolean z, int i2, boolean z2) {
        C0034d m238z = m238z(i);
        int clientWidth = m238z != null ? (int) (getClientWidth() * Math.max(this.f151p, Math.min(m238z.f173e, this.f152q))) : 0;
        if (z) {
            m215S(clientWidth, 0, i2);
            if (z2) {
                m226n(i);
                return;
            }
            return;
        }
        if (z2) {
            m226n(i);
        }
        m222j(false);
        scrollTo(clientWidth, 0);
        m204H(clientWidth);
    }

    /* renamed from: P */
    public void m212P(int i, boolean z) {
        this.f156u = false;
        m213Q(i, z, false);
    }

    /* renamed from: Q */
    public void m213Q(int i, boolean z, boolean z2) {
        m214R(i, z, z2, 0);
    }

    /* renamed from: R */
    public void m214R(int i, boolean z, boolean z2, int i2) {
        o1 o1Var = this.f140e;
        if (o1Var == null || o1Var.mo2463d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f141f == i && this.f137b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f140e.mo2463d()) {
            i = this.f140e.mo2463d() - 1;
        }
        int i3 = this.f157v;
        int i4 = this.f141f;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f137b.size(); i5++) {
                this.f137b.get(i5).f171c = true;
            }
        }
        boolean z3 = this.f141f != i;
        if (!this.f128P) {
            m207K(i);
            m211O(i, z, i2, z3);
        } else {
            this.f141f = i;
            if (z3) {
                m226n(i);
            }
            requestLayout();
        }
    }

    /* renamed from: S */
    public void m215S(int i, int i2, int i3) {
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            m222j(false);
            m206J();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i6 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i6;
        float m228p = f2 + (m228p(Math.min(1.0f, (Math.abs(i4) * 1.0f) / f)) * f2);
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(m228p / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i4) / ((f * this.f140e.m2465f(this.f141f)) + this.f147l)) + 1.0f) * 100.0f);
        }
        this.f145j.startScroll(scrollX, scrollY, i4, i5, Math.min(abs, 600));
        s1.m2944f(this);
    }

    /* renamed from: T */
    public final void m216T() {
        if (this.b0 != 0) {
            ArrayList<View> arrayList = this.c0;
            if (arrayList == null) {
                this.c0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.c0.add(getChildAt(i));
            }
            Collections.sort(this.c0, i0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0034d m236x;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (m236x = m236x(childAt)) != null && m236x.f170b == this.f141f) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C0034d m236x;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (m236x = m236x(childAt)) != null && m236x.f170b == this.f141f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean z = layoutParams2.f162a | false;
        layoutParams2.f162a = z;
        if (!this.f154s) {
            super.addView(view, i, layoutParams);
        } else {
            if (layoutParams2 != null && z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f165d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f140e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f151p)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f152q));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f145j.isFinished() || !this.f145j.computeScrollOffset()) {
            m222j(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f145j.getCurrX();
        int currY = this.f145j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m204H(currX)) {
                this.f145j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        s1.m2944f(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m232t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0034d m236x;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (m236x = m236x(childAt)) != null && m236x.f170b == this.f141f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o1 o1Var;
        super.draw(canvas);
        int m2942d = s1.m2942d(this);
        boolean z = false;
        if (m2942d == 0 || (m2942d == 1 && (o1Var = this.f140e) != null && o1Var.mo2463d() > 1)) {
            if (!this.f126N.m1427c()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f151p * width);
                this.f126N.m1430f(height, width);
                z = false | this.f126N.m1425a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f127O.m1427c()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f152q + 1.0f)) * width2);
                this.f127O.m1430f(height2, width2);
                z |= this.f127O.m1425a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f126N.m1426b();
            this.f127O.m1426b();
        }
        if (z) {
            s1.m2944f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f148m;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: e */
    public C0034d m217e(int i, int i2) {
        C0034d c0034d = new C0034d();
        c0034d.f170b = i;
        c0034d.f169a = this.f140e.mo2466g(this, i);
        c0034d.f172d = this.f140e.m2465f(i);
        if (i2 < 0 || i2 >= this.f137b.size()) {
            this.f137b.add(c0034d);
        } else {
            this.f137b.add(i2, c0034d);
        }
        return c0034d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ca  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m218f(int i) {
        boolean z;
        View findNextFocus;
        boolean m203G;
        View findFocus = findFocus();
        boolean z2 = false;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    }
                    if (parent == this) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            if (findNextFocus != null || findNextFocus == findFocus) {
                if (i != 17 || i == 1) {
                    z2 = m202F();
                } else if (i == 66 || i == 2) {
                    z2 = m203G();
                }
            } else if (i == 17) {
                int i2 = m234v(this.f139d, findNextFocus).left;
                int i3 = m234v(this.f139d, findFocus).left;
                if (findFocus != null && i2 >= i3) {
                    m203G = m202F();
                    z2 = m203G;
                }
                m203G = findNextFocus.requestFocus();
                z2 = m203G;
            } else if (i == 66) {
                int i4 = m234v(this.f139d, findNextFocus).left;
                int i5 = m234v(this.f139d, findFocus).left;
                if (findFocus != null && i4 <= i5) {
                    m203G = m203G();
                    z2 = m203G;
                }
                m203G = findNextFocus.requestFocus();
                z2 = m203G;
            }
            if (z2) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z2;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        if (findNextFocus != null) {
        }
        if (i != 17) {
        }
        z2 = m202F();
        if (z2) {
        }
        return z2;
    }

    /* renamed from: g */
    public boolean m219g() {
        if (this.f158w) {
            return false;
        }
        this.f124L = true;
        setScrollState(1);
        this.f114B = 0.0f;
        this.f116D = 0.0f;
        VelocityTracker velocityTracker = this.f119G;
        if (velocityTracker == null) {
            this.f119G = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f119G.addMovement(obtain);
        obtain.recycle();
        this.f125M = uptimeMillis;
        return true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public o1 getAdapter() {
        return this.f140e;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.b0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.c0.get(i2).getLayoutParams()).f167f;
    }

    public int getCurrentItem() {
        return this.f141f;
    }

    public int getOffscreenPageLimit() {
        return this.f157v;
    }

    public int getPageMargin() {
        return this.f147l;
    }

    /* renamed from: h */
    public final void m220h(C0034d c0034d, int i, C0034d c0034d2) {
        int i2;
        int i3;
        C0034d c0034d3;
        C0034d c0034d4;
        int mo2463d = this.f140e.mo2463d();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f147l / clientWidth : 0.0f;
        if (c0034d2 != null) {
            int i4 = c0034d2.f170b;
            int i5 = c0034d.f170b;
            if (i4 < i5) {
                int i6 = 0;
                float f2 = c0034d2.f173e + c0034d2.f172d + f;
                while (true) {
                    i4++;
                    if (i4 > c0034d.f170b || i6 >= this.f137b.size()) {
                        break;
                    }
                    while (true) {
                        c0034d4 = this.f137b.get(i6);
                        if (i4 <= c0034d4.f170b || i6 >= this.f137b.size() - 1) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    while (i4 < c0034d4.f170b) {
                        f2 += this.f140e.m2465f(i4) + f;
                        i4++;
                    }
                    c0034d4.f173e = f2;
                    f2 += c0034d4.f172d + f;
                }
            } else if (i4 > i5) {
                int size = this.f137b.size() - 1;
                float f3 = c0034d2.f173e;
                while (true) {
                    i4--;
                    if (i4 < c0034d.f170b || size < 0) {
                        break;
                    }
                    while (true) {
                        c0034d3 = this.f137b.get(size);
                        if (i4 >= c0034d3.f170b || size <= 0) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    while (i4 > c0034d3.f170b) {
                        f3 -= this.f140e.m2465f(i4) + f;
                        i4--;
                    }
                    f3 -= c0034d3.f172d + f;
                    c0034d3.f173e = f3;
                }
            }
        }
        int size2 = this.f137b.size();
        float f4 = c0034d.f173e;
        int i7 = c0034d.f170b;
        int i8 = i7 - 1;
        this.f151p = i7 == 0 ? f4 : -3.4028235E38f;
        int i9 = mo2463d - 1;
        this.f152q = c0034d.f170b == i9 ? (c0034d.f173e + c0034d.f172d) - 1.0f : Float.MAX_VALUE;
        int i10 = i - 1;
        while (i10 >= 0) {
            C0034d c0034d5 = this.f137b.get(i10);
            while (true) {
                i3 = c0034d5.f170b;
                if (i8 <= i3) {
                    break;
                }
                f4 -= this.f140e.m2465f(i8) + f;
                i8--;
            }
            f4 -= c0034d5.f172d + f;
            c0034d5.f173e = f4;
            if (i3 == 0) {
                this.f151p = f4;
            }
            i10--;
            i8--;
        }
        float f5 = c0034d.f173e + c0034d.f172d + f;
        int i11 = c0034d.f170b + 1;
        int i12 = i + 1;
        while (i12 < size2) {
            C0034d c0034d6 = this.f137b.get(i12);
            while (true) {
                i2 = c0034d6.f170b;
                if (i11 >= i2) {
                    break;
                }
                f5 += this.f140e.m2465f(i11) + f;
                i11++;
            }
            if (i2 == i9) {
                this.f152q = (c0034d6.f172d + f5) - 1.0f;
            }
            c0034d6.f173e = f5;
            f5 += c0034d6.f172d + f;
            i12++;
            i11++;
        }
    }

    /* renamed from: i */
    public boolean m221i(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m221i(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && s1.m2939a(view, -i);
    }

    /* renamed from: j */
    public final void m222j(boolean z) {
        boolean z2 = this.e0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f145j.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f145j.getCurrX();
            int currY = this.f145j.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (currX != scrollX) {
                    m204H(currX);
                }
            }
        }
        this.f156u = false;
        for (int i = 0; i < this.f137b.size(); i++) {
            C0034d c0034d = this.f137b.get(i);
            if (c0034d.f171c) {
                c0034d.f171c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                s1.m2945g(this, this.d0);
            } else {
                this.d0.run();
            }
        }
    }

    /* renamed from: k */
    public void m223k() {
        int mo2463d = this.f140e.mo2463d();
        this.f136a = mo2463d;
        boolean z = this.f137b.size() < (this.f157v * 2) + 1 && this.f137b.size() < mo2463d;
        int i = this.f141f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f137b.size()) {
            C0034d c0034d = this.f137b.get(i2);
            int m2464e = this.f140e.m2464e(c0034d.f169a);
            if (m2464e != -1) {
                if (m2464e == -2) {
                    this.f137b.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f140e.m2475p(this);
                        z2 = true;
                    }
                    this.f140e.mo2460a(this, c0034d.f170b, c0034d.f169a);
                    int i3 = this.f141f;
                    if (i3 == c0034d.f170b) {
                        i = Math.max(0, Math.min(i3, mo2463d - 1));
                    }
                } else {
                    int i4 = c0034d.f170b;
                    if (i4 != m2464e) {
                        if (i4 == this.f141f) {
                            i = m2464e;
                        }
                        c0034d.f170b = m2464e;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f140e.m2462c(this);
        }
        Collections.sort(this.f137b, g0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i5).getLayoutParams();
                if (!layoutParams.f162a) {
                    layoutParams.f164c = 0.0f;
                }
            }
            m213Q(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: l */
    public final int m224l(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f122J || Math.abs(i2) <= this.f120H) {
            i = (int) (i + f + (i >= this.f141f ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f137b.size() <= 0) {
            return i;
        }
        return Math.max(this.f137b.get(0).f170b, Math.min(i, this.f137b.get(r4.size() - 1).f170b));
    }

    /* renamed from: m */
    public final void m225m(int i, float f, int i2) {
        InterfaceC0037g interfaceC0037g = this.f132T;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo246c(i, f, i2);
        }
        List<InterfaceC0037g> list = this.f131S;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                InterfaceC0037g interfaceC0037g2 = this.f131S.get(i3);
                if (interfaceC0037g2 != null) {
                    interfaceC0037g2.mo246c(i, f, i2);
                }
            }
        }
        InterfaceC0037g interfaceC0037g3 = this.f133U;
        if (interfaceC0037g3 != null) {
            interfaceC0037g3.mo246c(i, f, i2);
        }
    }

    /* renamed from: n */
    public final void m226n(int i) {
        InterfaceC0037g interfaceC0037g = this.f132T;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo245b(i);
        }
        List<InterfaceC0037g> list = this.f131S;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0037g interfaceC0037g2 = this.f131S.get(i2);
                if (interfaceC0037g2 != null) {
                    interfaceC0037g2.mo245b(i);
                }
            }
        }
        InterfaceC0037g interfaceC0037g3 = this.f133U;
        if (interfaceC0037g3 != null) {
            interfaceC0037g3.mo245b(i);
        }
    }

    /* renamed from: o */
    public final void m227o(int i) {
        InterfaceC0037g interfaceC0037g = this.f132T;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo247d(i);
        }
        List<InterfaceC0037g> list = this.f131S;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0037g interfaceC0037g2 = this.f131S.get(i2);
                if (interfaceC0037g2 != null) {
                    interfaceC0037g2.mo247d(i);
                }
            }
        }
        InterfaceC0037g interfaceC0037g3 = this.f133U;
        if (interfaceC0037g3 != null) {
            interfaceC0037g3.mo247d(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f128P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.d0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f147l <= 0 || this.f148m == null || this.f137b.size() <= 0 || this.f140e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.f147l / width;
        int i = 0;
        C0034d c0034d = this.f137b.get(0);
        float f4 = c0034d.f173e;
        int size = this.f137b.size();
        int i2 = c0034d.f170b;
        int i3 = this.f137b.get(size - 1).f170b;
        while (i2 < i3) {
            while (i2 > c0034d.f170b && i < size) {
                i++;
                c0034d = this.f137b.get(i);
            }
            if (i2 == c0034d.f170b) {
                float f5 = c0034d.f173e;
                float f6 = c0034d.f172d;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                float m2465f = this.f140e.m2465f(i2);
                f = (f4 + m2465f) * width;
                f4 += m2465f + f3;
            }
            int i4 = this.f147l;
            if (i4 + f > scrollX) {
                f2 = f3;
                this.f148m.setBounds((int) f, this.f149n, (int) (i4 + f + 0.5f), this.f150o);
                this.f148m.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + r2) {
                return;
            }
            i2++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.f158w = false;
            this.f159x = false;
            this.f118F = -1;
            VelocityTracker velocityTracker = this.f119G;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f119G = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f158w) {
                return true;
            }
            if (this.f159x) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f116D = x;
            this.f114B = x;
            float y = motionEvent.getY();
            this.f117E = y;
            this.f115C = y;
            this.f118F = m1.m2216d(motionEvent, 0);
            this.f159x = false;
            this.f145j.computeScrollOffset();
            if (this.e0 != 2 || Math.abs(this.f145j.getFinalX() - this.f145j.getCurrX()) <= this.f123K) {
                m222j(false);
                this.f158w = false;
            } else {
                this.f145j.abortAnimation();
                this.f156u = false;
                m206J();
                this.f158w = true;
                m210N(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f118F;
            if (i != -1) {
                int m2213a = m1.m2213a(motionEvent, i);
                float m2217e = m1.m2217e(motionEvent, m2213a);
                float f = m2217e - this.f114B;
                float abs = Math.abs(f);
                float m2218f = m1.m2218f(motionEvent, m2213a);
                float abs2 = Math.abs(m2218f - this.f117E);
                if (f != 0.0f && !m199C(this.f114B, f) && m221i(this, false, (int) f, (int) m2217e, (int) m2218f)) {
                    this.f114B = m2217e;
                    this.f115C = m2218f;
                    this.f159x = true;
                    return false;
                }
                if (abs > this.f113A && abs * 0.5f > abs2) {
                    this.f158w = true;
                    m210N(true);
                    setScrollState(1);
                    this.f114B = f > 0.0f ? this.f116D + this.f113A : this.f116D - this.f113A;
                    this.f115C = m2218f;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > this.f113A) {
                    this.f159x = true;
                }
                if (this.f158w && m205I(m2217e)) {
                    s1.m2944f(this);
                }
            }
        } else if (action == 6) {
            m201E(motionEvent);
        }
        if (this.f119G == null) {
            this.f119G = VelocityTracker.obtain();
        }
        this.f119G.addMovement(motionEvent);
        return this.f158w;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C0034d m236x;
        int max;
        int i5;
        int max2;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f162a) {
                    int i11 = layoutParams.f163b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            i5 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            i5 = paddingLeft;
                        } else {
                            max = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 == 16) {
                            if (i13 == 48) {
                                i6 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                i6 = paddingTop;
                            } else {
                                max2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                            i9++;
                            paddingTop = i6;
                            paddingLeft = i5;
                        } else {
                            max2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i6 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = i6;
                        paddingLeft = i5;
                    } else {
                        max = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i5 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i6 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, paddingTop + childAt.getMeasuredHeight());
                    i9++;
                    paddingTop = i6;
                    paddingLeft = i5;
                }
            }
        }
        int i17 = (i7 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f162a && (m236x = m236x(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (m236x.f173e * f)) + paddingLeft;
                    if (layoutParams2.f165d) {
                        layoutParams2.f165d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f164c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f149n = paddingTop;
        this.f150o = i8 - paddingBottom;
        this.f130R = i9;
        if (this.f128P) {
            z2 = false;
            m211O(this.f141f, false, 0, false);
        } else {
            z2 = false;
        }
        this.f128P = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f161z = Math.min(measuredWidth / 10, this.f160y);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f162a) {
                int i8 = layoutParams2.f163b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                boolean z2 = i10 == 48 || i10 == 80;
                if (i9 != 3 && i9 != 5) {
                    z = false;
                }
                int i11 = Integer.MIN_VALUE;
                if (z2) {
                    i11 = 1073741824;
                } else if (z) {
                    i3 = 1073741824;
                    i4 = ((ViewGroup.LayoutParams) layoutParams2).width;
                    if (i4 == -2) {
                        if (i4 == -1) {
                            i4 = paddingLeft;
                        }
                        i11 = 1073741824;
                    } else {
                        i4 = paddingLeft;
                    }
                    i5 = ((ViewGroup.LayoutParams) layoutParams2).height;
                    if (i5 != -2) {
                        i5 = measuredHeight;
                        i7 = i3;
                    } else if (i5 == -1) {
                        i5 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                    if (!z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i3 = Integer.MIN_VALUE;
                i4 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i4 == -2) {
                }
                i5 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i5 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (!z2) {
                }
            }
            i6++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f153r = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f154s = true;
        m206J();
        this.f154s = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f162a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f164c), 1073741824), this.f153r);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C0034d m236x;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (m236x = m236x(childAt)) != null && m236x.f170b == this.f141f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0040j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0040j c0040j = (C0040j) parcelable;
        super.onRestoreInstanceState(c0040j.getSuperState());
        o1 o1Var = this.f140e;
        if (o1Var != null) {
            o1Var.m2470k(c0040j.f177b, c0040j.f178c);
            m213Q(c0040j.f176a, false, true);
        } else {
            this.f142g = c0040j.f176a;
            this.f143h = c0040j.f177b;
            this.f144i = c0040j.f178c;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0040j c0040j = new C0040j(super.onSaveInstanceState());
        c0040j.f176a = this.f141f;
        o1 o1Var = this.f140e;
        if (o1Var != null) {
            c0040j.f177b = o1Var.m2471l();
        }
        return c0040j;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f147l;
            m208L(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0157  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        o1 o1Var;
        int m2216d;
        if (this.f124L) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (o1Var = this.f140e) == null || o1Var.mo2463d() == 0) {
            return false;
        }
        if (this.f119G == null) {
            this.f119G = VelocityTracker.obtain();
        }
        this.f119G.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f158w) {
                        int m2213a = m1.m2213a(motionEvent, this.f118F);
                        float m2217e = m1.m2217e(motionEvent, m2213a);
                        float abs = Math.abs(m2217e - this.f114B);
                        float m2218f = m1.m2218f(motionEvent, m2213a);
                        float abs2 = Math.abs(m2218f - this.f115C);
                        if (abs > this.f113A && abs > abs2) {
                            this.f158w = true;
                            m210N(true);
                            float f = this.f116D;
                            this.f114B = m2217e - f > 0.0f ? f + this.f113A : f - this.f113A;
                            this.f115C = m2218f;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                    if (this.f158w) {
                        z = false | m205I(m1.m2217e(motionEvent, m1.m2213a(motionEvent, this.f118F)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int m2214b = m1.m2214b(motionEvent);
                        this.f114B = m1.m2217e(motionEvent, m2214b);
                        m2216d = m1.m2216d(motionEvent, m2214b);
                    } else if (action == 6) {
                        m201E(motionEvent);
                        this.f114B = m1.m2217e(motionEvent, m1.m2213a(motionEvent, this.f118F));
                    }
                } else if (this.f158w) {
                    m211O(this.f141f, true, 0, false);
                    this.f118F = -1;
                    m230r();
                    z = this.f126N.m1429e() | this.f127O.m1429e();
                }
            } else if (this.f158w) {
                VelocityTracker velocityTracker = this.f119G;
                velocityTracker.computeCurrentVelocity(1000, this.f121I);
                int m2762a = (int) q1.m2762a(velocityTracker, this.f118F);
                this.f156u = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0034d m237y = m237y();
                m214R(m224l(m237y.f170b, ((scrollX / clientWidth) - m237y.f173e) / m237y.f172d, m2762a, (int) (m1.m2217e(motionEvent, m1.m2213a(motionEvent, this.f118F)) - this.f116D)), true, true, m2762a);
                this.f118F = -1;
                m230r();
                z = this.f126N.m1429e() | this.f127O.m1429e();
            }
            if (z) {
                s1.m2944f(this);
            }
            return true;
        }
        this.f145j.abortAnimation();
        this.f156u = false;
        m206J();
        float x = motionEvent.getX();
        this.f116D = x;
        this.f114B = x;
        float y = motionEvent.getY();
        this.f117E = y;
        this.f115C = y;
        m2216d = m1.m2216d(motionEvent, 0);
        this.f118F = m2216d;
        if (z) {
        }
        return true;
    }

    /* renamed from: p */
    public float m228p(float f) {
        Double.isNaN(f - 0.5f);
        return (float) Math.sin((float) (r0 * 0.4712389167638204d));
    }

    /* renamed from: q */
    public final void m229q(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            s1.m2948j(getChildAt(i), z ? 2 : 0, null);
        }
    }

    /* renamed from: r */
    public final void m230r() {
        this.f158w = false;
        this.f159x = false;
        VelocityTracker velocityTracker = this.f119G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f119G = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f154s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: s */
    public void m231s() {
        if (!this.f124L) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        VelocityTracker velocityTracker = this.f119G;
        velocityTracker.computeCurrentVelocity(1000, this.f121I);
        int m2762a = (int) q1.m2762a(velocityTracker, this.f118F);
        this.f156u = true;
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        C0034d m237y = m237y();
        m214R(m224l(m237y.f170b, ((scrollX / clientWidth) - m237y.f173e) / m237y.f172d, m2762a, (int) (this.f114B - this.f116D)), true, true, m2762a);
        m230r();
        this.f124L = false;
    }

    public void setAdapter(o1 o1Var) {
        o1 o1Var2 = this.f140e;
        if (o1Var2 != null) {
            o1Var2.m2476q(this.f146k);
            this.f140e.m2475p(this);
            for (int i = 0; i < this.f137b.size(); i++) {
                C0034d c0034d = this.f137b.get(i);
                this.f140e.mo2460a(this, c0034d.f170b, c0034d.f169a);
            }
            this.f140e.m2462c(this);
            this.f137b.clear();
            m209M();
            this.f141f = 0;
            scrollTo(0, 0);
        }
        o1 o1Var3 = this.f140e;
        this.f140e = o1Var;
        this.f136a = 0;
        if (o1Var != null) {
            C0031a c0031a = null;
            if (this.f146k == null) {
                this.f146k = new C0039i(this, c0031a);
            }
            this.f140e.m2469j(this.f146k);
            this.f156u = false;
            boolean z = this.f128P;
            this.f128P = true;
            this.f136a = this.f140e.mo2463d();
            if (this.f142g >= 0) {
                this.f140e.m2470k(this.f143h, this.f144i);
                m213Q(this.f142g, false, true);
                this.f142g = -1;
                this.f143h = null;
                this.f144i = null;
            } else if (z) {
                requestLayout();
            } else {
                m206J();
            }
        }
        InterfaceC0036f interfaceC0036f = this.f134V;
        if (interfaceC0036f == null || o1Var3 == o1Var) {
            return;
        }
        interfaceC0036f.m244a(o1Var3, o1Var);
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.a0 == null) {
                try {
                    this.a0 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e("ViewPager", "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.a0.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e("ViewPager", "Error changing children drawing order", e2);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.f156u = false;
        m213Q(i, !this.f128P, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f157v) {
            this.f157v = i;
            m206J();
        }
    }

    public void setOnAdapterChangeListener(InterfaceC0036f interfaceC0036f) {
        this.f134V = interfaceC0036f;
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC0037g interfaceC0037g) {
        this.f132T = interfaceC0037g;
    }

    public void setPageMargin(int i) {
        int i2 = this.f147l;
        this.f147l = i;
        int width = getWidth();
        m208L(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f148m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    /* renamed from: t */
    public boolean m232t(KeyEvent keyEvent) {
        int i;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                i = 17;
            } else if (keyCode == 22) {
                i = 66;
            } else if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (f1.m1145b(keyEvent)) {
                    i = 2;
                } else if (f1.m1144a(keyEvent, 1)) {
                    return m218f(1);
                }
            }
            return m218f(i);
        }
        return false;
    }

    /* renamed from: u */
    public void m233u(float f) {
        if (!this.f124L) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        this.f114B += f;
        float scrollX = getScrollX() - f;
        float clientWidth = getClientWidth();
        float f2 = this.f151p * clientWidth;
        float f3 = this.f152q * clientWidth;
        C0034d c0034d = this.f137b.get(0);
        C0034d c0034d2 = this.f137b.get(r4.size() - 1);
        if (c0034d.f170b != 0) {
            f2 = c0034d.f173e * clientWidth;
        }
        if (c0034d2.f170b != this.f140e.mo2463d() - 1) {
            f3 = c0034d2.f173e * clientWidth;
        }
        if (scrollX < f2) {
            scrollX = f2;
        } else if (scrollX > f3) {
            scrollX = f3;
        }
        int i = (int) scrollX;
        this.f114B += scrollX - i;
        scrollTo(i, getScrollY());
        m204H(i);
        MotionEvent obtain = MotionEvent.obtain(this.f125M, SystemClock.uptimeMillis(), 2, this.f114B, 0.0f, 0);
        this.f119G.addMovement(obtain);
        obtain.recycle();
    }

    /* renamed from: v */
    public final Rect m234v(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f148m;
    }

    /* renamed from: w */
    public C0034d m235w(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m236x(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: x */
    public C0034d m236x(View view) {
        for (int i = 0; i < this.f137b.size(); i++) {
            C0034d c0034d = this.f137b.get(i);
            if (this.f140e.mo2467h(view, c0034d.f169a)) {
                return c0034d;
            }
        }
        return null;
    }

    /* renamed from: y */
    public final C0034d m237y() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f147l / clientWidth : 0.0f;
        C0034d c0034d = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.f137b.size()) {
            C0034d c0034d2 = this.f137b.get(i3);
            if (!z && c0034d2.f170b != (i = i2 + 1)) {
                c0034d2 = this.f138c;
                c0034d2.f173e = f + f3 + f2;
                c0034d2.f170b = i;
                c0034d2.f172d = this.f140e.m2465f(i);
                i3--;
            }
            f = c0034d2.f173e;
            float f4 = c0034d2.f172d + f + f2;
            if (!z && scrollX < f) {
                return c0034d;
            }
            if (scrollX < f4 || i3 == this.f137b.size() - 1) {
                return c0034d2;
            }
            i2 = c0034d2.f170b;
            f3 = c0034d2.f172d;
            i3++;
            c0034d = c0034d2;
            z = false;
        }
        return c0034d;
    }

    /* renamed from: z */
    public C0034d m238z(int i) {
        for (int i2 = 0; i2 < this.f137b.size(); i2++) {
            C0034d c0034d = this.f137b.get(i2);
            if (c0034d.f170b == i) {
                return c0034d;
            }
        }
        return null;
    }
}

package com.mmbox.widget.swiperefresh;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import p000.gd;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup {

    /* renamed from: C */
    public static final int[] f480C = {R.attr.enabled};

    /* renamed from: D */
    public static int f481D = 3;

    /* renamed from: A */
    public final Animation f482A;

    /* renamed from: B */
    public final Animation f483B;

    /* renamed from: a */
    public InterfaceC0111h f484a;

    /* renamed from: b */
    public boolean f485b;

    /* renamed from: c */
    public float f486c;

    /* renamed from: d */
    public int f487d;

    /* renamed from: e */
    public int f488e;

    /* renamed from: f */
    public boolean f489f;

    /* renamed from: g */
    public boolean f490g;

    /* renamed from: h */
    public boolean f491h;

    /* renamed from: i */
    public final DecelerateInterpolator f492i;

    /* renamed from: j */
    public CircleImageView f493j;

    /* renamed from: k */
    public int f494k;

    /* renamed from: l */
    public int f495l;

    /* renamed from: m */
    public float f496m;

    /* renamed from: n */
    public int f497n;

    /* renamed from: o */
    public gd f498o;

    /* renamed from: p */
    public Animation f499p;

    /* renamed from: q */
    public Animation f500q;

    /* renamed from: r */
    public Animation f501r;

    /* renamed from: s */
    public Animation.AnimationListener f502s;

    /* renamed from: t */
    public float f503t;

    /* renamed from: u */
    public boolean f504u;

    /* renamed from: v */
    public int f505v;

    /* renamed from: w */
    public int f506w;

    /* renamed from: x */
    public boolean f507x;

    /* renamed from: y */
    public Animation.AnimationListener f508y;

    /* renamed from: z */
    public float f509z;

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$a */
    public class AnimationAnimationListenerC0104a implements Animation.AnimationListener {
        public AnimationAnimationListenerC0104a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (SwipeRefreshLayout.this.f485b) {
                SwipeRefreshLayout.this.f498o.setAlpha(255);
                SwipeRefreshLayout.this.f498o.start();
                if (SwipeRefreshLayout.this.f504u && SwipeRefreshLayout.this.f484a != null) {
                    SwipeRefreshLayout.this.f484a.mo615a();
                }
            } else {
                SwipeRefreshLayout.this.m612x();
            }
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.f488e = swipeRefreshLayout.f493j.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$b */
    public class C0105b extends Animation {
        public C0105b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$c */
    public class C0106c extends Animation {
        public C0106c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$d */
    public class AnimationAnimationListenerC0107d implements Animation.AnimationListener {
        public AnimationAnimationListenerC0107d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (SwipeRefreshLayout.this.f491h) {
                return;
            }
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.m601B(swipeRefreshLayout.f508y);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$e */
    public class C0108e extends Animation {
        public C0108e() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            float abs = !SwipeRefreshLayout.this.f507x ? SwipeRefreshLayout.this.f503t - Math.abs(SwipeRefreshLayout.this.f497n) : SwipeRefreshLayout.this.f503t;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.m614z((swipeRefreshLayout.f495l + ((int) ((((int) abs) - r1) * f))) - swipeRefreshLayout.f493j.getTop(), false);
            SwipeRefreshLayout.this.f498o.m1285m(1.0f - f);
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$f */
    public class C0109f extends Animation {
        public C0109f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.m609u(f);
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$g */
    public class C0110g extends Animation {
        public C0110g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(SwipeRefreshLayout.this.f496m + ((-SwipeRefreshLayout.this.f496m) * f));
            SwipeRefreshLayout.this.m609u(f);
        }
    }

    /* renamed from: com.mmbox.widget.swiperefresh.SwipeRefreshLayout$h */
    public interface InterfaceC0111h {
        /* renamed from: a */
        void mo615a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f485b = false;
        this.f486c = -1.0f;
        this.f489f = false;
        this.f494k = -1;
        this.f508y = new AnimationAnimationListenerC0104a();
        this.f482A = new C0108e();
        this.f483B = new C0109f();
        this.f487d = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f492i = new DecelerateInterpolator(2.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f480C);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        this.f505v = (int) (f * 40.0f);
        this.f506w = (int) (f * 40.0f);
        m606r();
        setChildrenDrawingOrderEnabled(true);
        float f2 = displayMetrics.density * 64.0f;
        this.f503t = f2;
        this.f486c = f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimationProgress(float f) {
        if (m607s()) {
            setColorViewAlpha((int) (f * 255.0f));
        } else {
            this.f493j.setScaleX(f);
            this.f493j.setScaleY(f);
        }
    }

    private void setColorViewAlpha(int i) {
        this.f493j.getBackground().setAlpha(i);
        this.f498o.setAlpha(i);
    }

    /* renamed from: A */
    public boolean m600A() {
        if (!isEnabled() || this.f485b) {
            return false;
        }
        this.f493j.clearAnimation();
        this.f498o.stop();
        m614z(this.f497n - this.f493j.getTop(), true);
        this.f509z = 0.0f;
        this.f490g = true;
        this.f498o.setAlpha(76);
        return true;
    }

    /* renamed from: B */
    public final void m601B(Animation.AnimationListener animationListener) {
        if (this.f500q == null) {
            C0106c c0106c = new C0106c();
            this.f500q = c0106c;
            c0106c.setDuration(150L);
        }
        this.f493j.m584d(animationListener);
        this.f493j.clearAnimation();
        this.f493j.startAnimation(this.f500q);
    }

    /* renamed from: C */
    public final void m602C(int i, Animation.AnimationListener animationListener) {
        this.f495l = i;
        this.f496m = m607s() ? this.f498o.getAlpha() : this.f493j.getScaleX();
        if (this.f501r == null) {
            C0110g c0110g = new C0110g();
            this.f501r = c0110g;
            c0110g.setDuration(150L);
        }
        if (animationListener != null) {
            this.f493j.m584d(animationListener);
        }
        this.f493j.clearAnimation();
        this.f493j.startAnimation(this.f501r);
    }

    /* renamed from: D */
    public final void m603D(Animation.AnimationListener animationListener) {
        this.f493j.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 11) {
            this.f498o.setAlpha(255);
        }
        if (this.f499p == null) {
            C0105b c0105b = new C0105b();
            this.f499p = c0105b;
            c0105b.setDuration(this.f487d);
        }
        if (animationListener != null) {
            this.f493j.m584d(animationListener);
        }
        this.f493j.clearAnimation();
        this.f493j.startAnimation(this.f499p);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f494k;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        if (getChildCount() == 0) {
            return;
        }
        int measuredWidth2 = this.f493j.getMeasuredWidth();
        int measuredHeight = this.f493j.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.f488e;
        this.f493j.layout(i5 - i6, i7, i5 + i6, measuredHeight + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f493j.measure(View.MeasureSpec.makeMeasureSpec(this.f505v, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f506w, 1073741824));
        if (!this.f507x && !this.f489f) {
            this.f489f = true;
            int i3 = (int) ((-this.f493j.getMeasuredHeight()) * 1.05f);
            this.f497n = i3;
            this.f488e = i3;
        }
        this.f494k = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.f493j) {
                this.f494k = i4;
                return;
            }
        }
    }

    /* renamed from: p */
    public final void m604p(int i, Animation.AnimationListener animationListener) {
        this.f495l = i;
        this.f482A.reset();
        this.f482A.setDuration(200L);
        this.f482A.setInterpolator(this.f492i);
        if (animationListener != null) {
            this.f493j.m584d(animationListener);
        }
        this.f493j.clearAnimation();
        this.f493j.startAnimation(this.f482A);
    }

    /* renamed from: q */
    public final void m605q(int i, Animation.AnimationListener animationListener) {
        if (this.f491h) {
            m602C(i, animationListener);
            return;
        }
        this.f495l = i;
        this.f483B.reset();
        this.f483B.setDuration(200L);
        this.f483B.setInterpolator(this.f492i);
        if (animationListener != null) {
            this.f493j.m584d(animationListener);
        }
        this.f493j.clearAnimation();
        this.f493j.startAnimation(this.f483B);
    }

    /* renamed from: r */
    public final void m606r() {
        this.f493j = new CircleImageView(getContext(), -328966, 20.0f);
        gd gdVar = new gd(getContext(), this);
        this.f498o = gdVar;
        gdVar.m1286n(-328966);
        this.f493j.setImageDrawable(this.f498o);
        this.f493j.setVisibility(8);
        addView(this.f493j);
    }

    /* renamed from: s */
    public final boolean m607s() {
        return Build.VERSION.SDK_INT < 11;
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        this.f498o.m1287o(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Resources resources = getResources();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = resources.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f486c = i;
    }

    public void setOnRefreshListener(InterfaceC0111h interfaceC0111h) {
        this.f484a = interfaceC0111h;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.f493j.setBackgroundColor(i);
        this.f498o.m1286n(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(getResources().getColor(i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f485b == z) {
            m613y(z, false);
            return;
        }
        this.f485b = z;
        m614z(((int) (!this.f507x ? this.f503t + this.f497n : this.f503t)) - this.f488e, true);
        this.f504u = false;
        m603D(this.f508y);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            int i2 = (int) (getResources().getDisplayMetrics().density * (i == 0 ? 56.0f : 40.0f));
            this.f505v = i2;
            this.f506w = i2;
            this.f493j.setImageDrawable(null);
            this.f498o.m1295w(i);
            this.f493j.setImageDrawable(this.f498o);
        }
    }

    /* renamed from: t */
    public boolean m608t() {
        return this.f485b;
    }

    /* renamed from: u */
    public final void m609u(float f) {
        m614z((this.f495l + ((int) ((this.f497n - r0) * f))) - this.f493j.getTop(), false);
    }

    /* renamed from: v */
    public void m610v(float f) {
        if (isEnabled() && this.f490g) {
            float f2 = this.f486c / f481D;
            float max = this.f509z + Math.max(-f2, Math.min(f2, f * 0.5f));
            this.f509z = max;
            this.f498o.m1293u(true);
            float f3 = max / this.f486c;
            if (f3 < 0.0f) {
                return;
            }
            float min = Math.min(1.0f, Math.abs(f3));
            double d = min;
            Double.isNaN(d);
            float max2 = (((float) Math.max(d - 0.4d, 0.0d)) * 5.0f) / 3.0f;
            float abs = Math.abs(max) - this.f486c;
            float f4 = this.f507x ? this.f503t - this.f497n : this.f503t;
            double max3 = Math.max(0.0f, Math.min(abs, f4 * 2.0f) / f4) / 4.0f;
            double pow = Math.pow(max3, 2.0d);
            Double.isNaN(max3);
            float f5 = ((float) (max3 - pow)) * 2.0f;
            int i = this.f497n + ((int) ((f4 * min) + (f4 * f5 * 2.0f)));
            if (this.f493j.getVisibility() != 0) {
                this.f493j.setVisibility(0);
            }
            if (!this.f491h) {
                this.f493j.setScaleX(1.0f);
                this.f493j.setScaleY(1.0f);
            }
            float f6 = this.f486c;
            if (max < f6 && this.f491h) {
                setAnimationProgress(max / f6);
            }
            this.f498o.m1291s(0.0f, Math.min(0.8f, max2 * 0.8f));
            this.f498o.m1285m(Math.min(1.0f, max2));
            this.f498o.setAlpha(((int) (Math.max(0.0f, Math.min(1.0f, (min - 0.9f) / 0.1f)) * 179.0f)) + 76);
            this.f498o.m1288p((((max2 * 0.4f) - 0.25f) + (f5 * 2.0f)) * 0.5f);
            m614z(i - this.f488e, true);
        }
    }

    /* renamed from: w */
    public void m611w(boolean z) {
        if (this.f490g) {
            this.f490g = false;
            float f = this.f509z;
            if (isEnabled() && z && f > this.f486c) {
                m613y(true, true);
                return;
            }
            this.f485b = false;
            this.f498o.m1291s(0.0f, 0.0f);
            Animation.AnimationListener animationListener = null;
            if (!this.f491h) {
                if (this.f502s == null) {
                    this.f502s = new AnimationAnimationListenerC0107d();
                }
                animationListener = this.f502s;
            }
            m605q(this.f488e, animationListener);
            this.f498o.m1293u(false);
        }
    }

    /* renamed from: x */
    public void m612x() {
        this.f490g = false;
        m613y(false, false);
        this.f498o.stop();
        this.f493j.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f491h) {
            setAnimationProgress(0.0f);
        } else {
            m614z(this.f497n - this.f488e, true);
        }
        this.f488e = this.f493j.getTop();
    }

    /* renamed from: y */
    public final void m613y(boolean z, boolean z2) {
        if (this.f485b != z) {
            this.f504u = z2;
            this.f485b = z;
            if (z) {
                m604p(this.f488e, this.f508y);
            } else {
                m601B(this.f508y);
            }
        }
    }

    /* renamed from: z */
    public final void m614z(int i, boolean z) {
        this.f493j.bringToFront();
        this.f493j.offsetTopAndBottom(i);
        this.f488e = this.f493j.getTop();
        if (!z || Build.VERSION.SDK_INT >= 17) {
            return;
        }
        invalidate();
    }
}

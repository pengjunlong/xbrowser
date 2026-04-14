package p000;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class tb implements View.OnTouchListener {

    /* renamed from: a */
    public int f3040a;

    /* renamed from: b */
    public int f3041b;

    /* renamed from: c */
    public int f3042c;

    /* renamed from: d */
    public long f3043d;

    /* renamed from: e */
    public ListView f3044e;

    /* renamed from: f */
    public InterfaceC0620e f3045f;

    /* renamed from: g */
    public int f3046g = 1;

    /* renamed from: h */
    public List<C0621f> f3047h = new ArrayList();

    /* renamed from: i */
    public int f3048i = 0;

    /* renamed from: j */
    public float f3049j;

    /* renamed from: k */
    public float f3050k;

    /* renamed from: l */
    public boolean f3051l;

    /* renamed from: m */
    public int f3052m;

    /* renamed from: n */
    public VelocityTracker f3053n;

    /* renamed from: o */
    public int f3054o;

    /* renamed from: p */
    public View f3055p;

    /* renamed from: q */
    public boolean f3056q;

    /* renamed from: tb$a */
    public class C0616a implements AbsListView.OnScrollListener {
        public C0616a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            tb.this.m3081j(i != 1);
        }
    }

    /* renamed from: tb$b */
    public class C0617b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f3058a;

        /* renamed from: b */
        public final /* synthetic */ int f3059b;

        public C0617b(View view, int i) {
            this.f3058a = view;
            this.f3059b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            tb.this.m3080i(this.f3058a, this.f3059b);
        }
    }

    /* renamed from: tb$c */
    public class C0618c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f3061a;

        public C0618c(int i) {
            this.f3061a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            tb.m3074c(tb.this);
            if (tb.this.f3048i == 0) {
                Collections.sort(tb.this.f3047h);
                int[] iArr = new int[tb.this.f3047h.size()];
                for (int size = tb.this.f3047h.size() - 1; size >= 0; size--) {
                    iArr[size] = ((C0621f) tb.this.f3047h.get(size)).f3065a;
                }
                tb.this.f3045f.mo3083b(tb.this.f3044e, iArr);
                tb.this.f3054o = -1;
                for (C0621f c0621f : tb.this.f3047h) {
                    c0621f.f3066b.setAlpha(1.0f);
                    c0621f.f3066b.setTranslationX(0.0f);
                    ViewGroup.LayoutParams layoutParams = c0621f.f3066b.getLayoutParams();
                    layoutParams.height = this.f3061a;
                    c0621f.f3066b.setLayoutParams(layoutParams);
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                tb.this.f3044e.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                tb.this.f3047h.clear();
            }
        }
    }

    /* renamed from: tb$d */
    public class C0619d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ ViewGroup.LayoutParams f3063a;

        /* renamed from: b */
        public final /* synthetic */ View f3064b;

        public C0619d(tb tbVar, ViewGroup.LayoutParams layoutParams, View view) {
            this.f3063a = layoutParams;
            this.f3064b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f3063a.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.f3064b.setLayoutParams(this.f3063a);
        }
    }

    /* renamed from: tb$e */
    public interface InterfaceC0620e {
        /* renamed from: a */
        boolean mo3082a(int i);

        /* renamed from: b */
        void mo3083b(ListView listView, int[] iArr);
    }

    /* renamed from: tb$f */
    public class C0621f implements Comparable<C0621f> {

        /* renamed from: a */
        public int f3065a;

        /* renamed from: b */
        public View f3066b;

        public C0621f(tb tbVar, int i, View view) {
            this.f3065a = i;
            this.f3066b = view;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0621f c0621f) {
            return c0621f.f3065a - this.f3065a;
        }
    }

    public tb(ListView listView, InterfaceC0620e interfaceC0620e) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(listView.getContext());
        this.f3040a = viewConfiguration.getScaledTouchSlop();
        this.f3041b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f3042c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3043d = listView.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f3044e = listView;
        this.f3045f = interfaceC0620e;
    }

    /* renamed from: c */
    public static /* synthetic */ int m3074c(tb tbVar) {
        int i = tbVar.f3048i - 1;
        tbVar.f3048i = i;
        return i;
    }

    /* renamed from: h */
    public AbsListView.OnScrollListener m3079h() {
        return new C0616a();
    }

    /* renamed from: i */
    public final void m3080i(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int height = view.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f3043d);
        duration.addListener(new C0618c(height));
        duration.addUpdateListener(new C0619d(this, layoutParams, view));
        this.f3047h.add(new C0621f(this, i, view));
        duration.start();
    }

    /* renamed from: j */
    public void m3081j(boolean z) {
        this.f3056q = !z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r11.f3051l != false) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view2;
        int i;
        if (this.f3046g < 2) {
            this.f3046g = this.f3044e.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.f3056q) {
                return false;
            }
            Rect rect = new Rect();
            int childCount = this.f3044e.getChildCount();
            int[] iArr = new int[2];
            this.f3044e.getLocationOnScreen(iArr);
            int rawX = ((int) motionEvent.getRawX()) - iArr[0];
            int rawY = ((int) motionEvent.getRawY()) - iArr[1];
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = this.f3044e.getChildAt(i2);
                childAt.getHitRect(rect);
                if (rect.contains(rawX, rawY)) {
                    this.f3055p = childAt;
                    break;
                }
                i2++;
            }
            if (this.f3055p != null) {
                this.f3049j = motionEvent.getRawX();
                this.f3050k = motionEvent.getRawY();
                int positionForView = this.f3044e.getPositionForView(this.f3055p);
                this.f3054o = positionForView;
                if (this.f3045f.mo3082a(positionForView)) {
                    VelocityTracker obtain = VelocityTracker.obtain();
                    this.f3053n = obtain;
                    obtain.addMovement(motionEvent);
                } else {
                    this.f3055p = null;
                }
            }
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f3053n;
                if (velocityTracker != null && !this.f3056q) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX2 = motionEvent.getRawX() - this.f3049j;
                    float rawY2 = motionEvent.getRawY() - this.f3050k;
                    if (Math.abs(rawX2) > this.f3040a && Math.abs(rawY2) < Math.abs(rawX2) / 2.0f) {
                        this.f3051l = true;
                        this.f3052m = rawX2 > 0.0f ? this.f3040a : -this.f3040a;
                        this.f3044e.requestDisallowInterceptTouchEvent(true);
                        MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                        obtain2.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f3044e.onTouchEvent(obtain2);
                        obtain2.recycle();
                    }
                    if (this.f3051l) {
                        this.f3055p.setTranslationX(rawX2 - this.f3052m);
                        this.f3055p.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX2) * 2.0f) / this.f3046g))));
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f3053n != null) {
                view2 = this.f3055p;
                if (view2 != null) {
                }
                this.f3053n.recycle();
                this.f3053n = null;
                this.f3049j = 0.0f;
                this.f3050k = 0.0f;
                this.f3055p = null;
                this.f3054o = -1;
                this.f3051l = false;
            }
            return false;
        }
        if (this.f3053n != null) {
            float rawX3 = motionEvent.getRawX() - this.f3049j;
            this.f3053n.addMovement(motionEvent);
            this.f3053n.computeCurrentVelocity(1000);
            float xVelocity = this.f3053n.getXVelocity();
            float abs = Math.abs(xVelocity);
            float abs2 = Math.abs(this.f3053n.getYVelocity());
            if (Math.abs(rawX3) <= this.f3046g / 2 || !this.f3051l) {
                if (this.f3041b > abs || abs > this.f3042c || abs2 >= abs || !this.f3051l) {
                    z = false;
                } else {
                    z = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX3 > 0.0f ? 1 : (rawX3 == 0.0f ? 0 : -1)) < 0);
                    if (this.f3053n.getXVelocity() > 0.0f) {
                        z2 = true;
                    }
                }
                z2 = false;
            } else {
                z2 = rawX3 > 0.0f;
                z = true;
            }
            if (!z || (i = this.f3054o) == -1) {
                view2 = this.f3055p;
                view2.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f3043d).setListener(null);
                this.f3053n.recycle();
                this.f3053n = null;
                this.f3049j = 0.0f;
                this.f3050k = 0.0f;
                this.f3055p = null;
                this.f3054o = -1;
                this.f3051l = false;
            } else {
                View view3 = this.f3055p;
                this.f3048i++;
                view3.animate().translationX(z2 ? this.f3046g : -this.f3046g).alpha(0.0f).setDuration(this.f3043d).setListener(new C0617b(view3, i));
                this.f3053n.recycle();
                this.f3053n = null;
                this.f3049j = 0.0f;
                this.f3050k = 0.0f;
                this.f3055p = null;
                this.f3054o = -1;
                this.f3051l = false;
            }
        }
        return false;
    }
}

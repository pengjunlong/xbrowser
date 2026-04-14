package com.mmbox.xbrowser;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextMenu;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import p000.kd;
import p000.m1;
import p000.nc;
import p000.ob;
import p000.qb;
import p000.rd;
import p000.sb;
import p000.vc;
import p000.zh;

/* loaded from: classes.dex */
public class BrowserFrameLayout extends FrameLayout {

    /* renamed from: A */
    public int f650A;

    /* renamed from: B */
    public long f651B;

    /* renamed from: C */
    public int f652C;

    /* renamed from: D */
    public int f653D;

    /* renamed from: E */
    public boolean f654E;

    /* renamed from: F */
    public boolean f655F;

    /* renamed from: G */
    public InterfaceC0168r f656G;

    /* renamed from: H */
    public InterfaceC0170t f657H;

    /* renamed from: I */
    public int f658I;

    /* renamed from: J */
    public kd.InterfaceC0422b f659J;

    /* renamed from: K */
    public kd f660K;

    /* renamed from: L */
    public ContextMenu.ContextMenuInfo f661L;

    /* renamed from: a */
    public int f662a;

    /* renamed from: b */
    public View f663b;

    /* renamed from: c */
    public View f664c;

    /* renamed from: d */
    public View f665d;

    /* renamed from: e */
    public View f666e;

    /* renamed from: f */
    public View f667f;

    /* renamed from: g */
    public ImageView f668g;

    /* renamed from: h */
    public View f669h;

    /* renamed from: i */
    public View f670i;

    /* renamed from: j */
    public View f671j;

    /* renamed from: k */
    public View f672k;

    /* renamed from: l */
    public int f673l;

    /* renamed from: m */
    public int f674m;

    /* renamed from: n */
    public int f675n;

    /* renamed from: o */
    public int f676o;

    /* renamed from: p */
    public int f677p;

    /* renamed from: q */
    public int f678q;

    /* renamed from: r */
    public sb f679r;

    /* renamed from: s */
    public int f680s;

    /* renamed from: t */
    public float f681t;

    /* renamed from: u */
    public long f682u;

    /* renamed from: v */
    public View f683v;

    /* renamed from: w */
    public int f684w;

    /* renamed from: x */
    public int f685x;

    /* renamed from: y */
    public int f686y;

    /* renamed from: z */
    public int f687z;

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$a */
    public class C0151a implements ValueAnimator.AnimatorUpdateListener {
        public C0151a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BrowserFrameLayout.this.m773S(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$b */
    public class C0152b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0169s f689a;

        public C0152b(InterfaceC0169s interfaceC0169s) {
            this.f689a = interfaceC0169s;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BrowserFrameLayout browserFrameLayout;
            int i;
            Log.i("main-frame", "change state on autoShowWithAnimation :" + BrowserFrameLayout.this.f650A);
            if (BrowserFrameLayout.this.f663b.getVisibility() == 4) {
                browserFrameLayout = BrowserFrameLayout.this;
                i = 6;
            } else {
                browserFrameLayout = BrowserFrameLayout.this;
                i = 2;
            }
            browserFrameLayout.f650A = i;
            InterfaceC0169s interfaceC0169s = this.f689a;
            if (interfaceC0169s != null) {
                interfaceC0169s.mo683a();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$c */
    public class C0153c implements ValueAnimator.AnimatorUpdateListener {
        public C0153c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BrowserFrameLayout.this.m772R(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$d */
    public class C0154d extends AnimatorListenerAdapter {
        public C0154d(BrowserFrameLayout browserFrameLayout) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$e */
    public class C0155e implements ValueAnimator.AnimatorUpdateListener {
        public C0155e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BrowserFrameLayout.this.f669h.getRight() >= 0) {
                BrowserFrameLayout.this.f669h.layout(BrowserFrameLayout.this.f669h.getLeft() - intValue, BrowserFrameLayout.this.f669h.getTop(), BrowserFrameLayout.this.f669h.getRight() - intValue, BrowserFrameLayout.this.f669h.getBottom());
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$f */
    public class C0156f extends AnimatorListenerAdapter {
        public C0156f(BrowserFrameLayout browserFrameLayout) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$g */
    public class C0157g implements ValueAnimator.AnimatorUpdateListener {
        public C0157g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BrowserFrameLayout.this.f670i.getLeft() <= BrowserFrameLayout.this.getRight()) {
                BrowserFrameLayout.this.f670i.layout(BrowserFrameLayout.this.f670i.getLeft() + intValue, BrowserFrameLayout.this.f670i.getTop(), BrowserFrameLayout.this.f670i.getRight() + intValue, BrowserFrameLayout.this.f670i.getBottom());
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$h */
    public class C0158h extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f694a;

        /* renamed from: b */
        public final /* synthetic */ float f695b;

        /* renamed from: c */
        public final /* synthetic */ View f696c;

        /* renamed from: d */
        public final /* synthetic */ View f697d;

        /* renamed from: e */
        public final /* synthetic */ View f698e;

        public C0158h(View view, float f, View view2, View view3, View view4) {
            this.f694a = view;
            this.f695b = f;
            this.f696c = view2;
            this.f697d = view3;
            this.f698e = view4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view;
            float f;
            View view2 = this.f694a;
            if (view2 != null) {
                view2.setAlpha(this.f695b);
                this.f694a.setScaleX(1.0f);
                this.f694a.setScaleY(1.0f);
            }
            if (this.f696c != null) {
                if (zh.m3761K().m3776N()) {
                    view = this.f696c;
                    f = 0.5f;
                } else {
                    view = this.f696c;
                    f = this.f695b;
                }
                view.setAlpha(f);
                this.f696c.setScaleX(1.0f);
                this.f696c.setScaleY(1.0f);
            }
            View view3 = this.f697d;
            if (view3 != null) {
                BrowserFrameLayout.this.g0(view3, 0.0f);
            }
            View view4 = this.f698e;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$i */
    public class C0159i implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ View f700a;

        /* renamed from: b */
        public final /* synthetic */ float f701b;

        /* renamed from: c */
        public final /* synthetic */ View f702c;

        /* renamed from: d */
        public final /* synthetic */ View f703d;

        /* renamed from: e */
        public final /* synthetic */ View f704e;

        public C0159i(View view, float f, View view2, View view3, View view4) {
            this.f700a = view;
            this.f701b = f;
            this.f702c = view2;
            this.f703d = view3;
            this.f704e = view4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            View view = this.f700a;
            if (view != null) {
                BrowserFrameLayout.this.m764J(this.f701b, view);
                BrowserFrameLayout.this.m765K(this.f701b * 0.1f, this.f700a);
            }
            View view2 = this.f702c;
            if (view2 != null) {
                BrowserFrameLayout.this.m764J(this.f701b, view2);
                BrowserFrameLayout.this.m765K(this.f701b * 0.1f, this.f702c);
            }
            if (this.f703d != null) {
                BrowserFrameLayout.m746g(BrowserFrameLayout.this, this.f701b);
                if (BrowserFrameLayout.this.f681t < 0.0f) {
                    BrowserFrameLayout.this.f681t = 0.0f;
                }
                BrowserFrameLayout browserFrameLayout = BrowserFrameLayout.this;
                browserFrameLayout.g0(this.f703d, browserFrameLayout.f681t);
            }
            View view3 = this.f704e;
            if (view3 != null) {
                BrowserFrameLayout.this.m764J(this.f701b, view3);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$j */
    public class C0160j extends kd {
        public C0160j(BrowserFrameLayout browserFrameLayout, FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2) {
            super(frameLayout, interfaceC0493a, i, i2);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$k */
    public class ViewOnClickListenerC0161k implements View.OnClickListener {
        public ViewOnClickListenerC0161k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BrowserFrameLayout.this.f668g.getDrawable().getLevel() != 0) {
                BrowserFrameLayout.this.f656G.mo682a(2);
            } else {
                BrowserFrameLayout.this.f663b.setVisibility(0);
                BrowserFrameLayout.this.a0(null);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$l */
    public class C0162l implements qb.InterfaceC0545a {
        public C0162l() {
        }

        @Override // p000.qb.InterfaceC0545a
        /* renamed from: a */
        public boolean mo792a(View view) {
            if (!(view instanceof WebView)) {
                if (!(view instanceof AbsListView)) {
                    return false;
                }
                BrowserFrameLayout.this.f680s = 1;
                BrowserFrameLayout.this.f683v = view;
                return true;
            }
            BrowserFrameLayout.this.f683v = view;
            String url = ((WebView) view).getUrl();
            if (url == null || (url.startsWith("http") && url.indexOf("thanks.html") < 0)) {
                BrowserFrameLayout.this.f680s = 0;
            } else {
                BrowserFrameLayout.this.f680s = -1;
            }
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$m */
    public class C0163m extends AnimatorListenerAdapter {
        public C0163m() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Log.i("main-frame", "change state on hideToolbarInFullScreenMode");
            BrowserFrameLayout browserFrameLayout = BrowserFrameLayout.this;
            browserFrameLayout.f650A = 0;
            browserFrameLayout.f668g.setVisibility(0);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$n */
    public class C0164n implements ValueAnimator.AnimatorUpdateListener {
        public C0164n() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BrowserFrameLayout.this.f663b.getBottom() > 0) {
                int bottom = intValue > BrowserFrameLayout.this.f663b.getBottom() ? BrowserFrameLayout.this.f663b.getBottom() : intValue;
                BrowserFrameLayout.this.f663b.layout(BrowserFrameLayout.this.f663b.getLeft(), BrowserFrameLayout.this.f663b.getTop() - bottom, BrowserFrameLayout.this.f663b.getRight(), BrowserFrameLayout.this.f663b.getBottom() - bottom);
            }
            if (BrowserFrameLayout.this.f665d.getTop() < BrowserFrameLayout.this.getBottom()) {
                if (intValue > BrowserFrameLayout.this.getBottomPostion() - BrowserFrameLayout.this.f665d.getTop()) {
                    intValue = BrowserFrameLayout.this.getBottomPostion() - BrowserFrameLayout.this.f665d.getTop();
                }
                BrowserFrameLayout.this.f665d.layout(BrowserFrameLayout.this.f665d.getLeft(), BrowserFrameLayout.this.f665d.getTop() + intValue, BrowserFrameLayout.this.f665d.getRight(), BrowserFrameLayout.this.f665d.getBottom() + intValue);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$o */
    public class C0165o extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0169s f710a;

        public C0165o(InterfaceC0169s interfaceC0169s) {
            this.f710a = interfaceC0169s;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Log.i("main-frame", "chage state on showToolbarInFullScreenMode");
            BrowserFrameLayout browserFrameLayout = BrowserFrameLayout.this;
            browserFrameLayout.f650A = 2;
            browserFrameLayout.m759E(true);
            InterfaceC0169s interfaceC0169s = this.f710a;
            if (interfaceC0169s != null) {
                interfaceC0169s.mo683a();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$p */
    public class C0166p implements ValueAnimator.AnimatorUpdateListener {
        public C0166p() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BrowserFrameLayout.this.f663b.getTop() < 0) {
                if (intValue > Math.abs(BrowserFrameLayout.this.f663b.getTop())) {
                    intValue = Math.abs(BrowserFrameLayout.this.f663b.getTop());
                }
                BrowserFrameLayout.this.f663b.layout(BrowserFrameLayout.this.f663b.getLeft(), BrowserFrameLayout.this.f663b.getTop() + intValue, BrowserFrameLayout.this.f663b.getRight(), BrowserFrameLayout.this.f663b.getBottom() + intValue);
            }
            if (BrowserFrameLayout.this.f665d.getBottom() > BrowserFrameLayout.this.getBottomPostion()) {
                if (intValue > Math.abs(BrowserFrameLayout.this.f665d.getBottom() - BrowserFrameLayout.this.getBottomPostion())) {
                    intValue = Math.abs(BrowserFrameLayout.this.f665d.getBottom() - BrowserFrameLayout.this.getBottomPostion());
                }
                BrowserFrameLayout.this.f665d.layout(BrowserFrameLayout.this.f665d.getLeft(), BrowserFrameLayout.this.f665d.getTop() - intValue, BrowserFrameLayout.this.f665d.getRight(), BrowserFrameLayout.this.f665d.getBottom() - intValue);
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$q */
    public class C0167q extends AnimatorListenerAdapter {
        public C0167q() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Log.i("main-frame", "current state is" + BrowserFrameLayout.this.f650A);
        }
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$r */
    public interface InterfaceC0168r {
        /* renamed from: a */
        void mo682a(int i);
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$s */
    public interface InterfaceC0169s {
        /* renamed from: a */
        void mo683a();
    }

    /* renamed from: com.mmbox.xbrowser.BrowserFrameLayout$t */
    public interface InterfaceC0170t {
        /* renamed from: a */
        boolean mo681a(MotionEvent motionEvent);
    }

    public BrowserFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f662a = 8194;
        this.f663b = null;
        this.f664c = null;
        this.f665d = null;
        this.f666e = null;
        this.f667f = null;
        this.f668g = null;
        this.f669h = null;
        this.f670i = null;
        this.f671j = null;
        this.f672k = null;
        this.f673l = -1;
        this.f674m = -1;
        this.f679r = null;
        this.f680s = -1;
        this.f681t = 0.0f;
        this.f683v = null;
        this.f650A = 2;
        this.f654E = false;
        this.f655F = false;
        this.f656G = null;
        this.f657H = null;
        this.f658I = 0;
        this.f661L = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f682u = getContext().getResources().getInteger(R.integer.config_shortAnimTime) + 300;
        Integer.parseInt(Build.VERSION.SDK);
        this.f660K = new C0160j(this, this, this.f659J, (int) getContext().getResources().getDimension(com.xbrowser.play.R.dimen.ctx_menu_width), -2);
        this.f675n = viewConfiguration.getScaledTouchSlop();
        this.f678q = nc.m2298A().m2300C("status_bar_height");
        this.f676o = (int) getResources().getDimension(com.xbrowser.play.R.dimen.swipe_slop);
        this.f677p = (int) getResources().getDimension(com.xbrowser.play.R.dimen.swipe_edge_slop);
        m774T();
    }

    /* renamed from: g */
    public static /* synthetic */ float m746g(BrowserFrameLayout browserFrameLayout, float f) {
        float f2 = browserFrameLayout.f681t - f;
        browserFrameLayout.f681t = f2;
        return f2;
    }

    /* renamed from: A */
    public void m755A(int i) {
        ViewGroup viewGroup = (ViewGroup) findViewById(com.xbrowser.play.R.id.mark_toolbar_container);
        viewGroup.removeAllViews();
        viewGroup.setVisibility(4);
        setLayoutType(i);
    }

    /* renamed from: B */
    public final void m756B() {
        ValueAnimator duration = ValueAnimator.ofInt(0, Math.abs(this.f669h.getRight())).setDuration(this.f682u);
        duration.addListener(new C0154d(this));
        duration.addUpdateListener(new C0155e());
        duration.start();
    }

    /* renamed from: C */
    public final void m757C() {
        View view = this.f664c;
        view.layout(view.getLeft(), getTopPostion(), this.f664c.getRight(), getBottomPostion());
        View view2 = this.f663b;
        view2.layout(view2.getLeft(), getTopPostion() - this.f663b.getMeasuredHeight(), this.f663b.getRight(), getTopPostion());
        View view3 = this.f665d;
        view3.layout(view3.getLeft(), getBottomPostion(), this.f665d.getRight(), getBottomPostion() + this.f665d.getMeasuredHeight());
        View view4 = this.f666e;
        view4.layout(view4.getLeft(), getTopPostion(), this.f666e.getRight(), getTopPostion() + this.f666e.getMeasuredHeight());
    }

    /* renamed from: D */
    public final void m758D() {
        ValueAnimator duration = ValueAnimator.ofInt(0, Math.abs(getRight() - this.f670i.getLeft())).setDuration(this.f682u);
        duration.addListener(new C0156f(this));
        duration.addUpdateListener(new C0157g());
        duration.start();
    }

    /* renamed from: E */
    public void m759E(boolean z) {
        if (z) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.fade_out);
            loadAnimation.setInterpolator(new AccelerateInterpolator());
            this.f668g.startAnimation(loadAnimation);
        }
        this.f668g.setVisibility(4);
    }

    /* renamed from: F */
    public void m760F() {
        if (this.f663b != null) {
            Log.i("main-frame", "hide toolbar top: " + this.f663b.getTop());
            if (this.f663b.getVisibility() == 0) {
                this.f663b.setVisibility(4);
                this.f650A = 6;
            }
        }
    }

    /* renamed from: G */
    public final void m761G() {
        ValueAnimator duration = ValueAnimator.ofInt(0, Math.max(Math.abs(this.f663b.getMeasuredHeight()), Math.abs(this.f665d.getMeasuredHeight()))).setDuration(this.f682u);
        this.f650A = 0;
        duration.addListener(new C0163m());
        duration.addUpdateListener(new C0164n());
        duration.start();
    }

    /* renamed from: H */
    public final void m762H() {
        View view = this.f664c;
        view.layout(view.getLeft(), getTopPostion(), this.f664c.getRight(), getBottomPostion());
        View view2 = this.f665d;
        view2.layout(view2.getLeft(), getBottomPostion() - this.f665d.getMeasuredHeight(), this.f665d.getRight(), getBottomPostion());
        View view3 = this.f666e;
        view3.layout(view3.getLeft(), getTopPostion(), this.f666e.getRight(), getTopPostion() + this.f666e.getMeasuredHeight());
    }

    /* renamed from: I */
    public boolean m763I(int i, int i2) {
        return ((float) i) > this.f665d.getX() && i2 > this.f665d.getTop();
    }

    /* renamed from: J */
    public final float m764J(float f, View view) {
        float alpha = view.getAlpha() + f;
        float m3770G = zh.m3761K().m3770G() / 255.0f;
        if (zh.m3761K().m3776N() && view.getId() == com.xbrowser.play.R.id.fake_search_bar) {
            m3770G = 0.5f;
        }
        if (alpha > m3770G) {
            alpha = m3770G;
        }
        view.setAlpha(alpha);
        return alpha;
    }

    /* renamed from: K */
    public final void m765K(float f, View view) {
        float scaleX = view.getScaleX() + f;
        float scaleY = view.getScaleY() + f;
        if (scaleX > 1.0f) {
            scaleX = 1.0f;
        }
        if (scaleY > 1.0f) {
            scaleY = 1.0f;
        }
        view.setScaleX(scaleX);
        view.setScaleY(scaleY);
    }

    /* renamed from: L */
    public final void m766L(View view) {
        if (this.f668g == null) {
            ImageView imageView = (ImageView) view;
            this.f668g = imageView;
            imageView.setClickable(true);
            this.f668g.setOnClickListener(new ViewOnClickListenerC0161k());
        }
    }

    /* renamed from: M */
    public final boolean m767M(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        View findViewById = findViewById(com.xbrowser.play.R.id.fast_scroll_bar_holder);
        return Math.abs(y - ((float) this.f684w)) > Math.abs(x - ((float) this.f685x)) && Math.abs(y - ((float) this.f684w)) > ((float) this.f675n) && x < ((float) (getWidth() - (findViewById != null ? findViewById.getWidth() : 0))) && motionEvent.getEventTime() - motionEvent.getDownTime() > 100;
    }

    /* renamed from: N */
    public final boolean m768N(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z = Math.abs(y - ((float) this.f684w)) < Math.abs(x - ((float) this.f685x)) && m1.m2215c(motionEvent) == 1 && y > ((float) this.f663b.getBottom()) && y < ((float) this.f665d.getTop()) && Math.abs(x - ((float) this.f685x)) > ((float) this.f676o);
        if (rd.m2851M().n0 == 0) {
            return false;
        }
        return rd.m2851M().n0 == 1 ? z : rd.m2851M().n0 == 2 ? z && ((i = this.f685x) < this.f677p || i > getWidth() - this.f677p) : rd.m2851M().n0 == 3 && z && ((float) this.f684w) > ((float) getHeight()) * 0.77f;
    }

    /* renamed from: O */
    public void m769O(boolean z) {
        this.f654E = z;
    }

    /* renamed from: P */
    public void m770P(MotionEvent motionEvent) {
        int i;
        this.f672k.cancelLongPress();
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int i2 = 0;
        if (action != 2) {
            if (action == 1) {
                this.f686y = 0;
                this.f687z = 0;
                this.f685x = 0;
                this.f684w = 0;
                this.f672k.setPressed(false);
                if (this.f672k.getId() == com.xbrowser.play.R.id.float_button) {
                    this.f674m = this.f668g.getLeft();
                    this.f673l = this.f668g.getTop();
                    return;
                }
                return;
            }
            return;
        }
        int i3 = this.f687z;
        if (i3 == 0 || (i = this.f686y) == 0) {
            this.f687z = x;
            this.f686y = y;
            return;
        }
        int i4 = x - i3;
        int i5 = y - i;
        int left = this.f672k.getLeft() + i4;
        int top = this.f672k.getTop() + i5;
        if (this.f672k.getLeft() + i4 > getWidth() - this.f672k.getWidth()) {
            left = getRight() - this.f672k.getWidth();
        } else if (this.f672k.getLeft() + i4 < 0) {
            left = 0;
        }
        if (this.f672k.getTop() + i5 > getHeight() - this.f672k.getHeight()) {
            i2 = getBottomPostion() - this.f672k.getHeight();
        } else if (this.f672k.getTop() + i5 >= 0) {
            i2 = top;
        }
        this.f672k.layout(left, i2, this.f672k.getWidth() + left, this.f672k.getHeight() + i2);
        this.f686y = y;
        this.f687z = x;
    }

    /* renamed from: Q */
    public final ContextMenu.ContextMenuInfo m771Q(View view) {
        try {
            return (ContextMenu.ContextMenuInfo) vc.m3307a(View.class, view, "getContextMenuInfo", new Class[0], new Object[0]);
        } catch (Exception e) {
            Log.w("MxMainFrameLayout", "getContextMenuInfo;" + e);
            return null;
        }
    }

    /* renamed from: R */
    public final void m772R(int i) {
        View view;
        int left;
        int top;
        int right;
        int bottom;
        int i2 = this.f662a;
        if (i2 == 8194) {
            if (this.f663b.getTop() < 0 && this.f663b.getVisibility() == 0) {
                if (i > Math.abs(this.f663b.getTop())) {
                    i = Math.abs(this.f663b.getTop());
                }
                View view2 = this.f663b;
                view2.layout(view2.getLeft(), this.f663b.getTop() + i, this.f663b.getRight(), this.f663b.getBottom() + i);
                View view3 = this.f664c;
                view3.layout(view3.getLeft(), this.f664c.getTop() + i, this.f664c.getRight(), this.f664c.getBottom() + i);
                View view4 = this.f666e;
                view4.layout(view4.getLeft(), this.f666e.getTop() + i, this.f666e.getRight(), this.f666e.getBottom() + i);
            }
            if (this.f665d.getBottom() <= getBottomPostion()) {
                return;
            }
            if (i > Math.abs(this.f665d.getBottom() - getBottomPostion())) {
                i = Math.abs(this.f665d.getBottom() - getBottomPostion());
            }
            view = this.f665d;
            left = view.getLeft();
            top = this.f665d.getTop() - i;
            right = this.f665d.getRight();
            bottom = this.f665d.getBottom() - i;
        } else {
            if (i2 != 32772 || this.f663b.getTop() >= 0 || this.f663b.getVisibility() != 0) {
                return;
            }
            if (i > Math.abs(this.f663b.getTop())) {
                i = Math.abs(this.f663b.getTop());
            }
            View view5 = this.f663b;
            view5.layout(view5.getLeft(), this.f663b.getTop() + i, this.f663b.getRight(), this.f663b.getBottom() + i);
            View view6 = this.f664c;
            view6.layout(view6.getLeft(), this.f664c.getTop() + i, this.f664c.getRight(), this.f664c.getBottom() + i);
            view = this.f666e;
            left = view.getLeft();
            top = this.f666e.getTop() + i;
            right = this.f666e.getRight();
            bottom = this.f666e.getBottom() + i;
        }
        view.layout(left, top, right, bottom);
    }

    /* renamed from: S */
    public final void m773S(int i) {
        View view;
        int left;
        int top;
        int right;
        int bottom;
        int i2 = this.f662a;
        if (i2 == 32772) {
            if (this.f663b.getBottom() > 0) {
                int bottom2 = i > this.f663b.getBottom() ? this.f663b.getBottom() : i;
                View view2 = this.f663b;
                view2.layout(view2.getLeft(), this.f663b.getTop() - bottom2, this.f663b.getRight(), this.f663b.getBottom() - bottom2);
                View view3 = this.f664c;
                view3.layout(view3.getLeft(), this.f664c.getTop() - bottom2, this.f664c.getRight(), this.f664c.getBottom() - bottom2);
            }
            if (this.f666e.getTop() <= 0) {
                return;
            }
            if (i > this.f666e.getTop()) {
                i = this.f666e.getTop();
            }
            view = this.f666e;
            left = view.getLeft();
            top = this.f666e.getTop() - i;
            right = this.f666e.getRight();
            bottom = this.f666e.getBottom() - i;
        } else {
            if (i2 != 8194) {
                return;
            }
            if (this.f663b.getBottom() > 0) {
                int bottom3 = i > this.f663b.getBottom() ? this.f663b.getBottom() : i;
                View view4 = this.f663b;
                view4.layout(view4.getLeft(), this.f663b.getTop() - bottom3, this.f663b.getRight(), this.f663b.getBottom() - bottom3);
                View view5 = this.f664c;
                view5.layout(view5.getLeft(), this.f664c.getTop() - bottom3, this.f664c.getRight(), this.f664c.getBottom() - bottom3);
            }
            if (this.f666e.getTop() > 0) {
                int top2 = i > this.f666e.getTop() ? this.f666e.getTop() : i;
                View view6 = this.f666e;
                view6.layout(view6.getLeft(), this.f666e.getTop() - top2, this.f666e.getRight(), this.f666e.getBottom() - top2);
            }
            if (this.f665d.getTop() >= getBottom()) {
                return;
            }
            if (i > getBottomPostion() - this.f665d.getTop()) {
                i = getBottomPostion() - this.f665d.getTop();
            }
            view = this.f665d;
            left = view.getLeft();
            top = this.f665d.getTop() + i;
            right = this.f665d.getRight();
            bottom = this.f665d.getBottom() + i;
        }
        view.layout(left, top, right, bottom);
    }

    /* renamed from: T */
    public final void m774T() {
        this.f674m = rd.m2851M().m2878S("last_float_btn_x", -1);
        this.f673l = rd.m2851M().m2878S("last_float_btn_y", -1);
    }

    /* renamed from: U */
    public void m775U() {
        rd.m2851M().y0("last_float_btn_x", this.f674m, true);
        rd.m2851M().y0("last_float_btn_y", this.f673l, true);
    }

    /* renamed from: V */
    public final void m776V() {
        View view = this.f664c;
        view.layout(view.getLeft(), this.f664c.getTop() + this.f663b.getMeasuredHeight(), this.f664c.getRight(), this.f664c.getBottom() + this.f663b.getMeasuredHeight());
        View view2 = this.f663b;
        view2.layout(view2.getLeft(), this.f663b.getTop(), this.f663b.getRight(), this.f663b.getBottom());
        View view3 = this.f665d;
        view3.layout(view3.getLeft(), getBottomPostion() - this.f665d.getMeasuredHeight(), this.f665d.getRight(), getBottomPostion());
        View view4 = this.f666e;
        view4.layout(view4.getLeft(), this.f663b.getMeasuredHeight() - this.f666e.getMeasuredHeight(), this.f666e.getRight(), this.f663b.getMeasuredHeight());
    }

    /* renamed from: W */
    public final void m777W() {
        View view = this.f664c;
        view.layout(view.getLeft(), this.f664c.getTop(), this.f664c.getRight(), this.f664c.getBottom());
        View view2 = this.f663b;
        view2.layout(view2.getLeft(), this.f663b.getTop(), this.f663b.getRight(), this.f663b.getBottom());
        View view3 = this.f665d;
        view3.layout(view3.getLeft(), getBottomPostion() - this.f665d.getMeasuredHeight(), this.f665d.getRight(), getBottomPostion());
        View view4 = this.f666e;
        view4.layout(view4.getLeft(), this.f663b.getMeasuredHeight() - this.f666e.getMeasuredHeight(), this.f666e.getRight(), this.f663b.getMeasuredHeight());
    }

    /* renamed from: X */
    public final void m778X() {
        View view = this.f664c;
        view.layout(view.getLeft(), getTopPostion(), this.f664c.getRight(), getBottomPostion());
        View view2 = this.f663b;
        view2.layout(view2.getLeft(), getTopPostion() - this.f663b.getMeasuredHeight(), this.f663b.getRight(), getTopPostion());
        View view3 = this.f665d;
        view3.layout(view3.getLeft(), getBottomPostion() - this.f665d.getMeasuredHeight(), this.f665d.getRight(), getBottomPostion());
        View view4 = this.f666e;
        view4.layout(view4.getLeft(), getTopPostion(), this.f666e.getRight(), getTopPostion() + this.f666e.getMeasuredHeight());
    }

    /* renamed from: Y */
    public void m779Y(boolean z) {
        if (z) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.fade_in);
            loadAnimation.setInterpolator(new AccelerateInterpolator());
            this.f668g.startAnimation(loadAnimation);
        }
        this.f668g.setVisibility(0);
    }

    /* renamed from: Z */
    public void m780Z() {
        if (this.f663b == null || this.f650A == 0) {
            return;
        }
        Log.i("main-frame", "show toolbar top: " + this.f663b.getTop());
        this.f663b.setVisibility(0);
        this.f650A = 2;
    }

    public void a0(InterfaceC0169s interfaceC0169s) {
        ValueAnimator duration = ValueAnimator.ofInt(0, Math.max(Math.abs(this.f663b.getMeasuredHeight()), Math.abs(this.f665d.getMeasuredHeight()))).setDuration(this.f682u);
        duration.addListener(new C0165o(interfaceC0169s));
        duration.addUpdateListener(new C0166p());
        duration.start();
    }

    public void b0(InterfaceC0169s interfaceC0169s) {
        if (this.f662a == 8193) {
            a0(interfaceC0169s);
        } else {
            m782q(interfaceC0169s);
        }
    }

    public void c0(boolean z) {
        this.f655F = z;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            layoutParams.topMargin = z ? this.f678q : 0;
            setLayoutParams(layoutParams);
        }
    }

    public final void d0(int i) {
        if (this.f670i.getRight() > getRight() && BrowserActivity.M0().m677w() && BrowserActivity.M0().m678x() && this.f669h.getRight() <= 0) {
            int right = i > this.f670i.getRight() - getRight() ? this.f670i.getRight() - getRight() : i;
            if (this.f669h.getRight() <= 0) {
                View view = this.f670i;
                view.layout(view.getLeft() - right, this.f670i.getTop(), this.f670i.getRight() - right, this.f670i.getBottom());
            }
        }
        if (this.f669h.getRight() > 0) {
            if (i > this.f669h.getRight()) {
                i = this.f669h.getRight();
            }
            View view2 = this.f669h;
            view2.layout(view2.getLeft() - i, this.f669h.getTop(), this.f669h.getRight() - i, this.f669h.getBottom());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0181, code lost:
    
        if ((r3 - r5) < 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0183, code lost:
    
        m773S(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a9, code lost:
    
        if (r5 == 1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01cd, code lost:
    
        if (m767M(r18) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01df, code lost:
    
        if (r17.f665d.getTop() < getBottomPostion()) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01e6, code lost:
    
        if (m767M(r18) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01ea, code lost:
    
        if (r5 == 3) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f3, code lost:
    
        if (m784s(r18) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f5, code lost:
    
        r17.f650A = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010d, code lost:
    
        if (m767M(r18) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x012d, code lost:
    
        if (m784s(r18) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0132, code lost:
    
        if (r17.f650A == 3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        View view2;
        StringBuilder sb;
        String str;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.f651B = System.currentTimeMillis();
            this.f652C = x;
            this.f653D = y;
        }
        InterfaceC0170t interfaceC0170t = this.f657H;
        if (interfaceC0170t != null && interfaceC0170t.mo681a(motionEvent)) {
            return true;
        }
        TouchDelegate touchDelegate = getTouchDelegate();
        if (touchDelegate != null) {
            if (touchDelegate.onTouchEvent(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        int i = this.f662a;
        if (i == 8195 || i == 8195 || i == 16390) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.f668g.isPressed()) {
            View view3 = this.f671j;
            if (view3 != null && view3.isPressed()) {
                view = this.f671j;
            }
            view2 = this.f672k;
            if (view2 == null && view2.isPressed()) {
                if ((Math.abs(x - this.f685x) > this.f675n || Math.abs(y - this.f684w) > this.f675n) && this.f672k != null) {
                    m770P(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            if (!this.f654E) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f684w = y;
                this.f685x = x;
                this.f686y = 0;
                m788w();
                if (this.f662a == 8193) {
                    if (this.f650A == 2) {
                        if (y > this.f663b.getBottom() && y < this.f665d.getTop()) {
                            m761G();
                            return true;
                        }
                    } else if (this.f665d.getBottom() > getBottomPostion()) {
                        m779Y(false);
                    }
                }
                this.f681t = 0.0f;
            } else if (action == 1) {
                Log.e("browser-frame", "current state:" + this.f650A);
                int i2 = this.f662a;
                if (i2 == 4096) {
                    if (this.f650A == 3) {
                        this.f679r.mo1682a(true);
                        if (this.f663b.getVisibility() == 4) {
                            this.f650A = 6;
                        } else {
                            this.f650A = 2;
                        }
                    }
                } else if (i2 == 8194 || i2 == 32772) {
                    if (this.f650A == 3) {
                        this.f679r.mo1682a(true);
                    }
                    if (this.f663b.getTop() >= 0 || Math.abs(this.f663b.getTop()) <= this.f663b.getMeasuredHeight() / 2) {
                        m782q(null);
                        Log.i("main-frame", "AUTO show current state:" + this.f650A);
                    } else {
                        Log.i("main-frame", "AUTO hide current state:" + this.f650A);
                        m781p();
                    }
                } else if (i2 == 8193 && this.f650A == 3) {
                    this.f679r.mo1682a(true);
                    this.f650A = 0;
                }
                if (this.f669h.getRight() > 0) {
                    m756B();
                } else if (this.f670i.getLeft() < getRight()) {
                    m758D();
                }
                long currentTimeMillis = System.currentTimeMillis() - this.f651B;
                if (this.f669h.getRight() >= this.f670i.getWidth() - this.f675n && currentTimeMillis > 200) {
                    BrowserActivity.M0().y0();
                }
                if (this.f670i.getLeft() <= getRight() - (this.f670i.getWidth() - this.f675n) && currentTimeMillis > 200) {
                    BrowserActivity.M0().z0();
                }
                if (this.f680s == 1) {
                    m785t();
                }
            } else if (action == 2) {
                int i3 = this.f686y;
                int abs = i3 == 0 ? 0 : Math.abs(i3 - y);
                int i4 = this.f687z;
                int abs2 = i4 == 0 ? 0 : Math.abs(i4 - x);
                if (m768N(motionEvent)) {
                    if (x - this.f687z > 0) {
                        e0(abs2);
                    } else {
                        d0(abs2);
                    }
                }
                int i5 = this.f662a;
                if (i5 == 4096) {
                    if (y <= this.f684w || !m767M(motionEvent) || this.f650A != 2) {
                        int i6 = this.f650A;
                        if (i6 != 3) {
                            if (i6 == 6) {
                            }
                        }
                        m790y(motionEvent, abs);
                    }
                    this.f686y = y;
                    this.f687z = x;
                } else if (i5 == 32772 || i5 == 8194) {
                    int i7 = this.f650A;
                    if (i7 == 2 || i7 == 0) {
                        if (m767M(motionEvent)) {
                            sb = new StringBuilder();
                            str = "chage state current state:";
                            sb.append(str);
                            sb.append(this.f650A);
                            Log.i("main-frame", sb.toString());
                            this.f650A = 5;
                        }
                        this.f686y = y;
                        this.f687z = x;
                    } else if (i7 == 5) {
                        int i8 = this.f686y;
                        if (y - i8 > 0) {
                            m772R(abs);
                            if (m784s(motionEvent) && this.f663b.getTop() == 0) {
                                this.f684w = y;
                                Log.i("main-frame", "chage State = STATE_PENDDING_PULL_REFRESH" + this.f650A);
                                this.f650A = 4;
                            } else if (this.f663b.getTop() == 0) {
                                this.f650A = 3;
                            }
                        }
                        this.f686y = y;
                        this.f687z = x;
                    } else if (i7 == 4) {
                        if (y - this.f686y < 0) {
                            sb = new StringBuilder();
                            str = "change state2 state:";
                            sb.append(str);
                            sb.append(this.f650A);
                            Log.i("main-frame", sb.toString());
                            this.f650A = 5;
                            this.f686y = y;
                            this.f687z = x;
                        } else {
                            if (y - this.f684w > this.f675n) {
                                this.f650A = 3;
                                int i9 = this.f680s;
                                if (i9 != 0) {
                                }
                                this.f679r.start();
                            }
                            this.f686y = y;
                            this.f687z = x;
                        }
                    } else if (i7 == 6) {
                        if (this.f662a == 8194) {
                            int i10 = this.f686y;
                            if (y - i10 > 0) {
                                if (this.f665d.getBottom() > getBottomPostion()) {
                                    m772R(abs);
                                }
                                this.f686y = y;
                                this.f687z = x;
                            } else {
                                if (y - i10 < 0) {
                                }
                                this.f686y = y;
                                this.f687z = x;
                            }
                        }
                    }
                } else {
                    if (i5 == 8193 && this.f658I == 0) {
                        if (y <= this.f684w || !m767M(motionEvent) || this.f650A != 0) {
                        }
                    }
                    this.f686y = y;
                    this.f687z = x;
                }
            }
            super.dispatchTouchEvent(motionEvent);
            return true;
        }
        view = this.f668g;
        this.f672k = view;
        view2 = this.f672k;
        if (view2 == null) {
        }
        if (!this.f654E) {
        }
    }

    public final void e0(int i) {
        if (this.f669h.getLeft() < 0 && BrowserActivity.M0().m676v() && BrowserActivity.M0().m678x() && this.f670i.getLeft() >= getRight()) {
            View view = this.f683v;
            if (view != null && view.getScrollX() != 0) {
                return;
            }
            int abs = i > Math.abs(this.f669h.getLeft()) ? Math.abs(this.f669h.getLeft()) : i;
            if (this.f670i.getLeft() >= getRight()) {
                View view2 = this.f669h;
                view2.layout(view2.getLeft() + abs, this.f669h.getTop(), this.f669h.getRight() + abs, this.f669h.getBottom());
            }
        }
        if (this.f670i.getLeft() < getRight()) {
            if (i > getRight() - this.f670i.getLeft()) {
                i = getRight() - this.f670i.getLeft();
            }
            View view3 = this.f670i;
            view3.layout(view3.getLeft() + i, this.f670i.getTop(), this.f670i.getRight() + i, this.f670i.getBottom());
        }
    }

    public final void f0(float f, boolean z) {
        GridView gridView = (GridView) findViewById(com.xbrowser.play.R.id.gridview);
        View findViewById = findViewById(com.xbrowser.play.R.id.fake_search_bar);
        View findViewById2 = findViewById(com.xbrowser.play.R.id.search_box_view_holder);
        View findViewById3 = findViewById(com.xbrowser.play.R.id.slogan);
        if (gridView == null || gridView.canScrollVertically(-1)) {
            return;
        }
        Log.i("search_bar", "homeGrid.getAlpha():" + gridView.getAlpha());
        if (z) {
            float m786u = m786u(f, gridView);
            Log.i("search_bar", "alpha:" + m786u);
            if (m786u > 0.0f) {
                m787v(f * 0.1f, gridView);
            }
            if (m786u <= 0.1f) {
                this.f656G.mo682a(1);
            }
        } else {
            m764J(f, gridView);
            m765K(f * 0.1f, gridView);
        }
        if (findViewById != null) {
            if (z) {
                m786u(f, findViewById);
                m787v(0.1f * f, findViewById);
            } else {
                m764J(f, findViewById);
                m765K(0.1f * f, findViewById);
            }
        }
        if (findViewById3 != null) {
            if (z) {
                m786u(f, findViewById3);
            } else {
                m764J(f, findViewById3);
            }
        }
        if (findViewById2 != null) {
            float f2 = this.f681t;
            if (!z) {
                f = -f;
            }
            float f3 = f2 + f;
            this.f681t = f3;
            if (f3 > 1.0f) {
                this.f681t = 1.0f;
            } else if (f3 < 0.0f) {
                this.f681t = 0.0f;
            }
            g0(findViewById2, this.f681t);
        }
    }

    public final void g0(View view, float f) {
        View findViewById = view.findViewById(com.xbrowser.play.R.id.search_box);
        if (findViewById == null || findViewById.isFocused() || !zh.m3761K().m3764A().mo97p().equals("light")) {
            return;
        }
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 242.0f, 0.0f, 0.0f, 0.0f, 0.0f, 242.0f, 0.0f, 0.0f, 0.0f, 0.0f, 242.0f, 0.0f, 0.0f, 0.0f, f, 0.0f};
        if (view.getBackground() != null) {
            view.getBackground().setColorFilter(new ColorMatrixColorFilter(fArr));
        }
    }

    public int getBottomPostion() {
        return this.f655F ? getBottom() - this.f678q : getBottom();
    }

    public kd getContextMenu() {
        return this.f660K;
    }

    public InterfaceC0168r getEventListener() {
        return this.f656G;
    }

    public int getLayoutType() {
        return this.f662a;
    }

    public FrameLayout getMainContainer() {
        return (FrameLayout) this.f664c;
    }

    public int getTopPostion() {
        return this.f655F ? getTop() - this.f678q : getTop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        if (r2 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0060, code lost:
    
        if (r2 == 32773) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0084, code lost:
    
        if (r2 == 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
    
        if (r2 == 8195) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
    
        if ((r2 & 16384) == 16384) goto L48;
     */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        Log.d("main-frame", " do layout with layout type:" + this.f662a + " state:" + this.f650A);
        if (this.f664c == null || (view = this.f666e) == null || this.f663b == null || view == null) {
            return;
        }
        int i7 = this.f662a;
        if ((i7 & 4096) != 4096) {
            if ((i7 & 32768) == 32768) {
                if (i7 == 32772) {
                    int i8 = this.f650A;
                    if (i8 != 2) {
                        if (i8 != 6) {
                        }
                        m762H();
                    }
                }
                m778X();
            } else if ((i7 & 8192) == 8192) {
                if (i7 == 8193) {
                    if (this.f650A == 2) {
                        m777W();
                    }
                    m757C();
                } else {
                    if (i7 == 8194) {
                        int i9 = this.f650A;
                        if (i9 != 2) {
                            if (i9 != 6) {
                            }
                            m762H();
                        }
                    }
                    m757C();
                }
            }
            i5 = this.f674m;
            if (i5 != -1 && i5 > 0 && i5 < getWidth() - this.f668g.getWidth() && (i6 = this.f673l) > 0 && i6 < getHeight() - this.f668g.getHeight()) {
                ImageView imageView = this.f668g;
                int i10 = this.f674m;
                imageView.layout(i10, this.f673l, imageView.getWidth() + i10, this.f673l + this.f668g.getHeight());
            }
            View view2 = this.f669h;
            view2.layout(view2.getLeft() - this.f669h.getWidth(), this.f669h.getTop(), this.f669h.getRight() - this.f669h.getWidth(), this.f669h.getBottom());
            View view3 = this.f670i;
            view3.layout(view3.getLeft() + this.f670i.getWidth(), this.f670i.getTop(), this.f670i.getRight() + this.f670i.getWidth(), this.f670i.getBottom());
        }
        m776V();
        i5 = this.f674m;
        if (i5 != -1) {
            ImageView imageView2 = this.f668g;
            int i102 = this.f674m;
            imageView2.layout(i102, this.f673l, imageView2.getWidth() + i102, this.f673l + this.f668g.getHeight());
        }
        View view22 = this.f669h;
        view22.layout(view22.getLeft() - this.f669h.getWidth(), this.f669h.getTop(), this.f669h.getRight() - this.f669h.getWidth(), this.f669h.getBottom());
        View view32 = this.f670i;
        view32.layout(view32.getLeft() + this.f670i.getWidth(), this.f670i.getTop(), this.f670i.getRight() + this.f670i.getWidth(), this.f670i.getBottom());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        StringBuilder sb;
        String str;
        if (this.f655F) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = this.f678q;
        } else {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = 0;
        }
        super.onMeasure(i, i2);
        View.MeasureSpec.getMode(i);
        View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        Log.e("browser-frame", "content height:" + size);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            childAt.getMeasuredWidth();
            childAt.getMeasuredHeight();
            if (childAt.getId() == com.xbrowser.play.R.id.main_content) {
                this.f664c = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.top_content) {
                this.f663b = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.bottom_content) {
                this.f665d = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.progress_bar) {
                this.f666e = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.float_button) {
                m766L(childAt);
            } else if (childAt.getId() == com.xbrowser.play.R.id.back_indicator) {
                this.f669h = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.forward_indicator) {
                this.f670i = childAt;
            } else if (childAt.getId() == com.xbrowser.play.R.id.full_screen_float_control) {
                this.f667f = childAt;
            }
        }
        int i4 = this.f662a;
        if ((i4 & 4096) == 4096) {
            this.f664c.measure(i, View.MeasureSpec.makeMeasureSpec((size - this.f663b.getMeasuredHeight()) - this.f665d.getMeasuredHeight(), 1073741824));
            sb = new StringBuilder();
            str = "normal content height:";
        } else if ((i4 & 32768) == 32768) {
            this.f664c.measure(i, View.MeasureSpec.makeMeasureSpec(size - this.f665d.getMeasuredHeight(), 1073741824));
            sb = new StringBuilder();
            str = "hide top content height:";
        } else {
            if ((i4 & 8192) != 8192) {
                if ((i4 & 16384) == 16384) {
                    this.f664c.measure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                    return;
                }
                return;
            }
            sb = new StringBuilder();
            str = "hide both content height:";
        }
        sb.append(str);
        sb.append(this.f664c.getMeasuredHeight());
        Log.e("browser-frame", sb.toString());
    }

    /* renamed from: p */
    public void m781p() {
        if (this.f663b != null) {
            if (this.f662a != 4096) {
                Log.i("main-frame", "change state on autoHideWithAnimation " + this.f650A);
                if (this.f663b.getVisibility() == 4) {
                    this.f650A = 6;
                } else {
                    this.f650A = 0;
                }
            }
            ValueAnimator duration = ValueAnimator.ofInt(0, Math.abs(this.f663b.getBottom())).setDuration(this.f682u);
            duration.addListener(new C0167q());
            duration.addUpdateListener(new C0151a());
            duration.start();
        }
    }

    /* renamed from: q */
    public final void m782q(InterfaceC0169s interfaceC0169s) {
        ValueAnimator duration = ValueAnimator.ofInt(0, Math.abs(this.f663b.getTop())).setDuration(this.f682u);
        duration.addListener(new C0152b(interfaceC0169s));
        duration.addUpdateListener(new C0153c());
        duration.start();
    }

    /* renamed from: r */
    public boolean m783r() {
        return this.f665d.getBottom() == getBottomPostion();
    }

    /* renamed from: s */
    public boolean m784s(MotionEvent motionEvent) {
        if (this.f683v == null) {
            return false;
        }
        motionEvent.getDownTime();
        return (this.f683v.getScrollY() != 0 || this.f680s == -1 || rd.m2851M().q0) ? false : true;
    }

    public void setContainerType(int i) {
        ImageView imageView;
        this.f658I = i;
        if (i != 1 || (imageView = this.f668g) == null) {
            return;
        }
        imageView.setVisibility(4);
    }

    public void setContextMenuListener(kd.InterfaceC0422b interfaceC0422b) {
        this.f659J = interfaceC0422b;
    }

    public void setEventListener(InterfaceC0168r interfaceC0168r) {
        this.f656G = interfaceC0168r;
    }

    public void setFloatBox(View view) {
        this.f671j = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLayoutType(int i) {
        View view;
        ImageView imageView;
        if (this.f662a == i) {
            return;
        }
        this.f662a = i;
        if (i != 4096) {
            if (i == 8193) {
                Log.i("main-frame", "change state on setLayoutType");
            } else if (i != 8194 && i != 32772) {
                if (i != 32773 && i != 16390 && i != 16391 && i != 8195) {
                    if (i == 0) {
                        this.f662a = 4096;
                    } else if (i == 1) {
                        this.f662a = 8193;
                    } else if (i == 2) {
                        this.f662a = 8194;
                    } else {
                        this.f662a = 32772;
                    }
                }
            }
            view = this.f667f;
            if (view != null) {
                if (i == 16390) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(4);
                }
            }
            imageView = this.f668g;
            if (imageView != null) {
                if (i != 8193) {
                    imageView.setVisibility(4);
                } else {
                    m779Y(true);
                }
            }
            requestLayout();
        }
        this.f650A = 2;
        view = this.f667f;
        if (view != null) {
        }
        imageView = this.f668g;
        if (imageView != null) {
        }
        requestLayout();
    }

    public void setOverscrollRefreshHandler(sb sbVar) {
        this.f679r = sbVar;
    }

    public void setTouchHooker(InterfaceC0170t interfaceC0170t) {
        this.f657H = interfaceC0170t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean showContextMenuForChild(View view) {
        boolean mo830A;
        kd.InterfaceC0422b interfaceC0422b;
        if (this.f660K.m1892v()) {
            return true;
        }
        if (this.f658I != 0) {
            return super.showContextMenuForChild(view);
        }
        this.f661L = null;
        this.f660K.mo1884k();
        if (view instanceof EditText) {
            return super.showContextMenuForChild(view);
        }
        if (view instanceof kd.InterfaceC0422b) {
            interfaceC0422b = (kd.InterfaceC0422b) view;
        } else {
            if (!(view.getTag() instanceof kd.InterfaceC0422b)) {
                kd.InterfaceC0422b interfaceC0422b2 = this.f659J;
                if (interfaceC0422b2 == null) {
                    return super.showContextMenuForChild(view);
                }
                this.f660K.m1895z(interfaceC0422b2);
                mo830A = this.f659J.mo830A(this.f660K, view, null);
                if (mo830A) {
                    return super.showContextMenuForChild(view);
                }
                this.f660K.mo1874C(this.f652C, this.f653D, -1);
                return true;
            }
            interfaceC0422b = (kd.InterfaceC0422b) view.getTag();
        }
        this.f660K.m1895z(interfaceC0422b);
        ContextMenu.ContextMenuInfo m771Q = m771Q(view);
        this.f661L = m771Q;
        mo830A = interfaceC0422b.mo830A(this.f660K, view, m771Q);
        if (mo830A) {
        }
    }

    /* renamed from: t */
    public final void m785t() {
        float m3770G = (zh.m3761K().m3770G() / 255.0f) * 0.03f;
        View findViewById = findViewById(com.xbrowser.play.R.id.gridview);
        View findViewById2 = findViewById(com.xbrowser.play.R.id.fake_search_bar);
        View findViewById3 = findViewById(com.xbrowser.play.R.id.search_box_view_holder);
        View findViewById4 = findViewById(com.xbrowser.play.R.id.slogan);
        float m3770G2 = zh.m3761K().m3770G() / 255.0f;
        ValueAnimator duration = ValueAnimator.ofInt(0, findViewById != null ? (int) (((m3770G2 - findViewById.getAlpha()) / m3770G) + 1.0f) : 100).setDuration(this.f682u);
        duration.addListener(new C0158h(findViewById, m3770G2, findViewById2, findViewById3, findViewById4));
        duration.addUpdateListener(new C0159i(findViewById, m3770G, findViewById2, findViewById3, findViewById4));
        duration.start();
    }

    /* renamed from: u */
    public final float m786u(float f, View view) {
        float alpha = view.getAlpha() - f;
        if (alpha < 0.0f) {
            alpha = 0.0f;
        }
        view.setAlpha(alpha);
        return alpha;
    }

    /* renamed from: v */
    public final void m787v(float f, View view) {
        float scaleX = view.getScaleX() - f;
        float scaleY = view.getScaleY() - f;
        if (scaleX < 0.1f) {
            scaleX = 0.1f;
        }
        if (scaleY < 0.1f) {
            scaleY = 0.1f;
        }
        view.setScaleX(scaleX);
        view.setScaleY(scaleY);
    }

    /* renamed from: w */
    public final void m788w() {
        qb.m2772a(new C0162l()).m2773b(this);
    }

    /* renamed from: x */
    public boolean m789x() {
        kd kdVar = this.f660K;
        if (kdVar == null || !kdVar.m1892v()) {
            return false;
        }
        this.f660K.m1891u();
        return true;
    }

    /* renamed from: y */
    public final void m790y(MotionEvent motionEvent, int i) {
        sb sbVar;
        int y = (int) motionEvent.getY();
        if (motionEvent.getPointerCount() > 1) {
            return;
        }
        int i2 = this.f686y;
        if (y > i2) {
            int i3 = this.f680s;
            if (i3 != 0) {
                if (i3 == 1) {
                    f0((zh.m3761K().m3770G() / 255.0f) * 0.025f, true);
                    return;
                }
                return;
            } else {
                Log.e("browser-frame", "prepare do refresh pull :" + i);
                sbVar = this.f679r;
            }
        } else {
            if (y >= i2) {
                return;
            }
            int i4 = this.f680s;
            if (i4 != 0) {
                if (i4 == 1) {
                    f0((zh.m3761K().m3770G() / 255.0f) * 0.025f, false);
                    return;
                }
                return;
            } else {
                Log.e("browser-frame", "prepare do refresh push :" + i);
                sbVar = this.f679r;
                i = -i;
            }
        }
        sbVar.mo1683b(i);
    }

    /* renamed from: z */
    public void m791z() {
        findViewById(com.xbrowser.play.R.id.mark_toolbar_container).setVisibility(0);
        setLayoutType(32773);
    }
}

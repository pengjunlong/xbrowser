package p000;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mmbox.xbrowser.BrowserActivity;

/* loaded from: classes.dex */
public class ne extends WebView {

    /* renamed from: A */
    public Runnable f2342A;

    /* renamed from: B */
    public View f2343B;

    /* renamed from: C */
    public FrameLayout f2344C;

    /* renamed from: a */
    public int f2345a;

    /* renamed from: b */
    public int f2346b;

    /* renamed from: c */
    public int f2347c;

    /* renamed from: d */
    public int f2348d;

    /* renamed from: e */
    public boolean f2349e;

    /* renamed from: f */
    public boolean f2350f;

    /* renamed from: g */
    public MotionEvent f2351g;

    /* renamed from: h */
    public String f2352h;

    /* renamed from: i */
    public boolean f2353i;

    /* renamed from: j */
    public boolean f2354j;

    /* renamed from: k */
    public boolean f2355k;

    /* renamed from: l */
    public int f2356l;

    /* renamed from: m */
    public FrameLayout.LayoutParams f2357m;

    /* renamed from: n */
    public VelocityTracker f2358n;

    /* renamed from: o */
    public float f2359o;

    /* renamed from: p */
    public Rect f2360p;

    /* renamed from: q */
    public int f2361q;

    /* renamed from: r */
    public float f2362r;

    /* renamed from: s */
    public int f2363s;

    /* renamed from: t */
    public float f2364t;

    /* renamed from: u */
    public boolean f2365u;

    /* renamed from: v */
    public boolean f2366v;

    /* renamed from: w */
    public int f2367w;

    /* renamed from: x */
    public int f2368x;

    /* renamed from: y */
    public Drawable f2369y;

    /* renamed from: z */
    public Drawable f2370z;

    /* renamed from: ne$a */
    public class RunnableC0478a implements Runnable {
        public RunnableC0478a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Animation loadAnimation = AnimationUtils.loadAnimation(ne.this.getContext(), R.anim.slide_out_right);
            loadAnimation.setInterpolator(new AccelerateInterpolator());
            ne.this.f2343B.startAnimation(loadAnimation);
            ne.this.f2343B.setVisibility(4);
            Log.i("web-scroll", ">>>> do  hide fast scroll");
        }
    }

    /* renamed from: ne$b */
    public class RunnableC0479b implements Runnable {
        public RunnableC0479b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ne.this.f2344C.addView(ne.this.f2343B, ne.this.f2357m);
        }
    }

    /* renamed from: ne$c */
    public class RunnableC0480c implements Runnable {
        public RunnableC0480c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ne.this.f2344C.removeView(ne.this.f2343B);
        }
    }

    /* renamed from: ne$d */
    public class RunnableC0481d implements Runnable {
        public RunnableC0481d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 1.0f, 100.0f, 0);
            MotionEvent obtain2 = MotionEvent.obtain(uptimeMillis, uptimeMillis + 10, 1, 1.0f, 100.0f, 0);
            ne.this.dispatchTouchEvent(obtain);
            ne.this.dispatchTouchEvent(obtain2);
        }
    }

    /* renamed from: ne$e */
    public class RunnableC0482e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f2375a;

        /* renamed from: b */
        public final /* synthetic */ int f2376b;

        /* renamed from: ne$e$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MotionEvent f2378a;

            public a(MotionEvent motionEvent) {
                this.f2378a = motionEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                ne.this.dispatchTouchEvent(this.f2378a);
            }
        }

        public RunnableC0482e(int i, int i2) {
            this.f2375a = i;
            this.f2376b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f2375a;
            int i2 = this.f2376b;
            MotionEvent.obtain(ne.this.f2351g);
            float f = i;
            float f2 = i2;
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, f, f2, 0);
            MotionEvent.obtain(uptimeMillis, uptimeMillis + 20, 2, i + 20, f2, 0);
            MotionEvent obtain2 = MotionEvent.obtain(uptimeMillis, uptimeMillis + 100, 1, f, f2, 0);
            ne.this.dispatchTouchEvent(obtain);
            ne.this.postDelayed(new a(obtain2), 100L);
        }
    }

    /* renamed from: ne$f */
    public class RunnableC0483f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f2380a;

        /* renamed from: b */
        public final /* synthetic */ int f2381b;

        /* renamed from: ne$f$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MotionEvent f2383a;

            /* renamed from: ne$f$a$a, reason: collision with other inner class name */
            public class RunnableC0791a implements Runnable {
                public RunnableC0791a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (ne.this.f2354j) {
                        return;
                    }
                    ne.this.loadUrl("javascript:select_text2(" + ne.this.f2345a + "," + ne.this.f2346b + "," + ne.this.getHeight() + "," + ne.this.getWidth() + ")");
                }
            }

            public a(MotionEvent motionEvent) {
                this.f2383a = motionEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                ne.this.dispatchTouchEvent(this.f2383a);
                ne.this.getHandler().post(new RunnableC0791a());
            }
        }

        public RunnableC0483f(int i, int i2) {
            this.f2380a = i;
            this.f2381b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f2380a;
            int i2 = this.f2381b;
            MotionEvent.obtain(ne.this.f2351g);
            float f = i;
            float f2 = i2;
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, f, f2, 0);
            MotionEvent.obtain(uptimeMillis, uptimeMillis + 20, 2, i + 20, f2, 0);
            MotionEvent obtain2 = MotionEvent.obtain(uptimeMillis, uptimeMillis + 700, 1, f, f2, 0);
            ne.this.dispatchTouchEvent(obtain);
            ne.this.postDelayed(new a(obtain2), 700L);
        }
    }

    public ne(Context context) {
        super(context);
        this.f2349e = false;
        this.f2350f = false;
        this.f2351g = null;
        this.f2352h = null;
        this.f2353i = false;
        this.f2354j = false;
        this.f2355k = false;
        this.f2357m = null;
        this.f2359o = 0.0f;
        this.f2360p = new Rect();
        this.f2361q = 0;
        this.f2362r = 0.0f;
        this.f2363s = 0;
        this.f2364t = 0.0f;
        this.f2365u = false;
        this.f2366v = false;
        this.f2368x = 0;
        this.f2369y = null;
        this.f2370z = null;
        this.f2342A = new RunnableC0478a();
        this.f2343B = null;
        this.f2344C = null;
        this.f2348d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f2356l = (int) getResources().getDimension(com.xbrowser.play.R.dimen.swipe_slop);
        this.f2343B = View.inflate(context, com.xbrowser.play.R.layout.fast_scroll_bar, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        this.f2357m = layoutParams;
        layoutParams.gravity = 5;
        this.f2344C = (FrameLayout) BrowserActivity.M0().findViewById(com.xbrowser.play.R.id.main_content);
        this.f2367w = (int) getResources().getDimension(com.xbrowser.play.R.dimen.max_scroll_speed);
        this.f2369y = getContext().getResources().getDrawable(com.xbrowser.play.R.drawable.ic_fast_ff);
        this.f2370z = getContext().getResources().getDrawable(com.xbrowser.play.R.drawable.ic_fast_back);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0) {
            View view = this.f2343B;
            if (view != null && view.getVisibility() == 0) {
                this.f2343B.getHitRect(this.f2360p);
            }
            this.f2365u = this.f2360p.contains(x, y);
            this.f2345a = (int) motionEvent.getX();
            this.f2346b = (int) motionEvent.getY();
            getHandler().removeCallbacks(this.f2342A);
            this.f2351g = MotionEvent.obtain(motionEvent);
            this.f2352h = null;
        } else if (action == 1) {
            MotionEvent.obtain(motionEvent);
        } else if (action == 2 && this.f2365u) {
            int i = this.f2347c;
            int i2 = i == 0 ? 0 : y - i;
            if (Math.abs(y - this.f2346b) >= this.f2348d) {
                View view2 = this.f2343B;
                view2.layout(view2.getLeft(), this.f2343B.getTop() + i2, this.f2343B.getRight(), this.f2343B.getBottom() + i2);
                m2354j(i2);
            }
            this.f2347c = y;
        }
        if (action == 3 || action == 1) {
            this.f2365u = false;
            m2351g();
        }
        if (this.f2365u && this.f2343B.getVisibility() == 0) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public void m2349e() {
        loadUrl("javascript:cancel_select()");
    }

    /* renamed from: f */
    public final void m2350f() {
        if (this.f2355k) {
            return;
        }
        loadUrl("javascript:hit_swipe_element(" + this.f2345a + "," + this.f2346b + "," + getHeight() + "," + getWidth() + ")");
        this.f2355k = true;
    }

    /* renamed from: g */
    public final void m2351g() {
        getHandler().removeCallbacks(this.f2342A);
        View view = this.f2343B;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        getHandler().postDelayed(this.f2342A, 3000L);
    }

    public String getHitTestData() {
        return this.f2352h;
    }

    public int getLastMotionX() {
        return this.f2345a;
    }

    public int getLastMotionY() {
        return this.f2346b;
    }

    /* renamed from: h */
    public final void m2352h() {
        this.f2366v = true;
        loadUrl("javascript:hit_test(" + this.f2345a + "," + this.f2346b + "," + getHeight() + "," + getWidth() + ")");
    }

    /* renamed from: i */
    public void m2353i(boolean z) {
        if (z) {
            this.f2354j = true;
        } else {
            this.f2354j = false;
            m2349e();
        }
    }

    /* renamed from: j */
    public final void m2354j(int i) {
        scrollBy(0, (int) (i * this.f2364t));
    }

    /* renamed from: k */
    public void m2355k() {
        scrollBy(0, getHeight() - BrowserActivity.M0().f552s.getHeight());
    }

    /* renamed from: l */
    public void m2356l() {
        scrollBy(0, -(getHeight() - BrowserActivity.M0().f552s.getHeight()));
    }

    /* renamed from: m */
    public final void m2357m() {
        BrowserActivity.M0().t1(0);
        if (this.f2368x != 0) {
            Log.i("video-seek", "seek " + this.f2368x);
            loadUrl("javascript:native_call_change_video_seek(" + this.f2368x + ")");
        }
    }

    /* renamed from: n */
    public void m2358n() {
        loadUrl("javascript:select_text(" + this.f2345a + "," + this.f2346b + "," + getHeight() + "," + getWidth() + ")");
    }

    /* renamed from: o */
    public void m2359o(int i, int i2) {
        post(new RunnableC0483f(i, i2));
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2344C != null) {
            this.f2343B.setVisibility(0);
            this.f2344C.post(new RunnableC0479b());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f2344C != null) {
            this.f2343B.setVisibility(4);
            this.f2344C.post(new RunnableC0480c());
        }
        Log.i("web-scroll", "deattch to main view");
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        float contentHeight = getContentHeight() * getScale();
        int measuredHeight = getMeasuredHeight();
        float f = measuredHeight;
        this.f2362r = contentHeight - f;
        int scrollY = getScrollY();
        boolean z = contentHeight / f > 5.0f;
        if (z && this.f2359o >= this.f2367w) {
            m2362r();
        }
        View view = this.f2343B;
        if (view == null || !z) {
            return;
        }
        float f2 = scrollY / this.f2362r;
        int measuredHeight2 = view.getMeasuredHeight();
        int i5 = measuredHeight - measuredHeight2;
        this.f2363s = i5;
        this.f2364t = this.f2362r / i5;
        this.f2361q = (int) (i5 * f2);
        View view2 = this.f2343B;
        view2.layout(view2.getLeft(), this.f2361q, this.f2343B.getRight(), this.f2361q + measuredHeight2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0178, code lost:
    
        if (r0 == 3) goto L56;
     */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ad m59b;
        Drawable drawable;
        StringBuilder sb;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2368x = 0;
            this.f2350f = false;
            this.f2359o = 0.0f;
            this.f2354j = false;
        }
        if (!this.f2354j) {
            if (action == 0) {
                VelocityTracker velocityTracker = this.f2358n;
                if (velocityTracker == null) {
                    this.f2358n = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                this.f2358n.addMovement(motionEvent);
                this.f2353i = false;
                this.f2349e = true;
                this.f2355k = false;
                m2352h();
            } else if (action == 2) {
                this.f2358n.addMovement(motionEvent);
                this.f2358n.computeCurrentVelocity(1000);
                this.f2359o = Math.abs(this.f2358n.getYVelocity());
                int x = (int) motionEvent.getX();
                if (Math.abs(this.f2345a - x) > this.f2356l - this.f2348d) {
                    m2350f();
                }
                int y = (int) motionEvent.getY();
                Math.abs(y - this.f2346b);
                if (BrowserActivity.M0().m0() == 1) {
                    Log.i("video-gesutre", ">>>> do seek >>>>>>");
                    int i = this.f2345a - x;
                    int i2 = this.f2346b - y;
                    if (Math.abs(i) > this.f2348d && Math.abs(i) > Math.abs(i2) / 2) {
                        float abs = (Math.abs(i) - this.f2348d) / 2.0f;
                        if (i > 0) {
                            this.f2368x = -((int) (abs * BrowserActivity.M0().w0()));
                            m59b = ad.m59b();
                            drawable = this.f2370z;
                            sb = new StringBuilder();
                        } else {
                            this.f2368x = (int) (abs * BrowserActivity.M0().w0());
                            m59b = ad.m59b();
                            drawable = this.f2369y;
                            sb = new StringBuilder();
                        }
                        sb.append("");
                        sb.append(oc.m2534k(Math.abs(this.f2368x) * 1000));
                        m59b.m62d(y, drawable, sb.toString());
                    }
                }
            } else {
                if (action == 1) {
                    this.f2349e = false;
                    int y2 = (int) motionEvent.getY();
                    int x2 = (int) motionEvent.getX();
                    boolean m2363s = m2363s();
                    if (Math.abs(this.f2346b - y2) < this.f2348d && Math.abs(this.f2345a - x2) < this.f2348d && motionEvent.getEventTime() - motionEvent.getDownTime() < 500) {
                        if (rd.m2851M().f2805F && m2363s) {
                            int i3 = this.f2346b;
                            int height = getHeight() / 2;
                            boolean z = this.f2350f;
                            if (i3 > height) {
                                if (!z) {
                                    m2355k();
                                }
                            } else if (!z) {
                                m2356l();
                            }
                        }
                        if (BrowserActivity.M0().f539f == 1) {
                            loadUrl("javascript:update_element_state()");
                        }
                    }
                    if (rd.m2851M().f2805F && Math.abs(this.f2346b - y2) < this.f2348d) {
                        Math.abs(this.f2345a - x2);
                    }
                }
                m2357m();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        String url = getUrl();
        if (!TextUtils.isEmpty(url)) {
            String host = Uri.parse(url).getHost();
            if (!TextUtils.isEmpty(host) && td.m3094s().m3109c(host)) {
                if (i != 8) {
                    super.onWindowVisibilityChanged(0);
                    return;
                }
                return;
            }
        }
        super.onWindowVisibilityChanged(i);
    }

    /* renamed from: p */
    public void m2360p() {
        post(new RunnableC0481d());
    }

    /* renamed from: q */
    public void m2361q(int i, int i2) {
        post(new RunnableC0482e(i, i2));
    }

    /* renamed from: r */
    public final void m2362r() {
        this.f2343B.setVisibility(0);
        BrowserActivity.M0().v0().m759E(false);
    }

    /* renamed from: s */
    public final boolean m2363s() {
        WebView.HitTestResult hitTestResult = getHitTestResult();
        if (hitTestResult == null) {
            return false;
        }
        int type = hitTestResult.getType();
        return type == 0 || type == 5;
    }

    public void setHitTestData(String str) {
        this.f2352h = str;
    }
}

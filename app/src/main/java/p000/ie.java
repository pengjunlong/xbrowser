package p000;

import android.content.Context;
import android.widget.FrameLayout;
import com.mmbox.widget.swiperefresh.SwipeRefreshLayout;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ie implements sb {

    /* renamed from: a */
    public final SwipeRefreshLayout f1784a;

    /* renamed from: b */
    public BrowserFrameLayout f1785b;

    /* renamed from: c */
    public Runnable f1786c;

    /* renamed from: d */
    public String f1787d;

    /* renamed from: ie$a */
    public class C0389a implements SwipeRefreshLayout.InterfaceC0111h {

        /* renamed from: a */
        public final /* synthetic */ BrowserFrameLayout f1788a;

        public C0389a(BrowserFrameLayout browserFrameLayout) {
            this.f1788a = browserFrameLayout;
        }

        @Override // com.mmbox.widget.swiperefresh.SwipeRefreshLayout.InterfaceC0111h
        /* renamed from: a */
        public void mo615a() {
            ie.this.m1685i();
            ie.this.f1784a.postDelayed(ie.this.m1688l(), 7500L);
            if (ie.this.f1787d == null) {
                ie.this.f1787d = this.f1788a.getContext().getResources().getString(R.string.accessibility_swipe_refresh);
            }
            this.f1788a.getEventListener().mo682a(0);
        }
    }

    /* renamed from: ie$b */
    public class RunnableC0390b implements Runnable {
        public RunnableC0390b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ie.this.f1784a.setRefreshing(false);
        }
    }

    public ie(Context context) {
        SwipeRefreshLayout swipeRefreshLayout = new SwipeRefreshLayout(context);
        this.f1784a = swipeRefreshLayout;
        swipeRefreshLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f1784a.setColorSchemeResources(android.R.color.holo_red_light);
        this.f1784a.setSize(1);
        this.f1784a.setEnabled(false);
    }

    @Override // p000.sb
    /* renamed from: a */
    public void mo1682a(boolean z) {
        this.f1784a.m611w(z);
    }

    @Override // p000.sb
    /* renamed from: b */
    public void mo1683b(float f) {
        this.f1784a.m610v(f);
    }

    /* renamed from: h */
    public final void m1684h() {
        if (this.f1785b != null && this.f1784a.getParent() == null) {
            this.f1785b.getMainContainer().addView(this.f1784a);
        }
    }

    /* renamed from: i */
    public final void m1685i() {
        Runnable runnable = this.f1786c;
        if (runnable != null) {
            this.f1784a.removeCallbacks(runnable);
        }
    }

    /* renamed from: j */
    public final void m1686j() {
        if (this.f1785b == null || this.f1784a.getParent() == null) {
            return;
        }
        this.f1785b.getMainContainer().removeView(this.f1784a);
    }

    /* renamed from: k */
    public void m1687k() {
        if (this.f1784a.m608t()) {
            m1685i();
            this.f1784a.postDelayed(m1688l(), 500L);
        }
    }

    /* renamed from: l */
    public final Runnable m1688l() {
        if (this.f1786c == null) {
            this.f1786c = new RunnableC0390b();
        }
        return this.f1786c;
    }

    /* renamed from: m */
    public void m1689m() {
        m1685i();
        this.f1784a.m612x();
        m1686j();
    }

    /* renamed from: n */
    public void m1690n(BrowserFrameLayout browserFrameLayout) {
        BrowserFrameLayout browserFrameLayout2 = this.f1785b;
        if (browserFrameLayout2 == browserFrameLayout) {
            return;
        }
        if (browserFrameLayout2 != null) {
            m1691o(false);
            m1685i();
            this.f1784a.setOnRefreshListener(null);
            this.f1785b.setOverscrollRefreshHandler(null);
        }
        this.f1785b = browserFrameLayout;
        if (browserFrameLayout == null) {
            return;
        }
        m1691o(true);
        this.f1784a.setOnRefreshListener(new C0389a(browserFrameLayout));
        browserFrameLayout.setOverscrollRefreshHandler(this);
    }

    /* renamed from: o */
    public void m1691o(boolean z) {
        this.f1784a.setEnabled(z);
        if (z) {
            return;
        }
        m1689m();
    }

    @Override // p000.sb
    public boolean start() {
        m1684h();
        return this.f1784a.m600A();
    }
}

package p000;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class mc {

    /* renamed from: a */
    public View f2234a;

    /* renamed from: b */
    public FrameLayout f2235b;

    /* renamed from: c */
    public int f2236c;

    /* renamed from: d */
    public FrameLayout.LayoutParams f2237d;

    /* renamed from: e */
    public int f2238e;

    /* renamed from: f */
    public boolean f2239f = true;

    /* renamed from: g */
    public Activity f2240g;

    /* renamed from: h */
    public int f2241h;

    /* renamed from: mc$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC0460a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0460a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (mc.this.f2239f) {
                mc mcVar = mc.this;
                mcVar.f2238e = mcVar.f2234a.getHeight();
                mc.this.f2239f = false;
            }
            Log.i("screen_size", ">>>>>>>>> browser window:" + mc.this.f2235b.getHeight());
            Log.i("screen_size", ">>>>>>>>> h:" + mc.this.f2240g.getWindow().getDecorView().getHeight() + " w" + mc.this.f2240g.getWindow().getDecorView().getWidth() + " contentH:" + mc.this.f2238e);
            mc.this.m2239k();
        }
    }

    public mc(Activity activity) {
        activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
        this.f2241h = (int) activity.getResources().getDimension(R.dimen.bottom_toolbar_height);
        this.f2240g = activity;
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
        FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(R.id.main_root);
        this.f2235b = frameLayout2;
        if (frameLayout2 != null) {
            Log.i("screen_size", ">>>>>>>>> browser window:" + this.f2235b.getHeight());
        }
        View childAt = frameLayout.getChildAt(0);
        this.f2234a = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0460a());
        this.f2237d = (FrameLayout.LayoutParams) this.f2234a.getLayoutParams();
    }

    /* renamed from: i */
    public static void m2237i(Activity activity) {
        new mc(activity);
    }

    /* renamed from: j */
    public final int m2238j() {
        Rect rect = new Rect();
        this.f2234a.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    /* renamed from: k */
    public final void m2239k() {
        FrameLayout.LayoutParams layoutParams;
        int i;
        int m2238j = m2238j();
        if (m2238j != this.f2236c) {
            int height = this.f2234a.getRootView().getHeight();
            int i2 = height - m2238j;
            if (i2 > height / 4) {
                Log.i("screen_size", ">>>>>>>>> usableHeight: + " + height + "usableHeightNow:" + m2238j);
                if (Build.VERSION.SDK_INT >= 19) {
                    layoutParams = this.f2237d;
                    i = (height - i2) + this.f2241h;
                } else {
                    layoutParams = this.f2237d;
                    i = height - i2;
                }
                layoutParams.height = i;
            } else {
                this.f2237d.height = -1;
            }
            this.f2234a.requestLayout();
            this.f2236c = m2238j;
        }
    }
}

package p000;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.mmbox.widget.BrowserMainContainer;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import p000.ob;

/* loaded from: classes.dex */
public abstract class kb {

    /* renamed from: m */
    public static int f1968m;

    /* renamed from: a */
    public FrameLayout f1969a;

    /* renamed from: b */
    public C0420h f1970b;

    /* renamed from: c */
    public ob.InterfaceC0493a f1971c;

    /* renamed from: d */
    public C0419g f1972d;

    /* renamed from: e */
    public Context f1973e;

    /* renamed from: f */
    public int f1974f;

    /* renamed from: g */
    public int f1975g;

    /* renamed from: h */
    public View f1976h;

    /* renamed from: i */
    public DialogInterface.OnDismissListener f1977i;

    /* renamed from: j */
    public HashMap<String, String> f1978j;

    /* renamed from: k */
    public boolean f1979k;

    /* renamed from: l */
    public TouchDelegate f1980l;

    /* renamed from: kb$a */
    public class C0413a extends TouchDelegate {
        public C0413a(Rect rect, View view) {
            super(rect, view);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!kb.this.m1892v() || motionEvent.getActionMasked() != 0) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = new Rect();
            kb.this.f1970b.getHitRect(rect);
            if (rect.contains((int) x, (int) y)) {
                return false;
            }
            kb.this.m1891u();
            return true;
        }
    }

    /* renamed from: kb$b */
    public class C0414b extends ViewOutlineProvider {
        public C0414b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(new Rect(0, 0, kb.this.f1970b.getWidth(), kb.this.f1970b.getHeight()));
        }
    }

    /* renamed from: kb$c */
    public class C0415c implements AdapterView.OnItemClickListener {
        public C0415c() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.Adapter] */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ob obVar = (ob) adapterView.getAdapter().getItem(i);
            if (!obVar.mo2495i()) {
                kb.this.m1891u();
            }
            kb.this.f1971c.mo406D(obVar, null);
        }
    }

    /* renamed from: kb$d */
    public class AnimationAnimationListenerC0416d implements Animation.AnimationListener {
        public AnimationAnimationListenerC0416d(kb kbVar) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: kb$e */
    public class AnimationAnimationListenerC0417e implements Animation.AnimationListener {
        public AnimationAnimationListenerC0417e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kb.this.m1885m();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: kb$f */
    public class RunnableC0418f implements Runnable {
        public RunnableC0418f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kb kbVar = kb.this;
            kbVar.f1969a.removeView(kbVar.f1970b);
            kb.this.f1979k = false;
        }
    }

    /* renamed from: kb$g */
    public class C0419g extends BaseAdapter {

        /* renamed from: a */
        public ArrayList<ob> f1986a = new ArrayList<>(5);

        /* renamed from: kb$g$a */
        public class a implements Comparator<ob> {
            public a(C0419g c0419g) {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ob obVar, ob obVar2) {
                return obVar.mo2501o() - obVar2.mo2501o();
            }
        }

        public C0419g() {
        }

        /* renamed from: a */
        public void m1896a(ob obVar) {
            this.f1986a.add(obVar);
        }

        /* renamed from: b */
        public void m1897b(View view, int i) {
            ob obVar = (ob) getItem(i);
            ((TextView) view.findViewById(R.id.menu_item_title)).setText(obVar.mo2487a());
            ((ImageView) view.findViewById(R.id.menu_item_icon)).setImageDrawable(obVar.mo2496j());
            view.setTag(obVar);
            kb.this.mo1808x(view, i);
        }

        /* renamed from: c */
        public void m1898c() {
            this.f1986a.clear();
        }

        /* renamed from: d */
        public void m1899d(ob obVar) {
            this.f1986a.remove(obVar);
        }

        /* renamed from: e */
        public void m1900e() {
            Collections.sort(this.f1986a, new a(this));
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f1986a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.f1986a.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return this.f1986a.get(i).mo2502p();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View mo1805l = kb.this.mo1805l();
            m1897b(mo1805l, i);
            return mo1805l;
        }
    }

    /* renamed from: kb$h */
    public class C0420h extends FrameLayout {
        public C0420h(Context context) {
            super(context);
            setFocusable(true);
            setFocusableInTouchMode(true);
            setId(4665);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            super.dispatchDraw(canvas);
            canvas.drawColor(kb.f1968m << 24);
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            if (keyEvent.getKeyCode() == 4) {
                kb.this.m1891u();
                return true;
            }
            if (keyEvent.getKeyCode() == 82) {
                return false;
            }
            return super.onKeyDown(i, keyEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) && motionEvent.getAction() != 4) {
                super.onTouchEvent(motionEvent);
                return true;
            }
            kb.this.m1891u();
            return true;
        }
    }

    public kb(FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2) {
        this(frameLayout, interfaceC0493a, i, i2, true);
    }

    public kb(FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2, boolean z) {
        this.f1972d = null;
        this.f1976h = null;
        this.f1978j = null;
        this.f1979k = false;
        this.f1980l = null;
        Rect rect = new Rect();
        frameLayout.getHitRect(rect);
        this.f1980l = new C0413a(rect, frameLayout);
        this.f1974f = i;
        this.f1975g = i2;
        this.f1969a = frameLayout;
        this.f1970b = new C0420h(frameLayout.getContext());
        if (Build.VERSION.SDK_INT >= 21 && z) {
            this.f1970b.setElevation((int) frameLayout.getContext().getResources().getDimension(R.dimen.menu_shadow_elevation));
            this.f1970b.setOutlineProvider(new C0414b());
        }
        this.f1971c = interfaceC0493a;
        this.f1973e = frameLayout.getContext();
        this.f1972d = new C0419g();
    }

    /* renamed from: B */
    public void m1873B(View view) {
        this.f1976h = view;
        this.f1970b.removeAllViews();
        this.f1970b.addView(view);
    }

    /* renamed from: C */
    public void mo1874C(int i, int i2, int i3) {
        mo1875E(i, i2, i3, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1875E(int i, int i2, int i3, boolean z) {
        Animation mo1807t;
        BrowserMainContainer browserMainContainer;
        if (m1892v() || mo1889r() == 0) {
            return;
        }
        this.f1972d.m1900e();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f1974f, this.f1975g);
        layoutParams.gravity = i3;
        this.f1970b.getWidth();
        this.f1970b.getHeight();
        int m2302E = nc.m2298A().m2302E();
        int m2303F = nc.m2298A().m2303F();
        if (this.f1975g < 0) {
            int mo1893w = mo1893w();
            int i4 = this.f1974f;
            int dimension = (int) m1886n().getResources().getDimension(R.dimen.ctx_menu_right_margin);
            int dimension2 = (int) m1886n().getResources().getDimension(R.dimen.ctx_menu_top_margin);
            if (i + i4 + dimension > m2303F) {
                i = (m2303F - i4) - dimension;
            }
            if (i2 + mo1893w + dimension2 > m2302E && (i2 = (m2302E - mo1893w) - dimension2) < 0) {
                i2 = dimension2;
            }
        }
        if (i3 != 51) {
            if (i3 == 83) {
                layoutParams.leftMargin = i;
                layoutParams.bottomMargin = i2;
                this.f1976h.measure(0, 0);
                mo1807t = mo1807t();
                if (mo1807t != null) {
                    mo1807t.setAnimationListener(new AnimationAnimationListenerC0416d(this));
                    this.f1976h.startAnimation(mo1807t);
                }
                browserMainContainer = (BrowserMainContainer) this.f1969a.findViewById(R.id.main_content);
                if (browserMainContainer != null) {
                    browserMainContainer.m556a(z);
                }
                this.f1969a.removeView(this.f1970b);
                this.f1969a.addView(this.f1970b, layoutParams);
                this.f1979k = true;
                this.f1969a.setTouchDelegate(this.f1980l);
                this.f1970b.requestFocus();
                mo1876F();
            }
            layoutParams.gravity = 51;
        }
        layoutParams.leftMargin = i;
        layoutParams.topMargin = i2;
        this.f1976h.measure(0, 0);
        mo1807t = mo1807t();
        if (mo1807t != null) {
        }
        browserMainContainer = (BrowserMainContainer) this.f1969a.findViewById(R.id.main_content);
        if (browserMainContainer != null) {
        }
        this.f1969a.removeView(this.f1970b);
        this.f1969a.addView(this.f1970b, layoutParams);
        this.f1979k = true;
        this.f1969a.setTouchDelegate(this.f1980l);
        this.f1970b.requestFocus();
        mo1876F();
    }

    /* renamed from: F */
    public void mo1876F() {
        this.f1972d.notifyDataSetChanged();
    }

    /* renamed from: d */
    public ob m1877d(CharSequence charSequence, int i) {
        return m1878e(charSequence, i, 0);
    }

    /* renamed from: e */
    public ob m1878e(CharSequence charSequence, int i, int i2) {
        return m1879f(charSequence, null, i, i2);
    }

    /* renamed from: f */
    public ob m1879f(CharSequence charSequence, Drawable drawable, int i, int i2) {
        return mo1880g(charSequence, drawable, i, i2, null);
    }

    /* renamed from: g */
    public ob mo1880g(CharSequence charSequence, Drawable drawable, int i, int i2, Object obj) {
        rb rbVar = new rb();
        rbVar.mo2491e(charSequence);
        rbVar.mo2489c(drawable);
        rbVar.mo2492f(i);
        rbVar.mo2493g(i2);
        rbVar.mo2494h(obj);
        this.f1972d.m1896a(rbVar);
        return rbVar;
    }

    /* renamed from: h */
    public void m1881h(ob obVar) {
        this.f1972d.m1896a(obVar);
    }

    /* renamed from: i */
    public void m1882i(AbsListView absListView) {
        absListView.setOnItemClickListener(new C0415c());
    }

    /* renamed from: j */
    public void m1883j(AbsListView absListView) {
        if (Build.VERSION.SDK_INT < 11) {
            absListView.setAdapter((AbsListView) this.f1972d);
        } else {
            absListView.setAdapter((ListAdapter) this.f1972d);
        }
        m1882i(absListView);
    }

    /* renamed from: k */
    public void mo1884k() {
        this.f1972d.m1898c();
        HashMap<String, String> hashMap = this.f1978j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: l */
    public abstract View mo1805l();

    /* renamed from: m */
    public final void m1885m() {
        new Handler().post(new RunnableC0418f());
        DialogInterface.OnDismissListener onDismissListener = this.f1977i;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }

    /* renamed from: n */
    public Context m1886n() {
        return this.f1973e;
    }

    /* renamed from: o */
    public String m1887o(String str) {
        HashMap<String, String> hashMap = this.f1978j;
        if (hashMap != null) {
            return hashMap.get(str);
        }
        return null;
    }

    /* renamed from: p */
    public Animation mo1806p() {
        return null;
    }

    /* renamed from: q */
    public Rect m1888q() {
        Rect rect = new Rect();
        C0420h c0420h = this.f1970b;
        if (c0420h != null) {
            c0420h.getHitRect(rect);
        }
        return rect;
    }

    /* renamed from: r */
    public int mo1889r() {
        return this.f1972d.getCount();
    }

    /* renamed from: s */
    public View m1890s() {
        return this.f1976h;
    }

    /* renamed from: t */
    public Animation mo1807t() {
        return null;
    }

    /* renamed from: u */
    public void m1891u() {
        BrowserMainContainer browserMainContainer = (BrowserMainContainer) this.f1969a.findViewById(R.id.main_content);
        if (browserMainContainer != null) {
            browserMainContainer.m556a(false);
        }
        Animation mo1806p = mo1806p();
        if (mo1806p == null || !this.f1979k) {
            m1885m();
        } else {
            mo1806p.setAnimationListener(new AnimationAnimationListenerC0417e());
            this.f1976h.startAnimation(mo1806p);
        }
        this.f1979k = false;
        this.f1969a.setTouchDelegate(null);
    }

    /* renamed from: v */
    public boolean m1892v() {
        return this.f1979k;
    }

    /* renamed from: w */
    public int mo1893w() {
        return -1;
    }

    /* renamed from: x */
    public abstract void mo1808x(View view, int i);

    /* renamed from: y */
    public void m1894y(String str, String str2) {
        if (this.f1978j == null) {
            this.f1978j = new HashMap<>();
        }
        this.f1978j.put(str, str2);
    }

    /* renamed from: z */
    public void m1895z(ob.InterfaceC0493a interfaceC0493a) {
        this.f1971c = interfaceC0493a;
    }
}

package p000;

import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.xbrowser.play.R;
import java.util.ArrayList;
import p000.kb;
import p000.ob;

/* loaded from: classes.dex */
public class qd extends kb {

    /* renamed from: n */
    public ArrayList<ob> f2716n;

    /* renamed from: o */
    public ArrayList<C0547b> f2717o;

    /* renamed from: p */
    public C0546a f2718p;

    /* renamed from: q */
    public hd f2719q;

    /* renamed from: r */
    public ViewPager f2720r;

    /* renamed from: qd$a */
    public class C0546a extends o1 {
        public C0546a() {
        }

        @Override // p000.o1
        /* renamed from: a */
        public void mo2460a(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(((C0547b) qd.this.f2717o.get(i)).f2723b);
        }

        @Override // p000.o1
        /* renamed from: d */
        public int mo2463d() {
            return qd.this.f2717o.size();
        }

        @Override // p000.o1
        /* renamed from: g */
        public Object mo2466g(ViewGroup viewGroup, int i) {
            GridView gridView = ((C0547b) qd.this.f2717o.get(i)).f2723b;
            viewGroup.addView(gridView);
            return gridView;
        }

        @Override // p000.o1
        /* renamed from: h */
        public boolean mo2467h(View view, Object obj) {
            return view == obj;
        }
    }

    /* renamed from: qd$b */
    public class C0547b {

        /* renamed from: a */
        public kb.C0419g f2722a = null;

        /* renamed from: b */
        public GridView f2723b = null;

        public C0547b(qd qdVar) {
        }
    }

    public qd(FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2) {
        super(frameLayout, interfaceC0493a, i, i2, false);
        this.f2716n = null;
        this.f2718p = null;
        this.f2719q = null;
        this.f2720r = null;
        View m2800H = m2800H();
        this.f2717o = new ArrayList<>();
        this.f2718p = new C0546a();
        this.f2716n = new ArrayList<>();
        ViewPager viewPager = (ViewPager) m2800H.findViewById(R.id.pager);
        this.f2720r = viewPager;
        viewPager.setAdapter(this.f2718p);
        hd hdVar = (hd) m2800H.findViewById(R.id.indicator);
        this.f2719q = hdVar;
        hdVar.setViewPager(this.f2720r);
        m1873B(m2800H);
    }

    @Override // p000.kb
    /* renamed from: C */
    public void mo1874C(int i, int i2, int i3) {
        if (this.f2717o.size() == 0 || xd.m3515i().m3528n()) {
            m2802J();
        }
        m1890s().requestFocus();
        super.mo1875E(i, i2, i3, true);
    }

    @Override // p000.kb
    /* renamed from: F */
    public void mo1876F() {
        this.f2718p.m2468i();
    }

    /* renamed from: H */
    public View m2800H() {
        return zh.m3761K().m3801o();
    }

    /* renamed from: I */
    public ob m2801I(int i) {
        for (int i2 = 0; i2 < this.f2716n.size(); i2++) {
            ob obVar = this.f2716n.get(i2);
            if (obVar.mo2502p() == i) {
                return obVar;
            }
        }
        return null;
    }

    /* renamed from: J */
    public final void m2802J() {
        int i;
        this.f2717o.clear();
        int size = this.f2716n.size();
        int i2 = size % 12 == 0 ? size / 12 : (size / 12) + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            C0547b c0547b = new C0547b(this);
            c0547b.f2723b = (GridView) View.inflate(this.f1973e, R.layout.main_menu_view, null);
            c0547b.f2722a = new kb.C0419g();
            for (int i4 = 0; i4 < 12; i4++) {
                int i5 = (i3 * 12) + i4;
                if (i5 < this.f2716n.size()) {
                    c0547b.f2722a.m1896a(this.f2716n.get(i5));
                }
            }
            c0547b.f2722a.m1900e();
            c0547b.f2723b.setAdapter((ListAdapter) c0547b.f2722a);
            m1882i(c0547b.f2723b);
            this.f2717o.add(c0547b);
        }
        int dimension = (int) m1886n().getResources().getDimension(R.dimen.main_menu_col_width);
        ViewGroup.LayoutParams layoutParams = this.f2720r.getLayoutParams();
        if (size > 4) {
            if (size <= 8) {
                i = dimension * 2;
            }
            this.f2718p.m2468i();
            this.f2719q.mo616a();
        }
        i = dimension * 1;
        layoutParams.height = i;
        this.f2720r.setLayoutParams(layoutParams);
        this.f2718p.m2468i();
        this.f2719q.mo616a();
    }

    /* renamed from: K */
    public void m2803K(int i) {
        ob m2801I = m2801I(i);
        int indexOf = this.f2716n.indexOf(m2801I);
        if (indexOf >= 0) {
            GridView gridView = this.f2717o.get(indexOf / 12).f2723b;
            int i2 = indexOf % 12;
            View childAt = gridView.getChildAt(i2);
            ((TextView) childAt.findViewById(R.id.menu_item_title)).setText(m2801I.mo2487a());
            ((ImageView) childAt.findViewById(R.id.menu_item_icon)).setImageDrawable(m2801I.mo2496j());
            childAt.setTag(m2801I);
            mo1808x(childAt, i2);
        }
    }

    @Override // p000.kb
    /* renamed from: g */
    public ob mo1880g(CharSequence charSequence, Drawable drawable, int i, int i2, Object obj) {
        rb rbVar = new rb();
        rbVar.mo2491e(charSequence);
        rbVar.mo2489c(drawable);
        rbVar.mo2492f(i);
        rbVar.mo2493g(i2);
        rbVar.mo2494h(obj);
        this.f2716n.add(rbVar);
        return rbVar;
    }

    @Override // p000.kb
    /* renamed from: k */
    public void mo1884k() {
        this.f1972d.m1898c();
        this.f2716n.clear();
        this.f2717o.clear();
    }

    @Override // p000.kb
    /* renamed from: l */
    public View mo1805l() {
        return zh.m3761K().m3800n(null);
    }

    @Override // p000.kb
    /* renamed from: p */
    public Animation mo1806p() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, m1890s().getMeasuredHeight());
        translateAnimation.setDuration(200L);
        return translateAnimation;
    }

    @Override // p000.kb
    /* renamed from: r */
    public int mo1889r() {
        return this.f2716n.size();
    }

    @Override // p000.kb
    /* renamed from: t */
    public Animation mo1807t() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, m1890s().getMeasuredHeight(), 0.0f);
        translateAnimation.setDuration(200L);
        return translateAnimation;
    }

    @Override // p000.kb
    /* renamed from: x */
    public void mo1808x(View view, int i) {
        zh.m3761K().m3764A().mo1508k(view);
    }
}

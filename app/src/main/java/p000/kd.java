package p000;

import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import p000.ob;

/* loaded from: classes.dex */
public class kd extends kb {

    /* renamed from: n */
    public ListView f1995n;

    /* renamed from: o */
    public View f1996o;

    /* renamed from: p */
    public View f1997p;

    /* renamed from: q */
    public boolean f1998q;

    /* renamed from: r */
    public int f1999r;

    /* renamed from: s */
    public int f2000s;

    /* renamed from: kd$a */
    public class C0421a implements AbsListView.OnScrollListener {
        public C0421a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            kd kdVar;
            int i4;
            Log.i("scroll", "scroll-lvp:" + absListView.getLastVisiblePosition());
            Log.i("scroll", "scroll-fvp:" + absListView.getFirstVisiblePosition());
            Log.i("scroll", "scroll-first-item:" + i);
            Log.i("scroll", "scroll-visable-count:" + i2);
            if (kd.this.f1998q) {
                if (absListView.getFirstVisiblePosition() == 0) {
                    kdVar = kd.this;
                    i4 = 0;
                } else if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
                    kd.this.m1909L(1);
                    return;
                } else {
                    kdVar = kd.this;
                    i4 = 2;
                }
                kdVar.m1909L(i4);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            kd kdVar;
            int i2;
            if (i == 0) {
                kd kdVar2 = kd.this;
                if (!kdVar2.f1998q) {
                    kdVar2.m1909L(-1);
                    return;
                }
                if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
                    kd.this.m1909L(1);
                    return;
                }
                if (absListView.getFirstVisiblePosition() == 0) {
                    kdVar = kd.this;
                    i2 = 0;
                } else {
                    kdVar = kd.this;
                    i2 = 2;
                }
                kdVar.m1909L(i2);
            }
        }
    }

    /* renamed from: kd$b */
    public interface InterfaceC0422b extends ob.InterfaceC0493a {
        /* renamed from: A */
        boolean mo830A(kd kdVar, View view, ContextMenu.ContextMenuInfo contextMenuInfo);
    }

    public kd(FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2) {
        super(frameLayout, interfaceC0493a, i, i2);
        this.f1995n = null;
        this.f1996o = null;
        this.f1997p = null;
        this.f1998q = false;
        this.f2000s = -1;
        this.f1973e = frameLayout.getContext();
        View mo1802H = mo1802H();
        this.f1999r = (int) this.f1973e.getResources().getDimension(R.dimen.scroll_indictor_height);
        ListView listView = (ListView) mo1802H.findViewById(mo1803K());
        this.f1995n = listView;
        listView.setOnScrollListener(new C0421a());
        this.f1996o = mo1802H.findViewById(R.id.top_more);
        this.f1997p = mo1802H.findViewById(R.id.bottom_more);
        m1883j(this.f1995n);
        m1873B(mo1802H);
    }

    /* renamed from: H */
    public View mo1802H() {
        return zh.m3761K().m3795i(m1886n());
    }

    /* renamed from: I */
    public int m1907I() {
        int dimension = (int) m1886n().getResources().getDimension(R.dimen.context_menu_item_height);
        return ((BrowserActivity.M0().v0().getHeight() / dimension) * dimension) - (dimension / 3);
    }

    /* renamed from: J */
    public int m1908J() {
        return (((int) m1886n().getResources().getDimension(R.dimen.context_menu_item_height)) * this.f1972d.getCount()) + 10;
    }

    /* renamed from: K */
    public int mo1803K() {
        return R.id.context_menu_list_view;
    }

    /* renamed from: L */
    public final int m1909L(int i) {
        View view;
        View m1890s = m1890s();
        if (m1890s == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = m1890s.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f1995n.getLayoutParams();
        if (i == -1) {
            layoutParams.height = m1908J();
            layoutParams2.bottomMargin = 0;
            layoutParams2.topMargin = 0;
            this.f1995n.setLayoutParams(layoutParams2);
            this.f1996o.setVisibility(4);
            this.f1997p.setVisibility(4);
            m1890s.setLayoutParams(layoutParams);
            this.f2000s = i;
        } else if (i != this.f2000s) {
            if (i == 0) {
                this.f1997p.setVisibility(0);
                view = this.f1996o;
            } else if (i == 1) {
                this.f1996o.setVisibility(0);
                view = this.f1997p;
            } else if (i == 2) {
                this.f1996o.setVisibility(0);
                this.f1997p.setVisibility(0);
                this.f2000s = i;
                layoutParams.height = m1907I();
                int i2 = this.f1999r;
                layoutParams2.bottomMargin = i2;
                layoutParams2.topMargin = i2;
                m1890s.setLayoutParams(layoutParams);
                this.f1995n.setLayoutParams(layoutParams2);
            }
            view.setVisibility(4);
            this.f2000s = i;
            layoutParams.height = m1907I();
            int i22 = this.f1999r;
            layoutParams2.bottomMargin = i22;
            layoutParams2.topMargin = i22;
            m1890s.setLayoutParams(layoutParams);
            this.f1995n.setLayoutParams(layoutParams2);
        }
        return layoutParams.height;
    }

    @Override // p000.kb
    /* renamed from: l */
    public View mo1805l() {
        return zh.m3761K().m3794h();
    }

    @Override // p000.kb
    /* renamed from: w */
    public int mo1893w() {
        if (m1908J() > m1907I()) {
            this.f1998q = true;
            return m1909L(0);
        }
        this.f1998q = false;
        return m1909L(-1);
    }

    @Override // p000.kb
    /* renamed from: x */
    public void mo1808x(View view, int i) {
        zh.m3761K().m3764A().mo1508k(view);
    }
}

package p000;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListView;
import com.xbrowser.play.R;
import p000.ob;
import p000.tb;

/* loaded from: classes.dex */
public class yd extends kb implements ob.InterfaceC0493a, View.OnClickListener {

    /* renamed from: n */
    public pb f3667n;

    /* renamed from: o */
    public ListView f3668o;

    /* renamed from: yd$a */
    public class ViewOnTouchListenerC0726a implements View.OnTouchListener {
        public ViewOnTouchListenerC0726a(yd ydVar) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* renamed from: yd$b */
    public class C0727b implements tb.InterfaceC0620e {
        public C0727b() {
        }

        @Override // p000.tb.InterfaceC0620e
        /* renamed from: a */
        public boolean mo3082a(int i) {
            return true;
        }

        @Override // p000.tb.InterfaceC0620e
        /* renamed from: b */
        public void mo3083b(ListView listView, int[] iArr) {
            Log.i("muti-win", "got reverseSortedPositions count" + iArr.length);
            for (int i : iArr) {
                rb rbVar = (rb) yd.this.f1972d.getItem(i);
                yd.this.f1972d.m1899d(rbVar);
                yd.this.f3667n.mo794e((String) rbVar.mo2497k());
            }
        }
    }

    /* renamed from: yd$c */
    public class ViewOnClickListenerC0728c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ob f3670a;

        public ViewOnClickListenerC0728c(ob obVar) {
            this.f3670a = obVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yd.this.f3667n.mo794e((String) this.f3670a.mo2497k());
        }
    }

    public yd(FrameLayout frameLayout, pb pbVar) {
        super(frameLayout, null, -1, -2, false);
        this.f3667n = null;
        this.f3668o = null;
        this.f3667n = pbVar;
        View m3601K = m3601K();
        this.f3668o = (ListView) m3601K.findViewById(R.id.muti_window_list_view);
        m3601K.setClickable(false);
        m3601K.setOnTouchListener(new ViewOnTouchListenerC0726a(this));
        m1883j(this.f3668o);
        m1873B(m3601K);
        m1895z(this);
        ((ImageButton) m3601K.findViewById(R.id.btn_new_window)).setOnClickListener(this);
        ((ImageButton) m3601K.findViewById(R.id.btn_clean_all_tab)).setOnClickListener(this);
        ((ImageButton) m3601K.findViewById(R.id.btn_crete_incognito_tab)).setOnClickListener(this);
        tb tbVar = new tb(this.f3668o, new C0727b());
        this.f3668o.setOnTouchListener(tbVar);
        this.f3668o.setOnScrollListener(tbVar.m3079h());
    }

    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
        rb rbVar = (rb) obVar;
        if (!(rbVar.mo2497k() instanceof String)) {
            throw new IllegalStateException("Make sure you specifyed winowId when add muit-window-indicator");
        }
        this.f3667n.mo793d((String) rbVar.mo2497k());
    }

    @Override // p000.kb
    /* renamed from: E */
    public void mo1875E(int i, int i2, int i3, boolean z) {
        super.mo1875E(i, i2, i3, z);
        int i4 = 0;
        while (true) {
            if (i4 >= this.f1972d.getCount()) {
                i4 = -1;
                break;
            } else if (((ob) this.f1972d.getItem(i4)).mo2499m()) {
                break;
            } else {
                i4++;
            }
        }
        this.f3668o.smoothScrollToPosition(i4);
    }

    /* renamed from: J */
    public void m3600J(Drawable drawable, String str, String str2, boolean z) {
        rb rbVar = new rb();
        rbVar.mo2491e(str);
        rbVar.mo2489c(drawable);
        rbVar.mo2492f(str2.hashCode());
        rbVar.mo2494h(str2);
        rbVar.mo2488b(z);
        m1881h(rbVar);
    }

    /* renamed from: K */
    public View m3601K() {
        return zh.m3761K().m3805s();
    }

    /* renamed from: L */
    public void m3602L(String str) {
        ob obVar = null;
        for (int i = 0; i < this.f1972d.getCount(); i++) {
            ob obVar2 = (ob) this.f1972d.getItem(i);
            if (obVar2.mo2502p() == str.hashCode()) {
                obVar = obVar2;
            }
        }
        this.f1972d.m1899d(obVar);
        this.f1972d.notifyDataSetChanged();
    }

    /* renamed from: M */
    public void m3603M(String str) {
        for (int i = 0; i < this.f1972d.getCount(); i++) {
            ob obVar = (ob) this.f1972d.getItem(i);
            if (obVar.mo2502p() == str.hashCode()) {
                obVar.mo2488b(true);
            } else {
                obVar.mo2488b(false);
            }
        }
    }

    /* renamed from: N */
    public void m3604N() {
        this.f1972d.notifyDataSetChanged();
    }

    @Override // p000.kb
    /* renamed from: l */
    public View mo1805l() {
        return zh.m3761K().m3804r(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m1891u();
        if (view.getId() == R.id.btn_new_window) {
            this.f3667n.mo797m();
        } else if (view.getId() == R.id.btn_clean_all_tab) {
            this.f3667n.mo796l();
        } else if (view.getId() == R.id.btn_crete_incognito_tab) {
            this.f3667n.mo795g();
        }
    }

    @Override // p000.kb
    /* renamed from: p */
    public Animation mo1806p() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, m1890s().getMeasuredHeight());
        translateAnimation.setDuration(200L);
        return translateAnimation;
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
        ob obVar = (ob) this.f1972d.getItem(i);
        View findViewById = view.findViewById(R.id.muti_window_item);
        if (findViewById != null) {
            findViewById.setSelected(obVar.mo2499m());
        }
        view.findViewById(R.id.muti_win_item_close).setOnClickListener(new ViewOnClickListenerC0728c(obVar));
    }
}

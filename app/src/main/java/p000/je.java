package p000;

import android.view.ContextMenu;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.xbrowser.play.R;
import p000.ob;

/* loaded from: classes.dex */
public class je extends kd implements ob.InterfaceC0493a {
    public je(FrameLayout frameLayout, ob.InterfaceC0493a interfaceC0493a, int i, int i2) {
        super(frameLayout, interfaceC0493a, i, i2);
        this.f1973e = frameLayout.getContext();
    }

    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f1971c.mo406D(obVar, null);
    }

    @Override // p000.kd
    /* renamed from: H */
    public View mo1802H() {
        return zh.m3761K().m3809w();
    }

    @Override // p000.kd
    /* renamed from: K */
    public int mo1803K() {
        return R.id.pop_menu_list_view;
    }

    @Override // p000.kd, p000.kb
    /* renamed from: l */
    public View mo1805l() {
        return zh.m3761K().m3808v();
    }

    @Override // p000.kb
    /* renamed from: p */
    public Animation mo1806p() {
        return null;
    }

    @Override // p000.kb
    /* renamed from: t */
    public Animation mo1807t() {
        return null;
    }

    @Override // p000.kd, p000.kb
    /* renamed from: x */
    public void mo1808x(View view, int i) {
        zh.m3761K().m3764A().mo1508k(view);
    }
}

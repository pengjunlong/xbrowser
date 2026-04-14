package p000;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;
import p000.ob;

/* loaded from: classes.dex */
public class jd extends kd {

    /* renamed from: t */
    public BrowserActivity f1896t;

    public jd(BrowserActivity browserActivity, ob.InterfaceC0493a interfaceC0493a, WebBackForwardList webBackForwardList, int i, int i2) {
        super(browserActivity.v0(), interfaceC0493a, i, i2);
        this.f1896t = browserActivity;
        m1804M(webBackForwardList);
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

    /* renamed from: M */
    public final void m1804M(WebBackForwardList webBackForwardList) {
        ArrayList<T> m2096k = this.f1896t.l0().m2077r().m2096k();
        int m2098m = this.f1896t.l0().m2077r().m2098m();
        for (int i = 0; i < m2098m; i++) {
            ld ldVar = (ld) m2096k.get(i);
            String mo810b = ldVar.mo810b();
            String mo809a = ldVar.mo809a();
            String m3006w = sc.m3006w(mo810b);
            rb rbVar = new rb();
            Drawable m3313e = vd.m3309c().m3313e(mo810b, m3006w, -1);
            if (m3313e == null) {
                m3313e = zh.m3761K().m3773J(R.drawable.ic_fav_default, 1);
            }
            rbVar.mo2491e(mo809a);
            rbVar.mo2489c(m3313e);
            rbVar.mo2500n();
            rbVar.mo2494h(Integer.valueOf(i));
            m1881h(rbVar);
        }
        int currentIndex = webBackForwardList.getCurrentIndex();
        for (int i2 = 0; i2 < currentIndex; i2++) {
            WebHistoryItem itemAtIndex = webBackForwardList.getItemAtIndex(i2);
            String url = itemAtIndex.getUrl();
            String m3006w2 = sc.m3006w(url);
            rb rbVar2 = new rb();
            Drawable m3313e2 = vd.m3309c().m3313e(url, m3006w2, -1);
            if (m3313e2 == null) {
                m3313e2 = zh.m3761K().m3773J(R.drawable.ic_fav_default, 1);
            }
            rbVar2.mo2491e(itemAtIndex.getTitle());
            rbVar2.mo2489c(m3313e2);
            rbVar2.mo2500n();
            rbVar2.mo2494h(Integer.valueOf(i2 - currentIndex));
            m1881h(rbVar2);
        }
    }

    @Override // p000.kd, p000.kb
    /* renamed from: l */
    public View mo1805l() {
        return zh.m3761K().m3808v();
    }
}

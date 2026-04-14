package p000;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ji extends xh {
    public ji(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3521b = -16777216;
        this.f3524e = -16777216;
        this.f3523d = -16777216;
        this.f3539t = -16777216;
        this.f3525f = -1734829928;
        this.f3515D = 1.0f;
        this.f3538s = -986896;
        this.f3543x = -16777216;
        this.f3512A = -4210753;
        this.f3540u = -4210753;
        this.f3513B = -11053225;
        this.f3535p = -986896;
    }

    @Override // p000.xh
    /* renamed from: A */
    public Drawable mo1811A() {
        return m3546J(R.drawable.night_message_box_bg);
    }

    @Override // p000.xh
    /* renamed from: B */
    public Drawable mo1356B() {
        return m3546J(R.drawable.night_muti_window_item_bg);
    }

    @Override // p000.xh
    /* renamed from: C */
    public Drawable mo1812C() {
        return m3546J(R.drawable.night_pop_menu_bg);
    }

    @Override // p000.xh
    /* renamed from: D */
    public Drawable mo485D() {
        return new ColorDrawable(this.f3524e);
    }

    @Override // p000.xh
    /* renamed from: E */
    public Drawable mo1813E() {
        return m3546J(R.color.transparent);
    }

    @Override // p000.xh
    /* renamed from: G */
    public Drawable mo1814G() {
        return m3546J(R.drawable.night_suggest_popwinow_bg);
    }

    @Override // p000.xh
    /* renamed from: H */
    public Drawable mo1357H() {
        return m3546J(R.drawable.night_tool_bar_bg);
    }

    @Override // p000.xh
    /* renamed from: M */
    public void mo1815M(View view) {
        view.setBackgroundColor(this.f3521b);
        this.f3520a.getWindow().getDecorView().setBackgroundColor(-16777216);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: b */
    public View mo486b() {
        return zh.m3761K().m3767D().mo486b();
    }

    @Override // p000.xh, p000.hi
    /* renamed from: e */
    public void mo1504e(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3520a.getWindow().setNavigationBarColor(this.f3523d);
        }
    }

    @Override // p000.xh, p000.hi
    /* renamed from: i */
    public View mo1359i() {
        return zh.m3761K().m3767D().mo1359i();
    }

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "night";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: r */
    public boolean mo1360r() {
        return zh.m3761K().m3767D().mo1360r();
    }

    @Override // p000.xh
    /* renamed from: v */
    public Drawable mo1816v() {
        return m3546J(R.drawable.night_context_menu_bg);
    }

    @Override // p000.xh
    /* renamed from: x */
    public Drawable mo487x() {
        return m3546J(R.drawable.black);
    }

    @Override // p000.xh
    /* renamed from: y */
    public Drawable mo1817y() {
        return m3546J(R.drawable.night_sugguest_hotwrod_bg);
    }

    @Override // p000.xh
    /* renamed from: z */
    public Drawable mo1361z() {
        return m3546J(R.drawable.night_tool_bar_bg);
    }
}

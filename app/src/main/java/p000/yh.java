package p000;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class yh extends xh {
    public yh(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3524e = -16777216;
        this.f3523d = -16777216;
        this.f3542w = -16777216;
        this.f3539t = -6776680;
        this.f3521b = -16777216;
        this.f3532m = -2894374;
        this.f3539t = -16777216;
        this.f3526g = -1;
        this.f3525f = -11053225;
        this.f3523d = -16777216;
        this.f3524e = -16777216;
        this.f3543x = -16777216;
        this.f3512A = -4210753;
        this.f3540u = -4210753;
        this.f3513B = -11053225;
        this.f3516E = true;
    }

    @Override // p000.xh
    /* renamed from: B */
    public Drawable mo1356B() {
        return m3546J(R.drawable.night_muti_window_item_bg);
    }

    @Override // p000.xh
    /* renamed from: C */
    public Drawable mo1812C() {
        return m3546J(R.drawable.almost_pop_menu_bg);
    }

    @Override // p000.xh
    /* renamed from: D */
    public Drawable mo485D() {
        return new ColorDrawable(this.f3524e);
    }

    @Override // p000.xh
    /* renamed from: H */
    public Drawable mo1357H() {
        return m3546J(R.drawable.night_tool_bar_bg);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(R.string.theme_almost_title);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: e */
    public void mo1504e(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3520a.getWindow().setNavigationBarColor(this.f3523d);
        }
    }

    @Override // p000.xh, p000.hi
    /* renamed from: j */
    public String mo326j() {
        return null;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: l */
    public int mo327l() {
        return this.f3523d;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: o */
    public String mo1181o() {
        return rd.m2851M().f2820U ? "2" : "4";
    }

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "almost";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(R.string.theme_almost_intro);
    }

    @Override // p000.xh
    /* renamed from: v */
    public Drawable mo1816v() {
        return m3546J(R.drawable.almost_context_menu_bg);
    }

    @Override // p000.xh
    /* renamed from: z */
    public Drawable mo1361z() {
        return m3546J(R.drawable.night_tool_bar_bg);
    }
}

package p000;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ei extends xh {
    public ei(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3542w = -1;
        this.f3539t = -1;
        this.f3532m = -2894374;
        this.f3539t = -1;
        this.f3526g = -1;
        this.f3525f = -855310;
        this.f3521b = -1;
        this.f3523d = -10337857;
        this.f3524e = -10337857;
        this.f3543x = -10337857;
    }

    @Override // p000.xh
    /* renamed from: D */
    public Drawable mo485D() {
        return new ColorDrawable(this.f3524e);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(R.string.theme_colorful_purple_title);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: b */
    public View mo486b() {
        return View.inflate(this.f3520a, R.layout.home_view3, null);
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

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "colorful_purple";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(R.string.theme_colorful_purple_title_intro);
    }

    @Override // p000.xh
    /* renamed from: x */
    public Drawable mo487x() {
        return m3546J(R.drawable.home_header_bg_purple);
    }
}

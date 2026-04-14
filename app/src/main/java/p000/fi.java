package p000;

import android.graphics.drawable.Drawable;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class fi extends xh {
    public fi(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3524e = -1;
        this.f3523d = -1;
        this.f3516E = false;
        this.f3518G = false;
        this.f3519H = true;
    }

    @Override // p000.xh
    /* renamed from: D */
    public Drawable mo485D() {
        return m3546J(R.drawable.default_search_box_bg);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(R.string.theme_default_title);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: j */
    public String mo326j() {
        return null;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: o */
    public String mo1181o() {
        return rd.m2851M().f2820U ? "2" : "0";
    }

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "default";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(R.string.theme_default_intro);
    }
}

package p000;

import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ii extends xh {
    public ii(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3524e = -1;
        this.f3523d = -1;
        this.f3516E = true;
        this.f3525f = -1;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(R.string.theme_light_title);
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
        return "light";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(R.string.theme_light_intro);
    }
}

package p000;

import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class bi extends xh {
    public bi(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3524e = -1;
        this.f3523d = -1;
        this.f3521b = -1;
        this.f3539t = -1;
        this.f3525f = -855310;
        this.f3517F = true;
        this.f3519H = true;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(R.string.theme_chameleon_title);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: j */
    public String mo326j() {
        return null;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: l */
    public int mo327l() {
        if (zh.m3761K().m3766C().equals("4")) {
            return this.f3523d;
        }
        return -1;
    }

    @Override // p000.xh, p000.hi
    /* renamed from: m */
    public void mo328m(int i) {
        m3547K(i);
        mo1508k(this.f3520a.findViewById(R.id.search_box_container));
        mo1508k(this.f3520a.findViewById(R.id.toolbar_container));
    }

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "chameleon";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(R.string.theme_chameleon_intro);
    }
}

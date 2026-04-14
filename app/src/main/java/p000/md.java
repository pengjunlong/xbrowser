package p000;

import android.widget.FrameLayout;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.BrowserControllerListener;

/* loaded from: classes.dex */
public class md extends lb<ld> {

    /* renamed from: g */
    public BrowserActivity f2243g;

    public md(BrowserActivity browserActivity, FrameLayout frameLayout) {
        super(browserActivity, frameLayout);
        this.f2243g = null;
        this.f2243g = browserActivity;
    }

    @Override // p000.lb
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public ld mo2071l(String str, String str2) {
        if (!this.f2243g.getApplicationInfo().packageName.equals(str)) {
            return null;
        }
        try {
            return (ld) this.f2243g.getClassLoader().loadClass(str2).getConstructor(BrowserActivity.class, BrowserControllerListener.class).newInstance(this.f2243g, this.f2243g.k0());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

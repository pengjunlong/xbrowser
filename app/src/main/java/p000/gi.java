package p000;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import com.mmbox.xbrowser.BrowserActivity;

/* loaded from: classes.dex */
public class gi extends xh {

    /* renamed from: I */
    public int f1535I;

    public gi(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1535I = -1;
    }

    @Override // p000.xh
    /* renamed from: B */
    public Drawable mo1356B() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        ColorDrawable colorDrawable = new ColorDrawable(xh.m3543u(this.f1535I, 10));
        stateListDrawable.addState(new int[]{R.attr.state_selected, R.attr.state_selected}, new ColorDrawable(xh.m3543u(this.f1535I, 30)));
        stateListDrawable.addState(new int[0], colorDrawable);
        return stateListDrawable;
    }

    @Override // p000.xh
    /* renamed from: D */
    public Drawable mo485D() {
        return new ColorDrawable(this.f3524e);
    }

    @Override // p000.xh
    /* renamed from: H */
    public Drawable mo1357H() {
        return new ColorDrawable(this.f1535I);
    }

    /* renamed from: P */
    public void m1358P(int i) {
        this.f3521b = i;
        this.f3524e = i;
        this.f3523d = i;
        this.f3539t = i;
        this.f3525f = -1;
        this.f3515D = 1.0f;
        this.f1535I = i;
        this.f3543x = i;
        if (i == -13882324) {
            this.f3512A = -4210753;
            this.f3540u = -4210753;
            this.f3513B = -11053225;
        } else {
            this.f3512A = -14211289;
            this.f3540u = -14211289;
            this.f3513B = -4210753;
        }
    }

    @Override // p000.xh, p000.hi
    /* renamed from: a */
    public String mo96a() {
        return this.f3520a.getString(com.xbrowser.play.R.string.theme_light_title);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: b */
    public View mo486b() {
        return zh.m3761K().m3767D().mo486b();
    }

    @Override // p000.xh, p000.hi
    /* renamed from: i */
    public View mo1359i() {
        return zh.m3761K().m3767D().mo1359i();
    }

    @Override // p000.xh, p000.hi
    /* renamed from: l */
    public int mo327l() {
        return this.f3523d;
    }

    @Override // p000.hi
    /* renamed from: p */
    public String mo97p() {
        return "good_for_eye";
    }

    @Override // p000.xh, p000.hi
    /* renamed from: q */
    public String mo98q() {
        return this.f3520a.getString(com.xbrowser.play.R.string.theme_light_intro);
    }

    @Override // p000.xh, p000.hi
    /* renamed from: r */
    public boolean mo1360r() {
        return zh.m3761K().m3767D().mo1360r();
    }

    @Override // p000.xh
    /* renamed from: x */
    public Drawable mo487x() {
        return new ColorDrawable(this.f3543x);
    }

    @Override // p000.xh
    /* renamed from: z */
    public Drawable mo1361z() {
        GradientDrawable gradientDrawable = (GradientDrawable) m3546J(com.xbrowser.play.R.drawable.good_for_eye_tool_bar_bg);
        gradientDrawable.setColor(this.f3539t);
        return gradientDrawable;
    }
}

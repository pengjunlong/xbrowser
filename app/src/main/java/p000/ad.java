package p000;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ad {

    /* renamed from: f */
    public static ad f42f;

    /* renamed from: b */
    public FrameLayout f44b;

    /* renamed from: d */
    public int f46d;

    /* renamed from: e */
    public int f47e;

    /* renamed from: a */
    public Activity f43a = null;

    /* renamed from: c */
    public boolean f45c = false;

    /* renamed from: b */
    public static ad m59b() {
        if (f42f == null) {
            f42f = new ad();
        }
        return f42f;
    }

    /* renamed from: a */
    public void m60a() {
        ((FrameLayout) this.f43a.getWindow().getDecorView()).removeView(this.f44b);
        this.f45c = false;
    }

    /* renamed from: c */
    public void m61c(Activity activity) {
        this.f43a = activity;
        this.f44b = new FrameLayout(activity);
        this.f44b.addView(View.inflate(this.f43a, R.layout.float_message_box, null));
        this.f46d = (int) this.f43a.getResources().getDimension(R.dimen.float_message_box_width);
        this.f47e = (int) this.f43a.getResources().getDimension(R.dimen.float_message_box_margin);
    }

    /* renamed from: d */
    public void m62d(int i, Drawable drawable, String str) {
        if (!this.f45c) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            if (i == -1) {
                layoutParams.gravity = 17;
            } else {
                layoutParams.gravity = 49;
                layoutParams.topMargin = i - this.f47e;
            }
            layoutParams.width = this.f46d;
            ((FrameLayout) this.f43a.getWindow().getDecorView()).addView(this.f44b, layoutParams);
            this.f45c = true;
        }
        ImageView imageView = (ImageView) this.f44b.findViewById(R.id.indicator);
        TextView textView = (TextView) this.f44b.findViewById(R.id.message);
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: e */
    public void m63e(Drawable drawable, String str) {
        m62d(-1, drawable, str);
    }
}

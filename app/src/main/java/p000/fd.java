package p000;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class fd extends FrameLayout {

    /* renamed from: e */
    public static fd f1301e;

    /* renamed from: a */
    public View f1302a;

    /* renamed from: b */
    public int f1303b;

    /* renamed from: c */
    public String f1304c;

    /* renamed from: d */
    public BrowserFrameLayout f1305d;

    /* renamed from: fd$a */
    public class ViewOnClickListenerC0303a implements View.OnClickListener {
        public ViewOnClickListenerC0303a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (fd.this.f1304c != null) {
                ke.m1913h().m1919j(fd.this.f1304c);
            }
        }
    }

    public fd(Context context) {
        super(context);
        this.f1304c = null;
        View inflate = View.inflate(context, R.layout.text_select_toolbox, null);
        this.f1302a = inflate;
        View findViewById = inflate.findViewById(R.id.tran_box_more);
        if (findViewById != null) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new ViewOnClickListenerC0303a());
        }
        this.f1303b = (int) getContext().getResources().getDimension(R.dimen.text_select_toolbox_width);
        setClickable(true);
        setId(9029);
    }

    /* renamed from: a */
    public static void m1172a() {
        fd fdVar = f1301e;
        if (fdVar != null) {
            fdVar.m1175b();
            f1301e = null;
        }
    }

    /* renamed from: c */
    public static int[] m1173c(TextView textView, String str, int i, int i2) {
        TextPaint paint = textView.getPaint();
        StaticLayout staticLayout = new StaticLayout(str, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int[] iArr = new int[2];
        if (staticLayout.getLineCount() <= i2) {
            iArr[0] = -1;
            iArr[1] = staticLayout.getHeight();
            return iArr;
        }
        int lineStart = staticLayout.getLineStart(i2) - 1;
        iArr[0] = lineStart;
        iArr[1] = new StaticLayout(str.substring(0, lineStart), paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
        return iArr;
    }

    /* renamed from: e */
    public static void m1174e(BrowserFrameLayout browserFrameLayout, String str, int i, int i2) {
        if (f1301e == null) {
            f1301e = new fd(browserFrameLayout.getContext());
        }
        f1301e.m1176d(browserFrameLayout, str, i, i2);
    }

    /* renamed from: b */
    public void m1175b() {
        BrowserFrameLayout browserFrameLayout = this.f1305d;
        if (browserFrameLayout != null) {
            browserFrameLayout.setFloatBox(null);
            this.f1305d.removeView(this);
        }
    }

    /* renamed from: d */
    public void m1176d(BrowserFrameLayout browserFrameLayout, String str, int i, int i2) {
        this.f1304c = str;
        this.f1305d = browserFrameLayout;
        int top = getTop();
        int left = getLeft();
        TextView textView = (TextView) this.f1302a.findViewById(R.id.tran_text);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            layoutParams.topMargin = top;
            layoutParams.leftMargin = left;
        }
        textView.setText(str);
        if (this.f1305d.findViewById(9029) == null) {
            removeAllViews();
            addView(this.f1302a);
            this.f1305d.setFloatBox(this);
            this.f1305d.addView(this);
        }
        m1177f(browserFrameLayout, i, i2, textView, str);
    }

    /* renamed from: f */
    public final void m1177f(BrowserFrameLayout browserFrameLayout, int i, int i2, TextView textView, String str) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int dimension = (int) browserFrameLayout.getContext().getResources().getDimension(R.dimen.tran_box_padding);
        int dimension2 = m1173c(textView, str, this.f1303b, 20)[1] + dimension + (dimension * 2) + ((int) browserFrameLayout.getContext().getResources().getDimension(R.dimen.tran_box_more_height));
        int i3 = i2 - (dimension2 * 2);
        if (i3 <= 0) {
            i3 = i2 + dimension2 + (dimension2 / 2);
        }
        int width = browserFrameLayout.getWidth();
        int i4 = this.f1303b;
        layoutParams.width = i4;
        layoutParams.topMargin = i3;
        layoutParams.leftMargin = (width - i4) / 2;
        setLayoutParams(layoutParams);
    }
}

package p000;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class yf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f3672a;

    /* renamed from: b */
    public String f3673b;

    /* renamed from: c */
    public String f3674c;

    /* renamed from: yf$a */
    public class ViewOnClickListenerC0729a implements View.OnClickListener {
        public ViewOnClickListenerC0729a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yf.this.dismiss();
            yf.this.f3672a.e1();
        }
    }

    /* renamed from: yf$b */
    public class ViewOnClickListenerC0730b implements View.OnClickListener {
        public ViewOnClickListenerC0730b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yf yfVar = yf.this;
            oc.m2530g(yfVar.f3672a, yfVar.f3674c);
            Toast.makeText(yf.this.f3672a, R.string.toast_copy_to_clip_board, 0).show();
        }
    }

    public yf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3672a = null;
        this.f3672a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_page_info);
        TextView textView = (TextView) findViewById(R.id.page_title);
        if (textView != null) {
            textView.setText(this.f3673b);
        }
        TextView textView2 = (TextView) findViewById(R.id.page_url);
        if (textView2 != null) {
            if (!TextUtils.isEmpty(this.f3674c) && this.f3674c.indexOf("baidu.com") > 0) {
                this.f3674c = this.f3674c.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2825Z);
            }
            textView2.setText(this.f3674c);
        }
        ((Button) findViewById(R.id.btn_website_conf)).setOnClickListener(new ViewOnClickListenerC0729a());
        ((Button) findViewById(R.id.btn_copy_link)).setOnClickListener(new ViewOnClickListenerC0730b());
    }

    /* renamed from: c */
    public void m3606c(String str, String str2) {
        this.f3673b = str;
        this.f3674c = str2;
        super.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}

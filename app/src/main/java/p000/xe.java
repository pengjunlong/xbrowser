package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class xe extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f3503a;

    /* renamed from: xe$a */
    public class ViewOnClickListenerC0711a implements View.OnClickListener {

        /* renamed from: xe$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                xe.this.dismiss();
                xe.this.f3503a.f1("x:donate");
            }
        }

        public ViewOnClickListenerC0711a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xe.this.f3503a.runOnUiThread(new a());
        }
    }

    /* renamed from: xe$b */
    public class ViewOnClickListenerC0712b implements View.OnClickListener {
        public ViewOnClickListenerC0712b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xe.this.dismiss();
        }
    }

    public xe(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3503a = null;
        this.f3503a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_about_info);
        ((TextView) findViewById(R.id.about_info)).setText(String.format(this.f3503a.getString(R.string.str_about_info), nc.m2298A().m2309L() + " build " + nc.m2298A().m2308K()).replaceAll("\\*", "\n\n"));
        Button button = (Button) findViewById(R.id.btn_donation);
        if (nc.m2298A().m2312O()) {
            TextView textView = (TextView) findViewById(R.id.donate_info);
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = (ImageView) findViewById(R.id.div1);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            button.setVisibility(8);
        }
        button.setOnClickListener(new ViewOnClickListenerC0711a());
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0712b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}

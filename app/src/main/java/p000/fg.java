package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class fg extends ye {

    /* renamed from: a */
    public String f1316a;

    /* renamed from: b */
    public String f1317b;

    /* renamed from: c */
    public int f1318c;

    /* renamed from: fg$a */
    public class ViewOnClickListenerC0306a implements View.OnClickListener {
        public ViewOnClickListenerC0306a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fg.this.m1179c();
            fg.this.dismiss();
        }
    }

    /* renamed from: fg$b */
    public class ViewOnClickListenerC0307b implements View.OnClickListener {
        public ViewOnClickListenerC0307b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fg.this.m1178b();
            fg.this.dismiss();
        }
    }

    public fg(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1316a = null;
        this.f1317b = null;
        this.f1318c = 0;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_area_text_box);
        EditText editText = (EditText) findViewById(R.id.text_info);
        editText.setText(this.f1316a);
        editText.selectAll();
        Button button = (Button) findViewById(R.id.btn_ok);
        button.setText(R.string.btn_text_share);
        button.setOnClickListener(new ViewOnClickListenerC0306a());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0307b());
    }

    /* renamed from: b */
    public void m1178b() {
        dismiss();
    }

    /* renamed from: c */
    public void m1179c() {
        hb m1460g;
        String str;
        oc.m2520R(getContext(), ((EditText) findViewById(R.id.text_info)).getEditableText().toString(), this.f1317b, getContext().getResources().getString(R.string.share_sign), getContext().getResources().getString(R.string.choose_app));
        int i = this.f1318c;
        if (i == 0) {
            qi.m2813d().m2817e(7);
            m1460g = hb.m1460g();
            str = "share_app_times";
        } else {
            if (i != 1) {
                return;
            }
            m1460g = hb.m1460g();
            str = "share_exchange_code";
        }
        m1460g.mo1465e(str);
    }

    /* renamed from: d */
    public void m1180d(String str, String str2, int i) {
        this.f1317b = str2;
        this.f1316a = str;
        this.f1318c = i;
        show();
    }
}

package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class vf extends ye {

    /* renamed from: a */
    public BrowserActivity f3251a;

    /* renamed from: vf$a */
    public class ViewOnClickListenerC0645a implements View.OnClickListener {
        public ViewOnClickListenerC0645a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vf.this.m3319d();
            vf.this.dismiss();
        }
    }

    /* renamed from: vf$b */
    public class ViewOnClickListenerC0646b implements View.OnClickListener {
        public ViewOnClickListenerC0646b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vf.this.m3318c();
            vf.this.dismiss();
        }
    }

    public vf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3251a = null;
        this.f3251a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_import_bm);
        ((TextView) findViewById(R.id.text_info)).setText(String.format(this.f3251a.getString(R.string.str_import_bookmark_text), uh.s0().D0() + ""));
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0645a());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0646b());
    }

    /* renamed from: b */
    public abstract void mo983b(int i);

    /* renamed from: c */
    public void m3318c() {
    }

    /* renamed from: d */
    public void m3319d() {
        int i;
        RadioButton radioButton = (RadioButton) findViewById(R.id.bm_merge);
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.bm_overwrite);
        if (radioButton.isChecked()) {
            i = 0;
        } else if (!radioButton2.isChecked()) {
            return;
        } else {
            i = 1;
        }
        mo983b(i);
    }
}

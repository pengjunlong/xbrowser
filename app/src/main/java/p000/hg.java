package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class hg extends ye {

    /* renamed from: a */
    public BrowserActivity f1614a;

    /* renamed from: b */
    public String f1615b;

    /* renamed from: hg$a */
    public class ViewOnClickListenerC0365a implements View.OnClickListener {
        public ViewOnClickListenerC0365a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            hg.this.m1501d();
            hg.this.dismiss();
        }
    }

    /* renamed from: hg$b */
    public class ViewOnClickListenerC0366b implements View.OnClickListener {
        public ViewOnClickListenerC0366b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            hg.this.m1500c();
            hg.this.dismiss();
        }
    }

    public hg(BrowserActivity browserActivity, String str) {
        super(browserActivity);
        this.f1614a = null;
        this.f1614a = browserActivity;
        this.f1615b = "[" + str + "]";
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_sync_conflic);
        ((TextView) findViewById(R.id.text_info)).setText(String.format(this.f1614a.getString(R.string.str_found_sync_conflict_desc), this.f1615b));
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0365a());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0366b());
    }

    /* renamed from: b */
    public abstract void mo1499b(int i);

    /* renamed from: c */
    public void m1500c() {
    }

    /* renamed from: d */
    public void m1501d() {
        int i;
        RadioButton radioButton = (RadioButton) findViewById(R.id.rb_use_mine);
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rb_user_other);
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.rb_auto_merge);
        if (radioButton.isChecked()) {
            i = 0;
        } else if (radioButton2.isChecked()) {
            i = 1;
        } else if (!radioButton3.isChecked()) {
            return;
        } else {
            i = 2;
        }
        mo1499b(i);
    }
}

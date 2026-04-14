package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class ig extends ye {

    /* renamed from: ig$a */
    public class ViewOnClickListenerC0392a implements View.OnClickListener {
        public ViewOnClickListenerC0392a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ig.this.m1694d();
            ig.this.dismiss();
        }
    }

    /* renamed from: ig$b */
    public class ViewOnClickListenerC0393b implements View.OnClickListener {
        public ViewOnClickListenerC0393b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ig.this.m1693c();
            ig.this.dismiss();
        }
    }

    public ig(BrowserActivity browserActivity) {
        super(browserActivity);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_sync_server_update);
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0392a());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0393b());
    }

    /* renamed from: b */
    public abstract void mo1692b(int i);

    /* renamed from: c */
    public void m1693c() {
    }

    /* renamed from: d */
    public void m1694d() {
        int i;
        RadioButton radioButton = (RadioButton) findViewById(R.id.rb_force_push);
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rb_pull_from_server);
        if (radioButton.isChecked()) {
            i = 0;
        } else if (!radioButton2.isChecked()) {
            return;
        } else {
            i = 1;
        }
        mo1692b(i);
    }
}

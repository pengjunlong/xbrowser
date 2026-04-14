package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class sf extends ye {

    /* renamed from: sf$a */
    public class ViewOnClickListenerC0600a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CheckBox f2967a;

        /* renamed from: b */
        public final /* synthetic */ CheckBox f2968b;

        /* renamed from: c */
        public final /* synthetic */ CheckBox f2969c;

        public ViewOnClickListenerC0600a(CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3) {
            this.f2967a = checkBox;
            this.f2968b = checkBox2;
            this.f2969c = checkBox3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sf.this.mo690c();
            boolean isChecked = this.f2967a.isChecked();
            boolean isChecked2 = this.f2968b.isChecked();
            boolean isChecked3 = this.f2969c.isChecked();
            if (isChecked) {
                uh.s0().m3224Y();
            }
            rd.m2851M().w0("clean_latest_his_check", isChecked);
            if (isChecked2) {
                uh.s0().m3225Z();
            }
            rd.m2851M().w0("clean_search_his_check", isChecked2);
            rd.m2851M().w0("show-confirm-dlg-on-exit", !isChecked3);
            sf.this.dismiss();
        }
    }

    /* renamed from: sf$b */
    public class ViewOnClickListenerC0601b implements View.OnClickListener {
        public ViewOnClickListenerC0601b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sf.this.mo689b();
            sf.this.dismiss();
        }
    }

    public sf(BrowserActivity browserActivity) {
        super(browserActivity);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_exit_confirm);
        Button button = (Button) findViewById(R.id.btn_ok);
        CheckBox checkBox = (CheckBox) findViewById(R.id.clean_latest_his);
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.clean_search_his);
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.do_not_show_ext_dlg);
        boolean m2880U = rd.m2851M().m2880U("clean_latest_his_check", false);
        boolean m2880U2 = rd.m2851M().m2880U("clean_search_his_check", false);
        checkBox.setChecked(m2880U);
        checkBox2.setChecked(m2880U2);
        button.setOnClickListener(new ViewOnClickListenerC0600a(checkBox, checkBox2, checkBox3));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0601b());
    }

    /* renamed from: b */
    public abstract void mo689b();

    /* renamed from: c */
    public abstract void mo690c();
}

package p000;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class of extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f2491a;

    /* renamed from: of$a */
    public class ViewOnClickListenerC0496a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f2492a;

        public ViewOnClickListenerC0496a(EditText editText) {
            this.f2492a = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String trim = this.f2492a.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                Toast.makeText(of.this.f2491a, "invalid url", 0).show();
                return;
            }
            rd.m2851M().A0("home_page", trim);
            of.this.dismiss();
            of.this.f2491a.m666Z("native_call_update_btn(1)");
        }
    }

    /* renamed from: of$b */
    public class ViewOnClickListenerC0497b implements View.OnClickListener {
        public ViewOnClickListenerC0497b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            of.this.dismiss();
        }
    }

    public of(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2491a = null;
        this.f2491a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_single_text_field);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        editText.setHint(R.string.change_home_page_hint);
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0496a(editText));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0497b());
    }

    /* renamed from: b */
    public void m2565b(String str) {
        show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}

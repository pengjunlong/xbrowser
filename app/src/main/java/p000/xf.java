package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.File;

/* loaded from: classes.dex */
public class xf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f3507a;

    /* renamed from: b */
    public String f3508b;

    /* renamed from: xf$a */
    public class ViewOnClickListenerC0713a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f3509a;

        public ViewOnClickListenerC0713a(EditText editText) {
            this.f3509a = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String obj = this.f3509a.getText().toString();
            if (!xf.this.f3508b.endsWith(File.separator)) {
                xf.this.f3508b = xf.this.f3508b + File.separator;
            }
            if (new File(xf.this.f3508b + obj).mkdir()) {
                xf.this.f3507a.l1();
            } else {
                Toast.makeText(xf.this.f3507a, "Create dir failed", 0).show();
            }
            xf.this.dismiss();
        }
    }

    /* renamed from: xf$b */
    public class ViewOnClickListenerC0714b implements View.OnClickListener {
        public ViewOnClickListenerC0714b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xf.this.dismiss();
        }
    }

    public xf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3507a = null;
        this.f3508b = null;
        this.f3507a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_single_text_field);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        editText.setHint(R.string.dlg_bm_dir_hit);
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0713a(editText));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0714b());
    }

    /* renamed from: b */
    public void m3540b(String str) {
        this.f3508b = str;
        show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}

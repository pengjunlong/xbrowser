package p000;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class gg extends ye {

    /* renamed from: a */
    public BrowserActivity f1528a;

    /* renamed from: b */
    public String f1529b;

    /* renamed from: gg$a */
    public class ViewOnClickListenerC0340a implements View.OnClickListener {
        public ViewOnClickListenerC0340a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = (EditText) gg.this.findViewById(R.id.share_rule_desc);
            EditText editText2 = (EditText) gg.this.findViewById(R.id.share_rule_title);
            EditText editText3 = (EditText) gg.this.findViewById(R.id.from_user);
            String obj = editText2.getText().toString();
            String obj2 = editText.getText().toString();
            String obj3 = editText3.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Toast.makeText(gg.this.f1528a, R.string.toast_fill_rule_source_name, 0).show();
            } else {
                id.d0().U0(obj, obj2, gg.this.f1529b, obj3);
                gg.this.dismiss();
            }
        }
    }

    /* renamed from: gg$b */
    public class ViewOnClickListenerC0341b implements View.OnClickListener {
        public ViewOnClickListenerC0341b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            gg.this.m1354b();
            gg.this.dismiss();
        }
    }

    public gg(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1528a = null;
        this.f1528a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_share_rule_source);
        ((TextView) findViewById(R.id.source_url)).setText(this.f1529b);
        TextView textView = (TextView) findViewById(R.id.from_user);
        textView.setText(cj.m496z().m498B().m336H());
        if (cj.m496z().m501E()) {
            textView.setText(cj.m496z().m498B().m336H());
        }
        Button button = (Button) findViewById(R.id.btn_ok);
        button.setText(R.string.btn_text_share);
        button.setOnClickListener(new ViewOnClickListenerC0340a());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0341b());
    }

    /* renamed from: b */
    public void m1354b() {
        dismiss();
    }

    /* renamed from: c */
    public void m1355c(String str) {
        this.f1529b = str;
        show();
    }
}

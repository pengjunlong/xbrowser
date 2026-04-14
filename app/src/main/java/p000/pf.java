package p000;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class pf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f2630a;

    /* renamed from: b */
    public String f2631b;

    /* renamed from: c */
    public String f2632c;

    /* renamed from: d */
    public String f2633d;

    /* renamed from: pf$a */
    public class ViewOnClickListenerC0535a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f2634a;

        /* renamed from: b */
        public final /* synthetic */ EditText f2635b;

        public ViewOnClickListenerC0535a(EditText editText, EditText editText2) {
            this.f2634a = editText;
            this.f2635b = editText2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String trim = this.f2634a.getText().toString().trim();
            String trim2 = this.f2635b.getText().toString().trim();
            if (!TextUtils.isEmpty(trim2) && trim2.indexOf("baidu.com") > 0 && trim2.indexOf(rd.m2851M().f2825Z) > 0 && !TextUtils.isEmpty(pf.this.f2633d)) {
                trim2 = trim2.replaceAll("from=[a-z0-9_]{1,20}", "from=" + pf.this.f2633d);
            }
            pf.this.f2630a.m673s(trim, trim2, 0);
            pf.this.dismiss();
        }
    }

    /* renamed from: pf$b */
    public class ViewOnClickListenerC0536b implements View.OnClickListener {
        public ViewOnClickListenerC0536b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            pf.this.dismiss();
        }
    }

    public pf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2630a = null;
        this.f2631b = null;
        this.f2632c = null;
        this.f2633d = null;
        this.f2630a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        String str;
        setContentView(R.layout.dlg_quick_access_add);
        EditText editText = (EditText) findViewById(R.id.qa_title);
        EditText editText2 = (EditText) findViewById(R.id.qa_url);
        String str2 = this.f2632c;
        if (str2.indexOf("baidu.com") > 0) {
            this.f2633d = sc.m2986c(this.f2632c, sc.f2952d);
            str = str2.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2825Z);
        } else {
            str = this.f2632c;
        }
        editText2.setText(str);
        editText.setText(this.f2631b);
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0535a(editText, editText2));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0536b());
    }

    /* renamed from: b */
    public void m2678b(String str, String str2) {
        this.f2631b = str;
        this.f2632c = str2;
        show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}

package p000;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class nf extends ye {

    /* renamed from: a */
    public String f2386a;

    /* renamed from: b */
    public String f2387b;

    /* renamed from: c */
    public String f2388c;

    /* renamed from: d */
    public int f2389d;

    /* renamed from: nf$a */
    public class ViewOnClickListenerC0484a implements View.OnClickListener {
        public ViewOnClickListenerC0484a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            nf.this.mo533c();
            nf.this.dismiss();
        }
    }

    /* renamed from: nf$b */
    public class ViewOnClickListenerC0485b implements View.OnClickListener {
        public ViewOnClickListenerC0485b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            nf.this.mo532b();
            nf.this.dismiss();
        }
    }

    public nf(Context context) {
        this(context, 0);
    }

    public nf(Context context, int i) {
        super(context);
        this.f2386a = null;
        this.f2387b = null;
        this.f2388c = null;
        this.f2389d = 0;
        this.f2389d = i;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_confirm);
        TextView textView = (TextView) findViewById(R.id.title_info);
        TextView textView2 = (TextView) findViewById(R.id.text_info);
        textView.setText(this.f2386a);
        textView2.setText(this.f2387b);
        CheckBox checkBox = (CheckBox) findViewById(R.id.another_condition);
        if (checkBox != null && this.f2388c != null) {
            checkBox.setVisibility(0);
            checkBox.setText(this.f2388c);
        }
        Button button = (Button) findViewById(R.id.btn_ok);
        button.setOnClickListener(new ViewOnClickListenerC0484a());
        Button button2 = (Button) findViewById(R.id.btn_cancel);
        button2.setOnClickListener(new ViewOnClickListenerC0485b());
        int i2 = this.f2389d;
        if (i2 == 1) {
            button.setText(R.string.btn_text_allow);
            i = R.string.btn_text_deny;
        } else {
            if (i2 != 2) {
                return;
            }
            button.setText(R.string.btn_text_send);
            i = R.string.btn_text_finish;
        }
        button2.setText(i);
    }

    /* renamed from: b */
    public abstract void mo532b();

    /* renamed from: c */
    public abstract void mo533c();

    /* renamed from: d */
    public void m2364d(String str, String str2) {
        m2365e(str, str2, null);
    }

    /* renamed from: e */
    public void m2365e(String str, String str2, String str3) {
        this.f2386a = str;
        this.f2387b = str2;
        this.f2388c = str3;
        show();
    }
}

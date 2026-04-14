package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class gf extends ye implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public BrowserActivity f1517a;

    /* renamed from: b */
    public String f1518b;

    /* renamed from: gf$a */
    public class ViewOnClickListenerC0336a implements View.OnClickListener {
        public ViewOnClickListenerC0336a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            gf.this.m1351f();
        }
    }

    /* renamed from: gf$b */
    public class C0337b implements RadioGroup.OnCheckedChangeListener {
        public C0337b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            gf gfVar = gf.this;
            gfVar.f1518b = gfVar.m1353h(i);
        }
    }

    /* renamed from: gf$c */
    public class DialogInterfaceOnDismissListenerC0338c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0338c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            gf.this.f1517a.m666Z("nav_call_set_expoint('" + gf.this.f1518b + "')");
        }
    }

    /* renamed from: gf$d */
    public class DialogC0339d extends ye {

        /* renamed from: a */
        public String f1522a;

        /* renamed from: gf$d$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC0339d.this.dismiss();
            }
        }

        /* renamed from: gf$d$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC0339d.this.dismiss();
            }
        }

        /* renamed from: gf$d$c */
        public class c implements DialogInterface.OnDismissListener {

            /* renamed from: a */
            public final /* synthetic */ EditText f1526a;

            public c(EditText editText) {
                this.f1526a = editText;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                String obj = this.f1526a.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    gf.this.f1518b = "*";
                } else {
                    gf.this.f1518b = obj;
                }
            }
        }

        public DialogC0339d(BrowserActivity browserActivity, String str) {
            super(browserActivity);
            this.f1522a = null;
            if (TextUtils.isEmpty(str) || str.startsWith("ep")) {
                return;
            }
            this.f1522a = str;
        }

        @Override // p000.ye
        /* renamed from: a */
        public void mo87a(Bundle bundle) {
            setContentView(R.layout.dlg_single_text_field);
            EditText editText = (EditText) findViewById(R.id.edit_text);
            editText.setHint(R.string.str_ex_point_auto_hint);
            if (!TextUtils.isEmpty(this.f1522a)) {
                editText.setText(this.f1522a);
            }
            ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new a());
            ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new b());
            setOnDismissListener(new c(editText));
        }
    }

    public gf(BrowserActivity browserActivity, String str) {
        super(browserActivity);
        this.f1517a = null;
        this.f1518b = null;
        this.f1517a = browserActivity;
        setOnDismissListener(this);
        this.f1518b = str;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_choose_ex_point);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.radioGroup);
        radioGroup.check(m1352g());
        RadioButton radioButton = (RadioButton) radioGroup.findViewById(R.id.ex_point_auto_load);
        if (radioButton != null) {
            radioButton.setOnClickListener(new ViewOnClickListenerC0336a());
        }
        radioGroup.setOnCheckedChangeListener(new C0337b());
        setOnDismissListener(new DialogInterfaceOnDismissListenerC0338c());
    }

    /* renamed from: f */
    public final void m1351f() {
        new DialogC0339d(this.f1517a, this.f1518b).show();
    }

    /* renamed from: g */
    public final int m1352g() {
        return TextUtils.isEmpty(this.f1518b) ? R.id.ex_point_auto_load : this.f1518b.equals("ep.menu.tool") ? R.id.ex_point_page_t_menu : this.f1518b.equals("ep.menu.context") ? R.id.ex_point_page_c_menu : this.f1518b.equals("ep.menu.main") ? R.id.ex_point_m_menu : R.id.ex_point_auto_load;
    }

    /* renamed from: h */
    public final String m1353h(int i) {
        return i == R.id.ex_point_page_t_menu ? "ep.menu.tool" : i == R.id.ex_point_page_c_menu ? "ep.menu.context" : i == R.id.ex_point_m_menu ? "ep.menu.main" : this.f1518b;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }
}

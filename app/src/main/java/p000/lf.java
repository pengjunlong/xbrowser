package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;
import p000.rd;
import p000.td;

/* loaded from: classes.dex */
public class lf extends ye {

    /* renamed from: e */
    public static String f2114e;

    /* renamed from: a */
    public BrowserActivity f2115a;

    /* renamed from: b */
    public RadioGroup f2116b;

    /* renamed from: c */
    public String f2117c;

    /* renamed from: d */
    public String f2118d;

    /* renamed from: lf$a */
    public class DialogInterfaceOnDismissListenerC0445a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0445a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            lf.this.f2115a.m666Z("updateSelectButtonText()");
        }
    }

    /* renamed from: lf$b */
    public class C0446b implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: lf$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f2121a;

            public a(String str) {
                this.f2121a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                lf.this.f2115a.G1();
                if (this.f2121a.equals("ua_destop")) {
                    lf.this.f2115a.m1(true);
                } else {
                    lf.this.f2115a.l1();
                }
            }
        }

        public C0446b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            String str = (String) lf.this.f2116b.findViewById(i).getTag();
            lf.this.dismiss();
            if (lf.this.f2118d == null) {
                rd.m2851M().M0(str);
                lf.this.f2115a.r0().post(new a(str));
            } else {
                td.m3094s().m3107a(2, lf.this.f2118d, str);
            }
            lf.f2114e = str;
        }
    }

    public lf(BrowserActivity browserActivity) {
        this(browserActivity, true);
    }

    public lf(BrowserActivity browserActivity, String str) {
        super(browserActivity);
        String str2;
        this.f2115a = null;
        this.f2116b = null;
        this.f2117c = null;
        this.f2118d = null;
        this.f2115a = browserActivity;
        this.f2118d = str;
        td.C0622a m3124r = td.m3094s().m3124r(2, this.f2118d);
        if (m3124r == null || (str2 = m3124r.f3071a) == null) {
            return;
        }
        this.f2117c = str2;
    }

    public lf(BrowserActivity browserActivity, boolean z) {
        super(browserActivity);
        this.f2115a = null;
        this.f2116b = null;
        this.f2117c = null;
        this.f2118d = null;
        this.f2115a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int dimension = (int) this.f2115a.getResources().getDimension(R.dimen.std_margin);
        setContentView(R.layout.dlg_choose_ua);
        setOnDismissListener(new DialogInterfaceOnDismissListenerC0445a());
        this.f2116b = (RadioGroup) findViewById(R.id.radioGroup);
        ArrayList<rd.C0564c> g0 = rd.m2851M().g0();
        if (this.f2117c == null) {
            this.f2117c = rd.m2851M().m2879T("user_agent", "ua_default");
        }
        for (int i = 0; i < g0.size(); i++) {
            rd.C0564c c0564c = g0.get(i);
            RadioButton radioButton = new RadioButton(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = dimension;
            layoutParams.bottomMargin = dimension;
            radioButton.setLayoutParams(layoutParams);
            radioButton.setText(c0564c.f2855b);
            radioButton.setId(Math.abs(c0564c.f2854a.hashCode()));
            radioButton.setTag(c0564c.f2854a);
            this.f2116b.addView(radioButton);
            if (this.f2117c.equals(c0564c.f2854a)) {
                radioButton.setChecked(true);
            }
        }
        this.f2116b.setOnCheckedChangeListener(new C0446b());
    }
}

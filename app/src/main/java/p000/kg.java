package p000;

import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class kg extends ye {

    /* renamed from: a */
    public BrowserActivity f2018a;

    /* renamed from: b */
    public String f2019b;

    /* renamed from: kg$a */
    public class C0428a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: kg$a$a */
        public class a implements Runnable {

            /* renamed from: kg$a$a$a, reason: collision with other inner class name */
            public class RunnableC0790a implements Runnable {
                public RunnableC0790a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (kg.this.f2019b.equals("2")) {
                        return;
                    }
                    kg.this.f2018a.getWindow().clearFlags(1024);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                zh.m3761K().l0(kg.this.f2019b);
                kg.this.f2018a.getWindow().addFlags(1024);
                kg.this.f2018a.r0().post(new RunnableC0790a());
            }
        }

        public C0428a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            kg kgVar;
            String str;
            if (i == R.id.disable_immersion) {
                kgVar = kg.this;
                str = "0";
            } else {
                if (i != R.id.status_bar_immersion) {
                    if (i == R.id.status_nav_bar_immersion) {
                        kgVar = kg.this;
                        str = "4";
                    }
                    zh.m3761K().h0(kg.this.f2019b);
                    rd.m2851M().A0("status_bar_style_new", kg.this.f2019b);
                    kg.this.f2018a.runOnUiThread(new a());
                    kg.this.dismiss();
                }
                kgVar = kg.this;
                str = "3";
            }
            kgVar.f2019b = str;
            zh.m3761K().h0(kg.this.f2019b);
            rd.m2851M().A0("status_bar_style_new", kg.this.f2019b);
            kg.this.f2018a.runOnUiThread(new a());
            kg.this.dismiss();
        }
    }

    public kg(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2018a = null;
        this.f2019b = "1";
        this.f2018a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_change_statusbar_stytle);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.radioGroup);
        String m3766C = zh.m3761K().m3766C();
        this.f2019b = m3766C;
        if (m3766C.equals("0")) {
            i = R.id.disable_immersion;
        } else {
            if (!this.f2019b.equals("3")) {
                if (this.f2019b.equals("4")) {
                    i = R.id.status_nav_bar_immersion;
                }
                radioGroup.setOnCheckedChangeListener(new C0428a());
            }
            i = R.id.status_bar_immersion;
        }
        radioGroup.check(i);
        radioGroup.setOnCheckedChangeListener(new C0428a());
    }
}

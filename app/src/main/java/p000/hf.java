package p000;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class hf extends ye {

    /* renamed from: a */
    public BrowserActivity f1610a;

    /* renamed from: b */
    public RadioGroup f1611b;

    /* renamed from: hf$a */
    public class C0364a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ String f1612a;

        public C0364a(String str) {
            this.f1612a = str;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            String str = this.f1612a;
            if (i == R.id.lan_en) {
                str = "en";
            } else if (i == R.id.lan_zh) {
                str = "zh";
            } else if (i == R.id.lan_ru) {
                str = "ru";
            } else if (i == R.id.lan_ja) {
                str = "ja";
            } else if (i == R.id.lan_ko) {
                str = "ko";
            } else if (i == R.id.lan_pt) {
                str = "pt";
            } else if (i == R.id.lan_fr) {
                str = "fr";
            } else if (i == R.id.do_not_tran) {
                str = "do_not_tran";
            }
            if (str.equals(nc.m2298A().m2301D())) {
                Toast.makeText(hf.this.f1610a, "Please select language that is not same with your local", 0).show();
            } else {
                hf.this.dismiss();
                rd.m2851M().A0("the_second_lan", str);
            }
        }
    }

    public hf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1610a = null;
        this.f1611b = null;
        this.f1610a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        RadioGroup radioGroup;
        int i;
        setContentView(R.layout.dlg_choose_second_language);
        this.f1611b = (RadioGroup) findViewById(R.id.radioGroup);
        String m2879T = rd.m2851M().m2879T("the_second_lan", "en");
        if (m2879T.equals("en")) {
            radioGroup = this.f1611b;
            i = R.id.lan_en;
        } else if (m2879T.equals("zh")) {
            radioGroup = this.f1611b;
            i = R.id.lan_zh;
        } else if (m2879T.equals("ru")) {
            radioGroup = this.f1611b;
            i = R.id.lan_ru;
        } else if (m2879T.equals("ja")) {
            radioGroup = this.f1611b;
            i = R.id.lan_ja;
        } else if (m2879T.equals("ko")) {
            radioGroup = this.f1611b;
            i = R.id.lan_ko;
        } else if (m2879T.equals("pt")) {
            radioGroup = this.f1611b;
            i = R.id.lan_pt;
        } else {
            if (!m2879T.equals("fr")) {
                if (m2879T.equals("do_not_tran")) {
                    radioGroup = this.f1611b;
                    i = R.id.do_not_tran;
                }
                this.f1611b.setOnCheckedChangeListener(new C0364a(m2879T));
            }
            radioGroup = this.f1611b;
            i = R.id.lan_fr;
        }
        radioGroup.check(i);
        this.f1611b.setOnCheckedChangeListener(new C0364a(m2879T));
    }
}

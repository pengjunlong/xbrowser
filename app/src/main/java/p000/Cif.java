package p000;

import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* renamed from: if, reason: invalid class name */
/* loaded from: classes.dex */
public class Cif extends ye {

    /* renamed from: a */
    public BrowserActivity f1791a;

    /* renamed from: b */
    public int f1792b;

    /* renamed from: if$a */
    public class C0391a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: if$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Cif cif = Cif.this;
                cif.f1791a.m644D(cif.f1792b);
            }
        }

        public C0391a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            Cif cif;
            int i2;
            if (i == R.id.auto_hide) {
                cif = Cif.this;
                i2 = 8194;
            } else if (i == R.id.lock_both) {
                cif = Cif.this;
                i2 = 4096;
            } else {
                if (i != R.id.lock_toolbar_only) {
                    if (i == R.id.full_screen_mode) {
                        cif = Cif.this;
                        i2 = 8193;
                    }
                    Cif.this.f1791a.runOnUiThread(new a());
                    Cif.this.dismiss();
                }
                cif = Cif.this;
                i2 = 32772;
            }
            cif.f1792b = i2;
            Cif.this.f1791a.runOnUiThread(new a());
            Cif.this.dismiss();
        }
    }

    public Cif(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1791a = null;
        this.f1792b = -1;
        this.f1791a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_choose_layout_style);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.layoutStyleRadioGroup);
        int m2866E = rd.m2851M().m2866E();
        if (m2866E == 8194) {
            i = R.id.auto_hide;
        } else if (m2866E == 4096) {
            i = R.id.lock_both;
        } else {
            if (m2866E != 32772) {
                if (m2866E == 8193) {
                    i = R.id.full_screen_mode;
                }
                radioGroup.setOnCheckedChangeListener(new C0391a());
            }
            i = R.id.lock_toolbar_only;
        }
        radioGroup.check(i);
        radioGroup.setOnCheckedChangeListener(new C0391a());
    }
}

package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class dg extends ye {

    /* renamed from: a */
    public BrowserActivity f983a;

    /* renamed from: dg$a */
    public class C0238a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: dg$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View findViewById = dg.this.f983a.findViewById(R.id.toolbar_container);
                if (findViewById != null) {
                    zh.m3761K().m3764A().mo1508k(findViewById);
                }
            }
        }

        public C0238a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int i2 = 0;
            if (i != R.id.toolbar_style1 && i == R.id.toolbar_style2) {
                i2 = 1;
            }
            rd.m2851M().f2821V = i2;
            xd.m3515i().m3534t();
            rd.m2851M().x0("toolbar_layout_type", i2);
            dg.this.f983a.runOnUiThread(new a());
            dg.this.dismiss();
        }
    }

    public dg(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f983a = null;
        this.f983a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_select_toolbar_style);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.toolbar_style_group);
        int i2 = rd.m2851M().f2821V;
        if (i2 != 0) {
            if (i2 == 1) {
                i = R.id.toolbar_style2;
            }
            radioGroup.setOnCheckedChangeListener(new C0238a());
        }
        i = R.id.toolbar_style1;
        radioGroup.check(i);
        radioGroup.setOnCheckedChangeListener(new C0238a());
    }
}

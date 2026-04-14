package p000;

import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class cg extends ye {

    /* renamed from: cg$a */
    public class C0075a implements RadioGroup.OnCheckedChangeListener {
        public C0075a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int i2 = 0;
            if (i != R.id.circular && i == R.id.square) {
                i2 = 1;
            }
            rd.m2851M().f2823X = i2;
            rd.m2851M().x0("home_icon_style", i2);
            cg.this.dismiss();
        }
    }

    public cg(BrowserActivity browserActivity) {
        super(browserActivity);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_select_icon_style);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.icon_style_group);
        int i2 = rd.m2851M().f2823X;
        if (i2 != 0) {
            if (i2 == 1) {
                i = R.id.square;
            }
            radioGroup.setOnCheckedChangeListener(new C0075a());
        }
        i = R.id.circular;
        radioGroup.check(i);
        radioGroup.setOnCheckedChangeListener(new C0075a());
    }
}

package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class cf extends ye implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public BrowserActivity f334a;

    /* renamed from: cf$a */
    public class C0074a implements RadioGroup.OnCheckedChangeListener {
        public C0074a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int m417c = cf.this.m417c(i);
            rd.m2851M().E0 = m417c;
            rd.m2851M().x0("ad_rule_update_circle", m417c);
        }
    }

    public cf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f334a = null;
        this.f334a = browserActivity;
        setOnDismissListener(this);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_auto_update_setting);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.update_setting_group);
        radioGroup.check(m418d(rd.m2851M().E0));
        radioGroup.setOnCheckedChangeListener(new C0074a());
    }

    /* renamed from: c */
    public final int m417c(int i) {
        if (i == R.id.one_day) {
            return 1;
        }
        if (i == R.id.three_days) {
            return 2;
        }
        if (i == R.id.five_days) {
            return 3;
        }
        return i == R.id.seven_days ? 4 : 0;
    }

    /* renamed from: d */
    public final int m418d(int i) {
        return i == 1 ? R.id.one_day : i == 2 ? R.id.three_days : i == 3 ? R.id.five_days : i == 4 ? R.id.seven_days : R.id.never_update;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f334a.m666Z("nav_call_refresh_auto_update_text()");
    }
}

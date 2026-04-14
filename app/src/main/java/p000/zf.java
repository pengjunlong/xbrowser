package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class zf extends ye implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public BrowserActivity f3828a;

    /* renamed from: zf$a */
    public class C0772a implements RadioGroup.OnCheckedChangeListener {
        public C0772a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int m3759c = zf.this.m3759c(i);
            rd.m2851M().F0 = m3759c;
            rd.m2851M().x0("recovery_tab_type", m3759c);
        }
    }

    public zf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3828a = null;
        this.f3828a = browserActivity;
        setOnDismissListener(this);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_recovery_tab_setting);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.recovery_tab_setting_group);
        radioGroup.check(m3760d(rd.m2851M().F0));
        radioGroup.setOnCheckedChangeListener(new C0772a());
    }

    /* renamed from: c */
    public final int m3759c(int i) {
        if (i == R.id.recovery) {
            return 0;
        }
        if (i == R.id.recovery_query) {
            return 1;
        }
        return i == R.id.recovery_never ? 2 : 0;
    }

    /* renamed from: d */
    public final int m3760d(int i) {
        return i == 0 ? R.id.recovery : i == 1 ? R.id.recovery_query : i == 2 ? R.id.recovery_never : R.id.recovery;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f3828a.m666Z("nav_call_update_recovery_tabs_text()");
    }
}

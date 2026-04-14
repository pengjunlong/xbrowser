package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class jf extends ye {

    /* renamed from: a */
    public BrowserActivity f1897a;

    /* renamed from: b */
    public int f1898b;

    /* renamed from: c */
    public RadioGroup f1899c;

    /* renamed from: d */
    public String f1900d;

    /* renamed from: jf$a */
    public class DialogInterfaceOnDismissListenerC0402a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0402a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            jf.this.f1897a.m666Z("updateSelectButtonText()");
        }
    }

    /* renamed from: jf$b */
    public class C0403b implements RadioGroup.OnCheckedChangeListener {
        public C0403b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            BrowserActivity browserActivity;
            int i2;
            if (i == R.id.sr_portrait) {
                jf.this.f1900d = "portrait";
                browserActivity = jf.this.f1897a;
                i2 = 1;
            } else {
                if (i != R.id.sr_landscape) {
                    if (i == R.id.sr_auto) {
                        jf.this.f1900d = "auto";
                        browserActivity = jf.this.f1897a;
                        i2 = -1;
                    }
                    rd.m2851M().Q0(jf.this.f1900d);
                    jf.this.dismiss();
                }
                jf.this.f1900d = "landscape";
                browserActivity = jf.this.f1897a;
                i2 = 0;
            }
            browserActivity.setRequestedOrientation(i2);
            rd.m2851M().Q0(jf.this.f1900d);
            jf.this.dismiss();
        }
    }

    public jf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1897a = null;
        this.f1899c = null;
        this.f1900d = null;
        this.f1897a = browserActivity;
        this.f1900d = rd.m2851M().m2884Z();
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_screen_rotation);
        setOnDismissListener(new DialogInterfaceOnDismissListenerC0402a());
        this.f1899c = (RadioGroup) findViewById(R.id.radioGroup);
        if (this.f1900d.equals("portrait")) {
            i = R.id.sr_portrait;
        } else {
            if (!this.f1900d.equals("landscape")) {
                if (this.f1900d.equals("auto")) {
                    i = R.id.sr_auto;
                }
                this.f1899c.check(this.f1898b);
                this.f1899c.setOnCheckedChangeListener(new C0403b());
            }
            i = R.id.sr_landscape;
        }
        this.f1898b = i;
        this.f1899c.check(this.f1898b);
        this.f1899c.setOnCheckedChangeListener(new C0403b());
    }
}

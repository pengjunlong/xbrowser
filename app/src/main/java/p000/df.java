package p000;

import android.os.Bundle;
import android.widget.RadioGroup;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class df extends ye {

    /* renamed from: a */
    public BrowserActivity f979a;

    /* renamed from: b */
    public RadioGroup f980b;

    /* renamed from: df$a */
    public class C0237a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: df$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                df.this.f979a.m666Z("update_bf_gesture_name()");
            }
        }

        public C0237a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            rd m2851M;
            int i2;
            if (i == R.id.bf_gesture_none) {
                m2851M = rd.m2851M();
                i2 = 0;
            } else if (i == R.id.bf_gesture_normal) {
                m2851M = rd.m2851M();
                i2 = 1;
            } else {
                if (i != R.id.bf_gesture_edge) {
                    if (i == R.id.bf_gesture_bottom) {
                        m2851M = rd.m2851M();
                        i2 = 3;
                    }
                    df.this.f979a.runOnUiThread(new a());
                    df.this.dismiss();
                }
                m2851M = rd.m2851M();
                i2 = 2;
            }
            m2851M.n0 = i2;
            rd.m2851M().x0("back-forward-gesture-trigger-type", i2);
            df.this.f979a.runOnUiThread(new a());
            df.this.dismiss();
        }
    }

    public df(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f979a = null;
        this.f980b = null;
        this.f979a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        RadioGroup radioGroup;
        int i;
        setContentView(R.layout.dlg_change_bf_gesture);
        this.f980b = (RadioGroup) findViewById(R.id.radioGroup);
        int i2 = rd.m2851M().n0;
        if (i2 == 0) {
            radioGroup = this.f980b;
            i = R.id.bf_gesture_none;
        } else if (i2 == 1) {
            radioGroup = this.f980b;
            i = R.id.bf_gesture_normal;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    radioGroup = this.f980b;
                    i = R.id.bf_gesture_bottom;
                }
                this.f980b.setOnCheckedChangeListener(new C0237a());
            }
            radioGroup = this.f980b;
            i = R.id.bf_gesture_edge;
        }
        radioGroup.check(i);
        this.f980b.setOnCheckedChangeListener(new C0237a());
    }
}

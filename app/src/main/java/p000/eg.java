package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class eg extends ye {

    /* renamed from: eg$a */
    public class ViewOnClickListenerC0294a implements View.OnClickListener {
        public ViewOnClickListenerC0294a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            eg.this.mo985b();
            eg.this.dismiss();
        }
    }

    public eg(BrowserActivity browserActivity) {
        super(browserActivity);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_set_default_browser);
        ((Button) findViewById(R.id.btn_go)).setOnClickListener(new ViewOnClickListenerC0294a());
    }

    /* renamed from: b */
    public abstract void mo985b();
}

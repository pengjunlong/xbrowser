package p000;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class ye extends Dialog {
    public ye(Context context) {
        super(context);
    }

    /* renamed from: a */
    public abstract void mo87a(Bundle bundle);

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        if (rd.m2851M().f2841p) {
            getWindow().setBackgroundDrawableResource(R.drawable.night_dialog_bg);
        }
        mo87a(bundle);
    }
}

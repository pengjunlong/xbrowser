package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: h */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0349h extends Activity {
    /* renamed from: b */
    public abstract View mo156b(View view, String str, Context context, AttributeSet attributeSet);

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT < 11 && getLayoutInflater().getFactory() == null) {
            getLayoutInflater().setFactory(this);
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View mo156b = mo156b(null, str, context, attributeSet);
        return mo156b == null ? super.onCreateView(str, context, attributeSet) : mo156b;
    }
}

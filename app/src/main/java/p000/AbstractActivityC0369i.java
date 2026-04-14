package p000;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: i */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0369i extends AbstractActivityC0349h {
    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View mo156b = mo156b(view, str, context, attributeSet);
        return (mo156b != null || Build.VERSION.SDK_INT < 11) ? mo156b : super.onCreateView(view, str, context, attributeSet);
    }
}

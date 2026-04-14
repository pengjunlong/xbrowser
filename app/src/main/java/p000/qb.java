package p000;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class qb {

    /* renamed from: a */
    public final InterfaceC0545a f2713a;

    /* renamed from: qb$a */
    public interface InterfaceC0545a {
        /* renamed from: a */
        boolean mo792a(View view);
    }

    public qb(InterfaceC0545a interfaceC0545a) {
        this.f2713a = interfaceC0545a;
    }

    /* renamed from: a */
    public static qb m2772a(InterfaceC0545a interfaceC0545a) {
        return new qb(interfaceC0545a);
    }

    /* renamed from: b */
    public void m2773b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (this.f2713a.mo792a(childAt)) {
                return;
            }
            if (childAt instanceof ViewGroup) {
                m2773b((ViewGroup) childAt);
            }
        }
    }
}

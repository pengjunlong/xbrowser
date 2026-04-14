package p000;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

/* loaded from: classes.dex */
public class i1 {

    /* renamed from: i1$a */
    public static class LayoutInflaterFactoryC0370a implements LayoutInflater.Factory {

        /* renamed from: a */
        public final l1 f1669a;

        public LayoutInflaterFactoryC0370a(l1 l1Var) {
            this.f1669a = l1Var;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f1669a.onCreateView(null, str, context, attributeSet);
        }

        public String toString() {
            return getClass().getName() + "{" + this.f1669a + "}";
        }
    }

    /* renamed from: a */
    public static void m1580a(LayoutInflater layoutInflater, l1 l1Var) {
        layoutInflater.setFactory(l1Var != null ? new LayoutInflaterFactoryC0370a(l1Var) : null);
    }
}

package p000;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Field;
import p000.i1;

/* loaded from: classes.dex */
public class j1 {

    /* renamed from: a */
    public static Field f1872a;

    /* renamed from: b */
    public static boolean f1873b;

    /* renamed from: j1$a */
    public static class LayoutInflaterFactory2C0396a extends i1.LayoutInflaterFactoryC0370a implements LayoutInflater.Factory2 {
        public LayoutInflaterFactory2C0396a(l1 l1Var) {
            super(l1Var);
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f1669a.onCreateView(view, str, context, attributeSet);
        }
    }

    /* renamed from: a */
    public static void m1784a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f1873b) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                f1872a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f1873b = true;
        }
        Field field = f1872a;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* renamed from: b */
    public static void m1785b(LayoutInflater layoutInflater, l1 l1Var) {
        LayoutInflaterFactory2C0396a layoutInflaterFactory2C0396a = l1Var != null ? new LayoutInflaterFactory2C0396a(l1Var) : null;
        layoutInflater.setFactory2(layoutInflaterFactory2C0396a);
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater.Factory2) {
            m1784a(layoutInflater, (LayoutInflater.Factory2) factory);
        } else {
            m1784a(layoutInflater, layoutInflaterFactory2C0396a);
        }
    }
}

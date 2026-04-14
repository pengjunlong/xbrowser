package p000;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import p000.C0570s;

/* renamed from: f */
/* loaded from: classes.dex */
public final class RunnableC0296f extends AbstractC0560r implements Runnable {

    /* renamed from: u */
    public static final boolean f1216u;

    /* renamed from: a */
    public final C0491o f1217a;

    /* renamed from: b */
    public d f1218b;

    /* renamed from: c */
    public d f1219c;

    /* renamed from: d */
    public int f1220d;

    /* renamed from: e */
    public int f1221e;

    /* renamed from: f */
    public int f1222f;

    /* renamed from: g */
    public int f1223g;

    /* renamed from: h */
    public int f1224h;

    /* renamed from: i */
    public int f1225i;

    /* renamed from: j */
    public int f1226j;

    /* renamed from: k */
    public boolean f1227k;

    /* renamed from: l */
    public String f1228l;

    /* renamed from: m */
    public boolean f1229m;

    /* renamed from: n */
    public int f1230n = -1;

    /* renamed from: o */
    public int f1231o;

    /* renamed from: p */
    public CharSequence f1232p;

    /* renamed from: q */
    public int f1233q;

    /* renamed from: r */
    public CharSequence f1234r;

    /* renamed from: s */
    public ArrayList<String> f1235s;

    /* renamed from: t */
    public ArrayList<String> f1236t;

    /* renamed from: f$a */
    public class a implements C0570s.f {

        /* renamed from: a */
        public final /* synthetic */ ComponentCallbacksC0395j f1237a;

        public a(RunnableC0296f runnableC0296f, ComponentCallbacksC0395j componentCallbacksC0395j) {
            this.f1237a = componentCallbacksC0395j;
        }

        @Override // p000.C0570s.f
        /* renamed from: d */
        public View mo1143d() {
            return this.f1237a.m1773n();
        }
    }

    /* renamed from: f$b */
    public class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f1238a;

        /* renamed from: b */
        public final /* synthetic */ Object f1239b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f1240c;

        /* renamed from: d */
        public final /* synthetic */ e f1241d;

        /* renamed from: e */
        public final /* synthetic */ boolean f1242e;

        /* renamed from: f */
        public final /* synthetic */ ComponentCallbacksC0395j f1243f;

        /* renamed from: g */
        public final /* synthetic */ ComponentCallbacksC0395j f1244g;

        public b(View view, Object obj, ArrayList arrayList, e eVar, boolean z, ComponentCallbacksC0395j componentCallbacksC0395j, ComponentCallbacksC0395j componentCallbacksC0395j2) {
            this.f1238a = view;
            this.f1239b = obj;
            this.f1240c = arrayList;
            this.f1241d = eVar;
            this.f1242e = z;
            this.f1243f = componentCallbacksC0395j;
            this.f1244g = componentCallbacksC0395j2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f1238a.getViewTreeObserver().removeOnPreDrawListener(this);
            Object obj = this.f1239b;
            if (obj == null) {
                return true;
            }
            C0570s.m2934s(obj, this.f1240c);
            this.f1240c.clear();
            u0 m1139v = RunnableC0296f.this.m1139v(this.f1241d, this.f1242e, this.f1243f);
            C0570s.m2937v(this.f1239b, this.f1241d.f1263d, m1139v, this.f1240c);
            RunnableC0296f.this.m1123B(m1139v, this.f1241d);
            RunnableC0296f.this.m1131j(this.f1241d, this.f1243f, this.f1244g, this.f1242e, m1139v);
            return true;
        }
    }

    /* renamed from: f$c */
    public class c implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f1246a;

        /* renamed from: b */
        public final /* synthetic */ e f1247b;

        /* renamed from: c */
        public final /* synthetic */ int f1248c;

        /* renamed from: d */
        public final /* synthetic */ Object f1249d;

        public c(View view, e eVar, int i, Object obj) {
            this.f1246a = view;
            this.f1247b = eVar;
            this.f1248c = i;
            this.f1249d = obj;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f1246a.getViewTreeObserver().removeOnPreDrawListener(this);
            RunnableC0296f.this.m1135o(this.f1247b, this.f1248c, this.f1249d);
            return true;
        }
    }

    /* renamed from: f$d */
    public static final class d {

        /* renamed from: a */
        public d f1251a;

        /* renamed from: b */
        public d f1252b;

        /* renamed from: c */
        public int f1253c;

        /* renamed from: d */
        public ComponentCallbacksC0395j f1254d;

        /* renamed from: e */
        public int f1255e;

        /* renamed from: f */
        public int f1256f;

        /* renamed from: g */
        public int f1257g;

        /* renamed from: h */
        public int f1258h;

        /* renamed from: i */
        public ArrayList<ComponentCallbacksC0395j> f1259i;
    }

    /* renamed from: f$e */
    public class e {

        /* renamed from: a */
        public u0<String, String> f1260a = new u0<>();

        /* renamed from: b */
        public ArrayList<View> f1261b = new ArrayList<>();

        /* renamed from: c */
        public C0570s.e f1262c = new C0570s.e();

        /* renamed from: d */
        public View f1263d;

        public e(RunnableC0296f runnableC0296f) {
        }
    }

    static {
        f1216u = Build.VERSION.SDK_INT >= 21;
    }

    public RunnableC0296f(C0491o c0491o) {
        this.f1217a = c0491o;
    }

    /* renamed from: C */
    public static void m1110C(SparseArray<ComponentCallbacksC0395j> sparseArray, ComponentCallbacksC0395j componentCallbacksC0395j) {
        int i;
        if (componentCallbacksC0395j == null || (i = componentCallbacksC0395j.f1868x) == 0 || componentCallbacksC0395j.m1777t() || !componentCallbacksC0395j.m1776s() || componentCallbacksC0395j.m1773n() == null || sparseArray.get(i) != null) {
            return;
        }
        sparseArray.put(i, componentCallbacksC0395j);
    }

    /* renamed from: E */
    public static void m1111E(u0<String, String> u0Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        for (int i = 0; i < u0Var.size(); i++) {
            if (str.equals(u0Var.m3660k(i))) {
                u0Var.m3659j(i, str2);
                return;
            }
        }
        u0Var.put(str, str2);
    }

    /* renamed from: G */
    public static void m1112G(e eVar, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                m1111E(eVar.f1260a, arrayList.get(i), arrayList2.get(i));
            }
        }
    }

    /* renamed from: k */
    public static Object m1117k(Object obj, ComponentCallbacksC0395j componentCallbacksC0395j, ArrayList<View> arrayList, u0<String, View> u0Var, View view) {
        return obj != null ? C0570s.m2922g(obj, componentCallbacksC0395j.m1773n(), arrayList, u0Var, view) : obj;
    }

    /* renamed from: q */
    public static Object m1118q(ComponentCallbacksC0395j componentCallbacksC0395j, boolean z) {
        if (componentCallbacksC0395j == null) {
            return null;
        }
        return C0570s.m2925j(z ? componentCallbacksC0395j.m1768i() : componentCallbacksC0395j.m1765f());
    }

    /* renamed from: r */
    public static Object m1119r(ComponentCallbacksC0395j componentCallbacksC0395j, boolean z) {
        if (componentCallbacksC0395j == null) {
            return null;
        }
        return C0570s.m2925j(z ? componentCallbacksC0395j.m1770k() : componentCallbacksC0395j.m1766g());
    }

    /* renamed from: t */
    public static Object m1120t(ComponentCallbacksC0395j componentCallbacksC0395j, ComponentCallbacksC0395j componentCallbacksC0395j2, boolean z) {
        if (componentCallbacksC0395j == null || componentCallbacksC0395j2 == null) {
            return null;
        }
        return C0570s.m2938w(z ? componentCallbacksC0395j2.m1772m() : componentCallbacksC0395j.m1771l());
    }

    /* renamed from: y */
    public static u0<String, View> m1121y(ArrayList<String> arrayList, ArrayList<String> arrayList2, u0<String, View> u0Var) {
        if (u0Var.isEmpty()) {
            return u0Var;
        }
        u0<String, View> u0Var2 = new u0<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = u0Var.get(arrayList.get(i));
            if (view != null) {
                u0Var2.put(arrayList2.get(i), view);
            }
        }
        return u0Var2;
    }

    /* renamed from: A */
    public final void m1122A(e eVar, u0<String, View> u0Var, boolean z) {
        ArrayList<String> arrayList = this.f1236t;
        int size = arrayList == null ? 0 : arrayList.size();
        for (int i = 0; i < size; i++) {
            String str = this.f1235s.get(i);
            View view = u0Var.get(this.f1236t.get(i));
            if (view != null) {
                String m2930o = C0570s.m2930o(view);
                u0<String, String> u0Var2 = eVar.f1260a;
                if (z) {
                    m1111E(u0Var2, str, m2930o);
                } else {
                    m1111E(u0Var2, m2930o, str);
                }
            }
        }
    }

    /* renamed from: B */
    public final void m1123B(u0<String, View> u0Var, e eVar) {
        View view;
        if (this.f1236t == null || u0Var.isEmpty() || (view = u0Var.get(this.f1236t.get(0))) == null) {
            return;
        }
        eVar.f1262c.f2891a = view;
    }

    /* renamed from: D */
    public final void m1124D(SparseArray<ComponentCallbacksC0395j> sparseArray, ComponentCallbacksC0395j componentCallbacksC0395j) {
        int i;
        if (componentCallbacksC0395j == null || (i = componentCallbacksC0395j.f1868x) == 0) {
            return;
        }
        sparseArray.put(i, componentCallbacksC0395j);
    }

    /* renamed from: F */
    public final void m1125F(e eVar, u0<String, View> u0Var, boolean z) {
        int size = u0Var.size();
        for (int i = 0; i < size; i++) {
            String m3657h = u0Var.m3657h(i);
            String m2930o = C0570s.m2930o(u0Var.m3660k(i));
            u0<String, String> u0Var2 = eVar.f1260a;
            if (z) {
                m1111E(u0Var2, m3657h, m2930o);
            } else {
                m1111E(u0Var2, m2930o, m3657h);
            }
        }
    }

    /* renamed from: e */
    public void m1126e(d dVar) {
        if (this.f1218b == null) {
            this.f1219c = dVar;
            this.f1218b = dVar;
        } else {
            d dVar2 = this.f1219c;
            dVar.f1252b = dVar2;
            dVar2.f1251a = dVar;
            this.f1219c = dVar;
        }
        dVar.f1255e = this.f1221e;
        dVar.f1256f = this.f1222f;
        dVar.f1257g = this.f1223g;
        dVar.f1258h = this.f1224h;
        this.f1220d++;
    }

    /* renamed from: f */
    public final e m1127f(SparseArray<ComponentCallbacksC0395j> sparseArray, SparseArray<ComponentCallbacksC0395j> sparseArray2, boolean z) {
        e eVar = new e(this);
        eVar.f1263d = new View(this.f1217a.f2444m.m2202h());
        boolean z2 = false;
        for (int i = 0; i < sparseArray.size(); i++) {
            if (m1132l(sparseArray.keyAt(i), eVar, z, sparseArray, sparseArray2)) {
                z2 = true;
            }
        }
        for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
            int keyAt = sparseArray2.keyAt(i2);
            if (sparseArray.get(keyAt) == null && m1132l(keyAt, eVar, z, sparseArray, sparseArray2)) {
                z2 = true;
            }
        }
        if (z2) {
            return eVar;
        }
        return null;
    }

    /* renamed from: g */
    public void m1128g(int i) {
        if (this.f1227k) {
            if (C0491o.f2429x) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            for (d dVar = this.f1218b; dVar != null; dVar = dVar.f1251a) {
                ComponentCallbacksC0395j componentCallbacksC0395j = dVar.f1254d;
                if (componentCallbacksC0395j != null) {
                    componentCallbacksC0395j.f1862r += i;
                    if (C0491o.f2429x) {
                        Log.v("FragmentManager", "Bump nesting of " + dVar.f1254d + " to " + dVar.f1254d.f1862r);
                    }
                }
                ArrayList<ComponentCallbacksC0395j> arrayList = dVar.f1259i;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ComponentCallbacksC0395j componentCallbacksC0395j2 = dVar.f1259i.get(size);
                        componentCallbacksC0395j2.f1862r += i;
                        if (C0491o.f2429x) {
                            Log.v("FragmentManager", "Bump nesting of " + componentCallbacksC0395j2 + " to " + componentCallbacksC0395j2.f1862r);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public void m1129h(SparseArray<ComponentCallbacksC0395j> sparseArray, SparseArray<ComponentCallbacksC0395j> sparseArray2) {
        if (this.f1217a.f2445n.mo167b()) {
            for (d dVar = this.f1218b; dVar != null; dVar = dVar.f1251a) {
                switch (dVar.f1253c) {
                    case 2:
                        ArrayList<ComponentCallbacksC0395j> arrayList = dVar.f1259i;
                        if (arrayList != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                m1124D(sparseArray2, dVar.f1259i.get(size));
                            }
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        m1124D(sparseArray2, dVar.f1254d);
                        continue;
                }
                m1110C(sparseArray, dVar.f1254d);
            }
        }
    }

    /* renamed from: i */
    public final void m1130i(SparseArray<ComponentCallbacksC0395j> sparseArray, SparseArray<ComponentCallbacksC0395j> sparseArray2) {
        ComponentCallbacksC0395j componentCallbacksC0395j;
        if (this.f1217a.f2445n.mo167b()) {
            for (d dVar = this.f1218b; dVar != null; dVar = dVar.f1251a) {
                switch (dVar.f1253c) {
                    case 1:
                    case 5:
                    case 7:
                        componentCallbacksC0395j = dVar.f1254d;
                        break;
                    case 2:
                        componentCallbacksC0395j = dVar.f1254d;
                        if (this.f1217a.f2436e != null) {
                            for (int i = 0; i < this.f1217a.f2436e.size(); i++) {
                                ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f1217a.f2436e.get(i);
                                if (componentCallbacksC0395j == null || componentCallbacksC0395j2.f1868x == componentCallbacksC0395j.f1868x) {
                                    if (componentCallbacksC0395j2 == componentCallbacksC0395j) {
                                        componentCallbacksC0395j = null;
                                    } else {
                                        m1110C(sparseArray, componentCallbacksC0395j2);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        m1110C(sparseArray, dVar.f1254d);
                        continue;
                }
                m1124D(sparseArray2, componentCallbacksC0395j);
            }
        }
    }

    /* renamed from: j */
    public final void m1131j(e eVar, ComponentCallbacksC0395j componentCallbacksC0395j, ComponentCallbacksC0395j componentCallbacksC0395j2, boolean z, u0<String, View> u0Var) {
        m0 m0Var = z ? componentCallbacksC0395j2.f1843X : componentCallbacksC0395j.f1843X;
        if (m0Var != null) {
            m0Var.m2211b(new ArrayList(u0Var.keySet()), new ArrayList(u0Var.values()), null);
        }
    }

    /* renamed from: l */
    public final boolean m1132l(int i, e eVar, boolean z, SparseArray<ComponentCallbacksC0395j> sparseArray, SparseArray<ComponentCallbacksC0395j> sparseArray2) {
        Object obj;
        Object obj2;
        u0<String, View> u0Var;
        Object obj3;
        View view;
        ViewGroup viewGroup = (ViewGroup) this.f1217a.f2445n.mo166a(i);
        if (viewGroup == null) {
            return false;
        }
        ComponentCallbacksC0395j componentCallbacksC0395j = sparseArray2.get(i);
        ComponentCallbacksC0395j componentCallbacksC0395j2 = sparseArray.get(i);
        Object m1118q = m1118q(componentCallbacksC0395j, z);
        Object m1120t = m1120t(componentCallbacksC0395j, componentCallbacksC0395j2, z);
        Object m1119r = m1119r(componentCallbacksC0395j2, z);
        ArrayList<View> arrayList = new ArrayList<>();
        Object obj4 = null;
        if (m1120t != null) {
            u0<String, View> m1142z = m1142z(eVar, componentCallbacksC0395j2, z);
            if (m1142z.isEmpty()) {
                u0Var = null;
                obj = m1119r;
                obj2 = m1118q;
            } else {
                m0 m0Var = z ? componentCallbacksC0395j2.f1843X : componentCallbacksC0395j.f1843X;
                if (m0Var != null) {
                    m0Var.m2212c(new ArrayList(m1142z.keySet()), new ArrayList(m1142z.values()), null);
                }
                obj = m1119r;
                obj2 = m1118q;
                m1141x(eVar, viewGroup, m1120t, componentCallbacksC0395j, componentCallbacksC0395j2, z, arrayList);
                obj4 = m1120t;
                u0Var = m1142z;
            }
        } else {
            obj = m1119r;
            obj2 = m1118q;
            u0Var = null;
            obj4 = m1120t;
        }
        if (obj2 == null && obj4 == null && obj == null) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        Object m1117k = m1117k(obj, componentCallbacksC0395j2, arrayList2, u0Var, eVar.f1263d);
        ArrayList<String> arrayList3 = this.f1236t;
        if (arrayList3 != null && u0Var != null && (view = u0Var.get(arrayList3.get(0))) != null) {
            if (m1117k != null) {
                C0570s.m2935t(m1117k, view);
            }
            if (obj4 != null) {
                C0570s.m2935t(obj4, view);
            }
        }
        a aVar = new a(this, componentCallbacksC0395j);
        ArrayList arrayList4 = new ArrayList();
        u0 u0Var2 = new u0();
        Object m2933r = C0570s.m2933r(obj2, m1117k, obj4, componentCallbacksC0395j != null ? z ? componentCallbacksC0395j.m1763d() : componentCallbacksC0395j.m1762c() : true);
        if (m2933r != null) {
            obj3 = m2933r;
            C0570s.m2919d(obj2, obj4, viewGroup, aVar, eVar.f1263d, eVar.f1262c, eVar.f1260a, arrayList4, u0Var, u0Var2, arrayList);
            m1136p(viewGroup, eVar, i, obj3);
            C0570s.m2927l(obj3, eVar.f1263d, true);
            m1135o(eVar, i, obj3);
            C0570s.m2920e(viewGroup, obj3);
            C0570s.m2924i(viewGroup, eVar.f1263d, obj2, arrayList4, m1117k, arrayList2, obj4, arrayList, obj3, eVar.f1261b, u0Var2);
        } else {
            obj3 = m2933r;
        }
        return obj3 != null;
    }

    /* renamed from: m */
    public void m1133m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        m1134n(str, printWriter, true);
    }

    /* renamed from: n */
    public void m1134n(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1228l);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1230n);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1229m);
            if (this.f1225i != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1225i));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f1226j));
            }
            if (this.f1221e != 0 || this.f1222f != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1221e));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1222f));
            }
            if (this.f1223g != 0 || this.f1224h != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1223g));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1224h));
            }
            if (this.f1231o != 0 || this.f1232p != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1231o));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1232p);
            }
            if (this.f1233q != 0 || this.f1234r != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1233q));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1234r);
            }
        }
        if (this.f1218b != null) {
            printWriter.print(str);
            printWriter.println("Operations:");
            String str3 = str + "    ";
            d dVar = this.f1218b;
            int i = 0;
            while (dVar != null) {
                switch (dVar.f1253c) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    default:
                        str2 = "cmd=" + dVar.f1253c;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(dVar.f1254d);
                if (z) {
                    if (dVar.f1255e != 0 || dVar.f1256f != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(dVar.f1255e));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(dVar.f1256f));
                    }
                    if (dVar.f1257g != 0 || dVar.f1258h != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(dVar.f1257g));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(dVar.f1258h));
                    }
                }
                ArrayList<ComponentCallbacksC0395j> arrayList = dVar.f1259i;
                if (arrayList != null && arrayList.size() > 0) {
                    for (int i2 = 0; i2 < dVar.f1259i.size(); i2++) {
                        printWriter.print(str3);
                        if (dVar.f1259i.size() == 1) {
                            printWriter.print("Removed: ");
                        } else {
                            if (i2 == 0) {
                                printWriter.println("Removed:");
                            }
                            printWriter.print(str3);
                            printWriter.print("  #");
                            printWriter.print(i2);
                            printWriter.print(": ");
                        }
                        printWriter.println(dVar.f1259i.get(i2));
                    }
                }
                dVar = dVar.f1251a;
                i++;
            }
        }
    }

    /* renamed from: o */
    public final void m1135o(e eVar, int i, Object obj) {
        if (this.f1217a.f2436e != null) {
            for (int i2 = 0; i2 < this.f1217a.f2436e.size(); i2++) {
                ComponentCallbacksC0395j componentCallbacksC0395j = this.f1217a.f2436e.get(i2);
                View view = componentCallbacksC0395j.f1828I;
                if (view != null && componentCallbacksC0395j.f1827H != null && componentCallbacksC0395j.f1868x == i) {
                    if (!componentCallbacksC0395j.f1870z) {
                        C0570s.m2927l(obj, view, false);
                        eVar.f1261b.remove(componentCallbacksC0395j.f1828I);
                    } else if (!eVar.f1261b.contains(view)) {
                        C0570s.m2927l(obj, componentCallbacksC0395j.f1828I, true);
                        eVar.f1261b.add(componentCallbacksC0395j.f1828I);
                    }
                }
            }
        }
    }

    /* renamed from: p */
    public final void m1136p(View view, e eVar, int i, Object obj) {
        view.getViewTreeObserver().addOnPreDrawListener(new c(view, eVar, i, obj));
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar;
        if (C0491o.f2429x) {
            Log.v("FragmentManager", "Run: " + this);
        }
        if (this.f1227k && this.f1230n < 0) {
            throw new IllegalStateException("addToBackStack() called after commit()");
        }
        m1128g(1);
        if (f1216u) {
            SparseArray<ComponentCallbacksC0395j> sparseArray = new SparseArray<>();
            SparseArray<ComponentCallbacksC0395j> sparseArray2 = new SparseArray<>();
            m1130i(sparseArray, sparseArray2);
            eVar = m1127f(sparseArray, sparseArray2, false);
        } else {
            eVar = null;
        }
        int i = eVar != null ? 0 : this.f1226j;
        int i2 = eVar != null ? 0 : this.f1225i;
        for (d dVar = this.f1218b; dVar != null; dVar = dVar.f1251a) {
            int i3 = eVar != null ? 0 : dVar.f1255e;
            int i4 = eVar != null ? 0 : dVar.f1256f;
            switch (dVar.f1253c) {
                case 1:
                    ComponentCallbacksC0395j componentCallbacksC0395j = dVar.f1254d;
                    componentCallbacksC0395j.f1826G = i3;
                    this.f1217a.m2436d(componentCallbacksC0395j, false);
                    continue;
                case 2:
                    ComponentCallbacksC0395j componentCallbacksC0395j2 = dVar.f1254d;
                    int i5 = componentCallbacksC0395j2.f1868x;
                    if (this.f1217a.f2436e != null) {
                        for (int i6 = 0; i6 < this.f1217a.f2436e.size(); i6++) {
                            ComponentCallbacksC0395j componentCallbacksC0395j3 = this.f1217a.f2436e.get(i6);
                            if (C0491o.f2429x) {
                                Log.v("FragmentManager", "OP_REPLACE: adding=" + componentCallbacksC0395j2 + " old=" + componentCallbacksC0395j3);
                            }
                            if (componentCallbacksC0395j3.f1868x == i5) {
                                if (componentCallbacksC0395j3 == componentCallbacksC0395j2) {
                                    dVar.f1254d = null;
                                    componentCallbacksC0395j2 = null;
                                } else {
                                    if (dVar.f1259i == null) {
                                        dVar.f1259i = new ArrayList<>();
                                    }
                                    dVar.f1259i.add(componentCallbacksC0395j3);
                                    componentCallbacksC0395j3.f1826G = i4;
                                    if (this.f1227k) {
                                        componentCallbacksC0395j3.f1862r++;
                                        if (C0491o.f2429x) {
                                            Log.v("FragmentManager", "Bump nesting of " + componentCallbacksC0395j3 + " to " + componentCallbacksC0395j3.f1862r);
                                        }
                                    }
                                    this.f1217a.m2430U(componentCallbacksC0395j3, i2, i);
                                }
                            }
                        }
                    }
                    if (componentCallbacksC0395j2 != null) {
                        componentCallbacksC0395j2.f1826G = i3;
                        this.f1217a.m2436d(componentCallbacksC0395j2, false);
                    }
                    break;
                case 3:
                    ComponentCallbacksC0395j componentCallbacksC0395j4 = dVar.f1254d;
                    componentCallbacksC0395j4.f1826G = i4;
                    this.f1217a.m2430U(componentCallbacksC0395j4, i2, i);
                    break;
                case 4:
                    ComponentCallbacksC0395j componentCallbacksC0395j5 = dVar.f1254d;
                    componentCallbacksC0395j5.f1826G = i4;
                    this.f1217a.m2418F(componentCallbacksC0395j5, i2, i);
                    break;
                case 5:
                    ComponentCallbacksC0395j componentCallbacksC0395j6 = dVar.f1254d;
                    componentCallbacksC0395j6.f1826G = i3;
                    this.f1217a.f0(componentCallbacksC0395j6, i2, i);
                    break;
                case de.LinePageIndicator_unselectedColor /* 6 */:
                    ComponentCallbacksC0395j componentCallbacksC0395j7 = dVar.f1254d;
                    componentCallbacksC0395j7.f1826G = i4;
                    this.f1217a.m2440h(componentCallbacksC0395j7, i2, i);
                    break;
                case 7:
                    ComponentCallbacksC0395j componentCallbacksC0395j8 = dVar.f1254d;
                    componentCallbacksC0395j8.f1826G = i3;
                    this.f1217a.m2438f(componentCallbacksC0395j8, i2, i);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + dVar.f1253c);
            }
        }
        C0491o c0491o = this.f1217a;
        c0491o.m2422M(c0491o.f2443l, i2, i, true);
        if (this.f1227k) {
            this.f1217a.m2435c(this);
        }
    }

    /* renamed from: s */
    public String m1137s() {
        return this.f1228l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1230n >= 0) {
            sb.append(" #");
            sb.append(this.f1230n);
        }
        if (this.f1228l != null) {
            sb.append(" ");
            sb.append(this.f1228l);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: u */
    public final u0<String, View> m1138u(e eVar, ComponentCallbacksC0395j componentCallbacksC0395j, boolean z) {
        u0<String, View> u0Var = new u0<>();
        View m1773n = componentCallbacksC0395j.m1773n();
        if (m1773n == null || this.f1235s == null) {
            return u0Var;
        }
        C0570s.m2928m(u0Var, m1773n);
        if (z) {
            return m1121y(this.f1235s, this.f1236t, u0Var);
        }
        u0Var.m3154m(this.f1236t);
        return u0Var;
    }

    /* renamed from: v */
    public final u0<String, View> m1139v(e eVar, boolean z, ComponentCallbacksC0395j componentCallbacksC0395j) {
        u0<String, View> m1138u = m1138u(eVar, componentCallbacksC0395j, z);
        if (z) {
            m0 m0Var = componentCallbacksC0395j.f1844Y;
            if (m0Var != null) {
                m0Var.m2210a(this.f1236t, m1138u);
            }
            m1122A(eVar, m1138u, true);
        } else {
            m0 m0Var2 = componentCallbacksC0395j.f1843X;
            if (m0Var2 != null) {
                m0Var2.m2210a(this.f1236t, m1138u);
            }
            m1125F(eVar, m1138u, true);
        }
        return m1138u;
    }

    /* renamed from: w */
    public e m1140w(boolean z, e eVar, SparseArray<ComponentCallbacksC0395j> sparseArray, SparseArray<ComponentCallbacksC0395j> sparseArray2) {
        e eVar2 = null;
        if (C0491o.f2429x) {
            Log.v("FragmentManager", "popFromBackStack: " + this);
            m1133m("  ", null, new PrintWriter(new x0("FragmentManager")), null);
        }
        if (f1216u) {
            if (eVar == null) {
                if (sparseArray.size() != 0 || sparseArray2.size() != 0) {
                    eVar = m1127f(sparseArray, sparseArray2, true);
                }
            } else if (!z) {
                m1112G(eVar, this.f1236t, this.f1235s);
            }
        }
        m1128g(-1);
        int i = eVar != null ? 0 : this.f1226j;
        int i2 = eVar != null ? 0 : this.f1225i;
        for (d dVar = this.f1219c; dVar != null; dVar = dVar.f1252b) {
            int i3 = eVar != null ? 0 : dVar.f1257g;
            int i4 = eVar != null ? 0 : dVar.f1258h;
            switch (dVar.f1253c) {
                case 1:
                    ComponentCallbacksC0395j componentCallbacksC0395j = dVar.f1254d;
                    componentCallbacksC0395j.f1826G = i4;
                    this.f1217a.m2430U(componentCallbacksC0395j, C0491o.m2412Y(i2), i);
                    break;
                case 2:
                    ComponentCallbacksC0395j componentCallbacksC0395j2 = dVar.f1254d;
                    if (componentCallbacksC0395j2 != null) {
                        componentCallbacksC0395j2.f1826G = i4;
                        this.f1217a.m2430U(componentCallbacksC0395j2, C0491o.m2412Y(i2), i);
                    }
                    if (dVar.f1259i != null) {
                        for (int i5 = 0; i5 < dVar.f1259i.size(); i5++) {
                            ComponentCallbacksC0395j componentCallbacksC0395j3 = dVar.f1259i.get(i5);
                            componentCallbacksC0395j3.f1826G = i3;
                            this.f1217a.m2436d(componentCallbacksC0395j3, false);
                        }
                        break;
                    } else {
                        break;
                    }
                case 3:
                    ComponentCallbacksC0395j componentCallbacksC0395j4 = dVar.f1254d;
                    componentCallbacksC0395j4.f1826G = i3;
                    this.f1217a.m2436d(componentCallbacksC0395j4, false);
                    break;
                case 4:
                    ComponentCallbacksC0395j componentCallbacksC0395j5 = dVar.f1254d;
                    componentCallbacksC0395j5.f1826G = i3;
                    this.f1217a.f0(componentCallbacksC0395j5, C0491o.m2412Y(i2), i);
                    break;
                case 5:
                    ComponentCallbacksC0395j componentCallbacksC0395j6 = dVar.f1254d;
                    componentCallbacksC0395j6.f1826G = i4;
                    this.f1217a.m2418F(componentCallbacksC0395j6, C0491o.m2412Y(i2), i);
                    break;
                case de.LinePageIndicator_unselectedColor /* 6 */:
                    ComponentCallbacksC0395j componentCallbacksC0395j7 = dVar.f1254d;
                    componentCallbacksC0395j7.f1826G = i3;
                    this.f1217a.m2438f(componentCallbacksC0395j7, C0491o.m2412Y(i2), i);
                    break;
                case 7:
                    ComponentCallbacksC0395j componentCallbacksC0395j8 = dVar.f1254d;
                    componentCallbacksC0395j8.f1826G = i3;
                    this.f1217a.m2440h(componentCallbacksC0395j8, C0491o.m2412Y(i2), i);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + dVar.f1253c);
            }
        }
        if (z) {
            C0491o c0491o = this.f1217a;
            c0491o.m2422M(c0491o.f2443l, C0491o.m2412Y(i2), i, true);
        } else {
            eVar2 = eVar;
        }
        int i6 = this.f1230n;
        if (i6 >= 0) {
            this.f1217a.m2415C(i6);
            this.f1230n = -1;
        }
        return eVar2;
    }

    /* renamed from: x */
    public final void m1141x(e eVar, View view, Object obj, ComponentCallbacksC0395j componentCallbacksC0395j, ComponentCallbacksC0395j componentCallbacksC0395j2, boolean z, ArrayList<View> arrayList) {
        view.getViewTreeObserver().addOnPreDrawListener(new b(view, obj, arrayList, eVar, z, componentCallbacksC0395j, componentCallbacksC0395j2));
    }

    /* renamed from: z */
    public final u0<String, View> m1142z(e eVar, ComponentCallbacksC0395j componentCallbacksC0395j, boolean z) {
        u0<String, View> u0Var = new u0<>();
        if (this.f1235s != null) {
            C0570s.m2928m(u0Var, componentCallbacksC0395j.m1773n());
            if (z) {
                u0Var.m3154m(this.f1236t);
            } else {
                u0Var = m1121y(this.f1235s, this.f1236t, u0Var);
            }
        }
        if (z) {
            m0 m0Var = componentCallbacksC0395j.f1843X;
            if (m0Var != null) {
                m0Var.m2210a(this.f1236t, u0Var);
            }
            m1122A(eVar, u0Var, false);
        } else {
            m0 m0Var2 = componentCallbacksC0395j.f1844Y;
            if (m0Var2 != null) {
                m0Var2.m2210a(this.f1236t, u0Var);
            }
            m1125F(eVar, u0Var, false);
        }
        return u0Var;
    }
}

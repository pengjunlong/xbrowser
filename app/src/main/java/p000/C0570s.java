package p000;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: s */
/* loaded from: classes.dex */
public class C0570s {

    /* renamed from: s$a */
    public static class a extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f2870a;

        public a(Rect rect) {
            this.f2870a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f2870a;
        }
    }

    /* renamed from: s$b */
    public static class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f2871a;

        /* renamed from: b */
        public final /* synthetic */ Transition f2872b;

        /* renamed from: c */
        public final /* synthetic */ View f2873c;

        /* renamed from: d */
        public final /* synthetic */ f f2874d;

        /* renamed from: e */
        public final /* synthetic */ Map f2875e;

        /* renamed from: f */
        public final /* synthetic */ Map f2876f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList f2877g;

        public b(View view, Transition transition, View view2, f fVar, Map map, Map map2, ArrayList arrayList) {
            this.f2871a = view;
            this.f2872b = transition;
            this.f2873c = view2;
            this.f2874d = fVar;
            this.f2875e = map;
            this.f2876f = map2;
            this.f2877g = arrayList;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2871a.getViewTreeObserver().removeOnPreDrawListener(this);
            Transition transition = this.f2872b;
            if (transition != null) {
                transition.removeTarget(this.f2873c);
            }
            View mo1143d = this.f2874d.mo1143d();
            if (mo1143d == null) {
                return true;
            }
            if (!this.f2875e.isEmpty()) {
                C0570s.m2928m(this.f2876f, mo1143d);
                this.f2876f.keySet().retainAll(this.f2875e.values());
                for (Map.Entry entry : this.f2875e.entrySet()) {
                    View view = (View) this.f2876f.get((String) entry.getValue());
                    if (view != null) {
                        view.setTransitionName((String) entry.getKey());
                    }
                }
            }
            if (this.f2872b == null) {
                return true;
            }
            C0570s.m2923h(this.f2877g, mo1143d);
            this.f2877g.removeAll(this.f2876f.values());
            this.f2877g.add(this.f2873c);
            C0570s.m2918c(this.f2872b, this.f2877g);
            return true;
        }
    }

    /* renamed from: s$c */
    public static class c extends Transition.EpicenterCallback {

        /* renamed from: a */
        public Rect f2878a;

        /* renamed from: b */
        public final /* synthetic */ e f2879b;

        public c(e eVar) {
            this.f2879b = eVar;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            View view;
            if (this.f2878a == null && (view = this.f2879b.f2891a) != null) {
                this.f2878a = C0570s.m2929n(view);
            }
            return this.f2878a;
        }
    }

    /* renamed from: s$d */
    public static class d implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f2880a;

        /* renamed from: b */
        public final /* synthetic */ Transition f2881b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f2882c;

        /* renamed from: d */
        public final /* synthetic */ Transition f2883d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f2884e;

        /* renamed from: f */
        public final /* synthetic */ Transition f2885f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList f2886g;

        /* renamed from: h */
        public final /* synthetic */ Map f2887h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList f2888i;

        /* renamed from: j */
        public final /* synthetic */ Transition f2889j;

        /* renamed from: k */
        public final /* synthetic */ View f2890k;

        public d(View view, Transition transition, ArrayList arrayList, Transition transition2, ArrayList arrayList2, Transition transition3, ArrayList arrayList3, Map map, ArrayList arrayList4, Transition transition4, View view2) {
            this.f2880a = view;
            this.f2881b = transition;
            this.f2882c = arrayList;
            this.f2883d = transition2;
            this.f2884e = arrayList2;
            this.f2885f = transition3;
            this.f2886g = arrayList3;
            this.f2887h = map;
            this.f2888i = arrayList4;
            this.f2889j = transition4;
            this.f2890k = view2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2880a.getViewTreeObserver().removeOnPreDrawListener(this);
            Transition transition = this.f2881b;
            if (transition != null) {
                C0570s.m2934s(transition, this.f2882c);
            }
            Transition transition2 = this.f2883d;
            if (transition2 != null) {
                C0570s.m2934s(transition2, this.f2884e);
            }
            Transition transition3 = this.f2885f;
            if (transition3 != null) {
                C0570s.m2934s(transition3, this.f2886g);
            }
            for (Map.Entry entry : this.f2887h.entrySet()) {
                ((View) entry.getValue()).setTransitionName((String) entry.getKey());
            }
            int size = this.f2888i.size();
            for (int i = 0; i < size; i++) {
                this.f2889j.excludeTarget((View) this.f2888i.get(i), false);
            }
            this.f2889j.excludeTarget(this.f2890k, false);
            return true;
        }
    }

    /* renamed from: s$e */
    public static class e {

        /* renamed from: a */
        public View f2891a;
    }

    /* renamed from: s$f */
    public interface f {
        /* renamed from: d */
        View mo1143d();
    }

    /* renamed from: c */
    public static void m2918c(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                m2918c(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (m2931p(transition) || !m2932q(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget(arrayList.get(i));
            i++;
        }
    }

    /* renamed from: d */
    public static void m2919d(Object obj, Object obj2, View view, f fVar, View view2, e eVar, Map<String, String> map, ArrayList<View> arrayList, Map<String, View> map2, Map<String, View> map3, ArrayList<View> arrayList2) {
        if (obj == null && obj2 == null) {
            return;
        }
        Transition transition = (Transition) obj;
        if (transition != null) {
            transition.addTarget(view2);
        }
        if (obj2 != null) {
            m2937v(obj2, view2, map2, arrayList2);
        }
        if (fVar != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new b(view, transition, view2, fVar, map, map3, arrayList));
        }
        m2936u(transition, eVar);
    }

    /* renamed from: e */
    public static void m2920e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    /* renamed from: f */
    public static void m2921f(List<View> list, View view) {
        int size = list.size();
        if (m2926k(list, view, size)) {
            return;
        }
        list.add(view);
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!m2926k(list, childAt, size)) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: g */
    public static Object m2922g(Object obj, View view, ArrayList<View> arrayList, Map<String, View> map, View view2) {
        if (obj == null) {
            return obj;
        }
        m2923h(arrayList, view);
        if (map != null) {
            arrayList.removeAll(map.values());
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        arrayList.add(view2);
        m2918c((Transition) obj, arrayList);
        return obj;
    }

    /* renamed from: h */
    public static void m2923h(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z = view instanceof ViewGroup;
            View view2 = view;
            if (z) {
                ViewGroup viewGroup = (ViewGroup) view;
                boolean isTransitionGroup = viewGroup.isTransitionGroup();
                view2 = viewGroup;
                if (!isTransitionGroup) {
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        m2923h(arrayList, viewGroup.getChildAt(i));
                    }
                    return;
                }
            }
            arrayList.add(view2);
        }
    }

    /* renamed from: i */
    public static void m2924i(View view, View view2, Object obj, ArrayList<View> arrayList, Object obj2, ArrayList<View> arrayList2, Object obj3, ArrayList<View> arrayList3, Object obj4, ArrayList<View> arrayList4, Map<String, View> map) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        Transition transition4 = (Transition) obj4;
        if (transition4 != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new d(view, transition, arrayList, transition2, arrayList2, transition3, arrayList3, map, arrayList4, transition4, view2));
        }
    }

    /* renamed from: j */
    public static Object m2925j(Object obj) {
        return obj != null ? ((Transition) obj).clone() : obj;
    }

    /* renamed from: k */
    public static boolean m2926k(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static void m2927l(Object obj, View view, boolean z) {
        ((Transition) obj).excludeTarget(view, z);
    }

    /* renamed from: m */
    public static void m2928m(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                map.put(transitionName, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m2928m(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* renamed from: n */
    public static Rect m2929n(View view) {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
        return rect;
    }

    /* renamed from: o */
    public static String m2930o(View view) {
        return view.getTransitionName();
    }

    /* renamed from: p */
    public static boolean m2931p(Transition transition) {
        return (m2932q(transition.getTargetIds()) && m2932q(transition.getTargetNames()) && m2932q(transition.getTargetTypes())) ? false : true;
    }

    /* renamed from: q */
    public static boolean m2932q(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: r */
    public static Object m2933r(Object obj, Object obj2, Object obj3, boolean z) {
        TransitionSet transitionSet;
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition == null || transition2 == null) {
            z = true;
        }
        if (z) {
            transitionSet = new TransitionSet();
            if (transition != null) {
                transitionSet.addTransition(transition);
            }
            if (transition2 != null) {
                transitionSet.addTransition(transition2);
            }
            if (transition3 == null) {
                return transitionSet;
            }
        } else {
            if (transition2 != null && transition != null) {
                transition = new TransitionSet().addTransition(transition2).addTransition(transition).setOrdering(1);
            } else if (transition2 != null) {
                transition = transition2;
            } else if (transition == null) {
                transition = null;
            }
            if (transition3 == null) {
                return transition;
            }
            transitionSet = new TransitionSet();
            if (transition != null) {
                transitionSet.addTransition(transition);
            }
        }
        transitionSet.addTransition(transition3);
        return transitionSet;
    }

    /* renamed from: s */
    public static void m2934s(Object obj, ArrayList<View> arrayList) {
        List<View> targets;
        Transition transition = (Transition) obj;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            for (int i = 0; i < transitionCount; i++) {
                m2934s(transitionSet.getTransitionAt(i), arrayList);
            }
            return;
        }
        if (m2931p(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            transition.removeTarget(arrayList.get(size));
        }
    }

    /* renamed from: t */
    public static void m2935t(Object obj, View view) {
        ((Transition) obj).setEpicenterCallback(new a(m2929n(view)));
    }

    /* renamed from: u */
    public static void m2936u(Transition transition, e eVar) {
        if (transition != null) {
            transition.setEpicenterCallback(new c(eVar));
        }
    }

    /* renamed from: v */
    public static void m2937v(Object obj, View view, Map<String, View> map, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        arrayList.clear();
        arrayList.addAll(map.values());
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m2921f(targets, arrayList.get(i));
        }
        arrayList.add(view);
        m2918c(transitionSet, arrayList);
    }

    /* renamed from: w */
    public static Object m2938w(Object obj) {
        Transition transition;
        if (obj == null || (transition = (Transition) obj) == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(transition);
        return transitionSet;
    }
}

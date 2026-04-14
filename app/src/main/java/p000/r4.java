package p000;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class r4 implements Comparator<Runnable> {
    /* renamed from: a */
    public static int m2842a(Runnable runnable) {
        if (runnable == null) {
            return Integer.MAX_VALUE;
        }
        if (runnable instanceof s4) {
            y5 y5Var = (y5) ((s4) runnable).m2976a();
            if (y5Var != null) {
                return y5Var.f3649c;
            }
            return Integer.MAX_VALUE;
        }
        if (runnable instanceof y5) {
            return ((y5) runnable).f3649c;
        }
        v4.m3280c(6, "PriorityComparator", "Unknown runnable class: " + runnable.getClass().getName());
        return Integer.MAX_VALUE;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Runnable runnable, Runnable runnable2) {
        int m2842a = m2842a(runnable);
        int m2842a2 = m2842a(runnable2);
        if (m2842a < m2842a2) {
            return -1;
        }
        return m2842a > m2842a2 ? 1 : 0;
    }
}

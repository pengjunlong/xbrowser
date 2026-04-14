package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class dc {

    /* renamed from: e */
    public static dc f966e;

    /* renamed from: c */
    public ArrayList<bc<?>> f969c;

    /* renamed from: a */
    public Context f967a = null;

    /* renamed from: b */
    public ArrayList<bc<?>> f968b = null;

    /* renamed from: d */
    public vb f970d = null;

    /* renamed from: e */
    public static dc m953e() {
        if (f966e == null) {
            f966e = new dc();
        }
        return f966e;
    }

    /* renamed from: a */
    public void m954a(bc<?> bcVar, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        if (bcVar != null) {
            this.f970d.mo57a(bcVar.mo310c(), z, ccVar, hashMap);
        }
    }

    /* renamed from: b */
    public void m955b(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        m954a(m957d(str), z, ccVar, hashMap);
    }

    /* renamed from: c */
    public bc<?> m956c(String str) {
        bc<?> bcVar = null;
        try {
            Iterator<bc<?>> it = this.f968b.iterator();
            while (it.hasNext()) {
                bc<?> next = it.next();
                if (next.mo311d().equals(str)) {
                    bc<?> bcVar2 = (bc) next.getClass().newInstance();
                    try {
                        bcVar2.mo315h(this.f967a);
                        bcVar = bcVar2;
                    } catch (Exception e) {
                        e = e;
                        bcVar = bcVar2;
                        e.printStackTrace();
                        return bcVar;
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return bcVar;
    }

    /* renamed from: d */
    public synchronized bc<?> m957d(String str) {
        try {
            Iterator<bc<?>> it = this.f969c.iterator();
            while (it.hasNext()) {
                bc<?> next = it.next();
                if (next.mo309b().equals(str)) {
                    return next;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: f */
    public void m958f(Context context) {
        this.f968b = new ArrayList<>();
        this.f969c = new ArrayList<>();
        this.f970d = new wb(context);
        this.f967a = context;
    }

    /* renamed from: g */
    public void m959g(String str) {
        m960h(str, null);
    }

    /* renamed from: h */
    public void m960h(String str, cc ccVar) {
        m955b(str, false, ccVar, null);
    }

    /* renamed from: i */
    public void m961i(String str, cc ccVar, HashMap<String, Object> hashMap) {
        m955b(str, false, ccVar, hashMap);
    }

    /* renamed from: j */
    public bc<?> m962j(String str) {
        try {
            Iterator<bc<?>> it = this.f969c.iterator();
            while (it.hasNext()) {
                bc<?> next = it.next();
                if (next.mo310c().equals(str)) {
                    return next;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: k */
    public void m963k(bc<?> bcVar) {
        bc<?> m957d = m957d(bcVar.mo309b());
        if (m957d != null) {
            m957d.mo308a(bcVar.mo310c());
        } else {
            this.f969c.add(bcVar);
        }
    }

    /* renamed from: l */
    public void m964l(bc<?> bcVar) {
        this.f968b.add(bcVar);
    }
}

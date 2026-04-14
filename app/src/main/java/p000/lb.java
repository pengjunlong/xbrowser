package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import com.mmbox.xbrowser.controllers.HomeBrowserController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.StringTokenizer;
import p000.mb;

/* loaded from: classes.dex */
public abstract class lb<T extends mb> {

    /* renamed from: c */
    public FrameLayout f2097c;

    /* renamed from: d */
    public Context f2098d;

    /* renamed from: a */
    public ArrayList<lb<T>.C0440b> f2095a = new ArrayList<>(3);

    /* renamed from: b */
    public int f2096b = -1;

    /* renamed from: e */
    public boolean f2099e = true;

    /* renamed from: f */
    public InterfaceC0439a f2100f = null;

    /* renamed from: lb$a */
    public interface InterfaceC0439a {
        /* renamed from: a */
        void mo667a(mb mbVar);

        /* renamed from: b */
        void mo668b();

        /* renamed from: c */
        void mo669c(mb mbVar);

        /* renamed from: d */
        void mo670d();
    }

    /* renamed from: lb$b */
    public class C0440b {

        /* renamed from: a */
        public String f2101a;

        /* renamed from: b */
        public String f2102b = "";

        /* renamed from: c */
        public int f2103c = -1;

        /* renamed from: d */
        public ArrayList<T> f2104d = new ArrayList<>();

        public C0440b() {
            this.f2101a = null;
            this.f2101a = System.currentTimeMillis() + "";
        }

        /* renamed from: b */
        public void m2087b(T t) {
            m2089d(t, true);
        }

        /* renamed from: c */
        public void m2088c(T t, boolean z) {
            if (z) {
                m2093h();
            }
            m2087b(t);
        }

        /* renamed from: d */
        public void m2089d(T t, boolean z) {
            int indexOf = this.f2104d.indexOf(t);
            int i = this.f2103c;
            T t2 = (i < 0 || i >= this.f2104d.size()) ? null : this.f2104d.get(this.f2103c);
            if (indexOf < 0) {
                m2092g(this.f2103c + 1);
                int size = this.f2104d.size();
                int i2 = this.f2103c;
                if (i2 != size) {
                    for (int i3 = size - 1; i3 >= i2; i3--) {
                        T remove = this.f2104d.remove(i3);
                        if (lb.this.f2100f != null) {
                            lb.this.f2100f.mo667a(remove);
                        }
                        remove.mo823u();
                    }
                }
                this.f2104d.add(t);
            } else {
                T t3 = this.f2104d.get(this.f2103c);
                if (t3 != null) {
                    t3.mo815j();
                }
                m2092g(indexOf);
            }
            if (z) {
                if (t2 != null) {
                    t2.mo815j();
                }
                lb.this.m2063M(t);
            }
        }

        /* renamed from: e */
        public boolean m2090e() {
            int i = this.f2103c;
            if (i < 0) {
                return false;
            }
            return this.f2104d.get(i).mo812f() || this.f2103c < this.f2104d.size() - 1;
        }

        /* renamed from: f */
        public boolean m2091f() {
            int i = this.f2103c;
            if (i < 0) {
                return false;
            }
            return this.f2104d.get(i).mo820r() || this.f2103c > 0;
        }

        /* renamed from: g */
        public final void m2092g(int i) {
            this.f2103c = i;
        }

        /* renamed from: h */
        public void m2093h() {
            for (int i = 0; i < this.f2104d.size(); i++) {
                T t = this.f2104d.get(i);
                lb.this.f2097c.removeView(t.mo840d());
                if (lb.this.f2100f != null) {
                    lb.this.f2100f.mo667a(t);
                }
                t.mo823u();
            }
            this.f2104d.clear();
            this.f2103c = -1;
        }

        /* renamed from: i */
        public T m2094i(int i) {
            return this.f2104d.get(i);
        }

        /* renamed from: j */
        public T m2095j() {
            int i = this.f2103c;
            if (i < 0 || i >= this.f2104d.size()) {
                return null;
            }
            return this.f2104d.get(this.f2103c);
        }

        /* renamed from: k */
        public ArrayList<T> m2096k() {
            ArrayList<T> arrayList = new ArrayList<>();
            if (this.f2103c < 0) {
                return arrayList;
            }
            for (int i = 0; i < this.f2104d.size(); i++) {
                arrayList.add(this.f2104d.get(i));
            }
            return arrayList;
        }

        /* renamed from: l */
        public ArrayList<T> m2097l() {
            return this.f2104d;
        }

        /* renamed from: m */
        public int m2098m() {
            return this.f2103c;
        }

        /* renamed from: n */
        public String m2099n() {
            String str = this.f2101a;
            if (str != null) {
                return str;
            }
            throw new IllegalStateException("stack id not be set yet");
        }

        /* renamed from: o */
        public void m2100o() {
            T t = this.f2104d.get(this.f2103c);
            if (t.mo820r()) {
                t.mo799B();
            } else if (m2091f()) {
                m2092g(this.f2103c - 1);
                T t2 = this.f2104d.get(this.f2103c);
                if (t != null) {
                    t.mo815j();
                }
                lb.this.m2063M(t2);
            }
            if (lb.this.f2100f != null) {
                lb.this.f2100f.mo668b();
            }
        }

        /* renamed from: p */
        public void m2101p() {
            T t = this.f2104d.get(this.f2103c);
            if (t.mo812f()) {
                t.mo824w();
            } else if (m2090e()) {
                m2092g(this.f2103c + 1);
                T t2 = this.f2104d.get(this.f2103c);
                if (t != null) {
                    t.mo815j();
                }
                lb.this.m2063M(t2);
            }
            if (lb.this.f2100f != null) {
                lb.this.f2100f.mo670d();
            }
        }

        /* renamed from: q */
        public boolean m2102q(T t) {
            return this.f2104d.indexOf(t) >= 0;
        }

        /* renamed from: r */
        public boolean m2103r(String str, SharedPreferences sharedPreferences) {
            try {
                try {
                    int i = sharedPreferences.getInt(str + ".size", 0);
                    this.f2103c = sharedPreferences.getInt(str + ".index", 0);
                    String packageName = lb.this.f2098d.getPackageName();
                    for (int i2 = 0; i2 < i; i2++) {
                        String str2 = str + ".v_" + i2;
                        mb mo2071l = lb.this.mo2071l(packageName, sharedPreferences.getString(str2 + ".c" + i2, ""));
                        if (mo2071l.mo841e(str2, sharedPreferences)) {
                            this.f2104d.add(mo2071l);
                        }
                    }
                    if (this.f2104d.size() != 0) {
                        if (this.f2103c >= this.f2104d.size() - 1) {
                            this.f2103c = this.f2104d.size() - 1;
                        }
                        return true;
                    }
                    this.f2103c = -1;
                    if (-1 >= this.f2104d.size() - 1) {
                        this.f2103c = this.f2104d.size() - 1;
                    }
                    return false;
                } catch (Exception e) {
                    e.printStackTrace();
                    if (this.f2103c < this.f2104d.size() - 1) {
                        return false;
                    }
                    this.f2103c = this.f2104d.size() - 1;
                    return false;
                }
            } catch (Throwable th) {
                if (this.f2103c >= this.f2104d.size() - 1) {
                    this.f2103c = this.f2104d.size() - 1;
                }
                throw th;
            }
        }

        /* renamed from: s */
        public void m2104s(String str, SharedPreferences.Editor editor) {
            if (!lb.this.f2099e) {
                T t = this.f2104d.get(this.f2103c);
                if (t != null) {
                    editor.putInt(str + ".size", 1);
                    String str2 = str + ".v_0";
                    t.mo843p(str2, editor);
                    editor.putString(str2 + ".c0", t.getClass().getName()).apply();
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(".pkg");
                    editor.putString(sb.toString(), t.mo816k()).apply();
                    return;
                }
                return;
            }
            int size = this.f2104d.size();
            editor.putInt(str + ".size", size);
            editor.putInt(str + ".index", this.f2103c);
            for (int i = 0; i < size; i++) {
                T t2 = this.f2104d.get(i);
                String str3 = str + ".v_" + i;
                t2.mo843p(str3, editor);
                editor.putString(str3 + ".c" + i, t2.getClass().getName());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(".pkg");
                editor.putString(sb2.toString(), t2.mo816k());
            }
        }
    }

    public lb(Context context, FrameLayout frameLayout) {
        this.f2097c = null;
        this.f2098d = null;
        this.f2097c = frameLayout;
        this.f2098d = context;
        context.getDir("thumbnails", 0);
    }

    /* renamed from: A */
    public void m2051A() {
        if (m2077r() != null) {
            m2077r().m2101p();
        }
    }

    /* renamed from: B */
    public final boolean m2052B(T t) {
        lb<T>.C0440b m2077r = m2077r();
        return m2077r != null && m2077r.m2095j() == t;
    }

    /* renamed from: C */
    public final void m2053C() {
        int size = this.f2095a.size();
        int i = this.f2096b;
        if (size > i + 1) {
            m2060J(i + 1);
        } else {
            m2060J(0);
        }
    }

    /* renamed from: D */
    public final void m2054D() {
        int i = this.f2096b;
        if (i <= 0) {
            i = this.f2095a.size();
        }
        m2060J(i - 1);
    }

    /* renamed from: E */
    public void m2055E() {
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < this.f2095a.size(); i++) {
            arrayList.add(this.f2095a.get(i).m2099n());
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m2057G((String) arrayList.get(i2));
        }
    }

    /* renamed from: F */
    public final void m2056F(int i) {
        int i2;
        int i3;
        if (this.f2095a.size() > 0) {
            if (i < 0 || i >= this.f2095a.size()) {
                throw new IllegalStateException("invalid stack index[" + i + "]");
            }
            boolean z = false;
            if (this.f2095a.size() != 1) {
                int i4 = this.f2096b;
                if (i == i4) {
                    if (i == this.f2095a.size() - 1) {
                        this.f2096b = i - 1;
                    } else if (i < this.f2095a.size() - 1) {
                        lb<T>.C0440b c0440b = this.f2095a.get(i + 1);
                        lb<T>.C0440b m2077r = m2077r();
                        if (c0440b.f2102b.equals(m2077r.f2102b)) {
                            this.f2096b = i;
                        } else if (i > 0) {
                            int i5 = i - 1;
                            lb<T>.C0440b c0440b2 = this.f2095a.get(i5);
                            if (c0440b2.f2102b.equals(m2077r.f2102b) || c0440b2.m2099n().equals(m2077r.f2102b)) {
                                this.f2096b = i5;
                            }
                        }
                    }
                    if (this.f2096b < 0) {
                        this.f2096b = 0;
                    }
                    z = true;
                } else {
                    i3 = i < i4 ? i4 - 1 : -1;
                }
                this.f2095a.remove(i).m2093h();
                i2 = this.f2096b;
                if (i2 >= 0 || i2 >= this.f2095a.size() || !z) {
                    return;
                }
                m2060J(this.f2096b);
                return;
            }
            this.f2096b = i3;
            this.f2095a.remove(i).m2093h();
            i2 = this.f2096b;
            if (i2 >= 0) {
            }
        }
    }

    /* renamed from: G */
    public void m2057G(String str) {
        int m2084y = m2084y(str);
        if (m2084y >= 0) {
            m2056F(m2084y);
            return;
        }
        throw new IllegalStateException("not found stack with give stackid:" + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2058H(SharedPreferences sharedPreferences) {
        boolean z;
        int i;
        String string;
        oc.m2511I("restoreState");
        try {
            this.f2096b = -1;
            this.f2096b = sharedPreferences.getInt("current_stack_index", 0);
            string = sharedPreferences.getString("pref-tab-list", null);
        } catch (Exception e) {
            Log.i("save-state", this.f2096b + ">>>>restore failed" + e.toString());
            e.printStackTrace();
            this.f2095a.clear();
            this.f2096b = -1;
        }
        if (!TextUtils.isEmpty(string)) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            while (stringTokenizer.hasMoreTokens()) {
                lb<T>.C0440b c0440b = new C0440b();
                String nextToken = stringTokenizer.nextToken();
                c0440b.f2101a = nextToken;
                if (c0440b.m2103r(nextToken, sharedPreferences)) {
                    this.f2095a.add(c0440b);
                } else {
                    Log.i("save-state", ">>>>restore tab failed:" + c0440b.f2101a);
                }
            }
            z = true;
            oc.m2509G();
            i = this.f2096b;
            if (i >= 0 || i >= this.f2095a.size()) {
                Log.i("save-state", this.f2096b + "invalid index ");
                if (this.f2095a.size() <= 0) {
                    this.f2096b = 0;
                } else {
                    z = false;
                }
            }
            if (z) {
                try {
                    m2060J(this.f2096b);
                } catch (Exception e2) {
                    Log.i("save-state", this.f2096b + "####restore failed" + e2.toString());
                    return false;
                }
            }
            return z;
        }
        z = false;
        oc.m2509G();
        i = this.f2096b;
        if (i >= 0) {
        }
        Log.i("save-state", this.f2096b + "invalid index ");
        if (this.f2095a.size() <= 0) {
        }
        if (z) {
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [mb] */
    /* renamed from: I */
    public void m2059I(SharedPreferences sharedPreferences) {
        oc.m2511I("saveState");
        int size = this.f2095a.size();
        int m2078s = m2078s();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (m2078s < 0 || m2078s >= size) {
            m2078s = 0;
        }
        edit.putInt("current_stack_index", m2078s).apply();
        edit.putInt("num_tabs", size).apply();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            lb<T>.C0440b c0440b = this.f2095a.get(i);
            stringBuffer.append(i == 0 ? c0440b.f2101a : "," + c0440b.f2101a);
            c0440b.m2104s(c0440b.f2101a, edit);
        }
        edit.putString("pref-tab-list", stringBuffer.toString());
        int i2 = this.f2096b;
        if (i2 >= 0 && i2 < this.f2095a.size()) {
            edit.putString("last-active-tab-url", this.f2095a.get(this.f2096b).m2095j().mo810b());
        }
        edit.commit();
        Log.i("save-state", ">>>>>>>>> saveState finished>>>>>>");
        oc.m2509G();
    }

    /* renamed from: J */
    public final void m2060J(int i) {
        if (i >= 0 && i <= this.f2095a.size() - 1) {
            m2061K(this.f2095a.get(i));
            return;
        }
        throw new IllegalStateException("specify stack id not exist [" + i + "]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [mb] */
    /* renamed from: K */
    public final void m2061K(lb<T>.C0440b c0440b) {
        int indexOf = this.f2095a.indexOf(c0440b);
        ?? m2095j = c0440b.m2095j();
        if (m2095j == 0) {
            return;
        }
        if (m2095j != 0) {
            m2095j.mo815j();
        }
        this.f2096b = indexOf;
        m2063M(m2095j);
    }

    /* renamed from: L */
    public void m2062L(String str) {
        Iterator<lb<T>.C0440b> it = this.f2095a.iterator();
        while (it.hasNext()) {
            lb<T>.C0440b next = it.next();
            if (next.m2099n().equals(str)) {
                m2061K(next);
                return;
            }
        }
    }

    /* renamed from: M */
    public final void m2063M(T t) {
        this.f2097c.removeAllViews();
        this.f2097c.addView(t.mo840d());
        t.mo818n();
        Log.i("ContentViewManager", ">>>>>>>>add view to continer " + t.mo840d());
        InterfaceC0439a interfaceC0439a = this.f2100f;
        if (interfaceC0439a != null) {
            interfaceC0439a.mo669c(t);
        }
    }

    /* renamed from: N */
    public void m2064N(InterfaceC0439a interfaceC0439a) {
        this.f2100f = interfaceC0439a;
    }

    /* renamed from: f */
    public final void m2065f(T t) {
        m2067h(t, false);
    }

    /* renamed from: g */
    public final void m2066g(T t, int i) {
        lb<T>.C0440b c0440b = this.f2095a.get(i);
        if (c0440b != null) {
            c0440b.m2088c(t, false);
            return;
        }
        Log.w("ContentViewManager", "not found tab group with groud id:" + i);
    }

    /* renamed from: h */
    public final void m2067h(T t, boolean z) {
        lb<T>.C0440b m2077r = m2077r();
        if (m2077r != null) {
            m2077r.m2088c(t, z);
        } else {
            m2072m(t, true);
            this.f2096b = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m2068i(int i) {
        C0440b m2077r = m2077r();
        mb m2095j = m2077r.m2095j();
        if (m2095j != null) {
            m2095j.mo815j();
        }
        mb m2094i = m2077r.m2094i(i);
        if (m2094i != null) {
            m2077r.m2092g(i);
            m2063M(m2094i);
        }
    }

    /* renamed from: j */
    public boolean m2069j() {
        if (m2077r() != null) {
            return m2077r().m2091f();
        }
        return false;
    }

    /* renamed from: k */
    public boolean m2070k() {
        if (m2077r() != null) {
            return m2077r().m2090e();
        }
        return false;
    }

    /* renamed from: l */
    public abstract T mo2071l(String str, String str2);

    /* renamed from: m */
    public final lb<T>.C0440b m2072m(T t, boolean z) {
        int i;
        return m2073n(t, z, (!(t instanceof HomeBrowserController) && (i = this.f2096b) >= 0 && i < this.f2095a.size()) ? this.f2096b + 1 : this.f2095a.size());
    }

    /* renamed from: n */
    public final lb<T>.C0440b m2073n(T t, boolean z, int i) {
        lb<T>.C0440b c0440b = new C0440b();
        lb<T>.C0440b m2077r = m2077r();
        if (m2077r != null) {
            c0440b.f2102b = t instanceof HomeBrowserController ? "root" : m2077r.f2101a;
        }
        if (i < 0) {
            i = 0;
        }
        if (i > this.f2095a.size()) {
            i = this.f2095a.size();
        }
        this.f2095a.add(i, c0440b);
        if (z) {
            this.f2096b = i;
            m2065f(t);
        } else {
            c0440b.m2089d(t, false);
        }
        return c0440b;
    }

    /* renamed from: o */
    public void m2074o() {
        for (int i = 0; i < this.f2095a.size(); i++) {
            this.f2095a.get(i).m2093h();
        }
        this.f2095a.clear();
    }

    /* renamed from: p */
    public final T m2075p() {
        if (this.f2095a.size() <= 0) {
            return null;
        }
        int i = this.f2096b;
        if (i < 0 || i >= this.f2095a.size()) {
            this.f2096b = 0;
        }
        return (T) this.f2095a.get(this.f2096b).m2095j();
    }

    /* renamed from: q */
    public T m2076q(int i) {
        if (i >= 0 && i < this.f2095a.size()) {
            return (T) this.f2095a.get(i).m2095j();
        }
        throw new IllegalStateException("invalid stack index[" + i + "]");
    }

    /* renamed from: r */
    public lb<T>.C0440b m2077r() {
        if (this.f2096b == -1 || this.f2095a.size() == 0) {
            return null;
        }
        return this.f2095a.get(this.f2096b);
    }

    /* renamed from: s */
    public final int m2078s() {
        return this.f2096b;
    }

    /* renamed from: t */
    public ArrayList<T> m2079t(int i) {
        if (i < 0 || i >= this.f2095a.size()) {
            return null;
        }
        return (ArrayList<T>) this.f2095a.get(i).m2097l();
    }

    /* renamed from: u */
    public final int m2080u() {
        return this.f2095a.size();
    }

    /* renamed from: v */
    public int m2081v(String str) {
        int i = -1;
        for (int i2 = 0; i2 < this.f2095a.size(); i2++) {
            if (this.f2095a.get(i2).m2099n().equals(str)) {
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: w */
    public final String m2082w(int i) {
        if (i >= 0 && i < this.f2095a.size()) {
            return this.f2095a.get(i).m2099n();
        }
        throw new IllegalStateException("invalid stack index[" + i + "]");
    }

    /* renamed from: x */
    public int m2083x(T t) {
        for (int i = 0; i < this.f2095a.size(); i++) {
            if (this.f2095a.get(i).m2102q(t)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: y */
    public final int m2084y(String str) {
        for (int i = 0; i < this.f2095a.size(); i++) {
            if (this.f2095a.get(i).m2099n().equals(str)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: z */
    public void m2085z() {
        if (m2077r() != null) {
            m2077r().m2100o();
        }
    }
}

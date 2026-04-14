package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.widget.FlowLayout;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.searchbox.SuggestionInputView;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class wh extends BaseAdapter implements Filterable, View.OnClickListener, cc {

    /* renamed from: b */
    public Context f3369b;

    /* renamed from: c */
    public InterfaceC0682j f3370c;

    /* renamed from: f */
    public int f3373f;

    /* renamed from: g */
    public int f3374g;

    /* renamed from: a */
    public Filter f3368a = new C0680h();

    /* renamed from: d */
    public C0683k f3371d = new C0683k(this);

    /* renamed from: e */
    public CharSequence f3372e = null;

    /* renamed from: h */
    public ArrayList<bc<?>> f3375h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<bc<?>> f3376i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<C0681i> f3377j = new ArrayList<>();

    /* renamed from: k */
    public Handler f3378k = new Handler();

    /* renamed from: l */
    public Runnable f3379l = new RunnableC0673a();

    /* renamed from: m */
    public CharSequence f3380m = "";

    /* renamed from: wh$a */
    public class RunnableC0673a implements Runnable {
        public RunnableC0673a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bc<?> m3444n;
            bc<?> m3444n2;
            bc<?> m3444n3;
            bc<?> m3445o;
            if (wh.this.f3380m != null && wh.this.f3380m.equals("")) {
                if ((BrowserActivity.M0().m653M() && rd.m2851M().f2803D && rd.m2851M().f2804E) || (m3445o = wh.this.m3445o("browser.sug.local")) == null) {
                    return;
                }
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put("action", "last_visit");
                dc.m953e().m954a(m3445o, false, wh.this, hashMap);
                return;
            }
            Log.i("suggestion-view", ">>>>>> do load constraint suggest " + ((Object) wh.this.f3380m));
            HashMap<String, Object> hashMap2 = new HashMap<>();
            hashMap2.put("action", "query_match");
            hashMap2.put("keyword", wh.this.f3380m);
            if (!BrowserActivity.M0().m653M() && ((!rd.m2851M().f2803D || !rd.m2851M().f2804E) && (m3444n3 = wh.this.m3444n("browser.sug.local")) != null)) {
                dc.m953e().m954a(m3444n3, false, wh.this, hashMap2);
            }
            if (!rd.m2851M().v0 && (m3444n2 = wh.this.m3444n(ge.m1328e().m1335h())) != null) {
                hashMap2.put("wd", wh.this.f3380m);
                dc.m953e().m954a(m3444n2, false, wh.this, hashMap2);
            }
            if (!rd.m2851M().w0 || (m3444n = wh.this.m3444n("browser.trans")) == null) {
                return;
            }
            dc.m953e().m954a(m3444n, false, wh.this, hashMap2);
        }
    }

    /* renamed from: wh$b */
    public class C0674b implements Comparator<C0681i> {
        public C0674b(wh whVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0681i c0681i, C0681i c0681i2) {
            return c0681i2.f3396d - c0681i.f3396d;
        }
    }

    /* renamed from: wh$c */
    public class RunnableC0675c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ bc f3382a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f3383b;

        public RunnableC0675c(bc bcVar, ArrayList arrayList) {
            this.f3382a = bcVar;
            this.f3383b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0681i c0681i;
            C0681i c0681i2;
            Log.i("mysuggest", "receive data source: >>>>>>" + this.f3382a.mo309b() + "total:" + this.f3383b.size());
            ArrayList arrayList = new ArrayList();
            C0683k c0683k = new C0683k(wh.this);
            if (TextUtils.isEmpty(wh.this.f3380m)) {
                wh.this.m3440K(arrayList);
                wh.this.m3452v(arrayList);
                wh.this.m3442M(arrayList);
                wh.this.m3434B(arrayList);
            } else {
                wh.this.m3439J(arrayList);
                wh.this.m3452v(arrayList);
                wh.this.m3442M(arrayList);
                wh.this.m3434B(arrayList);
                if (arrayList.size() <= 0 || rd.m2851M().u0) {
                    Log.i("mysuggest", ">>> empty mix suggest array");
                } else {
                    String str = null;
                    if (((C0681i) arrayList.get(0)).f3395c != 10) {
                        C0681i c0681i3 = (C0681i) arrayList.get(0);
                        if (c0681i3.f3395c == 6 && arrayList.size() > 1) {
                            c0681i3 = (C0681i) arrayList.get(1);
                        }
                        c0681i = c0681i3;
                    } else if (arrayList.size() > 1) {
                        c0681i = (C0681i) arrayList.get(1);
                        if (c0681i.f3395c == 6 && arrayList.size() > 2) {
                            c0681i = (C0681i) arrayList.get(2);
                        }
                    } else {
                        c0681i2 = null;
                        if (str != null && c0681i2 != null && c0681i2.f3395c != 6) {
                            wh.this.f3370c.mo890b(str);
                        }
                    }
                    C0681i c0681i4 = c0681i;
                    str = wh.this.m3435C(wh.m3420F(c0681i));
                    c0681i2 = c0681i4;
                    if (str != null) {
                        wh.this.f3370c.mo890b(str);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0683k.m3458a((C0681i) it.next());
            }
            Log.i("mysuggest", "final size is:" + c0683k.m3460c());
            if (c0683k.m3460c() > 0) {
                wh whVar = wh.this;
                whVar.f3371d = c0683k;
                whVar.f3370c.mo891c(wh.this.f3371d);
                wh.this.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: wh$d */
    public class ViewOnClickListenerC0676d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f3385a;

        public ViewOnClickListenerC0676d(int i) {
            this.f3385a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            uh.s0().m3225Z();
            wh.this.f3371d.m3461d(this.f3385a);
            wh.this.notifyDataSetChanged();
        }
    }

    /* renamed from: wh$e */
    public class ViewOnClickListenerC0677e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C0681i f3387a;

        public ViewOnClickListenerC0677e(C0681i c0681i) {
            this.f3387a = c0681i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0681i c0681i = this.f3387a;
            if (c0681i.f3395c == 3) {
                c0681i.f3394b = ge.m1328e().m1336i();
                wh.this.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: wh$f */
    public class ViewOnClickListenerC0678f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f3389a;

        public ViewOnClickListenerC0678f(TextView textView) {
            this.f3389a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            oc.m2530g(wh.this.f3369b, this.f3389a.getText().toString());
            Toast.makeText(wh.this.f3369b, R.string.toast_copy_to_clip_board, 0).show();
        }
    }

    /* renamed from: wh$g */
    public class ViewOnClickListenerC0679g implements View.OnClickListener {
        public ViewOnClickListenerC0679g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserActivity.M0().e1();
            if (wh.this.f3370c == null || !(wh.this.f3370c instanceof SuggestionInputView)) {
                return;
            }
            ((SuggestionInputView) wh.this.f3370c).dismissDropDown();
        }
    }

    /* renamed from: wh$h */
    public class C0680h extends Filter {
        public C0680h() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            if (charSequence == null || charSequence.length() > 50) {
                wh.this.m3437H();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.count = 100;
                filterResults.values = wh.this.f3371d;
                return filterResults;
            }
            Filter.FilterResults filterResults2 = new Filter.FilterResults();
            wh.this.f3380m = charSequence.toString().trim();
            if (wh.this.f3380m != null) {
                String charSequence2 = wh.this.f3380m.toString();
                if (charSequence2.indexOf("http") >= 0 || charSequence2.indexOf("x:") >= 0) {
                    return filterResults2;
                }
            }
            wh.this.f3378k.removeCallbacksAndMessages(null);
            wh whVar = wh.this;
            whVar.f3378k.postDelayed(whVar.f3379l, 200L);
            filterResults2.count = 100;
            filterResults2.values = wh.this.f3371d;
            return filterResults2;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        }
    }

    /* renamed from: wh$i */
    public class C0681i {

        /* renamed from: c */
        public int f3395c;

        /* renamed from: a */
        public String f3393a = null;

        /* renamed from: b */
        public Object f3394b = null;

        /* renamed from: d */
        public int f3396d = 0;

        /* renamed from: e */
        public Object f3397e = null;

        public C0681i(wh whVar) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0681i.class != obj.getClass()) {
                return false;
            }
            return this.f3394b.equals(((C0681i) obj).f3394b);
        }

        public String toString() {
            return "";
        }
    }

    /* renamed from: wh$j */
    public interface InterfaceC0682j {
        /* renamed from: a */
        void mo889a(String str, int i);

        /* renamed from: b */
        void mo890b(String str);

        /* renamed from: c */
        void mo891c(C0683k c0683k);
    }

    /* renamed from: wh$k */
    public class C0683k {

        /* renamed from: a */
        public ArrayList<C0681i> f3398a = new ArrayList<>(24);

        public C0683k(wh whVar) {
        }

        /* renamed from: a */
        public void m3458a(C0681i c0681i) {
            this.f3398a.add(c0681i);
        }

        /* renamed from: b */
        public void m3459b() {
            this.f3398a.clear();
        }

        /* renamed from: c */
        public int m3460c() {
            return this.f3398a.size();
        }

        /* renamed from: d */
        public void m3461d(int i) {
            this.f3398a.remove(i);
        }
    }

    public wh(Context context, InterfaceC0682j interfaceC0682j) {
        this.f3369b = null;
        this.f3370c = null;
        this.f3373f = 0;
        this.f3374g = 0;
        this.f3369b = context;
        this.f3370c = interfaceC0682j;
        m3441L();
        this.f3373f = (int) this.f3369b.getResources().getDimension(R.dimen.hotword_v_margin);
        this.f3374g = (int) this.f3369b.getResources().getDimension(R.dimen.hotword_h_margin);
        m3438I();
    }

    /* renamed from: E */
    public static Drawable m3419E(C0681i c0681i) {
        if (c0681i.f3395c == 4) {
            return ((gh) c0681i.f3394b).f1534c;
        }
        return null;
    }

    /* renamed from: F */
    public static String m3420F(C0681i c0681i) {
        Log.i("suggest", "data source :" + c0681i.f3395c + "data.getTitle" + c0681i.f3393a);
        Object obj = c0681i.f3394b;
        if (obj != null) {
            if (c0681i.f3395c == 4) {
                return "app://" + ((gh) obj).f1532a;
            }
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return "";
    }

    /* renamed from: G */
    public static String m3421G(C0681i c0681i) {
        String str;
        StringBuilder sb;
        int i = c0681i.f3395c;
        if (i != 4) {
            Object obj = c0681i.f3394b;
            if (i == 1) {
                if (obj instanceof String) {
                    str = (String) obj;
                    if (str.startsWith("http")) {
                        return str;
                    }
                    sb = new StringBuilder();
                    sb.append("x:bookmark?path=");
                }
            } else {
                if (obj instanceof String) {
                    return (String) obj;
                }
                if (obj instanceof CharSequence) {
                    return obj.toString();
                }
            }
            return null;
        }
        gh ghVar = (gh) c0681i.f3394b;
        sb = new StringBuilder();
        sb.append("app://");
        sb.append(ghVar.f1532a);
        sb.append("/");
        str = ghVar.f1533b;
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: A */
    public final C0681i m3433A(String str, String str2, String str3) {
        C0681i c0681i = new C0681i(this);
        c0681i.f3395c = 5;
        c0681i.f3394b = str2;
        c0681i.f3393a = str;
        c0681i.f3397e = str3;
        return c0681i;
    }

    /* renamed from: B */
    public final void m3434B(ArrayList<C0681i> arrayList) {
        Log.i("debug", "================== suggest data [" + arrayList.size() + "]====================\n");
        Iterator<C0681i> it = arrayList.iterator();
        while (it.hasNext()) {
            Log.i("debug", it.next().toString());
        }
    }

    /* renamed from: C */
    public String m3435C(String str) {
        CharSequence charSequence = this.f3380m;
        if (charSequence == null) {
            return null;
        }
        String lowerCase = charSequence.toString().toLowerCase();
        Log.i("match-data", "data:" + str);
        if (str.indexOf("://") <= 0) {
            return str;
        }
        String host = Uri.parse(str).getHost();
        if (host != null) {
            if (host.startsWith(lowerCase)) {
                return host;
            }
            if (host.startsWith("www.")) {
                String substring = host.substring(4);
                if (substring.startsWith(lowerCase)) {
                    return substring;
                }
            } else if (host.startsWith("3g.")) {
                String substring2 = host.substring(3);
                if (substring2.startsWith(lowerCase)) {
                    return substring2;
                }
            } else if (host.startsWith("m.")) {
                String substring3 = host.substring(2);
                if (substring3.startsWith(lowerCase)) {
                    return substring3;
                }
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C0681i getItem(int i) {
        C0683k c0683k = this.f3371d;
        if (c0683k == null) {
            return null;
        }
        return c0683k.f3398a.get(i);
    }

    /* renamed from: H */
    public void m3437H() {
        this.f3371d.m3459b();
        ArrayList arrayList = new ArrayList();
        m3440K(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = ((C0681i) arrayList.get(i)).f3395c;
            if (i2 == 7 || i2 == 3 || i2 == 11 || i2 == 9) {
                this.f3371d.m3458a((C0681i) arrayList.get(i));
            }
        }
    }

    /* renamed from: I */
    public final void m3438I() {
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_setting), "x:settings", "setting"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_history), "x:history", "his"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_bookmark), "x:bm", "bookmark,bm"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_set_custom), "x:custom", "custom"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_gs_setting), "x:gs", "gs,gesture,setting"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_set_general), "x:gens", "gen,general,setting"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_set_security_and_privacy), "x:sp", "sp,privacy,security"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_setting_adb), "x:adb", "adblock,adb"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_rule_files), "x:rf", "rf,rule,adb"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_custom_rule), "x:block-rule", "custom,rule"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_adv_setting), "x:as", "adv,as,setting"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_set_user_center), "x:me", "me,user center"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_myscript), "x:sc", "us,user script"));
        this.f3377j.add(m3433A(this.f3369b.getString(R.string.web_str_title_download), "x:dl", "dl,download"));
    }

    /* renamed from: J */
    public final void m3439J(List<C0681i> list) {
        ArrayList<?> mo313f;
        String lowerCase = this.f3380m.toString().toLowerCase();
        int m2080u = BrowserActivity.M0().l0().m2080u();
        int i = 0;
        while (true) {
            int i2 = 8;
            if (i >= m2080u) {
                break;
            }
            String m2082w = BrowserActivity.M0().l0().m2082w(i);
            ld m2076q = BrowserActivity.M0().l0().m2076q(i);
            String mo809a = m2076q.mo809a();
            String mo810b = m2076q.mo810b();
            if (mo810b.startsWith("http://")) {
                i2 = 7;
            } else if (!mo810b.startsWith("https://")) {
                i2 = 0;
            }
            if (mo809a.indexOf(lowerCase) >= 0 || mo810b.indexOf(lowerCase) >= i2) {
                C0681i c0681i = new C0681i(this);
                c0681i.f3393a = mo809a;
                c0681i.f3394b = mo810b;
                c0681i.f3395c = 12;
                c0681i.f3397e = m2082w;
                list.add(c0681i);
            }
            i++;
        }
        for (int i3 = 0; i3 < this.f3375h.size(); i3++) {
            String mo309b = this.f3375h.get(i3).mo309b();
            Log.i("debug", ">>> parpare data source:" + mo309b + "[" + i3 + "]");
            if (mo309b.equals("browser.sug.local") && !BrowserActivity.M0().m653M() && (!rd.m2851M().f2803D || !rd.m2851M().f2804E)) {
                ArrayList<?> mo313f2 = this.f3375h.get(i3).mo313f();
                if (mo313f2 != null) {
                    Iterator<?> it = mo313f2.iterator();
                    while (it.hasNext()) {
                        qh qhVar = (qh) it.next();
                        C0681i c0681i2 = new C0681i(this);
                        c0681i2.f3393a = qhVar.f2751a;
                        c0681i2.f3394b = qhVar.f2752b;
                        c0681i2.f3395c = qhVar.f2755e;
                        if (!list.contains(c0681i2)) {
                            list.add(c0681i2);
                        }
                        if (list.size() >= 15) {
                            break;
                        }
                    }
                } else {
                    Log.w("suggestion-view", ">>>>>> data source [" + mo309b + "] is null ");
                }
            } else if (mo309b.equals("browser.sug.topsite")) {
                ArrayList<?> mo313f3 = this.f3375h.get(i3).mo313f();
                if (mo313f3 != null) {
                    Iterator<?> it2 = mo313f3.iterator();
                    while (it2.hasNext()) {
                        rh rhVar = (rh) it2.next();
                        String m2907b = rhVar.m2907b();
                        int i4 = m2907b.startsWith("http://") ? 7 : m2907b.startsWith("https://") ? 8 : 0;
                        if (rhVar.m2906a().indexOf(lowerCase) >= 0 || rhVar.m2907b().indexOf(lowerCase) >= i4) {
                            C0681i c0681i3 = new C0681i(this);
                            c0681i3.f3393a = rhVar.m2906a();
                            c0681i3.f3394b = rhVar.m2907b();
                            c0681i3.f3395c = 2;
                            list.add(c0681i3);
                        }
                        if (list.size() >= 15) {
                            break;
                        }
                    }
                }
            } else if (mo309b.equals(ge.m1328e().m1335h())) {
                ArrayList<?> mo313f4 = this.f3375h.get(i3).mo313f();
                if (rd.m2851M().v0 && mo313f4 != null) {
                    mo313f4.clear();
                }
                if (mo313f4 != null && mo313f4.size() > 0) {
                    list.add(m3456z(mo313f4, 10));
                }
            } else if (mo309b.equals("browser.trans") && rd.m2851M().w0 && (mo313f = this.f3375h.get(i3).mo313f()) != null && mo313f.size() > 0) {
                sh shVar = (sh) mo313f.get(0);
                C0681i c0681i4 = new C0681i(this);
                c0681i4.f3393a = shVar.f2972a;
                c0681i4.f3394b = shVar.f2973b;
                c0681i4.f3395c = 6;
                list.add(c0681i4);
            }
        }
        for (int i5 = 0; i5 < this.f3377j.size(); i5++) {
            C0681i c0681i5 = this.f3377j.get(i5);
            String str = (String) c0681i5.f3397e;
            String str2 = (String) c0681i5.f3394b;
            if (c0681i5.f3393a.indexOf(lowerCase) >= 0 || str2.indexOf(lowerCase) >= 0 || str.indexOf(lowerCase) >= 0) {
                list.add(c0681i5);
            }
        }
    }

    /* renamed from: K */
    public final void m3440K(List<C0681i> list) {
        ArrayList<?> mo313f;
        ArrayList<nh> m1334g;
        if (BrowserActivity.M0().o0().startsWith("http")) {
            list.add(m3455y());
        }
        if (!rd.m2851M().f2801B && (m1334g = ge.m1328e().m1334g()) != null && m1334g.size() > 0) {
            list.add(m3456z(m1334g, 9));
        }
        ArrayList<nh> m1336i = ge.m1328e().m1336i();
        if (m1336i != null && m1336i.size() > 0) {
            list.add(m3456z(m1336i, 3));
        }
        if (!rd.m2851M().f2802C && !TextUtils.isEmpty(this.f3372e)) {
            list.add(m3454x());
        }
        for (int i = 0; i < this.f3376i.size(); i++) {
            if (this.f3376i.get(i).mo309b().equals("browser.sug.local") && (mo313f = this.f3376i.get(i).mo313f()) != null) {
                Iterator<?> it = mo313f.iterator();
                while (it.hasNext()) {
                    qh qhVar = (qh) it.next();
                    C0681i c0681i = new C0681i(this);
                    c0681i.f3393a = qhVar.f2751a;
                    c0681i.f3394b = qhVar.f2752b;
                    c0681i.f3395c = 0;
                    int i2 = c0681i.f3396d + qhVar.f2753c;
                    c0681i.f3396d = i2;
                    long j = qhVar.f2754d;
                    if (j != 0) {
                        c0681i.f3396d = (int) (i2 + (j % 86400000));
                    }
                    list.add(c0681i);
                    if (list.size() >= 15) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: L */
    public final void m3441L() {
        vg vgVar = new vg(true);
        vgVar.mo316i("browser.sug.local");
        vgVar.mo308a("local://browser.sug");
        dc.m953e().m963k(vgVar);
    }

    /* renamed from: M */
    public final void m3442M(ArrayList<C0681i> arrayList) {
        Collections.sort(arrayList, new C0674b(this));
    }

    /* renamed from: N */
    public final void m3443N(C0681i c0681i, ImageView imageView) {
    }

    @Override // p000.cc
    /* renamed from: a */
    public void mo399a(bc<?> bcVar) {
        ArrayList<?> mo313f = bcVar.mo313f();
        if (mo313f != null) {
            BrowserActivity.M0().runOnUiThread(new RunnableC0675c(bcVar, mo313f));
        }
    }

    @Override // p000.cc
    /* renamed from: b */
    public void mo400b(bc<?> bcVar) {
    }

    @Override // android.widget.Adapter
    public int getCount() {
        C0683k c0683k = this.f3371d;
        if (c0683k == null || c0683k.m3460c() == 0) {
            return 0;
        }
        return this.f3371d.m3460c();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.f3368a;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (i <= 3) {
            C0681i c0681i = this.f3371d.f3398a.get(i);
            if (c0681i.f3394b != null && c0681i.f3395c == 3) {
                return 0;
            }
            int i2 = c0681i.f3395c;
            if (i2 == 9) {
                return 4;
            }
            if (i2 == 10) {
                return 5;
            }
            if (i2 == 11) {
                return 6;
            }
            if (i2 == 6) {
                return 2;
            }
            if (i2 == 7) {
                return 3;
            }
            if (i2 == 12) {
                return 7;
            }
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View m3811y;
        C0681i item = getItem(i);
        int itemViewType = getItemViewType(i);
        if (itemViewType == 4) {
            View m3811y2 = zh.m3761K().m3811y(viewGroup, 4);
            FlowLayout flowLayout = (FlowLayout) m3811y2.findViewById(R.id.hot_words);
            View findViewById = m3811y2.findViewById(R.id.btn_clean_search_his);
            if (findViewById != null) {
                findViewById.setOnClickListener(new ViewOnClickListenerC0676d(i));
            }
            m3448r(flowLayout, item);
            return m3811y2;
        }
        if (itemViewType == 0) {
            m3811y = zh.m3761K().m3811y(viewGroup, 0);
            View findViewById2 = m3811y.findViewById(R.id.btn_next_hot_words);
            if (findViewById2 != null) {
                findViewById2.setOnClickListener(new ViewOnClickListenerC0677e(item));
            }
        } else {
            if (itemViewType != 5) {
                if (itemViewType == 6) {
                    View m3811y3 = zh.m3761K().m3811y(viewGroup, 6);
                    m3447q(m3811y3, item);
                    return m3811y3;
                }
                if (itemViewType == 2) {
                    View m3811y4 = zh.m3761K().m3811y(viewGroup, 2);
                    m3450t(m3811y4, item);
                    return m3811y4;
                }
                if (itemViewType == 3) {
                    View m3811y5 = zh.m3761K().m3811y(viewGroup, 3);
                    m3446p(m3811y5, item);
                    return m3811y5;
                }
                if (itemViewType == 7) {
                    view = zh.m3761K().m3811y(viewGroup, 7);
                } else if (view == null) {
                    view = zh.m3761K().m3811y(viewGroup, 1);
                }
                m3449s(view, item);
                return view;
            }
            m3811y = zh.m3761K().m3811y(viewGroup, 5);
        }
        m3448r((FlowLayout) m3811y.findViewById(R.id.hot_words), item);
        return m3811y;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 8;
    }

    /* renamed from: n */
    public final bc<?> m3444n(String str) {
        bc<?> m957d = dc.m953e().m957d(str);
        if (m957d != null && !this.f3375h.contains(m957d)) {
            this.f3375h.add(m957d);
        }
        return m957d;
    }

    /* renamed from: o */
    public final bc<?> m3445o(String str) {
        bc<?> m957d = dc.m953e().m957d(str);
        if (m957d != null && !this.f3376i.contains(m957d)) {
            this.f3376i.add(m957d);
        }
        return m957d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof nh) {
            this.f3370c.mo889a(((nh) tag).f2392a, 3);
            hb.m1460g().mo1465e("hot_word_click");
            return;
        }
        if (tag instanceof C0681i) {
            C0681i c0681i = (C0681i) view.getTag();
            int i = c0681i.f3395c;
            if (i != 12) {
                this.f3370c.mo889a(m3421G(c0681i), c0681i.f3395c);
                return;
            }
            Object obj = c0681i.f3397e;
            if (obj != null) {
                this.f3370c.mo889a((String) obj, i);
            }
        }
    }

    /* renamed from: p */
    public final void m3446p(View view, C0681i c0681i) {
        ((TextView) view.findViewById(R.id.clipboard_text_prefix)).setText(c0681i.f3393a);
        ((TextView) view.findViewById(R.id.clipboard_text_content)).setText((CharSequence) c0681i.f3394b);
    }

    /* renamed from: q */
    public final void m3447q(View view, C0681i c0681i) {
        TextView textView = (TextView) view.findViewById(R.id.sug_item_title);
        ((ImageView) view.findViewById(R.id.sug_item_icon)).getDrawable().clearColorFilter();
        TextView textView2 = (TextView) view.findViewById(R.id.sug_item_data);
        textView.setText(c0681i.f3393a);
        textView2.setText((String) c0681i.f3394b);
        ImageView imageView = (ImageView) view.findViewById(R.id.copy_url);
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC0678f(textView2));
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.site_setting);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC0679g());
        }
    }

    /* renamed from: r */
    public final void m3448r(FlowLayout flowLayout, C0681i c0681i) {
        flowLayout.removeAllViews();
        ArrayList arrayList = (ArrayList) c0681i.f3394b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                nh nhVar = (nh) it.next();
                ViewGroup.LayoutParams c0100a = new FlowLayout.C0100a(this.f3374g, this.f3373f);
                TextView textView = (TextView) zh.m3761K().m3799m();
                textView.setOnClickListener(this);
                String str = nhVar.f2392a;
                if (str != null) {
                    int indexOf = str.indexOf("<strong>");
                    int indexOf2 = nhVar.f2392a.indexOf("</strong>");
                    if (indexOf >= 0) {
                        String str2 = nhVar.f2392a;
                        if (indexOf2 <= 0) {
                            indexOf2 = str2.length();
                        }
                        nhVar.f2392a = str2.substring(8, indexOf2);
                        nhVar.f2393b = true;
                    }
                }
                textView.setTag(nhVar);
                if (nhVar.f2393b) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nhVar.f2392a);
                    spannableStringBuilder.setSpan(new StyleSpan(3), 0, nhVar.f2392a.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-65281), 0, nhVar.f2392a.length(), 33);
                    textView.setText(spannableStringBuilder);
                } else {
                    textView.setText(nhVar.f2392a);
                }
                flowLayout.addView(textView, c0100a);
                i++;
                if (i >= 10) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3449s(View view, C0681i c0681i) {
        int i;
        TextView textView = (TextView) view.findViewById(R.id.sug_item_title);
        TextView textView2 = (TextView) view.findViewById(R.id.sug_item_data);
        ImageView imageView = (ImageView) view.findViewById(R.id.sug_item_icon);
        String m3420F = m3420F(c0681i);
        if (!TextUtils.isEmpty(m3420F) && m3420F.indexOf("baidu.com") > 0) {
            m3420F = m3420F.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2825Z);
        }
        Drawable m3419E = m3419E(c0681i);
        CharSequence charSequence = this.f3380m;
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (!TextUtils.isEmpty(c0681i.f3393a) && !TextUtils.isEmpty(charSequence2)) {
            int indexOf = c0681i.f3393a.indexOf(charSequence2);
            int length = charSequence2.length() + indexOf;
            if (indexOf >= 0 && length > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c0681i.f3393a);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-65281), indexOf, length, 33);
                textView.setText(spannableStringBuilder);
                if (TextUtils.isEmpty(m3420F)) {
                    textView2.setVisibility(0);
                    if (!TextUtils.isEmpty(m3420F) && !TextUtils.isEmpty(charSequence2)) {
                        int indexOf2 = m3420F.indexOf(charSequence2);
                        int length2 = charSequence2.length() + indexOf2;
                        if (indexOf2 > 0 && length2 > 0) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m3420F);
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-65281), indexOf2, length2, 33);
                            textView2.setText(spannableStringBuilder2);
                            i = 1;
                        }
                    }
                    textView2.setText(m3420F);
                    i = 1;
                } else {
                    textView2.setVisibility(8);
                    i = 2;
                }
                textView.setMaxLines(i);
                if (m3419E == null) {
                    imageView.setImageDrawable(m3419E);
                } else {
                    int i2 = c0681i.f3395c;
                    if (i2 == 4 || i2 == 5) {
                        String m3421G = m3421G(c0681i);
                        if (m3419E != null) {
                            m3419E = vd.m3309c().m3317i(this.f3369b, m3421G);
                        }
                    } else {
                        String m3006w = sc.m3006w(m3421G(c0681i));
                        if (m3006w != null) {
                            m3419E = vd.m3309c().m3317i(this.f3369b, m3006w);
                        }
                    }
                    if (m3419E != null) {
                        imageView.setImageDrawable(m3419E);
                    } else {
                        imageView.setImageResource(R.drawable.ic_fav_default);
                    }
                    m3443N(c0681i, imageView);
                }
                View findViewById = view.findViewById(R.id.suggestionItem);
                findViewById.setTag(c0681i);
                findViewById.setOnClickListener(this);
            }
        }
        textView.setText(c0681i.f3393a);
        if (TextUtils.isEmpty(m3420F)) {
        }
        textView.setMaxLines(i);
        if (m3419E == null) {
        }
        View findViewById2 = view.findViewById(R.id.suggestionItem);
        findViewById2.setTag(c0681i);
        findViewById2.setOnClickListener(this);
    }

    /* renamed from: t */
    public final void m3450t(View view, C0681i c0681i) {
        TextView textView = (TextView) view.findViewById(R.id.sug_item_title);
        TextView textView2 = (TextView) view.findViewById(R.id.sug_item_data);
        textView.setText(c0681i.f3393a);
        textView2.setText((String) c0681i.f3394b);
    }

    /* renamed from: u */
    public final int m3451u(C0681i c0681i) {
        int i = c0681i.f3395c == 11 ? Integer.MAX_VALUE : 0;
        int i2 = c0681i.f3395c;
        if (i2 == 3) {
            return 2147483646;
        }
        if (i2 == 0 || i2 == 12) {
            return 1024;
        }
        if (i2 == 1) {
            return 1023;
        }
        if (i2 == 2) {
            return 1022;
        }
        if (i2 == 5) {
            return 1010;
        }
        if (i2 == 4) {
            return 1008;
        }
        return i;
    }

    /* renamed from: v */
    public final void m3452v(ArrayList<C0681i> arrayList) {
        int i;
        CharSequence charSequence = this.f3380m;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            Iterator<C0681i> it = arrayList.iterator();
            while (it.hasNext()) {
                C0681i next = it.next();
                int m3451u = m3451u(next);
                int i2 = next.f3395c;
                if (i2 == 11) {
                    i = Integer.MAX_VALUE;
                } else if (i2 == 9 || i2 == 10) {
                    i = 2147483646;
                } else if (i2 == 3) {
                    i = 2147483645;
                } else if (i2 == 7) {
                    i = 2147483644;
                } else if (i2 == 6) {
                    i = 2147483643;
                } else {
                    String str = next.f3393a;
                    if (str != null) {
                        next.f3396d += (m3451u - str.indexOf(charSequence2)) + 10;
                    }
                    String m3420F = m3420F(next);
                    if (m3420F != null) {
                        next.f3396d += m3451u + 20;
                        if (m3420F.startsWith("http://")) {
                            if (m3420F.indexOf(charSequence2) == 7) {
                                i = next.f3396d + 10;
                            }
                        } else if (m3420F.startsWith("https://") && m3420F.indexOf(charSequence2) == 8) {
                            i = next.f3396d + 10;
                        }
                    }
                }
                next.f3396d = i;
            }
        }
    }

    /* renamed from: w */
    public void m3453w() {
        this.f3371d.m3459b();
    }

    /* renamed from: x */
    public final C0681i m3454x() {
        Context context;
        int i;
        C0681i c0681i = new C0681i(this);
        c0681i.f3395c = 7;
        CharSequence charSequence = this.f3372e;
        c0681i.f3394b = charSequence;
        if (charSequence == null || !vh.m3323O(charSequence.toString())) {
            context = this.f3369b;
            i = R.string.prefix_visit;
        } else {
            context = this.f3369b;
            i = R.string.prefix_search;
        }
        c0681i.f3393a = context.getString(i);
        return c0681i;
    }

    /* renamed from: y */
    public final C0681i m3455y() {
        C0681i c0681i = new C0681i(this);
        c0681i.f3395c = 11;
        c0681i.f3394b = BrowserActivity.M0().o0();
        c0681i.f3393a = BrowserActivity.M0().i0().mo809a();
        return c0681i;
    }

    /* renamed from: z */
    public final C0681i m3456z(Object obj, int i) {
        C0681i c0681i = new C0681i(this);
        c0681i.f3395c = i;
        c0681i.f3394b = obj;
        c0681i.f3393a = "hotwords";
        return c0681i;
    }
}

package p000;

import android.net.Uri;
import android.util.Log;
import com.mmbox.xbrowser.BrowserActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class nd {

    /* renamed from: a */
    public ArrayList<fe> f2341a = new ArrayList<>();

    /* renamed from: a */
    public ld m2342a(String str) {
        if (str == null) {
            str = "x:home";
        }
        fe m2343b = m2343b(str.toLowerCase());
        if (m2343b != null) {
            return BrowserActivity.M0().l0().mo2071l(m2343b.f1307a, m2343b.f1308b);
        }
        return null;
    }

    /* renamed from: b */
    public final fe m2343b(String str) {
        Iterator<fe> it = this.f2341a.iterator();
        while (it.hasNext()) {
            fe next = it.next();
            if (str.startsWith(next.f1309c) || str.matches(next.f1309c)) {
                Log.i("matcher", next.f1309c);
                return next;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m2344c(String str, String str2) {
        String host = str2.startsWith("ex://") ? Uri.parse(str2).getHost() : BrowserActivity.M0().getApplicationInfo().packageName;
        fe feVar = new fe();
        feVar.f1307a = host;
        feVar.f1308b = str;
        feVar.f1309c = str2;
        this.f2341a.add(feVar);
    }
}

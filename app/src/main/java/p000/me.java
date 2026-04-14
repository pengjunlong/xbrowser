package p000;

import android.text.TextUtils;
import android.webkit.WebView;
import com.mmbox.xbrowser.BrowserActivity;

/* loaded from: classes.dex */
public class me {

    /* renamed from: a */
    public static String f2244a;

    /* renamed from: a */
    public static WebView m2241a(BrowserActivity browserActivity, int i) {
        ne neVar = new ne(browserActivity);
        if (f2244a == null) {
            m2242b(neVar);
        }
        if (i == 0) {
            neVar.addJavascriptInterface(new dh(browserActivity), "mbrowser");
        }
        rd.m2851M().U0(neVar);
        return neVar;
    }

    /* renamed from: b */
    public static void m2242b(WebView webView) {
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return;
        }
        String substring = userAgentString.substring(userAgentString.indexOf("Chrome/") + 7);
        f2244a = substring.substring(0, substring.indexOf(32));
        rd.m2851M();
        rd.H0 = userAgentString;
    }
}

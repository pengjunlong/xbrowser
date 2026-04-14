package p000;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class pe implements ve {
    /* renamed from: b */
    public boolean m2676b(Context context, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        try {
            JSONObject m3089e = tc.m3089e(jSONObject, "condition");
            if (m3089e == null) {
                return true;
            }
            String m3092h = tc.m3092h(m3089e, "install_package");
            String m3092h2 = tc.m3092h(m3089e, "not_install_package");
            String m3092h3 = tc.m3092h(m3089e, "channel");
            int m3087c = tc.m3087c(m3089e, "max_launch_times");
            int m3087c2 = tc.m3087c(m3089e, "min_launch_times");
            long m3087c3 = tc.m3087c(m3089e, "min_down_flow");
            int m3087c4 = tc.m3087c(m3089e, "min_version_code");
            int m3087c5 = tc.m3087c(m3089e, "max_version_code");
            boolean m3085a = tc.m3085a(m3089e, "execute_in_wifi");
            if (TextUtils.isEmpty(m3092h)) {
                z = true;
            } else {
                z = oc.m2507E(context, m3092h);
                if (!z) {
                    return false;
                }
            }
            try {
                if (!TextUtils.isEmpty(m3092h2) && !(!oc.m2507E(context, m3092h2))) {
                    return false;
                }
                if (!TextUtils.isEmpty(m3092h3) && !(z = nc.m2298A().m2323h().equals(m3092h3))) {
                    return false;
                }
                if (m3087c != -1) {
                    z = cj.m496z().m498B().m335G() < m3087c;
                    if (!z) {
                        return false;
                    }
                }
                if (m3087c2 != -1) {
                    z = cj.m496z().m498B().m335G() > m3087c2;
                    if (!z) {
                        return false;
                    }
                }
                if (m3087c3 != -1) {
                    z = cj.m496z().m498B().m332D() > m3087c3;
                    if (!z) {
                        return false;
                    }
                }
                if (m3087c4 != -1) {
                    z = nc.m2298A().m2308K() > m3087c4;
                    if (!z) {
                        return false;
                    }
                }
                if (m3087c5 != -1) {
                    z2 = nc.m2298A().m2308K() < m3087c5;
                    if (!z2) {
                        return false;
                    }
                } else {
                    z2 = z;
                }
                if (!m3085a) {
                    return z2;
                }
                boolean m2508F = oc.m2508F(context);
                if (m2508F) {
                    return m2508F;
                }
                return false;
            } catch (Exception unused) {
                return z;
            }
        } catch (Exception unused2) {
            return true;
        }
    }

    /* renamed from: c */
    public void m2677c(Context context, String str) {
        hb.m1460g().mo1463c("execute_command", "action", str);
    }
}

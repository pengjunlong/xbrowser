package p000;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class se extends pe {
    @Override // p000.ve
    /* renamed from: a */
    public void mo2804a(Context context, ih ihVar) {
        if (ihVar.f1798b != null) {
            try {
                String string = new JSONObject(ihVar.f1798b).getString("action");
                if (string.equals("reset_flow_control")) {
                    qi.m2813d().m2817e(9);
                } else if (string.equals("reset_common_ad_rule")) {
                    uh.s0().E0();
                } else if (string.equals("reset_user_cache")) {
                    rd.m2851M().m2889l();
                } else if (string.equals("sync_user_adrule")) {
                    zi.m3821k().m3836x("syncable_ad_rule", true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

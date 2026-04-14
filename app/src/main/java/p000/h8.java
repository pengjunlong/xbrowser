package p000;

import android.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class h8 implements va<a3> {
    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(a3 a3Var) {
        a3 a3Var2 = a3Var;
        boolean z = a3Var2.f14b;
        Map<b3, String> m33a = a3Var2.m33a();
        if (m33a == null || m33a.size() == 0) {
            v4.m3280c(2, "ReportedIDFrame", "Reported ids is empty, do not send the frame.");
        } else {
            e6.m1041a().m1042b(new aa(new ba(m33a, z)));
        }
        Map<b3, String> m33a2 = a3Var2.m33a();
        HashMap hashMap = new HashMap();
        for (Map.Entry<b3, String> entry : m33a2.entrySet()) {
            if (entry.getKey().equals(b3.AndroidInstallationId)) {
                hashMap.put(entry.getKey().name(), v5.m3295c(Base64.decode(entry.getValue(), 2)).toUpperCase(Locale.getDefault()));
            } else {
                hashMap.put(entry.getKey().name(), entry.getValue());
            }
        }
        ua.m3178a().f3163p.m3490y("Reported Ids", hashMap);
        v4.m3280c(4, "IdObserver", "IdProvider" + a3Var2.m33a());
    }
}

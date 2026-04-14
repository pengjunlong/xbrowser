package p000;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s9 extends ga {

    /* renamed from: a */
    public final String f2945a;

    /* renamed from: b */
    public final boolean f2946b;

    public s9(String str, boolean z) {
        this.f2945a = str;
        this.f2946b = z;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f2945a)) {
            jSONObject.put("fl.notification.key", this.f2945a);
        }
        jSONObject.put("fl.notification.enabled", this.f2946b);
        return jSONObject;
    }
}

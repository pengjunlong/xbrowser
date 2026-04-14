package p000;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c8 extends ga {

    /* renamed from: a */
    public final String f302a;

    public c8(String str) {
        this.f302a = str == null ? "" : str;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f302a)) {
            jSONObject.put("fl.timezone.value", this.f302a);
        }
        return jSONObject;
    }
}

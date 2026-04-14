package p000;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q7 extends ga {

    /* renamed from: a */
    public final String f2704a;

    /* renamed from: b */
    public final String f2705b;

    public q7(String str, String str2) {
        this.f2704a = str == null ? "" : str;
        this.f2705b = str2 == null ? "" : str2;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f2704a)) {
            jSONObject.put("fl.language", this.f2704a);
        }
        if (!TextUtils.isEmpty(this.f2705b)) {
            jSONObject.put("fl.country", this.f2705b);
        }
        return jSONObject;
    }
}

package p000;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;

/* loaded from: classes.dex */
public class wb implements vb {

    /* renamed from: a */
    public Context f3314a;

    /* renamed from: b */
    public xb f3315b;

    /* renamed from: c */
    public zb f3316c;

    /* renamed from: d */
    public yb f3317d;

    /* renamed from: e */
    public ac f3318e;

    public wb(Context context) {
        this.f3314a = null;
        this.f3315b = null;
        this.f3316c = null;
        this.f3317d = null;
        this.f3318e = null;
        this.f3314a = context;
        xb m3499l = xb.m3499l();
        m3499l.m3508n(this.f3314a);
        this.f3315b = m3499l;
        this.f3316c = new zb(this.f3314a);
        this.f3317d = new yb(this.f3314a);
        this.f3318e = new ac();
    }

    @Override // p000.vb
    /* renamed from: a */
    public void mo57a(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        if (TextUtils.isEmpty(str)) {
            Log.e("mbrowser", "the url is empty");
            return;
        }
        String scheme = Uri.parse(str).getScheme();
        if (scheme.equals("http") || scheme.equals("https")) {
            this.f3315b.mo57a(str, z, ccVar, hashMap);
            return;
        }
        if (scheme.equals("file")) {
            throw new IllegalStateException("now this sechme is not support yet");
        }
        if (scheme.equals("content")) {
            this.f3316c.mo57a(str, z, ccVar, hashMap);
        } else if (scheme.equals("local")) {
            this.f3317d.mo57a(str, z, ccVar, hashMap);
        } else {
            if (!scheme.equals("trans")) {
                throw new IllegalStateException("now this sechme is not support yet");
            }
            this.f3318e.mo57a(str, z, ccVar, hashMap);
        }
    }
}

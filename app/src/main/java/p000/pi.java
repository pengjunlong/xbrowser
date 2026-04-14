package p000;

import java.io.File;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class pi extends li {
    public pi(String str) {
        super(str, false);
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        return xd.m3515i().m3523h();
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        try {
            qc.m2796w(str.getBytes("utf-8"), new File(xd.m3515i().m3525k("context_menu")));
            xd.m3515i().m3533s();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}

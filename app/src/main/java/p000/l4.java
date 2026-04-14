package p000;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class l4 extends g4 {
    public l4() {
        super("Streaming", "FlurryStreamingWithFramesDataSender");
    }

    @Override // p000.g4
    /* renamed from: t */
    public final void mo1255t(int i, String str, String str2) {
        if (ua.m3178a().f3158k.f2919l.get()) {
            v5.m3297e(i, str, str2, true, true);
            return;
        }
        h6.m1447b("last_streaming_http_error_code", i);
        h6.m1449d("last_streaming_http_error_message", str);
        h6.m1449d("last_streaming_http_report_identifier", str2);
    }

    @Override // p000.g4
    /* renamed from: z */
    public final String mo1261z() {
        String m3171b = u4.m3171b();
        if (TextUtils.isEmpty(m3171b)) {
            return "https://data.flurry.com/v1/flr.do";
        }
        return m3171b + "/v1/flr.do";
    }
}

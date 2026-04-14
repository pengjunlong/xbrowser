package p000;

/* loaded from: classes.dex */
public final class k4 extends g4 {
    public k4() {
        super("Analytics", "FlurryStreamingUpdateDataSender");
    }

    @Override // p000.g4
    /* renamed from: t */
    public final void mo1255t(int i, String str, String str2) {
        if (ua.m3178a().f3158k.f2919l.get()) {
            v5.m3297e(i, str, str2, false, true);
            return;
        }
        h6.m1447b("last_legacy_http_error_code", i);
        h6.m1449d("last_legacy_http_error_message", str);
        h6.m1449d("last_legacy_http_report_identifier", str2);
    }

    @Override // p000.g4
    /* renamed from: z */
    public final String mo1261z() {
        return "https://data.flurry.com/aap.do";
    }
}

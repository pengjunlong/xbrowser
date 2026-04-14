package p000;

/* loaded from: classes.dex */
public enum il {
    SPDY_SYN_STREAM,
    SPDY_REPLY,
    SPDY_HEADERS,
    HTTP_20_HEADERS;

    /* renamed from: a */
    public boolean m1702a() {
        return this == SPDY_HEADERS;
    }

    /* renamed from: b */
    public boolean m1703b() {
        return this == SPDY_REPLY;
    }

    /* renamed from: c */
    public boolean m1704c() {
        return this == SPDY_REPLY || this == SPDY_HEADERS;
    }

    /* renamed from: d */
    public boolean m1705d() {
        return this == SPDY_SYN_STREAM;
    }
}

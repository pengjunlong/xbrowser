package p000;

/* loaded from: classes.dex */
public enum cl {
    NO_ERROR(0, -1, 0),
    PROTOCOL_ERROR(1, 1, 1),
    INVALID_STREAM(1, 2, -1),
    UNSUPPORTED_VERSION(1, 4, -1),
    STREAM_IN_USE(1, 8, -1),
    STREAM_ALREADY_CLOSED(1, 9, -1),
    INTERNAL_ERROR(2, 6, 2),
    FLOW_CONTROL_ERROR(3, 7, -1),
    STREAM_CLOSED(5, -1, -1),
    FRAME_TOO_LARGE(6, 11, -1),
    REFUSED_STREAM(7, 3, -1),
    CANCEL(8, 5, -1),
    COMPRESSION_ERROR(9, -1, -1),
    CONNECT_ERROR(10, -1, -1),
    ENHANCE_YOUR_CALM(11, -1, -1),
    INADEQUATE_SECURITY(12, -1, -1),
    HTTP_1_1_REQUIRED(13, -1, -1),
    INVALID_CREDENTIALS(-1, 10, -1);


    /* renamed from: a */
    public final int f415a;

    /* renamed from: b */
    public final int f416b;

    /* renamed from: c */
    public final int f417c;

    cl(int i, int i2, int i3) {
        this.f415a = i;
        this.f416b = i2;
        this.f417c = i3;
    }

    /* renamed from: a */
    public static cl m539a(int i) {
        for (cl clVar : values()) {
            if (clVar.f415a == i) {
                return clVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static cl m540b(int i) {
        for (cl clVar : values()) {
            if (clVar.f416b == i) {
                return clVar;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static cl m541c(int i) {
        for (cl clVar : values()) {
            if (clVar.f417c == i) {
                return clVar;
            }
        }
        return null;
    }
}

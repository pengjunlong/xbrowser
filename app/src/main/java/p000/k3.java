package p000;

/* loaded from: classes.dex */
public final class k3 {

    /* renamed from: a */
    public final boolean f1943a;

    /* renamed from: b */
    public final EnumC0412a f1944b;

    /* renamed from: k3$a */
    public enum EnumC0412a {
        NONE_OR_UNKNOWN(0),
        NETWORK_AVAILABLE(1),
        WIFI(2),
        CELL(3);


        /* renamed from: a */
        public int f1950a;

        EnumC0412a(int i) {
            this.f1950a = i;
        }
    }

    public k3(EnumC0412a enumC0412a, boolean z) {
        this.f1943a = z;
        this.f1944b = enumC0412a;
    }
}

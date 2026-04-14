package p000;

/* loaded from: classes.dex */
public final class hl {

    /* renamed from: d */
    public static final xm f1655d = xm.m3566d(":status");

    /* renamed from: e */
    public static final xm f1656e = xm.m3566d(":method");

    /* renamed from: f */
    public static final xm f1657f = xm.m3566d(":path");

    /* renamed from: g */
    public static final xm f1658g = xm.m3566d(":scheme");

    /* renamed from: h */
    public static final xm f1659h = xm.m3566d(":authority");

    /* renamed from: i */
    public static final xm f1660i = xm.m3566d(":host");

    /* renamed from: j */
    public static final xm f1661j = xm.m3566d(":version");

    /* renamed from: a */
    public final xm f1662a;

    /* renamed from: b */
    public final xm f1663b;

    /* renamed from: c */
    public final int f1664c;

    public hl(String str, String str2) {
        this(xm.m3566d(str), xm.m3566d(str2));
    }

    public hl(xm xmVar, String str) {
        this(xmVar, xm.m3566d(str));
    }

    public hl(xm xmVar, xm xmVar2) {
        this.f1662a = xmVar;
        this.f1663b = xmVar2;
        this.f1664c = xmVar.mo1723j() + 32 + xmVar2.mo1723j();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof hl)) {
            return false;
        }
        hl hlVar = (hl) obj;
        return this.f1662a.equals(hlVar.f1662a) && this.f1663b.equals(hlVar.f1663b);
    }

    public int hashCode() {
        return ((527 + this.f1662a.hashCode()) * 31) + this.f1663b.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.f1662a.mo1726m(), this.f1663b.mo1726m());
    }
}

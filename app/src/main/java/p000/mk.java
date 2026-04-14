package p000;

import java.io.IOException;

/* loaded from: classes.dex */
public enum mk {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");


    /* renamed from: a */
    public final String f2287a;

    mk(String str) {
        this.f2287a = str;
    }

    /* renamed from: a */
    public static mk m2260a(String str) {
        mk mkVar = SPDY_3;
        mk mkVar2 = HTTP_2;
        mk mkVar3 = HTTP_1_1;
        mk mkVar4 = HTTP_1_0;
        if (str.equals(mkVar4.f2287a)) {
            return mkVar4;
        }
        if (str.equals(mkVar3.f2287a)) {
            return mkVar3;
        }
        if (str.equals(mkVar2.f2287a)) {
            return mkVar2;
        }
        if (str.equals(mkVar.f2287a)) {
            return mkVar;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f2287a;
    }
}

package p000;

import android.os.FileObserver;

/* loaded from: classes.dex */
public final class qa extends FileObserver {

    /* renamed from: a */
    public oa f2711a;

    /* renamed from: b */
    public String f2712b;

    public qa(String str, oa oaVar) {
        super(str);
        this.f2712b = str;
        this.f2711a = oaVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((i & 8) != 0) {
            sb.append(this.f2712b + "/" + str + " is written and closed\n");
            StringBuilder sb2 = new StringBuilder("Observer triggered ");
            sb2.append(sb.toString());
            v4.m3280c(3, "VNodeObserver", sb2.toString());
            this.f2711a.mo2486g(str);
        }
    }
}

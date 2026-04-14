package p000;

import android.content.Context;
import java.util.HashMap;
import p000.k2;

/* loaded from: classes.dex */
public class ib implements jb {
    public ib(Context context) {
        k2.C0411a c0411a = new k2.C0411a();
        c0411a.m1869b(true);
        c0411a.m1868a(context, "W8M4MD7MV7WH5DYJNY6B");
    }

    @Override // p000.jb
    /* renamed from: a */
    public void mo1461a() {
    }

    @Override // p000.jb
    /* renamed from: b */
    public void mo1462b() {
    }

    @Override // p000.jb
    /* renamed from: c */
    public void mo1463c(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(str2, str3);
        k2.m1865e(str, hashMap);
    }

    @Override // p000.jb
    /* renamed from: d */
    public void mo1464d(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, str2);
        k2.m1865e(str, hashMap);
    }

    @Override // p000.jb
    /* renamed from: e */
    public void mo1465e(String str) {
        k2.m1864d("eventId");
    }
}

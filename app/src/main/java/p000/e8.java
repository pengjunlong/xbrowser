package p000;

import p000.za;

/* loaded from: classes.dex */
public final class e8 implements va<za> {

    /* renamed from: e8$a */
    public static /* synthetic */ class C0285a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f1183a;

        static {
            int[] iArr = new int[za.EnumC0751a.m3717a().length];
            f1183a = iArr;
            try {
                iArr[za.EnumC0751a.f3774c - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1183a[za.EnumC0751a.f3773b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1183a[za.EnumC0751a.f3772a - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p000.va
    /* renamed from: a */
    public final /* synthetic */ void mo927a(za zaVar) {
        int i = C0285a.f1183a[zaVar.f3771a - 1];
        if (i == 1) {
            e6.m1041a().m1042b(new h7(new i7()));
        } else if (i == 2) {
            b9.m306h(true);
        } else {
            if (i != 3) {
                return;
            }
            b9.m306h(false);
        }
    }
}

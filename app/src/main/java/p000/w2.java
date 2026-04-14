package p000;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.ra;

/* loaded from: classes.dex */
public final class w2 extends ta<a3> {

    /* renamed from: j */
    public a3 f3274j;

    /* renamed from: k */
    public xa f3275k;

    /* renamed from: l */
    public y2 f3276l;

    /* renamed from: m */
    public v2 f3277m;

    /* renamed from: n */
    public u2 f3278n;

    /* renamed from: o */
    public AtomicBoolean f3279o;

    /* renamed from: p */
    public va<ya> f3280p;

    /* renamed from: w2$a */
    public class C0655a extends x5 {
        public C0655a() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            w2.this.f3276l.m3585a();
        }
    }

    /* renamed from: w2$b */
    public class C0656b extends x5 {
        public C0656b() {
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            ua.m3178a().f3163p.m3487g("IdProvider: Provider start");
            w2.this.m3367z();
        }
    }

    /* renamed from: w2$c */
    public class C0657c extends x5 {

        /* renamed from: w2$c$a */
        public class a extends x5 {

            /* renamed from: c */
            public final /* synthetic */ boolean f3284c;

            /* renamed from: d */
            public final /* synthetic */ String f3285d;

            public a(boolean z, String str) {
                this.f3284c = z;
                this.f3285d = str;
            }

            @Override // p000.x5
            /* renamed from: a */
            public final void mo38a() {
                w2.this.f3278n.m3169a();
                boolean z = this.f3284c;
                u2 u2Var = w2.this.f3278n;
                if (z == u2Var.f3120j && this.f3285d.equals(u2Var.f3119i)) {
                    return;
                }
                ua.m3178a().f3163p.m3487g("IdProvider: Advertising Info update");
                w2.this.m3367z();
            }
        }

        public C0657c() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|2|3|(1:5)(1:66)|6|(1:8)|9|(1:11)|(2:13|14)|(4:16|(1:18)(1:62)|19|(8:21|(1:23)|25|26|(5:28|(1:30)(1:43)|31|(3:33|(1:35)(2:38|(1:40)(1:41))|36)(1:42)|37)|(1:45)|47|(2:49|50)(1:52))(3:55|(3:57|(1:59)|60)|61))|63|(0)|25|26|(0)|(0)|47|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x01c9, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x01ca, code lost:
        
            p000.v4.m3280c(6, "IdProvider", "Error Fetching Install Id - " + r2.getLocalizedMessage());
            p000.ua.m3178a().f3163p.m3488w("Error fetching Install Id", "Exception happened during fetching Install Id", r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x012d A[Catch: Exception -> 0x0137, TRY_LEAVE, TryCatch #2 {Exception -> 0x0137, blocks: (B:14:0x00a1, B:16:0x00ad, B:19:0x00d5, B:23:0x012d, B:55:0x00dc, B:57:0x00e6, B:59:0x00f0, B:60:0x0124, B:61:0x0127, B:62:0x00cb, B:63:0x0129), top: B:13:0x00a1 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0163 A[Catch: Exception -> 0x01c9, TryCatch #1 {Exception -> 0x01c9, blocks: (B:26:0x015a, B:28:0x0163, B:30:0x0169, B:31:0x016e, B:33:0x0178, B:36:0x01b1, B:37:0x01b7, B:38:0x018d, B:40:0x019c, B:41:0x01ad, B:43:0x016c, B:45:0x01bb), top: B:25:0x015a }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x01bb A[Catch: Exception -> 0x01c9, TRY_LEAVE, TryCatch #1 {Exception -> 0x01c9, blocks: (B:26:0x015a, B:28:0x0163, B:30:0x0169, B:31:0x016e, B:33:0x0178, B:36:0x01b1, B:37:0x01b7, B:38:0x018d, B:40:0x019c, B:41:0x01ad, B:43:0x016c, B:45:0x01bb), top: B:25:0x015a }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01fb  */
        /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
        @Override // p000.x5
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo38a() {
            byte[] bArr;
            v2 v2Var;
            String str;
            w2.this.f3279o.set(false);
            w2.this.f3276l.m3585a();
            byte[] bArr2 = null;
            try {
                u2 u2Var = w2.this.f3278n;
                String m1452g = h6.m1452g("advertising_id", null);
                boolean z = !q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), false);
                if (m1452g != null) {
                    u2Var.f3119i = m1452g;
                    u2Var.f3120j = z;
                } else {
                    u2Var.m3169a();
                }
                String str2 = w2.this.f3278n.f3119i;
                boolean z2 = w2.this.f3278n.f3120j;
                if (!str2.isEmpty()) {
                    w2.this.f3274j.m34b(b3.AndroidAdvertisingId, str2);
                    w2.this.f3274j.f14b = z2;
                }
                if (!w2.this.f3278n.f3121k.get()) {
                    w2.this.mo395l(new a(z2, str2));
                }
            } catch (Exception e) {
                v4.m3280c(6, "IdProvider", "Error Fetching Ad Id - " + e.getLocalizedMessage());
                ua.m3178a().f3163p.m3488w("Error fetching Ad Id", "Exception happened during fetching Ad Id", e);
            }
            try {
                v2Var = w2.this.f3277m;
            } catch (Exception e2) {
                v4.m3280c(6, "IdProvider", "Error Fetching Device Id - " + e2.getLocalizedMessage());
                ua.m3178a().f3163p.m3488w("Error fetching Device Id", "Exception happened during fetching Device Id", e2);
            }
            if (TextUtils.isEmpty(v2Var.f3239a)) {
                String string = Settings.Secure.getString(q3.m2766a().getContentResolver(), "android_id");
                str = v2Var.f3240b.contains(string.toLowerCase(Locale.US)) ? null : "AND".concat(String.valueOf(string));
                if (!TextUtils.isEmpty(str)) {
                    if (str != null) {
                        w2.this.f3274j.m34b(b3.DeviceId, str);
                    }
                    y2 y2Var = w2.this.f3276l;
                    bArr = y2Var.f3639b;
                    if (bArr == null) {
                        ra.EnumC0561a enumC0561a = Build.VERSION.SDK_INT < 23 ? ra.EnumC0561a.CRYPTO_ALGO_PADDING_5 : ra.EnumC0561a.CRYPTO_ALGO_PADDING_7;
                        byte[] m3587c = y2Var.m3587c(y2Var.m3588d());
                        if (m3587c == null) {
                            String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.ENGLISH);
                            if (!TextUtils.isEmpty(lowerCase)) {
                                String replaceAll = lowerCase.replaceAll("[^a-f0-9]+", "");
                                if (replaceAll.length() % 2 != 0) {
                                    v4.m3280c(4, "InstallationIdProvider", "Input string must contain an even number of characters ".concat(String.valueOf(replaceAll)));
                                } else {
                                    bArr2 = v5.m3301i(replaceAll);
                                }
                            }
                            y2Var.m3586b(bArr2, enumC0561a);
                            bArr = bArr2;
                        } else {
                            bArr = m3587c;
                        }
                        y2Var.f3639b = bArr;
                    }
                    if (bArr != null) {
                        w2.this.f3274j.m34b(b3.AndroidInstallationId, Base64.encodeToString(bArr, 2));
                    }
                    w2.this.f3279o.set(true);
                    if (w2.this.m3366A()) {
                        return;
                    }
                    w2 w2Var = w2.this;
                    w2Var.m3070t(w2Var.f3274j.m35c());
                    return;
                }
                String m3274a = v2.m3274a();
                if (TextUtils.isEmpty(m3274a)) {
                    m3274a = v2Var.m3276c();
                    if (TextUtils.isEmpty(m3274a)) {
                        m3274a = "ID" + Long.toString(Double.doubleToLongBits(Math.random()) + ((System.nanoTime() + (v5.m3303k(s5.m2977a(q3.m2766a())) * 37)) * 37), 16);
                    }
                    v2.m3275b(m3274a);
                }
                v2Var.f3239a = m3274a;
            }
            str = v2Var.f3239a;
            if (str != null) {
            }
            y2 y2Var2 = w2.this.f3276l;
            bArr = y2Var2.f3639b;
            if (bArr == null) {
            }
            if (bArr != null) {
            }
            w2.this.f3279o.set(true);
            if (w2.this.m3366A()) {
            }
        }
    }

    /* renamed from: w2$d */
    public class C0658d implements va<ya> {
        public C0658d() {
        }

        @Override // p000.va
        /* renamed from: a */
        public final /* synthetic */ void mo927a(ya yaVar) {
            w2.this.m3367z();
            w2.m3365y(yaVar);
        }
    }

    public w2(xa xaVar) {
        super("IdProvider");
        this.f3274j = null;
        this.f3279o = new AtomicBoolean(false);
        this.f3280p = new C0658d();
        this.f3275k = xaVar;
        this.f3276l = new y2();
        this.f3277m = new v2();
        this.f3278n = new u2();
        this.f3274j = new a3();
        this.f3275k.mo37s(this.f3280p);
    }

    /* renamed from: y */
    public static /* synthetic */ void m3365y(ya yaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", yaVar.f3654a.name());
        hashMap.put("current_state", yaVar.f3655b.name());
        ua.m3178a().f3163p.m3490y("IdProvider: App State Change", hashMap);
    }

    /* renamed from: A */
    public final boolean m3366A() {
        boolean z = this.f3279o.get();
        a3 a3Var = this.f3274j;
        return z && (a3Var != null && a3Var.m33a() != null && this.f3274j.m33a().size() > 0);
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<a3> vaVar) {
        super.mo37s(vaVar);
    }

    @Override // p000.ta
    /* renamed from: u */
    public final void mo926u() {
        mo395l(new C0655a());
        mo395l(new C0656b());
    }

    /* renamed from: z */
    public final void m3367z() {
        mo395l(new C0657c());
    }
}

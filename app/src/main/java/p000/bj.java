package p000;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class bj extends li {

    /* renamed from: A */
    public long f244A;

    /* renamed from: k */
    public String f245k;

    /* renamed from: l */
    public String f246l;

    /* renamed from: m */
    public boolean f247m;

    /* renamed from: n */
    public boolean f248n;

    /* renamed from: o */
    public boolean f249o;

    /* renamed from: p */
    public boolean f250p;

    /* renamed from: q */
    public boolean f251q;

    /* renamed from: r */
    public int f252r;

    /* renamed from: s */
    public int f253s;

    /* renamed from: t */
    public int f254t;

    /* renamed from: u */
    public int f255u;

    /* renamed from: v */
    public long f256v;

    /* renamed from: w */
    public long f257w;

    /* renamed from: x */
    public long f258x;

    /* renamed from: y */
    public long f259y;

    /* renamed from: z */
    public String f260z;

    public bj(String str) {
        super(str, true);
        this.f245k = null;
        this.f246l = "";
        this.f247m = false;
        this.f248n = false;
        this.f249o = false;
        this.f250p = false;
        this.f251q = false;
        this.f252r = 0;
        this.f253s = 0;
        this.f254t = 0;
        this.f255u = 0;
        this.f256v = 0L;
        this.f257w = 0L;
        this.f260z = "";
        this.f244A = 0L;
        this.f258x = 524288000L;
        this.f259y = 524288000L;
    }

    /* renamed from: A */
    public void m329A(long j) {
        this.f256v += j;
    }

    /* renamed from: B */
    public void m330B(long j) {
        long j2 = this.f259y - j;
        this.f259y = j2;
        if (j2 < 0) {
            this.f259y = 0L;
        }
    }

    /* renamed from: C */
    public int m331C() {
        return this.f255u;
    }

    /* renamed from: D */
    public long m332D() {
        return this.f257w;
    }

    /* renamed from: E */
    public long m333E() {
        if (this.f259y < 0) {
            this.f259y = 0L;
        }
        return this.f259y;
    }

    /* renamed from: F */
    public int m334F() {
        return this.f254t;
    }

    /* renamed from: G */
    public int m335G() {
        return this.f253s;
    }

    /* renamed from: H */
    public String m336H() {
        return this.f246l;
    }

    /* renamed from: I */
    public String m337I() {
        if (TextUtils.isEmpty(this.f260z)) {
            this.f260z = rd.m2851M().m2879T("user_token", "");
        }
        return this.f260z;
    }

    /* renamed from: J */
    public long m338J() {
        return this.f256v;
    }

    /* renamed from: K */
    public String m339K() {
        if (TextUtils.isEmpty(this.f245k)) {
            this.f245k = rd.m2851M().m2879T("user_id", nc.m2298A().m2328m());
        }
        return this.f245k;
    }

    /* renamed from: L */
    public void m340L() {
        this.f255u++;
    }

    /* renamed from: M */
    public void m341M() {
        this.f250p = true;
    }

    /* renamed from: N */
    public void m342N() {
        this.f251q = true;
        rd.m2851M().w0("ranking_message_bar_showed", true);
    }

    /* renamed from: O */
    public void m343O() {
        this.f249o = true;
    }

    /* renamed from: P */
    public void m344P() {
        this.f247m = true;
    }

    /* renamed from: Q */
    public void m345Q() {
        this.f248n = true;
    }

    /* renamed from: R */
    public boolean m346R() {
        return this.f249o;
    }

    /* renamed from: S */
    public boolean m347S() {
        return this.f247m;
    }

    /* renamed from: T */
    public boolean m348T() {
        return this.f248n;
    }

    /* renamed from: U */
    public boolean m349U() {
        return this.f250p;
    }

    /* renamed from: V */
    public boolean m350V() {
        boolean m2880U = rd.m2851M().m2880U("ranking_message_bar_showed", false);
        return !m2880U ? this.f251q : m2880U;
    }

    /* renamed from: W */
    public void m351W() {
        this.f255u = 0;
    }

    /* renamed from: X */
    public void m352X(long j) {
        this.f257w = j;
    }

    /* renamed from: Y */
    public void m353Y(int i) {
        this.f254t = i;
    }

    /* renamed from: Z */
    public void m354Z(long j) {
        this.f259y = j;
    }

    public void a0(long j) {
        this.f244A = j;
    }

    public void b0(String str) {
        this.f260z = str;
        rd.m2851M().A0("user_token", this.f260z);
    }

    public void c0(long j) {
        this.f256v = j;
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_nick", this.f246l);
            jSONObject.put("user_point", this.f252r);
            jSONObject.put("once_set_default", this.f247m);
            jSONObject.put("once_share_app", this.f248n);
            jSONObject.put("ranking_reviewed", this.f249o);
            jSONObject.put("try_app_request", this.f250p);
            jSONObject.put("launch_times", this.f253s);
            jSONObject.put("priv_down_flow", this.f257w);
            jSONObject.put("priv_left_flow", this.f259y);
            jSONObject.put("priv_up_flow", this.f256v);
            jSONObject.put("priv_reward_flow", this.f244A);
            jSONObject.put("ranking_message_bar_showed", this.f251q);
            jSONObject.put("last_day", this.f254t);
            jSONObject.put("day_search_times", this.f255u);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public void d0(String str) {
        this.f245k = str;
        rd.m2851M().A0("user_id", str);
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f246l = tc.m3093i(jSONObject, "user_nick", this.f246l);
        this.f247m = tc.m3086b(jSONObject, "once_set_default", this.f247m);
        this.f248n = tc.m3086b(jSONObject, "once_share_app", this.f248n);
        this.f251q = tc.m3086b(jSONObject, "ranking_message_bar_showed", this.f251q);
        this.f249o = tc.m3086b(jSONObject, "ranking_reviewed", this.f249o);
        this.f250p = tc.m3086b(jSONObject, "try_app_request", this.f250p);
        this.f253s = tc.m3088d(jSONObject, "launch_times", this.f253s);
        this.f257w = tc.m3091g(jSONObject, "priv_down_flow", this.f257w);
        this.f256v = tc.m3091g(jSONObject, "priv_up_flow", this.f256v);
        this.f244A = tc.m3091g(jSONObject, "priv_reward_flow", this.f244A);
        this.f259y = tc.m3091g(jSONObject, "priv_left_flow", this.f259y);
        this.f252r = tc.m3088d(jSONObject, "user_point", this.f252r);
        this.f254t = tc.m3088d(jSONObject, "last_day", this.f254t);
        this.f255u = tc.m3088d(jSONObject, "day_search_times", this.f255u);
    }

    public void e0() {
        d0(nc.m2298A().m2328m());
        b0("");
    }

    /* renamed from: y */
    public void m355y(long j) {
        this.f244A += j;
        this.f259y += j;
    }

    /* renamed from: z */
    public void m356z(long j) {
        this.f257w += j;
    }
}

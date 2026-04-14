package p000;

import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class li {

    /* renamed from: a */
    public boolean f2130a;

    /* renamed from: b */
    public String f2131b;

    /* renamed from: c */
    public int f2132c = 0;

    /* renamed from: d */
    public int f2133d = 0;

    /* renamed from: e */
    public int f2134e = 0;

    /* renamed from: f */
    public int f2135f = 0;

    /* renamed from: g */
    public long f2136g = 0;

    /* renamed from: h */
    public long f2137h = 0;

    /* renamed from: i */
    public boolean f2138i = false;

    /* renamed from: j */
    public boolean f2139j = true;

    public li(String str, boolean z) {
        this.f2130a = false;
        this.f2131b = null;
        this.f2131b = str;
        this.f2130a = z;
    }

    /* renamed from: a */
    public void m2120a() {
        int i = this.f2134e + 1;
        this.f2132c = i;
        this.f2133d = i;
    }

    /* renamed from: b */
    public void m2121b(int i) {
        this.f2135f = i;
    }

    /* renamed from: c */
    public void m2122c() {
        ee.m1062d().m1075n(m2126i(), m2123f());
        m2121b(1);
    }

    /* renamed from: d */
    public abstract String mo99d();

    /* renamed from: e */
    public abstract void mo100e(String str);

    /* renamed from: f */
    public String m2123f() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resource_type", this.f2131b);
            jSONObject.put("version_code", this.f2132c);
            jSONObject.put("other_version_code", this.f2133d);
            if (this.f2130a) {
                str = mo99d();
            } else {
                str = "->" + this.f2131b;
            }
            jSONObject.put("res_value", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: g */
    public String m2124g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", cj.m496z().m498B().m339K());
            jSONObject.put("resource_type", this.f2131b);
            jSONObject.put("version_code", this.f2132c);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: h */
    public String m2125h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", cj.m496z().m498B().m339K());
            jSONObject.put("resource_type", this.f2131b);
            jSONObject.put("version_code", this.f2132c);
            jSONObject.put("res_value", mo99d());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: i */
    public String m2126i() {
        return this.f2131b;
    }

    /* renamed from: j */
    public int m2127j() {
        return this.f2135f;
    }

    /* renamed from: k */
    public int m2128k() {
        return this.f2132c;
    }

    /* renamed from: l */
    public void m2129l() {
        try {
            try {
                String m1067f = ee.m1062d().m1067f(m2126i());
                this.f2137h = rd.m2851M().m2875O(this.f2131b + ".last_pull", 0L);
                this.f2136g = rd.m2851M().m2875O(this.f2131b + ".last_push", 0L);
                if (m1067f != null) {
                    JSONObject jSONObject = new JSONObject(m1067f);
                    this.f2132c = jSONObject.getInt("version_code");
                    String string = jSONObject.getString("res_value");
                    if (this.f2130a) {
                        mo100e(string);
                    }
                    this.f2133d = jSONObject.getInt("other_version_code");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } finally {
            this.f2135f = 1;
        }
    }

    /* renamed from: m */
    public void m2130m() {
        this.f2137h = System.currentTimeMillis();
        rd.m2851M().z0(this.f2131b + ".last_pull", this.f2137h);
    }

    /* renamed from: n */
    public void m2131n() {
        this.f2136g = System.currentTimeMillis();
        rd.m2851M().z0(this.f2131b + ".last_push", this.f2136g);
    }

    /* renamed from: o */
    public void m2132o() {
        String str = nc.m2298A().m2333r() + "/" + this.f2131b;
        try {
            try {
                if (qc.m2785l(str)) {
                    mo100e(cj.m496z().m506J(str));
                    qc.m2782i(str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f2135f = 1;
            this.f2138i = false;
            this.f2132c = this.f2133d;
        }
    }

    /* renamed from: p */
    public void m2133p() {
        this.f2132c++;
    }

    /* renamed from: q */
    public void m2134q() {
        this.f2138i = true;
    }

    /* renamed from: r */
    public void m2135r() {
        this.f2133d = 0;
        this.f2132c = 0;
    }

    /* renamed from: s */
    public final void m2136s(String str) {
        try {
            cj.m496z().m514R(nc.m2298A().m2333r() + "/" + this.f2131b, str);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m2137t(int i) {
        this.f2132c = i;
        this.f2133d = i;
    }

    /* renamed from: u */
    public void m2138u(String str) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("version_code");
            int i2 = jSONObject.getInt("status");
            if (this.f2135f == 2) {
                if (i2 == 2 || i2 == 1) {
                    if (this.f2133d < i) {
                        this.f2134e = i;
                        this.f2135f = 5;
                        if (this.f2130a) {
                            return;
                        }
                        string = jSONObject.getString("res_value");
                        m2136s(string);
                        return;
                    }
                } else if (i2 != 0) {
                    String string2 = jSONObject.getString("res_value");
                    this.f2133d = i;
                    if (!this.f2130a) {
                        m2136s(string2);
                        this.f2135f = 6;
                        return;
                    } else {
                        mo100e(string2);
                        this.f2132c = i;
                        this.f2135f = 1;
                    }
                }
                this.f2135f = 9;
                return;
            }
            if (this.f2135f == 13) {
                String string3 = jSONObject.getString("res_value");
                this.f2133d = i;
                mo100e(string3);
                this.f2132c = i;
            } else {
                if (this.f2135f != 7) {
                    return;
                }
                if (i2 == 6) {
                    if (this.f2132c <= this.f2133d || i <= this.f2133d) {
                        if (this.f2132c != this.f2133d || i <= this.f2133d) {
                            this.f2135f = 8;
                            return;
                        } else {
                            this.f2135f = 11;
                            this.f2134e = i;
                            return;
                        }
                    }
                    this.f2135f = 5;
                    this.f2134e = i;
                    if (this.f2130a) {
                        return;
                    }
                    string = jSONObject.getString("res_value");
                    m2136s(string);
                    return;
                }
                if (i2 == 5) {
                    this.f2134e = i;
                    this.f2135f = 11;
                    int i3 = this.f2132c;
                    int i4 = this.f2133d;
                    return;
                }
                this.f2132c = i;
                this.f2133d = i;
                this.f2134e = 0;
            }
            this.f2135f = 1;
        } catch (Exception e) {
            e.printStackTrace();
            this.f2135f = 1;
        }
    }

    /* renamed from: v */
    public void m2139v() {
        int i = this.f2134e;
        if (i == 0) {
            i = this.f2132c;
        }
        this.f2132c = i + 1;
        this.f2133d = this.f2132c;
    }

    /* renamed from: w */
    public void m2140w() {
        int i = this.f2134e - 1;
        this.f2132c = i;
        this.f2133d = i;
    }

    /* renamed from: x */
    public boolean m2141x() {
        return qc.m2785l(nc.m2298A().m2333r() + "/" + this.f2131b);
    }
}

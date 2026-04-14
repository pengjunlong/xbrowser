package p000;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class tc {
    /* renamed from: a */
    public static boolean m3085a(JSONObject jSONObject, String str) {
        return m3086b(jSONObject, str, false);
    }

    /* renamed from: b */
    public static boolean m3086b(JSONObject jSONObject, String str, boolean z) {
        try {
            return jSONObject.getBoolean(str);
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: c */
    public static int m3087c(JSONObject jSONObject, String str) {
        return m3088d(jSONObject, str, -1);
    }

    /* renamed from: d */
    public static int m3088d(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    /* renamed from: e */
    public static JSONObject m3089e(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getJSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static long m3090f(JSONObject jSONObject, String str) {
        return m3091g(jSONObject, str, -1L);
    }

    /* renamed from: g */
    public static long m3091g(JSONObject jSONObject, String str, long j) {
        try {
            return jSONObject.getLong(str);
        } catch (Exception unused) {
            return j;
        }
    }

    /* renamed from: h */
    public static String m3092h(JSONObject jSONObject, String str) {
        return m3093i(jSONObject, str, null);
    }

    /* renamed from: i */
    public static String m3093i(JSONObject jSONObject, String str, String str2) {
        String string;
        try {
            string = jSONObject.getString(str);
        } catch (Exception unused) {
        }
        return !TextUtils.isEmpty(string) ? string : str2;
    }
}

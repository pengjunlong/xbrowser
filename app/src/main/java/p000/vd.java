package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class vd {

    /* renamed from: a */
    public static vd f3250a;

    /* renamed from: c */
    public static vd m3309c() {
        if (f3250a == null) {
            f3250a = new vd();
        }
        return f3250a;
    }

    /* renamed from: a */
    public String m3310a(String str) {
        Bitmap m3312d = m3312d(sc.m3006w(str));
        if (m3312d == null) {
            m3312d = BitmapFactory.decodeResource(BrowserActivity.M0().getResources(), R.drawable.ic_earth);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m3312d.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("data:image/png;base64,");
        stringBuffer.append(Base64.encodeToString(byteArray, 0));
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public String m3311b(String str) {
        return ee.m1062d().m1063a(ee.m1062d().m1063a(str, 0), 1);
    }

    /* renamed from: d */
    public Bitmap m3312d(String str) {
        return ic.m1611d().m1616f(ee.m1062d().m1063a(str, 1));
    }

    /* renamed from: e */
    public Drawable m3313e(String str, String str2, int i) {
        Drawable m3316h = m3316h(str, i);
        if (m3316h == null) {
            m3316h = m3316h(str2, i);
        }
        return m3316h == null ? m3315g(str2, i) : m3316h;
    }

    /* renamed from: f */
    public Drawable m3314f(String str, float f, int i) {
        return ic.m1611d().m1618h(ee.m1062d().m1063a(str, 1), f, i);
    }

    /* renamed from: g */
    public Drawable m3315g(String str, int i) {
        return m3314f(str, 1.0f, i);
    }

    /* renamed from: h */
    public Drawable m3316h(String str, int i) {
        return ic.m1611d().m1618h(ee.m1062d().m1063a(str, 9), 1.0f, i);
    }

    /* renamed from: i */
    public Drawable m3317i(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.equals("x:history") ? context.getResources().getDrawable(R.drawable.ic_fav_history) : str.equals("x:home") ? context.getResources().getDrawable(R.drawable.ic_fav_home) : str.equals("x:settings") ? context.getResources().getDrawable(R.drawable.ic_setting) : str.equals("x:dl") ? context.getResources().getDrawable(R.drawable.ic_fav_download) : str.equals("x:bookmark") ? context.getResources().getDrawable(R.drawable.ic_fav_bookmark) : m3315g(str, 2);
    }
}

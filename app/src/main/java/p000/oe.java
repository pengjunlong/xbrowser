package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class oe {

    /* renamed from: d */
    public static oe f2485d;

    /* renamed from: a */
    public SharedPreferences f2486a = null;

    /* renamed from: b */
    public BrowserActivity f2487b = null;

    /* renamed from: c */
    public HashMap<String, fh> f2488c = new HashMap<>();

    /* renamed from: oe$a */
    public class DialogC0494a extends nf {
        public DialogC0494a(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            oe.this.f2487b.i1("x:addon", true, 0);
        }
    }

    /* renamed from: oe$b */
    public class DialogC0495b extends nf {
        public DialogC0495b(Context context) {
            super(context);
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            oe.this.f2487b.i1("x:addon", true, 0);
        }
    }

    /* renamed from: g */
    public static oe m2550g() {
        if (f2485d == null) {
            f2485d = new oe();
        }
        return f2485d;
    }

    /* renamed from: a */
    public final void m2551a(JSONArray jSONArray, fh fhVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("addon_id", fhVar.f1323c);
        jSONObject.put("title", fhVar.f1321a);
        jSONObject.put("intro", fhVar.f1322b);
        jSONObject.put("addon_type", fhVar.f1326f);
        jSONObject.put("installed", fhVar.f1327g);
        jSONObject.put("versioncode", fhVar.f1324d);
        jSONArray.put(jSONObject);
    }

    /* renamed from: b */
    public boolean m2552b(String str) {
        return m2561l(str) && m2560k(str);
    }

    /* renamed from: c */
    public void m2553c(String str) {
        String string = this.f2487b.getString(R.string.toast_addon_disabled);
        fh fhVar = this.f2488c.get(str);
        if (fhVar != null) {
            Toast.makeText(this.f2487b, String.format(string, fhVar.f1321a), 0).show();
            this.f2486a.edit().putBoolean(str + ".active", false).apply();
            if (str.equals(rd.m2851M().m2879T("bind_default_downloader", ""))) {
                rd.m2851M().A0("bind_default_downloader", "");
            }
        }
    }

    /* renamed from: d */
    public void m2554d(String str) {
        String string = this.f2487b.getString(R.string.toast_addon_enabled);
        fh fhVar = this.f2488c.get(str);
        if (fhVar != null) {
            Toast.makeText(this.f2487b, String.format(string, fhVar.f1321a), 0).show();
            this.f2486a.edit().putBoolean(str + ".active", true).apply();
        }
    }

    /* renamed from: e */
    public fh m2555e(String str) {
        return this.f2488c.get(str);
    }

    /* renamed from: f */
    public String m2556f(int i) {
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, fh>> it = this.f2488c.entrySet().iterator();
        while (it.hasNext()) {
            try {
                fh value = it.next().getValue();
                if (m2561l(value.f1323c)) {
                    value.f1327g = true;
                } else {
                    value.f1327g = false;
                }
                if ((i == 0 && !value.f1328h) || (i == 1 && value.f1327g)) {
                    m2551a(jSONArray, value);
                }
            } catch (Exception unused) {
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: h */
    public void m2557h(BrowserActivity browserActivity) {
        this.f2487b = browserActivity;
        this.f2486a = browserActivity.getSharedPreferences("addon", 0);
        m2558i();
    }

    /* renamed from: i */
    public final void m2558i() {
        fh fhVar;
        fh fhVar2 = new fh();
        if (nc.m2298A().m2312O()) {
            fhVar2.f1323c = "com.dv.adm";
            fhVar2.f1325e = true;
        } else {
            fhVar2.f1323c = "com.dv.adm.pay";
            fhVar2.f1325e = false;
        }
        fhVar2.f1326f = 0;
        fhVar2.f1321a = this.f2487b.getString(R.string.addon_adm_title);
        fhVar2.f1322b = this.f2487b.getString(R.string.addon_adm_intro);
        this.f2488c.put(fhVar2.f1323c, fhVar2);
        fh fhVar3 = new fh();
        if (nc.m2298A().m2312O()) {
            fhVar3.f1323c = "idm.internet.download.manager";
        } else {
            fhVar3.f1323c = "idm.internet.download.manager.plus";
        }
        fhVar3.f1325e = true;
        fhVar3.f1326f = 0;
        fhVar3.f1321a = this.f2487b.getString(R.string.addon_idm_title);
        fhVar3.f1322b = this.f2487b.getString(R.string.addon_idm_intro);
        this.f2488c.put(fhVar3.f1323c, fhVar3);
        if (nc.m2298A().m2312O()) {
            fh fhVar4 = new fh();
            fhVar4.f1323c = "idm.internet.download.manager.plus";
            fhVar4.f1325e = true;
            fhVar4.f1326f = 0;
            fhVar4.f1321a = this.f2487b.getString(R.string.addon_idm_title);
            fhVar4.f1322b = this.f2487b.getString(R.string.addon_idm_intro);
            fhVar4.f1328h = true;
            this.f2488c.put(fhVar4.f1323c, fhVar4);
            fhVar = new fh();
            fhVar.f1323c = "com.dv.adm.pay";
        } else {
            fh fhVar5 = new fh();
            fhVar5.f1323c = "idm.internet.download.manager";
            fhVar5.f1325e = true;
            fhVar5.f1326f = 0;
            fhVar5.f1321a = this.f2487b.getString(R.string.addon_idm_title);
            fhVar5.f1322b = this.f2487b.getString(R.string.addon_idm_intro);
            fhVar5.f1328h = true;
            this.f2488c.put(fhVar5.f1323c, fhVar5);
            fhVar = new fh();
            fhVar.f1323c = "com.dv.adm";
        }
        fhVar.f1325e = true;
        fhVar.f1326f = 0;
        fhVar.f1321a = this.f2487b.getString(R.string.addon_adm_title);
        fhVar.f1322b = this.f2487b.getString(R.string.addon_adm_intro);
        fhVar.f1328h = true;
        this.f2488c.put(fhVar.f1323c, fhVar);
        fh fhVar6 = new fh();
        fhVar6.f1323c = nc.m2298A().m2312O() ? "com.x.addon.qrscan.play" : "com.x.addon.qrscan";
        fhVar6.f1326f = 0;
        fhVar6.f1325e = false;
        fhVar6.f1321a = this.f2487b.getString(R.string.addon_qrcode_title);
        fhVar6.f1322b = this.f2487b.getString(R.string.addon_qrcode_intro);
        this.f2488c.put(fhVar6.f1323c, fhVar6);
        if (nc.m2298A().m2312O()) {
            fhVar6.f1325e = true;
        }
        if (nc.m2298A().m2310M() && !nc.m2298A().m2312O()) {
            fh fhVar7 = new fh();
            fhVar7.f1323c = "com.x.addon.wechatshare";
            fhVar7.f1321a = this.f2487b.getString(R.string.addon_wechat_share_title);
            fhVar7.f1322b = this.f2487b.getString(R.string.addon_wechat_share_intro);
            fhVar7.f1325e = false;
            this.f2488c.put(fhVar7.f1323c, fhVar7);
        }
        fh fhVar8 = new fh();
        fhVar8.f1323c = "com.x.addon.cast";
        fhVar8.f1321a = this.f2487b.getString(R.string.addon_cast_title);
        fhVar8.f1322b = this.f2487b.getString(R.string.addon_cast_intro);
        if (nc.m2298A().m2312O()) {
            fhVar8.f1325e = true;
        } else {
            fhVar8.f1325e = false;
        }
        this.f2488c.put(fhVar8.f1323c, fhVar8);
    }

    /* renamed from: j */
    public void m2559j(String str) {
        String str2;
        StringBuilder sb;
        fh fhVar = this.f2488c.get(str);
        if (fhVar == null) {
            Toast.makeText(this.f2487b, "invalid addon id:" + str, 0).show();
        }
        int i = fhVar.f1326f;
        if (i != 0) {
            if (i == 1) {
                ee.m1062d().m1063a(str, 5);
                return;
            }
            return;
        }
        if (!fhVar.f1325e) {
            sb = new StringBuilder();
            sb.append(ee.m1062d().m1063a(str, 4));
            str = "?open=true";
        } else {
            if (nc.m2298A().m2312O()) {
                str2 = str.equals("com.x.addon.cast") ? nc.m2298A().m2310M() ? "https://www.xbext.com/docs/video-cast-for-google-play/" : "https://en.xbext.com/docs/video-cast-for-google-play/" : "market://details?id=" + str;
                this.f2487b.f1(str2);
            }
            sb = new StringBuilder();
            sb.append("http://www.coolapk.com/apk/");
        }
        sb.append(str);
        str2 = sb.toString();
        this.f2487b.f1(str2);
    }

    /* renamed from: k */
    public boolean m2560k(String str) {
        return this.f2486a.getBoolean(str + ".active", true);
    }

    /* renamed from: l */
    public boolean m2561l(String str) {
        boolean z = false;
        try {
            PackageInfo packageInfo = this.f2487b.getPackageManager().getPackageInfo(str, 8192);
            if (packageInfo != null) {
                z = true;
                fh fhVar = this.f2488c.get(str);
                if (fhVar != null) {
                    fhVar.f1324d = packageInfo.versionCode;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return z;
    }

    /* renamed from: m */
    public void m2562m(String str) {
        if (!m2550g().m2552b("com.x.addon.cast")) {
            new DialogC0494a(this.f2487b).m2364d(this.f2487b.getString(R.string.dlg_title_installation_addon), this.f2487b.getString(R.string.dlg_text_video_cast_addon_required));
            return;
        }
        try {
            Intent intent = new Intent("com.x.addon.VIDEO_CAST");
            intent.addCategory("x.category.addon");
            intent.putExtra("media_url", str);
            this.f2487b.startActivity(intent);
        } catch (Exception unused) {
            Toast.makeText(this.f2487b, "Launch video cast failed", 0).show();
        }
    }

    /* renamed from: n */
    public void m2563n() {
        if (!m2550g().m2552b("com.x.addon.qrscan") && !m2550g().m2552b("com.x.addon.qrscan.play")) {
            new DialogC0495b(this.f2487b).m2364d(this.f2487b.getString(R.string.dlg_title_installation_addon), this.f2487b.getString(R.string.dlg_text_qrcode_addon_required));
            return;
        }
        fh fhVar = this.f2488c.get("com.x.addon.qrscan");
        if (fhVar == null) {
            fhVar = this.f2488c.get("com.x.addon.qrscan.play");
        }
        if (fhVar != null && fhVar.f1324d < 11) {
            sd.m3007a().m3014h(31);
        }
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addCategory("x.category.addon");
        this.f2487b.startActivityForResult(intent, 71);
    }

    /* renamed from: o */
    public void m2564o(String str) {
        this.f2487b.startActivity(new Intent("android.intent.action.DELETE", Uri.parse("package:" + str)));
    }
}

package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.File;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ud {

    /* renamed from: d */
    public static ud f3179d;

    /* renamed from: a */
    public BrowserActivity f3180a = null;

    /* renamed from: b */
    public boolean f3181b = false;

    /* renamed from: c */
    public String f3182c = null;

    /* renamed from: ud$a */
    public class DialogC0634a extends nf {

        /* renamed from: e */
        public final /* synthetic */ String f3183e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogC0634a(Context context, String str) {
            super(context);
            this.f3183e = str;
        }

        @Override // p000.nf
        /* renamed from: b */
        public void mo532b() {
        }

        @Override // p000.nf
        /* renamed from: c */
        public void mo533c() {
            qc.m2781h(new File(this.f3183e));
            String m2537n = oc.m2537n(this.f3183e);
            ud.this.f3180a.m666Z("native_call_delete_node_by_id(\"" + m2537n + "\")");
        }
    }

    /* renamed from: ud$b */
    public class RunnableC0635b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3185a;

        public RunnableC0635b(String str) {
            this.f3185a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ud.this.f3180a.f1("file://" + this.f3185a);
        }
    }

    /* renamed from: ud$c */
    public class C0636c implements Comparator<kh> {
        public C0636c(ud udVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(kh khVar, kh khVar2) {
            long j = khVar2.f2025c;
            long j2 = khVar.f2025c;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }
    }

    /* renamed from: ud$d */
    public class C0637d implements Comparator<kh> {
        public C0637d(ud udVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(kh khVar, kh khVar2) {
            return nc.m2298A().m2310M() ? Collator.getInstance(Locale.CHINESE).compare(khVar.f2023a, khVar2.f2023a) : khVar.f2023a.compareTo(khVar2.f2023a);
        }
    }

    /* renamed from: e */
    public static ud m3191e() {
        if (f3179d == null) {
            f3179d = new ud();
        }
        return f3179d;
    }

    /* renamed from: a */
    public void m3192a(String str) {
        this.f3182c = str;
    }

    /* renamed from: b */
    public void m3193b(String str) {
        this.f3181b = true;
        String str2 = this.f3182c;
        if (str2 != null) {
            String m2537n = oc.m2537n(str2);
            this.f3180a.m666Z("native_call_set_cut_sate(\"" + m2537n + "\",false)");
        }
        this.f3182c = str;
        String m2537n2 = oc.m2537n(str);
        this.f3180a.m666Z("native_call_set_cut_sate(\"" + m2537n2 + "\",true)");
    }

    /* renamed from: c */
    public void m3194c(String str) {
        boolean isDirectory = new File(str).isDirectory();
        if (isDirectory) {
            if (isDirectory) {
                new DialogC0634a(this.f3180a, str).m2364d(this.f3180a.getString(R.string.dlg_remove_dir_title), this.f3180a.getString(R.string.dlg_remove_dir_confirm));
                return;
            }
            return;
        }
        qc.m2782i(str);
        String m2537n = oc.m2537n(str);
        this.f3180a.m666Z("native_call_delete_node_by_id(\"" + m2537n + "\")");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5 A[Catch: Exception -> 0x0130, LOOP:1: B:34:0x00cf->B:36:0x00d5, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0130, blocks: (B:7:0x0016, B:11:0x0027, B:14:0x002f, B:16:0x0051, B:18:0x0059, B:20:0x0061, B:23:0x0071, B:26:0x006d, B:25:0x009d, B:29:0x00a0, B:31:0x00a8, B:32:0x00b4, B:33:0x00cb, B:34:0x00cf, B:36:0x00d5, B:39:0x00b8, B:41:0x00c0, B:42:0x00c6), top: B:6:0x0016 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m3195d(String str, String str2) {
        Comparator c0637d;
        Iterator it;
        String externalStorageState = Environment.getExternalStorageState();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        if (externalStorageState.equals("mounted")) {
            try {
                File externalFilesDir = this.f3180a.getExternalFilesDir("");
                if (TextUtils.isEmpty(str)) {
                    str = "/";
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = "default";
                }
                File file = new File(externalFilesDir.getAbsolutePath() + "/" + str);
                if (file.listFiles().length > 0) {
                    for (File file2 : file.listFiles()) {
                        if (!file2.isHidden()) {
                            String name = file2.getName();
                            int m2786m = file2.isDirectory() ? 1 : qc.m2786m(name);
                            kh khVar = new kh();
                            khVar.f2023a = name;
                            khVar.f2027e = m2786m;
                            khVar.f2024b = file + "/" + name;
                            khVar.f2025c = file2.lastModified();
                            khVar.f2026d = file2.length();
                            arrayList.add(khVar);
                        }
                    }
                }
                if (str2.equals("date")) {
                    c0637d = new C0636c(this);
                    System.setProperty("java.util.Arrays.useLegacyMergeSort", "true");
                } else if (str2.equals("name")) {
                    c0637d = new C0637d(this);
                } else {
                    str2.equals("type");
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        kh khVar2 = (kh) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", oc.m2537n(khVar2.f2024b));
                        jSONObject.put("file_name", khVar2.f2023a);
                        jSONObject.put("file_type", khVar2.f2027e);
                        jSONObject.put("full_name", khVar2.f2024b);
                        jSONObject.put("modify", khVar2.f2025c);
                        jSONObject.put("file_info", oc.m2539p(khVar2.f2025c) + "   " + oc.m2535l(khVar2.f2026d));
                        jSONArray.put(jSONObject);
                    }
                }
                Collections.sort(arrayList, c0637d);
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: f */
    public void m3196f(BrowserActivity browserActivity) {
        this.f3180a = browserActivity;
    }

    /* renamed from: g */
    public boolean m3197g() {
        return this.f3182c != null;
    }

    /* renamed from: h */
    public void m3198h(String str) {
        xf xfVar = new xf(this.f3180a);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
            externalStorageDirectory = this.f3180a.getExternalFilesDir("");
        }
        xfVar.m3540b(externalStorageDirectory + File.separator + str);
    }

    /* renamed from: i */
    public void m3199i(Uri uri, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(1);
        intent.setDataAndType(uri, str);
        this.f3180a.startActivity(intent);
    }

    /* renamed from: j */
    public void m3200j(String str) {
        m3201k(str, null);
    }

    /* renamed from: k */
    public void m3201k(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = sc.m2994k(str);
        }
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.f3180a, "Unknown file type", 0).show();
            return;
        }
        if (str2.equals("message/rfc822") || str2.equals("text/html") || str2.equals("text/plain") || str2.startsWith("image/")) {
            this.f3180a.runOnUiThread(new RunnableC0635b(str));
        } else {
            this.f3180a.startActivity(qc.m2779f(this.f3180a, str));
        }
    }

    /* renamed from: l */
    public void m3202l(String str, int i) {
        String m2784k = qc.m2784k(this.f3182c);
        String str2 = str + "/" + m2784k;
        if (str2.equals(this.f3182c) && this.f3181b) {
            return;
        }
        if (qc.m2785l(str2)) {
            str2 = str + "/" + qc.m2792s(m2784k, "copy");
        }
        try {
            try {
                File file = new File(this.f3182c);
                File file2 = new File(str2);
                boolean isDirectory = file.isDirectory();
                if (isDirectory) {
                    qc.m2778e(file, file2);
                } else {
                    qc.m2776c(file, file2);
                }
                int m2786m = qc.m2786m(str2);
                String str3 = oc.m2539p(file2.lastModified()) + "   " + oc.m2535l(file2.length());
                String m2784k2 = qc.m2784k(str2);
                if (i == 0) {
                    String m3376e = wc.m3376e(str2);
                    this.f3180a.m666Z("native_call_add_file_node(\"" + m3376e + "\",\"" + str2 + "\"," + (isDirectory ? 1 : 0) + "," + m2786m + ",\"" + m2784k2 + "\",\"" + str3 + "\")");
                }
                if (this.f3181b) {
                    if (isDirectory) {
                        qc.m2781h(file);
                    } else {
                        qc.m2782i(this.f3182c);
                    }
                    String m3376e2 = wc.m3376e(this.f3182c);
                    this.f3180a.m666Z("native_call_delete_node_by_id(\"" + m3376e2 + "\")");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f3182c = null;
            this.f3181b = false;
        }
    }

    /* renamed from: m */
    public void m3203m(String str) {
        new tf(this.f3180a).m3132b(str);
    }
}

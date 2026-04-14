package p000;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.nk;

/* loaded from: classes.dex */
public class cj {

    /* renamed from: i */
    public static cj f359i;

    /* renamed from: d */
    public bj f363d;

    /* renamed from: a */
    public Context f360a = null;

    /* renamed from: b */
    public String f361b = null;

    /* renamed from: c */
    public lk f362c = null;

    /* renamed from: e */
    public boolean f364e = true;

    /* renamed from: f */
    public String f365f = null;

    /* renamed from: g */
    public HashMap<String, String> f366g = new HashMap<>();

    /* renamed from: h */
    public int f367h = 1;

    /* renamed from: cj$a */
    public class C0086a implements MessageBoxBase.InterfaceC0102b {
        public C0086a(cj cjVar) {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: a */
        public void mo473a() {
            qi.m2813d().m2817e(5);
            BrowserActivity.M0().c1();
            cj.m496z().m498B().m343O();
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        /* renamed from: b */
        public void mo474b() {
        }

        @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
        public void onDismiss() {
            cj.m496z().m498B().m342N();
            hb.m1460g().mo1465e("review_message_bar_show_times");
        }
    }

    /* renamed from: cj$b */
    public class C0087b implements uj {
        public C0087b() {
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            if (cj.this.f367h > 0) {
                cj cjVar = cj.this;
                cjVar.m528v(cjVar.m531y());
                cj.m489b(cj.this);
            }
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (pkVar.m2705n() != 200) {
                if (cj.this.f367h > 0) {
                    cj cjVar = cj.this;
                    cjVar.m528v(cjVar.m531y());
                    cj.m489b(cj.this);
                    return;
                }
                return;
            }
            if (m2707p == null || m2707p.indexOf("image/") < 0) {
                return;
            }
            try {
                try {
                    qc.m2797x(pkVar.m2702k().m2825L(), ee.m1062d().m1063a(cj.this.m498B().m339K(), 1));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: cj$c */
    public class C0088c implements MessageQueue.IdleHandler {
        public C0088c() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            rd.m2851M().f2809J = true;
            rd.m2851M().w0("limit_xproxy_flow", true);
            long m333E = cj.this.f363d.m333E();
            if (m333E > 0) {
                cj.this.f363d.a0(m333E);
            }
            cj.this.f363d.m352X(0L);
            cj.this.f363d.c0(0L);
            cj.this.f363d.a0(0L);
            cj.this.f363d.m354Z(524288000L);
            return false;
        }
    }

    /* renamed from: cj$d */
    public class RunnableC0089d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f370a;

        /* renamed from: cj$d$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(cj.this.f360a, R.string.toast_restore_finished, 0).show();
                BrowserActivity.M0().l0().m2075p().mo813g();
            }
        }

        public RunnableC0089d(boolean z) {
            this.f370a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                cj.this.m509M("quick_access.dat", "syncable_quick_access");
                cj.this.m509M("bookmark.dat", "syncable_bookmark");
                cj.this.m509M("ad_rule.dat", "syncable_ad_rule");
                cj.this.m509M("ap_hosts.dat", "syncable_host");
                cj.this.m509M("history.dat", "syncable_history");
                cj.this.m509M("settings.dat", "syncable_setting");
                cj.this.m509M("main_menu.dat", "syncable_menu");
                cj.this.m509M("tool_menu.dat", "syncable_tool_menu");
                cj.this.m509M("context_menu.dat", "syncable_context_menu");
                cj.this.m509M("user_scripts.dat", "syncable_user_script");
                xd.m3515i().m3533s();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.f370a) {
                BrowserActivity.M0().runOnUiThread(new a());
            }
        }
    }

    /* renamed from: cj$e */
    public class RunnableC0090e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f373a;

        /* renamed from: cj$e$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                cj.this.f360a.getString(R.string.toast_backup_user_data);
                boolean z = cj.this.f364e;
            }
        }

        public RunnableC0090e(boolean z) {
            this.f373a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                cj.this.m515i("quick_access.dat", "syncable_quick_access");
                cj.this.m515i("bookmark.dat", "syncable_bookmark");
                cj.this.m515i("ad_rule.dat", "syncable_ad_rule");
                cj.this.m515i("ap_hosts.dat", "syncable_host");
                cj.this.m515i("history.dat", "syncable_history");
                cj.this.m515i("settings.dat", "syncable_setting");
                cj.this.m515i("main_menu.dat", "syncable_menu");
                cj.this.m515i("tool_menu.dat", "syncable_tool_menu");
                cj.this.m515i("context_menu.dat", "syncable_context_menu");
                cj.this.m515i("user_scripts.dat", "syncable_user_script");
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (!this.f373a) {
                cj.this.m517k("last");
            } else {
                cj.this.m516j();
                BrowserActivity.M0().runOnUiThread(new a());
            }
        }
    }

    /* renamed from: cj$f */
    public class RunnableC0091f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f376a;

        /* renamed from: b */
        public final /* synthetic */ String f377b;

        /* renamed from: c */
        public final /* synthetic */ String f378c;

        /* renamed from: cj$f$a */
        public class a implements Runnable {

            /* renamed from: cj$f$a$a, reason: collision with other inner class name */
            public class DialogC0787a extends nf {
                public DialogC0787a(Context context, int i) {
                    super(context, i);
                }

                @Override // p000.nf
                /* renamed from: b */
                public void mo532b() {
                }

                @Override // p000.nf
                /* renamed from: c */
                public void mo533c() {
                    oc.m2517O(BrowserActivity.M0(), RunnableC0091f.this.f376a);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DialogC0787a dialogC0787a = new DialogC0787a(BrowserActivity.M0(), 2);
                RunnableC0091f runnableC0091f = RunnableC0091f.this;
                String str = runnableC0091f.f376a;
                if (cj.this.f364e) {
                    str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/" + cj.this.f360a.getPackageName() + "/" + RunnableC0091f.this.f378c;
                }
                dialogC0787a.m2364d(cj.this.f360a.getString(R.string.dlg_title_backup_user_data), String.format(cj.this.f360a.getString(R.string.toast_backup_user_data), str));
            }
        }

        public RunnableC0091f(String str, String str2, String str3) {
            this.f376a = str;
            this.f377b = str2;
            this.f378c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(nc.m2298A().m2333r());
            File file2 = new File(nc.m2298A().m2336u());
            File file3 = new File(nc.m2298A().m2338w());
            File file4 = new File(nc.m2298A().m2337v());
            if (qc.m2785l(file.getAbsolutePath() + "/.backup")) {
                qc.m2782i(file.getAbsolutePath() + "/.backup");
            }
            boolean m3514e = xc.m3514e(new File[]{file, file2, file3, file4}, this.f376a);
            cj.this.f364e = true;
            if (!this.f377b.equals("last")) {
                if (m3514e && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                    Context context = cj.this.f360a;
                    Uri m2533j = oc.m2533j(context, this.f378c, "application/octet-stream", context.getPackageName());
                    if (m2533j != null) {
                        oc.m2528e(cj.this.f360a, this.f376a, m2533j);
                        cj.this.f364e = true;
                    }
                }
                BrowserActivity.M0().runOnUiThread(new a());
                return;
            }
            if (!m3514e || Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy()) {
                return;
            }
            Context context2 = cj.this.f360a;
            Uri m2533j2 = oc.m2533j(context2, this.f378c, "application/octet-stream", context2.getPackageName());
            if (m2533j2 == null) {
                oc.m2533j(cj.this.f360a, cj.this.f360a.getPackageName() + "-" + this.f378c, "application/octet-stream", cj.this.f360a.getPackageName());
            }
            if (m2533j2 != null) {
                String m2879T = rd.m2851M().m2879T("last_backup_uri", "");
                if (!TextUtils.isEmpty(m2879T)) {
                    cj.this.f360a.getContentResolver().delete(Uri.parse(m2879T), null, null);
                }
                oc.m2528e(cj.this.f360a, this.f376a, m2533j2);
                cj.this.f364e = true;
                rd.m2851M().A0("last_backup_uri", m2533j2.toString());
            }
        }
    }

    /* renamed from: cj$g */
    public class RunnableC0092g implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f382a;

        public RunnableC0092g(String str) {
            this.f382a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (xc.m3513d(nc.m2298A().m2339x(), this.f382a)) {
                cj.this.m510N(true);
            } else {
                Toast.makeText(cj.this.f360a, "extract backup file failed", 0).show();
            }
        }
    }

    /* renamed from: cj$h */
    public class RunnableC0093h implements Runnable {
        public RunnableC0093h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean m350V = cj.this.m498B().m350V();
            if (!rd.m2851M().m2879T("show_ranking_message_bar", "true").equals("true") || m350V) {
                return;
            }
            cj.this.m511O();
        }
    }

    /* renamed from: cj$i */
    public class C0094i implements uj {

        /* renamed from: a */
        public final /* synthetic */ boolean f385a;

        /* renamed from: cj$i$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f387a;

            /* renamed from: cj$i$a$a, reason: collision with other inner class name */
            public class C0788a implements MessageBoxBase.InterfaceC0102b {
                public C0788a(a aVar) {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: a */
                public void mo473a() {
                    BrowserActivity.M0().i1(he.m1471k().m1479f(), true, 0);
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: b */
                public void mo474b() {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                public void onDismiss() {
                }
            }

            public a(String str) {
                this.f387a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                dd.m965b().m973i(BrowserActivity.M0().v0(), String.format(cj.this.f360a.getString(R.string.message_found_new_version), this.f387a), cj.this.f360a.getString(R.string.btn_text_check), new C0788a(this), false);
                rd.m2851M().A0("last_update_version", this.f387a);
            }
        }

        /* renamed from: cj$i$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(cj.this.f360a, R.string.toast_is_latest_version, 1).show();
            }
        }

        public C0094i(boolean z) {
            this.f385a = z;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null || m2707p.indexOf("application/json") < 0) {
                Log.e("sync-resource", "not support mime:" + m2707p);
                return;
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject(pkVar.m2702k().m2827Q());
                    String string = jSONObject.getString("version");
                    cj.this.f365f = jSONObject.getString("download_url");
                    if ((nc.m2298A().m2309L() + "." + nc.m2298A().m2308K()).compareTo(string) < 0) {
                        if (rd.m2851M().m2879T("last_update_version", "").compareTo(string) < 0 || this.f385a) {
                            BrowserActivity.M0().runOnUiThread(new a(string));
                        }
                    } else if (this.f385a) {
                        BrowserActivity.M0().runOnUiThread(new b());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: cj$j */
    public class C0095j implements uj {
        public C0095j() {
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            iOException.printStackTrace();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null || !m2707p.equals("application/json")) {
                return;
            }
            try {
                try {
                    JSONArray jSONArray = new JSONArray(pkVar.m2702k().m2827Q());
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string = jSONObject.getString("event_id");
                        String replace = jSONObject.getString("created_at").replace("Z", "UTC");
                        cj.this.m500D(string, jSONObject.getString("event_param"), replace);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    public cj() {
        this.f363d = null;
        bj bjVar = (bj) zi.m3821k().m3825m("syncable_user_info");
        this.f363d = bjVar;
        if (bjVar == null) {
            throw new IllegalStateException("you must register user info first");
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m489b(cj cjVar) {
        int i = cjVar.f367h;
        cjVar.f367h = i - 1;
        return i;
    }

    /* renamed from: z */
    public static cj m496z() {
        if (f359i == null) {
            f359i = new cj();
        }
        return f359i;
    }

    /* renamed from: A */
    public String m497A() {
        return this.f365f;
    }

    /* renamed from: B */
    public bj m498B() {
        return this.f363d;
    }

    /* renamed from: C */
    public final String m499C() {
        return he.m1471k().m1478e() + "/" + (wc.m3376e(m498B().m339K().toLowerCase()) + ".png");
    }

    /* renamed from: D */
    public final void m500D(String str, String str2, String str3) {
        if (str.equals("event_share_link_visited")) {
            qi.m2813d().m2818f(12, str3);
        } else if (str.equals("event_exchange_code_costed")) {
            qi.m2813d().m2818f(14, str2);
        }
    }

    /* renamed from: E */
    public boolean m501E() {
        String m339K = this.f363d.m339K();
        return (TextUtils.isEmpty(m339K) || m339K.indexOf(64) <= 0 || m339K.equals(nc.m2298A().m2328m())) ? false : true;
    }

    /* renamed from: F */
    public void m502F(Context context) {
        this.f360a = context;
        this.f361b = nc.m2298A().m2333r();
        this.f362c = new lk();
        File file = new File(this.f361b);
        if (!file.exists()) {
            file.mkdirs();
        }
        qi.m2813d().m2821i(0, yi.class);
        qi.m2813d().m2821i(1, yi.class);
        qi.m2813d().m2821i(2, yi.class);
        qi.m2813d().m2821i(54, yi.class);
        qi.m2813d().m2821i(18, yi.class);
        qi.m2813d().m2821i(12, vi.class);
        qi.m2813d().m2821i(14, vi.class);
        qi.m2813d().m2821i(15, vi.class);
        qi.m2813d().m2821i(16, vi.class);
        qi.m2813d().m2821i(11, vi.class);
        qi.m2813d().m2821i(10, vi.class);
        qi.m2813d().m2821i(9, vi.class);
        qi.m2813d().m2821i(8, vi.class);
        qi.m2813d().m2821i(7, vi.class);
        qi.m2813d().m2821i(6, vi.class);
        qi.m2813d().m2821i(5, vi.class);
        qi.m2813d().m2821i(4, vi.class);
        qi.m2813d().m2821i(3, vi.class);
        qi.m2813d().m2821i(13, vi.class);
        qi.m2813d().m2821i(17, vi.class);
        qi.m2813d().m2821i(19, ni.class);
        qi.m2813d().m2821i(20, ni.class);
        qi.m2813d().m2821i(21, ni.class);
        qi.m2813d().m2821i(22, ni.class);
        qi.m2813d().m2821i(52, ni.class);
        qi.m2813d().m2821i(50, ri.class);
        qi.m2813d().m2821i(51, ri.class);
        qi.m2813d().m2821i(53, yi.class);
        m521o();
    }

    /* renamed from: G */
    public void m503G() {
        this.f366g.put("chengkai.me@gmail.com", "chengkai.me@gmail.com");
        this.f366g.put("1985980570@qq.com", "1985980570@qq.com");
        try {
            String m1063a = ee.m1062d().m1063a("privilege_user", 1002);
            if (m1063a != null) {
                JSONArray jSONArray = new JSONArray(m1063a);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    this.f366g.put(string, string);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m504H(int i, int i2, String str) {
        m505I(i, i2, str, System.currentTimeMillis());
    }

    /* renamed from: I */
    public void m505I(int i, int i2, String str, long j) {
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("event_type", Integer.valueOf(i));
            contentValues.put("event_id", Integer.valueOf(i2));
            contentValues.put("event_message", str);
            contentValues.put("create_at", Long.valueOf(j));
            writableDatabase.insert("event_log", null, contentValues);
        } catch (Exception unused) {
        }
    }

    /* renamed from: J */
    public String m506J(String str) {
        if (!qc.m2785l(str)) {
            str = str.replaceAll(".dat", ".bak");
        }
        byte[] m2795v = qc.m2795v(str);
        if (str.indexOf(".dat") > 0) {
            wc.m3372a(m2795v);
        }
        return new String(m2795v, "utf-8");
    }

    /* renamed from: K */
    public void m507K(String str) {
        if (str.indexOf(".xb") < 0) {
            Toast.makeText(this.f360a, "Please choose \"xxx.xb\" recovery file", 1).show();
        } else {
            Toast.makeText(this.f360a, R.string.toast_restore_user_data, 1).show();
            gc.m1272a(new RunnableC0092g(str));
        }
    }

    /* renamed from: L */
    public void m508L() {
        Looper.myQueue().addIdleHandler(new C0088c());
    }

    /* renamed from: M */
    public final void m509M(String str, String str2) {
        String m506J = m506J(nc.m2298A().m2333r() + "/" + str);
        li m3825m = zi.m3821k().m3825m(str2);
        if (m3825m != null) {
            m3825m.mo100e(m506J);
            m3825m.m2133p();
        }
    }

    /* renamed from: N */
    public void m510N(boolean z) {
        gc.m1272a(new RunnableC0089d(z));
    }

    /* renamed from: O */
    public void m511O() {
        String m2879T = rd.m2851M().m2879T("review_message", "");
        if (TextUtils.isEmpty(m2879T)) {
            m2879T = BrowserActivity.M0().getResources().getString(R.string.message_please_review);
        }
        dd.m965b().m973i(BrowserActivity.M0().v0(), m2879T, BrowserActivity.M0().getResources().getString(R.string.btn_text_ranking), new C0086a(this), true);
    }

    /* renamed from: P */
    public void m512P() {
        this.f363d.e0();
    }

    /* renamed from: Q */
    public final void m513Q(SQLiteDatabase sQLiteDatabase, StringBuffer stringBuffer, String str) {
        int i = 0;
        String[] strArr = {str};
        Log.i("export-html", "selection:parent = ?");
        Log.i("export-html", "path:" + str);
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.query("bookmark", th.f3087b, "parent = ?", strArr, null, null, null);
                if (cursor != null && cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(cursor.getColumnIndex("title"));
                        String string2 = cursor.getString(cursor.getColumnIndex("url"));
                        if (cursor.getInt(cursor.getColumnIndex("type")) == 1) {
                            stringBuffer.append("<DT>");
                            stringBuffer.append("<H3>");
                            stringBuffer.append(string);
                            stringBuffer.append("</H3>\n");
                            stringBuffer.append("<DL>\n");
                            m513Q(sQLiteDatabase, stringBuffer, string2);
                            stringBuffer.append("</DL>\n");
                        } else {
                            stringBuffer.append("<DT>");
                            stringBuffer.append("<A HREF=\"" + string2 + "\">");
                            stringBuffer.append(string);
                            stringBuffer.append("</A>");
                        }
                        stringBuffer.append("</DT>\n");
                        stringBuffer.append("");
                        i++;
                        Log.i("export-html", "total record:" + i + " at:" + str);
                    } while (cursor.moveToNext());
                }
                if (cursor == null) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursor == null) {
                    return;
                }
            }
            cursor.close();
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: R */
    public void m514R(String str, String str2) {
        File file = new File(str);
        if (file.isDirectory() || file.getParentFile().isDirectory() || !file.getParentFile().mkdirs()) {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bytes = str2.getBytes("UTF-8");
            if (str.indexOf(".dat") > 0) {
                wc.m3374c(bytes);
            }
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.close();
        }
    }

    /* renamed from: i */
    public final void m515i(String str, String str2) {
        String str3 = nc.m2298A().m2333r() + "/" + str;
        li m3825m = zi.m3821k().m3825m(str2);
        if (m3825m != null) {
            m514R(str3, m3825m.mo99d());
        }
    }

    /* renamed from: j */
    public void m516j() {
        m517k(oc.m2540q(System.currentTimeMillis()));
    }

    /* renamed from: k */
    public void m517k(String str) {
        String m2335t = nc.m2298A().m2335t();
        File file = new File(m2335t);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = m2335t + "/" + (nc.m2298A().m2305H("alias", "xbrowser") + "_" + str + ".xb");
        gc.m1272a(new RunnableC0091f(str2, str, qc.m2784k(str2)));
    }

    /* renamed from: l */
    public void m518l(boolean z) {
        this.f364e = true;
        gc.m1272a(new RunnableC0090e(z));
    }

    /* renamed from: m */
    public void m519m(int i, String str, String str2, String str3) {
        try {
            if (!this.f363d.m339K().equals(str)) {
                this.f363d.d0(str);
                this.f363d.mo100e(str2);
                zi.m3821k().m3828p();
                this.f363d.m2137t(i);
                this.f363d.m2122c();
            }
            if (!TextUtils.isEmpty(str3)) {
                this.f363d.b0(str3);
            }
            m521o();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m520n(String str, String str2) {
        try {
            if (!this.f363d.m339K().equals(str)) {
                this.f363d.d0(str);
                zi.m3821k().m3828p();
                this.f363d.m2122c();
            }
            if (!TextUtils.isEmpty(str2)) {
                this.f363d.b0(str2);
            }
            m521o();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    public final void m521o() {
        ee.m1062d().m1063a(m498B().m339K(), 1);
        m528v(m499C());
    }

    /* renamed from: p */
    public void m522p() {
        BrowserActivity.M0().r0().postDelayed(new RunnableC0093h(), 10000L);
    }

    /* renamed from: q */
    public void m523q() {
        String str = he.m1471k().m1497y() + "?user_id=" + this.f363d.m339K();
        try {
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(str);
            this.f362c.m2170z(c0490b.m2397g()).m3137e(new C0095j());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: r */
    public void m524r() {
        int i = Calendar.getInstance().get(6);
        bj m498B = m496z().m498B();
        if (m498B.m334F() > 0 && i - m498B.m334F() == 1) {
            qi.m2813d().m2817e(3);
        }
        if (i - m498B.m334F() >= 1) {
            m498B.m351W();
        }
        m498B.m353Y(i);
    }

    /* renamed from: s */
    public void m525s() {
        boolean m2880U = rd.m2851M().m2880U("wait_for_try_app", false);
        String m2879T = rd.m2851M().m2879T("try_app_package", null);
        if (m496z().m498B().m349U() || !m2880U || m2879T == null || !oc.m2507E(this.f360a, m2879T)) {
            return;
        }
        qi.m2813d().m2817e(17);
    }

    /* renamed from: t */
    public void m526t(boolean z) {
        String m1480g = he.m1471k().m1480g();
        try {
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(m1480g);
            this.f362c.m2170z(c0490b.m2397g()).m3137e(new C0094i(z));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: u */
    public void m527u() {
        Uri m2533j;
        this.f364e = true;
        try {
            SQLiteDatabase readableDatabase = uh.s0().getReadableDatabase();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("<!DOCTYPE NETSCAPE-Bookmark-file-1>\n");
            stringBuffer.append("<META HTTP-EQUIV=\"Content-Type\" CONTENT=\"text/html; charset=UTF-8\">\n");
            stringBuffer.append("<TITLE>Bookmarks</TITLE>\n");
            stringBuffer.append("<H1>Bookmarks</H1>\n");
            stringBuffer.append("<DL>\n");
            m513Q(readableDatabase, stringBuffer, "/");
            stringBuffer.append("</DL>\n");
            String str = nc.m2298A().m2335t() + "/bookmark_" + oc.m2540q(System.currentTimeMillis()) + ".html";
            m514R(str, stringBuffer.toString());
            String m2784k = qc.m2784k(str);
            if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy() && (m2533j = oc.m2533j(this.f360a, m2784k, "text/html", "")) != null) {
                oc.m2528e(this.f360a, str, m2533j);
                this.f364e = true;
            }
            if (this.f364e) {
                str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/" + m2784k;
            }
            Toast.makeText(this.f360a, this.f360a.getResources().getString(R.string.toast_export_bookmark) + str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    public final void m528v(String str) {
        try {
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(str);
            this.f362c.m2170z(c0490b.m2397g()).m3137e(new C0087b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: w */
    public String m529w() {
        String str = nc.m2298A().m2310M() ? "zh" : "en";
        if (m501E()) {
            return he.m1471k().m1477d() + "/profile?token=" + this.f363d.m337I();
        }
        return he.m1471k().m1477d() + "/login?locale=" + str + "&device_id=" + nc.m2298A().m2328m() + "&token=" + this.f363d.m337I();
    }

    /* renamed from: x */
    public Drawable m530x() {
        return vd.m3309c().m3315g(m498B().m339K(), 0);
    }

    /* renamed from: y */
    public final String m531y() {
        return "https://secure.gravatar.com/avatar/" + (wc.m3376e(m498B().m339K().toLowerCase()) + ".png");
    }
}

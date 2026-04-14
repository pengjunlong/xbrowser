package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.nk;

/* loaded from: classes.dex */
public class id {

    /* renamed from: u */
    public static id f1736u;

    /* renamed from: a */
    public HashMap<String, String> f1737a = new HashMap<>();

    /* renamed from: b */
    public HashMap<String, String> f1738b = new HashMap<>();

    /* renamed from: c */
    public HashMap<String, ArrayList<String>> f1739c = new HashMap<>();

    /* renamed from: d */
    public HashMap<String, String> f1740d = new HashMap<>();

    /* renamed from: e */
    public ArrayList<C0388k> f1741e = new ArrayList<>(3);

    /* renamed from: f */
    public String f1742f = "";

    /* renamed from: g */
    public ArrayList<String> f1743g = new ArrayList<>(5);

    /* renamed from: h */
    public ArrayList<String> f1744h = new ArrayList<>(5);

    /* renamed from: i */
    public HashMap<String, String> f1745i = new HashMap<>();

    /* renamed from: j */
    public HashMap<String, String> f1746j = new HashMap<>();

    /* renamed from: k */
    public HashMap<String, Integer> f1747k = new HashMap<>();

    /* renamed from: l */
    public ArrayList<C0387j> f1748l = new ArrayList<>(2);

    /* renamed from: m */
    public String f1749m = null;

    /* renamed from: n */
    public int f1750n = 0;

    /* renamed from: o */
    public int f1751o = 0;

    /* renamed from: p */
    public ArrayList<String> f1752p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<String> f1753q = new ArrayList<>(3);

    /* renamed from: r */
    public boolean f1754r = false;

    /* renamed from: s */
    public BrowserActivity f1755s = null;

    /* renamed from: t */
    public int f1756t = 0;

    /* renamed from: id$a */
    public class RunnableC0378a implements Runnable {

        /* renamed from: id$a$a */
        public class a implements Comparator<C0387j> {
            public a(RunnableC0378a runnableC0378a) {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C0387j c0387j, C0387j c0387j2) {
                long j = c0387j.f1773e;
                long j2 = c0387j2.f1773e;
                if (j > j2) {
                    return 1;
                }
                return j == j2 ? 0 : -1;
            }
        }

        /* renamed from: id$a$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String o0 = id.this.f1755s.o0();
                if (TextUtils.isEmpty(o0) || !o0.startsWith("x:adb")) {
                    return;
                }
                id.this.f1755s.m666Z("native_call_update_rules(" + id.this.l0() + ")");
            }
        }

        public RunnableC0378a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Collections.sort(id.this.f1748l, new a(this));
                Iterator it = id.this.f1748l.iterator();
                while (it.hasNext()) {
                    C0387j c0387j = (C0387j) it.next();
                    if (c0387j.f1776h != 3) {
                        if (TextUtils.isEmpty(c0387j.f1770b) || !qc.m2785l(c0387j.f1770b)) {
                            id.this.m1655S(c0387j);
                        } else {
                            id.this.M0(c0387j);
                            id.this.f1755s.runOnUiThread(new b());
                        }
                    }
                }
                id.this.N0();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: id$b */
    public class RunnableC0379b implements Runnable {
        public RunnableC0379b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            id.this.f1755s.m651K();
        }
    }

    /* renamed from: id$c */
    public class RunnableC0380c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C0387j f1760a;

        public RunnableC0380c(C0387j c0387j) {
            this.f1760a = c0387j;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(id.this.f1755s, String.format(id.this.f1755s.getString(R.string.toast_number_of_rules), Integer.valueOf(this.f1760a.f1771c)), 0).show();
        }
    }

    /* renamed from: id$d */
    public class C0381d implements Comparator<C0388k> {
        public C0381d(id idVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0388k c0388k, C0388k c0388k2) {
            if (!c0388k.f1783f || c0388k2.f1783f) {
                return (!c0388k2.f1783f || c0388k.f1783f) ? 0 : 1;
            }
            return -1;
        }
    }

    /* renamed from: id$e */
    public class C0382e implements MessageQueue.IdleHandler {

        /* renamed from: id$e$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                id.this.d1();
                id.this.w0();
                id.this.m1646J();
                id.this.H0();
                if (rd.m2851M().f2834i) {
                    id.this.G0();
                    id.this.K0();
                    id.this.I0();
                    id.this.L0();
                    id.this.O0();
                    id.this.J0();
                }
            }
        }

        public C0382e() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            gc.m1272a(new a());
            return false;
        }
    }

    /* renamed from: id$f */
    public class C0383f implements MessageQueue.IdleHandler {
        public C0383f() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            id.this.G0();
            return false;
        }
    }

    /* renamed from: id$g */
    public class RunnableC0384g implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C0387j f1765a;

        public RunnableC0384g(C0387j c0387j) {
            this.f1765a = c0387j;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            Log.i("ad-block", ">>>>>>>>>>>>>>>>task-loop >>>>>>>>>>>>");
            String m2537n = oc.m2537n(this.f1765a.f1777i);
            int i = this.f1765a.f1776h;
            if (i == 0) {
                str = this.f1765a.f1774f + " " + id.this.f1755s.getString(R.string.web_str_update_at) + " " + this.f1765a.f1769a;
            } else {
                str = i == -1 ? "Importing" : i == -3 ? "Import Error" : i == -2 ? "Network Error" : null;
            }
            id.this.f1755s.m666Z("nav_call_update_item_status('" + m2537n + "','" + str + "'," + this.f1765a.f1776h + ")");
            C0387j c0387j = this.f1765a;
            if (c0387j.f1776h == -1) {
                id.this.n1(c0387j);
            }
        }
    }

    /* renamed from: id$h */
    public class C0385h implements uj {

        /* renamed from: a */
        public final /* synthetic */ C0387j f1767a;

        public C0385h(C0387j c0387j) {
            this.f1767a = c0387j;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            this.f1767a.f1776h = -2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3, types: [qk] */
        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            try {
                try {
                    if (pkVar.m2707p("Content-Type").indexOf("text/") >= 0) {
                        qc.m2797x(pkVar.m2702k().m2825L(), ee.m1062d().m1063a(this.f1767a.f1777i, 1));
                        id.this.r0(this.f1767a);
                        id.this.W0(this.f1767a);
                        id.this.n1(this.f1767a);
                        id.this.e1();
                        if (rd.m2851M().f2834i) {
                            id.this.M0(this.f1767a);
                        }
                    } else {
                        this.f1767a.f1776h = -3;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f1767a.f1776h = -3;
                }
            } finally {
                pkVar.m2702k().close();
            }
        }
    }

    /* renamed from: id$i */
    public class C0386i implements uj {

        /* renamed from: id$i$a */
        public class a implements Runnable {

            /* renamed from: id$i$a$a, reason: collision with other inner class name */
            public class C0789a implements MessageBoxBase.InterfaceC0102b {
                public C0789a(a aVar) {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: a */
                public void mo473a() {
                    BrowserActivity.M0().f1(he.m1471k().m1491s() + "&filter=new");
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                /* renamed from: b */
                public void mo474b() {
                }

                @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
                public void onDismiss() {
                }
            }

            public a(C0386i c0386i) {
            }

            @Override // java.lang.Runnable
            public void run() {
                dd.m965b().m973i(BrowserActivity.M0().v0(), BrowserActivity.M0().getString(R.string.toast_post_rule_source_success), BrowserActivity.M0().getString(R.string.btn_text_view), new C0789a(this), false);
            }
        }

        public C0386i(id idVar) {
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            BrowserActivity.M0().B1("Netwrok error!");
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            String m2707p = pkVar.m2707p("Content-Type");
            if (m2707p == null || m2707p.indexOf("application/json") < 0) {
                return;
            }
            try {
                int i = new JSONObject(pkVar.m2702k().m2827Q()).getInt("status");
                if (i == 1) {
                    BrowserActivity.M0().runOnUiThread(new a(this));
                } else if (i == 0) {
                    BrowserActivity.M0().B1(BrowserActivity.M0().getString(R.string.toast_share_rule_source_exist));
                }
            } catch (JSONException unused) {
            } catch (Throwable th) {
                pkVar.m2702k().close();
                throw th;
            }
            pkVar.m2702k().close();
        }
    }

    /* renamed from: id$j */
    public static class C0387j {

        /* renamed from: a */
        public String f1769a;

        /* renamed from: b */
        public String f1770b;

        /* renamed from: c */
        public int f1771c;

        /* renamed from: d */
        public int f1772d;

        /* renamed from: e */
        public long f1773e;

        /* renamed from: f */
        public String f1774f;

        /* renamed from: g */
        public boolean f1775g = true;

        /* renamed from: h */
        public int f1776h;

        /* renamed from: i */
        public String f1777i;
    }

    /* renamed from: id$k */
    public class C0388k {

        /* renamed from: a */
        public Pattern f1778a = null;

        /* renamed from: b */
        public String f1779b;

        /* renamed from: c */
        public String f1780c;

        /* renamed from: d */
        public String f1781d;

        /* renamed from: e */
        public boolean f1782e;

        /* renamed from: f */
        public boolean f1783f;

        public C0388k(id idVar, String str, boolean z, boolean z2) {
            this.f1779b = null;
            this.f1780c = null;
            this.f1781d = null;
            this.f1782e = false;
            this.f1783f = false;
            this.f1780c = str;
            this.f1783f = z2;
            int indexOf = str.indexOf("@");
            int indexOf2 = str.indexOf("$3p");
            if (indexOf > 0) {
                this.f1779b = (indexOf2 <= 0 || indexOf2 <= indexOf) ? str.substring(indexOf + 1) : str.substring(indexOf + 1, indexOf2);
                str = str.substring(0, indexOf);
            } else if (indexOf2 > 0) {
                str = str.substring(0, indexOf2);
            }
            if (indexOf2 > 0) {
                this.f1782e = true;
            }
            this.f1781d = z ? str.substring(2) : m1676c(str);
        }

        /* renamed from: a */
        public boolean m1674a() {
            try {
                this.f1778a = Pattern.compile(this.f1781d);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: b */
        public boolean m1675b(String str) {
            return this.f1778a.matcher(str).find();
        }

        /* renamed from: c */
        public final String m1676c(String str) {
            return str.replaceAll("\\.", "\\\\.").replaceAll("\\-", "\\\\-").replaceAll("\\[", "\\\\[").replaceAll("\\]", "\\\\]").replaceAll("\\*", ".*").replaceAll("\\{", "\\\\{").replaceAll("\\}", "\\\\}").replaceAll("\\?", "\\\\?").replaceAll("\\|", "\\\\|");
        }
    }

    public static id d0() {
        if (f1736u == null) {
            f1736u = new id();
        }
        return f1736u;
    }

    /* renamed from: A */
    public void m1637A(String str) {
        this.f1752p.add(str);
    }

    public final boolean A0(char c) {
        return c == '.' || c == '/' || c == '-' || c == '_' || c == '?' || c == '=' || c == '&' || c == ':';
    }

    /* renamed from: B */
    public final void m1638B(String str, boolean z) {
        if (i0(str) == null) {
            if (str.indexOf("examplecode/ad-rules-for-xbrowser") <= 0 || m1657U() == null) {
                C0387j c0387j = new C0387j();
                c0387j.f1777i = str;
                c0387j.f1775g = z;
                this.f1748l.add(c0387j);
            }
        }
    }

    public final boolean B0(String str, String str2, String str3, String str4, int i) {
        this.f1751o++;
        if (this.f1737a.get(str3) == null || !y0(str3)) {
            return false;
        }
        P0(str, str4, str2, str3, i);
        return true;
    }

    /* renamed from: C */
    public final void m1639C(String str) {
        this.f1743g.add(str.substring(2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r7.indexOf(r2) >= 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r8.indexOf(r5) >= 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C0(String str, String str2) {
        boolean z;
        for (int i = 0; i < this.f1744h.size(); i++) {
            String str3 = this.f1744h.get(i);
            int indexOf = str3.indexOf("@");
            if (indexOf > 0) {
                String substring = str3.substring(indexOf + 1);
                if (str.indexOf(str3.substring(0, indexOf)) >= 0) {
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public void m1640D(String str, String str2) {
        int indexOf = this.f1752p.indexOf(str);
        if (indexOf < 0) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f1752p.add(sc.m2984a(str, "_res_tag_=" + str2));
            return;
        }
        String str3 = this.f1752p.get(indexOf);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        String m2984a = sc.m2984a(str3, "_res_tag_=" + str2);
        if (indexOf > 0) {
            this.f1752p.add(indexOf, m2984a);
        }
        this.f1752p.remove(indexOf + 1);
    }

    public final boolean D0(String str, String str2, String str3, String str4, int i, boolean z) {
        return false;
    }

    /* renamed from: E */
    public void m1641E(String str) {
        this.f1753q.add(str);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final boolean E0(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* renamed from: F */
    public void m1642F(String str, String str2) {
        String str3 = this.f1740d.get(str);
        if (str3 != null) {
            str2 = str3 + "#_mark_rule_div_#" + str2;
        }
        this.f1740d.put(str, str2);
    }

    public final void F0() {
        Looper.myQueue().addIdleHandler(new C0382e());
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r0.indexOf(r4) < 0) goto L5;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1643G(String str, String str2) {
        ArrayList<String> arrayList = this.f1739c.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>(3);
        }
        arrayList.add(str2);
        this.f1739c.put(str, arrayList);
    }

    public final void G0() {
        gc.m1272a(new RunnableC0378a());
    }

    /* renamed from: H */
    public final void m1644H() {
        if (this.f1754r) {
            Looper.myQueue().addIdleHandler(new C0383f());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.HashMap, java.util.HashMap<java.lang.String, java.lang.String>] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0040 -> B:13:0x004f). Please report as a decompilation issue!!! */
    public final void H0() {
        String m2879T = rd.m2851M().m2879T("black-list", "");
        if (TextUtils.isEmpty(m2879T)) {
            return;
        }
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader4 = new BufferedReader(new FileReader(m2879T));
                    while (true) {
                        try {
                            String readLine = bufferedReader4.readLine();
                            if (readLine == null) {
                                break;
                            }
                            ?? r1 = this.f1738b;
                            r1.put(readLine, readLine);
                            bufferedReader2 = r1;
                        } catch (Exception e) {
                            e = e;
                            bufferedReader3 = bufferedReader4;
                            e.printStackTrace();
                            bufferedReader = bufferedReader3;
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                                bufferedReader = bufferedReader3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader4;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader4.close();
                    bufferedReader = bufferedReader2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            bufferedReader = bufferedReader;
        }
    }

    /* renamed from: I */
    public final void m1645I(C0387j c0387j) {
        if (c0387j != null) {
            if (TextUtils.isEmpty(c0387j.f1770b) || !qc.m2785l(c0387j.f1770b) || qc.m2789p(c0387j.f1770b) == 0) {
                if (TextUtils.isEmpty(c0387j.f1777i) || !c0387j.f1777i.startsWith("http")) {
                    return;
                }
                Log.i("ad-block", ">>>>>>>>> call check file >>>>>>>>>>>>>>>>>>>>");
                int i = c0387j.f1776h;
                if (i == -1 || i == 3 || !c0387j.f1775g) {
                    return;
                }
            } else {
                if (rd.m2851M().E0 == 0) {
                    W0(c0387j);
                    return;
                }
                if (TextUtils.isEmpty(c0387j.f1777i) || !c0387j.f1777i.startsWith("http")) {
                    return;
                }
                long j = 604800000;
                if (rd.m2851M().E0 == 1) {
                    j = 86400000;
                } else if (rd.m2851M().E0 == 2) {
                    j = 259200000;
                } else if (rd.m2851M().E0 == 3) {
                    j = 432000000;
                }
                if (System.currentTimeMillis() - new File(c0387j.f1770b).lastModified() <= j) {
                    return;
                }
            }
            m1655S(c0387j);
        }
    }

    public final void I0() {
        Cursor query = this.f1755s.getContentResolver().query(BrowserProvider.f890i, th.f3092g, "rule_type = ?", new String[]{"22"}, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    this.f1743g.add(query.getString(query.getColumnIndex("rule_data")));
                } while (query.moveToNext());
            }
            query.close();
        }
    }

    /* renamed from: J */
    public final void m1646J() {
        File file = new File(nc.m2298A().m2337v());
        if (!file.exists()) {
            file.mkdirs();
        }
        Iterator<C0387j> it = this.f1748l.iterator();
        while (it.hasNext()) {
            m1645I(it.next());
        }
    }

    public final void J0() {
        try {
            Cursor query = uh.s0().getReadableDatabase().query("ad_block_log", th.f3100o, "rule_type = ?", new String[]{"-2"}, null, null, "last_hit");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(query.getColumnIndex("rule_data"));
                        this.f1746j.put(string, string);
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: K */
    public void m1647K() {
        try {
            uh.s0().getWritableDatabase().execSQL("DELETE FROM ad_block_log");
        } catch (Exception unused) {
        }
    }

    public final void K0() {
        try {
            Cursor query = this.f1755s.getContentResolver().query(BrowserProvider.f890i, th.f3092g, null, null, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(query.getColumnIndex("rule_data"));
                        if (!TextUtils.isEmpty(string)) {
                            int i = query.getInt(query.getColumnIndex("rule_type"));
                            if (i != 0 && i != -1) {
                                if (i == 30) {
                                    m1670y(string, true, false);
                                } else if (i == 2) {
                                    m1642F(query.getString(query.getColumnIndex("host")), string);
                                } else if (i == 20) {
                                    m1666u(20, string);
                                } else if (i == 23) {
                                    if (string.startsWith("@@")) {
                                        m1667v(string);
                                    } else if (string.indexOf("@#") >= 0) {
                                        String substring = string.substring(2);
                                        this.f1746j.put(substring, substring);
                                    }
                                }
                            }
                            m1668w(string);
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: L */
    public void m1648L() {
        this.f1756t = 0;
    }

    public final void L0() {
        Cursor query = this.f1755s.getContentResolver().query(BrowserProvider.f890i, th.f3092g, "rule_type = ?", new String[]{"4"}, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    this.f1745i.put(query.getString(query.getColumnIndex("rule_data")), query.getString(query.getColumnIndex("extra")));
                } while (query.moveToNext());
            }
            query.close();
        }
    }

    /* renamed from: M */
    public void m1649M() {
        this.f1755s.runOnUiThread(new RunnableC0379b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r7v0, types: [id$j] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [id$j] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.Comparator] */
    /* JADX WARN: Type inference failed for: r7v8, types: [id$d] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void M0(C0387j c0387j) {
        Throwable th;
        int i;
        IOException e;
        FileNotFoundException e2;
        oc.m2510H();
        if (c0387j.f1775g) {
            BufferedReader bufferedReader = null;
            BufferedReader bufferedReader2 = null;
            BufferedReader bufferedReader3 = null;
            bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader4 = new BufferedReader(new FileReader(c0387j.f1770b));
                    int i2 = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader4.readLine();
                            if (readLine != null) {
                                i2++;
                                if (!readLine.startsWith("@@") && readLine.indexOf("@#") < 0) {
                                    if (readLine.indexOf("##") >= 0) {
                                        m1666u(3, readLine);
                                    } else if (readLine.startsWith("--")) {
                                        m1670y(readLine, true, false);
                                    } else if (readLine.startsWith("==")) {
                                        m1639C(readLine);
                                    } else {
                                        if (!readLine.startsWith("#") && !readLine.startsWith("!") && !TextUtils.isEmpty(readLine)) {
                                            m1668w(readLine);
                                        }
                                        i2--;
                                    }
                                }
                                m1667v(readLine);
                            } else {
                                try {
                                    break;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        } catch (FileNotFoundException e4) {
                            e2 = e4;
                            i = i2;
                            bufferedReader2 = bufferedReader4;
                            e2.printStackTrace();
                            BufferedReader bufferedReader5 = bufferedReader2;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                    bufferedReader5 = bufferedReader2;
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    bufferedReader5 = e5;
                                }
                            }
                            c0387j.f1771c = i;
                            bufferedReader = bufferedReader5;
                            c0387j = new C0381d(this);
                            Collections.sort(this.f1741e, c0387j);
                            oc.m2509G();
                        } catch (IOException e6) {
                            e = e6;
                            i = i2;
                            bufferedReader3 = bufferedReader4;
                            e.printStackTrace();
                            BufferedReader bufferedReader6 = bufferedReader3;
                            if (bufferedReader3 != null) {
                                try {
                                    bufferedReader3.close();
                                    bufferedReader6 = bufferedReader3;
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                    bufferedReader6 = e7;
                                }
                            }
                            c0387j.f1771c = i;
                            bufferedReader = bufferedReader6;
                            c0387j = new C0381d(this);
                            Collections.sort(this.f1741e, c0387j);
                            oc.m2509G();
                        } catch (Throwable th2) {
                            th = th2;
                            i = i2;
                            bufferedReader = bufferedReader4;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            c0387j.f1771c = i;
                            Collections.sort(this.f1741e, new C0381d(this));
                            throw th;
                        }
                    }
                    bufferedReader4.close();
                    c0387j.f1771c = i2;
                    c0387j = new C0381d(this);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e9) {
                e2 = e9;
                i = 0;
            } catch (IOException e10) {
                e = e10;
                i = 0;
            } catch (Throwable th4) {
                th = th4;
                i = 0;
            }
            Collections.sort(this.f1741e, c0387j);
            oc.m2509G();
        }
    }

    /* renamed from: N */
    public final JSONObject m1650N(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        String host = Uri.parse(str2).getHost();
        jSONObject.put("url", str2);
        jSONObject.put("id", wc.m3376e(str2));
        jSONObject.put("host", host);
        if (p0(str, str2, 0) || p0(str, str2, 2)) {
            jSONObject.put("block_host", true);
        } else {
            boolean p0 = p0(str, str2, 1);
            jSONObject.put("block_host", false);
            if (!p0) {
                jSONObject.put("block_url", false);
                return jSONObject;
            }
        }
        jSONObject.put("block_url", true);
        return jSONObject;
    }

    public void N0() {
        this.f1742f = td.m3094s().m3098D();
    }

    /* renamed from: O */
    public void m1651O(String str, boolean z) {
        int i;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        String h0 = h0(writableDatabase, str);
        if (z) {
            if (h0 == null) {
                return;
            }
            this.f1746j.put(h0, h0);
            i = -2;
        } else {
            if (h0 == null) {
                return;
            }
            this.f1746j.remove(h0);
            i = 0;
        }
        k1(writableDatabase, str, i);
    }

    public final void O0() {
        try {
            String m1063a = ee.m1062d().m1063a("ad_block_white", 1002);
            if (m1063a != null) {
                JSONArray jSONArray = new JSONArray(m1063a);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f1753q.add(jSONArray.getString(i));
                }
            }
            Cursor query = BrowserActivity.M0().getContentResolver().query(BrowserProvider.f891j, th.f3093h, "host_type = ?", new String[]{"1"}, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        this.f1753q.add(query.getString(query.getColumnIndex("host")));
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: P */
    public String m1652P() {
        return m1653Q(false);
    }

    public void P0(String str, String str2, String str3, String str4, int i) {
        if (str3 != null) {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        if (str2 != null) {
            str2 = URLDecoder.decode(str2, "utf-8");
        }
        if ((i == 20 || i == 3) && str4.indexOf("##") < 0) {
            str4 = str4 + "@" + str3;
        }
        String m3376e = wc.m3376e(str4);
        ContentValues contentValues = new ContentValues();
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        if (j1(writableDatabase, m3376e, str) < 0) {
            contentValues.put("rule_hash", m3376e);
            contentValues.put("rule_data", str4);
            contentValues.put("rule_type", Integer.valueOf(i));
            contentValues.put("host", str3);
            contentValues.put("block_url", str2);
            contentValues.put("origin_url", str);
            contentValues.put("last_hit", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("hit_times", (Integer) 1);
            writableDatabase.insert("ad_block_log", null, contentValues);
        }
        this.f1756t++;
        Log.i("ad-block", "found one ad  with rule:" + str4);
        this.f1755s.J1(str);
    }

    /* renamed from: Q */
    public String m1653Q(boolean z) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<C0387j> it = this.f1748l.iterator();
            while (it.hasNext()) {
                C0387j next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", oc.m2537n(next.f1777i));
                jSONObject.put("title", qc.m2784k(next.f1777i));
                jSONObject.put("size", next.f1774f);
                jSONObject.put("source", next.f1772d);
                jSONObject.put("update_at", next.f1769a);
                jSONObject.put("number_rules", next.f1771c);
                jSONObject.put("file_name", next.f1770b == null ? "" : next.f1770b);
                jSONObject.put("active", next.f1775g);
                jSONObject.put("status", next.f1776h);
                jSONObject.put("source_url", next.f1777i);
                if (z) {
                    jSONArray.put(jSONObject);
                } else if (next.f1776h != 3) {
                    jSONArray.put(jSONObject);
                    m1645I(next);
                }
            }
        } catch (Exception unused) {
        }
        return jSONArray.toString();
    }

    public final boolean Q0(String str, String str2, String str3, String str4, boolean z) {
        String str5;
        String lowerCase = m0(str4).toLowerCase();
        if (lowerCase.indexOf("tallsilv") >= 0) {
            Log.i("ad-block", "test");
        }
        int i = 0;
        if (lowerCase.length() > 256) {
            lowerCase = sc.m2997n(lowerCase);
            if (lowerCase.length() > 256) {
                lowerCase = lowerCase.substring(0, 256);
            }
        }
        String str6 = lowerCase;
        char c = 0;
        while (true) {
            int c0 = c0(str6);
            if (c0 < 0) {
                return false;
            }
            int[] m1659W = m1659W(str6);
            if (c != 0) {
                if (E0(str, str3, c + str6, str4, 0, z)) {
                    return true;
                }
            }
            if (E0(str, str3, str6, str4, 0, z) || D0(str, str3, str6, str4, 0, z)) {
                return true;
            }
            int i2 = 0;
            while (i2 < m1659W.length) {
                int i3 = m1659W[i2];
                String substring = str6.substring(i, i3);
                if (E0(str, str3, substring, str4, 0, z)) {
                    return true;
                }
                int i4 = i3 + 1;
                if (i4 < str6.length()) {
                    String substring2 = str6.substring(i, i4);
                    if (E0(str, str3, substring2, str4, 0, z)) {
                        return true;
                    }
                    str5 = substring2;
                } else {
                    str5 = null;
                }
                if (c != 0) {
                    String str7 = str5;
                    if (E0(str, str3, c + substring, str4, 0, z)) {
                        return true;
                    }
                    if (str7 != null) {
                        if (E0(str, str3, c + str7, str4, 0, z)) {
                            return true;
                        }
                    }
                }
                if (D0(str, str3, substring, str4, 0, z)) {
                    return true;
                }
                i2++;
                i = 0;
            }
            c = str6.charAt(c0);
            str6 = str6.substring(c0 + 1);
            i = 0;
        }
    }

    /* renamed from: R */
    public void m1654R(boolean z) {
        rd.m2851M().f2836k = z;
        rd.m2851M().w0("enable-smart-adb", z);
    }

    public final void R0(C0387j c0387j) {
        this.f1755s.runOnUiThread(new RunnableC0380c(c0387j));
    }

    /* renamed from: S */
    public void m1655S(C0387j c0387j) {
        Log.i("ad-block", ">>>>>>>>> fetch file >>>>>>>>>>>>>>>>>>>>");
        try {
            c0387j.f1776h = -1;
            n1(c0387j);
            lk lkVar = new lk();
            nk.C0490b c0490b = new nk.C0490b();
            c0490b.m2403m(c0387j.f1777i);
            lkVar.m2170z(c0490b.m2397g()).m3137e(new C0385h(c0387j));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void S0(String str) {
        C0387j i0 = i0(str);
        if (i0 == null || TextUtils.isEmpty(i0.f1770b) || !qc.m2785l(i0.f1770b)) {
            Toast.makeText(this.f1755s, "file lost", 0).show();
        } else {
            ud.m3191e().m3200j(i0.f1770b);
        }
    }

    /* renamed from: T */
    public String m1656T(String str) {
        String str2;
        String replaceAll = qc.m2784k(str).replaceAll("\\?", "_");
        if (TextUtils.isEmpty(replaceAll)) {
            str2 = Math.abs(Math.abs(str.hashCode())) + ".txt";
        } else if (replaceAll.endsWith(".txt")) {
            str2 = replaceAll.replace(".txt", "-" + Math.abs(str.hashCode()) + ".txt");
        } else {
            str2 = replaceAll + "-" + Math.abs(str.hashCode()) + ".txt";
        }
        return nc.m2298A().m2337v() + "/" + str2;
    }

    public final String[] T0(String str) {
        ArrayList arrayList = new ArrayList();
        int i = str.startsWith("http://") ? 7 : str.startsWith("https://") ? 8 : 0;
        int i2 = i;
        int i3 = 0;
        while (i < str.length()) {
            if (!A0(str.charAt(i))) {
                i3 = i + 1;
                if (i3 == str.length()) {
                    String substring = str.substring(i2, i3);
                    if (!substring.equals("www") && !substring.equals("com") && substring.length() >= 3) {
                        arrayList.add(substring);
                    }
                }
            } else if (i3 > i2) {
                String substring2 = str.substring(i2, i3);
                int i4 = i3 + 1;
                if (!substring2.equals("www") && !substring2.equals("com") && substring2.length() >= 3) {
                    arrayList.add(substring2);
                }
                i2 = i4;
            }
            i++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: U */
    public C0387j m1657U() {
        for (int i = 0; i < this.f1748l.size(); i++) {
            C0387j c0387j = this.f1748l.get(i);
            if (!TextUtils.isEmpty(c0387j.f1777i) && c0387j.f1777i.indexOf("examplecode/ad-rules-for-xbrowser") > 0) {
                return c0387j;
            }
        }
        return null;
    }

    public void U0(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resource_id", wc.m3376e(str3));
            jSONObject.put("title", str);
            jSONObject.put("desc", str2);
            jSONObject.put("from", str4);
            jSONObject.put("source_url", str3);
            jSONObject.put("user_id", cj.m496z().m498B().m339K());
            String jSONObject2 = jSONObject.toString();
            lk lkVar = new lk();
            String m1486n = he.m1471k().m1486n();
            try {
                ok m2582f = ok.m2582f(jk.m1824c("text/json"), jSONObject2.getBytes("utf-8"));
                nk.C0490b c0490b = new nk.C0490b();
                c0490b.m2403m(m1486n);
                c0490b.m2400j(m2582f);
                lkVar.m2170z(c0490b.m2397g()).m3137e(new C0386i(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: V */
    public final int m1658V(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (A0(str.charAt(i2))) {
                i++;
            }
        }
        return i;
    }

    public void V0() {
        d1();
    }

    /* renamed from: W */
    public final int[] m1659W(String str) {
        int[] iArr = new int[m1658V(str)];
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (A0(str.charAt(i2))) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    public final void W0(C0387j c0387j) {
        int i;
        if (!TextUtils.isEmpty(c0387j.f1770b) && qc.m2785l(c0387j.f1770b)) {
            File file = new File(c0387j.f1770b);
            c0387j.f1769a = oc.m2539p(file.lastModified());
            long length = file.length();
            c0387j.f1773e = length;
            c0387j.f1774f = oc.m2535l(length);
            if (c0387j.f1776h == 3) {
                return;
            } else {
                i = 0;
            }
        } else {
            if (c0387j.f1776h == 3) {
                return;
            }
            c0387j.f1769a = "";
            c0387j.f1774f = "0";
            i = 2;
        }
        c0387j.f1776h = i;
    }

    /* renamed from: X */
    public String m1660X() {
        m1644H();
        return "";
    }

    public void X0(String str) {
        C0387j i0 = i0(str);
        if (i0 != null) {
            int i = i0.f1776h;
            if (!i0.f1775g) {
                Toast.makeText(this.f1755s, R.string.toast_active_rf_first, 0).show();
            } else {
                Y0();
                R0(i0);
            }
        }
    }

    /* renamed from: Y */
    public ArrayList<String> m1661Y(String str) {
        return this.f1739c.get(str);
    }

    public void Y0() {
        this.f1737a.clear();
        this.f1741e.clear();
        this.f1739c.clear();
        this.f1746j.clear();
        this.f1743g.clear();
        this.f1744h.clear();
        G0();
        m1649M();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r2 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (r2 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r2.close();
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m1662Z(String str) {
        Cursor cursor = null;
        try {
            cursor = uh.s0().getReadableDatabase().rawQuery("SELECT COUNT(*) as total FROM ad_block_log WHERE origin_url=? AND rule_type!=?", new String[]{URLDecoder.decode(str, "utf-8"), "-2"});
            r1 = cursor.moveToFirst() ? cursor.getInt(cursor.getColumnIndexOrThrow("total")) : 0;
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public void Z0(String str) {
        String[] strArr = {str};
        String w0 = uh.s0().w0(str);
        this.f1737a.remove(w0);
        if (w0.indexOf("##") >= 0) {
            Y0();
        }
        if (w0.startsWith("@@") || w0.indexOf("@#") >= 0) {
            this.f1746j.remove(w0.substring(2));
        }
        this.f1755s.getContentResolver().delete(BrowserProvider.f890i, "rule_hash = ?", strArr);
        this.f1754r = true;
        m1649M();
    }

    public int a0() {
        return this.f1737a.size();
    }

    public void a1(String str, String str2, int i) {
        String m2997n;
        StringBuilder sb;
        String host;
        if (i == 0) {
            sb = new StringBuilder();
            m2997n = Uri.parse(str2).getHost();
        } else if (i == 2) {
            host = Uri.parse(str2).getHost();
            Z0(wc.m3376e(host));
        } else {
            if (i != 1) {
                return;
            }
            m2997n = sc.m2997n(str2);
            sb = new StringBuilder();
        }
        sb.append(m2997n);
        sb.append("@");
        sb.append(str);
        host = sb.toString();
        Z0(wc.m3376e(host));
    }

    public int b0() {
        return this.f1756t;
    }

    public void b1(String str) {
        C0387j i0 = i0(str);
        if (!TextUtils.isEmpty(i0.f1770b)) {
            qc.m2782i(i0.f1770b);
        }
        i0.f1776h = 3;
        Y0();
        e1();
        this.f1755s.m666Z("show_rule_files()");
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    public final int c0(String str) {
        int indexOf;
        int[] iArr = {-1, -1, -1, -1, -1, -1, -1, -1};
        iArr[0] = str.indexOf(61);
        iArr[1] = str.indexOf(45);
        iArr[2] = str.indexOf(95);
        iArr[3] = str.indexOf(38);
        iArr[4] = str.indexOf(63);
        iArr[5] = str.indexOf(46);
        iArr[6] = str.indexOf(47);
        int indexOf2 = str.indexOf(47);
        if (indexOf2 > 0 && (indexOf = str.substring(0, indexOf2).indexOf(58)) > 0) {
            iArr[7] = indexOf;
        }
        int i = -1;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = iArr[i2];
            if (i < 0 || (i3 > 0 && i3 < i)) {
                i = i3;
            }
        }
        return i;
    }

    public void c1(String str) {
        for (int i = 0; i < this.f1753q.size(); i++) {
            String str2 = this.f1753q.get(i);
            if (str2.equals(str)) {
                this.f1753q.remove(str2);
            }
        }
    }

    public final void d1() {
        String m2879T = rd.m2851M().m2879T("rule_file_info", null);
        if (m2879T != null) {
            try {
                JSONArray jSONArray = new JSONArray(m2879T);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C0387j c0387j = new C0387j();
                    c0387j.f1770b = tc.m3092h(jSONObject, "file_name");
                    c0387j.f1777i = tc.m3092h(jSONObject, "source_url");
                    c0387j.f1775g = tc.m3086b(jSONObject, "active", true);
                    c0387j.f1776h = tc.m3088d(jSONObject, "status", 0);
                    W0(c0387j);
                    l1(c0387j);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int e0() {
        return this.f1741e.size();
    }

    public final void e1() {
        rd.m2851M().A0("rule_file_info", m1653Q(true));
    }

    public ArrayList<String> f0() {
        return this.f1752p;
    }

    public void f1(String str) {
        C0387j i0 = i0(str);
        if (i0 == null || TextUtils.isEmpty(i0.f1770b) || !qc.m2785l(i0.f1770b)) {
            Toast.makeText(this.f1755s, "file lost", 0).show();
        } else {
            oc.m2517O(this.f1755s, i0.f1770b);
        }
    }

    public String g0(String str, String str2) {
        JSONObject m1650N;
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.f1752p.size(); i++) {
            try {
                String str3 = this.f1752p.get(i);
                if (str2.equals("all")) {
                    m1650N = m1650N(str, str3);
                } else if (str2.equals("img")) {
                    if (str3.indexOf("_res_tag_=img") > 0 || str3.indexOf(".jpg") > 0 || str3.indexOf(".png") > 0 || str3.indexOf(".gif") > 0 || str3.indexOf(".webp") > 0 || str3.indexOf(".ico") > 0) {
                        m1650N = m1650N(str, str3);
                    }
                } else if (str2.equals("css")) {
                    if (str3.indexOf("_res_tag_=css") > 0 || str3.indexOf(".css") > 0) {
                        m1650N = m1650N(str, str3);
                    }
                } else if (str2.equals("js")) {
                    if (str3.indexOf("_res_tag_=js") > 0 || str3.indexOf(".js") > 0) {
                        m1650N = m1650N(str, str3);
                    }
                } else if (!str2.equals("media")) {
                    if (str2.equals("other") && str3.indexOf("_res_tag_") < 0 && str3.indexOf(".mp4") < 0 && str3.indexOf(".png") < 0 && str3.indexOf(".jpg") < 0 && str3.indexOf(".webp") < 0 && str3.indexOf(".js") < 0 && str3.indexOf(".css") < 0 && str3.indexOf(".gif") < 0 && str3.indexOf(".ico") < 0 && str3.indexOf(".js") < 0) {
                        m1650N = m1650N(str, str3);
                    }
                } else if (wd.m3379k().m3391o(str3)) {
                    m1650N = m1650N(str, str3);
                }
                jSONArray.put(m1650N);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public void g1() {
        this.f1750n = 0;
        this.f1752p.clear();
        this.f1747k.clear();
        this.f1749m = null;
    }

    public final String h0(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query("ad_block_log", th.f3100o, "rule_hash= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return null;
        }
        try {
            if (query.moveToFirst()) {
                return query.getString(query.getColumnIndexOrThrow("rule_data"));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void h1() {
        rd.m2851M().x0("strong_block_hits", rd.m2851M().m2878S("strong_block_hits", 0) + this.f1750n);
        this.f1750n = 0;
    }

    public C0387j i0(String str) {
        Iterator<C0387j> it = this.f1748l.iterator();
        while (it.hasNext()) {
            C0387j next = it.next();
            String str2 = next.f1777i;
            if (str2 != null && str2.equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String i1(String str) {
        StringBuilder sb;
        StringBuilder sb2;
        String trim = str.trim();
        if (trim.indexOf(33) == 0) {
            return null;
        }
        if (!trim.startsWith("--") && trim.indexOf("##") < 0) {
            if (trim.indexOf("#?#") >= 0 || trim.indexOf("#$#") >= 0 || trim.indexOf("$$") >= 0 || trim.startsWith("~")) {
                return null;
            }
            if (trim.indexOf("#") < 0 && (trim.indexOf(32) > 0 || trim.indexOf(9) > 0)) {
                String[] split = trim.split("[ \t]");
                if (split.length == 2) {
                    trim = split[1];
                }
                if (trim != null && trim.length() < 8) {
                    return null;
                }
            }
            if (trim.startsWith("http")) {
                int indexOf = trim.indexOf("://");
                if (indexOf < 0) {
                    return null;
                }
                trim = trim.substring(indexOf + 3);
            }
            int indexOf2 = trim.indexOf("||");
            if (indexOf2 == 0) {
                trim = trim.substring(2);
            } else if (trim.startsWith("@@") && indexOf2 > 0) {
                trim = trim.replace("||", "");
            }
            trim = trim.replace("^", "");
            int indexOf3 = trim.indexOf(".");
            int lastIndexOf = trim.lastIndexOf(".");
            int indexOf4 = trim.indexOf(47);
            if (indexOf3 == 0 && indexOf3 == lastIndexOf && indexOf4 < 0) {
                return null;
            }
            int indexOf5 = trim.indexOf(36);
            if (indexOf5 > 0) {
                String substring = trim.substring(indexOf5 + 1);
                if (substring.indexOf("app=") >= 0 || substring.indexOf("popup") >= 0 || substring.indexOf("cookie") >= 0 || substring.indexOf("csp") >= 0 || substring.indexOf("subdocument") >= 0 || substring.indexOf("generichide") >= 0 || substring.indexOf("stylesheet") >= 0 || substring.indexOf("removeparam=") >= 0 || substring.indexOf("@") >= 0 || substring.indexOf("badfilter") >= 0 || substring.indexOf("strict3p") >= 0 || substring.indexOf("replace") >= 0) {
                    return null;
                }
                String[] split2 = substring.split(",");
                trim = trim.substring(0, indexOf5);
                int lastIndexOf2 = trim.lastIndexOf(42);
                if (lastIndexOf2 == trim.length() - 1) {
                    trim = trim.substring(0, lastIndexOf2);
                }
                int lastIndexOf3 = trim.lastIndexOf(47);
                if (lastIndexOf3 > 0 && lastIndexOf3 == trim.length() - 1) {
                    trim = trim.substring(0, lastIndexOf3);
                }
                for (String str2 : split2) {
                    if (str2.equals("third-party")) {
                        sb = new StringBuilder();
                    } else {
                        if (str2.equals("~third-party")) {
                            sb = new StringBuilder();
                        } else if (str2.equals("3p")) {
                            sb = new StringBuilder();
                        } else if (str2.equals("~3p")) {
                            sb = new StringBuilder();
                        } else if (str2.equals("1p")) {
                            sb = new StringBuilder();
                        } else {
                            if (str2.equals("first-party")) {
                                sb = new StringBuilder();
                            }
                            if (str2.indexOf("domain=") >= 0) {
                                for (String str3 : str2.substring(7).split("\\|")) {
                                    if (str3.startsWith("~")) {
                                        m1667v("@@" + trim + "@" + str3.substring(1));
                                    } else {
                                        if (trim.lastIndexOf("@") <= 1) {
                                            sb2 = new StringBuilder();
                                            sb2.append(trim);
                                            sb2.append("@");
                                        } else {
                                            sb2 = new StringBuilder();
                                            sb2.append(trim);
                                            sb2.append(",");
                                        }
                                        sb2.append(str3);
                                        trim = sb2.toString();
                                    }
                                }
                            }
                        }
                        sb.append(trim);
                        sb.append("$~3p");
                        trim = sb.toString();
                        if (str2.indexOf("domain=") >= 0) {
                        }
                    }
                    sb.append(trim);
                    sb.append("$3p");
                    trim = sb.toString();
                    if (str2.indexOf("domain=") >= 0) {
                    }
                }
            } else if (indexOf5 == 0) {
                return null;
            }
        }
        return trim;
    }

    public synchronized int j0() {
        int i;
        i = 0;
        Iterator<ArrayList<String>> it = this.f1739c.values().iterator();
        while (it.hasNext()) {
            i += it.next().size();
        }
        return i;
    }

    public final long j1(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor query = sQLiteDatabase.query("ad_block_log", th.f3100o, "rule_hash= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_times", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("hit_times")) + 1));
            contentValues.put("origin_url", str2);
            contentValues.put("last_hit", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.update("ad_block_log", contentValues, "_id= ?", new String[]{j + ""});
            return j;
        } finally {
            query.close();
        }
    }

    public int k0() {
        return this.f1739c.size() + this.f1746j.size();
    }

    public final long k1(SQLiteDatabase sQLiteDatabase, String str, int i) {
        Cursor query = sQLiteDatabase.query("ad_block_log", th.f3100o, "rule_hash= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_times", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("hit_times")) + 1));
            contentValues.put("rule_type", Integer.valueOf(i));
            contentValues.put("last_hit", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.update("ad_block_log", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    public int l0() {
        return this.f1737a.size() + j0() + this.f1741e.size() + this.f1744h.size() + this.f1740d.size() + rd.m2851M().m2878S("strong_block_hits", 0);
    }

    public final void l1(C0387j c0387j) {
        C0387j i0 = i0(c0387j.f1777i);
        if (i0 == null) {
            this.f1748l.add(c0387j);
            return;
        }
        i0.f1770b = c0387j.f1770b;
        i0.f1775g = c0387j.f1775g;
        i0.f1772d = c0387j.f1772d;
        i0.f1776h = c0387j.f1776h;
    }

    public final String m0(String str) {
        int i = str.startsWith("http://") ? 7 : str.startsWith("https://") ? 8 : -1;
        StringBuilder sb = new StringBuilder();
        String str2 = null;
        if (i > 0) {
            str = str.substring(i);
        }
        int indexOf = str.indexOf(47);
        if (indexOf <= 0) {
            return str;
        }
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf);
        sb.append(substring);
        int indexOf2 = substring2.indexOf(63);
        if (indexOf2 > 0) {
            String substring3 = substring2.substring(0, indexOf2);
            str2 = substring2.substring(indexOf2);
            substring2 = substring3;
        }
        if (substring2 != null) {
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < substring2.length(); i4++) {
                if (substring2.charAt(i4) == '/') {
                    if (i4 > i3) {
                        String substring4 = substring2.substring(i3, i4);
                        if (substring4.length() >= 32) {
                            substring4 = substring4.substring(0, 32);
                        }
                        sb.append(substring4);
                    }
                    i2 = i4;
                    i3 = i2;
                }
            }
            sb.append(substring2.substring(i2));
        }
        if (str2 != null) {
            int i5 = 0;
            for (int i6 = 0; i6 < str2.length(); i6++) {
                if (str2.charAt(i6) == '=') {
                    int i7 = i6 + 1;
                    sb.append(str2.substring(i5, i7));
                    i5 = i7;
                } else if (str2.charAt(i6) == '&') {
                    String substring5 = str2.substring(i5, i6);
                    if (substring5.length() >= 8) {
                        substring5 = substring5.substring(0, 8);
                    }
                    sb.append(substring5);
                    sb.append('&');
                    i5 = i6 + 1;
                }
            }
            sb.append(str2.substring(i5, str2.length()));
        }
        return sb.toString();
    }

    public void m1(String str) {
        C0387j i0 = i0(str);
        if (i0 != null && i0.f1776h != -1) {
            m1655S(i0);
        }
        R0(i0);
    }

    public int n0() {
        return this.f1740d.size();
    }

    public final void n1(C0387j c0387j) {
        this.f1755s.r0().postDelayed(new RunnableC0384g(c0387j), 300L);
    }

    public String o0(String str) {
        return this.f1740d.get(str);
    }

    public boolean p0(String str, String str2, int i) {
        if (i == 0) {
            String host = Uri.parse(str2).getHost();
            StringBuilder sb = new StringBuilder();
            sb.append(host);
            sb.append("@");
            sb.append(str);
            return this.f1737a.get(sb.toString()) != null;
        }
        if (i == 2) {
            return this.f1737a.get(Uri.parse(str2).getHost()) != null;
        }
        if (i != 1) {
            return false;
        }
        String m2997n = sc.m2997n(str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m2997n);
        sb2.append("@");
        sb2.append(str);
        return this.f1737a.get(sb2.toString()) != null;
    }

    public void q0(String str) {
        String m1656T = m1656T(str);
        C0387j c0387j = new C0387j();
        c0387j.f1770b = m1656T;
        c0387j.f1772d = 1;
        c0387j.f1777i = str;
        c0387j.f1776h = -1;
        m1669x(c0387j);
        this.f1755s.m666Z("show_rule_files()");
        m1655S(c0387j);
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    /* renamed from: r */
    public void m1663r(boolean z) {
        rd.m2851M().f2834i = z;
        rd.m2851M().w0("active-ad-block", z);
        if (!z) {
            Toast.makeText(this.f1755s, R.string.toast_deactive_ad_block, 1).show();
        } else if (this.f1737a.size() == 0) {
            F0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final void r0(C0387j c0387j) {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        FileNotFoundException e2;
        String m1656T = m1656T(c0387j.f1777i);
        qc.m2775b(m1656T);
        BufferedWriter m1063a = c0387j.f1777i.indexOf("http") >= 0 ? ee.m1062d().m1063a(c0387j.f1777i, 1) : c0387j.f1777i;
        int i = 0;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader((String) m1063a));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(m1656T));
            } catch (FileNotFoundException e3) {
                e2 = e3;
                bufferedWriter = null;
            } catch (IOException e4) {
                e = e4;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                m1063a = 0;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (m1063a != 0) {
                    try {
                        m1063a.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                c0387j.f1770b = m1656T;
                c0387j.f1772d = 1;
                c0387j.f1771c = 0;
                m1669x(c0387j);
                throw th;
            }
            try {
                bufferedWriter.write("! Generated by XBrowser rule import tool \r\n! https://www.xbext.com\r\n! Source:" + c0387j.f1777i);
                bufferedWriter.newLine();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String i1 = i1(readLine);
                        if (!TextUtils.isEmpty(i1)) {
                            if (i1.indexOf("##") < 0) {
                                i1 = i1.toLowerCase();
                            }
                            bufferedWriter.write(i1);
                            bufferedWriter.newLine();
                            i++;
                        }
                    } else {
                        try {
                            break;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                }
                bufferedReader.close();
                try {
                    bufferedWriter.close();
                } catch (IOException e8) {
                    e = e8;
                    e.printStackTrace();
                    c0387j.f1770b = m1656T;
                    c0387j.f1772d = 1;
                    c0387j.f1771c = i;
                    m1669x(c0387j);
                }
            } catch (FileNotFoundException e9) {
                e2 = e9;
                e2.printStackTrace();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e11) {
                        e = e11;
                        e.printStackTrace();
                        c0387j.f1770b = m1656T;
                        c0387j.f1772d = 1;
                        c0387j.f1771c = i;
                        m1669x(c0387j);
                    }
                }
                c0387j.f1770b = m1656T;
                c0387j.f1772d = 1;
                c0387j.f1771c = i;
                m1669x(c0387j);
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e14) {
                        e = e14;
                        e.printStackTrace();
                        c0387j.f1770b = m1656T;
                        c0387j.f1772d = 1;
                        c0387j.f1771c = i;
                        m1669x(c0387j);
                    }
                }
                c0387j.f1770b = m1656T;
                c0387j.f1772d = 1;
                c0387j.f1771c = i;
                m1669x(c0387j);
            }
        } catch (FileNotFoundException e15) {
            bufferedReader = null;
            e2 = e15;
            bufferedWriter = null;
        } catch (IOException e16) {
            bufferedReader = null;
            e = e16;
            bufferedWriter = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            m1063a = 0;
        }
        c0387j.f1770b = m1656T;
        c0387j.f1772d = 1;
        c0387j.f1771c = i;
        m1669x(c0387j);
    }

    /* renamed from: s */
    public void m1664s(String str, boolean z) {
        C0387j i0 = i0(str);
        if (i0 != null) {
            m1645I(i0);
            i0.f1775g = z;
            e1();
            Y0();
            W0(i0);
        }
    }

    public void s0(String str) {
        C0387j i0 = i0(str);
        if (i0 != null) {
            i0.f1776h = 0;
        } else {
            i0 = new C0387j();
            i0.f1777i = str;
        }
        r0(i0);
        R0(i0);
        this.f1755s.m666Z("show_rule_files()");
        zi.m3821k().m3825m("syncable_setting").m2133p();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x012b A[Catch: Exception -> 0x00aa, TRY_ENTER, TryCatch #0 {Exception -> 0x00aa, blocks: (B:32:0x0092, B:34:0x009a, B:36:0x00a1, B:37:0x00a6, B:38:0x00e8, B:45:0x0108, B:46:0x010c, B:47:0x0115, B:50:0x012b, B:51:0x0134, B:59:0x012f, B:60:0x0110, B:66:0x00b5, B:68:0x00bb, B:70:0x00c1, B:73:0x00c9, B:75:0x00cf, B:77:0x00d5, B:78:0x00d9, B:80:0x00df), top: B:30:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012f A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:32:0x0092, B:34:0x009a, B:36:0x00a1, B:37:0x00a6, B:38:0x00e8, B:45:0x0108, B:46:0x010c, B:47:0x0115, B:50:0x012b, B:51:0x0134, B:59:0x012f, B:60:0x0110, B:66:0x00b5, B:68:0x00bb, B:70:0x00c1, B:73:0x00c9, B:75:0x00cf, B:77:0x00d5, B:78:0x00d9, B:80:0x00df), top: B:30:0x0090 }] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1665t(String str, String str2, String str3, int i) {
        if (str2 == null) {
            int indexOf = str.indexOf(64);
            if (indexOf > 0) {
                str2 = str.substring(indexOf + 1);
                if (!TextUtils.isEmpty(str2) && !sc.f2950b.matcher(str2).matches()) {
                    str2 = null;
                }
            } else {
                int indexOf2 = str.indexOf("##");
                if (indexOf2 > 0) {
                    str2 = str.substring(0, indexOf2);
                }
            }
        }
        if (i == 23) {
            if (str.startsWith("@@")) {
                String substring = str.substring(2);
                int indexOf3 = substring.indexOf("@");
                if (indexOf3 > 0) {
                    str2 = substring.substring(indexOf3 + 1);
                }
            } else {
                int indexOf4 = str.indexOf("@#");
                if (indexOf4 >= 0) {
                    if (str.indexOf("#@#") > 0) {
                        str2 = str.substring(0, str.indexOf("#@#"));
                        str = str.substring(indexOf4) + "@" + str2;
                    } else {
                        int lastIndexOf = str.lastIndexOf("@");
                        if (lastIndexOf > 0) {
                            str2 = str.substring(lastIndexOf + 1);
                        }
                        str = str.substring(indexOf4);
                    }
                }
            }
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i == 0) {
            int indexOf5 = str.indexOf("://");
            if (indexOf5 > 0 && str.length() > 3) {
                str = str.substring(indexOf5 + 3);
            }
        } else if (i != -1) {
            if (i == 30) {
                m1670y(str, true, false);
            } else if (i == 2) {
                m1642F(str2, str);
            } else if (i == 20) {
                m1666u(20, str);
            } else if (i == 22) {
                m1639C(str);
            } else if (i == 23) {
                if (str.startsWith("@@")) {
                    m1667v(str);
                } else if (str.indexOf("@#") > 0) {
                    String substring2 = str.substring(2);
                    this.f1746j.put(substring2, substring2);
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("rule_hash", wc.m3376e(str));
            contentValues.put("rule_data", str);
            contentValues.put("hit_times", (i != 1 || i == 21 || i == 31) ? 1 : 0);
            contentValues.put("rule_type", Integer.valueOf(i));
            contentValues.put("extra", str3);
            if (TextUtils.isEmpty(str2)) {
                contentValues.put("host", str2);
            } else {
                contentValues.put("host", "*");
            }
            this.f1755s.getContentResolver().insert(BrowserProvider.f890i, contentValues);
            if (i != 20 || i == 2) {
                this.f1754r = true;
            }
            zi.m3821k().m3825m("syncable_ad_rule").m2133p();
        }
        m1668w(str);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("rule_hash", wc.m3376e(str));
        contentValues2.put("rule_data", str);
        contentValues2.put("hit_times", (i != 1 || i == 21 || i == 31) ? 1 : 0);
        contentValues2.put("rule_type", Integer.valueOf(i));
        contentValues2.put("extra", str3);
        if (TextUtils.isEmpty(str2)) {
        }
        this.f1755s.getContentResolver().insert(BrowserProvider.f890i, contentValues2);
        if (i != 20) {
        }
        this.f1754r = true;
        zi.m3821k().m3825m("syncable_ad_rule").m2133p();
    }

    public boolean t0(String str) {
        if (str.indexOf("taobao.com") >= 0 || str.indexOf(".jd.com") >= 0 || str.indexOf("ebay.com") >= 0 || str.indexOf("ximalaya.com") >= 0 || str.indexOf("gs.vasthunt.com") >= 0 || str.indexOf("tmall.com") >= 0 || str.indexOf("xbext.com") >= 0 || str.indexOf("fclick.baidu.com") >= 0 || str.indexOf("youku.com") >= 0 || str.indexOf("iqiyi.com") >= 0 || str.indexOf("v.qq.com") >= 0 || str.indexOf("bilibili.com") >= 0 || str.indexOf("pptv.com") >= 0 || str.indexOf("bilibili.com") >= 0 || str.indexOf(".le.com") >= 0 || str.indexOf("mgtv.com") >= 0 || str.indexOf("gamezop.com") >= 0) {
            return true;
        }
        if (str.indexOf("m.baidu.com") >= 0 || str.indexOf("wap.sogou.com") >= 0 || str.indexOf("m.sogou.com") >= 0 || str.indexOf("3g.baidu.com") >= 0 || str.indexOf("yz.m.sm.cn") >= 0 || str.indexOf("fclick.baidu.com") >= 0) {
            return (nc.m2298A().m2323h().equals("coolapk") || nc.m2298A().m2323h().equals("beta")) ? false : true;
        }
        if (str.indexOf("hm.baidu.com") >= 0) {
            return true;
        }
        for (int i = 0; i < this.f1753q.size(); i++) {
            if (str.indexOf(this.f1753q.get(i)) >= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public void m1666u(int i, String str) {
        int indexOf = str.indexOf("##");
        int i2 = 0;
        if (indexOf > 0) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 2);
            if (substring.indexOf(",") < 0) {
                m1643G(substring, substring2);
                return;
            }
            String[] split = substring.split(",");
            while (i2 < split.length) {
                m1643G(split[i2], substring2);
                i2++;
            }
            return;
        }
        if (indexOf == 0) {
            int indexOf2 = str.indexOf("@");
            if (indexOf2 <= 0) {
                if (indexOf2 == 0) {
                    return;
                }
                str.indexOf("->");
                m1643G("*", str.substring(indexOf + 2));
                return;
            }
            String substring3 = str.substring(indexOf2 + 1);
            String substring4 = str.substring(indexOf + 2, indexOf2);
            if (substring3.indexOf(",") < 0) {
                m1643G(substring3, substring4);
                return;
            }
            String[] split2 = substring3.split(",");
            while (i2 < split2.length) {
                m1643G(split2[i2], substring4);
                i2++;
            }
        }
    }

    public void u0(BrowserActivity browserActivity) {
        this.f1755s = browserActivity;
        F0();
        v0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r9.indexOf("*") >= 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        m1670y(r9, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x012b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        r8.f1744h.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r9.indexOf("*") >= 0) goto L22;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1667v(String str) {
        StringBuilder sb;
        String substring;
        int i = 0;
        if (!str.startsWith("@@")) {
            if (str.indexOf("@#") >= 0) {
                int indexOf = str.indexOf("#@");
                if (indexOf > 0) {
                    String substring2 = str.substring(0, indexOf);
                    String substring3 = str.substring(indexOf + 3);
                    if (substring2.indexOf(",") >= 0) {
                        String[] split = substring2.split(",");
                        while (i < split.length) {
                            String str2 = substring3 + "@" + split[i];
                            this.f1746j.put(str2, str2);
                            i++;
                        }
                        return;
                    }
                    sb = new StringBuilder();
                    sb.append(substring3);
                    sb.append("@");
                    sb.append(substring2);
                } else {
                    if (indexOf == 0) {
                        substring = str.substring(3);
                        this.f1746j.put(substring, substring);
                        return;
                    }
                    int indexOf2 = str.indexOf("@");
                    if (indexOf2 <= 0) {
                        return;
                    }
                    String substring4 = str.substring(indexOf2 + 1);
                    String substring5 = str.substring(indexOf + 2, indexOf2);
                    if (substring4.indexOf(",") >= 0) {
                        String[] split2 = substring4.split(",");
                        while (i < split2.length) {
                            String str3 = substring5 + "@" + split2[i];
                            this.f1746j.put(str3, str3);
                            i++;
                        }
                        return;
                    }
                    sb = new StringBuilder();
                    sb.append(substring5);
                    sb.append("@");
                    sb.append(substring4);
                }
                substring = sb.toString();
                this.f1746j.put(substring, substring);
                return;
            }
            return;
        }
        String substring6 = str.indexOf("||") == 2 ? str.substring(4) : str.substring(2);
        int indexOf3 = substring6.indexOf("@");
        if (indexOf3 > 0) {
            String substring7 = substring6.substring(indexOf3 + 1);
            String substring8 = substring6.substring(0, indexOf3);
            if (substring7.indexOf(",") > 0) {
                for (String str4 : substring7.split(",")) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(substring8);
                    stringBuffer.append("@");
                    stringBuffer.append(str4);
                    String stringBuffer2 = stringBuffer.toString();
                    if (stringBuffer2.indexOf("*") >= 0) {
                        m1670y(stringBuffer2, false, true);
                    } else {
                        this.f1744h.add(stringBuffer2);
                    }
                }
            }
        }
    }

    public final void v0() {
        this.f1743g.add("jquery");
        this.f1743g.add("font");
        this.f1743g.add("bootstrap");
        this.f1743g.add("bdstatic.com");
        this.f1743g.add("m3u8");
        this.f1743g.add("mp4");
        this.f1743g.add("zhimg.com");
        this.f1743g.add("qhimg");
        this.f1743g.add("qiyi");
        this.f1743g.add("player");
        this.f1743g.add("qpic.cn");
        this.f1743g.add("gtimg");
        this.f1743g.add("netease");
        this.f1743g.add("bdimg.com");
        this.f1743g.add("ndstatic.cdn.bcebos.com");
        this.f1743g.add("wx.qq.com");
        this.f1743g.add("greasyfork.org");
        this.f1743g.add("cdn.jsdelivr.net");
        this.f1743g.add("vue");
        this.f1743g.add("angular");
        this.f1743g.add("cdnjs.cloudflare.com");
        this.f1743g.add("cdnjs.com");
        this.f1743g.add("github.com");
        this.f1743g.add("sinaimg.cn");
        this.f1743g.add("127.0.0.1");
        this.f1743g.add("m.taobao.com");
        this.f1743g.add("gstatic.com");
        this.f1743g.add("googleapis.com");
        this.f1743g.add("google.cn");
        this.f1743g.add("google.com");
        this.f1743g.add("facebook.com");
        this.f1743g.add("c.mipcdn.com");
        this.f1743g.add("vue");
        this.f1743g.add("DPlayer");
        this.f1743g.add("flv");
        this.f1743g.add("hls");
        this.f1743g.add("des.js");
    }

    /* renamed from: w */
    public void m1668w(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.indexOf("*") >= 0) {
            m1670y(lowerCase, false, false);
            return;
        }
        int indexOf = lowerCase.indexOf("@");
        if (indexOf > 0) {
            String substring = lowerCase.substring(indexOf + 1);
            String substring2 = lowerCase.substring(0, indexOf);
            if (substring.indexOf(",") > 0) {
                for (String str2 : substring.split(",")) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(substring2);
                    stringBuffer.append("@");
                    stringBuffer.append(str2);
                    String stringBuffer2 = stringBuffer.toString();
                    this.f1737a.put(stringBuffer2, stringBuffer2);
                }
                return;
            }
        }
        this.f1737a.put(lowerCase, lowerCase);
    }

    public final void w0() {
        String str;
        if (nc.m2298A().m2310M()) {
            m1638B(ee.m1062d().m1068g("ad-rule-core-rule-cn", "https://cdn.jsdelivr.net/gh/examplecode/ad-rules-for-xbrowser@latest/core-rule-cn.txt"), true);
            if (!nc.m2298A().m2312O()) {
                return;
            } else {
                str = ee.m1062d().m1068g("ad-rule-easylistchina", "https://easylist-downloads.adblockplus.org/easylistchina.txt");
            }
        } else {
            m1638B("https://filters.adtidy.org/extension/chromium/filters/11.txt", true);
            str = "https://easylist.to/easylist/easylist.txt";
        }
        m1638B(str, true);
    }

    /* renamed from: x */
    public void m1669x(C0387j c0387j) {
        C0387j i0 = i0(c0387j.f1777i);
        if (i0 != null) {
            String str = c0387j.f1769a;
            if (str != null) {
                i0.f1769a = str;
            }
            i0.f1771c = c0387j.f1771c;
            i0.f1770b = c0387j.f1770b;
            i0.f1776h = c0387j.f1776h;
        } else {
            W0(c0387j);
            this.f1748l.add(c0387j);
        }
        e1();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x017f A[Catch: all -> 0x0330, Exception -> 0x0333, TryCatch #5 {Exception -> 0x0333, all -> 0x0330, blocks: (B:3:0x0015, B:9:0x003b, B:12:0x005e, B:15:0x006b, B:20:0x00bd, B:29:0x0100, B:31:0x0104, B:33:0x0119, B:36:0x0163, B:38:0x016f, B:39:0x017b, B:40:0x0186, B:43:0x018f, B:48:0x01ad, B:49:0x0199, B:50:0x01b6, B:52:0x01cc, B:55:0x020d, B:58:0x021f, B:59:0x0229, B:61:0x0231, B:63:0x023f, B:68:0x0247, B:70:0x024b, B:75:0x0255, B:77:0x0258, B:81:0x0262, B:83:0x026e, B:86:0x0274, B:88:0x0278, B:93:0x0288, B:95:0x028c, B:98:0x02a0, B:79:0x0266, B:106:0x02c5, B:109:0x02d3, B:130:0x017f, B:132:0x012f, B:134:0x0137, B:140:0x014d, B:141:0x0152, B:143:0x0158, B:136:0x0147, B:151:0x010c, B:154:0x00f1), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016f A[Catch: all -> 0x0330, Exception -> 0x0333, TryCatch #5 {Exception -> 0x0333, all -> 0x0330, blocks: (B:3:0x0015, B:9:0x003b, B:12:0x005e, B:15:0x006b, B:20:0x00bd, B:29:0x0100, B:31:0x0104, B:33:0x0119, B:36:0x0163, B:38:0x016f, B:39:0x017b, B:40:0x0186, B:43:0x018f, B:48:0x01ad, B:49:0x0199, B:50:0x01b6, B:52:0x01cc, B:55:0x020d, B:58:0x021f, B:59:0x0229, B:61:0x0231, B:63:0x023f, B:68:0x0247, B:70:0x024b, B:75:0x0255, B:77:0x0258, B:81:0x0262, B:83:0x026e, B:86:0x0274, B:88:0x0278, B:93:0x0288, B:95:0x028c, B:98:0x02a0, B:79:0x0266, B:106:0x02c5, B:109:0x02d3, B:130:0x017f, B:132:0x012f, B:134:0x0137, B:140:0x014d, B:141:0x0152, B:143:0x0158, B:136:0x0147, B:151:0x010c, B:154:0x00f1), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cc A[Catch: all -> 0x0330, Exception -> 0x0333, TRY_LEAVE, TryCatch #5 {Exception -> 0x0333, all -> 0x0330, blocks: (B:3:0x0015, B:9:0x003b, B:12:0x005e, B:15:0x006b, B:20:0x00bd, B:29:0x0100, B:31:0x0104, B:33:0x0119, B:36:0x0163, B:38:0x016f, B:39:0x017b, B:40:0x0186, B:43:0x018f, B:48:0x01ad, B:49:0x0199, B:50:0x01b6, B:52:0x01cc, B:55:0x020d, B:58:0x021f, B:59:0x0229, B:61:0x0231, B:63:0x023f, B:68:0x0247, B:70:0x024b, B:75:0x0255, B:77:0x0258, B:81:0x0262, B:83:0x026e, B:86:0x0274, B:88:0x0278, B:93:0x0288, B:95:0x028c, B:98:0x02a0, B:79:0x0266, B:106:0x02c5, B:109:0x02d3, B:130:0x017f, B:132:0x012f, B:134:0x0137, B:140:0x014d, B:141:0x0152, B:143:0x0158, B:136:0x0147, B:151:0x010c, B:154:0x00f1), top: B:2:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean x0(String str, String str2, String str3, int i, boolean z) {
        String str4;
        long currentTimeMillis;
        StringBuilder sb;
        String str5;
        String str6;
        StringBuilder sb2;
        long j;
        String str7;
        boolean z2;
        long currentTimeMillis2;
        StringBuilder sb3;
        boolean z3;
        Integer num;
        Integer num2;
        HashMap<String, Integer> hashMap;
        String str8;
        long currentTimeMillis3;
        StringBuilder sb4;
        String str9 = str2;
        this.f1751o = 0;
        long currentTimeMillis4 = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            e = e;
            str4 = "] Execute ad-block cost: ";
        } catch (Throwable th) {
            th = th;
            str4 = "] Execute ad-block cost: ";
        }
        if (C0(str3, str9)) {
            currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis4;
            sb4 = new StringBuilder();
        } else {
            String m2996m = sc.m2996m(str2);
            Uri parse = Uri.parse(str3);
            String host = parse.getHost();
            parse.getPath();
            parse.getQuery();
            String m2996m2 = sc.m2996m(host);
            if (host != null) {
                boolean z4 = host.indexOf(str9) < 0;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(sc.m2997n(str3));
                stringBuffer.append('@');
                stringBuffer.append(str9);
                if (B0(str, str2, stringBuffer.toString(), str3, -1)) {
                    currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis4;
                    sb3 = new StringBuilder();
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(host);
                    stringBuffer2.append('@');
                    stringBuffer2.append(str9);
                    if (B0(str, str2, stringBuffer2.toString(), str3, -1)) {
                        currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis4;
                        sb3 = new StringBuilder();
                    } else {
                        if ((z && m2996m != null) || (str9 != null && this.f1742f.indexOf(str9) >= 0)) {
                            if (i != 4 && i != 4) {
                                if (this.f1749m == null || m2996m.indexOf(this.f1749m) < 0) {
                                    this.f1749m = m2996m.substring(0, m2996m.lastIndexOf(46));
                                }
                                String str10 = this.f1745i.get(m2996m);
                                str5 = m2996m;
                                str6 = str3;
                                if (str6.indexOf(this.f1749m) < 0) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= this.f1743g.size()) {
                                            z3 = true;
                                            break;
                                        }
                                        if (str6.indexOf(this.f1743g.get(i2)) >= 0) {
                                            z3 = false;
                                            break;
                                        }
                                        i2++;
                                    }
                                    if (str10 != null) {
                                        StringTokenizer stringTokenizer = new StringTokenizer(str10);
                                        while (stringTokenizer.hasMoreElements()) {
                                            if (str6.indexOf(stringTokenizer.nextToken()) > 0) {
                                            }
                                        }
                                    }
                                    num = this.f1747k.get(m2996m2);
                                    if (num == null) {
                                        hashMap = this.f1747k;
                                        num2 = Integer.valueOf(num.intValue() + 1);
                                    } else {
                                        num2 = 1;
                                        hashMap = this.f1747k;
                                    }
                                    hashMap.put(m2996m2, num2);
                                    if (num2.intValue() > 5) {
                                        if (str10 == null || str10.indexOf(m2996m2) < 0) {
                                            if (str10 == null) {
                                                str8 = m2996m2;
                                            } else {
                                                str8 = str10 + " " + m2996m2;
                                            }
                                            this.f1745i.put(str5, str8);
                                            m1665t(str9, str9, str8, 4);
                                        }
                                        z3 = false;
                                    }
                                    Log.d("ad-block", ">>>>>>> do block resource:" + str6);
                                    if (z3) {
                                        this.f1750n++;
                                        currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis4;
                                        sb3 = new StringBuilder();
                                    }
                                }
                                z3 = false;
                                num = this.f1747k.get(m2996m2);
                                if (num == null) {
                                }
                                hashMap.put(m2996m2, num2);
                                if (num2.intValue() > 5) {
                                }
                                Log.d("ad-block", ">>>>>>> do block resource:" + str6);
                                if (z3) {
                                }
                            }
                            j = System.currentTimeMillis() - currentTimeMillis4;
                            sb2 = new StringBuilder();
                            sb2.append("loop times:  [");
                            sb2.append(this.f1751o);
                            sb2.append("] Execute ad-block cost: ");
                            sb2.append(j);
                            Log.i("ad-block", sb2.toString());
                            return false;
                        }
                        str5 = m2996m;
                        str6 = str3;
                        if (!Q0(str, host, str2, str3, z4)) {
                            long currentTimeMillis5 = System.currentTimeMillis();
                            String[] T0 = T0(str6);
                            int i3 = 0;
                            int i4 = 0;
                            String str11 = str9;
                            while (i3 < this.f1741e.size()) {
                                C0388k c0388k = this.f1741e.get(i3);
                                long j2 = currentTimeMillis5;
                                if ((!c0388k.f1782e || !str11.equals(host)) && (c0388k.f1779b == null || c0388k.f1779b.indexOf(str5) >= 0)) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= T0.length) {
                                            z2 = false;
                                            break;
                                        }
                                        if (c0388k.f1780c.indexOf(T0[i5]) >= 0) {
                                            i4++;
                                            z2 = true;
                                            break;
                                        }
                                        i5++;
                                    }
                                    if (z2 && c0388k.m1675b(str6)) {
                                        if (c0388k.f1783f) {
                                            if (c0388k.f1779b == null) {
                                                j = System.currentTimeMillis() - currentTimeMillis4;
                                                sb2 = new StringBuilder();
                                            } else if (c0388k.f1779b != null && c0388k.f1779b.indexOf(str5) >= 0) {
                                                j = System.currentTimeMillis() - currentTimeMillis4;
                                                sb2 = new StringBuilder();
                                            }
                                            sb2.append("loop times:  [");
                                            sb2.append(this.f1751o);
                                            sb2.append("] Execute ad-block cost: ");
                                            sb2.append(j);
                                            Log.i("ad-block", sb2.toString());
                                            return false;
                                        }
                                        P0(str, str3, str2, c0388k.f1780c, 31);
                                        currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis4;
                                        sb3 = new StringBuilder();
                                    }
                                }
                                i3++;
                                str11 = str2;
                                currentTimeMillis5 = j2;
                            }
                            long j3 = currentTimeMillis5;
                            long currentTimeMillis6 = System.currentTimeMillis();
                            if (i4 > 200) {
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("cost  ");
                                str7 = "] Execute ad-block cost: ";
                                try {
                                    sb5.append(currentTimeMillis6 - j3);
                                    sb5.append("slow rule: url:");
                                    sb5.append(str6);
                                    sb5.append(" count:");
                                    sb5.append(i4);
                                    Log.i("ad-block", sb5.toString());
                                } catch (Exception e2) {
                                    e = e2;
                                    str4 = str7;
                                    try {
                                        e.printStackTrace();
                                        currentTimeMillis = System.currentTimeMillis() - currentTimeMillis4;
                                        sb = new StringBuilder();
                                        sb.append("loop times:  [");
                                        sb.append(this.f1751o);
                                        sb.append(str4);
                                        sb.append(currentTimeMillis);
                                        Log.i("ad-block", sb.toString());
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Log.i("ad-block", "loop times:  [" + this.f1751o + str4 + (System.currentTimeMillis() - currentTimeMillis4));
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str4 = str7;
                                    Log.i("ad-block", "loop times:  [" + this.f1751o + str4 + (System.currentTimeMillis() - currentTimeMillis4));
                                    throw th;
                                }
                            } else {
                                str7 = "] Execute ad-block cost: ";
                            }
                            Log.i("ad-block", "cost  " + (currentTimeMillis6 - j3) + "slow rule: url:" + str6 + " count:" + i4);
                            currentTimeMillis = System.currentTimeMillis() - currentTimeMillis4;
                            sb = new StringBuilder();
                            sb.append("loop times:  [");
                            sb.append(this.f1751o);
                            str4 = str7;
                            sb.append(str4);
                            sb.append(currentTimeMillis);
                            Log.i("ad-block", sb.toString());
                            return false;
                        }
                        currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis4;
                        sb3 = new StringBuilder();
                    }
                }
                sb3.append("loop times:  [");
                sb3.append(this.f1751o);
                sb3.append("] Execute ad-block cost: ");
                sb3.append(currentTimeMillis2);
                Log.i("ad-block", sb3.toString());
                return true;
            }
            currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis4;
            sb4 = new StringBuilder();
        }
        sb4.append("loop times:  [");
        sb4.append(this.f1751o);
        sb4.append("] Execute ad-block cost: ");
        sb4.append(currentTimeMillis3);
        Log.i("ad-block", sb4.toString());
        return false;
    }

    /* renamed from: y */
    public final void m1670y(String str, boolean z, boolean z2) {
        C0388k c0388k = new C0388k(this, str, z, z2);
        if (c0388k.m1674a()) {
            this.f1741e.add(c0388k);
        }
    }

    public boolean y0(String str) {
        return this.f1746j.get(str) == null;
    }

    /* renamed from: z */
    public void m1671z(String str, String str2, int i) {
        String m2997n;
        StringBuilder sb;
        if (i != 0) {
            if (i == 2) {
                m1665t(Uri.parse(str).getHost(), null, null, -1);
            } else if (i == 1) {
                m2997n = sc.m2997n(str);
                sb = new StringBuilder();
            }
            m1649M();
        }
        m2997n = Uri.parse(str).getHost();
        sb = new StringBuilder();
        sb.append(m2997n);
        sb.append("@");
        sb.append(str2);
        m1665t(sb.toString(), str2, null, -1);
        m1649M();
    }

    public boolean z0(String str) {
        return this.f1738b.get(str) != null;
    }
}

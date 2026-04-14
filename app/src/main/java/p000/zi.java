package p000;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p000.nk;

/* loaded from: classes.dex */
public class zi {

    /* renamed from: g */
    public static zi f3845g;

    /* renamed from: c */
    public lk f3848c;

    /* renamed from: e */
    public boolean f3850e;

    /* renamed from: a */
    public boolean f3846a = false;

    /* renamed from: b */
    public int f3847b = Integer.MIN_VALUE;

    /* renamed from: d */
    public HashMap<String, li> f3849d = new HashMap<>();

    /* renamed from: f */
    public int f3851f = 0;

    /* renamed from: zi$a */
    public class RunnableC0773a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3852a;

        public RunnableC0773a(zi ziVar, String str) {
            this.f3852a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(BrowserActivity.M0(), this.f3852a, 1).show();
        }
    }

    /* renamed from: zi$b */
    public class RunnableC0774b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3853a;

        /* renamed from: b */
        public final /* synthetic */ li f3854b;

        /* renamed from: zi$b$a */
        public class a extends hg {

            /* renamed from: zi$b$a$a, reason: collision with other inner class name */
            public class DialogC0799a extends nf {
                public DialogC0799a(Context context) {
                    super(context);
                }

                @Override // p000.nf
                /* renamed from: b */
                public void mo532b() {
                }

                @Override // p000.nf
                /* renamed from: c */
                public void mo533c() {
                    RunnableC0774b.this.f3854b.m2139v();
                    RunnableC0774b.this.f3854b.m2122c();
                    RunnableC0774b.this.f3854b.m2121b(7);
                    zi.this.f3847b = -2147483136;
                    RunnableC0774b runnableC0774b = RunnableC0774b.this;
                    zi.this.m3835w(runnableC0774b.f3854b, true);
                }
            }

            /* renamed from: zi$b$a$b */
            public class b extends nf {
                public b(Context context) {
                    super(context);
                }

                @Override // p000.nf
                /* renamed from: b */
                public void mo532b() {
                }

                @Override // p000.nf
                /* renamed from: c */
                public void mo533c() {
                    RunnableC0774b.this.f3854b.m2140w();
                    RunnableC0774b.this.f3854b.m2122c();
                    RunnableC0774b.this.f3854b.m2121b(2);
                    zi.this.f3847b = -2147483647;
                    RunnableC0774b runnableC0774b = RunnableC0774b.this;
                    zi.this.m3835w(runnableC0774b.f3854b, true);
                }
            }

            public a(BrowserActivity browserActivity, String str) {
                super(browserActivity, str);
            }

            @Override // p000.hg
            /* renamed from: b */
            public void mo1499b(int i) {
                nf bVar;
                String string;
                BrowserActivity M0;
                int i2;
                if (i == 0) {
                    bVar = new DialogC0799a(BrowserActivity.M0());
                    string = BrowserActivity.M0().getString(R.string.str_found_sync_conflict);
                    M0 = BrowserActivity.M0();
                    i2 = R.string.str_warn_overide_server_side;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            RunnableC0774b.this.f3854b.m2120a();
                            RunnableC0774b.this.f3854b.m2132o();
                            RunnableC0774b.this.f3854b.m2121b(7);
                            zi.this.f3851f = 1;
                            zi.m3814b(zi.this, -2146959360);
                            RunnableC0774b runnableC0774b = RunnableC0774b.this;
                            zi.this.m3835w(runnableC0774b.f3854b, true);
                            return;
                        }
                        return;
                    }
                    bVar = new b(BrowserActivity.M0());
                    string = BrowserActivity.M0().getString(R.string.str_found_sync_conflict);
                    M0 = BrowserActivity.M0();
                    i2 = R.string.str_warn_overide_client_side;
                }
                bVar.m2364d(string, M0.getString(i2));
            }
        }

        public RunnableC0774b(String str, li liVar) {
            this.f3853a = str;
            this.f3854b = liVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            new a(BrowserActivity.M0(), this.f3853a).show();
        }
    }

    /* renamed from: zi$c */
    public class RunnableC0775c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3859a;

        public RunnableC0775c(String str) {
            this.f3859a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            zi.this.m3837y(this.f3859a);
        }
    }

    /* renamed from: zi$d */
    public class RunnableC0776d implements Runnable {

        /* renamed from: zi$d$a */
        public class a extends ig {

            /* renamed from: zi$d$a$a, reason: collision with other inner class name */
            public class DialogC0800a extends nf {
                public DialogC0800a(Context context) {
                    super(context);
                }

                @Override // p000.nf
                /* renamed from: b */
                public void mo532b() {
                }

                @Override // p000.nf
                /* renamed from: c */
                public void mo533c() {
                    zi.this.m3831s(true);
                }
            }

            public a(BrowserActivity browserActivity) {
                super(browserActivity);
            }

            @Override // p000.ig
            /* renamed from: b */
            public void mo1692b(int i) {
                if (i == 0) {
                    new DialogC0800a(BrowserActivity.M0()).m2364d(BrowserActivity.M0().getString(R.string.str_force_override), BrowserActivity.M0().getString(R.string.str_force_override_desc));
                } else if (i == 1) {
                    zi.this.m3829q(true);
                }
            }
        }

        public RunnableC0776d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new a(BrowserActivity.M0()).show();
        }
    }

    /* renamed from: zi$e */
    public class C0777e implements uj {

        /* renamed from: a */
        public final /* synthetic */ li f3864a;

        /* renamed from: b */
        public final /* synthetic */ boolean f3865b;

        public C0777e(li liVar, boolean z) {
            this.f3864a = liVar;
            this.f3865b = z;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            zi.m3814b(zi.this, -2147418112);
            zi.this.m3822i();
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r8.f3865b != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0080, code lost:
        
            r8.f3864a.m2134q();
            r8.f3864a.m2132o();
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x008a, code lost:
        
            p000.zi.m3814b(r8.f3866c, -2147483392);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        
            if (r8.f3864a.m2127j() == 1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00fb, code lost:
        
            if (r8.f3864a.m2127j() == 1) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x007e, code lost:
        
            if (r8.f3865b != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
        
            if (r8.f3864a.m2127j() == 1) goto L33;
         */
        @Override // p000.uj
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo476b(pk pkVar) {
            if (pkVar.m2705n() == 200) {
                String m2707p = pkVar.m2707p("Content-Type");
                if (m2707p != null && m2707p.indexOf("/json") >= 0) {
                    try {
                        try {
                            this.f3864a.m2138u(pkVar.m2702k().m2827Q());
                            pkVar.m2702k().close();
                        } catch (Exception e) {
                            e.printStackTrace();
                            pkVar.m2702k().close();
                            if (this.f3864a.m2127j() == 6) {
                                zi.this.f3850e = true;
                            } else if (this.f3864a.m2127j() != 5) {
                                if (this.f3864a.m2127j() != 9) {
                                }
                            }
                        }
                        if (this.f3864a.m2127j() == 6) {
                            zi.this.f3850e = true;
                        } else {
                            if (this.f3864a.m2127j() != 5) {
                                if (this.f3864a.m2127j() != 9) {
                                }
                                zi.m3814b(zi.this, -2147483644);
                                this.f3864a.m2121b(1);
                            }
                            zi.this.m3833u(this.f3864a);
                        }
                    } catch (Throwable th) {
                        pkVar.m2702k().close();
                        if (this.f3864a.m2127j() == 6) {
                            zi.this.f3850e = true;
                            if (this.f3865b) {
                                this.f3864a.m2134q();
                                this.f3864a.m2132o();
                                zi.m3814b(zi.this, -2147483392);
                            }
                            throw th;
                        }
                        if (this.f3864a.m2127j() == 5) {
                            zi.this.m3833u(this.f3864a);
                        } else if (this.f3864a.m2127j() == 9) {
                            zi.m3814b(zi.this, -2147483644);
                            this.f3864a.m2121b(1);
                        }
                        throw th;
                    }
                }
            } else {
                zi.m3814b(zi.this, -2147352576);
            }
            zi.this.m3822i();
        }
    }

    /* renamed from: zi$f */
    public class C0778f implements uj {

        /* renamed from: a */
        public final /* synthetic */ li f3867a;

        public C0778f(li liVar) {
            this.f3867a = liVar;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            zi.m3814b(zi.this, -2147418112);
            zi.this.m3822i();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v7, types: [qk] */
        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            zi ziVar;
            int i;
            if (pkVar.m2705n() == 200) {
                String m2707p = pkVar.m2707p("Content-Type");
                if (m2707p != null) {
                    try {
                        if (m2707p.indexOf("/json") >= 0) {
                            try {
                                this.f3867a.m2138u(pkVar.m2702k().m2827Q());
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } finally {
                        pkVar.m2702k().close();
                    }
                }
                ziVar = zi.this;
                i = -2147481600;
            } else {
                ziVar = zi.this;
                i = -2147352576;
            }
            zi.m3814b(ziVar, i);
            zi.this.m3822i();
        }
    }

    /* renamed from: zi$g */
    public class C0779g implements uj {

        /* renamed from: a */
        public final /* synthetic */ li f3869a;

        public C0779g(li liVar) {
            this.f3869a = liVar;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            zi.this.m3834v("sync to server failed,make sure the network is available");
            zi.this.m3822i();
        }

        @Override // p000.uj
        /* renamed from: b */
        public void mo476b(pk pkVar) {
            zi ziVar;
            int i;
            if (pkVar.m2705n() == 200) {
                i = -2147481600;
                try {
                    try {
                        this.f3869a.m2138u(pkVar.m2702k().m2827Q());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    pkVar.m2702k().close();
                    zi.this.f3850e = true;
                    this.f3869a.m2122c();
                    ziVar = zi.this;
                } catch (Throwable th) {
                    pkVar.m2702k().close();
                    zi.this.f3850e = true;
                    this.f3869a.m2122c();
                    zi.m3814b(zi.this, -2147481600);
                    throw th;
                }
            } else {
                ziVar = zi.this;
                i = -2147352576;
            }
            zi.m3814b(ziVar, i);
            zi.this.m3822i();
        }
    }

    /* renamed from: zi$h */
    public class C0780h implements uj {

        /* renamed from: a */
        public final /* synthetic */ li f3871a;

        public C0780h(li liVar) {
            this.f3871a = liVar;
        }

        @Override // p000.uj
        /* renamed from: a */
        public void mo475a(nk nkVar, IOException iOException) {
            zi.this.m3834v("sync to server failed,make sure the network is available");
            zi.this.m3822i();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        
            if (r10.f3871a.m2127j() == 5) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0088, code lost:
        
            r10.f3872b.f3850e = true;
            r10.f3871a.m2122c();
            p000.zi.m3814b(r10.f3872b, -2147481600);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
        
            p000.zi.m3814b(r10.f3872b, -2146959360);
            r10.f3872b.m3833u(r10.f3871a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
        
            if (r10.f3871a.m2127j() == 5) goto L27;
         */
        @Override // p000.uj
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo476b(pk pkVar) {
            if (pkVar.m2705n() == 200) {
                try {
                    try {
                        this.f3871a.m2138u(pkVar.m2702k().m2827Q());
                        pkVar.m2702k().close();
                    } catch (Exception e) {
                        e.printStackTrace();
                        pkVar.m2702k().close();
                        if (this.f3871a.m2127j() != 8) {
                            if (this.f3871a.m2127j() != 11) {
                            }
                        }
                    }
                    if (this.f3871a.m2127j() != 8) {
                        if (this.f3871a.m2127j() != 11) {
                        }
                        zi.m3814b(zi.this, -2147483640);
                    }
                    zi.m3814b(zi.this, -2147482624);
                } catch (Throwable th) {
                    pkVar.m2702k().close();
                    if (this.f3871a.m2127j() == 8) {
                        zi.m3814b(zi.this, -2147482624);
                    } else if (this.f3871a.m2127j() == 11) {
                        zi.m3814b(zi.this, -2147483640);
                    } else if (this.f3871a.m2127j() == 5) {
                        zi.m3814b(zi.this, -2146959360);
                        zi.this.m3833u(this.f3871a);
                    } else {
                        zi.this.f3850e = true;
                        this.f3871a.m2122c();
                        zi.m3814b(zi.this, -2147481600);
                    }
                    throw th;
                }
            } else {
                zi.m3814b(zi.this, -2147352576);
            }
            zi.this.m3822i();
        }
    }

    public zi() {
        this.f3848c = null;
        this.f3848c = new lk();
    }

    /* renamed from: b */
    public static /* synthetic */ int m3814b(zi ziVar, int i) {
        int i2 = i | ziVar.f3847b;
        ziVar.f3847b = i2;
        return i2;
    }

    /* renamed from: k */
    public static zi m3821k() {
        if (f3845g == null) {
            f3845g = new zi();
        }
        return f3845g;
    }

    /* renamed from: i */
    public final synchronized void m3822i() {
        String string;
        Log.i("check-state", ">>>> call check sync state" + this.f3851f);
        int i = this.f3851f + (-1);
        this.f3851f = i;
        if (i <= 0) {
            this.f3846a = false;
            if ((this.f3847b & (-2147418112)) == -2147418112) {
                string = BrowserActivity.M0().getString(R.string.toast_sync_network_not_available);
            } else if ((this.f3847b & (-2147352576)) == -2147352576) {
                string = BrowserActivity.M0().getString(R.string.toast_sync_service_response_error);
            } else if ((this.f3847b & (-2147221504)) == -2147221504) {
                string = BrowserActivity.M0().getString(R.string.toast_sync_timeout);
            } else if ((this.f3847b & (-2147483647)) == -2147483647) {
                if ((this.f3847b & (-2146959360)) != -2146959360) {
                    string = (this.f3847b & (-2147483392)) == -2147483392 ? BrowserActivity.M0().getString(R.string.toast_sync_user_data_ok) : (this.f3847b & (-2147483644)) == -2147483644 ? BrowserActivity.M0().getString(R.string.toast_sync_client_side_is_latest) : BrowserActivity.M0().getString(R.string.toast_sync_user_data_ok);
                }
            } else if ((this.f3847b & (-2147483646)) == -2147483646) {
                m3821k().m3827o();
            } else if ((this.f3847b & (-2147483136)) == -2147483136) {
                if ((this.f3847b & (-2146959360)) == -2146959360) {
                    string = BrowserActivity.M0().getString(R.string.toast_sync_to_remote);
                } else if ((this.f3847b & (-2147481600)) == -2147481600) {
                    string = BrowserActivity.M0().getString(R.string.toast_sync_to_remote);
                } else if ((this.f3847b & (-2147483640)) == -2147483640) {
                    BrowserActivity.M0().runOnUiThread(new RunnableC0776d());
                } else {
                    string = (this.f3847b & (-2147482624)) == -2147482624 ? BrowserActivity.M0().getString(R.string.toast_sync_server_side_is_latest) : BrowserActivity.M0().getString(R.string.toast_sync_to_remote);
                }
            }
            m3834v(string);
        } else if ((this.f3847b & (-2147221504)) == -2147221504) {
            string = BrowserActivity.M0().getString(R.string.toast_sync_timeout);
            m3834v(string);
        }
    }

    /* renamed from: j */
    public void m3823j() {
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            this.f3849d.get(it.next()).m2122c();
        }
    }

    /* renamed from: l */
    public final String m3824l(String str) {
        int i;
        BrowserActivity M0 = BrowserActivity.M0();
        if (str.equals("syncable_ad_rule")) {
            i = R.string.str_res_name_custom_rules;
        } else if (str.equals("syncable_quick_access")) {
            i = R.string.str_res_name_qa;
        } else if (str.equals("syncable_bookmark")) {
            i = R.string.str_res_name_bookmark;
        } else if (str.equals("syncable_host")) {
            i = R.string.str_res_name_site_config;
        } else if (str.equals("syncable_setting")) {
            i = R.string.str_res_name_config;
        } else if (str.equals("syncable_menu")) {
            i = R.string.str_res_name_main_menu;
        } else if (str.equals("syncable_tool_menu")) {
            i = R.string.str_res_name_toolmenu;
        } else if (str.equals("syncable_context_menu")) {
            i = R.string.str_res_name_context_menu;
        } else {
            if (!str.equals("syncable_user_script")) {
                return str.equals("syncable_user_info") ? "User-info" : "unknown";
            }
            i = R.string.str_res_name_scripts;
        }
        return M0.getString(i);
    }

    /* renamed from: m */
    public li m3825m(String str) {
        return this.f3849d.get(str);
    }

    /* renamed from: n */
    public void m3826n() {
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            this.f3849d.get(it.next()).m2129l();
        }
    }

    /* renamed from: o */
    public void m3827o() {
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            li liVar = this.f3849d.get(it.next());
            liVar.f2138i = false;
            liVar.m2132o();
            liVar.m2133p();
        }
    }

    /* renamed from: p */
    public void m3828p() {
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            this.f3849d.get(it.next()).m2135r();
        }
        m3829q(false);
    }

    /* renamed from: q */
    public synchronized void m3829q(boolean z) {
        if (this.f3846a) {
            return;
        }
        this.f3846a = true;
        this.f3847b = Integer.MIN_VALUE;
        if (z) {
            this.f3847b = Integer.MIN_VALUE | (-2147483647);
        } else {
            this.f3847b = Integer.MIN_VALUE | (-2147483646);
        }
        this.f3851f = 0;
        m3837y("sync-btn-pull");
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            li liVar = this.f3849d.get(it.next());
            liVar.m2121b(2);
            if (liVar.f2139j) {
                this.f3851f++;
                m3835w(liVar, z);
            }
        }
    }

    /* renamed from: r */
    public void m3830r() {
        m3831s(false);
    }

    /* renamed from: s */
    public void m3831s(boolean z) {
        if (this.f3846a) {
            return;
        }
        this.f3846a = true;
        this.f3851f = 0;
        this.f3847b = Integer.MIN_VALUE;
        this.f3847b = Integer.MIN_VALUE | (-2147483136);
        m3837y("sync-btn-push");
        Iterator<String> it = this.f3849d.keySet().iterator();
        while (it.hasNext()) {
            li liVar = this.f3849d.get(it.next());
            liVar.m2121b(z ? 14 : 7);
            if (liVar.f2139j) {
                this.f3851f++;
                m3835w(liVar, true);
            }
        }
    }

    /* renamed from: t */
    public void m3832t(li liVar) {
        this.f3849d.put(liVar.m2126i(), liVar);
    }

    /* renamed from: u */
    public final void m3833u(li liVar) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0774b(m3824l(liVar.m2126i()), liVar));
    }

    /* renamed from: v */
    public final void m3834v(String str) {
        BrowserActivity.M0().runOnUiThread(new RunnableC0773a(this, str));
    }

    /* renamed from: w */
    public final void m3835w(li liVar, boolean z) {
        if (liVar.m2127j() == 0) {
            liVar.m2129l();
            return;
        }
        int i = 2;
        if (liVar.m2127j() != 1) {
            try {
                if (liVar.m2127j() == 2) {
                    if (!liVar.f2139j) {
                        return;
                    }
                    liVar.m2130m();
                    String str = he.m1471k().m1494v() + "/pull";
                    Log.i("sync-resource", "pull:" + liVar.m2126i() + " url:" + str);
                    byte[] bytes = liVar.m2124g().getBytes();
                    wc.m3374c(bytes);
                    ok m2582f = ok.m2582f(jk.m1824c("text/json"), bytes);
                    nk.C0490b c0490b = new nk.C0490b();
                    c0490b.m2403m(str);
                    c0490b.m2400j(m2582f);
                    this.f3848c.m2170z(c0490b.m2397g()).m3137e(new C0777e(liVar, z));
                } else if (liVar.m2127j() != 13) {
                    i = 7;
                    if (liVar.m2127j() == 4) {
                        if (!z) {
                            liVar.m2122c();
                            return;
                        }
                    } else if (liVar.m2127j() == 14) {
                        if (!z) {
                            return;
                        }
                        liVar.m2139v();
                        String str2 = he.m1471k().m1494v() + "/push?override=true";
                        Log.i("sync-resource", "force push :" + liVar.m2126i() + "  " + str2);
                        byte[] bytes2 = liVar.m2125h().getBytes();
                        wc.m3374c(bytes2);
                        ok m2582f2 = ok.m2582f(jk.m1824c("text/json"), rc.m2850b(bytes2));
                        nk.C0490b c0490b2 = new nk.C0490b();
                        c0490b2.m2403m(str2);
                        c0490b2.m2396f("Content-Encoding", "gzip");
                        c0490b2.m2400j(m2582f2);
                        this.f3848c.m2170z(c0490b2.m2397g()).m3137e(new C0779g(liVar));
                    } else {
                        if (liVar.m2127j() != 7) {
                            return;
                        }
                        Log.i("xsync", "do push resource :" + liVar.m2126i() + " version: " + liVar.m2128k());
                        if (!z) {
                            return;
                        }
                        liVar.m2131n();
                        liVar.m2130m();
                        String str3 = he.m1471k().m1494v() + "/push";
                        byte[] bytes3 = liVar.m2125h().getBytes();
                        wc.m3374c(bytes3);
                        ok m2582f3 = ok.m2582f(jk.m1824c("text/json"), rc.m2850b(bytes3));
                        nk.C0490b c0490b3 = new nk.C0490b();
                        c0490b3.m2403m(str3);
                        c0490b3.m2396f("Content-Encoding", "gzip");
                        c0490b3.m2400j(m2582f3);
                        this.f3848c.m2170z(c0490b3.m2397g()).m3137e(new C0780h(liVar));
                    }
                } else {
                    if (!liVar.f2139j) {
                        return;
                    }
                    liVar.m2130m();
                    String str4 = he.m1471k().m1494v() + "/pull";
                    Log.i("sync-resource", "pull:" + liVar.m2126i() + " url:" + str4);
                    byte[] bytes4 = liVar.m2124g().getBytes();
                    wc.m3374c(bytes4);
                    ok m2582f4 = ok.m2582f(jk.m1824c("text/json"), bytes4);
                    nk.C0490b c0490b4 = new nk.C0490b();
                    c0490b4.m2403m(str4);
                    c0490b4.m2400j(m2582f4);
                    this.f3848c.m2170z(c0490b4.m2397g()).m3137e(new C0778f(liVar));
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                m3822i();
                return;
            }
        }
        if (liVar.m2141x()) {
            liVar.m2121b(6);
            m3835w(liVar, z);
        }
        liVar.m2121b(i);
        m3835w(liVar, z);
    }

    /* renamed from: x */
    public void m3836x(String str, boolean z) {
        li m3825m = m3821k().m3825m(str);
        if (m3825m != null) {
            m3835w(m3825m, z);
        }
    }

    /* renamed from: y */
    public final void m3837y(String str) {
        Log.i("update-status", ">>>>> update sync status ");
        if (!this.f3846a) {
            BrowserActivity.M0().m666Z("nav_call_update_btn_status('" + str + "','Button text',0)");
            return;
        }
        BrowserActivity.M0().m666Z("nav_call_update_btn_status('" + str + "','Status text',1)");
        BrowserActivity.M0().r0().postDelayed(new RunnableC0775c(str), 300L);
    }
}

package p000;

import android.util.Log;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class sd {

    /* renamed from: c */
    public static sd f2958c;

    /* renamed from: a */
    public boolean f2959a = false;

    /* renamed from: b */
    public BrowserActivity f2960b = null;

    /* renamed from: sd$a */
    public class RunnableC0596a implements Runnable {

        /* renamed from: sd$a$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                sd.this.f2960b.f1("x:theme");
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0596a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m973i(BrowserActivity.M0().v0(), BrowserActivity.M0().getResources().getString(R.string.message_theme_tips), BrowserActivity.M0().getResources().getString(R.string.btn_text_set), new a(), false);
        }
    }

    /* renamed from: sd$b */
    public class RunnableC0597b implements Runnable {

        /* renamed from: sd$b$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                sd.this.f2960b.f1("x:addon");
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0597b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m973i(BrowserActivity.M0().v0(), BrowserActivity.M0().getResources().getString(R.string.message_update_qr_scan_addon), BrowserActivity.M0().getResources().getString(R.string.btn_text_install), new a(), false);
        }
    }

    /* renamed from: sd$c */
    public class RunnableC0598c implements Runnable {

        /* renamed from: sd$c$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a(RunnableC0598c runnableC0598c) {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0598c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m970f(sd.this.f2960b.v0(), sd.this.f2960b.getString(R.string.tips_open_link_in_bg), new a(this), false);
        }
    }

    /* renamed from: sd$d */
    public class RunnableC0599d implements Runnable {

        /* renamed from: sd$d$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a(RunnableC0599d runnableC0599d) {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0599d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.m965b().m970f(sd.this.f2960b.v0(), sd.this.f2960b.getString(R.string.tips_long_press_to_delete), new a(this), false);
        }
    }

    /* renamed from: a */
    public static sd m3007a() {
        if (f2958c == null) {
            f2958c = new sd();
        }
        return f2958c;
    }

    /* renamed from: b */
    public boolean m3008b(int i) {
        String m2879T = rd.m2851M().m2879T("showed_tips", "");
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(i);
        sb.append("]");
        return m2879T.indexOf(sb.toString()) >= 0;
    }

    /* renamed from: c */
    public void m3009c(BrowserActivity browserActivity) {
        this.f2960b = browserActivity;
    }

    /* renamed from: d */
    public void m3010d(int i) {
        String m2879T = rd.m2851M().m2879T("showed_tips", "");
        String str = "[" + i + "]";
        if (m3008b(i)) {
            return;
        }
        rd.m2851M().A0("showed_tips", m2879T + "," + str);
    }

    /* renamed from: e */
    public final void m3011e() {
        dd.m965b().m970f(this.f2960b.v0(), this.f2960b.getString(R.string.tips_ad_block), null, false);
        this.f2959a = true;
    }

    /* renamed from: f */
    public final void m3012f() {
        dd.m965b().m970f(this.f2960b.v0(), this.f2960b.getString(R.string.web_str_support_instant_tran_desc), null, false);
        this.f2959a = true;
    }

    /* renamed from: g */
    public final void m3013g() {
        dd.m965b().m970f(this.f2960b.v0(), this.f2960b.getString(R.string.tips_multi_bm), null, false);
        this.f2959a = true;
    }

    /* renamed from: h */
    public void m3014h(int i) {
        m3015i(i, true);
    }

    /* renamed from: i */
    public void m3015i(int i, boolean z) {
        if ((!rd.m2851M().m2862A().equals("browser") || this.f2959a) && z) {
            return;
        }
        if ((System.currentTimeMillis() - rd.m2851M().m2875O("last_tip_show_times", 0L) >= 10 || !z) && !m3008b(i)) {
            Log.i("tips", "prepare show tips >>>>>>>>>>>>> tips id:" + i);
            if (i == 3) {
                m3016j();
            } else if (i == 6) {
                m3017k();
            } else if (i == 17) {
                m3011e();
            } else if (i == 19) {
                m3012f();
            } else if (i == 21) {
                m3013g();
            } else if (i == 31) {
                m3018l();
            } else if (i == 109) {
                m3019m();
            }
            m3010d(i);
            rd.m2851M().z0("last_tip_show_times", System.currentTimeMillis());
        }
    }

    /* renamed from: j */
    public final void m3016j() {
        this.f2959a = true;
        this.f2960b.r0().postDelayed(new RunnableC0599d(), 6000L);
    }

    /* renamed from: k */
    public void m3017k() {
        this.f2959a = true;
        this.f2960b.r0().postDelayed(new RunnableC0598c(), 6000L);
    }

    /* renamed from: l */
    public final void m3018l() {
        this.f2959a = true;
        this.f2960b.r0().postDelayed(new RunnableC0597b(), 6000L);
    }

    /* renamed from: m */
    public final void m3019m() {
        this.f2959a = true;
        this.f2960b.r0().postDelayed(new RunnableC0596a(), 1000L);
    }
}

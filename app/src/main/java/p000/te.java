package p000;

import android.content.Context;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class te extends pe {

    /* renamed from: te$a */
    public class RunnableC0623a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f3072a;

        /* renamed from: b */
        public final /* synthetic */ String f3073b;

        /* renamed from: c */
        public final /* synthetic */ String f3074c;

        /* renamed from: d */
        public final /* synthetic */ Context f3075d;

        /* renamed from: e */
        public final /* synthetic */ String f3076e;

        /* renamed from: te$a$a */
        public class a implements MessageBoxBase.InterfaceC0102b {
            public a() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: a */
            public void mo473a() {
                BrowserActivity.M0().f1(RunnableC0623a.this.f3074c);
                RunnableC0623a runnableC0623a = RunnableC0623a.this;
                te.this.m2677c(runnableC0623a.f3075d, "message_" + RunnableC0623a.this.f3076e);
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            /* renamed from: b */
            public void mo474b() {
            }

            @Override // com.mmbox.widget.messagebox.MessageBoxBase.InterfaceC0102b
            public void onDismiss() {
            }
        }

        public RunnableC0623a(String str, String str2, String str3, Context context, String str4) {
            this.f3072a = str;
            this.f3073b = str2;
            this.f3074c = str3;
            this.f3075d = context;
            this.f3076e = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3072a != null && this.f3073b != null) {
                dd.m965b().m973i(BrowserActivity.M0().v0(), this.f3072a, this.f3073b, new a(), true);
            }
            rd.m2851M().A0("last_cmd_message_id", this.f3076e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0072  */
    @Override // p000.ve
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo2804a(Context context, ih ihVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        JSONObject jSONObject;
        JSONObject m3089e;
        JSONObject m3089e2;
        if (ihVar.f1798b != null) {
            String str10 = null;
            try {
                jSONObject = new JSONObject(ihVar.f1798b);
                m3089e = tc.m3089e(jSONObject, "message");
                m3089e2 = tc.m3089e(jSONObject, "btn_txt");
                str3 = tc.m3092h(jSONObject, "target_url");
            } catch (Exception e) {
                e = e;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            try {
                str4 = tc.m3092h(jSONObject, "msg_id");
                try {
                    str5 = tc.m3092h(m3089e, "default");
                    try {
                        str2 = tc.m3092h(m3089e2, "default");
                        try {
                            str9 = tc.m3092h(m3089e, nc.m2298A().m2301D());
                        } catch (Exception e2) {
                            e = e2;
                            str = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str = null;
                        str2 = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = null;
                    str2 = null;
                    str5 = null;
                }
            } catch (Exception e5) {
                e = e5;
                str = null;
                str2 = null;
                str4 = null;
                str5 = str4;
                if (str10 == null) {
                    str10 = str5;
                }
                if (str == null) {
                    str = str2;
                }
                e.printStackTrace();
                str6 = str4;
                str7 = str5;
                str8 = str3;
                String str11 = str10;
                str10 = str;
                str9 = str11;
                if (str9 == null) {
                }
                if (str10 == null) {
                }
                if (str8 == null) {
                    return;
                } else {
                    return;
                }
            }
            try {
                str10 = tc.m3092h(m3089e2, nc.m2298A().m2301D());
            } catch (Exception e6) {
                e = e6;
                String str12 = str10;
                str10 = str9;
                str = str12;
                if (str10 == null) {
                }
                if (str == null) {
                }
                e.printStackTrace();
                str6 = str4;
                str7 = str5;
                str8 = str3;
                String str112 = str10;
                str10 = str;
                str9 = str112;
                if (str9 == null) {
                }
                if (str10 == null) {
                }
                if (str8 == null) {
                }
            }
            if (m2676b(context, jSONObject)) {
                str6 = str4;
                str7 = str5;
                str8 = str3;
                String str13 = str9 == null ? str7 : str9;
                String str14 = str10 == null ? str2 : str10;
                if (str8 == null || str13 == null || str14 == null || rd.m2851M().m2879T("last_cmd_message_id", "").equals(str6)) {
                    return;
                }
                BrowserActivity.M0().r0().postDelayed(new RunnableC0623a(str13, str14, str8, context, str6), 5000L);
            }
        }
    }
}

package p000;

import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class yi extends ki {

    /* renamed from: e */
    public static int f3677e;

    /* renamed from: yi$a */
    public class C0731a implements MessageQueue.IdleHandler {
        public C0731a() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            if (rd.m2851M().f0 && yi.f3677e % 10 == 0) {
                rd.m2851M().m2892o(false);
            }
            yi.this.m3612k();
            return false;
        }
    }

    /* renamed from: yi$b */
    public class C0732b implements MessageQueue.IdleHandler {
        public C0732b() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            Log.i("save-tabs", ">>>>>>>>>>> do  save tabs >>>>>>>>>>>>>>>");
            BrowserActivity.M0().l0().m2059I(rd.m2851M().m2881V());
            yi.this.m3613l();
            return false;
        }
    }

    /* renamed from: yi$c */
    public class RunnableC0733c implements Runnable {
        public RunnableC0733c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(BrowserActivity.M0(), "Hello Async message", 0).show();
            yi.this.m1928b();
        }
    }

    @Override // p000.ki
    /* renamed from: a */
    public boolean mo1927a(int i, String str, Object obj) {
        StringBuilder sb;
        if (i != 0) {
            if (i == 1) {
                cj.m496z().m524r();
                cj.m496z().m525s();
            } else if (i == 2) {
                int i2 = f3677e;
                if (i2 > 0 && i2 % 30 == 0) {
                    cj.m496z().m518l(false);
                    Log.i("user-event", "prepare backup " + f3677e);
                }
                if (cj.m496z().m501E()) {
                    zi.m3821k().m3823j();
                }
                rd.m2851M().x0("app_launch_times", f3677e);
                m3613l();
            } else if (i == 54) {
                Looper.myQueue().addIdleHandler(new C0732b());
            } else {
                if (i == 18) {
                    m3610i();
                    return false;
                }
                if (i == 53) {
                    sb = new StringBuilder();
                    sb.append(" data source updated:");
                    sb.append(str);
                }
            }
            return true;
        }
        if (rd.m2851M().f2809J) {
            cj.m496z().m523q();
        }
        if (cj.m496z().m501E()) {
            zi.m3821k().m3826n();
        }
        cj.m496z().m503G();
        int m2878S = rd.m2851M().m2878S("app_launch_times", 1);
        f3677e = m2878S;
        if (m2878S == 1 || m2878S % 3 == 0) {
            m3611j();
        }
        if (f3677e >= 7) {
            cj.m496z().m522p();
        }
        int i3 = f3677e;
        if (i3 >= 10 && i3 % 10 == 0 && !dd.m965b().m967c() && nc.m2298A().m2310M()) {
            cj.m496z().m526t(false);
        }
        qi.m2813d().m2814a();
        Looper.myQueue().addIdleHandler(new C0731a());
        f3677e++;
        sb = new StringBuilder();
        sb.append("launcher times ");
        sb.append(f3677e);
        Log.i("user-event", sb.toString());
        return true;
    }

    /* renamed from: i */
    public final void m3610i() {
        BrowserActivity.M0().r0().postDelayed(new RunnableC0733c(), 5000L);
    }

    /* renamed from: j */
    public final void m3611j() {
    }

    /* renamed from: k */
    public final void m3612k() {
        try {
            String str = BrowserActivity.M0().getFilesDir().getAbsolutePath() + "/revert_urls";
            if (qc.m2785l(str)) {
                JSONArray jSONArray = new JSONArray(qc.m2794u(str));
                for (int i = 0; i < jSONArray.length(); i++) {
                    BrowserActivity.M0().u0().add(jSONArray.getString(i));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public final void m3613l() {
        ArrayList<String> u0 = BrowserActivity.M0().u0();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < u0.size(); i++) {
            jSONArray.put(u0.get(i));
        }
        try {
            qc.m2797x(jSONArray.toString().getBytes("utf-8"), BrowserActivity.M0().getFilesDir().getAbsolutePath() + "/revert_urls");
        } catch (Exception unused) {
        }
    }
}

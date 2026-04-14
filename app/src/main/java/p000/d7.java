package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.b7;
import p000.j7;
import p000.s3;

/* loaded from: classes.dex */
public final class d7 implements b7 {

    /* renamed from: a */
    public Map<ia, ka> f932a;

    /* renamed from: b */
    public AtomicBoolean f933b;

    /* renamed from: c */
    public a7 f934c;

    /* renamed from: d */
    public boolean f935d = false;

    /* renamed from: e */
    public Timer f936e = null;

    /* renamed from: f */
    public TimerTask f937f = null;

    /* renamed from: g */
    public long f938g = Long.MIN_VALUE;

    /* renamed from: h */
    public long f939h = Long.MIN_VALUE;

    /* renamed from: i */
    public long f940i = Long.MIN_VALUE;

    /* renamed from: j */
    public int f941j = u3.BACKGROUND.f3126a;

    /* renamed from: k */
    public EnumC0233d f942k = EnumC0233d.INACTIVE;

    /* renamed from: d7$a */
    public class C0230a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ boolean f943c;

        public C0230a(boolean z) {
            this.f943c = z;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            if (this.f943c) {
                s3 s3Var = ua.m3178a().f3158k;
                d7 d7Var = d7.this;
                long j = d7Var.f938g;
                long j2 = d7Var.f939h;
                s3Var.f2917j.set(j);
                s3Var.f2918k.set(j2);
                if (!s3Var.f2922o.isEmpty()) {
                    new Handler(Looper.getMainLooper()).post(new s3.C0589d(s3Var, new ArrayList(s3Var.f2922o)));
                }
            }
            s3 s3Var2 = ua.m3178a().f3158k;
            s3Var2.f2919l.set(this.f943c);
        }
    }

    /* renamed from: d7$b */
    public static /* synthetic */ class C0231b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f945a;

        static {
            int[] iArr = new int[EnumC0233d.values().length];
            f945a = iArr;
            try {
                iArr[EnumC0233d.FOREGROUND_RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f945a[EnumC0233d.FOREGROUND_ENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f945a[EnumC0233d.BACKGROUND_RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f945a[EnumC0233d.BACKGROUND_ENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f945a[EnumC0233d.INACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: d7$c */
    public class C0232c extends TimerTask {
        public C0232c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            d7.this.m942g();
            d7 d7Var = d7.this;
            if (d7Var.f940i <= 0) {
                d7Var.f940i = SystemClock.elapsedRealtime();
            }
            if (d7.m936f(d7Var.f938g)) {
                d7Var.m944i(ca.m398h(d7Var.f938g, d7Var.f939h, d7Var.f940i, d7Var.f941j));
            } else {
                v4.m3280c(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            b7.EnumC0050a enumC0050a = b7.EnumC0050a.REASON_SESSION_FINALIZE;
            d7Var.m944i(j9.m1801h(enumC0050a.ordinal(), enumC0050a.f214a));
            d7Var.m941e(false);
            d7Var.m945k();
        }
    }

    /* renamed from: d7$d */
    public enum EnumC0233d {
        INACTIVE,
        FOREGROUND_RUNNING,
        FOREGROUND_ENDING,
        BACKGROUND_RUNNING,
        BACKGROUND_ENDING
    }

    public d7(a7 a7Var) {
        this.f934c = a7Var;
        if (this.f932a == null) {
            this.f932a = new HashMap();
        }
        this.f932a.clear();
        this.f932a.put(ia.SESSION_INFO, null);
        this.f932a.put(ia.APP_STATE, null);
        this.f932a.put(ia.APP_INFO, null);
        this.f932a.put(ia.REPORTED_ID, null);
        this.f932a.put(ia.DEVICE_PROPERTIES, null);
        this.f932a.put(ia.SESSION_ID, null);
        this.f932a = this.f932a;
        this.f933b = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public static void m935a(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.session.elapsed.start.time", String.valueOf(j));
        if (j2 != Long.MIN_VALUE) {
            hashMap.put("fl.session.elapsed.end.time", String.valueOf(j2));
            hashMap.put("fl.session.duration", String.valueOf(j2 - j));
        }
        hashMap.put("fl.session.message", str);
        ua.m3178a().f3163p.m3490y("Session Duration", hashMap);
    }

    /* renamed from: f */
    public static boolean m936f(long j) {
        return j > 0;
    }

    /* renamed from: j */
    public static boolean m937j(w7 w7Var) {
        return w7Var.f3298a.equals(u3.FOREGROUND) && w7Var.f3302e.equals(t3.SESSION_START);
    }

    /* renamed from: n */
    public static boolean m938n(w7 w7Var) {
        return w7Var.f3298a.equals(u3.BACKGROUND) && w7Var.f3302e.equals(t3.SESSION_START);
    }

    @Override // p000.b7
    /* renamed from: b */
    public final void mo305b(ka kaVar) {
        EnumC0233d enumC0233d;
        EnumC0233d enumC0233d2;
        if (kaVar.mo55a().equals(ia.FLUSH_FRAME)) {
            k9 k9Var = (k9) kaVar.mo1454b();
            if (b7.EnumC0050a.REASON_SESSION_FINALIZE.f214a.equals(k9Var.f1967b)) {
                return;
            }
            if (!b7.EnumC0050a.REASON_STICKY_SET_COMPLETE.f214a.equals(k9Var.f1967b)) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                m935a(this.f939h, elapsedRealtime, "Flush In Middle");
                m944i(ca.m398h(this.f938g, this.f939h, elapsedRealtime, this.f941j));
            }
            ka kaVar2 = this.f932a.get(ia.SESSION_ID);
            if (kaVar2 != null) {
                m947m(kaVar2);
                return;
            }
            return;
        }
        if (kaVar.mo55a().equals(ia.REPORTING)) {
            w7 w7Var = (w7) kaVar.mo1454b();
            int i = C0231b.f945a[this.f942k.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (!m937j(w7Var)) {
                            if (w7Var.f3298a.equals(u3.BACKGROUND) && w7Var.f3302e.equals(t3.SESSION_END)) {
                                m943h(w7Var.f3301d);
                                enumC0233d = EnumC0233d.BACKGROUND_ENDING;
                                m939c(enumC0233d);
                            }
                        }
                        m949p();
                    } else if (i == 4) {
                        if (!m937j(w7Var)) {
                            if (m938n(w7Var)) {
                                m942g();
                                this.f940i = Long.MIN_VALUE;
                                enumC0233d = EnumC0233d.BACKGROUND_RUNNING;
                                m939c(enumC0233d);
                            }
                        }
                        m949p();
                    } else if (i != 5) {
                        v4.m3280c(6, "SessionRule", "Unreachable Code");
                    } else if (m937j(w7Var)) {
                        this.f935d = w7Var.f3303f;
                    } else if (m938n(w7Var)) {
                        enumC0233d2 = EnumC0233d.BACKGROUND_RUNNING;
                        m939c(enumC0233d2);
                        m940d(w7Var);
                    }
                    enumC0233d2 = EnumC0233d.FOREGROUND_RUNNING;
                    m939c(enumC0233d2);
                    m940d(w7Var);
                } else if (m937j(w7Var)) {
                    m942g();
                    this.f940i = Long.MIN_VALUE;
                    enumC0233d = EnumC0233d.FOREGROUND_RUNNING;
                    m939c(enumC0233d);
                }
            } else if (w7Var.f3298a.equals(u3.FOREGROUND)) {
                if (this.f935d && !w7Var.f3303f) {
                    this.f935d = false;
                }
                if ((w7Var.f3298a.equals(u3.FOREGROUND) && w7Var.f3302e.equals(t3.SESSION_END)) && (this.f935d || !w7Var.f3303f)) {
                    m943h(w7Var.f3301d);
                    enumC0233d = EnumC0233d.FOREGROUND_ENDING;
                    m939c(enumC0233d);
                }
            }
        }
        if (kaVar.mo55a().equals(ia.ANALYTICS_ERROR) && ((k7) kaVar.mo1454b()).f1958g == j7.EnumC0400a.UNRECOVERABLE_CRASH.f1890a) {
            m942g();
            this.f940i = SystemClock.elapsedRealtime();
            if (m936f(this.f938g)) {
                m935a(this.f939h, this.f940i, "Process Crash");
                m944i(ca.m398h(this.f938g, this.f939h, this.f940i, this.f941j));
            } else {
                v4.m3280c(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
        }
        if (kaVar.mo55a().equals(ia.CCPA_DELETION)) {
            b7.EnumC0050a enumC0050a = b7.EnumC0050a.REASON_DATA_DELETION;
            m947m(j9.m1801h(enumC0050a.ordinal(), enumC0050a.f214a));
        }
        ia mo55a = kaVar.mo55a();
        if (this.f932a.containsKey(mo55a)) {
            v4.m3280c(3, "SessionRule", "Adding Sticky Frame:" + kaVar.mo1455c());
            this.f932a.put(mo55a, kaVar);
        }
        if (this.f933b.get() || !m948o()) {
            if (this.f933b.get() && kaVar.mo55a().equals(ia.NOTIFICATION)) {
                ua.m3178a().f3163p.m3487g("Flush Token Refreshed");
                b7.EnumC0050a enumC0050a2 = b7.EnumC0050a.REASON_PUSH_TOKEN_REFRESH;
                m947m(j9.m1801h(enumC0050a2.ordinal(), enumC0050a2.f214a));
                return;
            }
            return;
        }
        this.f933b.set(true);
        b7.EnumC0050a enumC0050a3 = b7.EnumC0050a.REASON_STICKY_SET_COMPLETE;
        m947m(j9.m1801h(enumC0050a3.ordinal(), enumC0050a3.f214a));
        int m1450e = h6.m1450e("last_streaming_http_error_code", Integer.MIN_VALUE);
        String m1452g = h6.m1452g("last_streaming_http_error_message", "");
        String m1452g2 = h6.m1452g("last_streaming_http_report_identifier", "");
        if (m1450e != Integer.MIN_VALUE) {
            v5.m3297e(m1450e, m1452g, m1452g2, true, false);
            h6.m1446a("last_streaming_http_error_code");
            h6.m1446a("last_streaming_http_error_message");
            h6.m1446a("last_streaming_http_report_identifier");
        }
        int m1450e2 = h6.m1450e("last_legacy_http_error_code", Integer.MIN_VALUE);
        String m1452g3 = h6.m1452g("last_legacy_http_error_message", "");
        String m1452g4 = h6.m1452g("last_legacy_http_report_identifier", "");
        if (m1450e2 != Integer.MIN_VALUE) {
            v5.m3297e(m1450e2, m1452g3, m1452g4, false, false);
            h6.m1446a("last_legacy_http_error_code");
            h6.m1446a("last_legacy_http_error_message");
            h6.m1446a("last_legacy_http_report_identifier");
        }
        h6.m1448c("last_streaming_session_id", this.f938g);
        HashMap hashMap = new HashMap();
        hashMap.put("streaming.session.id", String.valueOf(this.f938g));
        ua.m3178a().f3163p.m3490y("Session Ids", hashMap);
    }

    /* renamed from: c */
    public final void m939c(EnumC0233d enumC0233d) {
        String str;
        if (this.f942k.equals(enumC0233d)) {
            str = "Invalid state transition.";
        } else {
            v4.m3280c(3, "SessionRule", "Previous session state: " + this.f942k.name());
            this.f942k = enumC0233d;
            str = "Current session state: " + this.f942k.name();
        }
        v4.m3280c(3, "SessionRule", str);
    }

    /* renamed from: d */
    public final void m940d(w7 w7Var) {
        if (!w7Var.f3302e.equals(t3.SESSION_START)) {
            v4.m3280c(3, "SessionRule", "Only generate session id during session start");
            return;
        }
        if (this.f938g == Long.MIN_VALUE && this.f932a.get(ia.SESSION_ID) == null) {
            v4.m3280c(3, "SessionRule", "Generating Session Id:" + w7Var.f3299b);
            this.f938g = w7Var.f3299b;
            this.f939h = SystemClock.elapsedRealtime();
            this.f941j = w7Var.f3298a.f3126a == 1 ? 2 : 0;
            if (m936f(this.f938g)) {
                m935a(this.f939h, this.f940i, "Generate Session Id");
                m947m(ca.m398h(this.f938g, this.f939h, this.f940i, this.f941j));
            } else {
                v4.m3280c(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            m941e(true);
        }
    }

    /* renamed from: e */
    public final void m941e(boolean z) {
        a7 a7Var = this.f934c;
        if (a7Var != null) {
            a7Var.mo51a(new C0230a(z));
        }
    }

    /* renamed from: g */
    public final synchronized void m942g() {
        if (this.f936e != null) {
            this.f936e.cancel();
            this.f936e = null;
        }
        if (this.f937f != null) {
            this.f937f.cancel();
            this.f937f = null;
        }
    }

    /* renamed from: h */
    public final void m943h(long j) {
        m942g();
        this.f940i = SystemClock.elapsedRealtime();
        if (m936f(this.f938g)) {
            m935a(this.f939h, this.f940i, "Start Session Finalize Timer");
            m947m(ca.m398h(this.f938g, this.f939h, this.f940i, this.f941j));
        } else {
            v4.m3280c(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        m946l(j);
    }

    /* renamed from: i */
    public final void m944i(ka kaVar) {
        if (this.f934c != null) {
            v4.m3280c(3, "SessionRule", "Forwarding Frame:" + kaVar.mo1455c());
            this.f934c.mo53c(kaVar);
        }
    }

    /* renamed from: k */
    public final void m945k() {
        v4.m3280c(3, "SessionRule", "Reset session rule");
        this.f932a.put(ia.SESSION_ID, null);
        this.f933b.set(false);
        this.f938g = Long.MIN_VALUE;
        this.f939h = Long.MIN_VALUE;
        this.f940i = Long.MIN_VALUE;
        this.f942k = EnumC0233d.INACTIVE;
        this.f935d = false;
    }

    /* renamed from: l */
    public final synchronized void m946l(long j) {
        if (this.f936e != null) {
            m942g();
        }
        this.f936e = new Timer("FlurrySessionTimer");
        C0232c c0232c = new C0232c();
        this.f937f = c0232c;
        this.f936e.schedule(c0232c, j);
    }

    /* renamed from: m */
    public final void m947m(ka kaVar) {
        if (this.f934c != null) {
            v4.m3280c(3, "SessionRule", "Appending Frame:" + kaVar.mo1455c());
            this.f934c.mo52b(kaVar);
        }
    }

    /* renamed from: o */
    public final boolean m948o() {
        Iterator<Map.Entry<ia, ka>> it = this.f932a.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (it.next().getValue() == null) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: p */
    public final void m949p() {
        if (this.f938g <= 0) {
            v4.m3280c(6, "SessionRule", "Finalize session " + this.f938g);
            return;
        }
        m942g();
        this.f940i = SystemClock.elapsedRealtime();
        if (m936f(this.f938g)) {
            m944i(ca.m398h(this.f938g, this.f939h, this.f940i, this.f941j));
        } else {
            v4.m3280c(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        b7.EnumC0050a enumC0050a = b7.EnumC0050a.REASON_SESSION_FINALIZE;
        m944i(j9.m1801h(enumC0050a.ordinal(), enumC0050a.f214a));
        m941e(false);
        m945k();
    }
}

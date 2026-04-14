package p000;

import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes.dex */
public class c5 extends y5 {

    /* renamed from: g */
    public String f274g;

    /* renamed from: h */
    public EnumC0063c f275h;

    /* renamed from: l */
    public InterfaceC0064d f279l;

    /* renamed from: m */
    public HttpURLConnection f280m;

    /* renamed from: n */
    public boolean f281n;

    /* renamed from: o */
    public boolean f282o;

    /* renamed from: p */
    public boolean f283p;

    /* renamed from: s */
    public boolean f286s;

    /* renamed from: w */
    public boolean f290w;

    /* renamed from: d */
    public final q4<String, String> f271d = new q4<>();

    /* renamed from: e */
    public final q4<String, String> f272e = new q4<>();

    /* renamed from: f */
    public final Object f273f = new Object();

    /* renamed from: i */
    public int f276i = 10000;

    /* renamed from: j */
    public int f277j = 15000;

    /* renamed from: k */
    public boolean f278k = true;

    /* renamed from: q */
    public long f284q = -1;

    /* renamed from: r */
    public int f285r = -1;

    /* renamed from: t */
    public int f287t = 25000;

    /* renamed from: u */
    public boolean f288u = false;

    /* renamed from: v */
    public b5 f289v = new b5(this);

    /* renamed from: c5$a */
    public class C0061a extends Thread {
        public C0061a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (c5.this.f280m != null) {
                    c5.this.f280m.disconnect();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c5$b */
    public static /* synthetic */ class C0062b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f292a;

        static {
            int[] iArr = new int[EnumC0063c.values().length];
            f292a = iArr;
            try {
                iArr[EnumC0063c.kPost.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f292a[EnumC0063c.kPut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f292a[EnumC0063c.kDelete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f292a[EnumC0063c.kHead.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f292a[EnumC0063c.kGet.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: c5$c */
    public enum EnumC0063c {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public final String toString() {
            int i = C0062b.f292a[ordinal()];
            if (i == 1) {
                return "POST";
            }
            if (i == 2) {
                return "PUT";
            }
            if (i == 3) {
                return "DELETE";
            }
            if (i == 4) {
                return "HEAD";
            }
            if (i != 5) {
                return null;
            }
            return "GET";
        }
    }

    /* renamed from: c5$d */
    public interface InterfaceC0064d {
        /* renamed from: a */
        void mo44a();

        /* renamed from: b */
        void mo45b(OutputStream outputStream);

        /* renamed from: c */
        void mo46c(c5 c5Var, InputStream inputStream);
    }

    @Override // p000.x5
    /* renamed from: a */
    public void mo38a() {
        try {
            try {
                if (this.f274g != null) {
                    if (o4.m2477a()) {
                        if (this.f275h == null || EnumC0063c.kUnknown.equals(this.f275h)) {
                            this.f275h = EnumC0063c.kGet;
                        }
                        m392e();
                        v4.m3280c(4, "HttpStreamRequest", "HTTP status: " + this.f285r + " for url: " + this.f274g);
                    } else {
                        v4.m3280c(3, "HttpStreamRequest", "Network not available, aborting http request: " + this.f274g);
                    }
                }
            } catch (Exception e) {
                v4.m3280c(4, "HttpStreamRequest", "HTTP status: " + this.f285r + " for url: " + this.f274g);
                StringBuilder sb = new StringBuilder("Exception during http request: ");
                sb.append(this.f274g);
                v4.m3281d(3, "HttpStreamRequest", sb.toString(), e);
                if (this.f280m != null) {
                    this.f280m.getReadTimeout();
                    this.f280m.getConnectTimeout();
                }
            }
        } finally {
            this.f289v.m293a();
            m390c();
        }
    }

    /* renamed from: b */
    public final void m389b(String str, String str2) {
        this.f271d.m2770c(str, str2);
    }

    /* renamed from: c */
    public final void m390c() {
        if (this.f279l == null || m391d()) {
            return;
        }
        this.f279l.mo44a();
    }

    /* renamed from: d */
    public final boolean m391d() {
        boolean z;
        synchronized (this.f273f) {
            z = this.f282o;
        }
        return z;
    }

    /* renamed from: e */
    public final void m392e() {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        if (this.f282o) {
            return;
        }
        String str = this.f274g;
        if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() == null) {
            str = "http://".concat(String.valueOf(str));
        }
        this.f274g = str;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f274g).openConnection();
            this.f280m = httpURLConnection;
            httpURLConnection.setConnectTimeout(this.f276i);
            this.f280m.setReadTimeout(this.f277j);
            this.f280m.setRequestMethod(this.f275h.toString());
            this.f280m.setInstanceFollowRedirects(this.f278k);
            this.f280m.setDoOutput(EnumC0063c.kPost.equals(this.f275h));
            this.f280m.setDoInput(true);
            TrafficStats.setThreadStatsTag(1234);
            for (Map.Entry<String, String> entry : this.f271d.m2768a()) {
                this.f280m.addRequestProperty(entry.getKey(), entry.getValue());
            }
            if (!EnumC0063c.kGet.equals(this.f275h) && !EnumC0063c.kPost.equals(this.f275h)) {
                this.f280m.setRequestProperty("Accept-Encoding", "");
            }
            if (this.f282o) {
                return;
            }
            if (this.f288u && (this.f280m instanceof HttpsURLConnection)) {
                this.f280m.connect();
                d5.m930b((HttpsURLConnection) this.f280m);
            }
            BufferedInputStream bufferedInputStream = null;
            if (EnumC0063c.kPost.equals(this.f275h)) {
                try {
                    outputStream = this.f280m.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                        try {
                            if (this.f279l != null && !m391d()) {
                                this.f279l.mo45b(bufferedOutputStream);
                            }
                            v5.m3298f(bufferedOutputStream);
                            v5.m3298f(outputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            v5.m3298f(bufferedOutputStream);
                            v5.m3298f(outputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        bufferedOutputStream = null;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    bufferedOutputStream = null;
                    th = th4;
                    outputStream = null;
                }
            }
            if (this.f283p) {
                this.f284q = System.currentTimeMillis();
            }
            if (this.f286s) {
                this.f289v.m294b(this.f287t);
            }
            this.f285r = this.f280m.getResponseCode();
            if (this.f283p && this.f284q != -1) {
                System.currentTimeMillis();
            }
            this.f289v.m293a();
            for (Map.Entry<String, List<String>> entry2 : this.f280m.getHeaderFields().entrySet()) {
                Iterator<String> it = entry2.getValue().iterator();
                while (it.hasNext()) {
                    this.f272e.m2770c(entry2.getKey(), it.next());
                }
            }
            if (!EnumC0063c.kGet.equals(this.f275h) && !EnumC0063c.kPost.equals(this.f275h)) {
                return;
            }
            if (this.f282o) {
                return;
            }
            try {
                InputStream inputStream2 = this.f285r == 200 ? this.f280m.getInputStream() : this.f280m.getErrorStream();
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream2);
                    try {
                        if (this.f279l != null && !m391d()) {
                            this.f279l.mo46c(this, bufferedInputStream2);
                        }
                        v5.m3298f(bufferedInputStream2);
                        v5.m3298f(inputStream2);
                    } catch (Throwable th5) {
                        inputStream = inputStream2;
                        th = th5;
                        bufferedInputStream = bufferedInputStream2;
                        v5.m3298f(bufferedInputStream);
                        v5.m3298f(inputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    inputStream = inputStream2;
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                inputStream = null;
            }
        } catch (Exception e) {
            v4.m3280c(6, "HttpStreamRequest", "Exception is:" + e.getLocalizedMessage());
        } finally {
            m393f();
        }
    }

    /* renamed from: f */
    public final void m393f() {
        if (this.f281n) {
            return;
        }
        this.f281n = true;
        HttpURLConnection httpURLConnection = this.f280m;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}

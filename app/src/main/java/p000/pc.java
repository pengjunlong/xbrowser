package p000;

import android.content.Context;
import com.mmbox.xbrowser.BrowserActivity;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.Thread;

/* loaded from: classes.dex */
public class pc implements Thread.UncaughtExceptionHandler {

    /* renamed from: b */
    public static pc f2566b;

    /* renamed from: a */
    public Thread.UncaughtExceptionHandler f2567a = null;

    /* renamed from: a */
    public static pc m2617a() {
        if (f2566b == null) {
            f2566b = new pc();
        }
        return f2566b;
    }

    /* renamed from: b */
    public void m2618b(Context context) {
        this.f2567a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(nc.m2298A().m2334s() + "/crash_" + nc.m2298A().m2309L() + "_" + nc.m2298A().m2308K() + ".txt")));
            th.printStackTrace(printWriter);
            printWriter.flush();
        } catch (Exception unused) {
        } catch (Throwable th2) {
            BrowserActivity.M0().s1();
            throw th2;
        }
        BrowserActivity.M0().s1();
        rd.m2851M().w0("app_crashed", true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2567a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}

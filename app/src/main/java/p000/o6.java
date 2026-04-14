package p000;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.regex.Pattern;
import p000.g7;
import p000.i6;
import p000.j7;
import p000.p6;
import p000.u6;

/* loaded from: classes.dex */
public final class o6 extends u6 {

    /* renamed from: m */
    public g7 f2468m;

    /* renamed from: o6$a */
    public class C0492a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f2469c;

        /* renamed from: o6$a$a */
        public class a implements g7.InterfaceC0329a {
            public a() {
            }

            @Override // p000.g7.InterfaceC0329a
            /* renamed from: a */
            public final void mo1269a() {
                o6.this.f3132j = u6.EnumC0633c.PAUSED;
                o6.this.f2468m.mo1044a();
                o6.this.m2485y();
                o6.this.f3132j = u6.EnumC0633c.RESUMED;
                o6.this.m3175t();
            }
        }

        public C0492a(ka kaVar) {
            this.f2469c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            if (o6.this.f3132j.equals(u6.EnumC0633c.PAUSED)) {
                o6.this.f3133k.add(this.f2469c);
                v4.m3280c(4, "FileWriterModule", "In paused state, cannot process message now. " + this.f2469c.mo55a());
                return;
            }
            if (!o6.this.f2468m.mo1046d()) {
                if (o6.this.m2484x("currentFile")) {
                    v4.m3280c(4, "FileWriterModule", "File created. Adding counter");
                    o6.this.f2468m.mo1048j(l9.m2045h(), null);
                } else {
                    v4.m3280c(4, "FileWriterModule", "File creation failed.");
                }
            }
            if (this.f2469c.mo55a().equals(ia.FLUSH_FRAME)) {
                o6.this.f3132j = u6.EnumC0633c.PAUSED;
                v4.m3280c(4, "FileWriterModule", "Adding flush frame:" + this.f2469c.mo1455c());
                o6.this.f2468m.mo1048j(this.f2469c, new a());
                return;
            }
            v4.m3280c(4, "FileWriterModule", "Adding frame " + this.f2469c.mo55a() + ": " + this.f2469c.mo1455c());
            o6.this.f2468m.mo1048j(this.f2469c, null);
        }
    }

    public o6() {
        super("FileWriterModule", null);
        this.f2468m = null;
        this.f2468m = new e7();
    }

    /* renamed from: A */
    public static String m2478A() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null || i >= 1000 || sb.length() + readLine.length() > 524288) {
                    break;
                }
                sb.append(readLine);
                sb.append("\n");
                i++;
            }
            v4.m3280c(4, "FileWriterModule", "Get Logcat lines: ".concat(String.valueOf(i)));
            return sb.toString();
        } catch (IOException unused) {
            return "";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:10|(1:12)(1:52)|13|(1:15)(1:51)|16|(2:48|(15:50|19|(2:45|(12:47|22|(1:24)|25|26|27|28|29|(1:31)(1:42)|32|(1:(2:35|36)(2:38|39))(2:40|41)|37))|21|22|(0)|25|26|27|28|29|(0)(0)|32|(0)(0)|37))|18|19|(0)|21|22|(0)|25|26|27|28|29|(0)(0)|32|(0)(0)|37) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f9, code lost:
    
        p000.v4.m3280c(4, "FileWriterModule", "Issue parsing session id into start time: ".concat(java.lang.String.valueOf(r13)));
        r19 = r14;
        r12 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k7 m2481z() {
        String[] list;
        boolean z;
        String str;
        String str2;
        File file;
        List<cb> list2;
        boolean z2;
        File file2;
        v4.m3280c(4, "FileWriterModule", "Start getting native crash entity.");
        File fileStreamPath = q3.m2766a().getFileStreamPath(".yflurrynativecrash");
        Pattern compile = Pattern.compile(".*" + Pattern.quote(".dmp") + "$");
        char c = 0;
        if (!fileStreamPath.exists() || (list = fileStreamPath.list(new i6.C0377a(compile))) == null) {
            list = new String[0];
        }
        if (list == null || list.length == 0) {
            return null;
        }
        int length = list.length;
        k7 k7Var = null;
        int i = 0;
        while (i < length) {
            String str3 = list[i];
            v4.m3289l("FileWriterModule", "Native crash occurred in previous session! Found minidump file - ".concat(String.valueOf(str3)));
            String[] m3059d = t5.m3059d(fileStreamPath, Pattern.compile(".*" + Pattern.quote(str3 + ".fcb") + ".*"));
            String str4 = m3059d.length > 0 ? m3059d[c] : null;
            if (TextUtils.isEmpty(str4)) {
                v4.m3280c(4, "FileWriterModule", "There was no breadcrumbs file associated with the minidump file.");
                z = true;
            } else {
                z = false;
            }
            v4.m3280c(4, "FileWriterModule", "Breadcrumbs file associated with minidump file - ".concat(String.valueOf(str4)));
            if (!TextUtils.isEmpty(str4)) {
                String[] split = str4.split("\\.");
                if (split.length == 5) {
                    str = split[3];
                    if (!TextUtils.isEmpty(str4)) {
                        String[] split2 = str4.split("\\.");
                        if (split2.length == 5) {
                            str2 = split2[4];
                            if (TextUtils.isEmpty(str)) {
                                v4.m3280c(4, "FileWriterModule", "There is no session id specified with crash breadcrumbs file: ".concat(String.valueOf(str4)));
                                z = true;
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            Long.parseLong(str);
                            long j = Long.parseLong(str2);
                            file = new File(fileStreamPath, str4);
                            if (file.exists()) {
                                List<cb> m952b = new db(file).m952b();
                                v4.m3280c(4, "FileWriterModule", "Number of crash breadcrumbs - " + m952b.size());
                                file.delete();
                                list2 = m952b;
                                z2 = z;
                            } else {
                                v4.m3280c(4, "FileWriterModule", "Breadcrumbs file does not exist.");
                                list2 = null;
                                z2 = true;
                            }
                            String str5 = fb.NATIVE_CRASH.f1297a;
                            file2 = new File(fileStreamPath, str3);
                            if (!file2.exists()) {
                                v4.m3280c(4, "FileWriterModule", "Minidump file doesn't exist.");
                            } else if (z2) {
                                v4.m3280c(4, "FileWriterModule", "Some error occurred with minidump file. Deleting it.");
                                file2.delete();
                            } else {
                                String m3062g = t5.m3062g(file2);
                                file2.delete();
                                String m2478A = m2478A();
                                v4.m3280c(4, "FileWriterModule", "Logcat size: " + m2478A.length());
                                k7Var = new k7(j7.m1800k().incrementAndGet(), str5, j, "", "", "", j7.EnumC0400a.UNRECOVERABLE_CRASH.f1890a, j7.EnumC0401b.NATIVE_CRASH_ATTACHED.f1895a, null, null, db.m950c(), list2, m3062g, m2478A);
                            }
                            i++;
                            c = 0;
                        }
                    }
                    str2 = null;
                    if (TextUtils.isEmpty(str)) {
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    Long.parseLong(str);
                    long j2 = Long.parseLong(str2);
                    file = new File(fileStreamPath, str4);
                    if (file.exists()) {
                    }
                    String str52 = fb.NATIVE_CRASH.f1297a;
                    file2 = new File(fileStreamPath, str3);
                    if (!file2.exists()) {
                    }
                    i++;
                    c = 0;
                }
            }
            str = null;
            if (!TextUtils.isEmpty(str4)) {
            }
            str2 = null;
            if (TextUtils.isEmpty(str)) {
            }
            long currentTimeMillis22 = System.currentTimeMillis();
            Long.parseLong(str);
            long j22 = Long.parseLong(str2);
            file = new File(fileStreamPath, str4);
            if (file.exists()) {
            }
            String str522 = fb.NATIVE_CRASH.f1297a;
            file2 = new File(fileStreamPath, str3);
            if (!file2.exists()) {
            }
            i++;
            c = 0;
        }
        v4.m3280c(4, "FileWriterModule", "Finished getting native crash entity.");
        return k7Var;
    }

    @Override // p000.u6
    /* renamed from: a */
    public final void mo2482a() {
        i6.m1603a();
        File file = new File(i6.m1608f());
        if (!file.exists()) {
            file.mkdirs();
        }
        i6.m1603a();
        File file2 = new File(i6.m1605c());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        k7 m2481z = m2481z();
        j7 m1798i = m2481z != null ? j7.m1798i(m2481z) : null;
        if (i6.m1606d(i6.m1608f() + File.separator + "currentFile")) {
            if (i6.m1606d(i6.m1608f() + File.separator + "crashFile")) {
                ma maVar = new ma(i6.m1608f(), "currentFile");
                ma maVar2 = new ma(i6.m1608f(), "crashFile");
                if (j6.m1795a(maVar, maVar2) && j6.m1796b(maVar.f2232a, maVar.f2233b, maVar2.f2232a, maVar2.f2233b) && na.m2296d(maVar, maVar2)) {
                    na.m2293a(maVar2);
                }
                na.m2293a(maVar2);
            }
            m2485y();
        }
        if (m2484x("currentFile")) {
            this.f2468m.mo1048j(l9.m2045h(), null);
            if (m1798i != null) {
                this.f2468m.mo1045b(m1798i);
            }
        }
    }

    @Override // p000.u6
    /* renamed from: b */
    public final void mo2227b(ka kaVar) {
        mo395l(new C0492a(kaVar));
    }

    @Override // p000.u6, p000.p6
    /* renamed from: c */
    public final p6.EnumC0517a mo2483c(ka kaVar) {
        e7 e7Var = new e7();
        if (e7Var.mo1047h(i6.m1608f(), "crashFile")) {
            e7Var.mo1045b(kaVar);
            e7Var.mo1044a();
        } else {
            v4.m3280c(4, "FileWriterModule", "Can't create crash file. Cannot write crash frame to disc");
        }
        return p6.EnumC0517a.QUEUED;
    }

    /* renamed from: x */
    public final boolean m2484x(String str) {
        if (this.f2468m.mo1046d()) {
            v4.m3280c(6, "FileWriterModule", "File was open, closing now.");
            this.f2468m.mo1044a();
        }
        return this.f2468m.mo1047h(i6.m1608f(), str);
    }

    /* renamed from: y */
    public final void m2485y() {
        if (this.f2468m.mo1046d()) {
            this.f2468m.mo1044a();
        }
        v4.m3280c(4, "FileWriterModule", "File moved status: " + na.m2294b(new ma(i6.m1608f(), "currentFile"), new ma(i6.m1605c(), i6.m1607e())) + " InProgress to Completed.");
    }
}

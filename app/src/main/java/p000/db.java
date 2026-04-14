package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class db {

    /* renamed from: d */
    public static final char[] f957d = {'F', 'C', 'B', 'M'};

    /* renamed from: e */
    public static final String f958e = new String(f957d);

    /* renamed from: f */
    public static final int f959f;

    /* renamed from: g */
    public static final int f960g;

    /* renamed from: h */
    public static final int f961h;

    /* renamed from: i */
    public static final int f962i;

    /* renamed from: a */
    public short f963a;

    /* renamed from: b */
    public boolean f964b;

    /* renamed from: c */
    public ByteBuffer f965c;

    static {
        char[] cArr = f957d;
        f959f = (cArr.length * 2) + 2 + 1 + 105984;
        int length = cArr.length * 2;
        f960g = length;
        int i = length + 2;
        f961h = i;
        f962i = i + 1;
    }

    public db() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(f959f);
        this.f965c = allocateDirect;
        allocateDirect.asCharBuffer().put(f957d);
    }

    public db(File file) {
        String str;
        int i;
        v4.m3280c(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", String.format(Locale.getDefault(), "YCrashBreadcrumbs from %s", file.getAbsolutePath()));
        this.f965c = ByteBuffer.allocate(f959f);
        if (file.length() != this.f965c.capacity()) {
            str = String.format(Locale.getDefault(), "Crash breadcrumbs invalid file length %s != %s", Long.valueOf(file.length()), Integer.valueOf(this.f965c.capacity()));
        } else {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                FileChannel channel = fileInputStream.getChannel();
                try {
                    i = channel.read(this.f965c);
                } catch (IOException unused) {
                    v4.m3280c(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", "Issue reading breadcrumbs from file.");
                    i = 0;
                }
                v5.m3298f(channel);
                v5.m3298f(fileInputStream);
                if (i != this.f965c.capacity()) {
                    str = String.format(Locale.getDefault(), "YCrashBreadcrumbs unexpected read size %s != %s", Integer.valueOf(i), Integer.valueOf(this.f965c.capacity()));
                } else {
                    this.f965c.position(0);
                    String obj = this.f965c.asCharBuffer().limit(f957d.length).toString();
                    if (obj.equals(f958e)) {
                        short s = this.f965c.getShort(f960g);
                        this.f963a = s;
                        if (s >= 0 && s < 207) {
                            this.f964b = this.f965c.get(f961h) == 1;
                            return;
                        }
                        str = String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid index: '%s'", Short.valueOf(this.f963a));
                    } else {
                        str = String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid magic string: '%s'", obj);
                    }
                }
            } catch (FileNotFoundException unused2) {
                str = "Issue reading breadcrumbs file.";
            }
        }
        v4.m3280c(6, "com.flurry.android.common.newProviders.errorCrashBreadcrumbsManager", str);
        this.f965c = null;
    }

    /* renamed from: c */
    public static int m950c() {
        return 1;
    }

    /* renamed from: a */
    public final cb m951a(int i) {
        this.f965c.position(f962i + (i * 512));
        return new cb(this.f965c.asCharBuffer().limit(this.f965c.getInt()).toString(), this.f965c.getLong());
    }

    /* renamed from: b */
    public final List<cb> m952b() {
        ArrayList arrayList = new ArrayList();
        if (this.f965c == null) {
            return arrayList;
        }
        if (this.f964b) {
            for (int i = this.f963a; i < 207; i++) {
                arrayList.add(m951a(i));
            }
        }
        for (int i2 = 0; i2 < this.f963a; i2++) {
            arrayList.add(m951a(i2));
        }
        return arrayList;
    }

    public final synchronized String toString() {
        StringBuilder sb;
        short s = this.f965c == null ? (short) 0 : this.f964b ? (short) 207 : this.f963a;
        sb = new StringBuilder();
        sb.append("Total number of breadcrumbs: " + ((int) s) + "\n");
        Iterator<cb> it = m952b().iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        return sb.toString();
    }
}

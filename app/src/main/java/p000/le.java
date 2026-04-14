package p000;

import android.content.Context;
import android.os.StatFs;
import java.io.File;

/* loaded from: classes.dex */
public class le {

    /* renamed from: a */
    public final long f2109a;

    /* renamed from: b */
    public long f2110b;

    /* renamed from: c */
    public InterfaceC0442b f2111c;

    /* renamed from: le$a */
    public interface InterfaceC0441a {
        /* renamed from: a */
        long mo2114a();
    }

    /* renamed from: le$b */
    public interface InterfaceC0442b {
        /* renamed from: a */
        long mo2115a();

        /* renamed from: b */
        long mo2116b();
    }

    /* renamed from: le$c */
    public static class C0443c implements InterfaceC0442b {

        /* renamed from: a */
        public StatFs f2112a;

        public C0443c(String str) {
            this.f2112a = new StatFs(str);
        }

        @Override // p000.le.InterfaceC0442b
        /* renamed from: a */
        public long mo2115a() {
            return this.f2112a.getAvailableBlocks() * this.f2112a.getBlockSize();
        }

        @Override // p000.le.InterfaceC0442b
        /* renamed from: b */
        public long mo2116b() {
            return this.f2112a.getBlockCount() * this.f2112a.getBlockSize();
        }
    }

    /* renamed from: le$d */
    public static class C0444d implements InterfaceC0441a {

        /* renamed from: a */
        public String f2113a;

        public C0444d(String str) {
            this.f2113a = str;
        }

        @Override // p000.le.InterfaceC0441a
        /* renamed from: a */
        public long mo2114a() {
            return new File(this.f2113a + File.separator + "ApplicationCache.db").length();
        }
    }

    public le(Context context, InterfaceC0442b interfaceC0442b, InterfaceC0441a interfaceC0441a) {
        context.getApplicationContext();
        this.f2111c = interfaceC0442b;
        long m2113c = m2113c();
        this.f2109a = m2113c;
        this.f2110b = Math.max(m2113c / 4, interfaceC0441a.mo2114a());
    }

    /* renamed from: a */
    public static long m2111a(long j, long j2) {
        if (j <= 0 || j2 <= 0 || j2 > j) {
            return 0L;
        }
        long min = (long) Math.min(Math.floor(j / (2 << ((int) Math.floor(Math.log10(j / 1048576))))), Math.floor(j2 / 2));
        if (min < 1048576) {
            return 0L;
        }
        return ((min / 1048576) + (min % 1048576 != 0 ? 1L : 0L)) * 1048576;
    }

    /* renamed from: b */
    public long m2112b() {
        return this.f2110b;
    }

    /* renamed from: c */
    public final long m2113c() {
        return m2111a(this.f2111c.mo2116b(), this.f2111c.mo2115a());
    }
}

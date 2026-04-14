package p000;

import java.io.File;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class ok {

    /* renamed from: ok$a */
    public static class C0499a extends ok {

        /* renamed from: a */
        public final /* synthetic */ jk f2505a;

        /* renamed from: b */
        public final /* synthetic */ xm f2506b;

        public C0499a(jk jkVar, xm xmVar) {
            this.f2505a = jkVar;
            this.f2506b = xmVar;
        }

        @Override // p000.ok
        /* renamed from: a */
        public long mo1942a() {
            return this.f2506b.mo1723j();
        }

        @Override // p000.ok
        /* renamed from: b */
        public jk mo1943b() {
            return this.f2505a;
        }

        @Override // p000.ok
        /* renamed from: h */
        public void mo1944h(vm vmVar) {
            vmVar.mo1104k(this.f2506b);
        }
    }

    /* renamed from: ok$b */
    public static class C0500b extends ok {

        /* renamed from: a */
        public final /* synthetic */ jk f2507a;

        /* renamed from: b */
        public final /* synthetic */ int f2508b;

        /* renamed from: c */
        public final /* synthetic */ byte[] f2509c;

        /* renamed from: d */
        public final /* synthetic */ int f2510d;

        public C0500b(jk jkVar, int i, byte[] bArr, int i2) {
            this.f2507a = jkVar;
            this.f2508b = i;
            this.f2509c = bArr;
            this.f2510d = i2;
        }

        @Override // p000.ok
        /* renamed from: a */
        public long mo1942a() {
            return this.f2508b;
        }

        @Override // p000.ok
        /* renamed from: b */
        public jk mo1943b() {
            return this.f2507a;
        }

        @Override // p000.ok
        /* renamed from: h */
        public void mo1944h(vm vmVar) {
            vmVar.write(this.f2509c, this.f2510d, this.f2508b);
        }
    }

    /* renamed from: ok$c */
    public static class C0501c extends ok {

        /* renamed from: a */
        public final /* synthetic */ jk f2511a;

        /* renamed from: b */
        public final /* synthetic */ File f2512b;

        public C0501c(jk jkVar, File file) {
            this.f2511a = jkVar;
            this.f2512b = file;
        }

        @Override // p000.ok
        /* renamed from: a */
        public long mo1942a() {
            return this.f2512b.length();
        }

        @Override // p000.ok
        /* renamed from: b */
        public jk mo1943b() {
            return this.f2511a;
        }

        @Override // p000.ok
        /* renamed from: h */
        public void mo1944h(vm vmVar) {
            kn knVar = null;
            try {
                knVar = dn.m1008f(this.f2512b);
                vmVar.mo1105p(knVar);
            } finally {
                al.m124c(knVar);
            }
        }
    }

    /* renamed from: c */
    public static ok m2579c(jk jkVar, File file) {
        if (file != null) {
            return new C0501c(jkVar, file);
        }
        throw new NullPointerException("content == null");
    }

    /* renamed from: d */
    public static ok m2580d(jk jkVar, String str) {
        Charset charset = al.f89c;
        if (jkVar != null && (charset = jkVar.m1825a()) == null) {
            charset = al.f89c;
            jkVar = jk.m1824c(jkVar + "; charset=utf-8");
        }
        return m2582f(jkVar, str.getBytes(charset));
    }

    /* renamed from: e */
    public static ok m2581e(jk jkVar, xm xmVar) {
        return new C0499a(jkVar, xmVar);
    }

    /* renamed from: f */
    public static ok m2582f(jk jkVar, byte[] bArr) {
        return m2583g(jkVar, bArr, 0, bArr.length);
    }

    /* renamed from: g */
    public static ok m2583g(jk jkVar, byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        al.m122a(bArr.length, i, i2);
        return new C0500b(jkVar, i2, bArr, i);
    }

    /* renamed from: a */
    public long mo1942a() {
        return -1L;
    }

    /* renamed from: b */
    public abstract jk mo1943b();

    /* renamed from: h */
    public abstract void mo1944h(vm vmVar);
}

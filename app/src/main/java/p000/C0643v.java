package p000;

import android.os.Bundle;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p000.AbstractC0629u;
import p000.p0;

/* renamed from: v */
/* loaded from: classes.dex */
public class C0643v extends AbstractC0629u {

    /* renamed from: g */
    public static boolean f3215g = false;

    /* renamed from: a */
    public final a1<a> f3216a = new a1<>();

    /* renamed from: b */
    public final a1<a> f3217b = new a1<>();

    /* renamed from: c */
    public final String f3218c;

    /* renamed from: d */
    public boolean f3219d;

    /* renamed from: e */
    public boolean f3220e;

    /* renamed from: f */
    public AbstractC0450m f3221f;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Object>] */
    /* renamed from: v$a */
    public final class a implements p0.InterfaceC0504a<Object> {

        /* renamed from: a */
        public final int f3222a;

        /* renamed from: b */
        public final Bundle f3223b;

        /* renamed from: c */
        public AbstractC0629u.a<Object> f3224c;

        /* renamed from: d */
        public p0<Object> f3225d;

        /* renamed from: e */
        public boolean f3226e;

        /* renamed from: f */
        public boolean f3227f;

        /* renamed from: g */
        public Object f3228g;

        /* renamed from: h */
        public boolean f3229h;

        /* renamed from: i */
        public boolean f3230i;

        /* renamed from: j */
        public boolean f3231j;

        /* renamed from: k */
        public boolean f3232k;

        /* renamed from: l */
        public boolean f3233l;

        /* renamed from: m */
        public boolean f3234m;

        /* renamed from: n */
        public a f3235n;

        /* renamed from: o */
        public final /* synthetic */ C0643v f3236o;

        /* renamed from: a */
        public void m3260a(p0<Object> p0Var, Object obj) {
            String str;
            if (this.f3224c != null) {
                if (this.f3236o.f3221f != null) {
                    str = this.f3236o.f3221f.f2195d.f2450s;
                    this.f3236o.f3221f.f2195d.f2450s = "onLoadFinished";
                } else {
                    str = null;
                }
                try {
                    if (!C0643v.f3215g) {
                        this.f3224c.m3151b(p0Var, obj);
                        this.f3227f = true;
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("  onLoadFinished in ");
                    sb.append(p0Var);
                    sb.append(": ");
                    p0Var.m2598a(obj);
                    throw null;
                } finally {
                    if (this.f3236o.f3221f != null) {
                        this.f3236o.f3221f.f2195d.f2450s = str;
                    }
                }
            }
        }

        /* renamed from: b */
        public void m3261b() {
            String str;
            if (C0643v.f3215g) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f3233l = true;
            boolean z = this.f3227f;
            this.f3227f = false;
            if (this.f3224c != null && this.f3225d != null && this.f3226e && z) {
                if (C0643v.f3215g) {
                    Log.v("LoaderManager", "  Reseting: " + this);
                }
                if (this.f3236o.f3221f != null) {
                    str = this.f3236o.f3221f.f2195d.f2450s;
                    this.f3236o.f3221f.f2195d.f2450s = "onLoaderReset";
                } else {
                    str = null;
                }
                try {
                    this.f3224c.m3150a(this.f3225d);
                } finally {
                    if (this.f3236o.f3221f != null) {
                        this.f3236o.f3221f.f2195d.f2450s = str;
                    }
                }
            }
            this.f3224c = null;
            this.f3228g = null;
            this.f3226e = false;
            p0<Object> p0Var = this.f3225d;
            if (p0Var == null) {
                a aVar = this.f3235n;
                if (aVar != null) {
                    aVar.m3261b();
                    return;
                }
                return;
            }
            if (!this.f3234m) {
                p0Var.m2601d();
                throw null;
            }
            this.f3234m = false;
            p0Var.m2603f(this);
            throw null;
        }

        /* renamed from: c */
        public void m3262c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f3222a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f3223b);
            printWriter.print(str);
            printWriter.print("mCallbacks=");
            printWriter.println(this.f3224c);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f3225d);
            p0<Object> p0Var = this.f3225d;
            if (p0Var != null) {
                p0Var.m2599b(str + "  ", fileDescriptor, printWriter, strArr);
                throw null;
            }
            if (this.f3226e || this.f3227f) {
                printWriter.print(str);
                printWriter.print("mHaveData=");
                printWriter.print(this.f3226e);
                printWriter.print("  mDeliveredData=");
                printWriter.println(this.f3227f);
                printWriter.print(str);
                printWriter.print("mData=");
                printWriter.println(this.f3228g);
            }
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f3229h);
            printWriter.print(" mReportNextStart=");
            printWriter.print(this.f3232k);
            printWriter.print(" mDestroyed=");
            printWriter.println(this.f3233l);
            printWriter.print(str);
            printWriter.print("mRetaining=");
            printWriter.print(this.f3230i);
            printWriter.print(" mRetainingStarted=");
            printWriter.print(this.f3231j);
            printWriter.print(" mListenerRegistered=");
            printWriter.println(this.f3234m);
            if (this.f3235n != null) {
                printWriter.print(str);
                printWriter.println("Pending Loader ");
                printWriter.print(this.f3235n);
                printWriter.println(":");
                this.f3235n.m3262c(str + "  ", fileDescriptor, printWriter, strArr);
            }
        }

        /* renamed from: d */
        public void m3263d() {
            if (this.f3230i) {
                if (C0643v.f3215g) {
                    Log.v("LoaderManager", "  Finished Retaining: " + this);
                }
                this.f3230i = false;
                boolean z = this.f3229h;
                if (z != this.f3231j && !z) {
                    m3267h();
                }
            }
            if (this.f3229h && this.f3226e && !this.f3232k) {
                m3260a(this.f3225d, this.f3228g);
            }
        }

        /* renamed from: e */
        public void m3264e() {
            if (this.f3229h && this.f3232k) {
                this.f3232k = false;
                if (this.f3226e) {
                    m3260a(this.f3225d, this.f3228g);
                }
            }
        }

        /* renamed from: f */
        public void m3265f() {
            if (C0643v.f3215g) {
                Log.v("LoaderManager", "  Retaining: " + this);
            }
            this.f3230i = true;
            this.f3231j = this.f3229h;
            this.f3229h = false;
            this.f3224c = null;
        }

        /* renamed from: g */
        public void m3266g() {
            AbstractC0629u.a<Object> aVar;
            if (this.f3230i && this.f3231j) {
                this.f3229h = true;
                return;
            }
            if (this.f3229h) {
                return;
            }
            this.f3229h = true;
            if (C0643v.f3215g) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            if (this.f3225d == null && (aVar = this.f3224c) != null) {
                this.f3225d = aVar.m3152c(this.f3222a, this.f3223b);
            }
            p0<Object> p0Var = this.f3225d;
            if (p0Var != null) {
                if (p0Var.getClass().isMemberClass() && !Modifier.isStatic(this.f3225d.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + this.f3225d);
                }
                if (this.f3234m) {
                    this.f3225d.m2602e();
                    throw null;
                }
                this.f3225d.m2600c(this.f3222a, this);
                throw null;
            }
        }

        /* renamed from: h */
        public void m3267h() {
            p0<Object> p0Var;
            if (C0643v.f3215g) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f3229h = false;
            if (this.f3230i || (p0Var = this.f3225d) == null || !this.f3234m) {
                return;
            }
            this.f3234m = false;
            p0Var.m2603f(this);
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f3222a);
            sb.append(" : ");
            w0.m3357a(this.f3225d, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    public C0643v(String str, AbstractC0450m abstractC0450m, boolean z) {
        this.f3218c = str;
        this.f3221f = abstractC0450m;
        this.f3219d = z;
    }

    /* renamed from: b */
    public void m3250b() {
        if (!this.f3220e) {
            if (f3215g) {
                Log.v("LoaderManager", "Destroying Active in " + this);
            }
            for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
                this.f3216a.m12f(m11e).m3261b();
            }
            this.f3216a.m7a();
        }
        if (f3215g) {
            Log.v("LoaderManager", "Destroying Inactive in " + this);
        }
        for (int m11e2 = this.f3217b.m11e() - 1; m11e2 >= 0; m11e2--) {
            this.f3217b.m12f(m11e2).m3261b();
        }
        this.f3217b.m7a();
    }

    /* renamed from: c */
    public void m3251c() {
        for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
            this.f3216a.m12f(m11e).f3232k = true;
        }
    }

    /* renamed from: d */
    public void m3252d() {
        for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
            this.f3216a.m12f(m11e).m3264e();
        }
    }

    /* renamed from: e */
    public void m3253e() {
        if (f3215g) {
            Log.v("LoaderManager", "Retaining in " + this);
        }
        if (this.f3219d) {
            this.f3220e = true;
            this.f3219d = false;
            for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
                this.f3216a.m12f(m11e).m3265f();
            }
            return;
        }
        RuntimeException runtimeException = new RuntimeException("here");
        runtimeException.fillInStackTrace();
        Log.w("LoaderManager", "Called doRetain when not started: " + this, runtimeException);
    }

    /* renamed from: f */
    public void m3254f() {
        if (f3215g) {
            Log.v("LoaderManager", "Starting in " + this);
        }
        if (!this.f3219d) {
            this.f3219d = true;
            for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
                this.f3216a.m12f(m11e).m3266g();
            }
            return;
        }
        RuntimeException runtimeException = new RuntimeException("here");
        runtimeException.fillInStackTrace();
        Log.w("LoaderManager", "Called doStart when already started: " + this, runtimeException);
    }

    /* renamed from: g */
    public void m3255g() {
        if (f3215g) {
            Log.v("LoaderManager", "Stopping in " + this);
        }
        if (this.f3219d) {
            for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
                this.f3216a.m12f(m11e).m3267h();
            }
            this.f3219d = false;
            return;
        }
        RuntimeException runtimeException = new RuntimeException("here");
        runtimeException.fillInStackTrace();
        Log.w("LoaderManager", "Called doStop when not started: " + this, runtimeException);
    }

    /* renamed from: h */
    public void m3256h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this.f3216a.m11e() > 0) {
            printWriter.print(str);
            printWriter.println("Active Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < this.f3216a.m11e(); i++) {
                a m12f = this.f3216a.m12f(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f3216a.m10d(i));
                printWriter.print(": ");
                printWriter.println(m12f.toString());
                m12f.m3262c(str2, fileDescriptor, printWriter, strArr);
            }
        }
        if (this.f3217b.m11e() > 0) {
            printWriter.print(str);
            printWriter.println("Inactive Loaders:");
            String str3 = str + "    ";
            for (int i2 = 0; i2 < this.f3217b.m11e(); i2++) {
                a m12f2 = this.f3217b.m12f(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f3217b.m10d(i2));
                printWriter.print(": ");
                printWriter.println(m12f2.toString());
                m12f2.m3262c(str3, fileDescriptor, printWriter, strArr);
            }
        }
    }

    /* renamed from: i */
    public void m3257i() {
        if (this.f3220e) {
            if (f3215g) {
                Log.v("LoaderManager", "Finished Retaining in " + this);
            }
            this.f3220e = false;
            for (int m11e = this.f3216a.m11e() - 1; m11e >= 0; m11e--) {
                this.f3216a.m12f(m11e).m3263d();
            }
        }
    }

    /* renamed from: j */
    public boolean m3258j() {
        int m11e = this.f3216a.m11e();
        boolean z = false;
        for (int i = 0; i < m11e; i++) {
            a m12f = this.f3216a.m12f(i);
            z |= m12f.f3229h && !m12f.f3227f;
        }
        return z;
    }

    /* renamed from: k */
    public void m3259k(AbstractC0450m abstractC0450m) {
        this.f3221f = abstractC0450m;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        w0.m3357a(this.f3221f, sb);
        sb.append("}}");
        return sb.toString();
    }
}

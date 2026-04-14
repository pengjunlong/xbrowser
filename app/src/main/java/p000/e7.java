package p000;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.a6;
import p000.g7;

/* loaded from: classes.dex */
public final class e7 extends c6 implements g7 {

    /* renamed from: i */
    public BufferedOutputStream f1175i;

    /* renamed from: j */
    public int f1176j;

    /* renamed from: k */
    public AtomicBoolean f1177k;

    /* renamed from: e7$a */
    public class C0283a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f1178c;

        /* renamed from: d */
        public final /* synthetic */ g7.InterfaceC0329a f1179d;

        public C0283a(ka kaVar, g7.InterfaceC0329a interfaceC0329a) {
            this.f1178c = kaVar;
            this.f1179d = interfaceC0329a;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            e7.m1043r(e7.this, this.f1178c);
            g7.InterfaceC0329a interfaceC0329a = this.f1179d;
            if (interfaceC0329a != null) {
                interfaceC0329a.mo1269a();
            }
        }
    }

    /* renamed from: e7$b */
    public class C0284b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ ka f1181c;

        public C0284b(ka kaVar) {
            this.f1181c = kaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            e7.m1043r(e7.this, this.f1181c);
        }
    }

    public e7() {
        super("BufferedFrameAppender", a6.m48a(a6.EnumC0007b.CORE));
        this.f1175i = null;
        this.f1176j = 0;
        this.f1177k = new AtomicBoolean(false);
    }

    /* renamed from: r */
    public static /* synthetic */ void m1043r(e7 e7Var, ka kaVar) {
        e7Var.f1176j++;
        v4.m3280c(2, "BufferedFrameAppender", "Appending Frame " + kaVar.mo55a() + " frameSaved:" + e7Var.m1049s(f7.m1165a(kaVar)) + " frameCount:" + e7Var.f1176j);
    }

    @Override // p000.g7
    /* renamed from: a */
    public final void mo1044a() {
        v4.m3280c(2, "BufferedFrameAppender", "Close");
        this.f1176j = 0;
        v5.m3298f(this.f1175i);
        this.f1175i = null;
        this.f1177k.set(false);
    }

    @Override // p000.g7
    /* renamed from: b */
    public final void mo1045b(ka kaVar) {
        v4.m3280c(2, "BufferedFrameAppender", "Appending Frame:" + kaVar.mo55a());
        mo394k(new C0284b(kaVar));
    }

    @Override // p000.g7
    /* renamed from: d */
    public final boolean mo1046d() {
        return this.f1177k.get();
    }

    @Override // p000.g7
    /* renamed from: h */
    public final boolean mo1047h(String str, String str2) {
        boolean z;
        v4.m3280c(2, "BufferedFrameAppender", "Open");
        boolean z2 = false;
        try {
            File file = new File(str, str2);
            if (file.exists()) {
                z = false;
            } else {
                if (!t5.m3058c(file)) {
                    throw new IOException("Frame file: Error creating directory for :" + file.getAbsolutePath());
                }
                z = true;
            }
            try {
                this.f1175i = new BufferedOutputStream(new FileOutputStream(file, true));
                this.f1177k.set(true);
                try {
                    this.f1176j = 0;
                    return true;
                } catch (IOException e) {
                    e = e;
                    z2 = true;
                    v4.m3280c(6, "BufferedFrameAppender", "Error in opening file:" + str2 + " Message:" + e.getMessage());
                    return z2;
                }
            } catch (IOException e2) {
                z2 = z;
                e = e2;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    @Override // p000.g7
    /* renamed from: j */
    public final void mo1048j(ka kaVar, g7.InterfaceC0329a interfaceC0329a) {
        v4.m3280c(2, "BufferedFrameAppender", "Appending Frame:" + kaVar.mo55a());
        mo395l(new C0283a(kaVar, interfaceC0329a));
    }

    /* renamed from: s */
    public final boolean m1049s(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        try {
            this.f1175i.write(bArr);
            this.f1175i.flush();
            return true;
        } catch (IOException e) {
            v4.m3280c(2, "BufferedFrameAppender", "Error appending frame:" + e.getMessage());
            return false;
        }
    }
}

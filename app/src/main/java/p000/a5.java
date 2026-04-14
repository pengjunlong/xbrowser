package p000;

import java.io.InputStream;
import java.io.OutputStream;
import p000.c5;

/* loaded from: classes.dex */
public final class a5<RequestObjectType, ResponseObjectType> extends c5 {

    /* renamed from: A */
    public n5<RequestObjectType> f18A;

    /* renamed from: B */
    public n5<ResponseObjectType> f19B;

    /* renamed from: x */
    public InterfaceC0005b<RequestObjectType, ResponseObjectType> f20x;

    /* renamed from: y */
    public RequestObjectType f21y;

    /* renamed from: z */
    public ResponseObjectType f22z;

    /* renamed from: a5$a */
    public class C0004a implements c5.InterfaceC0064d {
        public C0004a() {
        }

        @Override // p000.c5.InterfaceC0064d
        /* renamed from: a */
        public final void mo44a() {
            a5.m43k(a5.this);
        }

        @Override // p000.c5.InterfaceC0064d
        /* renamed from: b */
        public final void mo45b(OutputStream outputStream) {
            if (a5.this.f21y == null || a5.this.f18A == null) {
                return;
            }
            a5.this.f18A.mo1443a(outputStream, a5.this.f21y);
        }

        @Override // p000.c5.InterfaceC0064d
        /* renamed from: c */
        public final void mo46c(c5 c5Var, InputStream inputStream) {
            int i = c5Var.f285r;
            if ((i >= 200 && i < 400 && !c5Var.f290w) && a5.this.f19B != null) {
                a5 a5Var = a5.this;
                a5Var.f22z = a5Var.f19B.mo1444b(inputStream);
            }
        }
    }

    /* renamed from: a5$b */
    public interface InterfaceC0005b<RequestObjectType, ResponseObjectType> {
        /* renamed from: a */
        void mo47a(a5<RequestObjectType, ResponseObjectType> a5Var, ResponseObjectType responseobjecttype);
    }

    /* renamed from: k */
    public static /* synthetic */ void m43k(a5 a5Var) {
        if (a5Var.f20x == null || a5Var.m391d()) {
            return;
        }
        a5Var.f20x.mo47a(a5Var, a5Var.f22z);
    }

    @Override // p000.c5, p000.x5
    /* renamed from: a */
    public final void mo38a() {
        this.f279l = new C0004a();
        super.mo38a();
    }
}
